package ec.edu.ucuenca.msarquetipo.infrastructure.out.persistences.mappers;

import ec.edu.ucuenca.msarquetipo.domain.models.entities.Person;
import ec.edu.ucuenca.msarquetipo.infrastructure.out.persistences.entities.PersonEntity;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = "spring",
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        builder = @Builder(
                disableBuilder = true
        )
)
public interface PersonEntityMapper {
        @Mapping(source = "idPerson",target = "idPerson")

        PersonEntity toEntity(Person person);

        Person entityTo(PersonEntity personEntity);

        List<Person> lstEntityToLst(List<PersonEntity> personEntity);

        List<PersonEntity> lstToLstEntity(List<Person> person);

}
