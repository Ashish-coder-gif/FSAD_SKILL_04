package com.kluniversity;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context = new ClassPathXmlApplicationContext(
                "applicationContext.xml");

        System.out.println("=== Constructor Injection ===");
        Student s1 = (Student) context.getBean("studentConstructor");
        System.out.println(s1);

        System.out.println("\n=== Setter Injection ===");
        Student s2 = (Student) context.getBean("studentSetter");
        System.out.println(s2);

        System.out.println("\n=== Annotation Injection ===");
        StudentAnnotation s3 = (StudentAnnotation) context.getBean("studentAnnotation");
        System.out.println(s3);

        ((ClassPathXmlApplicationContext) context).close();
    }
}