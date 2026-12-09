package s;

public class Motocicletta extends Veicolo {

	
	int cilindrata;
	int durataNoleggio;
	double totale;
	public Motocicletta(String marca, String modello, String targa, double costoGiornaliero) {
		super(marca, modello, targa, costoGiornaliero);
	
	}

	@Override
	void calcolaCosto(int giorni) {
		if(durataNoleggio>=7) {
		totale=getcostoGiornaliero()*giorni;
		System.out.println("Il veicolo" + getmarca()+ getmodello()+ "costa" + " " + totale);
		}
		else {
			totale=getcostoGiornaliero()*giorni;
			System.out.println("Il veicolo" + " "+  getmarca()+ " " + getmodello()+ " "+ "costa" + " " + totale);
		}
			
		
	}
             
	
}
