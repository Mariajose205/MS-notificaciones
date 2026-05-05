package com.fitlife.notification.dto;

import java.time.LocalDateTime;

public class NotificacionResponse {
    
    private Long id;
    private String tipoNotificacion;
    private String destinatario;
    private String asunto;
    private String mensaje;
    private String estado;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaEnvio;
    private Long idReferencia;
    private String tipoReferencia;
    
    // Constructors
    public NotificacionResponse() {
    }
    
    public NotificacionResponse(Long id, String tipoNotificacion, String destinatario, String asunto, 
                               String mensaje, String estado, LocalDateTime fechaCreacion, 
                               LocalDateTime fechaEnvio, Long idReferencia, String tipoReferencia) {
        this.id = id;
        this.tipoNotificacion = tipoNotificacion;
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
        this.estado = estado;
        this.fechaCreacion = fechaCreacion;
        this.fechaEnvio = fechaEnvio;
        this.idReferencia = idReferencia;
        this.tipoReferencia = tipoReferencia;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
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
    
    public String getEstado() {
        return estado;
    }
    
    public void setEstado(String estado) {
        this.estado = estado;
    }
    
    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
    
    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }
    
    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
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
