package com.fitlife.notification.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class NotificacionRequest {
    
    @NotBlank(message = "El tipo de notificación es obligatorio")
    @Size(max = 50, message = "El tipo de notificación no debe exceder 50 caracteres")
    private String tipoNotificacion;
    
    @NotBlank(message = "El destinatario es obligatorio")
    @Email(message = "El destinatario debe ser un email válido")
    private String destinatario;
    
    @NotBlank(message = "El asunto es obligatorio")
    @Size(max = 200, message = "El asunto no debe exceder 200 caracteres")
    private String asunto;
    
    @NotBlank(message = "El mensaje es obligatorio")
    @Size(max = 2000, message = "El mensaje no debe exceder 2000 caracteres")
    private String mensaje;
    
    private Long idReferencia;
    
    @Size(max = 50, message = "El tipo de referencia no debe exceder 50 caracteres")
    private String tipoReferencia;
    
    // Constructors
    public NotificacionRequest() {
    }
    
    public NotificacionRequest(String tipoNotificacion, String destinatario, String asunto, String mensaje) {
        this.tipoNotificacion = tipoNotificacion;
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }
    
    public NotificacionRequest(String tipoNotificacion, String destinatario, String asunto, String mensaje,
                              Long idReferencia, String tipoReferencia) {
        this(tipoNotificacion, destinatario, asunto, mensaje);
        this.idReferencia = idReferencia;
        this.tipoReferencia = tipoReferencia;
    }
    
    // Getters and Setters
    public String getTipoNotificacion() {
        return tipoNotificacion;
    }
    
    public void setTipoNotificacion(String tipoNotificacion) {
        this.tipoNotificacion = tipoNotificacion;
    }
    
    public String getDestinatario() {
        return destinatario;
    }
    
    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }
    
    public String getAsunto() {
        return asunto;
    }
    
    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }
    
    public String getMensaje() {
        return mensaje;
    }
    
    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
    
    public Long getIdReferencia() {
        return idReferencia;
    }
    
    public void setIdReferencia(Long idReferencia) {
        this.idReferencia = idReferencia;
    }
    
    public String getTipoReferencia() {
        return tipoReferencia;
    }
    
    public void setTipoReferencia(String tipoReferencia) {
        this.tipoReferencia = tipoReferencia;
    }
}
