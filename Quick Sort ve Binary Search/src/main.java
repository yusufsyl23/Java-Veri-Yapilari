
import java.util.Arrays;

public class main {

	public static void main(String[] args) {
		String[] ilaclar = {"Parol", "Aspirin", "Ibuprofen", "Voltaren", "Majezik", "Buscopan", "Panadol",
				"Nexium", "Lansor", "Omeprazole", "Novalgin", "Prednol", "Aerius", "Claritine",         
				"Zyrtec", "Ventolin", "Berodual", "Mucosolvan", "Flixotide", "Pulmicort",         
				"Antibiotik", "Amoklavin", "Augmentin", "Zitromax", "Ciprofloxacin", "Flagyl",
                "Zinnat", "Roaccutane", "Fucidin", "Travazol", "Coraspin", "Norvasc", "Beloc",         
                "Diovan", "Micardis", "Cozaar", "Lyrica", "Neurontin", "Keppra", "Prozac",
                "Cipralex", "Zoloft", "Xanax", "Ativan", "Mirtazapine", "Esitalopram", "Efexor",
                "Lipitor", "Crestor", "Euthyrox"};	
		
		
		// Diziyi Quick Sort ile sıralıyoruz
		Quick_Sort_Sıralama.QuickSort(ilaclar, null, null);
		
		System.out.println(Arrays.toString(ilaclar));

		// İstenilen ilacın indeksini buluyoruz
		String arananIlac = "Aspirin";
		int indeks = Binary_Serach.BinarySearch(ilaclar, arananIlac);
		
		if (indeks != -1) {
			System.out.println(arananIlac + " bulundu. İndeks: " + indeks);
		} else {
			System.out.println(arananIlac + " bulunamadı.");
		}
		
	}
}



