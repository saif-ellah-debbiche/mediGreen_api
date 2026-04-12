package org.saifdebbiche.medigreen.medicinalPlantKnowledge.infrastructure.out.persistance.remedy;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import org.hibernate.annotations.UuidGenerator;
import org.jmolecules.ddd.annotation.Identity;

import java.util.UUID;

@Entity
@Table(name = "remedy")
public class RemedyEntity {
    @Identity
    @Id
    @UuidGenerator
    private UUID id;

    private String searchable_text;
}
