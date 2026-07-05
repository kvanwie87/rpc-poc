package com.example.client_poc;

import com.example.grpc.HelloRequest;
import com.example.grpc.HelloResponse;
import com.example.grpc.HelloServiceGrpc;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.grpc.client.GrpcChannelFactory;
import org.springframework.grpc.client.ImportGrpcClients;

@Configuration
@ImportGrpcClients(target="hello", types=HelloServiceGrpc.HelloServiceBlockingStub.class)
public class GrpcClientConfiguration {

    @Bean
    public CommandLineRunner run(HelloServiceGrpc.HelloServiceBlockingStub helloServiceStub) {
        return args -> {
            System.out.println("Hello World! The Spring Boot main method is running.");
            HelloResponse helloResponse = helloServiceStub.sayHello(HelloRequest.newBuilder()
                    .setFirstName("John")
                    .setLastName("Doe")
                    .build());

            System.out.println("HELLO GRPC GREETING: " + helloResponse);
        };
    }
}
