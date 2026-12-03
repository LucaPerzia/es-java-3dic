package dic03;

public class Vacanze {
	public int []giorniVacanze;
	public int anniDiServizio;
	
	public void setVacanze() {
		giorniVacanze = new int[] {10, 15, 20, 25};
	}
	
	public void mostraGiorniVacanze(){
		
		if(anniDiServizio <=1){
			System.out.println("Hai " + giorniVacanze[0] + " giorni di ferie");
			} else if(anniDiServizio>=1 && anniDiServizio <=3){
				System.out.println("Hai " + giorniVacanze[1] + " giorni di ferie");
				}else if(anniDiServizio>=4 && anniDiServizio<=5){
					System.out.println("Hai " + giorniVacanze[2] + " giorni di ferie");
					}else{
						System.out.println("Hai " + giorniVacanze[3] + " giorni di ferie");
					}
	}

}
