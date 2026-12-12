package com.miguelflores.paymentswitch.Model;

import com.miguelflores.paymentswitch.Model.enums.Currency;
import jakarta.persistence.*;

@Entity
public class Account {
    @Id
    @GeneratedValue
    private Long id;

    @Column(nullable = false, unique = true, length=20)
    private String cci;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable= false)
    private Client owner;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Currency currency;

    @Column(nullable = false)
    private long balanceCents =0;

    @Column(nullable = false)
    private boolean negativeAllowed;

    protected Account(){}

    public Account(String cci, Client owner, Currency currency, boolean negativeAllowed){
        this.cci= cci;
        this.owner=owner;
        this.currency=currency;
        this.negativeAllowed=negativeAllowed;

    }
}
