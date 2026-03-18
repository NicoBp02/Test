/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 package gittest;

public class Productos {

         private String nombre;
        private int precio;
        private int cantidad;
        private String codigo;      

        public Productos() {
        }

        public Productos(String nombre, int precio, int cantidad, String codigo) {
            this.nombre = nombre;
            this.precio = precio;
            this.cantidad = cantidad;
            this.codigo = codigo;
        }
        public void vender(int cantidadVendida){
            if(cantidadVendida<= 0){
                System.out.println("La cantidad a vender debe ser mayor a 0");
                return;
}
            if(cantidadVendida>this.cantidad){
                System.out.println("No hay suficiente stock disponible "+this.cantidad);
                
}else{
        this.cantidad-=cantidadVendida;
int total =this.precio*cantidadVendida;
                System.out.println("venta realizada. Total a pagar: "+total+"$");
                System.out.println("Stick restante "+ this.cantidad);
        }
                
}
public void reabastecer(int cantidadNueva){
if (cantidadNueva<0){
    System.out.println("La cantidad a reabastecer debe ser mayor a 0");
    return;
}
this.cantidad+=cantidadNueva;
    System.out.println("Producto reabastecido. Nuevo stock= "+this.cantidad);
}
public void mostrarInfo(){
    System.out.println("codigo: "+ codigo + ",Nombre: "+ nombre + ",Precio: "+ precio + ",Cantidad: "+ cantidad);                  
        }

        public String getNombre() {
            return nombre;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public int getPrecio() {
            return precio;
        }

        public void setPrecio(int precio) {
            this.precio = precio;
        }

        public int getCantidad() {
            return cantidad;
        }

        public void setCantidad(int cantidad) {
            this.cantidad = cantidad;
        }

        public String getCodigo() {
            return codigo;
        }

        public void setCodigo(String codigo) {
            this.codigo = codigo;
        }

        @Override
        public String toString() {
            return "Productos{" + "nombre=" + nombre + ", precio=" + precio + ", cantidad=" + cantidad + ", codigo=" + codigo + '}';
        }

    }
 
