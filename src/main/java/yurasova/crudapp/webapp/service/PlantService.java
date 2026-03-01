package yurasova.crudapp.webapp.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import yurasova.crudapp.webapp.dto.PlantDto;
import yurasova.crudapp.webapp.entity.Plant;
import yurasova.crudapp.webapp.entity.Profile;
import yurasova.crudapp.webapp.repository.PlantRepository;
import yurasova.crudapp.webapp.repository.ProfileRepository;
import yurasova.crudapp.webapp.request.PlantCreateRequest;
import yurasova.crudapp.webapp.request.PlantEditRequest;

import java.nio.file.AccessDeniedException;
import java.util.List;

import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
@Transactional
public class PlantService {
    private final PlantRepository plantRepository;
    private final ProfileRepository profileRepository;

    public PlantService(PlantRepository plantRepository, ProfileRepository profileRepository) {
        this.plantRepository = plantRepository;
        this.profileRepository = profileRepository;
    }

    public void createPlant(PlantCreateRequest plantCreateRequest) {
        Profile profile = profileRepository.findById(plantCreateRequest.profileId())
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND, "Profile not found with ID: " + plantCreateRequest.profileId()
                ));

        Plant plant = new Plant();
        plant.setName(plantCreateRequest.name());
        plant.setAge(plantCreateRequest.age());
        plant.setProfile(profile);

        plantRepository.save(plant);
    }
    public void editPlant(Long plantId,  PlantEditRequest plantEditRequest) {
        Plant plant = plantRepository.findById(plantId)
                .orElseThrow(() -> new ResponseStatusException(
                        NOT_FOUND,
                        "Plant with ID " + plantId + " not found"
                ));
        plant.setName(plantEditRequest.name());
        plant.setAge(plantEditRequest.age());
        plantRepository.save(plant);
    }

    public void delete(Long id) {
        if (plantRepository.existsById(id)) {
            plantRepository.deleteById(id);
        } else {
            throw new ResponseStatusException(
                    NOT_FOUND,
                    "Plant with ID " + id + " not found"
            );
        }
    }

    public List<PlantDto> findByName(String name) {
        List<PlantDto> plants = plantRepository.findByName(name);
        if (plants.isEmpty()) {
            throw new ResponseStatusException(
                    NOT_FOUND,
                    "No plants found with name: " + name
            );
        }
        return plants;
    }

    public PlantDto getById(Long id) {
        return plantRepository.findById(id)
                .map(PlantDto::fromEntityToPlantDto)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "The plant was not found."));
    }
}
