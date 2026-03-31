
public class Binary_Serach {
	
	public static int BinarySearch(String[] dizi, String key) {
		int bas = 0;
		int son = dizi.length - 1;
		
		while (bas <= son) {
			int orta = bas + ((son - bas) / 2);
			
			if (dizi[orta] == key) {  
				return orta;
			} else if (dizi[orta].compareTo(key) < 0) {  // Eğer orta eleman küçükse, sağa kaydır
				bas = orta + 1;
			} else {  // Eğer orta eleman büyükse, sola kaydır
				son = orta - 1;
			}
		}
		
		return -1;  // Eleman bulunamazsa -1 döndür
	}
}

