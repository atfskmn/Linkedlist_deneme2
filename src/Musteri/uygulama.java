package Musteri;

import java.util.Scanner;

public class uygulama {

	public static void main(String[] args) {
		BagliListe liste = new BagliListe();
		Scanner sc = new Scanner(System.in);
		while (true) {
			System.out.println("\n--- Müşteri Kayıt ---");
			System.out.println("1. Ekle");
			System.out.println("2. Sil");
			System.out.println("3. Güncelle");
			System.out.println("4. Ara");
			System.out.println("5. Yazdır");
			System.out.println("6. Çıkış");
			System.out.print("Seçiminiz: ");
			String sec = sc.nextLine().trim();
			switch (sec) {
			case "1":
				try {
					System.out.print("ID: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.print("Ad: ");
					String ad = sc.nextLine();
					System.out.print("Soyad: ");
					String soyad = sc.nextLine();
					System.out.print("Tel: ");
					String tel = sc.nextLine();
					System.out.print("Adres: ");
					String adres = sc.nextLine();
					System.out.print("Urun: ");
					String urun = sc.nextLine();
					liste.ekle(id, ad, soyad, tel, adres, urun);
					System.out.println("Müşteri eklendi.");
				} catch (NumberFormatException e) {
					System.out.println("Geçersiz ID.");
				}
				break;
			case "2":
				try {
					System.out.print("Silinecek ID: ");
					int id = Integer.parseInt(sc.nextLine());
					boolean ok = liste.sil(id);
					System.out.println(ok ? "Silindi." : "ID bulunamadı.");
				} catch (NumberFormatException e) {
					System.out.println("Geçersiz ID.");
				}
				break;
			case "3":
				try {
					System.out.print("Güncellenecek ID: ");
					int id = Integer.parseInt(sc.nextLine());
					System.out.print("Yeni Ad: ");
					String ad = sc.nextLine();
					System.out.print("Yeni Soyad: ");
					String soyad = sc.nextLine();
					System.out.print("Yeni Tel: ");
					String tel = sc.nextLine();
					System.out.print("Yeni Adres: ");
					String adres = sc.nextLine();
					System.out.print("Yeni Urun: ");
					String urun = sc.nextLine();
					boolean ok = liste.guncelle(id, ad, soyad, tel, adres, urun);
					System.out.println(ok ? "Güncellendi." : "ID bulunamadı.");
				} catch (NumberFormatException e) {
					System.out.println("Geçersiz ID.");
				}
				break;
			case "4":
				try {
					System.out.print("Aranacak ID: ");
					int id = Integer.parseInt(sc.nextLine());
					MusteriNode m = liste.ara(id);
					if (m == null) System.out.println("Bulunamadı.");
					else System.out.printf("Bulundu: %d | %s %s | %s | %s | %s\n", m.id, m.ad, m.soyad, m.tel, m.adres, m.urun);
				} catch (NumberFormatException e) {
					System.out.println("Geçersiz ID.");
				}
				break;
			case "5":
				liste.yazdir();
				break;
			case "6":
				liste.cikis();
				sc.close();
				return;
			default:
				System.out.println("Geçersiz seçim.");
			}
		}
	}

}
