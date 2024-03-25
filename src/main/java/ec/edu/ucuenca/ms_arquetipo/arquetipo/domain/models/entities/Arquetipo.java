package ec.edu.ucuenca.ms_arquetipo.arquetipo.domain.models.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Arquetipo {

        private Long id;

        private String observacionesTelefono1;

        private String observacionesTelefono2;

        private String observacionesCelular1;

        private String observacionesCelular2;
}

