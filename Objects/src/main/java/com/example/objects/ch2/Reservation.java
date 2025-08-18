package com.example.objects.ch2;

public class Reservation {

    private Customer customer;
    private Screening screening;
    private Money fee;
    private long audienceCount;

    public Reservation(Customer customer, Screening screening, Money fee, long audienceCount) {
        this.customer = customer;
        this.screening = screening;
        this.fee = fee;
        this.audienceCount = audienceCount;
    }
}
