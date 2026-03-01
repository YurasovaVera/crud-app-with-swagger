package yurasova.crudapp.webapp.dto;

import yurasova.crudapp.webapp.entity.Profile;

public record ProfileDto(Long id,
                         String login) {
    public static ProfileDto fromEntityToDto(Profile profile) {
        return new ProfileDto(profile.getId(), profile.getLogin());
    }
}
