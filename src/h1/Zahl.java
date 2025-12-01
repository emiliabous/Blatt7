package h1;

public class Zahl {

	boolean even = false;
	boolean small = false;
	boolean positive = false;

	public Zahl(int num) {
		setEven(num);
		setSmall(num);
		setPositive(num);
	}

	public void setEven(int num) {
		if (num % 2 == 0) {
			even = true;
		} else
			even = false;
	}

	public void setSmall(int num) {
		if (num < 100) {
			small = true;
		} else
			small = false;
	}

	public void setPositive(int num) {
		if (num > 0) {
			positive = true;
		} else
			positive = false;
	}
}
