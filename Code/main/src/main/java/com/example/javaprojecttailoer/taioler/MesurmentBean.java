package com.example.javaprojecttailoer.taioler;

public class MesurmentBean {
   String orderid ,mobile ,dress ,dodel ;
   int qty ,bill ;
   String mesurements;
    String worker;

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getDress() {
        return dress;
    }

    public void setDress(String dress) {
        this.dress = dress;
    }

    public String getDodel() {
        return dodel;
    }

    public void setDodel(String dodel) {
        this.dodel = dodel;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    public int getBill() {
        return bill;
    }

    public void setBill(int bill) {
        this.bill = bill;
    }

    public String getMesurements() {
        return mesurements;
    }

    public void setMesurements(String mesurements) {
        this.mesurements = mesurements;
    }

    public String getWorker() {
        return worker;
    }

    public void setWorker(String worker) {
        this.worker = worker;
    }

    public String getDoorder() {
        return doorder;
    }

    public void setDoorder(String doorder) {
        this.doorder = doorder;
    }



    public MesurmentBean() {
    }
    public MesurmentBean(String orderid, String mobile, String dress, String dodel, int qty, int bill, String mesurements, String worker, String doorder) {
        this.orderid = orderid;
        this.mobile = mobile;
        this.dress = dress;
        this.dodel = dodel;
        this.qty = qty;
        this.bill = bill;
        this.mesurements = mesurements;
        this.worker = worker;
        this.doorder = doorder;
    }

    String doorder ;
}
