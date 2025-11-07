package h3;

public class H3_main {
	public static void main(String[] args) {
		int max=10, fix=5, wartend=0;
		boolean istVoll=false;
		
		if (fix<max) {
			int diff = max-fix;
			if (wartend<diff) {
				fix += wartend;
				wartend = 0;
				
			} else {
				fix += diff;
				wartend -= diff;
			}
		}
		
		if (fix==max) {
			istVoll=true;
		}
		
		// System.out.println(max + " fix:" + fix + " wartend:" + wartend + " voll:" + istVoll);
	}
}
