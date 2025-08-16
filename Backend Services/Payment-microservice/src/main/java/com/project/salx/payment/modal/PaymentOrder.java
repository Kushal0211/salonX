package com.project.salx.payment.modal;


import com.project.salx.payment.domain.PaymentMethod;
import com.project.salx.payment.domain.PaymentOrderStatus;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Long amount;

    private PaymentOrderStatus status = PaymentOrderStatus.PENDING;

    private PaymentMethod paymentMethod;

    private String paymentLinkId;

    private Long userId;

    @Column(nullable = false)
    private Long salonId;

    private Long bookingId;
}
