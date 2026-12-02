package com.example.javaprojecttailoer.taioler;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class OrederDeliveryPanal {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ListView<String> bill;

    @FXML
    private ListView<String> dress;

    @FXML
    private Label lbill;

    @FXML
    private TextField lmobile;

    @FXML
    private ListView<String> orderid;

    @FXML
    private ListView<String> status;

    @FXML
    void dodeliverall(ActionEvent event) {
     try{
         tbill=0;
         stmt = con.prepareStatement("select * from mesurement where mobile=? and stat=2");
         stmt.setString(1, lmobile.getText());
         ResultSet res = stmt.executeQuery();
         int x=0;
         while (res.next())
         {
             if(status.getItems().get(x).equals("Received")) {
                 status.getItems().remove(x);
                 status.getItems().add(x,"Delivered");
             }
             tbill+=Integer.parseInt(res.getString("bill"));
             x++;
         }
         lbill.setText("Total Bill :".concat(String.valueOf(tbill)));
      stmt = con.prepareStatement("update mesurement set stat=3 where mobile=? and stat=2");
      stmt.setString(1,lmobile.getText());
      stmt.executeUpdate();

      Alert al = new Alert(Alert.AlertType.INFORMATION);
      al.setHeaderText("Successfully delivered");
      al.showAndWait();
      }catch (Exception exp)
     {
       exp.printStackTrace();
     }
    }

    @FXML
    void dofind(ActionEvent event) {
        lbill.setText("Total Bill : ");
        status.getItems().clear();
        dress.getItems().clear();
        bill.getItems().clear();
        orderid.getItems().clear();
        try {
            stmt = con.prepareStatement("select * from mesurement where mobile=? and stat!=3");
            stmt.setString(1, lmobile.getText());
            ResultSet res = stmt.executeQuery();
            while(res.next())
            {
                if(res.getString("stat").equals("1"))
                    status.getItems().add("In Process");
                else
                    status.getItems().add("Received");
                orderid.getItems().add(res.getString("orderid"));
                bill.getItems().add(res.getString("bill"));
                dress.getItems().add(res.getString("dress"));
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
    }
    int tbill = 0;
    @FXML
    void doadd(MouseEvent event) {
        int idx= orderid.getSelectionModel().getSelectedIndex();
        if(!status.getItems().get(idx).equals("Received")) {
            Alert al = new Alert(Alert.AlertType.ERROR);
            al.setHeaderText("Order not received yet");
            al.showAndWait();
            return;
        }
        if(event.getClickCount()==2)
        {
             idx = orderid.getSelectionModel().getSelectedIndex();
            try {
                stmt = con.prepareStatement("update mesurement set stat=3 where orderid=? and stat=2");
                stmt.setString(1,orderid.getSelectionModel().getSelectedItem());
                stmt.executeUpdate();
                status.getItems().remove(idx);
                status.getItems().add(idx,"Delivered");
                tbill +=Integer.parseInt(bill.getItems().get(idx));

                lbill.setText("Total Bill :".concat(String.valueOf(tbill)));
            }catch(Exception exp)
            {
                exp.printStackTrace();
            }
        }

    }
Connection con = null;
    PreparedStatement stmt = null;

    @FXML
    void initialize() {
        con = mysqlcon.doConnect();
    }

}
