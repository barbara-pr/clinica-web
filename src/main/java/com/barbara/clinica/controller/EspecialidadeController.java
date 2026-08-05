package com.barbara.clinica.controller;

import com.barbara.clinica.model.Especialidade;
import com.barbara.clinica.service.EspecialidadeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/especialidades")
public class EspecialidadeController {

    private final EspecialidadeService especialidadeService;

    public EspecialidadeController(EspecialidadeService especialidadeService) {
        this.especialidadeService = especialidadeService;
    }

    @GetMapping
    public List<Especialidade> listarTodos() {
        return especialidadeService.listarTodos();
    }

    @GetMapping("/{id}")
    public Especialidade buscarPorId(@PathVariable Long id) {
        return especialidadeService.buscarPorId(id);
    }

    @PostMapping
    public Especialidade cadastrar(@RequestBody Especialidade especialidade) {
        return especialidadeService.cadastrar(especialidade);
    }

    @PutMapping("/{id}")
    public Especialidade atualizar(@PathVariable Long id,
                                   @RequestBody Especialidade especialidade) {
        return especialidadeService.atualizar(id, especialidade);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        especialidadeService.excluir(id);
    }
}
