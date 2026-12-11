package dic10;

import java.util.Scanner;
//1 ricarica 2 tariffa 3 chiama 4 credito 5 contatore chiamate 6 azzera chiamate 7 spegni
public class CellulareTest {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Cellulare mioCellulare = new Cellulare();
		int scegli;
		
		do {
			System.out.println("--Menù gestore telefonico--");
	    	System.out.println("1 Ricarica");
	    	System.out.println("2 Tariffa");
	    	System.out.println("3 Chiama");
	    	System.out.println("4 Credito");
	    	System.out.println("5 Contatore chiamate");
	    	System.out.println("6 Azzera chiamate");
	    	System.out.println("7 Spegni telefono");
	    	System.out.print("Digita qui la tua scelta: ");
	    	 
	    	scegli = input.nextInt();
	    	
	    	switch (scegli) {
			
			case 1:
				System.out.println("Ricarica credito");
				System.out.println("1 per ricaricare 5 euro");
				System.out.println("2 per ricaricare 10 euro");
				System.out.println("3 per ricaricare 25 euro");
				System.out.print("Seleziona: ");
				int seleziona = input.nextInt();
				mioCellulare.eseguiRicarica();
				break;
			case 2:
				System.out.println("Inserisci la tua tariffa");
				double tariffa = input.nextDouble();
				mioCellulare.impostaTariffa();
				break;
			case 3:
				System.out.println("Inserisci un numero per effettuare una chiamata");
				String numero = input.nextLine();
				System.out.println("Durata della chiamata in minuti: ");
				int minuti = input.nextInt();
				mioCellulare.chiama();
				break;
			case 4:	
				mioCellulare.mostraCredito();
				break;
			case 5:
				mioCellulare.mostraChiamate();
				break;
			case 6:
				mioCellulare.azzeraChiamate();
				break;
			case 7:
				System.out.println("Il tuo telefono si sta spegnendo");
				break;
			default:
				System.out.println("Operazione non riuscita, riprova");
				break;
			}
	    	
		} while(scegli != 7);
	   
		input.close();
		System.exit(0);
	}
}
