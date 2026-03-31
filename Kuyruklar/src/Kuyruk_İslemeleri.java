
public class Kuyruk_İslemeleri {
	
	int bas;
	int son;
	int[] kuyruk;
	int maxboyut;
	int sayac;
	
	Kuyruk_İslemeleri(int boyut){
		
		maxboyut = boyut;
		kuyruk = new int[boyut];
		bas = 0;
		son = 0;
		sayac = 0;	
	}
	
	void KuyrukYaz() {
		for (int i = 0 ; i < kuyruk.length ; i++) {
			System.out.println(i + ". Eleman: " + kuyruk[i]);
		}
		System.out.println("------------------");
	}
	
	void KuyrukEkle(int sayi) {
		if (Dolumu() == true) {
			System.out.println("Kuyruk Dolu");
			return;
		}
		
		kuyruk[son % maxboyut] = sayi;
		son++;
		sayac++;
		
	}
	
	void KuyrukCek() {
		if (Bosumu() == true) {
			System.out.println("Kuyruk Boş");
			return;
		}
		
		System.out.println("Çekilen Eleman: " + kuyruk[bas % maxboyut]);
		bas++;
		sayac--;
		
	}
	boolean Dolumu() {
		if (sayac == maxboyut) {
			return true; 
		}
		return false;
	}
	
	boolean Bosumu() {
		if (sayac == 0) {
			return true; 
		}
		return false;
	}


}
