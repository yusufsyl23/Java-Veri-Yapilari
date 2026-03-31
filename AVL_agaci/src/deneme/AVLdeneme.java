package deneme;

import java.util.concurrent.atomic.AtomicReference;

public class AVLdeneme {
	Avldugum kok;
	
	Avldugum ekle(Avldugum dugum, int icerik) {
		if (dugum == null) {
			return new Avldugum(icerik);
		}
		
		if (icerik < dugum.icerik) {
			 ekle(dugum.sol, icerik);
		}
		else if(icerik > dugum.icerik) {
			 ekle(dugum.sag, icerik);
		}
		else {
			return dugum;
		}
		
		dugum.boy = max(boy(dugum.sol), boy(dugum.sag)) + 1;
		
		int denge = denge(dugum);

		if (denge == 2 && icerik < dugum.sol.icerik) {
			return sagRotasyon(dugum);
		}
		
		if (denge == -2 && icerik > dugum.sag.icerik) {
			return solRotasyon(dugum);
		}
		
		if (denge == 2 && icerik < dugum.sag.icerik) {
			dugum.sag = sagRotasyon(dugum.sag);
			return solRotasyon(dugum);
		}
		
		if (denge == -2 && icerik > dugum.sol.icerik) {
			dugum.sol = sagRotasyon(dugum.sol);
			return sagRotasyon(dugum);
		}
		
		return dugum;
		
	}
	
	Avldugum sagRotasyon(Avldugum dugum) {
		Avldugum b = dugum.sol;
		Avldugum tmp = b.sag;
		b.sag = dugum;
		dugum.sol = tmp;
		
		dugum.boy = max(boy(dugum.sol), boy(dugum.sol)) + 1;
		b.boy = max(boy(dugum.sol), boy(dugum.sag)) + 1;
		
		return b;
	}
	
	Avldugum solRotasyon(Avldugum dugum) {
		Avldugum b = dugum.sag;
		Avldugum tmp = b.sol;
		b.sol = dugum;
		dugum.sag = tmp;
		
		dugum.boy = max(boy(dugum.sol), boy(dugum.sag)) + 1;
		b.boy = max(boy(dugum.sol), boy(dugum.sag)) + 1;
		
		return b;
	}
	
	int boy(Avldugum dugum) {
		if(dugum == null) {
			return 0;
		}
		else {
			return dugum.boy;
		}
	}
	
	int denge(Avldugum dugum) {
		return boy(dugum.sol) - boy(dugum.sag);
	}
	
	int max(int a, int b) {
		if (a < b) {
			return b;
		}
		else {
			return a;
		}
	}
	
	void araGezinti(Avldugum dugum) {
		if (dugum.sol != null) {
			araGezinti(dugum.sol);
		}
		System.out.println(dugum.icerik + " | ");
		
		if (dugum.sag != null) {
			araGezinti(dugum.sag);
		}
	}
}
