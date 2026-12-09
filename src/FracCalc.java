import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
				
				try {
					String[] input = s.next().split(":");
					Long num1 = Long.parseLong(input[0]);
					Long num2 = Long.parseLong(input[1]);
					System.out.println(Rational.gcd(num1, num2));
				} catch (Exception err) {
					System.err.println(err.getClass());
				} // end input try
			} // end while true
		} // end try w/ scanner
	} // end main
	
}
