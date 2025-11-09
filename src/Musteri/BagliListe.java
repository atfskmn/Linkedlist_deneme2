package Musteri;

public class BagliListe {
	
	MusteriNode head=null;
	MusteriNode tail=null;
    
	// Listeye yeni müşteri ekle
	public void ekle(int id, String ad, String soyad, String tel, String adres, String urun) {
		MusteriNode yeni = new MusteriNode(id, ad, soyad, tel, adres, urun);
		if (head == null) {
			head = tail = yeni;
		} else {
			tail.next = yeni;
			yeni.prev = tail;
			tail = yeni;
		}
	}

	// ID ile arama
	public MusteriNode ara(int id) {
		MusteriNode curr = head;
		while (curr != null) {
			if (curr.id == id) return curr;
			curr = curr.next;
		}
		return null;
	}

	// ID ile silme
	public boolean sil(int id) {
		MusteriNode hedef = ara(id);
		if (hedef == null) return false;

		if (hedef.prev != null) hedef.prev.next = hedef.next;
		else head = hedef.next; // başı sil

		if (hedef.next != null) hedef.next.prev = hedef.prev;
		else tail = hedef.prev; // sonu sil

		// temizle referanslar
		hedef.next = null;
		hedef.prev = null;
		return true;
	}

	// ID ile güncelleme
	public boolean guncelle(int id, String ad, String soyad, String tel, String adres, String urun) {
		MusteriNode hedef = ara(id);
		if (hedef == null) return false;
		hedef.ad = ad;
		hedef.soyad = soyad;
		hedef.tel = tel;
		hedef.adres = adres;
		hedef.urun = urun;
		return true;
	}

	// Tüm müşterileri yazdır
	public void yazdir() {
		if (head == null) {
			System.out.println("Liste boş.");
			return;
		}
		MusteriNode curr = head;
		System.out.println("ID | Ad Soyad | Tel | Adres | Urun");
		while (curr != null) {
			System.out.printf("%d | %s %s | %s | %s | %s\n", curr.id, curr.ad, curr.soyad, curr.tel, curr.adres, curr.urun);
			curr = curr.next;
		}
	}

	// Çıkış (sadece mesaj)
	public void cikis() {
		System.out.println("Programdan çıkılıyor...");
	}

}
