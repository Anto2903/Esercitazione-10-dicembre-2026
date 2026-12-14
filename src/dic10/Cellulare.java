package dic10;

import java.util.Scanner;

//1 ricarica 2 tariffa 3 chiama 4 credito 5 contatore chiamate 6 azzera chiamate 7 spegni
public class Cellulare {
	// variabili private non inizializzate
		private double creditoDisponibile;
		private int chiamateEffettuate;
		private double tariffa;
		private Scanner input = new Scanner(System.in);
		
		// variabili aggiuntive public
		int importo;
		String numero;
		int minuti;
		double costo;
		
		// metodo per la ricarica 1
		public void ricarica () {
			System.out.println("Inserisci l'importo della ricarica: ");
			System.out.println("1. 5 euro");
			System.out.println("2. 10 euro");
			System.out.println("3. 25 euro");
			
			importo = input.nextInt();
			boolean ricaricaEffettuata = false;
			
			switch (importo) {
				case 1:
					creditoDisponibile += 5;
					ricaricaEffettuata = true;
					break;
				case 2:
					creditoDisponibile += 10;
					ricaricaEffettuata = true;
					break;
				case 3:
					creditoDisponibile += 25;
					ricaricaEffettuata = true;
					break;
				default:
					System.out.println("L'importo da te selezionato non è valido. Ritenta!");
					break;
			}
			
			if (ricaricaEffettuata) {
			System.out.println("La ricarica è stata effettuata con successo! Grazie e arrivederci!");
			System.out.println("Il tuo credito disponibile aggiornato è di: " + creditoDisponibile + " euro");
			}
			
		}
		
		// metodo per impostare la tariffa 2
		public void impostaTariffa() {
			System.out.println("Inserisci la tariffa da te desiserata in euro al minuto:");
			tariffa = input.nextDouble();
			
			if (tariffa <= 0) {
				System.out.println("Tariffa non valida!");
				tariffa = 0;
			} else {
				System.out.println("La tua tariffa di " + tariffa + " euro è stata impostata correttamente. Grazie");
			}
		}
		
		// metodo per impostare le chiamate 3
		public void chiama() {
			
			if (creditoDisponibile <=0 || tariffa <= 0) {
				System.out.println("Impossibile effettuare una chiamata. Controlla il tuo credito disponibile o imposta 			un'altra tariffa!");
				return;
			}
			
			System.out.println("Inserisci il numero telefonico che desideri chiamare: ");
			numero = input.nextLine();
			
			input.nextLine();
			
			System.out.println("Inserisci la durata della chiamatta in minuti: ");
			minuti = input.nextInt();
			
			if (minuti <= 0) {
				System.out.println("Durata della chiamata non valida");
				return;
			}
			
			// costo della chiamata
			costo = (tariffa * minuti) / 100;
			chiamateEffettuate++;
			
			System.out.println("Stai chiamando il seguente numero: " + numero);
			
			if (creditoDisponibile < costo) {
				System.out.println("Il tuo credito non è sufficiente per effettuare la chiamata");
				creditoDisponibile = 0;
			} else {
				creditoDisponibile -= costo;
				
				System.out.println("Chiamata terminata, il costo della chiamata è di " + costo + " euro");
			}
			
			System.out.println("Il tuo credito residuo è di " + creditoDisponibile + " euro"); 
		}
		
		// metodo per visualizzare il credito 4
		public void visualizzaCredito() {
			System.out.println("Il tuo credito disponibile è di " + creditoDisponibile + " euro");
		}
		
		// metodo per vidualizzare le chiamate 5
		public void visualizzaChiamate() {
			System.out.println("Hai effettuato un totale di " + chiamateEffettuate);
		}
		
		// metodo per azzerare le chiamate 6
		public void azzeraChiamate() {
			chiamateEffettuate = 0;
			System.out.println("Il tuo registro chiamate è stato svuotato");
		}
		
		// metodo per spegnere il telefono 7
		public void spegniTelefono() {
			System.out.println("Spegnimento dispositivo. Arrivederci!");
		}

}
