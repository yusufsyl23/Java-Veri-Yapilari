package DiziPros;

public class Dinamik_Stack {
	
	int[] stack;
	
	Dinamik_Stack(){
		stack = new int[0];
	}
	
	void StackYaz() {
		for (int i = 0 ; i < stack.length ; i++) {
			System.out.println(i + ". Eleman: " + stack[i]);
		}
		System.out.println("--------------");
	}
	
	void StackEkle(int sayi) {
		
		int[] yeni = new int[stack.length + 1];
		
		for (int i = 0 ; i < stack.length ; i++) {
			yeni[i] = stack[i];
		}
		yeni[yeni.length - 1] = sayi;
		stack = yeni;
		
	}
	
	void StackCek() {
		
		if (stack.length == 0) {
			System.out.println("Son Bir Eleman Kaldı: " );
		}
		
		int[] yeni = new int[stack.length - 1];
		
		for (int i = 0 ; i < stack.length - 1 ; i++) {
			yeni[i] = stack[i];
			
		}
		stack = yeni;
	}
	
	public static void main(String[] args) {
		
		int[] array = {1,2,3};
		
		Dinamik_Stack ds = new Dinamik_Stack();
		
		ds.stack = array;
		
		ds.StackYaz();
		
		ds.StackEkle(4);
		ds.StackYaz();
		ds.StackEkle(5);
		ds.StackYaz();
		ds.StackEkle(6);
		ds.StackYaz();
		
		ds.StackCek();
		ds.StackYaz();
		ds.StackCek();
		ds.StackYaz();
		ds.StackCek();
		ds.StackYaz();
		ds.StackCek();
		ds.StackYaz();
		ds.StackCek();
		ds.StackYaz();
		ds.StackCek();
		ds.StackYaz();
		
		
		
		
		
		

	}

}
