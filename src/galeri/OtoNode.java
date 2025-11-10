package galeri;

public class OtoNode {

	public OtoNode(String plaka, String marka, String model, String renk, int alisfiyat,String aciklama) {
		
		this.plaka = plaka;
		this.marka = marka;
		this.model = model;
		this.renk = renk;
		this.alisfiyat = alisfiyat;
	
		this.aciklama = aciklama;
	}

	String plaka;
	String marka;
	String model;
	String renk;
	int alisfiyat;
	int satisfiyat;
	String aciklama;
	
	OtoNode next;
	
}
