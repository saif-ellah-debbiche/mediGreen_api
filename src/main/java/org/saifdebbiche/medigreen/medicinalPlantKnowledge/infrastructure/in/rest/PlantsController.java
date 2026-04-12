package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.in.rest;


import lombok.RequiredArgsConstructor;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantDto;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantSearchResultDto;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.PlantService;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.application.service.plant.SimilarPlantResponse;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.ai.ImageRecongnition.PlantPrediction;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/plants")
@RequiredArgsConstructor
public class PlantsController {
    private final PlantService plantQueryService;

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PlantDto> createPlant(
            @RequestPart("data") PlantDto createPlantRequest,
            @RequestPart(value = "language",required = false) String language,
            @RequestPart("image") MultipartFile image){
        return ResponseEntity.status(201).body(plantQueryService.addPlant(createPlantRequest,image));
    }
    @PutMapping(value = "/{plantId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<PlantDto> updatePlant(
            @RequestPart("data") PlantDto updatePlantRequest,
            @PathVariable UUID plantId,
            @RequestPart(value = "image",required = false) MultipartFile image
    ){
        return ResponseEntity.status(201).body(plantQueryService.updatePlant(updatePlantRequest,plantId,image));
    }

    @GetMapping
    public ResponseEntity<List<PlantDto>> getPlants(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "en") String lang
    ) {

        return ResponseEntity.ok(plantQueryService.fetchPlantsByPage(size,page,lang));}

    @GetMapping("similarPlants/{plantId}")
    public ResponseEntity<List<SimilarPlantResponse>> getPlants(
    @PathVariable UUID plantId
            ) {

        return ResponseEntity.ok(plantQueryService.getSimilarPlants(plantId));}



    @GetMapping("simple-search")
    public ResponseEntity<List<PlantDto>> simpleFetch(
            @RequestParam(defaultValue = "") String query,
            @RequestParam(defaultValue = "6") int limit,
            @RequestParam(defaultValue = "en") String lang
    ){
        return ResponseEntity.ok(plantQueryService.simpleSearchForPlants(query,limit,lang));
    }
    @GetMapping("keywords/{plantId}")
    public ResponseEntity<List<String>> getPlantKeywords(
    @PathVariable UUID plantId
            ){
        return ResponseEntity.ok(plantQueryService.getPlantKeywords(plantId));
    }

    @GetMapping("semantic-search")
    public ResponseEntity<List<PlantSearchResultDto>> semanticFetch(
    @RequestParam(defaultValue = "") String query,
    @RequestParam(defaultValue = "") int limit,
    @RequestParam(value = "lang", defaultValue = "en") String lang
        ){
        return ResponseEntity.ok(plantQueryService.semanticSearchForPlants(query,limit,lang));
    }

    @PostMapping("recognize-plant")
    public ResponseEntity<List<PlantPrediction>> recognizePlant(
            @RequestPart("image") MultipartFile image,
            @RequestParam(value = "lang", defaultValue = "en") String lang

    ){
        return ResponseEntity.ok(plantQueryService.predictPlantByImage(image,lang));
    }
    @GetMapping("reembed/{plantId}")
    public void recognizePlant(
            @PathVariable UUID plantId
            ){
        plantQueryService.reEmbedPlant(plantId);
    }

    @DeleteMapping("{plantId}")
    public void deletePlant(@PathVariable UUID plantId){
            plantQueryService.deletePlant(plantId);
    }
}
