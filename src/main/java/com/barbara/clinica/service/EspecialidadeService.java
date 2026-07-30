package com.barbara.clinica.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.barbara.clinica.model.Especialidade;
import com.barbara.clinica.repository.EspecialidadeRepository;

@Service
public class EspecialidadeService {

    private final EspecialidadeRepository especialidadeRepository;

    public EspecialidadeService(EspecialidadeRepository especialidadeRepository) {
        this.especialidadeRepository = especialidadeRepository;
    }

    public List<Especialidade> listarTodos() {
        return especialidadeRepository.findAll();
    }

    public Especialidade buscarPorId(Long id) {
        return especialidadeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Especialidade não encontrada."));
    }

    public Especialidade cadastrar(Especialidade especialidade) {

        if (especialidade.getNome().isBlank()) {
            throw new RuntimeException("Nome obrigatório.");
        }

        return especialidadeRepository.save(especialidade);
    }

    public Especialidade atualizar(Long id, Especialidade novaEspecialidade) {

        Especialidade especialidade = buscarPorId(id);

        especialidade.setNome(novaEspecialidade.getNome());

        return especialidadeRepository.save(especialidade);
    }

    public void excluir(Long id) {

        Especialidade especialidade = buscarPorId(id);

        especialidadeRepository.delete(especialidade);
    }

}