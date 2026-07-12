package school.sorokin.hibernatecore.springboottest.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record User(
        @JsonProperty("id")
        Long user_id,

        @NotBlank(message = "Поле name не должно быть пустым")
        String name,
        List<Order> orderList
) {
}
