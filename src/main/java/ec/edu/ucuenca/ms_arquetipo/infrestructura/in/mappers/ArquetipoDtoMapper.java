package ec.edu.ucuenca.ms_arquetipo.infrestructura.in.mappers;


import ec.edu.ucuenca.ms_arquetipo.infrestructura.in.dto.ArquetipoDto;
import ec.edu.ucuenca.ms_arquetipo.domain.models.entities.Person;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ArquetipoDtoMapper {

    ArquetipoDto toDto(Person arquetipo);
}
