package lk.ijse.cmjdpos;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;


public class CustomerController implements Initializable {

    @FXML
    private TextArea customerAddressTextArea;

    @FXML
    private TextField customerEmailTextFiled;

    @FXML
    private TextField customerIdTextField;

    @FXML
    private TextField customerNameTextField;

    @FXML
    private TextField customerPhoneTextField;

    @FXML
    private Button customerSaveBtn;
    
    @FXML
    private TableView<Customer> customerTbl;
    
    @FXML
    private TableColumn<Customer, Integer> customerIdCol;
    
    @FXML
    private TableColumn<Customer, String> customerNameCol;
    
    @FXML
    private TableColumn<Customer, String> customerPhoneCol;
    
    @FXML
    private TableColumn<Customer, String> customerEmailCol;
    
    @FXML
    private TableColumn<Customer, String> customerAddressCol;
    
    
    final String CUSTOMER_ID_REGEX = "^[0-9]+$";
    final String CUSTOMER_NAME_REGEX = "^[A-Za-z][A-Za-z .'-]{1,98}[A-Za-z.]$";
    final String CUSTOMER_PHONE_REGEX = "^(?:(?:\\+94|94)|0)(?:7[0-8][0-9]{7}|[1-9][0-9]{8})$";
    final String CUSTOMER_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
        customerIdCol.setCellValueFactory(new PropertyValueFactory<>("id"));
        customerNameCol.setCellValueFactory(new PropertyValueFactory<>("name"));
        customerPhoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));
        customerEmailCol.setCellValueFactory(new PropertyValueFactory<>("email"));
        customerAddressCol.setCellValueFactory(new PropertyValueFactory<>("address"));
        
        loadCustomerTbl();
    }
    
    @FXML
    void clickSaveCustomerBtn(ActionEvent event) {
        try {
            
            String name = customerNameTextField.getText().trim();
            String phone = customerPhoneTextField.getText().trim();
            String email = customerEmailTextFiled.getText().trim();
            String address = customerAddressTextArea.getText().trim();

            if(!name.matches(CUSTOMER_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Name!").show();
            } else if (!phone.matches(CUSTOMER_PHONE_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Phone!").show();
            } else if(!email.matches(CUSTOMER_EMAIL_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Email!").show();
            } else {
            
                final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
                final String DB_USERNAME = "root"; // admin, Admin
                final String DB_PASSWORD = "ijse";

                Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

                // INSERT INTO customer(name, phone, email, address) VALUES("Kavindu", "0765544422", "kavindu@ijse.lk", "Panadura")
                String sql = "INSERT INTO customer(name, phone, email, address) VALUES(?, ?, ?, ?)";

                PreparedStatement ptsm = connection.prepareStatement(sql);

                ptsm.setString(1, name);
                ptsm.setString(2, phone);
                ptsm.setString(3, email);
                ptsm.setString(4, address);

                int result = ptsm.executeUpdate();

                if(result > 0) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer saved successfully!").show();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
                
            }
        } catch(Exception e) {
           // Handle in this way
           e.printStackTrace();
           new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    
    private void loadCustomerTbl() {
        try {
            
            ArrayList<Customer> customerList =  new ArrayList<Customer>();
            
            final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
            final String DB_USERNAME = "root"; // admin, Admin
            final String DB_PASSWORD = "ijse";
            
            Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
            
            String sql = "SELECT * FROM customer";
            
            PreparedStatement ptsm = connection.prepareStatement(sql);
            
            ResultSet r = ptsm.executeQuery(); // SELECT -> executeQuery()
            
            while(r.next()) {
                Customer c = new Customer(
                        r.getInt("id"), 
                        r.getString("name"), 
                        r.getString("phone"), 
                        r.getString("email"), 
                        r.getString("address")
                );
                
                customerList.add(c);
            }
            
            ObservableList<Customer> obList = FXCollections.observableArrayList(customerList);
            customerTbl.setItems(obList);
            
        } catch(Exception e) {
           e.printStackTrace();
           new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    @FXML
    void clickSearchBtn(ActionEvent event) {
        try {
        
            String id = customerIdTextField.getText();
            
            if(!id.matches(CUSTOMER_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Id!").show();
            } else {
                
                int cusId = Integer.parseInt(id);
                
                final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
                final String DB_USERNAME = "root"; // admin, Admin
                final String DB_PASSWORD = "ijse";

                Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

                String sql = "SELECT * FROM customer WHERE id=?";

                PreparedStatement ptsm = connection.prepareStatement(sql);
                
                ptsm.setInt(1, cusId);
                
                ResultSet r = ptsm.executeQuery();
                
                if(r.next()) {
                    String cname = r.getString("name");
                    String cphone = r.getString("phone");
                    String cemail = r.getString("email");
                    String caddress = r.getString("address");
                    
                    customerNameTextField.setText(cname);
                    customerPhoneTextField.setText(cphone);
                    customerEmailTextFiled.setText(cemail);
                    customerAddressTextArea.setText(caddress);
                }
                
            }
            
        } catch(Exception e) {
           e.printStackTrace();
           new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    
    @FXML
    void clickResetBtn(ActionEvent event) {
        clearnCustomerForm();
    }
    
    private void clearnCustomerForm() {
        customerIdTextField.setText("");
        customerNameTextField.setText("");
        customerPhoneTextField.setText("");
        customerEmailTextFiled.setText("");
        customerAddressTextArea.setText("");
    }
    
    @FXML
    void clickUpdateCustomer(ActionEvent event) {
        try {
            
            String idc = customerIdTextField.getText().trim();
            int id = Integer.parseInt(idc);
            
            String name = customerNameTextField.getText().trim();
            String phone = customerPhoneTextField.getText().trim();
            String email = customerEmailTextFiled.getText().trim();
            String address = customerAddressTextArea.getText().trim();

            if(!name.matches(CUSTOMER_NAME_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Name!").show();
            } else if (!phone.matches(CUSTOMER_PHONE_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Phone!").show();
            } else if(!email.matches(CUSTOMER_EMAIL_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid Email!").show();
            } else {
            
                final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
                final String DB_USERNAME = "root"; // admin, Admin
                final String DB_PASSWORD = "ijse";

                Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

                // UPDATE customer SET name=?, phone=?, email=?, address=? WHERE id=?
                String sql = "UPDATE customer SET name=?, phone=?, email=?, address=? WHERE id=?";

                PreparedStatement ptsm = connection.prepareStatement(sql);

                ptsm.setString(1, name);
                ptsm.setString(2, phone);
                ptsm.setString(3, email);
                ptsm.setString(4, address);
                ptsm.setInt(5, id);

                int result = ptsm.executeUpdate();

                if(result > 0) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer updated successfully!").show();
                    loadCustomerTbl();
                    clearnCustomerForm();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
                
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
    @FXML
    void clickDeleteCustomer(ActionEvent event) {
        try {
            
            String idc = customerIdTextField.getText().trim();
            
            if(!idc.matches(CUSTOMER_ID_REGEX)) {
                new Alert(Alert.AlertType.ERROR, "Invalid ID!").show();
            } else {
                
                int id = Integer.parseInt(idc);
            
                final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
                final String DB_USERNAME = "root"; // admin, Admin
                final String DB_PASSWORD = "ijse";

                Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);

                // DELETE FROM customer WHERE id=?
                String sql = "DELETE FROM customer WHERE id=?";

                PreparedStatement ptsm = connection.prepareStatement(sql);

                ptsm.setInt(1, id);

                int result = ptsm.executeUpdate();

                if(result > 0) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer deleted successfully!").show();
                    loadCustomerTbl();
                    clearnCustomerForm();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
                }
                
            }
            
        } catch(Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
}
