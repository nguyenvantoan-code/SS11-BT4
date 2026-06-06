TEST CHECKLIST — Hệ thống Quản lý Đơn hàng

Mục tiêu: Mỗi feature quan trọng cần có test cho cả success và failure path; test phải cung cấp assertions mạnh và mô phỏng dependencies (success, failure, exception).

1) Authentication
- A-01 Login thành công: valid credentials -> 200 + tokens
- A-02 Login thất bại: sai mật khẩu -> 401 + no token
- A-03 Login bị khóa/inactive -> 403/423
- A-04 Refresh token success/fail
- A-05 Password reset email success/fail

2) Checkout / Order creation
- C-01 Checkout thành công (inventory đủ, address OK, payment method) -> 201, order created
- C-02 Checkout fail: out-of-stock -> 409, no order
- C-03 Promotion/discount applied and not applied
- C-04 Invalid address -> 400
- C-05 Guest checkout
- C-06 Idempotency (duplicate requests)
- C-07 Invalid amount (<=0) -> 400
- C-08 Concurrency: last item race condition

3) Payment
- P-01 Payment success -> order PAID
- P-02 Payment declined -> PAYMENT_FAILED
- P-03 Payment network exception -> retry path then success/fail
- P-04 Zero/Negative amount -> validation error
- P-05 Duplicate payment idempotency
- P-06 Currency mismatch handling
- P-07 Capture/authorize flows
- P-08 Timeout handling

4) Refund
- R-01 Full refund success
- R-02 Partial refund
- R-03 Refund exceeding paid amount -> reject
- R-04 Non-refundable orders -> reject
- R-05 Refund gateway failure -> retry/compensation
- R-06 Idempotent refunds
- R-07 Authorization for refund
- R-08 Rounding and currency precision

5) Order status & transitions
- S-01 Valid flow: CREATED -> PAID -> SHIPPED -> DELIVERED
- S-02 Block invalid transitions
- S-03 Auto-cancel unpaid orders after TTL
- S-04 Cancel behavior before/after payment
- S-05 Shipment only when PAID
- S-06 Partial shipments
- S-07 Idempotent state-change endpoints
- S-08 Audit trail for state changes

6) Notifications & external integrations
- N-01 Order confirmation email success/fail
- N-02 Retry email on failure
- N-03 Webhook delivery success/fail

7) Concurrency, validation, security
- E-01 Input validation: long strings, injections
- E-02 Permission checks for sensitive actions
- E-03 Rate limiting for login/payment
- E-04 Atomic inventory decrement
- E-05 Logging/monitoring for errors
- E-06 Regression tests for staging bugs (one test per bug)

Test data examples
- Order payload / checkout: cartId, userId, shippingAddress, paymentMethodId, couponCode
- Payment mocks: success, declined, network error (exception)

Branch coverage mapping guidance
- For each if/else/switch, write at least 2 tests (true/false)
- For try/catch, write test that throws exception to run catch branch
- For boolean expressions, test combinations to cover each operand effect
- For critical features aim branch coverage >= 85–90%

CI & tooling recommendations
- Use JaCoCo with branch coverage enabled (Java)
- Add `jacocoTestCoverageVerification` in Gradle to gate branch coverage for critical modules
- Use PIT mutation testing to detect weak assertions
- When bugs found in staging, add regression test before closing ticket

Ghi chú cuối
- Ưu tiên viết tests P0 (Auth, Checkout, Payment, Refund, State transitions)
- Khi cần, tôi có thể viết mẫu unit tests cho một lớp cụ thể (ví dụ `OrderService`) để làm template cho nhóm.

