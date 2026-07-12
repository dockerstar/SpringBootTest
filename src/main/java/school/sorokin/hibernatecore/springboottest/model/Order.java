package school.sorokin.hibernatecore.springboottest.model;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Order(
        Long order_id,
        String title,
        Integer quantityProduct,
        BigDecimal price
) {
}
