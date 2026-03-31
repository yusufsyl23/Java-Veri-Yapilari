package BTS;

public class dugum {
	
	int icerik;
	dugum sol;
	dugum sag;
	
	public dugum(int icerik) {
		this.icerik = icerik;
		sol = null;
		sag = null;
	}
	
	void onceGezinti() {
		
		System.out.println(icerik);
		
		if (sol != null) {
			sol.onceGezinti();
		}
		if (sag != null) {
			sag.onceGezinti();
		}
	}
	
	void araGezinti() {
		
		if (sol != null) {
			sol.onceGezinti();
		}
		
		System.out.println(icerik);
		
		if (sag != null) {
			sag.onceGezinti();
		}
	}

	void sonraGezinti() {
	
		
		if (sol != null) {
			sol.onceGezinti();
		}
		
		System.out.println(icerik);
		
		if (sag != null) {
			sag.onceGezinti();
		}
	}
	
	void ekle(int yeni) {
		if (icerik < yeni) {
			if (sag == null) {
				sag = new dugum(yeni);
			}
			else {
				sag.ekle(yeni);
			}
		}
		else {
			if (sol == null) {
				sol = new dugum(yeni);
			}
			else {
				sol.ekle(yeni);
			}
		}
	}
	
	dugum agacAra(int aranan) {
		if (icerik == aranan) {
			return this;
		}
		else {
			if (aranan < icerik) {
				if (sol != null) {
					return sol.agacAra(aranan);
				}
				else {
					return null;
				}
			}
			else {
				if (sag != null) {
					return sag.agacAra(aranan);
				}
				else {
					return null;
				}
			}
		}
	}
	
	dugum min(dugum dg) {
		dugum tmp = dg;
		
		while(dg.sol != null) {
			tmp = tmp.sol;
		}
		return tmp;
	}
	
	void silme(dugum ebeveyn, int sildeger) {
		if (icerik == sildeger) {  // silinecek değer bulundu
			
			if (sol == null && sag == null) {     // yaprak düğüm
				if (this == ebeveyn.sag) {
					ebeveyn.sag = null;
				}
				else {
					ebeveyn.sol = null;
				}
				return;
			}
			
			if (sag == null) {
				if (this == ebeveyn.sol) {
					ebeveyn.sol = sol;
				}
				else {
					ebeveyn.sag = sol;
				}
				
			}
			else if (sol == null){
				if (this == ebeveyn.sag) {
					ebeveyn.sag = sag;
				}
				else {
					ebeveyn.sol = sag;
				}
			}
			else {
				dugum silinecekyaprakDugum = min(sag);
				int yedek = silinecekyaprakDugum.icerik;
				sag.silme(this, yedek);
			}
		}
		
		else if (sildeger < icerik) {
			if (sol == null) {
				System.out.println("Silinecek Değer Bulunamadı");
			}
			else {
				sol.silme(this, sildeger);
			}
		}
		else {
			if (sag == null) {
				System.out.println("Silinecek Değer Bulunamadı");
			}
			else {
				sag.silme(this, sildeger);
			}
		}
	}
}

