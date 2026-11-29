package lk.ijse.cmjdpos;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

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
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
    }
    
    @FXML
    void clickSaveCustomerBtn(ActionEvent event) {
        try {
            
            String name = customerNameTextField.getText();
            String phone = customerPhoneTextField.getText();
            String email = customerEmailTextFiled.getText();
            String address = customerAddressTextArea.getText();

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
        
        } catch(Exception e) {
           // Handle in this way
           e.printStackTrace();
           new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }
    }
    
}
