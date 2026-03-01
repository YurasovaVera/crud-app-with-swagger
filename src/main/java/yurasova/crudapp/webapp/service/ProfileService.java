package yurasova.crudapp.webapp.service;

import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import yurasova.crudapp.webapp.dto.ProfileDto;
import yurasova.crudapp.webapp.entity.Profile;
import yurasova.crudapp.webapp.repository.ProfileRepository;
import yurasova.crudapp.webapp.request.ProfileCreateRequest;
import yurasova.crudapp.webapp.utils.PasswordHasher;

@Service
@Transactional
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final PasswordHasher passwordHasher;

    public ProfileService(ProfileRepository profileRepository, PasswordHasher passwordHasher) {
        this.profileRepository = profileRepository;
        this.passwordHasher = passwordHasher;
    }

    public ProfileDto getProfileDtoByLogin(String login) {
        return profileRepository.findByLogin(login)
                .map(ProfileDto::fromEntityToDto)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "The user was not found.")
                );
    }

    public void createProfile(ProfileCreateRequest createProfileRequest) {
        if (profileRepository.findByLogin(createProfileRequest.login()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "The user with this login already exists.");
        }

        String hashedPassword = passwordHasher.getHashPassword(createProfileRequest.password());

        Profile profile = new Profile(createProfileRequest.login(),hashedPassword);

        profileRepository.save(profile);
    }
}
