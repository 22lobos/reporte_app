package com.example.reportes_mascotas_service.controller;

import com.example.reportes_mascotas_service.model.ReporteMascota;
import com.example.reportes_mascotas_service.service.ReporteMascotaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reportes")
@CrossOrigin("*")
public class ReporteMascotaController {

    private final ReporteMascotaService service;

    public ReporteMascotaController(ReporteMascotaService service) {
        this.service = service;
    }

    @GetMapping
    public List<ReporteMascota> listarTodos() {
        return service.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ReporteMascota obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<ReporteMascota> listarPorUsuario(@PathVariable Long idUsuario) {
        return service.obtenerPorUsuario(idUsuario);
    }

    @PostMapping
    public ReporteMascota crear(@RequestBody ReporteMascota reporte) {
        return service.crearReporte(reporte);
    }

    @PutMapping("/{id}")
    public ReporteMascota actualizar(@PathVariable Long id, @RequestBody ReporteMascota datos) {
        return service.actualizarReporte(id, datos);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminarReporte(id);
    }
}
