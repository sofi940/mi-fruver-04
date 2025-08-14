// ANALISIS
/*
 * Entradas: 2 entradas:cantidadBanos (double), cantidadManzanas (double)
 * Salidas: 5 salidad: subtotalManzanas (double), subtotalBananos (double), totalSinDescuentos (double),
 * descuentoAplicado (double), totalFnial(double)
 * Ejemplo: 2 manzanas y 3 bananos. subtotalManzanas = 2 * 1000 = 2000. subtotalBananos = 3 * 800 = 2400.
 * totalSinDescuento = 4400. descuentoAplicado = 440. totalFinal = 4400 - 440 = 3960.
 */

 import java.util.Scanner;

public class Fruver {
    public static void main(String[] args) {
        final double PRECIO_MANZANAS = 1000;
        final double PRECIO_BANANO = 800;
        final double DESCUENTO = 0.1;
        
        Scanner escaner = new Scanner(System.in);

        System.out.println("Ingrese cantidad de Manzanas");
        double cantidadManzanas = escaner.nextDouble();
        escaner.nextLine();

        System.out.println("Ingrese cantidad de Bananos");
        double cantidadBananos = escaner.nextDouble();
        escaner.nextLine();

        double subtotalManzanas, subtotalBananos, totalSinDescuento, descuentoAplicar, totalFinal;
        subtotalManzanas = calcularSubtotal(cantidadManzanas,PRECIO_MANZANAS);
        subtotalBananos = calcularSubtotal(cantidadBananos, PRECIO_BANANO);

        System.out.println (subtotalManzanas);
        System.out.println (subtotalBananos);

        totalSinDescuento = calcularTotalSinDescuento(subtotalManzanas, subtotalBananos);
        System.out.println("El total sin descuento es: " + totalSinDescuento);

        descuentoAplicar = aplicarDescuento(totalSinDescuento, DESCUENTO);
        System.out.println("Valor con descuento es: " + descuentoAplicar);

        totalFinal = totalFinal(totalSinDescuento, descuentoAplicar);
        System.out.println("El total final es: " + totalFinal);

        }

        public static double calcularSubtotal (double cantidad, double precio){
         double subtotal = cantidad * precio;
         return subtotal;

        }

        public static double calcularTotalSinDescuento(double subtotal1, double subtotal2) {
         double sumaSubtotales = subtotal1 + subtotal2;
         return sumaSubtotales;

        }

        public static double aplicarDescuento(double subtotales, double descuento ){
         double descuentoAplicado = subtotales * descuento;
         return descuentoAplicado;

        }

        public static double totalFinal(double totalSinDescuento, double descuentoAplicado){
         double totalFinal = totalSinDescuento - descuentoAplicado;
         return totalFinal;
        }



}