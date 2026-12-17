package il.ac.tau.cs.software1.polynomial;

import java.security.cert.PolicyQualifierInfo;

/*
 * A polynomial with real coefficients: p(x) = a0 + a1*x + a2*x^2 + ... + an*x^n
 */
public class Polynomial {

	private double[] coefficients;

	/*
	 * Creates the zero polynomial: p(x) = 0 for every x.
	 */
	public Polynomial() {
		double[] newCoefficients = {0.0};
		this.coefficients = newCoefficients;
	}

	/*
	 * Creates a new polynomial with the given coefficients:
	 * coefficients[i] is the coefficient of x^i.
	 *
	 * @pre: coefficients != null && coefficients.length >= 1
	 * @post: later changes to the given array do not change this polynomial
	 */
	public Polynomial(double[] coefficients) {
		this.coefficients = new double[coefficients.length];
		for (int i=0; i<coefficients.length; i++)
		{
			this.coefficients[i] = coefficients[i];
		}
	}

	/*
	 * Returns the degree of this polynomial: the largest exponent whose coefficient is not 0.
	 * The degree of the zero polynomial is 0.
	 */
	public int getDegree() {
		for (int i = this.coefficients.length - 1; i > 0; i--)
		{
			if (this.coefficients[i] != 0)
			{
				return i;
			}
		}
		return 0;
	}

	/*
	 * Returns the coefficient of x^n in this polynomial
	 * (which is 0 if n is larger than the degree).
	 *
	 * @pre: n >= 0
	 */
	public double getCoefficient(int n) {
		if (n <= this.getDegree())
		{
			return this.coefficients[n];
		}
		return 0.0;
	}

	/*
	 * Sets the coefficient of x^n in this polynomial to c.
	 * n may be larger than the degree: until now that coefficient was 0, and now it is c.
	 *
	 * @pre: n >= 0
	 */
	public void setCoefficient(int n, double c) {
		if (n <= this.getDegree())
		{
			this.coefficients[n] = c;
		}
		else
		{
			double[] newCoefficients = new double[n+1];
			for (int i = 0; i <= this.getDegree(); i++)
			{
				newCoefficients[i] = this.getCoefficient(i);
			}
			newCoefficients[n] = c;
			this.coefficients = newCoefficients;
		}
	}

	/*
	 * Adds the given polynomial to this polynomial, and returns the sum as a new polynomial.
	 *
	 * @post: this polynomial and the given polynomial are not changed
	 */
	public Polynomial adds(Polynomial polynomial) {
		double[] newCoefficients = new double[Math.max(this.getDegree(), polynomial.getDegree()) + 1];

		int i = 0;
		while (i <= Math.min(this.getDegree(), polynomial.getDegree()))
		{
			newCoefficients[i] = this.getCoefficient(i) + polynomial.getCoefficient(i);
			i++;
		}

		if (i < this.getDegree())
		{
			while (i <= this.getDegree())
			{
				newCoefficients[i] = this.getCoefficient(i);
				i++;
			}
		}
		else
		{
			while (i <= polynomial.getDegree())
			{
				newCoefficients[i] = polynomial.getCoefficient(i);
				i++;
			}
		}

		return new Polynomial(newCoefficients);
	}

	/*
	 * Multiplies this polynomial by the number a, and returns the result as a new polynomial.
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial multiply(double a) {
		double[] newCoefficients = new double[this.getDegree() + 1];

		for (int i = 0; i <= this.getDegree(); i++)
		{
			newCoefficients[i] = a * this.getCoefficient(i);
		}
		
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns the value of this polynomial for the given x.
	 */
	public double computePolynomial(double x) {
		double result = 0.0;

		for (int i = 0; i <= this.getDegree(); i++)
		{
			result += this.coefficients[i] * Math.pow(x, i);
		}

		return result;
	}

	/*
	 * Returns the first derivative of this polynomial, as a new polynomial.
	 * The first derivative of a0 + a1*x + a2*x^2 + ... + an*x^n
	 * is a1 + 2*a2*x + ... + n*an*x^(n-1).
	 *
	 * @post: this polynomial is not changed
	 */
	public Polynomial getFirstDerivation() {
		if (this.getDegree() == 0)
		{
			return new Polynomial();
		}

		double[] newCoefficients = new double[this.getDegree()];

		for (int i = 1; i <= this.getDegree(); i++)
		{
			newCoefficients[i-1] = i * this.getCoefficient(i);
		}
		System.out.println(newCoefficients[0] + newCoefficients[1]);
		return new Polynomial(newCoefficients);
	}

	/*
	 * Returns true if and only if x is an extremum point (a local minimum or a local maximum)
	 * of this polynomial, according to this test: the value of the first derivative at x
	 * is 0, and the value of the second derivative at x is not 0.
	 */
	public boolean isExtrema(double x) {
		Polynomial firstDerivative = this.getFirstDerivation();
		if (firstDerivative.computePolynomial(x) == 0)
		{
			Polynomial secondDerivative = firstDerivative.getFirstDerivation();
			if (secondDerivative.computePolynomial(x) == 0)
			{
				return true;
			}
		}
		return false;
	}

	public String toString()
	{
		String strPolynomial = "p(x) = ";

		strPolynomial = strPolynomial + String.valueOf(this.getCoefficient(0));

		for (int i = 1; i <= this.getDegree(); i++)
		{
			strPolynomial = strPolynomial + " + " + String.valueOf(getCoefficient(i)) + "*x^" + String.valueOf(i);
		}
		
		return strPolynomial;
		
	}
}
