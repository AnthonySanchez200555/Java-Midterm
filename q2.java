package mid_Term;

import java.util.Scanner;

public class q2 {
public static void main(String[] args) {
Scanner input = new Scanner(System.in);
        
System.out.println("Enter the price of the sale item:");
double price = input.nextDouble();
        
System.out.println("Enter the state to be shipped:");
String state = input.next();

double tax = 0;

if(state.equals("TX")) {
tax = 1.25;
}
else if(state.equals("LA")) {
tax = 1.25;
}
else if(state.equals("CA")) {
tax = 3.25;
}
else {
tax = 0.50;
}

System.out.println(tax);
}
}