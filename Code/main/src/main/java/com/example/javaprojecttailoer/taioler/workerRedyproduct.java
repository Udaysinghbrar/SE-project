package com.example.javaprojecttailoer.taioler;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.event.ActionEvent;
import javafx.scene.input.MouseEvent;

public class workerRedyproduct {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ListView<String> dresslist;

    @FXML
    private ListView<String> listdod;

    @FXML
    private ListView<String> orederidlist;


    @FXML
    private ComboBox<String> wname;
    @FXML
    void doadd(ActionEvent event) {
         listdod.getItems().clear();
         orederidlist.getItems().clear();
         dresslist.getItems().clear();
        try {
            stmt = con.prepareStatement("select orderid,dress,dodel,stat from mesurement where worker=?");
            stmt.setString(1,wname.getSelectionModel().getSelectedItem());
            ResultSet res = stmt.executeQuery();
            while(res.next())
            {
                if(res.getInt("stat")==1) {
                    orederidlist.getItems().add(String.valueOf(res.getInt("orderid")));
                    dresslist.getItems().add(res.getString("dress"));
                    listdod.getItems().add(res.getDate("dodel").toString());
                }
            }
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    void doremove(MouseEvent event) {
     if(event.getClickCount()==2)
     {
         String selected = orederidlist.getSelectionModel().getSelectedItem();
         int pos = orederidlist.getSelectionModel().getSelectedIndex();
         orederidlist.getItems().remove(pos);
         listdod.getItems().remove(pos);
         dresslist.getItems().remove(pos);
         try{
             stmt=con.prepareStatement("update mesurement set stat=2 where orderid=?");
             stmt.setInt(1,Integer.parseInt(selected));
             stmt.executeUpdate();
         }
         catch(Exception exp)
         {
             exp.printStackTrace();
         }
     }
    }

    @FXML
    void recivedall(ActionEvent event) {
        try{
            String lst[] = orederidlist.getItems().toArray(new String[0]);
            for(String str:lst) {
                stmt = con.prepareStatement("update mesurement set stat=2 where orderid=?");
                stmt.setInt(1, Integer.parseInt(str));
                stmt.executeUpdate();
            }
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setHeaderText("Successfully Received All");
            al.showAndWait();
            listdod.getItems().clear();
            orederidlist.getItems().clear();
            dresslist.getItems().clear();
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
    }
   Connection con = null;
   PreparedStatement stmt =null;
    @FXML
    void initialize() {
        try {
            con = mysqlcon.doConnect();
            stmt = con.prepareStatement("select wname from workerlist");
            ResultSet res = stmt.executeQuery();
            while(res.next())
            {
                wname.getItems().add(res.getString("wname"));
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }

    }

}
