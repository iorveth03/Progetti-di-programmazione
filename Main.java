package s;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              
		Veicolo[] veicoli=new Veicolo[2];
		
		veicoli[0]=new Automobile ( "Fiat",
	    		   "Panda", "dl254", 40
	    		   );
		veicoli[1]=new Motocicletta ( "Honda",
	    		   "Hornet", "rt532", 30
	    		   );
		Scanner scanner=new Scanner (System.in);
		System.out.println("Quanti giorni vuoi noleggiare il veicolo?");
		int giorni=scanner.nextInt();
		scanner.nextLine();
		for(Veicolo d: veicoli) {
			 
			System.out.println(d.getmarca());
			System.out.println(d.getmodello());
			d.calcolaCosto(giorni);
		}
		
	}
        
}
