package cl.citamedica.sophic_cita_medica.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "cita_medica")
public class CitaMedica {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column
    @NotNull(message = "El campo no puede estar vacio")
    private Integer paciente_id;

    @Column
    @NotNull(message = "El campo no puede estar vacio")
    private Integer cliente_id;

    @Column
    @NotNull(message = "El campo no puede estar vacio")
    private Integer medico_id;

    @Column
    @NotNull(message = "El campo no puede estar vacio")
    private Integer bloqueId;

    @Column
    @NotNull(message = "El campo no puede estar vacio")
    private LocalDate fecha;

    @Column
    @NotBlank(message = "El campo no puede estar vacio")
    private String motivoConsulta;

    @Column
    @NotBlank(message = "El campo no puede estar vacio")
    private String estadoCita;

}
