/*Create sample class which uses Annotation based wiring.
 * package com.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        Car car = context.getBean(Car.class);
        car.drive();
        
        // Practice JSR annotations.
         AnnotationConfigApplicationContext context =
        new AnnotationConfigApplicationContext(AppConfig.class);

Car car = context.getBean(Car.class);
car.drive();

context.close();


//Create example with Student and Hostel classes using SpEL.
Student student = context.getBean(Student.class);
student.display();
    }
}
*/
//
