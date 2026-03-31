import java.security.PublicKey;
import java.time.temporal.Temporal;

public class Bagli_Liste {
	
	Eleman bas;
	Eleman son;
	
	Bagli_Liste(){
		bas = null;
		son = null;
	}
	
	int boyut(){
		int sayac = 0;
		Eleman tmp = bas;
		
		while(tmp != null) {
			sayac++;
			tmp = tmp.sonraki;
			
		}
		return sayac;
	}
	
	void sondan_ekle(Eleman yeni) {
		
		if (bas == null) {
			
			bas = yeni;
			son = yeni;
			return;
		}
		son.sonraki = yeni;
		son = yeni;

	}
	
	void yazdir() {
		Eleman tmp = bas;
		
		while(tmp != null) {
			System.out.println(tmp.sayi);
			tmp = tmp.sonraki;
		}
		System.out.println("----------------------");
	}
	
	Bagli_Liste[] bol() {
		int uzunluk = boyut();
		
		if (uzunluk <= 1) {
			return null;
		}
		
		Bagli_Liste bagli_liste1 = new Bagli_Liste();
		Bagli_Liste bagli_liste2 = new Bagli_Liste();
			
		int orta = uzunluk / 2;
		int index = 0;
			
		Eleman tmp = bas;
			
		while(tmp != null) {
			Eleman yeni = new Eleman(tmp.sayi);     // bağımsız bir nesne oluşturmak için. Bir nesnenin birden fazla referansı olurdu
			if (index < orta) {
				bagli_liste1.sondan_ekle(yeni);
			}
			else {
				bagli_liste2.sondan_ekle(yeni);
			}
			tmp = tmp.sonraki;
			index++;
		}
		return new Bagli_Liste[] { bagli_liste1,bagli_liste2};	
	}
	
	Bagli_Liste kopyala() {
		
		if (bas == null) {
			return null;
		}
		
		Bagli_Liste kopya = new Bagli_Liste();
		
		Eleman tmp = bas;
		
		while(tmp != null) {
			Eleman yeni = new Eleman(tmp.sayi);
			kopya.sondan_ekle(yeni);
			tmp = tmp.sonraki;
		}
		return kopya;
		
	}
	public static void main(String[] args) {
		
		Bagli_Liste anaListe = new Bagli_Liste();
		
		Eleman index0 = new Eleman(8);
		Eleman index1 = new Eleman(10);
		Eleman index2 = new Eleman(4);
		Eleman index3 = new Eleman(12);
		Eleman index4 = new Eleman(18);
		Eleman index5 = new Eleman(6);
		Eleman index6 = new Eleman(13);
		Eleman index7 = new Eleman(25);
		
		anaListe.sondan_ekle(index0);
		anaListe.sondan_ekle(index1);
		anaListe.sondan_ekle(index2);
		anaListe.sondan_ekle(index3);
		anaListe.sondan_ekle(index4);
		anaListe.sondan_ekle(index5);
		anaListe.sondan_ekle(index6);
		anaListe.sondan_ekle(index7);
		
		anaListe.yazdir();
		
		Bagli_Liste klon = anaListe.kopyala();
		
		klon.yazdir();
		
		Bagli_Liste[] yeniListeler = anaListe.bol();
		
		yeniListeler[0].yazdir();
		yeniListeler[1].yazdir();
	
	}

}
