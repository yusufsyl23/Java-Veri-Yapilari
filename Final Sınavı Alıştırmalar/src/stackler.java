
public class stackler {
	private int[] stack;
	private int pointer;
	
	stackler(int boyut) {
		stack = new int[boyut];
	}
	
	void stackyaz() {
		for (int i = 0 ; i < stack.length ; i++) {
			System.out.println(i + ". Eleman:" + stack[i]);
		}
	}
	
	boolean dolumu(){
		if (pointer == stack.length) {
			return true;
		}
		else {
			return false;
		}	
	}
	
	boolean bosmu() {
		if (pointer == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	void cek() {
		if (bosmu()){
			System.out.println("Stack Boş");
		}
		else {
			pointer--;
			System.out.println("Çekilen Eleman: "+stack[pointer]);
		}
	}
	
	void ekle(int yeni) {
		if (dolumu()) {
			System.out.println("Stack Dolu");
		}
		else {
			stack[pointer] = yeni;
			pointer++;
		}
	}
}























