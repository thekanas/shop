package ru.innotech.productapi.adapters.discount;

import java.util.List;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import ru.innotech.productapi.adapters.discount.dto.DiscountResponse;

@FeignClient(
        name = "discount-api",
        url = "${discount-api.url:http://discount-api:8080}"
)
public interface DiscountClient {

    @GetMapping("/api/v1/discounts")
    @CircuitBreaker(name = "discountApiCircuitBreaker")
    @Bulkhead(name = "discountApiBulkhead")
    @Retry(name = "discountApiRetry")
    List<DiscountResponse> getDiscounts();
}
