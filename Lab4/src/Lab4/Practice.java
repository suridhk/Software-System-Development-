package Lab4;

import java.util.Scanner;


public class Practice {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int total = 100;
		 try {

	            String divisor = scanner.nextLine();



	            int result = total / Integer.parseInt(divisor);



	            System.out.println("Result = " + result);

	        }

	        catch (ArithmeticException e) {

	            System.out.println("The entered value was 0.");

	        }

	        catch (NumberFormatException e) {

	            System.out.println("The entered value must be a number.");

	        }

	        scanner.close();

	    }

	}