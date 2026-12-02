package com.example.javaprojecttailoer.taioler;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.Writer;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ResourceBundle;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

public class WorkerlistController {

    @FXML
    private ResourceBundle resources;

    @FXML
    private URL location;

    @FXML
    private ComboBox<String> spl;

    @FXML
    private TableView<Workerbean> table;

    @FXML
    void Doexport(ActionEvent event){
        Writer wrt=null;
        try {
            File fil = new File("Workerlist.csv");
            fil.createNewFile();
             wrt = new BufferedWriter(new FileWriter(fil));
            wrt.write("Name Adress Mobile Specialisation\n");
            for (Workerbean wk : getRecords()) {
                wrt.write(wk.wname + " " + wk.address + " " + wk.mob + " " + wk.splz + " \n");
            }
            Alert al = new Alert(Alert.AlertType.INFORMATION);
            al.setHeaderText("Sucess fully saved");
            al.showAndWait();
        }
        catch (Exception exp)
        {
            exp.printStackTrace();
        }
        finally {
            try {
                wrt.flush();
                wrt.close();
            }
            catch (Exception exp)
            {
                exp.printStackTrace();
            }
        }

    }
    @FXML
    void doList(ActionEvent event) {
        TableColumn<Workerbean,String> CWname = new TableColumn<Workerbean,String>("Name");
        CWname.setCellValueFactory(new PropertyValueFactory<>("wname"));
        CWname.setMaxWidth(100);

        TableColumn<Workerbean,String> Caddress = new TableColumn<Workerbean,String>("Address");
        Caddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        Caddress.setMaxWidth(100);

        TableColumn<Workerbean,String> cmob = new TableColumn<>("Mobile");
        cmob.setCellValueFactory(new PropertyValueFactory<>("mob"));
        cmob.setMaxWidth(100);

        TableColumn<Workerbean,String> csplz = new TableColumn<>("Specialisation");
        csplz.setCellValueFactory(new PropertyValueFactory<>("splz"));
        csplz.setMaxWidth(100);
        table.getColumns().clear();
        table.getColumns().addAll(CWname,Caddress,cmob,csplz);
        table.setItems(getRecords());


    }
Connection con=null;
    PreparedStatement stmt=null;
ObservableList<Workerbean> getRecords()
    {
        ObservableList<Workerbean> list = FXCollections.observableArrayList();
        try {
            stmt = con.prepareStatement("select * from workerlist where splz like ?");
            stmt.setString(1,"%"+spl.getEditor().getText()+"%");
            ResultSet res = stmt.executeQuery();
            while(res.next())
            {
                Workerbean obj = new Workerbean(res.getString("wname"),res.getString("address"),res.getString("mob"),res.getString("splz"));
                System.out.println(res.getString("wname")+" ");
                list.add(obj);
            }
        }
        catch(Exception exp)
        {
            exp.printStackTrace();
        }
        return list;
    }

    @FXML
    void initialize() {
con = mysqlcon.doConnect();
spl.getItems().addAll("Pant", "Shirt", "Tshirt", "Blazer", "Pajama");

    }

}
