package KarmaDizi;

public class KarmaDizi {
	
	int boyut;
	int dizi[];
	
	KarmaDizi(int boyut){
		this.boyut = boyut;
		dizi = new int[boyut];
	}
	
	int karmaFonksiyonu(int deger) {
		return deger % boyut;
	}
	
	void ekle(int yeni) {
		int indeks = karmaFonksiyonu(yeni);
		dizi[indeks] = yeni;
	}
	
	void yazdir() {
		for (int i = 0 ; i < dizi.length ; i++) {
			System.out.println(i + ". Dizi Elemanı : " + dizi[i]);
		}
	}
	
	int arama(int deger) {
		int indeks = karmaFonksiyonu(deger);  // bu değer hangi indekste olmalı 
		
		if (dizi[indeks] == deger) {
			return indeks;
		}
		else {
			return -1;
		}
	} 
}
