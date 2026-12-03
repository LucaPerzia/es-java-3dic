package dic03;



public class AttoriPreferitiTest {

	public static void main(String[] args) {
		AttoriPreferiti mieiAttori =new AttoriPreferiti();
		
		/*ArrayList<String> mieiAttori; //dichiaro l'ArrayList<String> di nome miaLista
		mieiAttori=new ArrayList<String>(); //creazione dell'ArrayList di String*/
		
		mieiAttori.Attori.add("Cillian Murphy");
		mieiAttori.Attori.add("Paul Anderson");
		mieiAttori.Attori.add("Joe Cole");
		mieiAttori.Attori.add("Sophie Rundle");
		mieiAttori.Attori.add("Helen McCroy");
		
		mieiAttori.stampaLista();
		
		//manipolazioni ArrayList
		mieiAttori.Attori.remove("Helen McCroy");
		mieiAttori.Attori.add(0, "Helen McCroy");
		mieiAttori.stampaLista();
	}
	
	

}
