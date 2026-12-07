package com.Spring.Springproject;
import org.springframework.context.support.ClassPathXmlApplicationContext;
/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
    	ClassPathXmlApplicationContext context=new ClassPathXmlApplicationContext("/com/Spring/stconfig/config.xml");
     System.out.println("IOC CREATED");
    }
}
