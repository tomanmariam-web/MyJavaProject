/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.studentcurd.frontend;


import com.example.studentcurd.StudentCrudApplication;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

import java.io.IOException;

public class FxApplication extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() {
        // Initialize Spring context
        springContext = new SpringApplicationBuilder(StudentCrudApplication.class).run();
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/fxml/student_view.fxml"));
        
        // Let Spring manage the controller instance
        fxmlLoader.setControllerFactory(springContext::getBean);
        
        Parent root = fxmlLoader.load();
        
        stage.setTitle("Student Management");
        stage.setScene(new Scene(root, 600, 400));
        stage.show();
    }

    @Override
    public void stop() {
        // Close the Spring context and exit the application
        springContext.close();
        Platform.exit();
    }
}
