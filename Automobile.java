package s;

public class Automobile extends Veicolo {

	int numeroPorte;
	double totale;
	
	public Automobile(String marca, String modello, String targa, double costoGiornaliero) {
		super(marca, modello, targa, costoGiornaliero);
		
	}

	@Override
	void calcolaCosto(int giorni) {
		double totale=giorni*getcostoGiornaliero();
		 System.out.println("Il veicolo" + " "+ getmarca()+ " "+ getmodello()+ " "+ "costa" + " " + totale);
	}
    
	
}
