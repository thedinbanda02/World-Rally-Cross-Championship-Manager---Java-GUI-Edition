package com.example.rallycrossinterface;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.*;;
import java.util.Objects;
import java.util.Scanner;

public class DDDView {

    @FXML
    private TextField dddname;
    @FXML
    private Label dddrecordlable;
    @FXML
    private Label dddlable;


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
    public void dddsubmit()  {
        dddlable.setText("Name the driver you want to delete");
        dddrecordlable.setText("");

        if(dddname.getText().toString().isEmpty()){
            dddrecordlable.setText("Please enter a driver's name");
        }
        else {
            String searchtearm = (dddname.getText()).toUpperCase();

            String filepath = "driverdetails.txt";
            String tempfile = "temp.txt";
            File oldfile = new File(filepath);
            File newfile = new File(tempfile);
            String name = "";
            String age = "";
            String car = "";
            String team = "";
            String dcp = "";
            try{
                FileWriter writer = new FileWriter(tempfile,true);
                BufferedWriter bufferedWriter = new BufferedWriter(writer);
                reader = new Scanner(new File(filepath));
                reader.useDelimiter("[,\n]");

                while (reader.hasNext()){
                    name = reader.next();
                    age = reader.next();
                    car = reader.next();
                    team = reader.next();
                    dcp = reader.next();

                    if(!(Objects.equals(name, searchtearm))){
                        bufferedWriter.write(name+","+age+","+car+","+team+","+dcp);
                        bufferedWriter.write("\n");
                    }
                    else {
                        dddrecordlable.setText(name+","+age+","+car+","+team+","+dcp);
                        dddlable.setText("Successfully deleted");
                    }

                }
                reader.close();
                bufferedWriter.flush();
                bufferedWriter.close();
                oldfile.delete();
                File dump = new File(filepath);
                newfile.renameTo(dump);
                dddname.clear();
            }catch (Exception e){
                System.out.println("something went wrong");
            }
        }

    }
}


