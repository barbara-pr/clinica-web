package com.barbara.clinica.repository;

import com.barbara.clinica.model.Consulta;
import com.barbara.clinica.model.Medico;
import com.barbara.clinica.enums.StatusConsulta;

import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    boolean existsByMedicoAndDataHoraAndStatus(
            Medico medico,
            LocalDateTime dataHora,
            StatusConsulta status);

}
