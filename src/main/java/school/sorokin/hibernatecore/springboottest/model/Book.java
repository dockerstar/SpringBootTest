package school.sorokin.hibernatecore.springboottest.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record Book(
        @JsonProperty("id")
        Long book_id,

        @NotBlank
        @Size(max = 30)
        String title,

        @NotBlank
        @Size(max = 30)
        String author,

        @NotBlank
        String isbn
) {
}
