package com.example.SpringBootConceptsPractice.SpringData.Proxy;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

public class LoggingHandler implements InvocationHandler {
    private final Object target;
    public LoggingHandler(Object object) {
        this.target = object;
    }

    @Override
    public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
        System.out.println("Recieved a request");
        Object o = method.invoke(target, args);
        System.out.println("Request processed.. sending response");
        return o;
    }
}
