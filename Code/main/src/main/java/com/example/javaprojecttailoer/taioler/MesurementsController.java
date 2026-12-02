package com.example.javaprojecttailoer.taioler;

import java.io.File;
import java.io.FileInputStream;
import java.net.URL;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Optional;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import javafx.scene.input.KeyEvent;

import static java.sql.Date.valueOf;

public class MesurementsController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ImageView despic;

    @FXML
    private TextField lbill;

    @FXML
    private DatePicker ldate;

    @FXML
    private ComboBox<String> ldress;

    @FXML
    private TextArea lmesarea;

    @FXML
    private TextField lmobile;

    @FXML
    private TextField lpriceper;

    @FXML
    private ComboBox<String> lqty;

    @FXML
    private ComboBox<String> lworker;

    @FXML
    void doClose(ActionEvent event) {
AdminDashbord.stg.close();
    }
    @FXML
    private Button savebutt;
    @FXML
    private Button calbun;

    int oredr_id=0;
    @FXML
    void doNew(ActionEvent event) {
        setDis(false);
        if(savebutt.getText().equals("Save")) {
            doSave();
            savebutt.setText("New");
            return;
        }
        clearall();
        Alert al = new Alert(Alert.AlertType.INFORMATION);
        al.setHeaderText("Please Enter the Details and click on Save");
        al.showAndWait();
        savebutt.setText("Save");
    }
    void clearall()
    {
        lqty.getEditor().clear();
        ldress.getEditor().clear();
        ldate.getEditor().clear();
        lmobile.clear();
        lbill.clear();
        lpriceper.clear();
        lworker.getEditor().clear();
        lmesarea.clear();
    }
