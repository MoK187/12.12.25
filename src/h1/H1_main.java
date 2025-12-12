package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		Bruch b = new Bruch( 8 , 12);
		
		System.out.println(b.zaehler);
		System.out.println(b.nenner);
		
		
	  Bruch a = new Bruch(8, 12);
	  a.shorten();
	 System.out.println("a = " + a.zaehler + "/" + a.nenner); // 2/3

     Bruch e = new Bruch(5, 3);
     Bruch c = new Bruch(15, 9);
	 System.out.println("b == c  " + e.hasSameValueAs(c)); // true

	  Bruch d = new Bruch(4, 3);
	  System.out.println("b == d  " + e.hasSameValueAs(d)); // false
		    }
		

	}
	


