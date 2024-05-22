package ec.edu.ucuenca.msarquetipo.infrestructura.out.persistences.mappers;

import ec.edu.ucuenca.msarquetipo.domain.models.entities.Person;
import ec.edu.ucuenca.msarquetipo.infrestructura.out.persistences.entities.PersonEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PersonEntityMappers {

    PersonEntity toEntity(Person arquetipo);

    Person entityTo(PersonEntity personEntity);
}
