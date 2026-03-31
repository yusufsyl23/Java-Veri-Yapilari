import java.net.Socket;

public class Kuyruk_Uygulamaları {

	public static void main(String[] args) {
		Kuyruk_İslemeleri queue = new Kuyruk_İslemeleri(5);
		
		queue.bas = 2;
		queue.son = 2;
		System.out.println(queue.Bosumu());
		
		queue.KuyrukEkle(5);
		queue.KuyrukYaz();
		queue.KuyrukEkle(6);
		queue.KuyrukYaz();
		queue.KuyrukEkle(7);
		queue.KuyrukYaz();
		queue.KuyrukEkle(8);
		queue.KuyrukYaz();
		queue.KuyrukEkle(9);
		queue.KuyrukYaz();
		
		queue.KuyrukCek();
		queue.KuyrukYaz();
		queue.KuyrukCek();
		queue.KuyrukYaz();
		queue.KuyrukCek();
		queue.KuyrukYaz();
		queue.KuyrukCek();
		queue.KuyrukYaz();
		queue.KuyrukCek();
		queue.KuyrukYaz();
		System.out.println(1%4);
		
	}

}
