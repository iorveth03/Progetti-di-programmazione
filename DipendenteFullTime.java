package s;

public class DipendenteFullTime extends Dipendente {
          double bonus;
          double stipendioFinale;
	DipendenteFullTime(String nome, String cognome, int matricola, double stipendioBase) {
		super(nome, cognome, matricola, stipendioBase);
		
	}

	
	
	
	
	@Override
	void calcolaStipendio() {
		         
	             stipendioFinale=getstipendioBase()+ bonus;
	             System.out.println("Lo stipendio è:" +stipendioFinale);
	             
	}
                   
	
}
