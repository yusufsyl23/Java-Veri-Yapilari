package Karma;

import java.lang.annotation.ElementType;

import Bağlı_Listeler.Eleman;

public class AnaSinifKarma {

	public static void main(String[] args) {
		hash_BagliListe blk = new hash_BagliListe(5);
		
		blk.ekle(25);
		blk.ekle(26);
		blk.ekle(27);
		blk.ekle(28);
		blk.ekle(30);
		blk.ekle(39);
		blk.ekle(33);
		
		
		int a = blk.arama(39);
		System.out.println(a);
		
		blk.elemanSil(39);
		System.out.println(blk.arama(39));
		

	}

}
