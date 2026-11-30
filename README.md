# [Istanbulray](https://frext.github.io/rail-transit/)

[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![KMP](https://img.shields.io/badge/Framework-KMP-7F52FF?style=flat)](https://kotlinlang.org/multiplatform/)
![Platform](https://img.shields.io/badge/Platform-Web-orange)

#### Video Demo: <https://youtu.be/yLx2GdPuIaU>


This web application is an interactive railway-based transportation map for the city of Istanbul.

---

## Description:


* [/shared](./shared/src) is for code that will be shared across the compose multiplatform application.
  It contains several subfolders:
  
  - [commonMain](./shared/src/commonMain) is for code that’s common for all targets. 
	- Contains transit data, model, schedule engine, least transfer route finder and platform bridges.
	
	* [/shared/src/.../data](./shared/src/commonMain/kotlin/com/furkanusul.railmap/data)
		- [IstanbulLineData](./shared/src/commonmain/kotlin/com/furkanusul.railmap/data) stores station names, locations, transfers, and lines.
			- A
    
	* [/shared/src/.../domain/engine](./shared/src/commonMain/kotlin/com/furkanusul.railmap/domain/engine)
		- [LeastTransferRouteFinder](./shared/src/commonmain/kotlin/com/furkanusul.railmap/domain/engine) finds the least transfer route between a start station and an end station.
			- It uses 0-1 Breadth-First Search (BFS) shortest-path algorithm.
			- It returns a TransitRoute if it finds a valid and least transfer route to end station, otherwise it returns null.
  
  - [jsMain](./shared/src/jsMain) is for code that’s targeted for JavaScript. It's universal
  - [wasmJsMain](./shared/src/wasmJsMain) is for code that’s targeted for Web assembly Js. It's for compose multiplatform app.


* [/webApp](./webApp) contains web application entry point (main.kt) and HTML/Mapbox UI (index.html).

* [/github/workflow/deploy-pages.yaml](.github/workflows/deploy-pages.yaml) contains github workflow parameters for github pages.

- The lines are set active or inactive according to time and operating hours automatically. 
- The route finder doesn't use inactive lines.

---

## 🛠️ Built With

* **Language:** Kotlin
* **Framework:** Kotlin Multiplatform

---


**2026**