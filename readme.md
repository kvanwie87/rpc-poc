## This project contains three gradle projects:
- **contract-poc**
  - gradle project using com.google.protobuf gradle plugins to generate java classes from proto files
- **server-poc**
  - gradle project using spring-boot-starter-grpc-server to implement a gRPC server
- **client-poc**
  - gradle project using spring-boot-starter-grpc-client to implement a gRPC client
---
## contract-poc
This project contains the proto files and the generated java classes.  
The generated classes are published to your local maven repository so that they can be used by the server-poc and client-poc projects via gradle dependency.  
To build the contract-poc project and publish the generated classes to your local maven repository, run the following command:  
./gradlew clean build publishToMavenLocal
---
## server-poc
This project implements a gRPC server using the generated classes from the contract-poc project.  
To build and run the server-poc project, run the following command:  
./gradlew clean build bootRun
---
## client-poc
This project implements a gRPC client using the generated classes from the contract-poc project.  
To build and run the client-poc project, run the following command:  
./gradlew clean build bootRun


### References
- [Spring Boot 4.1 gRPC Auto Config](https://medium.com/@vinodjagwani/spring-boot-4-1-adds-native-grpc-auto-configuration-why-it-matters-d6a68a719dad)
- [gRPC Java](https://grpc.io/docs/languages/java/)
- [Spring Boot gRPC](https://docs.spring.io/spring-boot/reference/io/grpc.html)
- [Protobuf Gradle Plugin](https://plugins.gradle.org/plugin/com.google.protobuf)
- [Protobuf Java](https://protobuf.dev/getting-started/javatutorial/)



