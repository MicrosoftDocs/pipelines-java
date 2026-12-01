package com.microsoft.demo;

public class Demo {
    public void DoSomething(boolean flag){
        if(flag){
            System.out.println("I am done");
            return;
        }

        System.out.println("I am not done");
    }
}