package newpackage;
import java.util.logging.Logger;
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author PC
 */
public class Tarea6EDClase {
    
     private static final int LIMITE_DESCUENTO = 3;
     private static final int DESCUENTO_PRODUCTOS = 5;
      private static final double FACTOR_DESCUENTO_ALTO = 0.8;
      private static final double FACTOR_DESCUENTO_BAJO = 0.95;
      private static final Logger logger = Logger.getLogger(Tarea6EDClase.class.getName());
      

    public void aplicarDescuento(double precioProducto, int numProductos){     
        
        double total;
        
    if(numProductos>LIMITE_DESCUENTO) {
        precioProducto-=DESCUENTO_PRODUCTOS;
    }
            if (numProductos!=0){
            total = precioProducto*FACTOR_DESCUENTO_ALTO;
            imprimirResultado(total);
        }else {
            total = precioProducto*FACTOR_DESCUENTO_BAJO;
            imprimirResultado(total);
        }   

    }
    

    private void imprimirResultado(double total) {
        logger.info("El total a pagar es: " + total);
        logger.info("Enviado");
    }
   
    
   
}
