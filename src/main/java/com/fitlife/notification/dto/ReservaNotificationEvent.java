package com.fitlife.notification.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;

public class ReservaNotificationEvent {
    
    @NotNull(message = "El ID de reserva es obligatorio")
    private Long idReserva;
    
    @NotBlank(message = "El nombre del cliente es obligatorio")
    private String nombreCliente;
    
    @NotBlank(message = "El email del cliente es obligatorio")
    private String emailCliente;
    
    @NotBlank(message = "El nombre de la clase es obligatorio")
    private String nombreClase;
    
    @NotBlank(message = "El nombre del instructor es obligatorio")
    private String nombreInstructor;
    
    @NotNull(message = "La fecha de la clase es obligatoria")
    private LocalDateTime fechaClase;
    
    @NotNull(message = "El monto pagado es obligatorio")
    private Double montoPagado;
    
    @NotBlank(message = "El estado del pago es obligatorio")
    private String estadoPago;
    
    @NotNull(message = "La fecha del pago es obligatoria")
    private LocalDateTime fechaPago;
    
    // Constructors
    public ReservaNotificationEvent() {
    }
    
    public ReservaNotificationEvent(Long idReserva, String nombreCliente, String emailCliente, 
                                   String nombreClase, String nombreInstructor, LocalDateTime fechaClase,
                                   Double montoPagado, String estadoPago, LocalDateTime fechaPago) {
        this.idReserva = idReserva;
        this.nombreCliente = nombreCliente;
        this.emailCliente = emailCliente;
        this.nombreClase = nombreClase;
        this.nombreInstructor = nombreInstructor;
        this.fechaClase = fechaClase;
        this.montoPagado = montoPagado;
        this.estadoPago = estadoPago;
        this.fechaPago = fechaPago;
    }
    
    // Getters and Setters
    public Long getIdReserva() {
        return idReserva;
    }
    
    public void setIdReserva(Long idReserva) {
        this.idReserva = idReserva;
    }
    
    public String getNombreCliente() {
        return nombreCliente;
    }
    
    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }
    
    public String getEmailCliente() {
        return emailCliente;
    }
    
    public void setEmailCliente(String emailCliente) {
        this.emailCliente = emailCliente;
    }
    
    public String getNombreClase() {
        return nombreClase;
    }
    
    public void setNombreClase(String nombreClase) {
        this.nombreClase = nombreClase;
    }
    
    public String getNombreInstructor() {
        return nombreInstructor;
    }
    
    public void setNombreInstructor(String nombreInstructor) {
        this.nombreInstructor = nombreInstructor;
    }
    
    public LocalDateTime getFechaClase() {
        return fechaClase;
    }
    
    public void setFechaClase(LocalDateTime fechaClase) {
        this.fechaClase = fechaClase;
    }
    
    public Double getMontoPagado() {
        return montoPagado;
    }
    
    public void setMontoPagado(Double montoPagado) {
        this.montoPagado = montoPagado;
    }
    
    public String getEstadoPago() {
        return estadoPago;
    }
    
    public void setEstadoPago(String estadoPago) {
        this.estadoPago = estadoPago;
    }
    
    public LocalDateTime getFechaPago() {
        return fechaPago;
    }
    
    public void setFechaPago(LocalDateTime fechaPago) {
        this.fechaPago = fechaPago;
    }
}
