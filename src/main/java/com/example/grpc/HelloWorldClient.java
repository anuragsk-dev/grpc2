package com.example.grpc;

import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class HelloWorldClient {
    public static void main(String[] args) {
        // 1. Create a communication channel
        ManagedChannel channel = ManagedChannelBuilder.forAddress("localhost", 50051)
                .usePlaintext() // Use this for local testing (disables SSL)
                .build();

        // 2. Create a stub (the remote control)
        GreeterGrpc.GreeterBlockingStub stub = GreeterGrpc.newBlockingStub(channel);

        // 3. Make the call!
        HelloRequest request = HelloRequest.newBuilder()
                .setParam1(10)
                .setParam2(11)
                .build();

        System.out.println("Sending request to server...");
        HelloReply response = stub.sayHello(request);

        // 4. Print the result
        System.out.println("Server responded: " + response.getParameter1());

        // 5. Cleanup
        channel.shutdown();
    }
}