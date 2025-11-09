package Musteri;

public class MusteriNode {
	
	public MusteriNode(int id, String ad, String soyad, String tel, String adres, String urun) {
		super();
		this.id = id;
		this.ad = ad;
		this.soyad = soyad;
		this.tel = tel;
		this.adres = adres;
		this.urun = urun;
		next=null;
		prev=null;
		
	}
	//çift yönlü olacak
	int id;
	String ad;
	String soyad;
	String tel;
	String adres;
	String urun;
	
	MusteriNode next;
	MusteriNode prev;

}
