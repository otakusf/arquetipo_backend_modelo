package ec.edu.ucuenca.ms_arquetipo.arquetipo.application.mappers;


import ec.edu.ucuenca.ms_arquetipo.arquetipo.application.dto.ArquetipoDto;
import ec.edu.ucuenca.ms_arquetipo.arquetipo.domain.models.entities.Arquetipo;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ArquetipoDtoMapper {

    ArquetipoDto toDto(Arquetipo arquetipo);
}
