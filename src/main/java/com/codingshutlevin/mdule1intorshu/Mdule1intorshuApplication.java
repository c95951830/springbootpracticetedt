package com.codingshutlevin.mdule1intorshu;

import com.codingshutlevin.mdule1intorshu.impl.Car;
import com.codingshutlevin.mdule1intorshu.impl.Smsntification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Mdule1intorshuApplication implements CommandLineRunner {

	//@Autowired
	//Paymentservice paymentserviceobject;
	//Notifaction ntificationobject;
	Car c;

//	Mdule1intorshuApplication(@Qualifier("smsnoti") Notifaction ntificationobject){
//		this.ntificationobject = ntificationobject;
//
//	}
	//costructor instaed of overweire // This is bean injection or dependancy injection instaed of @overwire filed injection
//	Mdule1intorshuApplication(@Qualifier("petrol")Car c){
//		this.c = c;
//
//	}


	public static void main(String[] args) {

		SpringApplication.run(Mdule1intorshuApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		//paymentserviceobject.pay();
		//ntificationobject.send("Hey");
		//c.start();
	}
}
