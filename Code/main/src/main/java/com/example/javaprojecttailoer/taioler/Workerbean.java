package com.example.javaprojecttailoer.taioler;

public class Workerbean {
    String wname;
    String address;
    String mob;
    String splz;

    public Workerbean(String wname, String address, String mob, String splz) {
        this.wname = wname;
        this.address = address;
        this.mob = mob;
        this.splz = splz;
    }

    public String getWname() {
        return wname;
    }

    public void setWname(String wname) {
        this.wname = wname;
    }

    public String getSplz() {
        return splz;
    }

    public void setSplz(String splz) {
        this.splz = splz;
    }

    public String getMob() {
        return mob;
    }

    public void setMob(String mob) {
        this.mob = mob;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Workerbean() {
    }
}
