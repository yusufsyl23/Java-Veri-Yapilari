
public class kuyruklar {
	int[] kuyruk;
	int bas;
	int son;
	int maxboyut;
	int sayac;
	
	public kuyruklar(int boyut) {
		maxboyut = boyut;
		kuyruk = new int[boyut];
		bas = 0;
		son = 0;
		sayac = 0;
	}
	
	void kuyrukyazdir() {
		for (int i = 0 ; i < kuyruk.length ; i++) {
			System.out.println(i + ". Eleman:" + kuyruk[i]);
		}
	}
	
	boolean Dolumu() {
		if (sayac == maxboyut) {
			return true;
		}
		return false;
	}
	
	boolean Bosmu() {
		if (sayac == 0) {
			return true;
		}
		return false;
	}
	
	
	void cek() {
		if (Bosmu()) {
			System.out.println("Kuyruk Boş");
		}
		else {
			System.out.println("silinen Eleman: " + kuyruk[bas % maxboyut]);
			bas ++;
			sayac --;
		}
	}
	
	void ekle(int yeni) {
		if (Dolumu()) {
			System.out.println();
		}
		else {
			kuyruk[son % maxboyut] = yeni;
			son ++;
			sayac ++;
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
