package com.example.reportes_mascotas_service.service;

import com.example.reportes_mascotas_service.model.ReporteMascota;
import com.example.reportes_mascotas_service.repository.ReporteMascotaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReporteMascotaService {

    private final ReporteMascotaRepository repo;

    public ReporteMascotaService(ReporteMascotaRepository repo) {
        this.repo = repo;
    }

    // ===== CRUD =====

    public List<ReporteMascota> obtenerTodos() {
        return repo.findAll();
    }

    public ReporteMascota obtenerPorId(Long id) {
        return repo.findById(id).orElse(null);
    }

    public List<ReporteMascota> obtenerPorUsuario(Long idUsuario) {
        return repo.findByIdUsuario(idUsuario);
    }

    public ReporteMascota crearReporte(ReporteMascota reporte) {
        if (reporte.getFechaReporte() == null) {
            reporte.setFechaReporte(LocalDateTime.now());
        }
        return repo.save(reporte);
    }

    public ReporteMascota actualizarReporte(Long id, ReporteMascota datos) {
        return repo.findById(id).map(r -> {
            r.setNombreMascota(datos.getNombreMascota());
            r.setTipo(datos.getTipo());
            r.setEstado(datos.getEstado());
            r.setDescripcion(datos.getDescripcion());
            r.setComuna(datos.getComuna());
            r.setUbicacion(datos.getUbicacion());
            r.setTelefonoContacto(datos.getTelefonoContacto());
            r.setUrlFoto(datos.getUrlFoto());
            r.setIdUsuario(datos.getIdUsuario());
            // si quieres actualizar la fecha de reporte:
            // r.setFechaReporte(LocalDateTime.now());
            return repo.save(r);
        }).orElse(null);
    }

    public void eliminarReporte(Long id) {
        repo.deleteById(id);
    }
}
