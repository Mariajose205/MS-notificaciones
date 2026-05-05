package com.fitlife.notification.service;

import com.fitlife.notification.dto.NotificacionRequest;
import com.fitlife.notification.dto.NotificacionResponse;
import com.fitlife.notification.dto.ReservaNotificationEvent;
import com.fitlife.notification.entity.Notificacion;
import com.fitlife.notification.repository.NotificacionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class NotificacionService {
    
    private static final Logger logger = LoggerFactory.getLogger(NotificacionService.class);
    
    private final NotificacionRepository notificacionRepository;
    private final EmailService emailService;
    private final RabbitTemplate rabbitTemplate;
    
    @Autowired
    public NotificacionService(NotificacionRepository notificacionRepository, 
                              EmailService emailService, 
                              RabbitTemplate rabbitTemplate) {
        this.notificacionRepository = notificacionRepository;
        this.emailService = emailService;
        this.rabbitTemplate = rabbitTemplate;
    }
    
    public NotificacionResponse crearNotificacion(NotificacionRequest request) {
        logger.info("Creando notificación para: {}", request.getDestinatario());
        
        Notificacion notificacion = new Notificacion(
            request.getTipoNotificacion(),
            request.getDestinatario(),
            request.getAsunto(),
            request.getMensaje(),
            request.getIdReferencia(),
            request.getTipoReferencia()
        );
        
        Notificacion guardada = notificacionRepository.save(notificacion);
        logger.info("Notificación guardada con ID: {}", guardada.getId());
        
        return convertToResponse(guardada);
    }
    
    public NotificacionResponse obtenerNotificacionPorId(Long id) {
        logger.info("Buscando notificación con ID: {}", id);
        
        return notificacionRepository.findById(id)
            .map(this::convertToResponse)
            .orElseThrow(() -> new RuntimeException("Notificación no encontrada con ID: " + id));
    }
    
    public List<NotificacionResponse> obtenerNotificacionesPorDestinatario(String email) {
        logger.info("Buscando notificaciones para el destinatario: {}", email);
        
        List<Notificacion> notificaciones = notificacionRepository.findByDestinatario(email);
        return notificaciones.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public List<NotificacionResponse> obtenerNotificacionesPorEstado(String estado) {
        logger.info("Buscando notificaciones con estado: {}", estado);
        
        List<Notificacion> notificaciones = notificacionRepository.findByEstado(estado);
        return notificaciones.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public NotificacionResponse enviarNotificacion(Long id) {
        logger.info("Enviando notificación con ID: {}", id);
        
        Notificacion notificacion = notificacionRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Notificación no encontrada con ID: " + id));
        
        try {
            emailService.enviarEmail(
                notificacion.getDestinatario(),
                notificacion.getAsunto(),
                notificacion.getMensaje()
            );
            
            notificacion.marcarComoEnviada();
            Notificacion actualizada = notificacionRepository.save(notificacion);
            logger.info("Notificación enviada exitosamente. ID: {}", actualizada.getId());
            
            return convertToResponse(actualizada);
        } catch (Exception e) {
            logger.error("Error al enviar notificación con ID: {}", id, e);
            notificacion.marcarComoFallida();
            notificacionRepository.save(notificacion);
            throw new RuntimeException("Error al enviar la notificación: " + e.getMessage(), e);
        }
    }
    
    public void procesarEventoReserva(ReservaNotificationEvent evento) {
        logger.info("Procesando evento de reserva para reserva ID: {}", evento.getIdReserva());
        
        try {
            String asunto = "Confirmación de Reserva - " + evento.getNombreClase();
            String mensaje = construirMensajeConfirmacionReserva(evento);
            
            NotificacionRequest request = new NotificacionRequest(
                "RESERVA_CONFIRMADA",
                evento.getEmailCliente(),
                asunto,
                mensaje,
                evento.getIdReserva(),
                "RESERVA"
            );
            
            NotificacionResponse notificacion = crearNotificacion(request);
            enviarNotificacion(notificacion.getId());
            
            logger.info("Notificación de reserva procesada exitosamente para reserva ID: {}", evento.getIdReserva());
        } catch (Exception e) {
            logger.error("Error al procesar evento de reserva para reserva ID: {}", evento.getIdReserva(), e);
            throw new RuntimeException("Error al procesar evento de reserva: " + e.getMessage(), e);
        }
    }
    
    private String construirMensajeConfirmacionReserva(ReservaNotificationEvent evento) {
        StringBuilder mensaje = new StringBuilder();
        mensaje.append("Estimado/a ").append(evento.getNombreCliente()).append(",\n\n");
        mensaje.append("Su reserva ha sido confirmada exitosamente.\n\n");
        mensaje.append("Detalles de la reserva:\n");
        mensaje.append("- Clase: ").append(evento.getNombreClase()).append("\n");
        mensaje.append("- Instructor: ").append(evento.getNombreInstructor()).append("\n");
        mensaje.append("- Fecha y hora: ").append(evento.getFechaClase()).append("\n");
        mensaje.append("- Monto pagado: $").append(evento.getMontoPagado()).append("\n");
        mensaje.append("- Estado del pago: ").append(evento.getEstadoPago()).append("\n\n");
        mensaje.append("Por favor, llegue 10 minutos antes de la clase.\n");
        mensaje.append("Si necesita cancelar o reprogramar, contáctenos con al menos 24 horas de anticipación.\n\n");
        mensaje.append("¡Nos vemos en FitLife!\n");
        mensaje.append("El equipo de FitLife");
        
        return mensaje.toString();
    }
    
    public List<NotificacionResponse> obtenerNotificacionesPendientesVencidas() {
        LocalDateTime fechaLimite = LocalDateTime.now().minusHours(24);
        List<Notificacion> notificaciones = notificacionRepository.findNotificacionesPendientesVencidas(fechaLimite);
        
        return notificaciones.stream()
            .map(this::convertToResponse)
            .collect(Collectors.toList());
    }
    
    public Long contarNotificacionesPorEstado(String estado) {
        return notificacionRepository.countByEstado(estado);
    }
    
    public Long contarNotificacionesDesdeFecha(LocalDateTime fecha) {
        return notificacionRepository.countSinceDate(fecha);
    }
    
    private NotificacionResponse convertToResponse(Notificacion notificacion) {
        return new NotificacionResponse(
            notificacion.getId(),
            notificacion.getTipoNotificacion(),
            notificacion.getDestinatario(),
            notificacion.getAsunto(),
            notificacion.getMensaje(),
            notificacion.getEstado(),
            notificacion.getFechaCreacion(),
            notificacion.getFechaEnvio(),
            notificacion.getIdReferencia(),
            notificacion.getTipoReferencia()
        );
    }
}
