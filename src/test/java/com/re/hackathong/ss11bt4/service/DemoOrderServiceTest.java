package com.re.hackathong.ss11bt4.service;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class DemoOrderServiceTest {

    @Test
    void checkout_appliesDiscount_whenTotalGreaterThan100() {
        DemoOrderService service = new DemoOrderService();
        DemoOrderService.Order order = new DemoOrderService.Order(new BigDecimal("150"));

        DemoOrderService.Receipt receipt = service.checkout(order);

        assertTrue(receipt.isDiscountApplied());
        assertEquals(new BigDecimal("140"), receipt.getOrder().getTotal());
    }

    @Test
    void checkout_noDiscount_whenTotalLessOrEqual100() {
        DemoOrderService service = new DemoOrderService();
        DemoOrderService.Order order = new DemoOrderService.Order(new BigDecimal("80"));

        DemoOrderService.Receipt receipt = service.checkout(order);

        assertFalse(receipt.isDiscountApplied());
        assertEquals(new BigDecimal("80"), receipt.getOrder().getTotal());
    }

    @Test
    void checkout_throws_whenOrderIsNull() {
        DemoOrderService service = new DemoOrderService();
        assertThrows(IllegalArgumentException.class, () -> service.checkout(null));
    }
}

