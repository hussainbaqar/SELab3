package com.example.selab2;

public class City {
    private String name;
    private String province;
    public City(String name, String province) {
        this.name = name;
        this.province = province;
    }
    public String getName() {
        return name;
    }
    public String getProvince() {
        return province;
    }
    public void setName(String Name){
        this.name = Name ;
    }
    public void setProvince (String Province){
        this.province= Province;
    }

}
