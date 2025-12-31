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
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.*;
import java.net.URL;
import java.time.LocalDate;
import java.util.*;


public class SRRView implements Initializable {

    @FXML
    private DatePicker srrdatepick;

    @FXML
    private ComboBox<String> pickvenue;
    @FXML
    private TableColumn<Driver, String> carcol;

    @FXML
    private TableColumn<Driver, Integer> dcpcol;

    @FXML
    private TableColumn<Driver, String> namecol;

    @FXML
    private AnchorPane srrbutton;

    @FXML
    private Label lable1;

    @FXML
    private Label lable2;

    @FXML
    private TableView<Driver> srrtable;

    @FXML
    private TableColumn<Driver, String> teamcol;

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




    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        pickvenue.setItems(FXCollections.observableArrayList("Nyirád","Höljes","Montalegre","Barcelona","Rīga","Norway"));
    }




    private Scanner reader;
    public void srr() throws IOException {
        try {
            LocalDate racedate = srrdatepick.getValue();
            String raceloca = pickvenue.getValue();


            if (raceloca == null || raceloca.isBlank() || racedate == null) {
                lable1.setText("Please Enter Date And Venue");
            } else {
                String datelocafile = "racedateloca.txt";
                reader = new Scanner(new File(datelocafile));
                List<String> duplicatedate = new ArrayList<>();
                while (reader.hasNext()) {
                    String[] record = reader.nextLine().split(",");
                    duplicatedate.add(record[0]);
                }
                if(duplicatedate.contains(racedate.toString())){
                    lable1.setText("There Is A Race On That Day! Please Pick A Different Date");
                }
                else {


                    FileWriter writer = new FileWriter("racedateloca.txt", true);
                    BufferedWriter bufferedWriter = new BufferedWriter(writer);
                    bufferedWriter.write(racedate + "," + raceloca);
                    bufferedWriter.write("\n");
                    bufferedWriter.close();


                    String driverfile = "driverdetails.txt";
                    reader = new Scanner(new File(driverfile));
                    List<String> duplicatename = new ArrayList<>();

                    while (reader.hasNext()) {
                        String[] record = reader.nextLine().split(",");
                        duplicatename.add(record[0]);
                    }

                    Random random = new Random();
                    String first = duplicatename.get(random.nextInt(duplicatename.size()));
                    duplicatename.remove(first);


                    String second = duplicatename.get(random.nextInt(duplicatename.size()));
                    duplicatename.remove(second);

                    String third = duplicatename.get(random.nextInt(duplicatename.size()));
                    duplicatename.remove(third);


                    List<String> name = new ArrayList<>();
                    List<Integer> age = new ArrayList<>();
                    List<String> car = new ArrayList<>();
                    List<String> team = new ArrayList<>();
                    List<Integer> dcp = new ArrayList<>();


                    reader = new Scanner(new File(driverfile));
                    while (reader.hasNext()) {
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


                    int score;
                    for (int i = 0; i < name.size(); i++) {
                        if (Objects.equals(name.get(i), first)) {
                            score = dcp.get(i);
                            score = score + 10;
                            dcp.set(i, score);
                        }
                        if (Objects.equals(name.get(i), second)) {
                            score = dcp.get(i);
                            score = score + 7;
                            dcp.set(i, score);
                        }
                        if (Objects.equals(name.get(i), third)) {
                            score = dcp.get(i);
                            score = score + 5;
                            dcp.set(i, score);
                        }
                    }

                    reader.close();

                    FileWriter blank = new FileWriter("driverdetails.txt");
                    blank.write("");
                    blank.close();

                    writer = new FileWriter("driverdetails.txt", true);
                    bufferedWriter = new BufferedWriter(writer);

                    ObservableList<Driver> dlist = FXCollections.observableArrayList();
                    for (int i = 0; i < dcp.size(); i++) {
                        Driver d1 = new Driver();
                        d1.setDname(name.get(i));
                        d1.setDage(age.get(i));
                        d1.setDcar(car.get(i));
                        d1.setDteam(team.get(i));
                        d1.setDcp(dcp.get(i));
                        dlist.add(d1);
                        bufferedWriter.write(d1.getDname() + "," + d1.getDage() + "," + d1.getDcar() + "," + d1.getDteam() + "," + d1.getDcp());
                        bufferedWriter.write("\n");
                    }
                    bufferedWriter.close();
                    stfltftable(dlist);
                }

            }
        }
        catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }


    }

    private void stfltftable(ObservableList<Driver> dlist) {
        namecol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dname"));
        carcol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dcar"));
        teamcol.setCellValueFactory(new PropertyValueFactory<Driver,String >("dteam"));
        dcpcol.setCellValueFactory(new PropertyValueFactory<Driver,Integer >("dcp"));

        srrtable.setItems(dlist);
    }


}
