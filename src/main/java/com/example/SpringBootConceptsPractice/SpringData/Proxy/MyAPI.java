package com.example.SpringBootConceptsPractice.SpringData.Proxy;

public class MyAPI implements API{
    @Override
    public String serve(String request) {
        System.out.println("Serving request... " + request);
        try {
            Thread.sleep(2000); // Simulating a delay in processing
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Hello World from MyAPI!";
    }
}
