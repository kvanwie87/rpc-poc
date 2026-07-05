package com.example.server_poc;

import com.example.grpc.HelloResponse;
import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;
import com.example.grpc.HelloRequest;
import com.example.grpc.HelloServiceGrpc;
@GrpcService
public class HelloWorldController extends HelloServiceGrpc.HelloServiceImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloResponse> responseObserver) {
        String fname = request.getFirstName();
        String lname = request.getLastName();
        String greeting = "Hello " + fname + " " + lname + "!";
        HelloResponse response = HelloResponse.newBuilder().setGreeting(greeting).build();
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}
