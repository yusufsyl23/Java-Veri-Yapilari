package BagliListe;

public class AnaSinif {

	public static void main(String[] args) {
		Eleman kisi1=new Eleman("Ali", "Kara", 1995);
		Eleman kisi2=new Eleman("Osman", "Kaplan", 2007);
		Eleman kisi3=new Eleman("Kadir", "Arslan", 2011);
		
		BagliListe bl = new BagliListe();
		
		bl.listeYazdir();
		
		bl.basaEkle(kisi1);
		bl.listeYazdir();
		
		
		bl.basaEkle(kisi2);
		bl.listeYazdir();
		
		
		bl.basaEkle(kisi3);
		bl.listeYazdir();
		
		Eleman a = bl.arama("Ali", "Kara", 1995);
		System.out.println(a.ad + a.soyad + a.dt);
		
		bl.aradanSil(kisi1);
		bl.listeYazdir();

		/*
		int index = bl.indexArama("Ali", "Kara", 1995);
		System.out.println(index);
	
		int size = bl.boyut();
		System.out.println(size);
		
		*/
		/*
		bl.sondanSil();
		bl.listeYazdir();
		
		bl.sondanSil();
		bl.listeYazdir();
		
		bl.sondanSil();
		bl.listeYazdir();
		
		bl.sondanSil();
		bl.listeYazdir();
		
		bl.sondanSil();
		bl.listeYazdir();
		*/
		
		/*
		bl.bastanSil();
		bl.listeYazdir();
		
		bl.bastanSil();
		bl.listeYazdir();
		
		bl.bastanSil();
		bl.listeYazdir();
		
		bl.bastanSil();
		bl.listeYazdir();
		*/

	}

}
