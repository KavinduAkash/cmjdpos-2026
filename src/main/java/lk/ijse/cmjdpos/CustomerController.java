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
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;


class Customer {
    private int id;
    private String name;
    private String phone;
    private String email;
    private String address;

    public Customer() {
    }

    public Customer(int id, String name, String phone, String email, String address) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Customer{" + "id=" + id + ", name=" + name + ", phone=" + phone + ", email=" + email + ", address=" + address + '}';
    }
}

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
    
    
    final String CUSTOMER_NAME_REGEX = "^[A-Za-z][A-Za-z .'-]{1,98}[A-Za-z.]$";
    final String CUSTOMER_PHONE_REGEX = "^(?:(?:\\+94|94)|0)(?:7[0-8][0-9]{7}|[1-9][0-9]{8})$";
    final String CUSTOMER_EMAIL_REGEX = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
    
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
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
    
}
