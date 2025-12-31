package com.example.rallycrossinterface;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;


public class VRLView {

    @FXML
    private TableColumn<DateLoca, String> datecol;

    @FXML
    private TableColumn<DateLoca, String> locationcol;

    @FXML
    private TableView<DateLoca> vrltable;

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
    public void vrl() throws FileNotFoundException {

        String datelocafile = "racedateloca.txt";
        reader = new Scanner(new File(datelocafile));

        List<String> date = new ArrayList<>();
        List<String> location = new ArrayList<>();

        while (reader.hasNext()) {
            DateLoca dateloca = new DateLoca();
            String[] record = reader.nextLine().split(",");
            dateloca.setRdate(record[0]);
            dateloca.setRloca(record[1]);

            date.add(dateloca.getRdate());
            location.add(dateloca.getRloca());

        }


        boolean swapped = true;
        int n = date.size();
        while (swapped) {
            swapped = false;
            for (int i = 1; i < n; i++) {
                if (date.get(i - 1).compareTo(date.get(i)) > 0) {
                    String tempdate = date.get(i - 1);
                    String temploca = location.get(i-1);
                    date.set(i - 1, date.get(i));
                    date.set(i, tempdate);
                    location.set(i-1,location.get(i));
                    location.set(i,temploca);
                    swapped = true;
                }
            }
            n--;
        }


        ObservableList<DateLoca> datelocationlist = FXCollections.observableArrayList();
        for (int i =0; i<date.size() ;i++){
            DateLoca dateloca = new DateLoca();
            dateloca.setRdate(date.get(i));
            dateloca.setRloca(location.get(i));

            datelocationlist.add(dateloca);

        }

        settable(datelocationlist);


    }
    public void settable(ObservableList<DateLoca> datelocationlist){
        datecol.setCellValueFactory(new PropertyValueFactory<DateLoca,String >("rdate"));
        locationcol.setCellValueFactory(new PropertyValueFactory<DateLoca,String >("rloca"));

        vrltable.setItems(datelocationlist);
    }

}

