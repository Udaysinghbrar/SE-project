package com.example.javaprojecttailoer.taioler;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.net.ConnectException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import javax.xml.transform.Source;

public class MesurementExplorer {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField lallorder;

    @FXML
    private ComboBox<String> orderstat;

    @FXML
    private TableView<MesurmentBean> table;

    @FXML
    private ComboBox<String> workerl;

    @FXML
    void doExport(ActionEvent event) {
        File fil = new File("User.csv");
        Writer wrt = null;
        try{
            wrt = new BufferedWriter(new FileWriter(fil));
            wrt.write("Oreder ID, Mobile, Dress ,Date of Delivery ,Quantity ,Bill ,Mesuerments ,Worker ,Date Of Oreder \n");
            for(MesurmentBean mes: table.getItems())
            {
                wrt.write(mes.orderid+","+mes.mobile+","+mes.dress+","+mes.dodel+","+mes.qty+","+mes.bill+","+mes.mesurements+","+mes.worker+","+mes.doorder+"\n");
            }
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setHeaderText("Sucessfully Exported");
            al.showAndWait();
        }catch (Exception exp)
        {
            exp.printStackTrace();
        }
        finally {
            try{
                wrt.flush();
                wrt.close();
            }catch (Exception exp)
            {
                exp.printStackTrace();
            }
        }
    }

    @FXML
    void doShowAll(ActionEvent event) {
        table.getColumns().clear();
        addcol();
        table.setItems(getList3());
    }
    @FXML
    void showorder(ActionEvent event) {
        int selected = orderstat.getSelectionModel().getSelectedIndex()+1;
            table.getColumns().clear();
            addcol();
            if(workerl.getSelectionModel().getSelectedItem()==null) {
                table.setItems(getList(selected));
            }
            else {
                table.setItems(getlist(workerl.getSelectionModel().getSelectedItem(), selected));
            }
    }
ObservableList<MesurmentBean> getList(int stat) {
    ObservableList<MesurmentBean> ary = FXCollections.observableArrayList();
    try {
        stmt = con.prepareStatement("select * from mesurement where stat=?");
        stmt.setString(1,String.valueOf(stat));
        ResultSet res = stmt.executeQuery();
        while (res.next()) {
            MesurmentBean mm = new MesurmentBean(res.getString("orderid"), res.getString("mobile"), res.getString("dress"), res.getString("dodel"), res.getInt("qty"), res.getInt("bill"), res.getString("mesurements"), res.getString("worker"), res.getString("doorder"));
            ary.add(mm);
        }
    } catch (Exception exp) {
        exp.printStackTrace();
    }
    return ary;
}
    ObservableList<MesurmentBean> getList3() {
        ObservableList<MesurmentBean> ary = FXCollections.observableArrayList();
        try {
            stmt = con.prepareStatement("select * from mesurement");
            ResultSet res = stmt.executeQuery();
            while (res.next()) {
                MesurmentBean mm = new MesurmentBean(res.getString("orderid"), res.getString("mobile"), res.getString("dress"), res.getString("dodel"), res.getInt("qty"), res.getInt("bill"), res.getString("mesurements"), res.getString("worker"), res.getString("doorder"));
                ary.add(mm);
            }
        } catch (Exception exp) {
            exp.printStackTrace();
        }
        return ary;
    }
ObservableList<MesurmentBean> getlist(String wrk,int stat)
{
    ObservableList<MesurmentBean> ary = FXCollections.observableArrayList();
    try {
        stmt = con.prepareStatement("select * from mesurement where worker=? and stat=?");
        stmt.setString(1,wrk);
        stmt.setString(2,String.valueOf(stat));
        ResultSet res=stmt.executeQuery();
        while(res.next())
        {
         MesurmentBean mes = new MesurmentBean(res.getString("orderid"), res.getString("mobile"), res.getString("dress"), res.getString("dodel"), res.getInt("qty"), res.getInt("bill"), res.getString("mesurements"), res.getString("worker"), res.getString("doorder"));
         ary.add(mes);
        }
    }catch (Exception exp)
    {
        exp.printStackTrace();
    }
    return ary;
}

ObservableList<MesurmentBean> getlist2()
{
    ObservableList<MesurmentBean> ary = FXCollections.observableArrayList();
    try {
        stmt = con.prepareStatement("select * from mesurement where mobile=?");
        stmt.setString(1, lallorder.getText());
        ResultSet res = stmt.executeQuery();
        while (res.next())
        {
            MesurmentBean mm = new MesurmentBean(res.getString("orderid"), res.getString("mobile"), res.getString("dress"), res.getString("dodel"), res.getInt("qty"), res.getInt("bill"), res.getString("mesurements"), res.getString("worker"), res.getString("doorder"));
            ary.add(mm);
        }
    }catch (Exception exp)
    {
        exp.printStackTrace();
    }
    return ary;
}
    @FXML
    void dofetch(ActionEvent event) {
        table.getColumns().clear();
        addcol();
        table.setItems(getlist2());
    }
    ObservableList<MesurmentBean> getList1(String wrk) {
        ObservableList<MesurmentBean> ary = FXCollections.observableArrayList();
        try {
            stmt = con.prepareStatement("select * from mesurement where worker=?");
            stmt.setString(1,wrk);
            ResultSet res = stmt.executeQuery();
            while (res.next()) {
                MesurmentBean mm = new MesurmentBean(res.getString("orderid"), res.getString("mobile"), res.getString("dress"), res.getString("dodel"), res.getInt("qty"), res.getInt("bill"), res.getString("mesurements"), res.getString("worker"), res.getString("doorder"));
                ary.add(mm);
            }
        } catch (Exception exp) {
            exp.printStackTrace();
        }
        return ary;
    }

