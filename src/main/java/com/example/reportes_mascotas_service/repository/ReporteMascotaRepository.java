package com.example.reportes_mascotas_service.repository;

import com.example.reportes_mascotas_service.model.ReporteMascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReporteMascotaRepository extends JpaRepository<ReporteMascota, Long> {

    // buscar todos los reportes de un usuario
    List<ReporteMascota> findByIdUsuario(Long idUsuario);
}
