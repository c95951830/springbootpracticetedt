package com.codingshutlevin.mdule1intorshu;

import com.codingshutlevin.mdule1intorshu.impl.Car;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("diesel")
public class Dieselengine implements Car{
    @Override
    public void start() {
        System.out.println("Diesel engine started");
    }

}
