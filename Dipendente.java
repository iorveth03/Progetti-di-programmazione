package s;

public abstract class Dipendente {
            
	private String nome;
	private String cognome;
	private int matricola;
	private double stipendioBase;
	
	Dipendente(String nome, String cognome, int matricola, double stipendioBase) {
		 
		this.nome=nome;
		this.cognome=cognome;
		this.matricola=matricola;
		this.stipendioBase=stipendioBase;
	}
	
	
	
	   public String getnome(){
		   return nome;
	   }
	   
	   public String setnome(String nome){
		   return this.nome=nome;
	   }
	   
	   public String getcognome(){
		   return cognome;
	   }
	   
	   public String setcognome(String cognome){
		   return this.cognome=cognome;
	   }
	   
	   public int getmatricola(){
		   return matricola;
	   }
	   
	   public int setmatricola(int matricola){
		   return this.matricola=matricola;
	   }
	   
	   
	   public double getstipendioBase(){
		   return stipendioBase;
	   }
	   
	   public double setstipendioBase(double stipendioBase){
		   return this.stipendioBase=stipendioBase;
	   }
	 
	   abstract void calcolaStipendio();
	
}
