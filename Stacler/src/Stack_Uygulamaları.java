
public class Stack_Uygulamaları {

	public static void main(String[] args) {
		
		//Burda ds nesnesini stack işlemleriden oluşturduk ve stack işlemleri yapılandırıcısını çağırarak stack oluşmuş oldu 
		
		Stack_İşlemleri ds = new Stack_İşlemleri(3);
		
		System.out.println(ds.Bosmu());
		
		ds.ekle(9);
		ds.StackYaz();
		ds.ekle(8);
		ds.StackYaz();
		ds.ekle(7);
		ds.StackYaz();
		ds.Dolumu();
		ds.çek();
		ds.StackYaz();
		ds.çek();
		ds.StackYaz();
		ds.çek();
		ds.StackYaz();
		ds.Bosmu();
	
	}

}
