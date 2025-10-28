package com.ibrahimayhan.exception;

import lombok.Getter;

@Getter
public enum MessageType {
	
	NO_RECORD_EXIST("1001", "Kayıt bulunamadı."),
    GENERAL_EXCEPTION("9999", "Genel bir hata oluştu."),
    VALIDATION_ERROR("1002", "Doğrulama hatası."),
    DATABASE_ERROR("1003", "Veritabanı hatası."),
    ACCESS_DENIED("1004", "Erişim reddedildi."),
    DUPLICATE_RECORD("1005", "Aynı kayıt zaten mevcut.");
	
	private String code;
	
	private String message;
	
	private MessageType(String code,String message) {

		this.code=code;
		this.message=message;
		
	}

}
