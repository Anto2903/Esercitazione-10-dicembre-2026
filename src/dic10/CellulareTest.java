package dic10;

import java.util.Scanner;
//1 ricarica 2 tariffa 3 chiama 4 credito 5 contatore chiamate 6 azzera chiamate 7 spegni
public class CellulareTest {
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Cellulare mioCellulare = new Cellulare();
		
		int scegli;
		
		do {
			
			System.out.println();
			
			System.out.println("-----Menù dispositivo-----");
			System.out.println("1. Ricarica");
			System.out.println("2. Imposta tariffa");
			System.out.println("3. Chiama");
			System.out.println("4. Visualizza credito");
			System.out.println("5. Visualizza chiamate effettuate");
			System.out.println("6. Azzera chiamate");
			System.out.println("7. Spegni cellulare");
			
			System.out.println("Scegli una delle seguenti opzioni: ");
			scegli = input.nextInt();
			
			switch (scegli) {
				
				case 1:
					mioCellulare.ricarica();
					break;
				case 2:
					mioCellulare.impostaTariffa();
					break;
				case 3:
					mioCellulare.chiama();
					break;
				case 4:
					mioCellulare.visualizzaCredito();
					break;
				case 5:
					mioCellulare.visualizzaChiamate();
					break;
				case 6:
					mioCellulare.azzeraChiamate();
					break;
				case 7:
					System.out.println("Spegnimento dispositivo. Arrivederci!");
					break;
				default:
					System.out.println("Opzione non valida. Ritenta!");
					break;
			
			}
			
		} while (scegli != 7);
		
		input.close();
		System.exit(0);
		
	}
}
