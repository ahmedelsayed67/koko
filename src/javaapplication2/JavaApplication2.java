/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author Dell
 */
public class JavaApplication2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Person lol=new Person("ahmed");
      Person koko=new Person("koko",-1000,true,-3000);
      
      System.out.println(koko.getSalary());
      koko.setSalary(2000);
      System.out.println(koko.getSalary());
       System.out.println(koko.getMonthly_expenses());
       
    
     
      lol.setIs_working(true);
      lol.setSalary(5000);
       System.out.println(lol.getSalary());
      
       System.out.println(lol.getMonthly_expenses());
    
    
}}
