package com.codingshutlevin.mdule1intorshu.controler;

import com.codingshutlevin.mdule1intorshu.DB.E2employeedto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class E2employee {

    @GetMapping(path = "/secret")
    public String secretemployee() {
        return "secret employee";
    }

    @GetMapping(path = "/specific/{id}")
    public E2employeedto getemployeebyid(@PathVariable int id) {
        System.out.println("employee id is " + id);
        return new E2employeedto(id, "employee1", "employee1@example.com", 30, java.time.LocalDate.now(), true);

    }

    @GetMapping(path = "/employees")
    public String specificemployereq(@RequestParam int age){
        return "age is " + age;


    }

    @PostMapping(path = "oye")
    public E2employeedto postmethod(@RequestBody E2employeedto emp ){
       // emp.setEmail("same@gmail.com");
        return emp;
        //return "oye";
    }

}