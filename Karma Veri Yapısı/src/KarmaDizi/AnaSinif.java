package KarmaDizi;

public class AnaSinif {

	public static void main(String[] args) {
		KarmaDizi kd = new KarmaDizi(7);
		kd.ekle(56);
		kd.ekle(43);
		kd.ekle(79);
		kd.yazdir();
		
		System.out.println();
		
		System.out.println(kd.arama(56));
		System.out.println(kd.arama(55));
		
		
		
		

	}

}
