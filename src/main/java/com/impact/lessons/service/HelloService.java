package com.impact.lessons.service;

import com.impact.lessons.constans.ApConstans;

public class HelloService {
    public HelloService() {
        ApConstans apConstans = new ApConstans();
    }
    public String sayHello(){
        return ApConstans.HelloWorld;
    }
}
