import java.util.Scanner;

import edu.uwm.cs251.Rational;

public class FracCalc {

	public static void main(String[] args) {
		try (Scanner s = new Scanner(System.in)) {
			while (true) {
				System.out.println("Type a fraction an operation (e.g. '+') and another fraction: ");
				System.out.println(Rational.fromString(s.next()));
			} // end while true
		} // end try w/ scanner
	} // end main
	
}
