package com.example.studentcurd;

// استيراد كلاس الواجهة الرسومية
import com.example.studentcurd.frontend.FxApplication;
import javafx.application.Application;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StudentCrudApplication {

    public static void main(String[] args) {
        // بدلاً من تشغيل سبرينج بوت مباشرة، نقوم بتشغيل تطبيق JavaFX
        // تطبيق JavaFX بدوره سيقوم بتشغيل سبرينج بوت في الخلفية
        Application.launch(FxApplication.class, args);
    }
}

