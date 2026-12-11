package dic10;

//1 ricarica 2 tariffa 3 chiama 4 credito 5 contatore chiamate 6 azzera chiamate 7 spegni
public class Cellulare {
	// variabili private non inizializzate
	private int creditoDisponibile = 5;
	private int chiamateEffettuate;
	private double tariffa;
	String numero;
	int minuti;
	int importo;
	int sceltaImporto;
	
	// mi creo il metodo per la ricarica, primo step
	public void eseguiRicarica() {
		
		switch (sceltaImporto) {
			case 1:
				importo = 5;
				break;
			case 2:
				importo = 10;
				break;
			case 3:
				importo = 25;
				break;
			default: 
				System.out.println("Importo non valido, ritenta!");
				return;
		}
	}
	
	// metodo tariffa
		public void impostaTariffa() {
		        System.out.print("Tariffa impostata a " + tariffa + " cent/min.");
		}
		
	// metodo chiama
		public void chiama() {
			if (creditoDisponibile <= 0) {
	            System.out.println("Credito insufficiente. Effettuare una ricarica.");
	            return;
	        }

	        if (tariffa <= 0) {
	            System.out.println("Nessuna tariffa impostata.");
	            return;
	        }

	        double costo = (tariffa * minuti) / 100.0; 
	        
	        chiamateEffettuate++;

	        System.out.print("\nChiamata verso il numero " + numero);

	        if (creditoDisponibile >= costo) {
	            creditoDisponibile -= costo;
	            System.out.println("Chiamata terminata correttamente.");
	            System.out.println("Costo chiamata: " + costo + " €");
	            System.out.println("Credito residuo: " + creditoDisponibile + " €");
	        } else {
	            creditoDisponibile = 0;
	            System.out.println("[SMS] Credito insufficiente.");
	            System.out.println("[SMS] Chiamata interrotta e credito azzerato.");
	        }
	    }
	
	// metodo credito
	public void mostraCredito() {
		System.out.println("Il tuo credito disponibile iniziale è di " + creditoDisponibile + " euro. Effettua una 							ricarica");
	}
	
	// metdodo chiamate effettuate
	public void mostraChiamate() {
		System.out.println("Nell'ultimo mese hai effettuato " + chiamateEffettuate + " in totale");
	}
	
	// metodo azzera chiamate
	public void azzeraChiamate() {
		chiamateEffettuate = 0;
		System.out.println("Hai azzerato le tue chiamate");
	}
		
}
