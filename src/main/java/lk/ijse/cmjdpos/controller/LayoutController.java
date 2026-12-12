package lk.ijse.cmjdpos.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.AnchorPane;
import lk.ijse.cmjdpos.Cmjdpos;

public class LayoutController implements Initializable {

    @FXML
    private Button customerNavBtn;
    
    @FXML
    private Button itemNavBtn;

    @FXML
    private Button orderNavBtn;
    
    @FXML
    private AnchorPane mainPane;
    
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
    }
    
    @FXML
    void clickCustomerNavBtn(ActionEvent event) throws IOException {
        Parent customerFxml = Cmjdpos.loadFxml("Customer");
        mainPane.getChildren().setAll(customerFxml);
    }

    @FXML
    void clickItemNavBtn(ActionEvent event) throws IOException { 
       Parent itemFxml = Cmjdpos.loadFxml("Item");
       mainPane.getChildren().setAll(itemFxml);
    }

    @FXML
    void clickOrderNavBtn(ActionEvent event) throws IOException {
       Parent orderFxml = Cmjdpos.loadFxml("Order");
       mainPane.getChildren().setAll(orderFxml);
    }
    
}
