package yurasova.crudapp.webapp.utils;

import org.springframework.stereotype.Service;

@Service
public class PasswordHasher {
    private final String SALT = "x6lpr7fhi0";
    public String getHashPassword(String password) {
        return Integer.toString((password + SALT).hashCode());
    }
}