    @FXML
    void showworker(ActionEvent event) {
        String selected = workerl.getSelectionModel().getSelectedItem();
        int sel = orderstat.getSelectionModel().getSelectedIndex()+1;
        table.getColumns().clear();
        addcol();
        if(orderstat.getSelectionModel().getSelectedItem()==null) {
            table.setItems(getList1(selected));
        }
        else {
            table.setItems(getlist(workerl.getSelectionModel().getSelectedItem(),sel));
        }
    }
    void addcol()
    {
        TableColumn<MesurmentBean, String> OID = new TableColumn<>("Oreder ID");
        OID.setCellValueFactory(new PropertyValueFactory<>("orderid"));

        TableColumn<MesurmentBean, String> Mobile = new TableColumn<>("Mobile");
        Mobile.setCellValueFactory(new PropertyValueFactory<>("mobile"));

        TableColumn<MesurmentBean, String> Dres = new TableColumn<>("Dress");
        Dres.setCellValueFactory(new PropertyValueFactory<>("dress"));

        TableColumn<MesurmentBean, String> Dodel = new TableColumn<>("Date Of Delivery");
        Dodel.setCellValueFactory(new PropertyValueFactory<>("dodel"));

        TableColumn<MesurmentBean, String> Qty = new TableColumn<>("Quantity");
        Qty.setCellValueFactory(new PropertyValueFactory<>("qty"));

        TableColumn<MesurmentBean, String> Bill = new TableColumn<>("Bill");
        Bill.setCellValueFactory(new PropertyValueFactory<>("bill"));

        TableColumn<MesurmentBean, String> Mesu = new TableColumn<>("Mesurements");
        Mesu.setCellValueFactory(new PropertyValueFactory<>("mesurements"));

        TableColumn<MesurmentBean, String> Work = new TableColumn<>("Worker");
        Work.setCellValueFactory(new PropertyValueFactory<>("worker"));

        TableColumn<MesurmentBean, String> Dod = new TableColumn<>("Date Of Oreder");
        Dod.setCellValueFactory(new PropertyValueFactory<>("doorder"));


        table.getColumns().addAll(OID, Mobile, Dres, Dodel, Qty, Bill, Mesu, Work, Dod);
    }
Connection con = null;
    PreparedStatement stmt = null;
    @FXML
    void initialize() {
        con = mysqlcon.doConnect();
    String status[]={"In Process","Received","Delivered"};
  orderstat.getItems().addAll(status);
  try {
    stmt = con.prepareStatement("select wname from workerlist");
    ResultSet res = stmt.executeQuery();
    while (res.next()) {
        workerl.getItems().add(res.getString("wname"));
    }
  }catch (Exception exp)
  {
      exp.printStackTrace();
  }
    }
}
