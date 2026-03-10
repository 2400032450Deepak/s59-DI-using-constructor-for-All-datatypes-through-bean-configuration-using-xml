package com.klu;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DIUsingConstrctor 
{

 public static void main(String[] args) 
 {
  
  @SuppressWarnings("resource")
  ApplicationContext cont=new ClassPathXmlApplicationContext("beanconfig.xml");
   Student student=cont.getBean("student",Student.class);
   student.display(); 

 }

}