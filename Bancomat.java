package s;

import java.util.Scanner;

public class Bancomat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
              double saldo=1000;
              int saldoInEntrata=0;
              int saldoPrelevato=0;
              String operazione;
              Scanner scanner=new Scanner (System.in);
              
              do {
              System.out.println("1:Visualizza saldo");
              System.out.println("2:Deposita denaro");
              System.out.println("3:Preleva denaro");
              System.out.println("4:Esci");
              
              System.out.println("Scegli un operazione");
              operazione=scanner.nextLine();
              
              if (operazione.equals("Visualizza saldo")) {
                         System.out.println("Questo è il tuo saldo"+" "+ saldo);
                                   
              }
              else if (operazione.equals("Deposita denaro")) {
            	  
            	  System.out.println("Quanto vuoi depositare?");
            	  saldoInEntrata=scanner.nextInt();
            	  scanner.nextLine();
            	 
     	            if (saldoInEntrata>0) {
     	            	saldo=saldo+saldoInEntrata;
     	            	System.out.println(saldo);
     	            	
     	            	} else {
     	            		System.out.println("Importo non valido");
            	  }   
            	        
              }
              else if (operazione.equals("Preleva denaro")) {
            	   
            		  System.out.println("Quanto vuoi prelevare?");
            		  saldoPrelevato=scanner.nextInt();
                	  scanner.nextLine();
                	  if (saldoPrelevato<saldo) {
            		  saldo=saldo-saldoPrelevato;
          	         System.out.println(saldo);
            	  }
     	        
	}
              else if (operazione.equals("Esci")) {
      	         System.out.println("Buona giornata");
	}
              }while(!operazione.equals("Esci"));
	}
}
