package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import model.customer;

import java.util.ArrayList;

public class customercontrollere {
    public TextField txtName;
    public TextField txtId;
    public TextField txtAddress;
    public TextField txtCity;
    public Button btnAdd;
    public TableView tblcustomerview;
    public TableColumn colName;
    public TableColumn colCity;
    public TableColumn ColId;
    public TableColumn ColAddress;
    public Button btnLoad;

    ArrayList<customer> customerArrayList=new ArrayList<>();


    public void btnAdd(ActionEvent actionEvent) {
        String userName = txtName.getText();
        System.out.println(userName);

        String City = txtCity.getText();
        System.out.println(City);

        String Id = txtId.getText();
        System.out.println(Id);

        String Address= txtAddress.getText();
        System.out.println(Address);

        customer customer = new customer(userName, City, Id, Address);

        System.out.println("object created:" +customer);
        customerArrayList.add(customer);
        System.out.println("ArrayList:" +customerArrayList);
    }
}