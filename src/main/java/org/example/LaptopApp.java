package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LaptopApp
{
    public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
        Laptop laptop = context.getBean("l1", Laptop.class);
        laptop.start();

    }
}
