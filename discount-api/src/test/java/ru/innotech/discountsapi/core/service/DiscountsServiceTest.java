package ru.innotech.discountsapi.core.service;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.innotech.discountapi.adapters.controller.dto.response.DiscountResponse;
import ru.innotech.discountapi.adapters.repository.DiscountsRepository;
import ru.innotech.discountapi.core.mapper.DiscountMapper;
import ru.innotech.discountapi.core.service.DiscountService;

import java.util.List;

import static ru.innotech.discountsapi.DiscountTestUtil.discount1Mock;
import static ru.innotech.discountsapi.DiscountTestUtil.discount1ResponseMock;
import static ru.innotech.discountsapi.DiscountTestUtil.discount2Mock;
import static ru.innotech.discountsapi.DiscountTestUtil.discount2ResponseMock;


@ExtendWith(MockitoExtension.class)
class DiscountsServiceTest {
    @Mock
    private DiscountMapper discountMapper;
    @Mock
    private DiscountsRepository discountsRepository;

    @InjectMocks
    private DiscountService discountService;

    @Test
    void whenGetDiscountsThenSuccess() {
        Mockito.when(discountsRepository.findAll()).thenReturn(List.of(discount1Mock(), discount2Mock()));
        Mockito.when(discountMapper.toDto(discount1Mock())).thenReturn(discount1ResponseMock());
        Mockito.when(discountMapper.toDto(discount2Mock())).thenReturn(discount2ResponseMock());
        List<DiscountResponse> expected = List.of(discount1ResponseMock(), discount2ResponseMock());
        List<DiscountResponse> actual = discountService.getDiscounts();
        Assertions.assertEquals(expected, actual);
    }
}
