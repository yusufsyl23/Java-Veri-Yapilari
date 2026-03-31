package Karma;

public class hash {
	int boyut;
	int[] dizi;
	
	hash(int boyut) {
		this.boyut = boyut;
		dizi = new int[boyut];
	}
	
	int hashFonksiyonu(int deger) {
		int index = deger % boyut;
		return index;
	}
	
	void ekle(int yeni) {
		int index = hashFonksiyonu(yeni);
		dizi[index] = yeni;
	}
	
	void yazdir() {
		for (int i = 0 ; i < dizi.length ; i++) {
			System.out.println(dizi[i]);
		}
	}
	
	int arama(int aranan) {
		int index = hashFonksiyonu(aranan);
		if (dizi[index] == aranan) {
			return index;
		}
		return -1;
	}
}
