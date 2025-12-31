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
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class UDDView {

    @FXML
    private TextField uddname;
    @FXML
    private Label uddlable;
    @FXML
    private Label recordable;

    @FXML
    private TextField udname;
    @FXML
    private TextField udage;
    @FXML
    private TextField udcar;
    @FXML
    private TextField udteam;
    @FXML
    private TextField uddcp;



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
    public void updateRecord(){
        if(uddname.getText().toString().isEmpty()){
            recordable.setText("Please enter a driver's name");
        }
        else {
            String filepath = "driverdetails.txt";
            String searchtearm = (uddname.getText()).toUpperCase();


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
                        recordable.setText(name+","+age+","+car+","+team+","+dcp);
                        uddlable.setText("Now enter the updated values to the fields");

                    }

                }
                reader.close();
                bufferedWriter.flush();
                bufferedWriter.close();
                oldfile.delete();
                File dump = new File(filepath);
                newfile.renameTo(dump);
                uddname.clear();
            }catch (Exception e){
                System.out.println("something went wrong");
            }
        }

        if(udname.getText().toString().isEmpty()||
                udage.getText().toString().isEmpty()||
                udcar.getText().toString().isEmpty()||
                udteam.getText().toString().isEmpty()||
                uddcp.getText().toString().isEmpty()){
            uddlable.setText("You have to fill all the Fields in order to save");

        }
        else {
            try {
                Driver d1 = new Driver();
                d1.setDname((udname.getText()).toUpperCase());
                d1.setDage(Integer.parseInt(udage.getText()));
                d1.setDteam((udteam.getText()).toUpperCase());
                d1.setDcar((udcar.getText()).toUpperCase());
                d1.setDcp(Integer.parseInt(uddcp.getText()));
                FileWriter writer = new FileWriter("driverdetails.txt",true);
                BufferedWriter bufferedWriter = new BufferedWriter(writer);
                bufferedWriter.write(d1.getDname()+","+d1.getDage()+","+d1.getDcar()+","+d1.getDteam()+","+d1.getDcp());
                bufferedWriter.write("\n");
                bufferedWriter.close();
                uddlable.setText("Saved Updated");
                recordable.setText("");
                udname.clear();
                udage.clear();
                udcar.clear();
                udteam.clear();
                uddcp.clear();
            }
            catch (NumberFormatException e){
                uddlable.setText("only enter numbers for 'age' and 'current points'");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
