package com.saber.tyt.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.saber.tyt.service.EstudianteService;
import com.saber.tyt.service.ResultadoService;

@Controller
public class InformeController {

    @Autowired
    private ResultadoService resultadoService;

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping("/coordinador/informes")
    public String informes(Model model) {
        Map<String, Object> estadisticas = resultadoService.generarEstadisticas();
        model.addAttribute("estadisticas", estadisticas);
        return "coordinador/informes";
    }

    @GetMapping("/api/informes/estadisticas")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> obtenerEstadisticas() {
        Map<String, Object> estadisticas = resultadoService.generarEstadisticas();
        return ResponseEntity.ok(estadisticas);
    }

	public EstudianteService getEstudianteService() {
		return estudianteService;
	}

	public void setEstudianteService(EstudianteService estudianteService) {
		this.estudianteService = estudianteService;
	}
}