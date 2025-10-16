/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication2;

/**
 *
 * @author Dell
 */
public class Person {
    private String Name;
    private double Salary;
    private Boolean  Is_working;
    private double  Monthly_expenses;
    private final  double Default_salary=1000;
    public Person(String name){
        this.Name=name;
        this.Monthly_expenses=0;
        this.Salary=0;
        this.Is_working=false;
    }
    public Person(String name,double salary, Boolean working,double monthly){
        this.Name=name;
        if(working==false){
            this.Salary=0;  
            
        }
         
        if(working==true&&salary<=0){
            this.Salary=this.Default_salary;
          
        }
         if(working==true&&salary>0){
            this.Salary=salary;
           
        }
    if(monthly>=0){
        this.Monthly_expenses=monthly;    
    }
    else
    {
         this.Monthly_expenses=0;  
    }
     this.Is_working=working;
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public double getSalary() {
        
        return Salary;
    }

    public void setSalary(double Salary) {
        if(Salary>0&&this.Is_working==true)
        this.Salary = Salary;
        if(this.Is_working==false){
//            this.Salary=0;
          System.out.println("Something wrong");// or mmkn a3ml this.Salary=0;
        }
        if(Salary<=0&&this.Is_working==true){
            this.Salary=this.Default_salary;
        }
     
    }
    
    public void setIs_working(Boolean Is_working) {
      if(Is_working){
          
          this.Salary=this.Default_salary;
      }
      else{
 
         this.Salary=0;
                
      }
      this.Is_working=Is_working;
    }
      

    public Boolean getIs_working() {
        return Is_working;
    }

   
    public double getMonthly_expenses() {
        return Monthly_expenses;
    }

    public void setMonthly_expenses(double Monthly_expenses) {
        if(Monthly_expenses>=0){
        this.Monthly_expenses = Monthly_expenses;
    }
        else{
            System.out.println("Invalid");
        }
    }
    public double net_income(){
        double k;
        k=this.Salary-this.Monthly_expenses;
        return k;

    }

  
    
    
    
}
