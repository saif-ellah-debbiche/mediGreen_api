package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.in.rest;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

@Getter
@Setter
@ToString
@NoArgsConstructor
public class CommonNameRequest {
    private String   name;
    private String region;

    public Plant.CommonName toDomain(){
        return new Plant.CommonName(name,region);
    }
}
