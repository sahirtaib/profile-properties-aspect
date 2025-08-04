# Overview

This project provides an [AspectJ](https://www.eclipse.org/aspectj/) aspect that intercepts calls to/overrides `DynamicDataSourceManager.getProfileProperties()` to store `wflow/app_datasource.properties` contents in a static variable instead of EhCache.

## Key Features

* In-memory caching for profile properties.
* Thread-safe access.

## How to Use

1. **Build jar file**

   Build the jar file with `mvn clean install`.

2. **Copy jar file into Joget**

   Copy the `target/profile-properties-aspect-8.0-SNAPSHOT.jar` file into `tomcat/webapps/jw/WEB-INF/lib`.

3. **Restart Joget**


## License

This software is provided as-is without warranty. No liability is assumed for any damages resulting from the use of this code.