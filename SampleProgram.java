import java.util.Scanner; 
public class SampleProgram {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
System.out.print("Please enter a value: ");
String output = input.nextLine();

System.out.print("Your value is " + output + ".");
input.close(); 
}
}
