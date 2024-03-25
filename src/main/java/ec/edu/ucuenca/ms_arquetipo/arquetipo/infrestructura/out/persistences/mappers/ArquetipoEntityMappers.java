package ec.edu.ucuenca.ms_arquetipo.arquetipo.infrestructura.out.persistences.mappers;

import ec.edu.ucuenca.ms_arquetipo.arquetipo.domain.models.entities.Arquetipo;
import ec.edu.ucuenca.ms_arquetipo.arquetipo.infrestructura.out.persistences.entities.ArquetipoEntity;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ArquetipoEntityMappers {

    ArquetipoEntity toEntity(Arquetipo arquetipo);

    Arquetipo entityTo(ArquetipoEntity arquetipoEntity);
}
