package com.example.grpc;

import io.grpc.stub.StreamObserver;

public class GreetingServiceImpl extends GreeterGrpc.GreeterImplBase {

    @Override
    public void sayHello(HelloRequest request, StreamObserver<HelloReply> responseObserver) {
        // 1. Get the data from the request
        int param1 = request.getParam1();
        int param2 = request.getParam2();
        System.out.println("Received request with params: " + param1 + ", " + param2);

        // 2. Create the response using the Builder pattern
        HelloReply reply = HelloReply.newBuilder()
                .setParameter1(param1 + param2) // Just an example operation
                .build();

        // 3. Send the response back to the client
        responseObserver.onNext(reply);

        // 4. Close the call (tell the client we're done)
        responseObserver.onCompleted();
    }
}