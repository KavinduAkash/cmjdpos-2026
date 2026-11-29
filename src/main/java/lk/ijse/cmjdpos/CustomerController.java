package lk.ijse.cmjdpos;

import java.net.URL;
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
        
        String id = customerIdTextField.getText();
        String name = customerNameTextField.getText();
        String phone = customerPhoneTextField.getText();
        String email = customerEmailTextFiled.getText();
        String address = customerAddressTextArea.getText();
        
        System.out.println("id: " + id + ", name: " + name + ", phone: " + phone + ", email: " + email + ", address: " + address);
    
    }
    
}
