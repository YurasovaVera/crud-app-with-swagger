package yurasova.crudapp.webapp.request;

import org.hibernate.validator.constraints.Length;

public record ProfileCreateRequest(
        @Length(min=4, message = "The login must be at least 4 characters long.")
        String login,
        @Length(min = 6, message = "The password must be at least 6 characters long.")
        String password
) {
}
