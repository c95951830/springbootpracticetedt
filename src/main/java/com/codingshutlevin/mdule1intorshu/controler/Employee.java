package com.codingshutlevin.mdule1intorshu.controler;

import com.codingshutlevin.mdule1intorshu.DB.EmployeIDS;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "main")
public class Employee {

    @GetMapping(path = "/employees")
    public String getmessagetoallemployees(){
        return "you all are my employees";
    }

    @GetMapping(path = "/list/{employeid}")
    public EmployeIDS emplyid(@PathVariable int employeid){
        System.out.println("employee id is "+employeid);
        return new EmployeIDS(101,"employee"+employeid,true);

    }

    @GetMapping(path = "/list")
    public EmployeIDS emplyidall(@RequestParam int employeid){
        System.out.println("employee id is "+employeid);
        return new EmployeIDS(103,"employee"+employeid,true);

    }
}
