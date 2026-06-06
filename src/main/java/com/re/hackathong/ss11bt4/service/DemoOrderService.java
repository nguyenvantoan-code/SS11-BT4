package com.re.hackathong.ss11bt4.service;

import java.math.BigDecimal;

public class DemoOrderService {

    public Receipt checkout(Order order) {
        if (order == null) {
            throw new IllegalArgumentException("order missing");
        }

        if (order.getTotal().compareTo(new BigDecimal("100")) > 0) {
            order.applyDiscount(new BigDecimal("10"));
            return new Receipt(order, true);
        } else {
            return new Receipt(order, false);
        }
    }

    // Simple model classes included for demo/testing
    public static class Order {
        private BigDecimal total;

        public Order(BigDecimal total) {
            this.total = total == null ? BigDecimal.ZERO : total;
        }

        public BigDecimal getTotal() {
            return total;
        }

        public void applyDiscount(BigDecimal amount) {
            if (amount == null) return;
            this.total = this.total.subtract(amount);
            if (this.total.compareTo(BigDecimal.ZERO) < 0) {
                this.total = BigDecimal.ZERO;
            }
        }
    }

    public static class Receipt {
        private final Order order;
        private final boolean discountApplied;

        public Receipt(Order order, boolean discountApplied) {
            this.order = order;
            this.discountApplied = discountApplied;
        }

        public Order getOrder() {
            return order;
        }

        public boolean isDiscountApplied() {
            return discountApplied;
        }
    }
}

