package yurasova.crudapp.webapp.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import yurasova.crudapp.webapp.dto.PlantDto;
import yurasova.crudapp.webapp.request.PlantCreateRequest;
import yurasova.crudapp.webapp.request.PlantEditRequest;
import yurasova.crudapp.webapp.service.PlantService;
import java.util.List;

@Validated
@RestController
@RequestMapping("/api/v1/user/plant")
public class PlantController {

    private final PlantService plantService;

    public PlantController(PlantService plantService) {
        this.plantService = plantService;
    }

    @Operation(summary = "Create a plant.")
    @PostMapping("/create")
    public ResponseEntity<?> createPlant(@RequestBody @Valid PlantCreateRequest plantCreateRequest) {
        plantService.createPlant(plantCreateRequest);
        return ResponseEntity.ok("The plant is created");
    }

    @Operation(summary = "Edit the plant.")
    @PatchMapping("/edit/{id}")
    public ResponseEntity<?> editPlant(@PathVariable Long id, @RequestBody @Valid PlantEditRequest plantEditRequest) {
        plantService.editPlant(id, plantEditRequest);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Removing the plant.")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePlant(@PathVariable Long id) {
        plantService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Search for a plant by name.")
    @PostMapping("/by-name")
    public List<PlantDto> findByName(@RequestParam String name) {
        return plantService.findByName(name);
    }

    @Operation(summary = "Search for a plant by id.")
    @GetMapping("/by-id/{id}")
    public PlantDto findById(@PathVariable Long id) {
        return plantService.getById(id);
    }
}
