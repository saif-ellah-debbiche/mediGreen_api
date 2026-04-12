package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.plant;


import lombok.RequiredArgsConstructor;
import org.jmolecules.architecture.hexagonal.SecondaryAdapter;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.repository.PlantRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@SecondaryAdapter
@Component
@Transactional
@RequiredArgsConstructor
public class PlantRepositoryAdapter implements PlantRepository {
    private final PlantJpaRepository plants;


    @Override
    public Optional<Plant> findAvailablePlantByName(Plant.ScientificName scientificName) {
        return Optional.empty();
    }

    @Override
    public Optional<Plant> findByScientificName(String scientificName) {
        return plants.findByScientificName(scientificName).map(p->{
            return  PlantInfraMapper.toDomain(p);
        });
    }

    @Override
    public Optional<Plant> findById(Plant.PlantId plantId) {
        return plants.findById(plantId.planId()).map(PlantInfraMapper::toDomain);
    }

    @Override
    public List<Plant> findAllById(List<Plant.PlantId> plantIds) {
        System.out.println("plant ids are "+plantIds);
        return plants.findAllByIds(plantIds.stream().map(Plant.PlantId::planId).collect(Collectors.toList())).stream().map(PlantInfraMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public List<Plant> findAll() {
        return plants.findAll().stream().map(PlantInfraMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public Plant save(Plant plant) {
        PlantEntity plantEntity = PlantInfraMapper.toEntity(plant);
        return PlantInfraMapper.toDomain(plants.save(plantEntity));
    }



    @Override
    public Plant update(Plant plant) {
        //Plant contains new CPs [CP1:otherId,reason],CP2:otherId,reason]
        PlantEntity plantEntity = PlantInfraMapper.toEntity(plant);
      return PlantInfraMapper.toDomain(plants.save(plantEntity));
    }
    public void save(PlantEntity plant) {
        plants.save(plant);
    }



    @Override
    public List<Plant> fetchByPage(int rowsNumber, int offset) {
        Pageable pageable = PageRequest.of(offset, rowsNumber);
        return plants.findAll(pageable).stream().map(PlantInfraMapper::toDomain).collect(Collectors.toList());
    }

    @Override
    public void delete(Plant plant) {
        plants.deleteById(plant.getPlantId().planId());
    }


    @Override
    public boolean areConfusedPlantsExist(List<Plant.PlantId> plantsIds) {
        long existingPlants = plants.countExistingByIds(plantsIds.stream().map(Plant.PlantId::planId).collect(Collectors.toList()));
        if(existingPlants != plantsIds.size()) return false;
        return true;
    }

    public PlantEntity findById(UUID plantId) {
       return plants.findById(plantId).orElse(null);
    }



}
