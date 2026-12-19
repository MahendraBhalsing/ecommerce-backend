package com.mahendra.ecommerce.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Payment integration STUB - implement Razorpay test mode yourself (great learning task).
 *
 * TODO 1: Add Razorpay Java SDK dependency (com.razorpay:razorpay-java) and read
 *         app.razorpay.key-id / key-secret from application.yml (env vars, never hardcode).
 * TODO 2: POST /api/payments/create-order
 *         - Load the user's PLACED order, convert total to paise (amount * 100).
 *         - Create Razorpay order: razorpayClient.orders.create(JSONObject with amount, currency "INR", receipt = order id).
 *         - Save razorpayOrderId on a Payment entity linked to the Order; return it to the frontend
 *           so Razorpay Checkout can open.
 * TODO 3: POST /api/payments/webhook (permitAll in SecurityConfig, verified by signature)
 *         - Read raw request body + "X-Razorpay-Signature" header.
 *         - Verify: Utils.verifyWebhookSignature(body, signature, webhookSecret).
 *         - On "payment.captured": mark Payment SUCCESS and Order status PAID (idempotently -
 *           webhooks can arrive more than once, so check current status first).
 *         - On "payment.failed": mark Payment FAILED, keep order PLACED so user can retry.
 * TODO 4: Never trust the frontend's "payment success" callback alone - only the
 *         signature-verified webhook (or server-side fetch) should mark an order PAID.
 */
@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @PostMapping("/create-order")
    public ResponseEntity<Map<String, String>> createPaymentOrder() {
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("message", "TODO: implement Razorpay test-mode order creation"));
    }

    @PostMapping("/webhook")
    public ResponseEntity<Map<String, String>> webhook(@RequestBody String payload,
                                                       @RequestHeader(value = "X-Razorpay-Signature", required = false) String signature) {
        // TODO: verify signature with app.razorpay.webhook-secret before trusting payload.
        return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED)
                .body(Map.of("message", "TODO: implement Razorpay webhook with signature verification"));
    }
}
