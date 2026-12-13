public class Employ{
    String name;
    int id;
    double salary;
    Employ(String newName,int newId,double newSalary){
        name=newName;
        id=newId;
        salary=newSalary;
    }
    void disply(){
        System.out.println("name:"+name);
        System.out.println("id:"+id);
        System.out.println("salar:"+salary);
    }
    public static void main (String[] args){
      Employ T1 = new Employ("eden",15,87);
      Employ T2 = new Employ("hani",1,7);

      T1.disply();
      T2.disply();
    }
}