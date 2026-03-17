package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.in.rest;


import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.PlantDto;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.PlantQueryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.awt.print.Pageable;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/plants")
@RequiredArgsConstructor
public class PlantsController {
    private final PlantQueryService plantQueryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PlantDto> createPlant(
            @RequestPart("data") CreatePlantRequest createPlantRequest,
            @RequestPart("image") MultipartFile image){
        return ResponseEntity.status(201).body(plantQueryService.addPlant(createPlantRequest.getScientificName(),createPlantRequest.getCommonNames().stream().map(CommonNameRequest::toDomain).collect(Collectors.toList()), createPlantRequest.getDescription(),createPlantRequest.getConfusablePlantRequests().stream().map(ConfusablePlantRequest::toDomain).collect(Collectors.toList()), image));
    }

    @GetMapping
    public ResponseEntity<List<PlantDto>> getPlants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        return ResponseEntity.ok(plantQueryService.fetchPlantsByPage(size,page));}

    @GetMapping("semantic-search")
    public ResponseEntity<List<PlantDto>> simpleFetch(
    @RequestParam(defaultValue = "") String query,
    @RequestParam(defaultValue = "") int limit
        ){
        return ResponseEntity.ok(plantQueryService.simpleSearchForPlants(query,limit));
    }
}
