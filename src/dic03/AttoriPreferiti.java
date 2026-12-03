package dic03;

import java.util.ArrayList;//importo la classe perchè non è presente in java.lang

public class AttoriPreferiti {
	
	ArrayList<String> Attori=new ArrayList<String>();
	
	public void stampaLista() {
		//AttoriPreferiti=new ArrayList<String>();
		for(int i=0; i<Attori.size(); i++){//size() recupera la dimensione dell'arraylist
			System.out.println("- " + Attori.get(i));}

	/*for(int i=0; i<Attori.size(); i++){//size() recupera la dimensione dell'arraylist
		System.out.println(i+"- " + Attori.get(i));

	}*/
	int recuperoIndice = Attori.indexOf("Helen McCroy");
	System.out.println("Helen McCroy è in posizione "+ recuperoIndice + " nell'ArrayList");
	System.out.println();
}
}

