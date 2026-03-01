package yurasova.crudapp.webapp.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import yurasova.crudapp.webapp.dto.PlantDto;
import yurasova.crudapp.webapp.entity.Plant;
import java.util.List;

@Repository
public interface PlantRepository extends CrudRepository<Plant, Long> {
    List<PlantDto> findByName(String name);
}

