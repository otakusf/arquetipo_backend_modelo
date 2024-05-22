package ec.edu.ucuenca.msarquetipo.infrestructura.in.mappers;


import ec.edu.ucuenca.msarquetipo.infrestructura.in.dto.ArquetipoDto;
import ec.edu.ucuenca.msarquetipo.domain.models.entities.Person;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ArquetipoDtoMapper {

    ArquetipoDto toDto(Person arquetipo);
}
