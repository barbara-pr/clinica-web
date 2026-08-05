package com.barbara.clinica.controller;

import java.time.LocalDateTime;

import org.springframework.web.bind.annotation.*;

import com.barbara.clinica.model.Consulta;
import com.barbara.clinica.service.ConsultaService;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    public ConsultaController(ConsultaService consultaService) {
        this.consultaService = consultaService;
    }

    @PostMapping
    public Consulta agendar(@RequestBody Consulta consulta,
                            @RequestParam Long idMedico,
                            @RequestParam Long idPaciente) {

        return consultaService.agendar(consulta, idMedico, idPaciente);
    }

    @PutMapping("/{id}/cancelar")
    public Consulta cancelar(@PathVariable Long id) {
        return consultaService.cancelar(id);
    }

    @PutMapping("/{id}/remarcar")
    public Consulta remarcar(@PathVariable Long id,
                             @RequestParam LocalDateTime novaDataHora) {
        return consultaService.remarcar(id, novaDataHora);
    }

}