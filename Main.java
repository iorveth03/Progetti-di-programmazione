package s;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              
		 
		  
		  Dipendente [] dipendenti=new Dipendente[2];
		  
		       dipendenti [0]=new DipendenteFullTime ( "Luca",
		    		   "Rossi", 435, 1500
		    		   );
		       dipendenti [1]=new DipendentePartTime ( "Marco",
		    		   "Bianchi", 324, 800
		    		   );
		       
		       for(Dipendente d: dipendenti) {
		    	   
		    	   System.out.println(d.getnome());
		    	   System.out.println(d.getcognome());
		    	   d.calcolaStipendio();
		       }
		  
	}

}
