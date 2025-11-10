package galeri;

public class Uygulama {

	
	public static void main(String[] args) {
		BagliListe liste=new BagliListe();
		int secim;
		
		while(true) {
			System.out.println("**********OTO GALERİ UYGULAMASINA HOŞGELDİNİZ**********");
			System.out.println("1- Araç Ekle");
			System.out.println("2- Araç Sil");
			System.out.println("3- Galeriyi Listele");
			System.out.println("4- Çıkış");
			System.out.println("Lütfen yapmak istediğiniz işlemi seçiniz:");
			
			secim=liste.scanner.nextInt();
			liste.scanner.nextLine();
			
			switch(secim) {
			case 1:
				liste.ekle();
				break;
			case 2:
				liste.sil();
				break;
			case 3:
				liste.listele();
				break;
			case 4:
				System.out.println("Uygulamadan çıkılıyor...");
				System.exit(0);
				break;
			default:
				System.out.println("Geçersiz seçim yaptınız. Lütfen tekrar deneyiniz.");
			}
		}
	}
}
