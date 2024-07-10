package ec.edu.ucuenca.msarquetipo.infrastructure.in.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PersonDto {

        private Long idPerson;

        private String nombre;

        private String apellido;

        private Boolean isActive;
}

