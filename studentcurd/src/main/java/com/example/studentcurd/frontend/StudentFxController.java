/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.studentcurd.frontend;


import com.example.studentcurd.model.Student;

import com.example.studentcurd.frontend.model.StudentFx;
import com.example.studentcurd.model.Student;
import com.example.studentcurd.repository.StudentRepository;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import java.util.Optional;


import javafx.scene.control.cell.PropertyValueFactory;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component // Mark this as a Spring component
public class StudentFxController {

    // Inject the repository directly
    private final StudentRepository studentRepository;

    @FXML private TextField nameField;
    @FXML private TextField majorField;
    @FXML private TextField gradeField;
    @FXML private TableView<StudentFx> studentTable;
    @FXML private TableColumn<StudentFx, Long> idColumn;
    @FXML private TableColumn<StudentFx, String> nameColumn;
    @FXML private TableColumn<StudentFx, String> majorColumn;
    @FXML private TableColumn<StudentFx, String> gradeColumn;

    // Constructor-based injection
    public StudentFxController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        majorColumn.setCellValueFactory(new PropertyValueFactory<>("major"));
        gradeColumn.setCellValueFactory(new PropertyValueFactory<>("grade"));

        studentTable.getSelectionModel().selectedItemProperty().addListener(
            (obs, oldSelection, newSelection) -> {
                if (newSelection != null) {
                    nameField.setText(newSelection.getName());
                    majorField.setText(newSelection.getMajor());
                    gradeField.setText(newSelection.getGrade());
                }
            });

        loadStudents();
    }

    @FXML
    private void addStudent() {
        Student student = new Student();
        student.setName(nameField.getText());
        student.setMajor(majorField.getText());
        student.setGrade(gradeField.getText());
        studentRepository.save(student);
        
        loadStudents();
        clearFields();
    }

    @FXML
    private void updateStudent() {
        StudentFx selected = studentTable.getSelectionModel().getSelectedItem();
        if (selected == null) return;

        Optional<Student> optionalStudent = studentRepository.findById(selected.getId());
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setName(nameField.getText());
            student.setMajor(majorField.getText());
            student.setGrade(gradeField.getText());
            studentRepository.save(student);
            
            loadStudents();
            clearFields();
        }
    }

   @FXML
private void deleteStudent() {
    // الخطوة 1: احصل على الطالب المحدد من الجدول
    StudentFx selectedStudent = studentTable.getSelectionModel().getSelectedItem();

    // الخطوة 2: تأكد من أن المستخدم قد اختار طالبًا بالفعل
    if (selectedStudent == null) {
        // إظهار رسالة خطأ بسيطة إذا لم يتم تحديد أي شيء
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("لم يتم التحديد");
        alert.setHeaderText(null);
        alert.setContentText("الرجاء تحديد الطالب الذي ترغب في حذفه أولاً.");
        alert.showAndWait();
        return; // الخروج من الدالة لأن لا شيء للحذف
    }

    // الخطوة 3: إنشاء نافذة التأكيد
    Alert confirmationAlert = new Alert(Alert.AlertType.CONFIRMATION);
    confirmationAlert.setTitle("تأكيد الحذف");
    confirmationAlert.setHeaderText("هل أنت متأكد من رغبتك في حذف الطالب؟");
    confirmationAlert.setContentText(selectedStudent.getName() + " (ID: " + selectedStudent.getId() + ")");

    // الخطوة 4: إظهار النافذة وانتظار قرار المستخدم
    Optional<ButtonType> result = confirmationAlert.showAndWait();

    // الخطوة 5: التحقق مما إذا كان المستخدم قد ضغط على "OK"
    if (result.isPresent() && result.get() == ButtonType.OK) {
        // إذا ضغط المستخدم "OK"، قم بتنفيذ عملية الحذف
        studentRepository.deleteById(selectedStudent.getId());
        
        // أعد تحميل البيانات في الجدول وامسح الحقول
        loadStudents();
        clearFields();
    }
    // إذا ضغط المستخدم "Cancel" أو أغلق النافذة، لن يحدث شيء
}


    @FXML
    private void loadStudents() {
        List<Student> backendStudents = studentRepository.findAll();
        
        List<StudentFx> fxStudents = backendStudents.stream()
                .map(s -> new StudentFx(s.getId(), s.getName(), s.getMajor(), s.getGrade()))
                .collect(Collectors.toList());

        ObservableList<StudentFx> studentList = FXCollections.observableArrayList(fxStudents);
        studentTable.setItems(studentList);
    }

    private void clearFields() {
        nameField.clear();
        majorField.clear();
        gradeField.clear();
        studentTable.getSelectionModel().clearSelection();
    }
}

