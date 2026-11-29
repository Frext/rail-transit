# Istanbulray

[![Kotlin](https://img.shields.io/badge/Language-Kotlin-7F52FF?style=flat&logo=kotlin)](https://kotlinlang.org/)
[![KMP](https://img.shields.io/badge/Framework-KMP-7F52FF?style=flat)](https://kotlinlang.org/multiplatform/)
![Platform](https://img.shields.io/badge/Platform-Web-orange)

### Video Demo: <URL HERE>

This web application is an interactive railway-based transportation map for the city of Istanbul.

---

## 📝 Detailed Description:


* [/shared](./shared/src) is for code that will be shared across your Compose Multiplatform applications.
  It contains several subfolders:
  - [commonMain](./shared/src/commonMain/kotlin) is for code that’s common for all targets.
  - Other folders are for Kotlin code that will be compiled for only the platform indicated in the folder name.
    For example, if you want to use Apple’s CoreCrypto for the iOS part of your Kotlin app,
    the [iosMain](./shared/src/iosMain/kotlin) folder would be the right place for such calls.
    Similarly, if you want to edit the Desktop (JVM) specific part, the [jvmMain](./shared/src/jvmMain/kotlin)
    folder is the appropriate location. 
    
    Each code, has js and wasmJs version. wasmJs is for compose multiplatform apps. js is universal.
    
* [/shared/src/.../data](./shared/src/commonMain/kotlin/com/furkanusul.railmap/data)
	- [IstanbulLineData](./shared/src/commonmain/kotlin/com/furkanusul.railmap/data) stores station names, locations, transfers, and lines.
		- A
    
* [/shared/src/.../domain/engine](./shared/src/commonMain/kotlin/com/furkanusul.railmap/domain/engine)

	- [LeastTransferRouteFinder](./shared/src/commonmain/kotlin/com/furkanusul.railmap/domain/engine) finds the least transfer route between a start station and an end station.
		- It uses 0-1 Breadth-First Search (BFS) shortest-path algorithm.
		- It returns a TransitRoute if it finds a valid and least transfer route to end station, otherwise it returns null.
 

---

## 🛠️ Built With

* **Language:** Kotlin
* **Framework:** Kotlin Multiplatform

---


**2026**