String filepath="nopic";
    @FXML
    void doaddworker(ActionEvent event) {
        lworker.getItems().clear();
        try {
            PreparedStatement stm = con.prepareStatement("select wname,splz from workerlist");
            ResultSet res = stm.executeQuery();
            int jas=0;
            while(res.next())
            {
                jas=0;
                String str = res.getString("splz");
                String list[]= str.split(",");
                for(String st:list)
                {
                    if(st.equals(ldress.getValue())) {
                        jas=1;
                        break;
                    }
                }
                if(jas==1)
                {
                    lworker.getItems().add(res.getString("wname"));
                }
            }
        }
        catch(Exception e) {
            e.printStackTrace();
        }
    }
    void doSave() {

        if(lmobile.getText().isEmpty() || lmesarea.getText().isEmpty()||ldress.getEditor().getText().isEmpty()||ldate.getEditor().getText().isEmpty()||lworker.getEditor().getText().isEmpty())
        {
            Alert al =new Alert(Alert.AlertType.ERROR);
            al.setHeaderText("Plz Enter all required fields");
            al.showAndWait();
            return;
        }
        if(lbill.getText().isEmpty())
        {
            Alert al =new Alert(Alert.AlertType.ERROR);
            al.setHeaderText("Plz Calculate bill");
            al.showAndWait();
            return;

        }
        try {
            stmt = con.prepareStatement("insert into mesurement(mobile,dress,pic,dodel,qty,bill,mesurements,worker,doorder,stat) values(?,?,?,?,?,?,?,?,current_date(),?)");
            stmt.setString(1,lmobile.getText());
            stmt.setString(2,ldress.getValue());
            stmt.setString(3,filepath);
            stmt.setDate(4, valueOf(ldate.getValue()));
            stmt.setInt(5,Integer.parseInt(lqty.getValue()));
            stmt.setInt(6,Integer.parseInt(lbill.getText()));
            stmt.setString(7,lmesarea.getText());
            stmt.setString(8,lworker.getValue());
            stmt.setInt(9,1);
            stmt.executeUpdate();
            stmt=con.prepareStatement("select orderid from mesurement");
            ResultSet ress = stmt.executeQuery();
            while(ress.next())
            {
                oredr_id= ress.getInt("orderid");
            }
            stmt = con.prepareStatement("select email,ename from customerlist where mobile=?");
            stmt.setString(1,lmobile.getText());
            ResultSet res = stmt.executeQuery();
            if(res.next())
            {
                SendEmail.SendMail(res.getString("email"),res.getString("ename"),"Congratulations, Your Order Been Has Added","----------------------------------\n" +
                        "          Tailor Shop\n" +
                        "         Bill Receipt\n" +
                        "----------------------------------\n" +
                        "Order ID       : " + oredr_id + "\n" +
                        "Customer Mobile: " + lmobile.getText() + "\n" +
                        "Dress Type     : " + ldress.getValue() + "\n" +
                        "Order Date     : " + ldate.getValue().toString() + "\n" +
                        "----------------------------------\n" +
                        "Quantity       : " + lqty.getValue() + "\n" +
                        "Price per Item : " + lpriceper.getText() + "\n" +
                        "----------------------------------\n" +
                        "Total Bill     : " + lbill.getText() + "\n" +
                        "----------------------------------\n" +
                        "Measurements   : \n" + lmesarea.getText() + "\n" +
                        "----------------------------------\n" +
                        "Thank you for choosing our services!\n" +
                        "----------------------------------");
            }
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setTitle("Sucess");
            al.setHeaderText("Successfully Saved");
            al.showAndWait();
            initialize();
        }
        catch (Exception e)
        {
            Alert al =new Alert(Alert.AlertType.ERROR);
            al.setHeaderText("Order Alredy exists");
            al.showAndWait();
            return;
        }
    }

    @FXML
    private ComboBox<String> oldorder;
    @FXML
    void dopickexit(ActionEvent event) {
        try {
oldorder.getItems().clear();
            oldorder.getItems().add(0,"Pick Existing");
            stmt = con.prepareStatement("Select mesurements,dress from mesurement where mobile=?");
            stmt.setString(1, lmobile.getText());
            ResultSet res = stmt.executeQuery();
            while(res.next())
            {
                oldorder.getItems().add(res.getString("dress")+" "+res.getString("mesurements"));
            }
        }catch(Exception exp){
            exp.printStackTrace();
        }
    }
    @FXML
    void dosel(ActionEvent event) {
        lmesarea.setText(oldorder.getSelectionModel().getSelectedItem());
    }
    @FXML
    void docalculate(ActionEvent event) {
if(lqty.getEditor().getText().isEmpty() || lpriceper.getText().isEmpty())
{
    Alert al =new Alert(Alert.AlertType.ERROR);
    al.setHeaderText("Plz enter Required values");
    al.showAndWait();
}
else {
    int bill = Integer.parseInt(lpriceper.getText())*Integer.parseInt(lqty.getValue());
    lbill.setText(String.valueOf(bill));
}
    }
    @FXML
    private Button upbutt;
    @FXML
    void doupdate(ActionEvent event) {
        setDis(false);
        if(upbutt.getText().equals("Save")) {
            update();
            upbutt.setText("Update");
            return;
        }
        clearall();
        TextInputDialog txtbox = new TextInputDialog();
        txtbox.setHeaderText("Enter Order Id");
        txtbox.setContentText("Enter oreder ID ");
        Optional<String> resu = txtbox.showAndWait();
        oredr_id=Integer.parseInt(resu.get());
        try{
            stmt = con.prepareStatement("select * from mesurement where orderid=?");
            stmt.setInt(1,oredr_id);
            ResultSet ret = stmt.executeQuery();
            if(ret.next())
            {
                lmobile.setText(ret.getString("mobile"));
                lbill.setText(ret.getString("bill"));
                lmesarea.setText(ret.getString("mesurements"));
                lqty.getEditor().setText(ret.getString("qty"));
                lworker.getEditor().setText(ret.getString("worker"));
                ldress.getEditor().setText(ret.getString("dress"));
                ldate.setValue(ret.getDate("dodel").toLocalDate());
                ldate.getEditor().setText(ret.getDate("dodel").toString());
                if(!ret.getString("pic").equals("nopic"))
                    despic.setImage(new Image(new FileInputStream(new File(ret.getString("pic")))));
            }
            else
            {
                return;
            }
        }catch (Exception exp){exp.printStackTrace();}
        upbutt.setText("Save");

    }

    void update()
    {

        try {
            //---------------------------------------------------------------------------------------------------------------------------
            stmt = con.prepareStatement("update mesurement set dress = ?,pic=?,dodel=?,qty=?,bill=?,mesurements=?,worker=? where mobile=? and orderid=?");
            stmt.setString(1,ldress.getValue());
            stmt.setString(2,filepath);
            stmt.setDate(3, Date.valueOf(ldate.getValue()));
            stmt.setInt(4,Integer.parseInt(lqty.getEditor().getText()));
            stmt.setInt(5,Integer.parseInt(lbill.getText()));
            stmt.setString(6,lmesarea.getText());
            stmt.setString(7,lworker.getValue());
            stmt.setString(8,lmobile.getText());
            stmt.setInt(9,oredr_id);
            stmt.executeUpdate();
            System.out.println("Hel");
            stmt = con.prepareStatement("select email,ename from customerlist where mobile=?");
            stmt.setString(1,lmobile.getText());
            ResultSet res = stmt.executeQuery();
            if(res.next())
            {
                SendEmail.SendMail(res.getString("email"),res.getString("ename"),"Yours Details has been updated","----------------------------------\n" +
                        "          Tailor Shop\n" +
                        "         Bill Receipt\n" +
                        "----------------------------------\n" +
                        "Order ID       : " + oredr_id + "\n" +
                        "Customer Mobile: " + lmobile.getText() + "\n" +
                        "Dress Type     : " + ldress.getEditor().getText() + "\n" +
                        "Order Date     : " + ldate.getValue().toString() + "\n" +
                        "----------------------------------\n" +
                        "Quantity       : " + lqty.getEditor().getText() + "\n" +
                        "Price per Item : " + lpriceper.getText() + "\n" +
                        "----------------------------------\n" +
                        "Total Bill     : " + lbill.getText() + "\n" +
                        "----------------------------------\n" +
                        "Measurements   : \n" + lmesarea.getText() + "\n" +
                        "----------------------------------\n" +
                        "Thank you for choosing our services!\n" +
                        "----------------------------------");
            }
            Alert al =new Alert(Alert.AlertType.INFORMATION);
            al.setHeaderText("Sucessfully Updated");
            al.showAndWait();
        }
        catch(Exception exp)
        {
            Alert al =new Alert(Alert.AlertType.ERROR);
            al.setHeaderText("Unable to Update");
            al.showAndWait();
            exp.printStackTrace();
        }
    }
    @FXML
    void douplode(ActionEvent event) {
        try{
            FileChooser fl = new FileChooser();
            File obj = fl.showOpenDialog(null);
            despic.setImage(new Image(new FileInputStream(obj)));
            filepath = obj.getAbsolutePath();

        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
    }
    void setDis(Boolean b)
    {
        lmobile.setDisable(b);
        ldress.setDisable(b);
        ldate.setDisable(b);
        lqty.setDisable(b);
        lpriceper.setDisable(b);
        lbill.setDisable(b);
        oldorder.setDisable(b);
        lmesarea.setDisable(b);
        lworker.setDisable(b);
        uplodebun.setDisable(b);
        calbun.setDisable(b);
        mesbun.setDisable(b);
    }
Connection con = null;
    PreparedStatement stmt =null;

    @FXML
    private Button uplodebun;
    @FXML
    private Button mesbun;
    @FXML
    void initialize() {
        con = mysqlcon.doConnect();
        ldress.getItems().addAll("Pant", "Shirt", "Tshirt", "Blazer", "Pajama");
        lqty.getItems().addAll("1","2","3","4","5");
        oldorder.setPrefSize(150,20);
        oldorder.setMaxSize(150,20);
        lmobile.clear();
        ldress.getEditor().clear();
        ldate.getEditor().clear();
        lqty.getEditor().clear();
        lpriceper.clear();
        lbill.clear();
        oldorder.getItems().clear();
        lmesarea.clear();
        lworker.getItems().clear();
        //--------
        lmobile.setDisable(true);
        ldress.setDisable(true);
        ldate.setDisable(true);
        lqty.setDisable(true);
        lpriceper.setDisable(true);
        lbill.setDisable(true);
        oldorder.setDisable(true);
        lmesarea.setDisable(true);
        lworker.setDisable(true);
        uplodebun.setDisable(true);
        calbun.setDisable(true);
        mesbun.setDisable(true);
    }

}
