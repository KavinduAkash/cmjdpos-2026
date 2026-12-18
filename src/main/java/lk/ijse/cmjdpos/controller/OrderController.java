package lk.ijse.cmjdpos.controller;

import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import lk.ijse.cmjdpos.DbConnection;

public class OrderController implements Initializable {

    @FXML
    private ComboBox<Integer> customerIdComboBox;
    
    @FXML
    private ComboBox<Integer> itemIdComboBox;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadCustomerComboBox();
        loadItemComboBox();
    }
    
    private void loadCustomerComboBox() {
        List<Integer> customerIdList = new ArrayList<Integer>();
        
        try {
        
            Connection connection = DbConnection.getInstance().getConnection();
            
            String sql = "SELECT * FROM customer";
            
            PreparedStatement pstm = connection.prepareStatement(sql);
            
            ResultSet result = pstm.executeQuery();
            
            while(result.next()) {
                int id = result.getInt("id");
                customerIdList.add(id);
            }
            
            ObservableList<Integer> obList = FXCollections.observableArrayList(customerIdList);
            
            customerIdComboBox.setItems(obList);
        
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    private void loadItemComboBox() {
        List<Integer> itemIdList = new ArrayList<Integer>();
        
        try {
        
            Connection connection = DbConnection.getInstance().getConnection();
            
            String sql = "SELECT * FROM item";
            
            PreparedStatement pstm = connection.prepareStatement(sql);
            
            ResultSet result = pstm.executeQuery();
            
            while(result.next()) {
                int id = result.getInt("id");
                itemIdList.add(id);
            }
            
            ObservableList<Integer> obList = FXCollections.observableArrayList(itemIdList);
            
            itemIdComboBox.setItems(obList);
        
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
}
