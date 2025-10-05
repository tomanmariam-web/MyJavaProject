/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.studentcurd.frontend.model;

import javafx.beans.property.SimpleLongProperty;
import javafx.beans.property.SimpleStringProperty;

// Represents a Student in the JavaFX TableView
public class StudentFx {
    private final SimpleLongProperty id;
    private final SimpleStringProperty name;
    private final SimpleStringProperty major;
    private final SimpleStringProperty grade;

    public StudentFx(long id, String name, String major, String grade) {
        this.id = new SimpleLongProperty(id);
        this.name = new SimpleStringProperty(name);
        this.major = new SimpleStringProperty(major);
        this.grade = new SimpleStringProperty(grade);
    }

    // Property getters for JavaFX
    public SimpleLongProperty idProperty() { return id; }
    public SimpleStringProperty nameProperty() { return name; }
    public SimpleStringProperty majorProperty() { return major; }
    public SimpleStringProperty gradeProperty() { return grade; }

    // Standard getters
    public long getId() { return id.get(); }
    public String getName() { return name.get(); }
    public String getMajor() { return major.get(); }
    public String getGrade() { return grade.get(); }
}

