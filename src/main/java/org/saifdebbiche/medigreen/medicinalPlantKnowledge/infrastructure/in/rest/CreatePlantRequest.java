package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.in.rest;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.ConfusablePlant;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class CreatePlantRequest {
    private String scientificName;

    private List<CommonNameRequest> commonNames = new ArrayList<>();

    private String description;
    private List<ConfusablePlantRequest> confusablePlantRequests = new ArrayList<>();


}
