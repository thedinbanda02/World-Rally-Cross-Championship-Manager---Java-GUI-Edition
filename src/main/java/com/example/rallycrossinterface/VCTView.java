package com.example.rallycrossinterface;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.*;
import java.net.URL;
import java.util.*;
import java.util.ArrayList;
import java.util.List;

public class VCTView implements Initializable {

    @FXML
    private TableView<Driver> vcttable;
    @FXML
    private TableColumn<Driver, String> dcar;

    @FXML
    private TableColumn<Driver, Integer> dcp;

    @FXML
    private TableColumn<Driver, String > dname;

    @FXML
    private TableColumn<Driver, String > dteam;


    private Stage stage;
    private Scene scene;
    private Parent root;



    public void switchtomainview(ActionEvent event) throws IOException {
        root = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("main-view.fxml")));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }



    private static Scanner reader;

    public void vct()  {
    try{
        String filepath = "driverdetails.txt";
        reader = new Scanner(new File(filepath));
        reader.useDelimiter("[,\n]");

        List<String> name = new ArrayList<>();
        List<String> car = new ArrayList<>();
        List<String> team = new ArrayList<>();
        List<Integer> dcp = new ArrayList<>();

        List<String> new_name = new ArrayList<>();
        List<String> new_car = new ArrayList<>();
        List<String> new_team = new ArrayList<>();
        List<Integer> new_dcp = new ArrayList<>();

        while(reader.hasNext()){
            Driver d1 = new Driver();
            String[] record = reader.nextLine().split(",");

            d1.setDname(record[0]);
            d1.setDcar(record[2]);
            d1.setDteam(record[3]);
            d1.setDcp(Integer.parseInt(record[4]));

            name.add(d1.getDname());
            car.add(d1.getDcar());
            team.add(d1.getDteam());
            dcp.add(d1.getDcp());

        }

        while(!dcp.isEmpty()){
            for(Integer score:dcp){
                if(score.equals(Collections.max(dcp))){
                    new_dcp.add(score);
                    int i =dcp.indexOf(score);
                    new_name.add(name.get(i));
                    new_car.add(car.get(i));
                    new_team.add(team.get(i));
                    dcp.remove(i);
                    name.remove(i);
                    car.remove(i);
                    team.remove(i);
                    break;
                }
            }
        }


        ObservableList<Driver> dlist = FXCollections.observableArrayList();
        for (int i =0;i<new_dcp.size();i++){
            Driver d1 = new Driver();
            d1.setDname(new_name.get(i));
            d1.setDcar(new_car.get(i));
            d1.setDteam(new_team.get(i));
            d1.setDcp(new_dcp.get(i));

            dlist.add(d1);


        }
        settable(dlist);


    } catch (IOException e) {
        throw new RuntimeException(e);
    }


    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle){

    }

    public void settable(ObservableList<Driver> dlist){
        dname.setCellValueFactory(new PropertyValueFactory<Driver,String >("dname"));
        dcar.setCellValueFactory(new PropertyValueFactory<Driver,String >("dcar"));
        dteam.setCellValueFactory(new PropertyValueFactory<Driver,String >("dteam"));
        dcp.setCellValueFactory(new PropertyValueFactory<Driver,Integer >("dcp"));

        vcttable.setItems(dlist);
    }



}





