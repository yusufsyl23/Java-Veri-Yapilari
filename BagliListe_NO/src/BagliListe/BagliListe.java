package BagliListe;

public class BagliListe {
	Eleman bas;
	/* bas adında bir Eleman tipinde değişken tanımlanır. Bu değişken, listenin ilk elemanını (başını) temsil eder. 
	 Bağlı liste boşsa null olur.*/
	
	Eleman son;
	/* son adında bir Eleman tipinde değişken tanımlanır. Bu değişken, listenin son elemanını (kuyruğunu) temsil eder. 
	Bağlı liste boşsa null olur.*/

	
	BagliListe(){
		/* Bu, sınıfın kurucu metodudur. BagliListe nesnesi oluşturulduğunda çalışır. Bağlı listeyi başlatır.
		bas = null; ve son = null; yaparak listenin boş olduğunu belirler.*/
		bas=null;
		son=null;
	}
	
	void basaEkle(Eleman yeni) {
		
		if(bas==null) {//liste boşsa
			bas=yeni;
			son=yeni;
			return;    // return; ile metod sonlandırılır.
		}
		//liste boş değil
		
		yeni.sonraki=bas;
		bas=yeni;
	}
	void bastanSil() {
		
		if(bas==null) {//liste boşsa
			System.out.println("Liste boş Silme yapılamaz ");
			return;
		}
		//liste boş değil
		
		bas=bas.sonraki;
		// Burda baş değerin referansını başın sonraki düğümünü gösterecek şekilde ayarlarsak en baştaki düğüm referansız kalacağı için 
		//java otomotik olarak referansız nesneeri sildiği için otomotik silinir
	}
	
	void sonaEkle(Eleman yeni) {
		
		if(bas==null) {//liste boşsa
			bas=yeni;
			son=yeni;
			return;
		}
		//liste boş değil
		
		son.sonraki=yeni;
		son=yeni;
	}
	
	void sondanSil() {
		
		Eleman tmp = bas;
		Eleman once = null;
		
		while(tmp != son) {
			once = tmp;
			tmp = tmp.sonraki;
		}
		
		if(bas==null) {//liste boşsa
			System.out.println("Liste boş Silme yapılamaz ");
			return;
		}
		
		if (once == null) { // yani listede bir eleman varsa
			bas = null;
		}
		
		else {
			once.sonraki = null;
		}
		son = once;
	}
	
	void arayaEkle(Eleman yeni , Eleman once) {
		yeni.sonraki = once.sonraki;
		once.sonraki = yeni;
		
	}
	
	void aradanSil(Eleman s) {
		Eleman tmp = bas;
		Eleman once = null;
		
		while(tmp != s) {
			once = tmp;
			tmp = tmp.sonraki;
		}
		
		if (bas == null) {
			System.out.println("Liste Boş Silme Yapılamaz");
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

	
	Eleman arama(String ad , String soyad ,int dt) {
		Eleman tmp = bas;
		
		while(tmp != null) {
			if (tmp.ad == ad && tmp.soyad == soyad && tmp.dt == dt) {
				return tmp;
			}
			tmp = tmp.sonraki;
		}
		return null;
	}
	
	int indexArama(String ad , String soyad ,int dt) {
		Eleman tmp = bas;
		int i = 0;
		
		while(tmp != null) {
			if (tmp.ad == ad && tmp.soyad == soyad && tmp.dt == dt) {
				return i;
			}
			i++;
		}
		return -1;
	}
	
	int boyut() { 
		
		int sayac = 0;
		
		Eleman tmp = bas;
		
		while(tmp != null) {
			sayac++;
			tmp = tmp.sonraki;
		}
		return sayac;
	}
	
	BagliListe birlestir(BagliListe liste1,BagliListe liste2) {
		
		if(liste1.bas == null) {
			return liste2;
		}
		if (liste2.bas == null) {
			return liste1;
		}
		BagliListe tmp = new BagliListe();
		tmp.bas = liste1.bas;
		tmp.son = liste2.son;
		liste1.son.sonraki = liste2.bas;
		
		return tmp;
		
	}
	
	void listeYazdir() {
		
		/* Bağlı listelerde istediğimiz elemana direkt gidemeyiz bunun için listenin baş değerinden başlanır ve düğümün sonraki 
		 null olana kadar (son değere gelene kadar) gidilir . 
		 */
		
		Eleman temp=bas;		
		/* Eleman sınıfında geçici bir temp değişkeni baş düğümü işaret eder.
		 Bağlı listede gezinmek istiyorsan baştan başlayıp sonraki sonraki diye diye ilerlememiz gerekir. 
		 Zaten bağlı listelerin en büyük dezavantajı da budur
		 */
		while(temp!=null) {		// Listenin sonuna ulaşılana kadar döngü devam eder
			
			System.out.println(temp.ad +" " +temp.soyad +" " +temp.dt);
			temp = temp.sonraki; // Temp değişkeni bir sonraki düğüme kaydırılır.
			
		}
		System.out.println("--------------------");
	}
}
