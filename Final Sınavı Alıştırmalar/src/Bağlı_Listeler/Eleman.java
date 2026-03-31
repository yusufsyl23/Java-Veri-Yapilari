package Bağlı_Listeler;

public class Eleman {
	Eleman sonraki;
	int sayi;
	
	public Eleman(int sayi){
		this.sayi = sayi;
		sonraki = null;
	}
}
