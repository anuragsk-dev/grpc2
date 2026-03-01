package com.example.grpc;

import io.grpc.Server;
import io.grpc.ServerBuilder;
import java.io.IOException;

public class HelloWorldServer {
    public static void main(String[] args) throws IOException, InterruptedException {
        int port = 50051;

        Server server = ServerBuilder.forPort(port)
                .addService(new GreetingServiceImpl())
                .build();

        System.out.println("Server starting on port " + port + "...");
        server.start();

        // This keeps the server running so the main thread doesn't exit
        server.awaitTermination();
    }
}