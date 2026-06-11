package com.codingshutlevin.mdule1intorshu;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Paymentservice {
    public void pay(){
        System.out.println("pay");
    }

    @PostConstruct
    public void beforeusgae(){
        System.out.println("before init");
    }

}
