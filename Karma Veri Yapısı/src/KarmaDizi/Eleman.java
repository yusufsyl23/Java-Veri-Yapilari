package KarmaDizi;

public class Eleman {
	
	int dt;
	
	Eleman sonraki;
	/*
	  Eleman sonraki;

	sonraki adlı bir değişken tanımlanır ve Eleman tipindedir.
	sonraki, bağlı listenin sıradaki düğümünü (node) işaret eder. Bu değişken sayesinde düğümler birbirine bağlanarak zincir oluşturur.
	Başlangıçta null olarak atanır, yani henüz bir sonraki düğüm yok.
	 */
	
	Eleman(int dt){
		// this anahtar kelimesi, sınıf içindeki değişkenleri ya da metotları ifade eder.
		
		this.dt=dt;
		
		sonraki=null;
		/*
		sonraki alanı null olarak başlatılır. Bu, başlangıçta Eleman nesnesinin bir sonraki düğümü işaret etmediğini gösterir.
		sonraki, başka bir Eleman nesnesini gösterene kadar null kalacaktır. Bu atama, Eleman'ın listenin sonuna eklenmesi durumunda gerçekleşir.
		*/
	}

}




