package yurasova.crudapp.webapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import yurasova.crudapp.webapp.dto.ProfileDto;
import yurasova.crudapp.webapp.request.ProfileCreateRequest;
import yurasova.crudapp.webapp.service.ProfileService;

@Validated
@RestController
@RequestMapping("/api/v1/user")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @Operation(summary = "User search by login.")
    @GetMapping("/by-login/{login}")
    public ProfileDto findByLogin(@PathVariable String login) {
        return profileService.getProfileDtoByLogin(login);
    }

    @Operation(summary = "Create a profile.")
    @PostMapping("/create")
    public ResponseEntity<?> create(@RequestBody @Valid ProfileCreateRequest profileCreateRequest) {
        profileService.createProfile(profileCreateRequest);
        return ResponseEntity.ok("The profile has been created.");
    }
}
