package İkili_Arama_Agaclari;

import java.security.cert.X509Certificate;

public class Dugum {
	
	int icerik;
	Dugum sol;
	Dugum sag;
	
	Dugum(int icerik){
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
		
		if (sag != null) {
			sag.onceGezinti();
		}
		System.out.println(icerik);
	}
	
	void ekle(int yeni) {
		if (icerik < yeni) {
			// Sağa ekleme yapılacak
			if (sag == null) {
				// Eklenecek yer bulundu
				sag = new Dugum(yeni);   // sağa yeni bir düğüm eklenir.
			}
			else {
				/*Bu durumda, sağ alt ağacın ekle metodu tekrar çağrılır (sag.ekle(yeni)). Bu özyinelemeli çağrı, 
				sağ alt ağacın da aynı mantıkla doğru yere eklenmesini sağlar.*/
				
				sag.ekle(yeni);
			}
		}
		else {
			// Sola ekleme yapılacak
			if(sol == null) {
				sol = new Dugum(yeni);
			}
			else {
				//dugum soluna ekleyemez eklemeyi sol elemanına devretmeli
				sol.ekle(yeni);
			}
		}
	}
	
	/*
	Özyinelemeli Mantık:
	
		Özyinelemeli yapı şu şekilde çalışır:
		
		* Her düğüm, yalnızca kendi değerine göre sağ veya sol alt ağaçlara karar verir.
	
		* Eğer doğru alt ağaç (sağ veya sol) doluysa, işlem bir sonraki alt düğüme devredilir. 
		Yani, işlem "yeni" düğüm için uygun yer bulunana kadar devam eder.
		
		Özetle, ekleme işlemi her seferinde ağacın doğru tarafına (sol veya sağ) doğru ilerler ve 
		her ağacın altındaki alt ağacın ekleme işlemini gerçekleştirecek şekilde kendi ekle metodunu çağırır.
	*/
	
	Dugum agacAra(int eleman) {
		if (icerik == eleman) {
			return this;
		}
		else {
			if (icerik > eleman) {
				if (sol != null) {
					return sol.agacAra(eleman);
				}
				else {
					return null;
				}
			}
			else {
				if (sag != null) {
					return sag.agacAra(eleman);
				}
				else {
					return null;
				}
			}
		}
	}
	
	Dugum min(Dugum dg) {
		Dugum tmp=dg;
		while (tmp.sol!=null) {
			tmp=tmp.sol;
		}
		return tmp;
	}
	
	void agacSil(int eleman) {
	    if (eleman < this.icerik) {
	        // Sol alt ağaca ilerle ve silme işlemini uygula.
	        if (this.sol != null) {
	            this.sol.agacSil(eleman);
	        }
	    } else if (eleman > this.icerik) {
	        // Sağ alt ağaca ilerle ve silme işlemini uygula.
	        if (this.sag != null) {
	            this.sag.agacSil(eleman);
	        }
	    } else {
	        // Silinecek düğüm bulundu.
	        // 1. Durum: Yaprak düğüm.
	        if (this.sol == null && this.sag == null) {
	            // Bu düğümün referansını null yapmak mümkün değil çünkü `void`.
	            // Bu nedenle, çağrıyı yapan düğüm bunu ayarlamalı.
	            return;
	        }
	        // 2. Durum: Tek çocuk.
	        if (this.sol == null) {
	            this.icerik = this.sag.icerik;
	            this.sol = this.sag.sol;
	            this.sag = this.sag.sag;
	            return;
	        }
	        if (this.sag == null) {
	            this.icerik = this.sol.icerik;
	            this.sag = this.sol.sag;
	            this.sol = this.sol.sol;
	            return;
	        }
	        // 3. Durum: İki çocuk.
	        // Sağ alt ağaçtaki minimum düğümü bul.
	        Dugum enKucuk = min(this.sag);
	        this.icerik = enKucuk.icerik;
	        // Sağ alt ağaçtan bu düğümü sil.
	        this.sag.agacSil(enKucuk.icerik);
	    }
	}
	
	
	
