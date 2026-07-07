package mid_Term;

import java.util.Scanner;

public class midterm {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);

System.out.println("How many oz of milk the child drank ?");
double milk = scan.nextDouble();

if (milk >= 6) {
System.out.println("Baby will sleep well for 5 hours");
}
if (milk < 6) {
System.out.println("Baby will not sleep well. So be prepared");
}

}
}