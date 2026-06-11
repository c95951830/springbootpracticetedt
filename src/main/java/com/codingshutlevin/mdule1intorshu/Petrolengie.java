package com.codingshutlevin.mdule1intorshu;

import com.codingshutlevin.mdule1intorshu.impl.Car;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("petrol")
@ConditionalOnProperty(name = "engine.type", havingValue = "petrol")
public class Petrolengie implements Car {


    @Override
    public void start() {
        System.out.println("start the petrol engine");

    }
}
