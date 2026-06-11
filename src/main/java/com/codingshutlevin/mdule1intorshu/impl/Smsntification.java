package com.codingshutlevin.mdule1intorshu.impl;

import com.codingshutlevin.mdule1intorshu.Notifaction;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
@Qualifier("smsnoti")
@ConditionalOnProperty(name = "notification.type", havingValue ="email")
public class Smsntification implements Notifaction{
    @Override
    public void send(String msg) {
        System.out.println("sms send" + msg);
    }
}
