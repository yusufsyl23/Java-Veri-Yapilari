package Bağlı_Listeler;

public class BagliListeler {
	
	Eleman bas;
	Eleman son;
	
	public BagliListeler(){
		bas = null;
		son = null;
	}
	
	public void basaEkle(Eleman yeni) {
		if (bas == null) {
			bas = yeni;
			son = yeni;
			return;
		}
		else {
			yeni.sonraki = bas;
			bas = yeni;
		}
	}
	
	void bastanSil() {
		if (bas == null) {
			System.out.println("Bagli Liste Boş");
			return;
		}
		else {
			bas = bas.sonraki;
		}
	}
	
	void sonaEkle(Eleman yeni) {
		if (bas == null) {
			bas = yeni;
			son = yeni;
			return;
		}
		else {
			son.sonraki = yeni;
			son = yeni;
		}
	}
	
	void sondanSil() {
		Eleman tmp = bas;
		Eleman once = null;
		
		while(tmp != null) {
			once = tmp;
			tmp = tmp.sonraki;
		}
		
		if (bas == null) {
			System.out.println("Bağlı Liste Boş");
			return;
		}
		
		if (once == null) {
			bas = null;
		}
		else {
			once.sonraki = null;
		}
		son = once;
	}
	
	void arayaEkle(Eleman yeni, Eleman once) {
		yeni.sonraki = once.sonraki;
		once.sonraki = yeni;
		
	}
	
	public void aradanSil(Eleman sil) {
		Eleman tmp = bas;
		Eleman once = null;
		
		while (tmp != sil){
			once = tmp;
			tmp = tmp.sonraki;
		}
		if (bas == null) {
			System.out.println("Bağlı Liste Boş");
			return;
		}
		
		if (once == null) {
			bas = null;
		}
		else {
			once.sonraki = tmp.sonraki;
		}
	}
	
	public void istenilenSil(Eleman s) {
	    if (bas == null) {
	        System.out.println("Liste Boş Silme Yapılamaz");
	        return;
	    }

	    Eleman tmp = bas;
	    Eleman once = null;

	    while (tmp != null && tmp != s) {
	        once = tmp;
	        tmp = tmp.sonraki;
	    }

	    if (tmp == null) {
	        System.out.println("Eleman Bulunamadı");
	        return;
	    }

	    // Eğer baştaki eleman ise
	    if (tmp == bas) {
	        bas = bas.sonraki;
	        return;
	    }

	    // Eğer son eleman ise
	    if (tmp.sonraki == null) {
	        once.sonraki = null;
	        return;
	    }

	    // Aradaki eleman ise
	    once.sonraki = tmp.sonraki;
	}

	
	public Eleman arama(int aranan) {
		Eleman tmp = bas;
		
		while (tmp != null) {
			if (tmp.sayi == aranan) {
				return tmp;
			}
			tmp = tmp.sonraki;
		}
		return null;
		
	}
	
	int indexArama(int aranan) {
		Eleman tmp = bas;
		int sayac = 0;
		
		while (tmp != null) {
			if (tmp.sayi == aranan) {
				return sayac;
			}
			sayac ++;
		}
		return -1;
	}
	
	
	BagliListeler BagliListeBirlestir(BagliListeler bl1, BagliListeler bl2) {
		if (bl1.bas == null) {
			return bl2;
		}
		if (bl2.bas == null) {
			return bl1;
		}
		
		BagliListeler tmp = new BagliListeler();
		tmp.bas = bl1.bas;
		tmp.son = bl2.son;
		bl1.son.sonraki = bl2.bas;
		
		return tmp;
	}
	
	void listeyazdir() {
		Eleman tmp = bas;
		
		while (tmp != null) {
			System.out.println(tmp.sayi);
			tmp = tmp.sonraki;
		}
	}
	
	BagliListeler kopyala() {
		if (bas == null) {
			return null;
		}
		else {
			BagliListeler kopya = new BagliListeler();
			Eleman tmp = bas;
			
			while(tmp != null) {
				kopya.sonaEkle(tmp);
				tmp = tmp.sonraki;
			}
			return kopya;
		}
	}
	
	int boyut() {
		Eleman tmp = bas;
		int index = 0;
		
		while(tmp != null) {
			index ++;
			tmp = tmp.sonraki;
		}
		return index;
	}
			
	
	BagliListeler[] ikiyebol() {
		
		int uzunluk = boyut();
		
		if (uzunluk <= 1) {
			return null;
		}
		
		int orta = uzunluk / 2;
		int sayac = 0;
		Eleman tmp = bas;
		
		BagliListeler bl1 = new BagliListeler();
		BagliListeler bl2 = new BagliListeler();
		
		while(tmp != null) {
			Eleman yeni = new Eleman(tmp.sayi);
			if (sayac < orta) {
				bl1.sonaEkle(yeni);
			}
			else {
				bl2.sonaEkle(yeni);
			}
			tmp = tmp.sonraki;
			sayac ++;
		}
		return new BagliListeler[] {bl1,bl2};			
	}
	
	
	
	
	
	
	
	
	
	
	
	
}
