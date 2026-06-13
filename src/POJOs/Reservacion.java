package POJOs;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author carloslara
 */
public class Reservacion {
    private Integer id_reservacion_860;
    private String nombre_860;
    private float monto_860;
    private boolean estado_860;

    public Reservacion() {
    }

    public Reservacion(Integer id_reservacion_860, String nombre_860, float monto_860, boolean estado_860) {
        this.id_reservacion_860 = id_reservacion_860;
        this.nombre_860 = nombre_860;
        this.monto_860 = monto_860;
        this.estado_860 = estado_860;
    }

    public Integer getId_reservacion_860() {
        return id_reservacion_860;
    }

    public void setId_reservacion_860(Integer id_reservacion_860) {
        this.id_reservacion_860 = id_reservacion_860;
    }

    public String getNombre_860() {
        return nombre_860;
    }

    public void setNombre_860(String nombre_860) {
        this.nombre_860 = nombre_860;
    }

    public float getMonto_860() {
        return monto_860;
    }

    public void setMonto_860(float monto_860) {
        this.monto_860 = monto_860;
    }

    public boolean isEstado_860() {
        return estado_860;
    }

    public void setEstado_860(boolean estado_860) {
        this.estado_860 = estado_860;
    }   
}
