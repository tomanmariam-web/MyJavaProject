/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.studentcurd; // تأكد من أن هذا هو اسم الباكج الصحيح


import com.example.studentcurd.frontend.FxApplication;
import javafx.application.Application;

/**
 * هذا الكلاس هو نقطة الدخول الجديدة للتطبيق.
 * وظيفته الوحيدة هي تشغيل تطبيق JavaFX.
 */
public class MainLauncher {
    public static void main(String[] args) {
        // هذا السطر سيقوم بتشغيل FxApplication،
        // والذي بدوره سيقوم بتشغيل Spring Boot في الخلفية.
        Application.launch(FxApplication.class, args);
    }
}

