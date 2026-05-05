package com.fitlife.notification.repository;

import com.fitlife.notification.entity.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificacionRepository extends JpaRepository<Notificacion, Long> {
    
    @Query("SELECT n FROM Notificacion n WHERE n.destinatario = :email")
    List<Notificacion> findByDestinatario(@Param("email") String email);
    
    @Query("SELECT n FROM Notificacion n WHERE n.estado = :estado")
    List<Notificacion> findByEstado(@Param("estado") String estado);
    
    @Query("SELECT n FROM Notificacion n WHERE n.tipoNotificacion = :tipo")
    List<Notificacion> findByTipoNotificacion(@Param("tipo") String tipoNotificacion);
    
    @Query("SELECT n FROM Notificacion n WHERE n.idReferencia = :idReferencia AND n.tipoReferencia = :tipoReferencia")
    List<Notificacion> findByIdReferenciaAndTipoReferencia(@Param("idReferencia") Long idReferencia, 
                                                           @Param("tipoReferencia") String tipoReferencia);
    
    @Query("SELECT n FROM Notificacion n WHERE n.fechaCreacion BETWEEN :fechaInicio AND :fechaFin")
    List<Notificacion> findByFechaCreacionBetween(@Param("fechaInicio") LocalDateTime fechaInicio, 
                                                  @Param("fechaFin") LocalDateTime fechaFin);
    
    @Query("SELECT n FROM Notificacion n WHERE n.estado = 'PENDIENTE' AND n.fechaCreacion < :fechaLimite")
    List<Notificacion> findNotificacionesPendientesVencidas(@Param("fechaLimite") LocalDateTime fechaLimite);
    
    @Query("SELECT COUNT(n) FROM Notificacion n WHERE n.estado = :estado")
    Long countByEstado(@Param("estado") String estado);
    
    @Query("SELECT COUNT(n) FROM Notificacion n WHERE n.fechaCreacion >= :fecha")
    Long countSinceDate(@Param("fecha") LocalDateTime fecha);
}
