package com.senakaleli.archivia_library.exception;

import lombok.Getter;

@Getter
public enum MessageType {

    RECORD_NOT_FOUND("1004", "Kayıt bulunamadı"),
    VALIDATION_ERROR("1002", "Doğrulama hatası"),
    UNKNOWN_ERROR("9999", "Beklenmedik bir hata oluştu"),

    DUPLICATE_ISBN("2001", "Bu ISBN numarasına sahip bir kitap zaten mevcut"),
    DUPLICATE_MEMBER_EMAIL("2002", "Bu e-posta adresine sahip bir üye zaten mevcut"),
    BOOK_NOT_AVAILABLE("2003", "Kitap stokta bulunmadığı için ödünç verilemez"),
    MEMBER_HAS_OVERDUE_BOOK("2004", "Üyenin gecikmiş kitabı bulunduğu için yeni kitap verilemez"),
    LOAN_NOT_FOUND("2005", "İade edilmeye çalışılan kitap için aktif bir ödünç alma kaydı bulunamadı"),
    BOOK_ALREADY_RETURNED("2006",  "Kitap zaten iade edilmiş."),
    USERNAME_ALREADY_TAKEN("2007", "Bu kullanıcı adı zaten alınmış"),

    UNAUTHORIZED("4001", "Kimlik doğrulaması gerekiyor. Lütfen giriş yapın."),
    ACCESS_DENIED("4003", "Bu işlemi yapmak için yetkiniz bulunmamaktadır");


    private String code;
    private String message;

    MessageType(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
