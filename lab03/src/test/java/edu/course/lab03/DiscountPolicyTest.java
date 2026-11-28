package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscountPolicyTest {

    @Test
    void noDiscount() {
        DiscountPolicy policy = new NoDiscount();

        assertEquals(100.0, policy.apply(100), 0.0001);
    }

    @Test
    void noDiscountWithZeroPrice() {
        DiscountPolicy policy = new NoDiscount();

        assertEquals(0.0, policy.apply(0), 0.0001);
    }

    @Test
    void percentDiscount() {
        DiscountPolicy policy = new PercentDiscount(20);

        assertEquals(80.0, policy.apply(100), 0.0001);
    }

    @Test
    void boundaryPercentDiscount() {
        assertEquals(100.0,
                new PercentDiscount(0).apply(100), 0.0001);

        assertEquals(0.0,
                new PercentDiscount(100).apply(100), 0.0001);
    }

    @Test
    void invalidPercent() {
        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(-1));

        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(101));

        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(Double.NaN));
    }

    @Test
    void invalidPrice() {
        assertThrows(IllegalArgumentException.class,
                () -> new NoDiscount().apply(-100));

        assertThrows(IllegalArgumentException.class,
                () -> new PercentDiscount(20).apply(-100));
    }

    @Test
    void replacePolicy() {
        PriceCalculator calculator =
                new PriceCalculator(new NoDiscount());

        assertEquals(100.0,
                calculator.calculate(100), 0.0001);

        calculator =
                new PriceCalculator(new PercentDiscount(20));

        assertEquals(80.0,
                calculator.calculate(100), 0.0001);
    }

    @Test
    void invalidPolicy() {
        assertThrows(IllegalArgumentException.class,
                () -> new PriceCalculator(null));
    }
}