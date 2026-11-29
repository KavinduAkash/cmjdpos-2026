package lk.ijse.cmjdpos;

import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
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
            String id = customerIdTextField.getText();
            String name = customerNameTextField.getText();
            String phone = customerPhoneTextField.getText();
            String email = customerEmailTextFiled.getText();
            String address = customerAddressTextArea.getText();

            final String DB_URL = "jdbc:mysql://localhost:3306/cmjdpos";
            final String DB_USERNAME = "root"; // admin, Admin
            final String DB_PASSWORD = "ijse";

            Connection connection = DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        
            // INSERT INTO customer VALUES(1, "Kavindu", "0765544422", "kavindu@ijse.lk", "Panadura")
            String sql = "INSERT INTO customer VALUES(?, ?, ?, ?, ?)";
            
            PreparedStatement ptsm = connection.prepareStatement(sql);
            
            ptsm.setInt(1, Integer.parseInt(id));
            ptsm.setString(2, name);
            ptsm.setString(3, phone);
            ptsm.setString(4, email);
            ptsm.setString(5, address);
            
            int result = ptsm.executeUpdate();
            
            if(result > 0) {
                System.out.println("Customer saved successfully!");
            } else {
                System.out.println("Something went wrong!");
            }
        
        } catch(Exception e) {
           // Handle in this way
           System.out.println("Something went wrong!");
        }
    }
    
}
