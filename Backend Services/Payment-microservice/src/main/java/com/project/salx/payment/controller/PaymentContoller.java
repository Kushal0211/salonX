package com.project.salx.payment.controller;


import com.project.salx.payment.domain.PaymentMethod;
import com.project.salx.payment.modal.PaymentOrder;
import com.project.salx.payment.payload.dto.BookingDTO;
import com.project.salx.payment.payload.dto.UserDTO;
import com.project.salx.payment.payload.response.PaymentLinkResponse;
import com.project.salx.payment.service.PaymentService;
import com.razorpay.RazorpayException;
import com.stripe.exception.StripeException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/payment")
@RequiredArgsConstructor

public class PaymentContoller {

    private final PaymentService paymentService;

    @PostMapping("/create")
    public ResponseEntity<PaymentLinkResponse> createPaymentLink(
            @RequestBody BookingDTO bookingDTO,
            @RequestParam PaymentMethod paymentMethod
            ) throws StripeException, RazorpayException {

        UserDTO user = new UserDTO();
        user.setFullName("Kushal");
        user.setId(1L);
        user.setEmail("kp@gmail.com");

        PaymentLinkResponse res = paymentService.createOrder(user,bookingDTO,paymentMethod);
        return ResponseEntity.ok(res);
    }

    @GetMapping("/{paymentOrderId}")
    public ResponseEntity<PaymentOrder> getPaymentByOrderId(
            @PathVariable Long paymentOrderId
    ) throws Exception {
        PaymentOrder order = paymentService.getPaymentOrderById(paymentOrderId);
        return ResponseEntity.ok(order);
    }


    @PatchMapping("/proceed")
    public ResponseEntity<Boolean> proccedPaymentOrder(
            @RequestParam String paymentId,
            @RequestParam String paymentLinkId
    ) throws Exception {
        PaymentOrder paymentOrder = paymentService.getPaymentOrderByPaymentId(paymentLinkId);

        Boolean res = paymentService.ProceedPaymentOrder(paymentOrder,paymentId,paymentLinkId);

        return ResponseEntity.ok(res);
    }
}
