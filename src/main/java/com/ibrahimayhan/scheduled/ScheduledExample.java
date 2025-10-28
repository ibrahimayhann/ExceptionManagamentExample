package com.ibrahimayhan.scheduled;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component//bean oluşması için gerekli
public class ScheduledExample {

	@Scheduled(cron = "* * * * */5 *")//bu crondaki yıldızlar saniye dakika saat gün ... temsil eder
	//  / işareti yapınca her anlamına geliyor istediğimiz zamana göre ayarlayıp kullanabiliriz mesela her sabah 7 de stok fiyat güncellemesi yaparken ("0 0 7 * * *)
	public void selamla() {
		System.out.println("Merhaba");
	}
	
	
	
	/* 
	 	0 0/10 * * * *
		Her 10 dakikada bir çalışır
		(dakika alanında: 0, 10, 20, 30, 40, 50)
		
	 	0 0 9-17/2 * * *
		Sabah 9 ile akşam 17 arasında, her 2 saatte bir çalışır
		(Saat: 9, 11, 13, 15, 17)
	 */
}
