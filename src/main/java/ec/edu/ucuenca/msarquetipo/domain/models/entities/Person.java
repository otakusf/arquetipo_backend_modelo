package ec.edu.ucuenca.msarquetipo.domain.models.entities;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Person {

        private Long idPerson;

        private String nombre;

        private String apellido;

        private Boolean isActive;
}

