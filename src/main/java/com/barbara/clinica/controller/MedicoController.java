package com.barbara.clinica.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.barbara.clinica.model.Medico;
import com.barbara.clinica.service.MedicoService;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    private final MedicoService medicoService;

    public MedicoController(MedicoService medicoService) {
        this.medicoService = medicoService;
    }

    @GetMapping
    public List<Medico> listarTodos() {
        return medicoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Medico buscarPorId(@PathVariable Long id) {
        return medicoService.buscarPorId(id);
    }

    @PostMapping
    public Medico cadastrar(@RequestBody Medico medico) {
        return medicoService.cadastrar(medico);
    }

    @PutMapping("/{id}")
    public Medico atualizar(@PathVariable Long id,
                            @RequestBody Medico medico) {
        return medicoService.atualizar(id, medico);
    }

    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        medicoService.excluir(id);
    }

}
