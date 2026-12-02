package com.example.javaprojecttailoer.taioler;

import java.io.File;
import java.io.FileInputStream;
import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;


public class CustomerEnrolment {

    @FXML
    private ResourceBundle resources;
    @FXML
    private TextField lemail;
    @FXML
    private URL location;

    @FXML
    private TextField laddress;

    @FXML
    private TextField lcity;

    @FXML
    private DatePicker ldate;

    @FXML
    private ComboBox<String> lgender;

    @FXML
    private TextField lmob;

    @FXML
    private TextField lname;

    @FXML
    private ImageView logopic;

    @FXML
    void doEdit(ActionEvent event) {
        try {
            stmt = con.prepareStatement("update customerlist set ename=?,address=?,city=?,gender=?,dob=?,filepath=?,email=? where mobile=?");
            stmt.setString(1,lname.getText());
            stmt.setString(2,laddress.getText());
            stmt.setString(3,lcity.getText());
            stmt.setString(4,lgender.getValue());
            stmt.setDate(5,Date.valueOf(ldate.getValue()));
            stmt.setString(6,filepath);
            stmt.setString(7,lemail.getText());
            stmt.setString(8,lmob.getText());
            stmt.executeUpdate();
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
        Alert al = new Alert(Alert.AlertType.INFORMATION);
        al.setHeaderText("Successfully Updated");
        al.showAndWait();
    }
String filepath="nopic";
    @FXML
    void doEnroll(ActionEvent event) {
        if(!lmob.getText().isEmpty() && !lname.getText().isEmpty() && !laddress.getText().isEmpty() && !lcity.getText().isEmpty() && !lgender.getEditor().getText().isEmpty() && !ldate.getEditor().getText().isEmpty()) {
            try {
                SendEmail.SendMail(lemail.getText(), lname.getText(), "Welcome to Our Tailoring Service!", "Dear " + lname.getText() + ",\n\n"
                        + "Thank you for enrolling in our tailoring service. We are delighted to have you with us.\n"
                        + "We look forward to providing you with the best tailoring experience.\n\n"
                        + "Best regards,\n"
                        + "Your Tailoring Team");
            }catch (RuntimeException exp) {
                Alert alt = new Alert(Alert.AlertType.ERROR);
                alt.setHeaderText("Please enter Valid email");
                alt.showAndWait();
                exp.printStackTrace();
                return;
            }
            try {
                stmt = con.prepareStatement("insert into customerlist values(?,?,?,?,?,?,?,?)");
                stmt.setString(1, lmob.getText());
                stmt.setString(2, lname.getText());
                stmt.setString(3, laddress.getText());
                stmt.setString(4, lcity.getText());
                stmt.setString(5, lgender.getSelectionModel().getSelectedItem());
                stmt.setDate(6, Date.valueOf(ldate.getValue()));
                stmt.setString(7, filepath);
                stmt.setString(8,lemail.getText());
                stmt.executeUpdate();
                Alert al = new Alert(Alert.AlertType.INFORMATION);
                al.setHeaderText("Successfully Enrolled");
                al.showAndWait();
            } catch (SQLException exp) {
                Alert alt = new Alert(Alert.AlertType.ERROR);
                alt.setHeaderText("User already exist");
                alt.showAndWait();
                exp.printStackTrace();
            }
        }
        else {
            Alert alt = new Alert(Alert.AlertType.ERROR);
            alt.setHeaderText("Please enter all the above fields");
            alt.showAndWait();
        }

    }
    @FXML
    void dofetch(ActionEvent event) {
        try {
            stmt = con.prepareStatement("select * from customerlist where mobile=?");
            stmt.setString(1,lmob.getText());
            ResultSet res= stmt.executeQuery();
            if(res.next())
            {
                lname.setText(res.getString("ename"));
                laddress.setText(res.getString("address"));
                lcity.setText(res.getString("city"));
                lgender.getEditor().setText(res.getString("gender"));
                ldate.setValue(res.getDate("dob").toLocalDate());
                ldate.getEditor().setText(res.getString("dob"));
                lemail.setText(res.getString("email"));
                if(!res.getString("filepath").equals("nopic"))
                    logopic.setImage(new Image(new FileInputStream(new File(res.getString("filepath")))));
            }
            else{
                Alert alt = new Alert(Alert.AlertType.ERROR);
                alt.setHeaderText("No Record Found");
                alt.showAndWait();
                doclear(event);
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }

    }
    @FXML
    void douplode(ActionEvent event) {
        FileChooser ch = new FileChooser();
        File fil = ch.showOpenDialog(null);
        try {
            logopic.setImage(new Image(new FileInputStream(fil)));
            filepath=fil.getAbsolutePath();
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
    }
    @FXML
    void doclear(ActionEvent event) {
        lname.clear();
        lmob.clear();
        laddress.clear();
        lcity.clear();
        lgender.getEditor().clear();
        ldate.getEditor().clear();
        lemail.clear();
        try {
            logopic.setImage(new Image(new FileInputStream(new File("/Users/udaysingh/Dropbox/JavaProjectTailoer/src/main/resources/com/example/javaprojecttailoer/Tailerview/pngwing.com.png"))));
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
    }
Connection con =null;
    PreparedStatement stmt =null;
    @FXML
    void initialize() {
        String gender[]={"Male","Female"};
        lgender.getItems().addAll(gender);
        con = mysqlcon.doConnect();
    }

}
