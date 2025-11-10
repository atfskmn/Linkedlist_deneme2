package galeri;

import java.util.Scanner;

public class BagliListe {
	
	Scanner scanner =new Scanner(System.in);
	OtoNode head=null;
	OtoNode tail=null;
 	
	
	String plaka;
	String marka;
	String model;
	String renk;
	int alisfiyat;
	int satisfiyat;
	String aciklama;
	
	void ekle() {
		
		System.out.println("Galeriye kaydetmek istediğiniz aracın bilgilerini giriniz:");
		System.out.println("plaka:"); plaka=scanner.nextLine();
		System.out.println("marka:"); marka=scanner.nextLine();
		System.out.println("model:"); model=scanner.nextLine();
		System.out.println("renk:"); renk=scanner.nextLine();
		System.out.println("alış fiyatı:"); alisfiyat=scanner.nextInt();
		scanner.nextLine();
		System.out.println("açıklama:"); aciklama=scanner.nextLine();
		
		
		OtoNode arac=new OtoNode(plaka,marka,model,renk,alisfiyat,aciklama);
		
		if(head==null) {
			head=arac;
			tail=arac;
		tail.next=null;
		
		System.out.println("Aracınız galeriye kaydedilmiştir.");
		
		}
		else {
			arac.next=head;
			head=arac;
			tail.next=null;
			System.out.println("Aracınız galeriye kaydedilmiştir.");
		}
		
		
		
		
	}
	
	
	void sil() {
		if(head==null) {
			System.out.println("Galeride silinecek araç bulunmamaktadır.");
		}
		else {
			System.out.println("Galeriden silinecek aracın plakasını giriniz:");
			plaka=scanner.nextLine();
			
			if (head==tail && head.plaka.equals(plaka)) {
				head=null;
				tail=null;
				System.out.println("Araç galeriden silinmiştir.");
			}
			else if(head.plaka.equals(plaka)) {
				head=head.next;
				System.out.println("Araç galeriden silinmiştir.");
			}
			else {
				OtoNode temp=head;
				boolean bulundu=false;
				while(temp.next!=null) {
					if(temp.next.plaka.equals(plaka)) {
						temp.next=temp.next.next;
						bulundu=true;
						System.out.println("Araç galeriden silinmiştir.");
						break;
					}
					temp=temp.next;
				}
				if(!bulundu) {
					System.out.println("Girilen plakaya sahip araç galeride bulunmamaktadır.");
				}
				
			}
		}
		
		
		
		
		
	}
	
	void listele() {
		if(head==null) {
			System.out.println("Galeride listelenecek araç bulunmamaktadır.");
		}
		else {
			OtoNode temp=head;
			System.out.println("Galerideki araçlar:");
			while(temp!=null) {
				System.out.println("Plaka: "+temp.plaka+" Marka: "+temp.marka+" Model: "+temp.model+" Renk: "+temp.renk+" Alış Fiyatı: "+temp.alisfiyat+" Açıklama: "+temp.aciklama);
				temp=temp.next;
			}
		}
		
		
	}
	
	void ara() {
		if(head==null) {
			System.out.println("Galeride aranacak araç bulunmamaktadır.");
		}
		else {
			System.out.println("Aranacak aracın plakasını giriniz:");
			plaka=scanner.nextLine();
			OtoNode temp=head;
			boolean bulundu=false;
			while(temp!=null) {
				if(temp.plaka.equals(plaka)) {
					System.out.println("Araç bulundu: Plaka: "+temp.plaka+" Marka: "+temp.marka+" Model: "+temp.model+" Renk: "+temp.renk+" Alış Fiyatı: "+temp.alisfiyat+" Açıklama: "+temp.aciklama);
					bulundu=true;
					break;
				}
				temp=temp.next;
			}
			if(!bulundu) {
				System.out.println("Girilen plakaya sahip araç galeride bulunmamaktadır.");
			}
		}
		
		
	}
	
	
	
	
	
}
