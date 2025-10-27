package ru.innotech.discountapi.adapters.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.innotech.discountapi.core.model.Discount;

public interface DiscountsRepository extends JpaRepository<Discount, Long> {
}
