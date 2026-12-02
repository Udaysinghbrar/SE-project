package com.example.javaprojecttailoer.taioler;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;

public class WorkerConsloe {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private TextField laddress;

    @FXML
    private ListView<String> listsep;

    @FXML
    private TextField lmob;

    @FXML
    private TextField lname;

    @FXML
    private TextField lspec;
 String spl = "";
    @FXML
    void donew(ActionEvent event) {
doclear(event);
lspec.clear();
lname.clear();
lmob.clear();
laddress.clear();
    }

    @FXML
    void dosave(ActionEvent event) {
        try {
            stmt = con.prepareStatement("insert into workerlist values(?,?,?,?)");
            stmt.setString(1,lname.getText());
            stmt.setString(2,laddress.getText());
            stmt.setString(3,lmob.getText());
            stmt.setString(4,spl);
            stmt.executeUpdate();
            Alert alt = new Alert(Alert.AlertType.INFORMATION);
            alt.setHeaderText("Sucessfully Added");
            alt.showAndWait();
        }catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    void doclear(ActionEvent event) {
        lspec.clear();
        spl="";
    }

    @FXML
    void doselectitm(MouseEvent event) {
 if(event.getClickCount()==2)
 {
     spl=spl.concat(listsep.getSelectionModel().getSelectedItem().concat(","));
     lspec.setText(spl);
 }
    }

    Connection con =null;
    PreparedStatement stmt =null;
    @FXML
    void initialize() {
        con =mysqlcon.doConnect();
        String splz[]={"Pant", "Shirt", "Tshirt", "Blazer", "Pajama"};
        listsep.getItems().addAll(splz);
        lspec.setText("");
    }

}
