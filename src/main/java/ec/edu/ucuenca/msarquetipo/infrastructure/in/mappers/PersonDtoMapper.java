package ec.edu.ucuenca.msarquetipo.infrastructure.in.mappers;

import ec.edu.ucuenca.msarquetipo.domain.models.entities.Person;
import ec.edu.ucuenca.msarquetipo.infrastructure.in.dto.PersonDto;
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
public interface PersonDtoMapper {
    @Mapping(source = "idPerson",target = "idPerson")

    PersonDto toDto(Person person);

    Person dtoTo (PersonDto personDto);

    List<Person> lstDtoToLst(List<PersonDto> lstPersonDto);

    List<PersonDto> lstToLstDto(List<Person> lstPerson);

}
