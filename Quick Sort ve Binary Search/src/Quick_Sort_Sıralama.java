
public class Quick_Sort_Sıralama {
	
	private static int yer_degis(String[] name , int sol , int sağ) {
		
		int i = sol - 1;
		String pivot = name[sağ];
		
		for (int j = sol ; j < sağ ; j++) {
			if (pivot.compareTo(name[j]) > 0) {
				i += 1;
				String depo = name[i];
				name[i] = name[j];
				name[j] = depo;
			}
		}
		String depo = name[i+1];
		name[i+1] = name[sağ];
		name[sağ] = depo;
		
		return i + 1;
		
	}
	
	public static void QuickSort(String[] name , Integer sol , Integer sağ) {
		
		if (sol == null) {
			sol = 0;	
		}
		
		if (sağ == null) {
			sağ = name.length - 1;
		}
		
		if (sol < sağ) {
			int pivot = yer_degis(name,sol,sağ);
			QuickSort(name, sol, pivot - 1);
			QuickSort(name, pivot + 1, sağ);
		}
	}

}
