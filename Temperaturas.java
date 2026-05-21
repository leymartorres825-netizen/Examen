import java.util.Scanner;

public class Temperaturas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese la temperatura del dia 1: ");
        double dia1 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 2: ");
        double dia2 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 3: ");
        double dia3 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 4: ");
        double dia4 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 5: ");
        double dia5 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 6: ");
        double dia6 = sc.nextInt();
        System.out.println("Ingrese la temperatura del dia 7: ");
        double dia7 = sc.nextInt();
        double promedio = Promedio(dia1, dia2, dia3, dia4, dia5, dia6, dia7);
        String estado = TemperaturaMayor(new double[]{dia1, dia2, dia3, dia4, dia5, dia6, dia7});
        Dias(dia1, dia2, dia3, dia4, dia5, dia6, dia7);

    }
    public static double Promedio(double dia1, double dia2, double dia3, double dia4, double dia5, double dia6, double dia7) {
        double promedio = (dia1 + dia2 + dia3 + dia4 + dia5 + dia6 + dia7) / 7;
        System.out.println("El promedio de las temperaturas es: " + promedio);
        return promedio;
    }
    public static String TemperaturaMayor(double[] Temperatura) {
        double TemperaturaMayor = Temperatura[0];
        for (int i = 0; i < Temperatura.length; i++) {
            if (TemperaturaMayor < Temperatura[i]) {
                TemperaturaMayor = Temperatura[i];
            }
        }    
        double TemperaturaMenor = Temperatura[0];
        for (int j = 0; j < Temperatura.length; j++) {
            if (TemperaturaMenor > Temperatura[j]) {
                TemperaturaMenor = Temperatura[j];
            }
        }
        System.out.println("La temperatura mayor es: " + TemperaturaMayor);
        System.out.println("La temperatura menor es: " + TemperaturaMenor);
        return TemperaturaMayor + " " + TemperaturaMenor;
    }
    public static void Dias(double dia1, double dia2, double dia3, double dia4, double dia5, double dia6, double dia7) {
        double[] TemperaturaAlta = {dia1, dia2, dia3, dia4, dia5, dia6, dia7};
        for (int k = 0; k < TemperaturaAlta.length; k++) {
            if (TemperaturaAlta[k] >= 30) {
                System.out.println("Los Dias Con Temperaturas Altas Son: " + TemperaturaAlta[k]);
            }
        }
        System.out.println(java.util.Arrays.toString(TemperaturaAlta));

        double[] TemperaturaBaja = {dia1, dia2, dia3, dia4, dia5, dia6, dia7};
        for (int l = 0; l < TemperaturaBaja.length; l++) {
            if (TemperaturaBaja[l] < 27) {
                System.out.println("Los Dias Con Temperaturas Bajas Son: " + TemperaturaBaja[l]);
            }
        }

        System.out.println(java.util.Arrays.toString(TemperaturaBaja));

    }


}    
