package p1;

public class P1_main {
	public static void main(String[] args) {
		int wuerfel = (int) Math.ceil(Math.random()*6);
		if (wuerfel==4) {
			System.out.println("Gewonnen!");
			
		}
	}
}
