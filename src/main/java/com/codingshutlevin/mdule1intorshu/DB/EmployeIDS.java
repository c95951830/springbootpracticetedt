package com.codingshutlevin.mdule1intorshu.DB;

public class EmployeIDS {
    private String name;
    private Integer ID;

    public Integer getID() {
        return ID;
    }

    public void setID(Integer ID) {
        this.ID = ID;
    }

    public Boolean getIsactive() {
        return isactive;
    }

    public void setIsactive(Boolean isactive) {
        this.isactive = isactive;
    }

    private Boolean isactive;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }



    EmployeIDS(){

    }
   public EmployeIDS(Integer ID, String name, Boolean isactive){
        this.ID = ID;
        this.name= name;
        this.isactive = isactive;
    }
}
