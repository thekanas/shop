package ru.innotech.discountsapi;

import java.math.BigDecimal;
import lombok.experimental.UtilityClass;
import ru.innotech.discountapi.adapters.controller.dto.response.DiscountResponse;
import ru.innotech.discountapi.core.model.Discount;


@UtilityClass
public class DiscountTestUtil {
    public static Discount discount1Mock() {
        return Discount.builder()
                .productId(1L)
                .discount(BigDecimal.valueOf(30))
                .build();
    }

    public static Discount discount2Mock() {
        return Discount.builder()
                .productId(2L)
                .discount(BigDecimal.valueOf(20))
                .build();
    }

    public static DiscountResponse discount1ResponseMock() {
        return new DiscountResponse(
                1L,
                BigDecimal.valueOf(30));
    }

    public static DiscountResponse discount2ResponseMock() {
        return new DiscountResponse(
                2L,
                BigDecimal.valueOf(20));
    }
}
