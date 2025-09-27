/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package proyecto;

public class Medicamento extends Producto {
    private int cantidad;
    private double precio; // nueva columna
    private String comprador;//se agrego nueva 

    public Medicamento(String codigo, String nombre, int cantidad, double precio, String comprador) {
        super(codigo, nombre);
        this.cantidad = cantidad;
        this.precio = precio;
        this.comprador = comprador;
    }

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }
    
    public String getComprador() {return comprador; }
    public void setComprador (String comprador){this.comprador = comprador;}//agrego comprador

    @Override
    public void mostrarInfo() {
        System.out.println("Medicamento - Codigo: " + getCodigo() + ", Nombre: " + getNombre() +
                           ", Cantidad: " + cantidad + ", Precio: " + precio + ", comprador: "+ comprador);//mostrar comprador
    }

    @Override
    public String toString() {
        return getCodigo() + "," + getNombre() + "," + cantidad + "," + precio + ","+comprador;
    }
}

