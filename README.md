# [Istanbulray](https://frext.github.io/rail-transit/)

[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![KMP](https://img.shields.io/badge/Framework-KMP-7F52FF?style=flat)](https://kotlinlang.org/multiplatform/)
![Platform](https://img.shields.io/badge/Platform-Web-orange)

#### Video Demo: <https://youtu.be/yLx2GdPuIaU>

#### Live Demo: <https://frext.github.io/rail-transit/>


This web application is an interactive railway-based transportation map for the city of Istanbul.

---

## Description:


* [/shared](./shared/src) is for code that will be shared across the compose multiplatform application.
  It contains several subfolders:
  
  - [/commonMain](./shared/src/commonMain) is for code that’s common for all targets. Contains transit data, model, schedule engine, least transfer route finder and platform bridges.
	
	* [/data](./shared/src/commonMain/kotlin/com/furkanusul/railmap/data)
		- [IstanbulRailData](./shared/src/commonMain/kotlin/com/furkanusul/railmap/data/IstanbulRailData.kt) stores station names, locations, transfers, and lines.
			- Transfer connections are manually typed in.
		
		- [IstanbulLineData](./shared/src/commonMain/kotlin/com/furkanusul/railmap/data/IstanbulLineData.kt) stores GeoJSON data for the railway vectors.
    
	* [/engine](./shared/src/commonMain/kotlin/com/furkanusul/railmap/engine)
		- [LeastTransferRouteFinder](./shared/src/commonMain/kotlin/com/furkanusul/railmap/engine/LeastTransferRouteFinder.kt) finds the least transfer route between a start station and an end station.
			- It uses 0-1 Breadth-First Search (BFS) shortest-path algorithm.
			- It returns a TransitRoute if it finds a valid least transfer route to end station, otherwise it returns null.
			- The route finder doesn't use inactive lines.
		
		- [ScheduleEngine](./shared/src/commonMain/kotlin/com/furkanusul/railmap/engine/ScheduleEngine.kt) calculates the status of rail lines based on given time.
			- The lines are set active or inactive according to the time and operating hours automatically. 
			- It contains manually typed in line status like T3 is under maintenance at this time.
			- Some lines don't have night metro service, so they're exempt from the night metro operating hours.
			- Some lines have their unique operating hours like cable cars or nostalgic trams.
  
	* [/model](./shared/src/commonMain/kotlin/com/furkanusul/railmap/model)
		- [Station](./shared/src/commonMain/kotlin/com/furkanusul/railmap/model/Station.kt)
			- Data container for a station, includes name, location, lines, and transfer and maintenance flags.
		
		- [RailLine](./shared/src/commonMain/kotlin/com/furkanusul/railmap/model/RailLine.kt)
			- Data container for a rail line, includes name, code, color, stations, and unique service flags.
		
		- [LineStatus](./shared/src/commonMain/kotlin/com/furkanusul/railmap/model/LineStatus.kt)
			- Contains an enum for the service state and the line status with line code, service state, status message and operating hours.
			
		- [TransportType](./shared/src/commonMain/kotlin/com/furkanusul/railmap/model/TransportType.kt)
			- Contains an enum for transport types.
		
	* [/service](./shared/src/commonMain/kotlin/com/furkanusul/railmap/service)
		- [MapboxBridge](./shared/src/commonMain/kotlin/com/furkanusul/railmap/service/MapboxBridge.kt) contains an interface for js and wasmJS files.
			
  
    * [/jsMain](./shared/src/jsMain) is for code that’s targeted for JavaScript.
		- [MapboxBridge.js.kt](./shared/src/jsMain/kotlin/com/furkanusul/railmap/service/MapboxBridge.js.kt) contains implemented interface for MapboxBridge for js.
			- Connect Kotlin/JS code to js in index.html.
  
    * [/wasmJsMain](./shared/src/wasmJsMain) is for code that’s targeted for Web assembly Js.
		- [MapboxBridge.wasmJs.kt](./shared/src/wasmJsMain/kotlin/com/furkanusul/railmap/service/MapboxBridge.wasmJs.kt) contains implemented interface for MapboxBridge for wasmJs.
			- Connect Kotlin/Wasm code to js in index.html.

* [/webApp](./webApp) contains web application entry point (main.kt) and HTML/Mapbox UI (index.html).
	- [index.html](./webApp/src/webMain/resources/index.html) contains the UI.
		- Mapbox layers, stations and rail lines are visualized here.
		- The handler runs every 40 seconds to update visible time at top right and line statuses according to the time.
	
	- [main.kt](./webApp/src/webMain/kotlin/com.furkanusul/railmap/main.kt) contains mapbox initializations and JS/wasmJS connections.
		

* [deploy-pages.yaml](.github/workflows/deploy-pages.yaml) contains github workflow parameters for github pages.


---

## 🛠️ Built With

* **Language:** Kotlin
* **Framework:** Kotlin Multiplatform
* **Course:** Harvard's CS50x

---


**2026**