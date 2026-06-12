package Controller;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hp
 */


import DAO.EnrollmentDAO;
import Models.Enrollment;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;

import javafx.scene.control.Alert;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import javafx.scene.control.cell.PropertyValueFactory;

import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;

public class EnrollmentController implements Initializable {

    @FXML
    private TextField txtEnrollmentId;

    @FXML
    private TextField txtStudentId;

    @FXML
    private TextField txtCourseId;

    @FXML
    private DatePicker dpDate;

    @FXML
    private TableView<Enrollment> tableEnrollments;

    @FXML
    private TableColumn<Enrollment, Integer> colId;

    @FXML
    private TableColumn<Enrollment, Integer> colStudent;

    @FXML
    private TableColumn<Enrollment, Integer> colCourse;

    @FXML
    private TableColumn<Enrollment, LocalDate> colDate;

    private EnrollmentDAO dao = new EnrollmentDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("enrollmentId"));

        colStudent.setCellValueFactory(
                new PropertyValueFactory<>("studentId"));

        colCourse.setCellValueFactory(
                new PropertyValueFactory<>("courseId"));

        colDate.setCellValueFactory(
                new PropertyValueFactory<>("enrollmentDate"));

        loadData();

        tableEnrollments.setOnMouseClicked(event -> {

            Enrollment e =
                    tableEnrollments.getSelectionModel()
                            .getSelectedItem();

            if (e != null) {

                txtEnrollmentId.setText(
                        String.valueOf(e.getEnrollmentId()));

                txtStudentId.setText(
                        String.valueOf(e.getStudentId()));

                txtCourseId.setText(
                        String.valueOf(e.getCourseId()));

                dpDate.setValue(
                        e.getEnrollmentDate());
            }
        });
    }

    @FXML
    private void addEnrollment() {

        if (!validateFields()) {
            return;
        }

        int studentId =
                Integer.parseInt(txtStudentId.getText());

        int courseId =
                Integer.parseInt(txtCourseId.getText());

        if (dao.isDuplicate(studentId, courseId)) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Duplicate Enrollment!");

            return;
        }

        Enrollment e = new Enrollment();

        e.setStudentId(studentId);
        e.setCourseId(courseId);
        e.setEnrollmentDate(dpDate.getValue());

        if (dao.addEnrollment(e)) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Enrollment Added Successfully");

            loadData();
            clearFields();
        }
    }

    @FXML
    private void updateEnrollment() {

        if (!validateFields()) {
            return;
        }

        Enrollment e = new Enrollment();

        e.setEnrollmentId(
                Integer.parseInt(
                        txtEnrollmentId.getText()));

        e.setStudentId(
                Integer.parseInt(
                        txtStudentId.getText()));

        e.setCourseId(
                Integer.parseInt(
                        txtCourseId.getText()));

        e.setEnrollmentDate(
                dpDate.getValue());

        if (dao.updateEnrollment(e)) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Enrollment Updated");

            loadData();
            clearFields();
        }
    }

    @FXML
    private void deleteEnrollment() {

        if (txtEnrollmentId.getText().isEmpty()) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Select Record First");

            return;
        }

        int id =
                Integer.parseInt(
                        txtEnrollmentId.getText());

        if (dao.deleteEnrollment(id)) {

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Enrollment Deleted");

            loadData();
            clearFields();
        }
    }

    @FXML
    public void loadData() {

        ObservableList<Enrollment> list =
                FXCollections.observableArrayList(
                        dao.getAllEnrollments());

        tableEnrollments.setItems(list);
    }

    private boolean validateFields() {

        if (txtStudentId.getText().isEmpty()
                || txtCourseId.getText().isEmpty()
                || dpDate.getValue() == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "Fill All Fields");

            return false;
        }

        return true;
    }

    private void clearFields() {

        txtEnrollmentId.clear();
        txtStudentId.clear();
        txtCourseId.clear();
        dpDate.setValue(null);
    }

    private void showAlert(
            Alert.AlertType type,
            String message) {

        Alert alert = new Alert(type);

        alert.setContentText(message);

        alert.showAndWait();
    }
}
