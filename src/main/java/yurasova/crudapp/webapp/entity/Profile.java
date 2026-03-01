package yurasova.crudapp.webapp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Table(name = "profile")
@NoArgsConstructor
@AllArgsConstructor
public class Profile  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    @NotBlank
    @Size(min = 4, max = 255)
    private String login;

    @Column(nullable = false)
    @NotBlank
    @Size(min = 6, max = 255)
    private String password;

    public Profile(String login, String hashedPassword) {
        this.login = login;
        this.password = hashedPassword;
    }
}
