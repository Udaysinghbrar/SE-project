package com.example.javaprojecttailoer.taioler;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import com.example.javaprojecttailoer.HelloApplication;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AdminDashbord {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private Button bun1;

    @FXML
    private Button info;

    @FXML
    private Button lg;
    @FXML
    private Button bun2;

    @FXML
    private Button bun3;

    @FXML
    private Button bun4;

    @FXML
    private Button bun5;

    @FXML
    private Button bun6;

    @FXML
    private Button bun7;

    @FXML
    private Button dounlock;

    @FXML
    private Label ldelivered;

    @FXML
    private TextField lpass;

    @FXML
    private Label lprocess;

    @FXML
    private Label lrecived;

    @FXML
    private PieChart pichart;

    @FXML
    void doEnrollment(ActionEvent event) {
        Stage stage=new Stage();
        try{
        FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/CustomerEnrolmentView.fxml"));
        Scene sc = new Scene(fxmlLoader.load());
        stage.setTitle("Customer Enrolment");
        stage.setScene(sc);
        stage.show();
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }

    }
public static  Stage stg = null;
    @FXML
    void doWorkerlist(ActionEvent event) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("Tailerview/WorkerListView.fxml"));
            Stage stage = new Stage();
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Worker List");
            stage.setScene(sc);
            stage.show();
        }catch (Exception exp)
        {
            exp.printStackTrace();
        }


    }

    @FXML
    void domesureExplore(ActionEvent event) {
        Stage stage=new Stage();
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/MesurementExp.fxml"));
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Measurement Explorer");
            stage.setScene(sc);
            stage.show();

        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }

    @FXML
    void domesurment(ActionEvent event) {
        Stage stage=new Stage();
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/MesureView.fxml"));
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Customer Enrolment");
            stage.setScene(sc);
            stage.show();
            stg=stage;

        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    private Button lock;
    @FXML
    void dolock(ActionEvent event) {
Alert al = new Alert(Alert.AlertType.INFORMATION);
al.setHeaderText("Please Enter The Passcode To Unlock");
al.showAndWait();
    }
    @FXML
    void doorderdelivery(ActionEvent event) {
        Stage stage=new Stage();
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/OrederDeliveryView.fxml"));
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Customer Enrolment");
            stage.setScene(sc);
            stage.show();

        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }

    @FXML
    void doredyproducts(ActionEvent event) {
        Stage stage=new Stage();
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/WorkerReady.fxml"));
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Customer Enrolment");
            stage.setScene(sc);
            stage.show();

        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    void doinfo(ActionEvent event) {

    }
    @FXML
    void dologout(ActionEvent event) {
        Alert al = new Alert(Alert.AlertType.INFORMATION);
        al.setHeaderText("Successfully Logout");
        al.showAndWait();
initialize();
    }


    @FXML
    void doworkercon(ActionEvent event) {
        Stage stage=new Stage();
        try{
            FXMLLoader fxmlLoader=new FXMLLoader(HelloApplication.class.getResource("Tailerview/WorkerConsoleView.fxml"));
            Scene sc = new Scene(fxmlLoader.load());
            stage.setTitle("Customer Enrolment");
            stage.setScene(sc);
            stage.show();

        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    void dounlock(ActionEvent event)
    {
        lock.setDisable(true);
        try {
            stmt = con.prepareStatement("select * from pass");
            ResultSet res = stmt.executeQuery();
            if(res.next())
            {
                if(res.getString("pwd").equals(lpass.getText()))
                {
                    bun1.setDisable(false);
                    bun2.setDisable(false);
                    bun3.setDisable(false);
                    bun4.setDisable(false);
                    bun5.setDisable(false);
                    bun6.setDisable(false);
                    bun7.setDisable(false);
                    lg.setDisable(false);
                    Alert al = new Alert(Alert.AlertType.INFORMATION);
                    al.setHeaderText("Sucessfully Unlocked");
                    al.showAndWait();
                    lpass.clear();
                    flag=true;
                }
                else {
                    Alert al = new Alert(Alert.AlertType.ERROR);
                    al.setHeaderText("Incorrect Password");
                    al.showAndWait();
                }
            }
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
    }
boolean flag = false;
    @FXML
    void dorefresh(ActionEvent event) {
        if(flag) {
            initialize();
            bun1.setDisable(false);
            bun2.setDisable(false);
            bun3.setDisable(false);
            bun4.setDisable(false);
            bun5.setDisable(false);
            bun6.setDisable(false);
            bun7.setDisable(false);
            lg.setDisable(false);
            info.setDisable(false);
        }
        else
        {
            initialize();
        }
    }
Connection con =null;
    PreparedStatement stmt =null;
    @FXML
    void initialize() {
        lock.setDisable(false);
        con = mysqlcon.doConnect();
        int inprocess=0,recived=0,delivred=0;

        try{
            stmt =con.prepareStatement("select * from mesurement");
            ResultSet res = stmt.executeQuery();
            while (res.next())
            {
                if(res.getString("stat").equals("1"))
                {
                    inprocess++;
                } else if (res.getString("stat").equals("2")) {
                    recived++;
                }
                else
                    delivred++;
            }
            int Pant=0, Shirt=0,Tshirt=0, Blazer=0, Pajama=0;
            stmt = con.prepareStatement("select dress from mesurement");
            res = stmt.executeQuery();
            while (res.next())
            {
                if (res.getString("dress").equals("Pant"))
                {
                    Pant++;
                }
                else if (res.getString("dress").equals("Shirt"))
                {
                    Shirt++;
                }
                else if (res.getString("dress").equals("Tshirt"))
                {
                    Tshirt++;
                }
                else if (res.getString("dress").equals("Blazer"))
                {
                    Blazer++;
                }
                else if (res.getString("dress").equals("Pajama"))
                {
                    Pajama++;
                }
            }
            ObservableList<PieChart.Data> data = FXCollections.observableArrayList(new PieChart.Data("Pant",Pant),new PieChart.Data("Shirt",Shirt),new PieChart.Data("Tshirt",Tshirt),new PieChart.Data("Blazer",Blazer),new PieChart.Data("Pajama",Pajama));
            pichart.setData(data);
            ldelivered.setText(String.valueOf(delivred));
            lprocess.setText(String.valueOf(inprocess));
            lrecived.setText(String.valueOf(recived));
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
        bun1.setDisable(true);
        bun2.setDisable(true);
        bun3.setDisable(true);
        bun4.setDisable(true);
        bun5.setDisable(true);
        bun6.setDisable(true);
        bun7.setDisable(true);
        lg.setDisable(true);
        info.setDisable(true);

    }

}
