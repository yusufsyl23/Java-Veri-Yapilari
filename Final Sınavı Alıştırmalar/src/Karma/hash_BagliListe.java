package Karma;

import Bağlı_Listeler.BagliListeler;
import Bağlı_Listeler.Eleman;

public class hash_BagliListe {
	
	int boyut;
	BagliListeler[] bl;
	
	hash_BagliListe(int boyut) {
		
		this.boyut = boyut;
		bl = new BagliListeler[boyut];
		
		for (int i = 0 ; i < boyut ; i++) {
			bl[i] = new BagliListeler();
			
		}
	}
	
	int karmafonksiyonu(int deger) {
		return deger % boyut;
	}
	
	void ekle(int yeni) {
		int index = karmafonksiyonu(yeni);
		Eleman tmp = new Eleman(yeni); 
		bl[index].basaEkle(tmp);
	}
	
	void elemanSil(int sildeger) {
		int index = karmafonksiyonu(sildeger);
		Eleman tmp = bl[index].arama(sildeger);
		if (tmp != null) {
			bl[index].istenilenSil(tmp);
		}
		System.out.println("Böyle Bir Değer Yok");
	}
	
	int arama(int deger) {
		int indeks = karmafonksiyonu(deger);
		Eleman a =  bl[indeks].arama(deger);
		if (a != null) {
			return indeks;
		}
		return -1;
	}

}
