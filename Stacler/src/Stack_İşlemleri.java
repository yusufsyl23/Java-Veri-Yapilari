
public class Stack_İşlemleri {
	
	private int[] stack;
	private int stackPointer;
	
	Stack_İşlemleri(int boyut){   // Yapılandırıcı ismi class ismi ile aynı olmak zorunda
		stack = new int[boyut];
		stackPointer = 0;
	}
	
	void StackYaz() {
		
		for (int i = 0 ; i < stack.length ; i++) {
			System.out.println(i + ". eleman:" + stack[i]);	
		}
		System.out.println("----------------");
	}
	
	boolean Dolumu() {
		if (stackPointer == stack.length) {
			System.out.println("Stack Dolu");
			return true;
		}
		return false;
		
	}
	
	boolean Bosmu() {
		if (stackPointer == 0) {
			System.out.println("Stack Boş");
			return true;
		}
		return false;
	}
	
	void çek() {
		if (Bosmu() == true) {
			System.out.println("Stack Boş");	
		}
		else {
			stackPointer--;
			System.out.println("Silinen Eleman: " + stack[stackPointer]);
		}
	}
	
	void ekle(int sayi){
		
		if (Dolumu() == true) {
			System.out.println("Stack Dolu");
		}
		else {
			stack[stackPointer] = sayi;
			stackPointer++;
			
		}
	}

}
