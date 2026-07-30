package com.barbara.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbara.clinica.model.Medico;
import com.barbara.clinica.repository.MedicoRepository;

@Service
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public MedicoService(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    public List<Medico> listarTodos() {
        return medicoRepository.findAll();
    }

    public Medico buscarPorId(Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Médico não encontrado."));
    }

    public Medico cadastrar(Medico medico) {

        if (medico.getUsuario() == null) {
            throw new RuntimeException("Usuário obrigatório.");
        }
        
        if (medico.getUsuario().getNome() == null ||
            medico.getUsuario().getNome().isBlank()) {
        
            throw new RuntimeException("Nome obrigatório.");
        }

        return medicoRepository.save(medico);
    }

    public Medico atualizar(Long id, Medico novoMedico) {

        Medico medico = buscarPorId(id);

        medico.setUsuario(novoMedico.getUsuario());
        medico.setCrm(novoMedico.getCrm());
        medico.setEspecialidade(novoMedico.getEspecialidade());

        return medicoRepository.save(medico);
    }

    public void excluir(Long id) {

        Medico medico = buscarPorId(id);

        medicoRepository.delete(medico);
    }

}
