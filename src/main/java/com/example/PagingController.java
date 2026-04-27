package com.example;

import java.util.ArrayList;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class PagingController {

    @FXML
    private Label addressField;

    @FXML
    private TextField birthField;

    @FXML
    private TextField birthPlaceField;

    @FXML
    private Label cityField;

    @FXML
    private TextField entryField;

    @FXML
    private TextField idField;

    @FXML
    private TextField motherNameField;

    @FXML
    private TextField nameField;

    @FXML
    private TextField premiumField;

    @FXML
    private TextField salaryField;

    ArrayList<Employee> empList;
    int actual = 0;

    @FXML
    void initialize() {
        System.out.println("init...");
        this.empList = Storage.readContent();
        fillField(0);
    }


    void fillField(int index) {
        Employee emp = this.empList.get(index);
        idField.setText(String.valueOf(emp.getId()));
        nameField.setText(emp.getName());
        motherNameField.setText(emp.getMotherName());
        cityField.setText(emp.getCity());
        addressField.setText(emp.getAddress());
        salaryField.setText(String.valueOf(emp.getSalary()));
        premiumField.setText(String.valueOf(emp.getPremium()));
        entryField.setText(String.valueOf(emp.getEntry()));
        birthField.setText(String.valueOf(emp.getBirth()));
        birthPlaceField.setText(emp.getBirthPlace());
    }


    @FXML
    void onClickNextButton(ActionEvent event) {
        if (actual < this.empList.size() - 1) {
            actual++;
            fillField(actual);
        }
    }

    @FXML
    void onClickPreviousButton(ActionEvent event) {
        if (actual > 0) {
            actual--;
            fillField(actual);
        }
    }

}
