package KarmaDizi;

public class KarmaBagliListe {
	
	int boyut;
	BagliListe[] bl;
	
	KarmaBagliListe(int boyut){
		this.boyut = boyut;
		bl = new BagliListe[boyut];
		
		// Önce karma tablosu için hafızada yer açılmakta, daha sonra karma tablosunun her elemanı için yeni bir bağlı liste yaratılmaktadır.
		
		// her birisi için yapılandırıcı çağır
		
		for(int i = 0 ; i < boyut ; i++) {
			bl[i] = new BagliListe();
		}
	}
	
	int karmaFonksiyonu(int deger) {
		return deger % boyut;
	}
	
	void ekle(int yeni) {
		int indeks = karmaFonksiyonu(yeni);
		Eleman tmp = new Eleman(yeni);     // basa ekle eleman türünde
		bl[indeks].basaEkle(tmp);
	}
	
	int arama(int deger) {
		int indeks = karmaFonksiyonu(deger);
		Eleman a =  bl[indeks].arama(deger);
		if (a != null) {
			return indeks;
		}
		return -1;
	}
	
	
}
