package KarmaDizi;

public class Bagli_AnaSinif {

	public static void main(String[] args) {
		
		KarmaBagliListe kbl = new KarmaBagliListe(6);
		
		System.out.println("--- 3. İndeks ---");
		kbl.ekle(57);
		kbl.bl[3].listeYazdir();
		System.out.println();
		
		System.out.println("--- 4. İndeks ---");
		kbl.ekle(58);
		kbl.bl[4].listeYazdir();
		System.out.println();
		
		System.out.println("--- 4. İndeks ---");
		kbl.ekle(64);
		kbl.bl[4].listeYazdir();
		System.out.println();
		
		System.out.println("--- Arama ---");
		System.out.println(kbl.arama(64));
		

	}

}
