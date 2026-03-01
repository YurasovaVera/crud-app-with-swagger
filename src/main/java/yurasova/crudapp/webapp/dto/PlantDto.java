package yurasova.crudapp.webapp.dto;

import yurasova.crudapp.webapp.entity.Plant;

public record PlantDto (Long id, String name, int age, Long profileId) {
    public static  PlantDto fromEntityToPlantDto(Plant plant) {
        return new PlantDto(plant.getId(), plant.getName(), plant.getAge(), plant.getProfile().getId());
    }
}
