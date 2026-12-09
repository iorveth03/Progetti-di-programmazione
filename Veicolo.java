package s;

public abstract class Veicolo {
               
	     private String marca;
	     private String modello;
	     private String targa;
	     private double costoGiornaliero;
	     
	     public Veicolo (String marca, String modello, String targa, double costoGiornaliero) {
	    	 this.marca=marca;
	    	 this.modello=modello;
	    	 this.targa=targa;
	    	 this.costoGiornaliero=costoGiornaliero;
	     }
	     
	     public String getmarca(){
	    	 return marca;
	     }
	     
	     public String setmarca(String marca){
	    	 return this.marca=marca;
	     }
	     
	     public String getmodello(){
	    	 return modello;
	     }
	     public String setmodello(String modello){
	    	 return this.modello=modello;
	     }
	     
	     public String gettarga(){
	    	 return targa;
	     }
	     
	     public String settarga(String targa){
	    	 return this.targa=targa;
	     }
	     
	     public double getcostoGiornaliero(){
	    	 return costoGiornaliero;
	     }
	     
	     public double setcostoGiornaliero(double costoGiornaliero){
	    	 return this.costoGiornaliero=costoGiornaliero;
	     }
	     abstract void calcolaCosto(int giorni);
}
