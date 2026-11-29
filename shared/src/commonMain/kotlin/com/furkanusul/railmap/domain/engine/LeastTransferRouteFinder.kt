package com.furkanusul.railmap.domain.engine

import com.furkanusul.railmap.data.IstanbulRailData
import kotlinx.serialization.Serializable


@Serializable
data class RouteStep(
    val stationId: String,
    val lineCode: String
)

// This is used for returning the result route
@Serializable
data class TransitRoute(
    // stations crossed along the path
    val stationIds: List<String>,
    // lines used in order
    val lineCodes: List<String>,
    // number of line transfers
    val transferCount: Int,
    // overview of route. includes start, end and transfers
    val itinerarySteps: List<RouteStep> = emptyList()
)

object LeastTransferRouteFinder {

    // A search state is a station on a particular line, not just a station.
    // For example, “Kadıköy M4” and “Kadıköy T3” are separate states.
    private data class State(val stationId: String, val lineCode: String)

    // An edge connects one state to another, and its cost is either 0 for continuing on a line or 1 for changing lines.
    private data class Edge(val to: State, val cost: Int)

    fun findRoute(
        startStationId: String,
        endStationId: String,
        // Use set instead of list for performance
        activeLineCodes: Set<String>
    ): TransitRoute? {
        if (startStationId == endStationId) {
            return TransitRoute(listOf(startStationId), emptyList(), 0)
        }

        val activeLines = IstanbulRailData.allLines.filter {
            it.code in activeLineCodes
        }

        // graph stores each state and the states you can reach to.
        val graph = mutableMapOf<State, MutableList<Edge>>()
        // stateByStationId groups transferable stations, so the finder can add transfer connections there.
        val statesByStationId = mutableMapOf<String, MutableList<State>>()

        // connect a station back and forth in both directions
        fun connect(from: State, to: State, cost: Int) {
            graph.getOrPut(from) { mutableListOf() }.add(Edge(to, cost))
            graph.getOrPut(to) { mutableListOf() }.add(Edge(from, cost))
        }

        for (line in activeLines) {
            // Stations are ordered
            val stations = line.stations

            // create a state for every station on the line
            for (station in stations) {
                val state = State(station.id, line.code)
                graph.getOrPut(state) { mutableListOf() }
                statesByStationId.getOrPut(station.id) { mutableListOf() }.add(state)
            }

            // connect each adjacent station in the ordered station list in both direction
            for (index in 0 until stations.lastIndex) {
                val current = State(stations[index].id, line.code)
                val next = State(stations[index + 1].id, line.code)
                connect(current, next, cost = 0)
            }
        }

        for (transfer in IstanbulRailData.stationTransfers) {
            // ST_YENIKAPI is used by multiple lines, so its list can
            // hold states like (ST_YENIKAPI, M1A) and (ST_YENIKAPI, M1B).

            val fromStates = statesByStationId[transfer.fromStationId].orEmpty()
            val toStates = statesByStationId[transfer.toStationId].orEmpty()

            for (from in fromStates) {
                for (to in toStates) {
                    connect(from, to, cost = 1)
                }
            }
        }

        // The route can start on any line at the start station.
        val starts = graph.keys.filter { it.stationId == startStationId }
        if (starts.isEmpty()) return null

        // distances records the fewest transfers found to each state
        val distances = mutableMapOf<State, Int>()
        // previous records the preceding state so the route can be reconstructed
        val previous = mutableMapOf<State, State>()
        // deque is a double-ended queue for 0-1 BFS.
        val deque = ArrayDeque<Pair<State, Int>>()

        // Boarding the first line is not a transfer.
        for (start in starts) {
            distances[start] = 0
            deque.addLast(start to 0)
        }

        while (deque.isNotEmpty()) {
            val (current, distance) = deque.removeFirst()
            // If a shorter route to this state was found after the item was queued, the old item is skipped.
            if (distances[current] != distance)
                continue

            // When it reaches the destination, it walks backward through
            // previous to recover the path, then reverses it into order.
            if (current.stationId == endStationId) {
                val path = mutableListOf<State>()
                var state: State? = current

                while (state != null) {
                    path.add(state)
                    state = previous[state]
                }
                path.reverse()

                val stationIds = path.map { it.stationId }
                    .fold(mutableListOf<String>()) { result, id ->
                        if (result.lastOrNull() != id) result.add(id)
                        result
                    }

                // This removes consecutive repeated line codes, leaving the list of lines used.
                val lineCodes = path.map { it.lineCode }
                    .fold(mutableListOf<String>()) { result, code ->
                        if (result.lastOrNull() != code) result.add(code)
                        result
                    }

                // Filter out the stations in between in the same line
                // Only keep start, end and transfer lines
                val itinerarySteps = path.mapIndexedNotNull { index, state ->
                    val isEndpoint = index == 0 || index == path.lastIndex

                    val lineChangesBefore = index > 0 &&
                            path[index - 1].lineCode != state.lineCode

                    val lineChangesAfter = index < path.lastIndex &&
                            path[index + 1].lineCode != state.lineCode

                    if (isEndpoint || lineChangesBefore || lineChangesAfter) {
                        RouteStep(state.stationId, state.lineCode)
                    } else {
                        null
                    }
                }

                return TransitRoute(
                    stationIds = stationIds,
                    lineCodes = lineCodes,
                    transferCount = distance,
                    itinerarySteps = itinerarySteps
                )
            }

            // For each neighboring station
            for (edge in graph[current].orEmpty()) {

                val newDistance = distance + edge.cost

                // It only records the route if it improves the transfer count so far.
                if (newDistance < (distances[edge.to] ?: Int.MAX_VALUE)) {
                    distances[edge.to] = newDistance
                    previous[edge.to] = current

                    // Same line moves go to the front; transfer moves go to the back.
                    // This is how 0-1 BFS prioritizes routes with less line changes, without using time estimates.
                    if (edge.cost == 0) {
                        deque.addFirst(edge.to to newDistance)
                    } else {
                        deque.addLast(edge.to to newDistance)
                    }
                }
            }
        }

        // Return null if you can't find a route that reaches the end station.
        return null
    }
}