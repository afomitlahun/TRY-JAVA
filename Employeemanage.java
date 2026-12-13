public class Employeemanage{
    int employee;
        String name;
        double salary;
        Employeemanage(){
         employee=0;
         name="unkown";
         salary=0;
       } 
       Employeemanage(int newEmployee){
         employee=newEmployee;
       } 
   Employeemanage(int newEmployee, String newName,double newSalary ){
         employee=newEmployee;
         name=newName;
         salary=newSalary;
   }
         void increase(double amount){
         salary=salary+amount ;
         }
         void dcrise(double amount){
            if(salary<=amount){
           salary=salary-amount ;
            } else {
                System.out.println("insafishent salery");
            }
         }
         void  display (){
            System.out.println("Employ"+employee);
            System.out.println("name"+name);
            System.out.println("salary"+salary);
            System.out.println("----------------------");
            
         }
         public static void main (String[]args){
           Employeemanage p1=new Employeemanage();
            Employeemanage p2=new Employeemanage(2);
           Employeemanage p3=new Employeemanage(1,":ff",80);
           p3.increase(60);
           p3.dcrise(10);
          p1.display ();
          p2.display ();
          p3.display ();

         }
}