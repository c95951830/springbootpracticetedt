package com.codingshutlevin.mdule1intorshu.DB;

import java.time.LocalDate;

public class E2employeedto {
    private long id;
    private String name;
    private String email;
    private int age;
    private LocalDate dateofjoining;
    private Boolean isactive;

    public E2employeedto() {

    }

    public E2employeedto(int id,String name,String email,int age,LocalDate dateofjoining,Boolean isactive) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.age = age;
        this.dateofjoining = dateofjoining;
        this.isactive = isactive;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public LocalDate getDateofjoining() {
        return dateofjoining;
    }

    public void setDateofjoining(LocalDate dateofjoining) {
        this.dateofjoining = dateofjoining;
    }

    public Boolean getIsactive() {
        return isactive;
    }

    public void setIsactive(Boolean isactive) {
        this.isactive = isactive;
    }
}
