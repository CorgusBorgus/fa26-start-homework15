package edu.uwm.cs251;

/**
 * An immutable class representing rational numbers.
 * It can only represent rationals in which both the 
 * numerator and denominator are 32 bit integers, 
 * and the denominator positive.
 */
public final class Rational implements Comparable<Rational> {

	private final int den, num;
	// Data Structure invariant:
	// den must be positive and if num is zero, must be 1.
	// If num is not zero than the gcd of the two
	// must be one.

	/**
	 * Create the rational number n/1.
	 * @param n integer value
	 */
	public Rational(int n) {
		num = n;
		den = 1;
	}

	/**
	 * Return the (positive) greatest common divisor
	 * of two non-negative integers.
	 * If one (or both) are 0, return the largest of the absolute
	 * values of the two numbers.
	 * In other words, return the largest positive number n
	 * such that n divides both a and b.  
	 * For example the GCD of -12 and 18 is 6.
	 * As a special case: the gcd of Long.MIN_VALUE and itself, is itself.
	 * @param a first number
	 * @param b second number
	 * @return GCD of the two arguments
	 */
	public static long gcd(long a, long b) {
		long gcdOut = -1; // Default value, will be overwritten
		
		// Base cases
		if (a == 0) return Math.abs(b);
		if (b == 0) return Math.abs(a);
		if (a == b) {
			if (a == Long.MIN_VALUE)
				return a;
			else
				return Math.abs(a);
		}
		
		int loops = 1;
		
		// To make things fast
		long lowest;
		
		if(a == Long.MIN_VALUE) lowest = b;
		else if(b == Long.MIN_VALUE) lowest = a;
		else lowest = Math.min(Math.abs(a), Math.abs(b));

		for(Long i=lowest; i>0L; i = lowest / loops) {
			if (a%i == 0 && b%i == 0) {
				gcdOut = Math.abs(i);
				break;
			}
			loops += 1;
		}
		
		if(gcdOut == -1) gcdOut = 1;
		if(gcdOut < 1) gcdOut *= -1;
		
		return gcdOut;
	}

	/**
	 * Create the representation of m/n as a rational number.
	 * @param m numerator
	 * @param n denominator, must not be zero
	 * @exception ArithmeticException if m/n cannot be represented as a ration of two ints,
	 * where the denominator is positive.  For example, if n is zero, or if m is 1, and
	 * n is Integer.MIN_VALUE.
	 * 
	 */
	public Rational(int m, int n) {
		this((long)m, (long)n); // let the private constructor handle all the work.
	}

	// Internal constructor so that intermediate computations can get bigger than
	// the size of an int.
	private Rational (long m, long n) {
		if (n==0) throw new ArithmeticException("Denominator cannot be zero of a rational number");
		if (m%2==1 && (int)n == Integer.MIN_VALUE) throw new ArithmeticException("Cannot create fraction with given values!");
		
		if(n < 0) {
			n = -n;
			m = -m;
		}
		
		long gcd = gcd(m, n);
		
		n = n / gcd;
		m = m / gcd;
		
		this.num = Math.toIntExact(m); // will throw ArithmeticException if out of range
		if (this.num == 0) 
			this.den = 1;
		else 
			this.den = Math.toIntExact(n);
	}

	public static final Rational ZERO = new Rational(0,1);
	public static final Rational ONE = new Rational(1,1);
	public static final Rational TWO = new Rational(2,1);
	public static final Rational HALF = new Rational(1,2);

	@Override
	public String toString() {
		return num + "/" + den;
	}

