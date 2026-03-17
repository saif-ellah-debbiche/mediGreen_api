package org.saifdebbiche.medigreen.medicinalPlantKnowledge.application;


import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.saifdebbiche.medigreen.medicinalPlantKnowledge.domain.Plant;

@Getter
@Setter
@NoArgsConstructor
public class CommonNameDto {
    private String name;
    private String region;
    private CommonNameDto(String name,String region){
        this.name=name;
        this.region=region;
    }
    public static CommonNameDto fromDomain(Plant.CommonName commonName){
        return new CommonNameDto(commonName.name(),commonName.region());
    }
}
