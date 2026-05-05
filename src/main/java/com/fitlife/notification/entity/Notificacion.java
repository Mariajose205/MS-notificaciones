package com.fitlife.notification.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "notificaciones")
public class Notificacion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String tipoNotificacion;
    
    @Column(nullable = false)
    private String destinatario;
    
    @Column(nullable = false)
    private String asunto;
    
    @Column(columnDefinition = "TEXT")
    private String mensaje;
    
    @Column(nullable = false)
    private String estado;
    
    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;
    
    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;
    
    @Column(name = "id_referencia")
    private Long idReferencia;
    
    @Column(name = "tipo_referencia")
    private String tipoReferencia;
    
    // Constructors
    public Notificacion() {
        this.fechaCreacion = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }
    
    public Notificacion(String tipoNotificacion, String destinatario, String asunto, String mensaje) {
        this();
        this.tipoNotificacion = tipoNotificacion;
        this.destinatario = destinatario;
        this.asunto = asunto;
        this.mensaje = mensaje;
    }
    
    public Notificacion(String tipoNotificacion, String destinatario, String asunto, String mensaje, 
                       Long idReferencia, String tipoReferencia) {
        this(tipoNotificacion, destinatario, asunto, mensaje);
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
    
    // Business methods
    public void marcarComoEnviada() {
        this.estado = "ENVIADA";
        this.fechaEnvio = LocalDateTime.now();
    }
    
    public void marcarComoFallida() {
        this.estado = "FALLIDA";
    }
    
    public boolean estaEnviada() {
        return "ENVIADA".equals(this.estado);
    }
    
    public boolean estaPendiente() {
        return "PENDIENTE".equals(this.estado);
    }
    
    public boolean haFallado() {
        return "FALLIDA".equals(this.estado);
    }
}
