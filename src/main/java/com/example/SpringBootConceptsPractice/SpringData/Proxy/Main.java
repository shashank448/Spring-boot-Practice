package com.example.SpringBootConceptsPractice.SpringData.Proxy;

import java.lang.reflect.Proxy;

public class Main {
    public static void main(String[] args) {
        //System.out.println(Proxy.isProxyClass(Main.class));
        Object o = Proxy.newProxyInstance(API.class.getClassLoader(), new Class[]{API.class}, new LoggingHandler(new MyAPI()));
        API api = (API) o;
        api.serve("fdsbiusdbvsdf");
        //System.out.println(o.getClass().getName() + " | "+ Proxy.isProxyClass(o.getClass()));

    }
}
