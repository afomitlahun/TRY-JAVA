import java.util.Scanner;
public class ArrayInitializing{
public static void main(String[] args){
Scanner input = new Scanner(System.in);
double[] myList = new double[5];
System.out.print("Enter " + myList.length + " values:");
for (int i = 0; i < myList.length; i++){
myList[i] = input.nextDouble();
}
}
}

