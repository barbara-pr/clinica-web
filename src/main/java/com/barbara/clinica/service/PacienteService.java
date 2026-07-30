package com.barbara.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbara.clinica.model.Paciente;
import com.barbara.clinica.repository.PacienteRepository;

@Service
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public PacienteService(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente não encontrado."));
    }

    public Paciente cadastrar(Paciente paciente) {

        if (paciente.getUsuario() == null) {
            throw new RuntimeException("Usuário é obrigatório.");
        }
        
        if (paciente.getUsuario().getNome() == null ||
            paciente.getUsuario().getNome().isBlank()) {
        
            throw new RuntimeException("Nome é obrigatório.");
        }

        return pacienteRepository.save(paciente);
    }

    public Paciente atualizar(Long id, Paciente novoPaciente) {

        Paciente paciente = buscarPorId(id);

        paciente.setUsuario(novoPaciente.getUsuario());
        paciente.setCpf(novoPaciente.getCpf());
        paciente.setTelefone(novoPaciente.getTelefone());

        return pacienteRepository.save(paciente);
    }

    public void excluir(Long id) {

        Paciente paciente = buscarPorId(id);

        pacienteRepository.delete(paciente);
    }

}