package s;

public class DipendentePartTime extends Dipendente {
               
	 int orelavorate=100;
	 double stipendio;
	DipendentePartTime(String nome, String cognome, int matricola, double stipendioBase) {
		super(nome, cognome, matricola, stipendioBase);

	}
        
	
	
	
	@Override
	void calcolaStipendio() {
		       
		stipendio=(getstipendioBase()/160)* orelavorate;
		System.out.println("Lo stipendio è:" + stipendio);
		
		
		     
		
	}

	
}
