package com.example.rallycrossinterface;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

public class ADDView {

    // fxml fi:id are called
    @FXML
    private TextField dnamefield;
    @FXML
    private TextField dagefield;
    @FXML
    private TextField dteamfield;
    @FXML
    private TextField dcarfield;
    @FXML
    private TextField dcpfield;
    @FXML
    private Label addlable;
    @FXML
    private Button addsubbtn;

    // return to my main page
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

    private Scanner reader;

    // validation of names
    public void addsubmit(ActionEvent event) throws IOException {
        String driverfile = "driverdetails.txt";
        reader = new Scanner(new File(driverfile));
        List<String> duplicatename = new ArrayList<>();
        while (reader.hasNext()) {
            String[] record = reader.nextLine().split(",");
            duplicatename.add(record[0]);
        }
        if(duplicatename.contains(dnamefield.getText().toString().toUpperCase())){
            addlable.setText("Name Already Exists Use A Different Name Please");
        }
        else {
            addname();
        }

    }

    // adding a driver
    private void addname() throws IOException {
        if (dnamefield.getText().toString().isEmpty() ||
                dagefield.getText().toString().isEmpty() ||
                dcarfield.getText().toString().isEmpty() ||
                dteamfield.getText().toString().isEmpty() ||
                dcpfield.getText().toString().isEmpty()) {
            addlable.setText("You have to fill all the Fields in order to save");

        } else {
            try {
                Driver d1 = new Driver();
                d1.setDname((dnamefield.getText()).toUpperCase());
                d1.setDage(Integer.parseInt(dagefield.getText()));
                d1.setDteam((dteamfield.getText()).toUpperCase());
                d1.setDcar((dcarfield.getText()).toUpperCase());
                d1.setDcp(Integer.parseInt(dcpfield.getText()));
                FileWriter writer = new FileWriter("driverdetails.txt", true);
                BufferedWriter bufferedWriter = new BufferedWriter(writer);
                bufferedWriter.write(d1.getDname() + "," + d1.getDage() + "," + d1.getDcar() + "," + d1.getDteam() + "," + d1.getDcp());
                bufferedWriter.write("\n");
                bufferedWriter.close();
                addlable.setText("Saved Successfully");
                dnamefield.clear();
                dagefield.clear();
                dteamfield.clear();
                dcarfield.clear();
                dcpfield.clear();

            } catch (NumberFormatException e) {
                addlable.setText("only enter numbers for 'age' and 'current points'");
            }
        }

    }

}
