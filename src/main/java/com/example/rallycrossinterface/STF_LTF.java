package com.example.rallycrossinterface;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;



public class STF_LTF {

    @FXML
    private TableView<Driver> stfltftable;

    @FXML
    private TableColumn<Driver, Integer> agecol;

    @FXML
    private TableColumn<Driver, String> carcol;

    @FXML
    private TableColumn<Driver, Integer> dcpcol;

    @FXML
    private Button lff;

    @FXML
    private TableColumn<Driver, String > namecol;

    @FXML
    private Button stf;

    @FXML
    private TableColumn<Driver, String> teamcol;

    @FXML
    private Label stfltflable;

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
    public void lff(ActionEvent event)  {
        stfltflable.setText("These are the records available");
        showtable();
    }

    public void stf(ActionEvent event) {
        stfltflable.setText("Records are successfully saved! ");
        showtable();
    }

    private void showtable(){
        try {
            String filepath = "driverdetails.txt";
            reader = new Scanner(new File(filepath));
            reader.useDelimiter("[,\n]");

            List<String> name = new ArrayList<>();
            List<Integer> age = new ArrayList<>();
            List<String> car = new ArrayList<>();
            List<String> team = new ArrayList<>();
            List<Integer> dcp = new ArrayList<>();

            while(reader.hasNext()){
                Driver d1 = new Driver();
                String[] record = reader.nextLine().split(",");

                d1.setDname(record[0]);
                d1.setDage(Integer.parseInt(record[1]));
                d1.setDcar(record[2]);
                d1.setDteam(record[3]);
                d1.setDcp(Integer.parseInt(record[4]));

                name.add(d1.getDname());
                age.add(d1.getDage());
                car.add(d1.getDcar());
                team.add(d1.getDteam());
                dcp.add(d1.getDcp());

            }


            ObservableList<Driver> dlist = FXCollections.observableArrayList();
            for (int i =0;i<dcp.size();i++){
                Driver d1 = new Driver();
                d1.setDname(name.get(i));
                d1.setDage(age.get(i));
                d1.setDcar(car.get(i));
                d1.setDteam(team.get(i));
                d1.setDcp(dcp.get(i));

                dlist.add(d1);


            }

            settable(dlist);

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

    }

    public void settable(ObservableList<Driver> dlist){
        namecol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dname"));
        agecol.setCellValueFactory(new PropertyValueFactory<Driver,Integer>("dage"));
        carcol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dcar"));
        teamcol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dteam"));
        dcpcol.setCellValueFactory(new PropertyValueFactory<Driver,Integer >("dcp"));

        stfltftable.setItems(dlist);
    }
    }
