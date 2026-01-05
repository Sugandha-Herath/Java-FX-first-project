package controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;

public class SampleController {

    public TextField txtName;
    public TextField txtTP;
    public TextField txtProduct;
    public TextField txtAddress;
    public TableView tblCustomerList;
    public TableColumn colName;
    public TableColumn colTPNum;
    public TableColumn colProduct;
    public TableColumn colAddress;

    ArrayList<Customer> customerArrayList=new ArrayList<>();

    public void btnAddCustomerOnAction(ActionEvent actionEvent) {

        String name = txtName.getText();
        String tpNum = txtTP.getText();
        String product = txtProduct.getText();
        String address = txtAddress.getText();
        Customer customer=new Customer(name,tpNum,product,address);
        customerArrayList.add(customer);
        System.out.println(customerArrayList);



        

    }

    public void btnReloadOnAction(ActionEvent actionEvent) {
        loadTable();



    }
    private void loadTable(){

        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colTPNum.setCellValueFactory(new PropertyValueFactory<>("tpNumber"));
        colProduct.setCellValueFactory(new PropertyValueFactory<>("product"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));

        tblCustomerList.setItems(
                FXCollections.observableArrayList(customerArrayList)
        );
    }
}
