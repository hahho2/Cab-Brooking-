package com.cabbooking.service;

import com.cabbooking.entity.Payment;
import com.cabbooking.entity.Ride;
import com.cabbooking.repository.PaymentRepository;
import com.cabbooking.repository.RideRepository;
import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    @Value("${stripe.api.key}")
    private String stripeApiKey;

    private final PaymentRepository paymentRepository;
    private final RideRepository rideRepository;

    @PostConstruct
    public void init() {
        Stripe.apiKey = stripeApiKey;
    }

    public String createPaymentIntent(Long rideId) throws Exception {
        Ride ride = rideRepository.findById(rideId).orElseThrow();

        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount((long) (ride.getFare() * 100))
                .setCurrency("usd")
                .build();

        PaymentIntent intent = PaymentIntent.create(params);

        Payment payment = Payment.builder()
                .ride(ride)
                .amount(ride.getFare())
                .paymentStatus("PENDING")
                .stripePaymentId(intent.getId())
                .build();

        paymentRepository.save(payment);

        return intent.getClientSecret();
    }
}