	/**
	 * Return the rational with the given output.
	 * This method should accept strings of the form m/n
	 * so that <code>r.equals(fromString(r.toString())</code> returns true
	 * @param s string, must not be null
	 * @exception IllegalArgumentException if there is no '/' in the string, or the denominator is zero
	 * @exception NumberFormatException if either number is badly formatted
	 * @return rational described by the string
	 * @exception ArithmeticException if the rational number cannot be represented.
	 */
	public static Rational fromString(String s) throws NumberFormatException, ArithmeticException {
		String[] input = s.split("/");
		if(input.length < 2) throw new IllegalArgumentException("Input must contain '/'!");
		Long numIn = Long.parseLong(input[0]);
		Long denIn = Long.parseLong(input[1]);
		
		if (denIn == 0) throw new ArithmeticException("Denominator cannot be 0!");
		
		Rational frac = new Rational(numIn, denIn);
		return frac;
	}

	/**
	 * Convert this rational to its closest double approximation.
	 * @return the closest double approximation
	 */
	public double asDouble() {
		return (double)num / (double)den; // This seems way too simple?
	}

	@Override
	public boolean equals(Object x) {
		// Different types
		if(!(x instanceof Rational)) return false;
		
		// Numerator and Denominator aren't equal
		if(((Rational)x).num != this.num) return false;
		if(((Rational)x).den != this.den) return false;
		
		// They must be equal then
		return true;
	}

	@Override
	public int hashCode() {
		return Double.hashCode(asDouble());
	}

	@Override
	public int compareTo(Rational r) {
		if (this.equals(r)) return 0;
		
		// I don't know how to interpret this function so like... sure?
		
		double thisD = this.asDouble();
		double thatD = r.asDouble();
		
		double diff = thisD - thatD;
		
		if (thisD > thatD) 
			return (int)Math.ceil(diff);
		else
			return (int)Math.floor(diff);
	}

	/**
	 * Return the sum of this rational and the argument.
	 * @param r rational to add, must not be null
	 * @return rational that is the number of this and r.
	 * @exception ArithmeticException if the resulting rational cannot be
	 * represented as m/n where both m and n are ints and n is positive.
	 */
	public Rational add(Rational r) {
		long newDen = ((long)this.den * (long)r.den);
		long newNum = ((long)this.num * (long)r.den) + ((long)r.num * (long)this.den);
		
		long gcd = gcd(newNum, newDen);
		newNum = newNum / gcd;
		newDen = newDen / gcd;
		
		if (newNum > Integer.MAX_VALUE || newDen > Integer.MAX_VALUE) 
			throw new ArithmeticException("New fraction cannot be represented, too precise!");
		
		return new Rational(newNum, newDen);
	}
	
	/** 
	 * Reverses the sign of this rational, returning a negative
	 * rational if positive and a positive rational if negative
	 * @return rational equal to 0 - R, where R is this rational
	 */
	public Rational neg() {
		if(this.num == Integer.MIN_VALUE) throw new ArithmeticException("No equivalent positive number for Integer.MIN_VALUE!");
		return new Rational(-this.num, this.den);
	}
	
	/**
	 * Multiplies this rational with the given rational
	 * @param r The rational to multiply by
	 * @return R * r, where R is this rational and r is the input rational.
	 */
	public Rational mul(Rational r) {
		long newNum = ((long)this.num * (long)r.num);
		long newDen = ((long)this.den * (long)r.den);
		
		long gcd = gcd(newNum, newDen);
		newNum = newNum / gcd;
		newDen = newDen / gcd;
		
		if (newNum > Integer.MAX_VALUE || newDen > Integer.MAX_VALUE) 
			throw new ArithmeticException("New fraction cannot be represented, too precise!");
		
		return new Rational(newNum, newDen);
	}
	
	/**
	 * Takes the multiplicative inverse of this rational.
	 * For example, for a rational r = 2/3, <code>r.inv()</code>
	 * would return a rational equal to 3/2
	 * @return Multiplicative inverse of this rational
	 * @exception ArithmeticException if the numerator is 0
	 */
	public Rational inv() {
		if (this.num == 0) throw new ArithmeticException("New rational would have a denominator of 0!");
		
		return new Rational(this.den, this.num);
	}
}
