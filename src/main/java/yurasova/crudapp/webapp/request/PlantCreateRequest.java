package yurasova.crudapp.webapp.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PlantCreateRequest(
        @Size(min =1 , message = "The plant name should not be empty.")
        String name,
        @Positive
        int age,
        Long profileId
) {
}
