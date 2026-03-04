package com.klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import com.klu.service.Course;

import java.util.List;
@Component
public class Student 
{
@Autowired
Course c1;
@Value("1234")	
 int sid;
@Value("venki")
String sname;
@Value("M")
char gender;
@Value("98.56")
float marks;
@Value("77.9")
double avgmarks;
@Value("TRUE")
boolean active;
@Value("#{'c-lang,java,python'.split(',')}")
List<String> fsubjects;


public void display()
{
	System.out.println("Student Details are:");
	System.out.println("id:"+sid);
	System.out.println("name:"+sname);
	System.out.println("gender:"+gender);
	System.out.println("marks:"+marks);
	System.out.println("average marks:"+avgmarks);
	System.out.println("Activeness about student is:"+active);
	System.out.println("interested subjects are:"+fsubjects);
	System.out.println("course name is:"+c1.getCourseName());


}
}