	void silme(Dugum ebeveyn, int sildeger) {
		   if (icerik == sildeger) { // Silinecek düğüm bulunduğu durum
		       System.out.println("Silinecek değerin ebeveyni: " + ebeveyn.icerik);
		       System.out.println("Silinecek değer bulundu: " + icerik);

		       // Yaprak düğüm
		       if (sag == null && sol == null) {
		           System.out.println("Silinecek eleman yaprak elemandır.");
		           if (this == ebeveyn.sag) { // this, şu anda işlem yapılan düğüme işaret eder. şu anda işlem yapılan düğümün ebeveyninin sağ çocuğu olup olmadığını kontrol eder.
		               ebeveyn.sag = null;
		           } else {
		               ebeveyn.sol = null;
		           }
		           return;
		       }

		       // Tek çocuklu durum
		       if (sag == null) {   
		    	   // Tek sol çocuk: Eğer düğümün sağ çocuğu null ise, düğümün sol çocuğu onun yerine geçer.
		           System.out.println("Silinecek eleman tek sol çocuklu.");
		           if (this == ebeveyn.sag) {
		               ebeveyn.sag = sol;
		           } 
		           else {
		               ebeveyn.sol = sol;
		           }
		       } 
		       else if (sol == null) {
		    	   // Tek sağ çocuk: Eğer düğümün sol çocuğu null ise, düğümün sağ çocuğu onun yerine geçer.
		           System.out.println("Silinecek eleman tek sağ çocuklu.");
		           if (this == ebeveyn.sag) {
		               ebeveyn.sag = sag;
		           } 
		           else {
		               ebeveyn.sol = sag;
		           }
		       } 
		       else {
		           // İki çocuklu durum
		           System.out.println("Silinecek eleman iki çocuklu.");
		           Dugum silinecekYaprakDugum = min(sag); // Sağ alt ağacın en küçük elemanı
		           int a = silinecekYaprakDugum.icerik;
		           sag.silme(this, a);
		           icerik = a; // Silinen düğümün yerine yeni değer atanır
		       }
		   } 
		   else if (icerik > sildeger) {
		       if (sol == null) {
		           System.out.println("Silinecek değer bulunamadı. Son aranan değer: " + icerik);
		           return;
		       }
		       sol.silme(this, sildeger);
		   } 
		   else {
		       if (sag == null) {
		           System.out.println("Silinecek değer bulunamadı.");
		           return;
		       }
		       sag.silme(this, sildeger);
		   }
		} 




/*	
	void silme(Dugum ebeveyn,int sildeger) {
		if (icerik == sildeger) {
			//silinecek değeri yusuf bulmuşşş
			System.out.println("silinecek degerin ebeveyni"+ebeveyn);
			System.out.println("silinecek deger bulundu"+icerik);
			if ((sag==null)&&(sol==null)) {
				System.out.println("silinecek eleman yaprak elemandır");
				if (this==ebeveyn.sag) {
					ebeveyn.sag=null;
					return;
					
				}
				else {
					ebeveyn.sol=null;
					return;
				}
				
			}
			
			else if ((sag==null)&&(sol!=null)) {
			System.out.println("silinecek eleman tek sag cocuklu");
			if (ebeveyn.sag==this) {
				ebeveyn.sag=this.sag;
				}
			else {
				ebeveyn.sol=this.sag;
			}
				
			}
			
			
		}
		else if ((sag!=null)&&(sol==null)) {
			System.out.println("silinecek eleman tek sol cocuklu");
			if (ebeveyn.sag==this) {
				ebeveyn.sag=this.sol;
			}else {
				ebeveyn.sol=this.sol;
			}
		}
		else if ((sag!=null)&&sol!=null) {
			System.out.println("2 cocuklu bi dugum");
			
			
		}
		 else if (icerik>sildeger) {
			 if (sol==null) {
				 System.out.println("son aranan deger"+this.icerik);
				 System.out.println("silinecek deger bulunamadi");
				 return ;
				}else {
					
				
			 sol.silme(this,sildeger);
				}
			
		}
		 else if (icerik<sildeger) {
			 if (sag==null) {
				 System.out.println("silinecek deger bulunamamistir");
				 return;
			}else {
				
			
			sag.silme(this,sildeger);
			} 	
		}	
	}
	*/
}



