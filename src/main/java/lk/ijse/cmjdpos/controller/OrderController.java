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
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import lk.ijse.cmjdpos.DbConnection;
import lk.ijse.cmjdpos.model.CartTbl;

public class OrderController implements Initializable {

    @FXML
    private ComboBox<Integer> customerIdComboBox;
    
    @FXML
    private ComboBox<Integer> itemIdComboBox;
    
    @FXML
    private Label customerNameLbl;

    @FXML
    private Label customerPhoneLbl;
    
    @FXML
    private Label customerEmailLbl;
    
    @FXML
    private Label itemNameLbl;

    @FXML
    private Label itemPriceLbl;

    @FXML
    private Label itemQtyLbl;
    
    @FXML
    private TextField orderQtyTextField;
    
    private List<CartTbl> cartList = new ArrayList<CartTbl>();
    
    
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
    
    @FXML
    void selectCustomerIdComboBox(ActionEvent event) {
        try {
            
            int selectedId = customerIdComboBox.getSelectionModel().getSelectedItem();
            
            Connection connection = DbConnection.getInstance().getConnection();
            
            String sql = "SELECT * FROM customer WHERE id=?";
            
            PreparedStatement pstm = connection.prepareStatement(sql);
            
            pstm.setInt(1, selectedId);
            
            ResultSet result = pstm.executeQuery();
            
            if(result.next()) {
                String name = result.getString("name");
                String phone = result.getString("phone");
                String email = result.getString("email");
                
                customerNameLbl.setText(name);
                customerPhoneLbl.setText(phone);
                customerEmailLbl.setText(email);
            } else {
                new Alert(Alert.AlertType.ERROR, "Customer not found!").show();
            }
        
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    @FXML
    void selectItemComboBox(ActionEvent event) {
        try {
            
            int selectedId = itemIdComboBox.getSelectionModel().getSelectedItem();
            
            Connection connection = DbConnection.getInstance().getConnection();
            
            String sql = "SELECT * FROM item WHERE id=?";
            
            PreparedStatement pstm = connection.prepareStatement(sql);
            
            pstm.setInt(1, selectedId);
            
            ResultSet result = pstm.executeQuery();
            
            if(result.next()) {
                
                String name = result.getString("name");
                int qty = result.getInt("qty");
                double unitPrice = result.getDouble("unitPrice");
                
                itemNameLbl.setText(name);
                itemQtyLbl.setText(Integer.toString(qty));
                itemPriceLbl.setText(Double.toString(unitPrice));
                
            } else {
                new Alert(Alert.AlertType.ERROR, "Item not found!").show();
            }
        
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    @FXML
    void clickAddToCart(ActionEvent event) {
        try {
        
            int itemId = itemIdComboBox.getSelectionModel().getSelectedItem();
            String itemName = itemNameLbl.getText();
            double itemPrice = Double.parseDouble(itemPriceLbl.getText());
            int orderQty = Integer.parseInt(orderQtyTextField.getText());
            double total = itemPrice * orderQty;
            
            CartTbl ct = new CartTbl();
            
            ct.setNo(cartList.size() + 1);
            ct.setItemId(itemId);
            ct.setItemName(itemName);
            ct.setOrderQty(orderQty);
            ct.setItemPrice(itemPrice);
            ct.setTotal(total);
            
            cartList.add(ct);
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
}




