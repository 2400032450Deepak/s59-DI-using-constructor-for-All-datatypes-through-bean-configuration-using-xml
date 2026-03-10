package com.klu;
import java.util.List;
import java.util.Map;
import java.util.Set;
public class Student 
{
 Course c1;
 //primitive data
 int sid;
 String sname;
 String sgender;
 //wrapper class
 Integer sage;
 Float smarks;
 //Array data
 String[] fsubjects;
 //collection Data 
 List<String> sheronames;
 Set<String> sfriends;
 Map<String, Integer> semmarks;
 public Student(Course c1, int sid, String sname, String sgender, Integer sage, Float smarks, String[] fsubjects,
   List<String> sheronames, Set<String> sfriends, Map<String, Integer> semmarks) 
 {
  
  this.c1 = c1;
  this.sid = sid;
  this.sname = sname;
  this.sgender = sgender;
  this.sage = sage;
  this.smarks = smarks;
  this.fsubjects = fsubjects;
  this.sheronames = sheronames;
  this.sfriends = sfriends;
  this.semmarks = semmarks;
 }
 public void display()
 {
  System.out.println("Student Details Are:");
  System.out.println("Id:"+sid);
  System.out.println("Name:"+sname);
  System.out.println("Gender:"+sgender);
  System.out.println("Age:"+sage);
  System.out.println("Marks:"+smarks);
  System.out.println("Student intrested Subects:");
  for(String sub:fsubjects)
  {
   System.out.println(sub);
  }
  System.out.println("Student Favorate heroNames:");
  System.out.println(sheronames);
  System.out.println("Student Close Friends are:");
  System.out.println(sfriends);
  System.out.println("Student Sem wise Marks are:");
  System.out.println(semmarks);
  System.out.println("Student Course Details are:");
  System.out.println(c1.getCourseName()+"\t"+"Duration is:"+c1.getDuration());
   
 }

}