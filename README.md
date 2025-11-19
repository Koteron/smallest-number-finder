## Overview

This project is a simple Spring Boot service that exposes a single REST endpoint documented with Swagger (OpenAPI).
The endpoint accepts the path to a local XLSX file containing a vertical list of integers (on first sheet and in first column), along with a number N.
The service returns the N-th smallest integer from the file. 

Sorting functions from the standard library are not used.
The algorithm is implemented using quickselect. Its complexity is O(n) on average and O(n^2) in the worst case

## How to run

```
./gradlew clean bootRun -x test
```

## API endpoint

After launching the application, the sole endpoint is available at:
```
http://localhost:8080/number/smallest
```
Method is POST and request's body should contain "n" and "file_path"

## Swagger Documentation

After launching the application, Swagger UI is available at:
```
http://localhost:8080/swagger-ui/index.html
```