package com.barbara.clinica.service;

import org.springframework.stereotype.Service;

import com.barbara.clinica.model.Consulta;
import com.barbara.clinica.model.Medico;
import com.barbara.clinica.model.Paciente;
import com.barbara.clinica.enums.StatusConsulta;
import com.barbara.clinica.repository.MedicoRepository;
import com.barbara.clinica.repository.PacienteRepository;

import com.barbara.clinica.repository.ConsultaRepository;

import java.time.LocalDateTime;

@Service
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public ConsultaService(ConsultaRepository consultaRepository, MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        this.consultaRepository = consultaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    public Consulta agendar(Consulta consulta, Long idMedico, Long idPaciente) {

        // Verifica se o médico existe
        Medico medico = medicoRepository.findById(idMedico)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado."));
    
        // Verifica se o paciente existe
        Paciente paciente = pacienteRepository.findById(idPaciente)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado."));
    
        // Não permitir consultas em datas passadas
        if (consulta.getDataHora().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Não é permitido agendar consultas em datas passadas.");
        }
    
        // Verifica se o médico já possui consulta nesse horário
        boolean horarioOcupado =
                consultaRepository.existsByMedicoAndDataHoraAndStatus(
                        medico,
                        consulta.getDataHora(),
                        StatusConsulta.AGENDADA);
    
        if (horarioOcupado) {
            throw new RuntimeException("O médico já possui uma consulta nesse horário.");
        }
    
        // Relaciona médico e paciente à consulta
        consulta.setMedico(medico);
        consulta.setPaciente(paciente);
    
        // Toda nova consulta começa como AGENDADA
        consulta.setStatus(StatusConsulta.AGENDADA);
    
        return consultaRepository.save(consulta);
    }

    public Consulta cancelar(Long id) {
        Consulta consulta = consultaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));

        if(consulta.getStatus() != StatusConsulta.AGENDADA){
            throw new RuntimeException("Só consultas agendadas podem ser canceladas.");
        }

        consulta.setStatus(StatusConsulta.CANCELADA);

        return consultaRepository.save(consulta);
    }

    public Consulta remarcar(Long id, LocalDateTime novaDataHora) {
        Consulta consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Consulta não encontrada"));
    
        if (consulta.getStatus() != StatusConsulta.AGENDADA) {
            throw new RuntimeException("Só consultas agendadas podem ser remarcadas.");
        }
    
        consulta.setDataHora(novaDataHora);
    
        return consultaRepository.save(consulta);
    }
}