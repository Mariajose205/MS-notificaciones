package com.fitlife.notification.controller;

import com.fitlife.notification.dto.NotificacionRequest;
import com.fitlife.notification.dto.NotificacionResponse;
import com.fitlife.notification.dto.ReservaNotificationEvent;
import com.fitlife.notification.service.NotificacionService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {
    
    private static final Logger logger = LoggerFactory.getLogger(NotificacionController.class);
    
    private final NotificacionService notificacionService;
    
    @Autowired
    public NotificacionController(NotificacionService notificacionService) {
        this.notificacionService = notificacionService;
    }
    
    @PostMapping
    public ResponseEntity<NotificacionResponse> crearNotificacion(@Valid @RequestBody NotificacionRequest request) {
        logger.info("Solicitud para crear notificación para: {}", request.getDestinatario());
        
        try {
            NotificacionResponse response = notificacionService.crearNotificacion(request);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            logger.error("Error al crear notificación", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<NotificacionResponse> obtenerNotificacionPorId(@PathVariable Long id) {
        logger.info("Solicitud para obtener notificación con ID: {}", id);
        
        try {
            NotificacionResponse response = notificacionService.obtenerNotificacionPorId(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("Notificación no encontrada con ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } catch (Exception e) {
            logger.error("Error al obtener notificación con ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/destinatario/{email}")
    public ResponseEntity<List<NotificacionResponse>> obtenerNotificacionesPorDestinatario(@PathVariable String email) {
        logger.info("Solicitud para obtener notificaciones del destinatario: {}", email);
        
        try {
            List<NotificacionResponse> response = notificacionService.obtenerNotificacionesPorDestinatario(email);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error al obtener notificaciones del destinatario: {}", email, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<NotificacionResponse>> obtenerNotificacionesPorEstado(@PathVariable String estado) {
        logger.info("Solicitud para obtener notificaciones con estado: {}", estado);
        
        try {
            List<NotificacionResponse> response = notificacionService.obtenerNotificacionesPorEstado(estado);
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error al obtener notificaciones con estado: {}", estado, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/{id}/enviar")
    public ResponseEntity<NotificacionResponse> enviarNotificacion(@PathVariable Long id) {
        logger.info("Solicitud para enviar notificación con ID: {}", id);
        
        try {
            NotificacionResponse response = notificacionService.enviarNotificacion(id);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            logger.error("Error al enviar notificación con ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        } catch (Exception e) {
            logger.error("Error inesperado al enviar notificación con ID: {}", id, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @PostMapping("/procesar-reserva")
    public ResponseEntity<String> procesarEventoReserva(@Valid @RequestBody ReservaNotificationEvent evento) {
        logger.info("Procesando evento de reserva para reserva ID: {}", evento.getIdReserva());
        
        try {
            notificacionService.procesarEventoReserva(evento);
            return ResponseEntity.ok("Evento de reserva procesado exitosamente");
        } catch (Exception e) {
            logger.error("Error al procesar evento de reserva", e);
            return new ResponseEntity<>("Error al procesar evento de reserva: " + e.getMessage(), 
                                       HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/pendientes-vencidas")
    public ResponseEntity<List<NotificacionResponse>> obtenerNotificacionesPendientesVencidas() {
        logger.info("Solicitud para obtener notificaciones pendientes vencidas");
        
        try {
            List<NotificacionResponse> response = notificacionService.obtenerNotificacionesPendientesVencidas();
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error al obtener notificaciones pendientes vencidas", e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/contador/estado/{estado}")
    public ResponseEntity<Long> contarNotificacionesPorEstado(@PathVariable String estado) {
        logger.info("Solicitud para contar notificaciones con estado: {}", estado);
        
        try {
            Long count = notificacionService.contarNotificacionesPorEstado(estado);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            logger.error("Error al contar notificaciones con estado: {}", estado, e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Notification Management Service is running");
    }
}
