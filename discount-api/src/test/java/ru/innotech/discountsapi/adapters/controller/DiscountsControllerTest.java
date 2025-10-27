package ru.innotech.discountsapi.adapters.controller;

import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import ru.innotech.discountsapi.DiscountTestUtil;
import ru.innotech.discountapi.core.model.Discount;

import static org.hamcrest.Matchers.hasSize;

class DiscountsControllerTest extends AbstractIntegrationTest {

    @Test
    void whenGetDiscountsThenSuccess() throws Exception {
        Discount discount1 = DiscountTestUtil.discount1Mock();
        Discount discount2 = DiscountTestUtil.discount2Mock();
        discountsRepository.save(discount1);
        discountsRepository.save(discount2);

        mockMvc.perform(
                MockMvcRequestBuilders.get("/api/v1/discounts")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpectAll(MockMvcResultMatchers.status().isOk(),
                MockMvcResultMatchers.jsonPath("$", hasSize(2))
        );
    }
}
