package h1;

public class Bruch {
	
	int zaehler;
	int nenner;
	
	public Bruch(int zaehler, int nenner) {
		this.zaehler= zaehler;
		this.nenner= nenner;
	}
		
		private int ggT(int x, int y) {
		    while (y != 0) {              //  wird so oft gemacht bis rest 0 wird        
		        int rest = x % y;         // die rechnung dafür     
		        x = y;                      // umschichten 
		        y = rest;                    // umschichten 
		    }
		    return x;                      // das ist unser ggT
		}

	   
		public void shorten() {
			int kürzen= ggT(zaehler, nenner);
			zaehler= zaehler/ kürzen;
			nenner = nenner/ kürzen; 
			
		}
		public boolean hasSameValueAs(Bruch b) {
			
			if( this.zaehler * b.nenner== b.zaehler * this.nenner) {
			return true;
		}else{
			return false;  
		}
}}
		
	

