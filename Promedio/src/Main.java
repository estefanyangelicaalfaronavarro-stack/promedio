import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner cs = new Scanner(System.in);

        System.out.println("Ingresa tu nombre");
        String nombre = cs.nextLine();

        System.out.println("Ingresa tu carrera");
        String carrera = cs.nextLine();

        System.out.println("Ingresa calificacion 1");
        int calificacion = cs.nextInt();

        System.out.println("Ingresa calificacion 2");
        int calificacion2  = cs.nextInt();

        System.out.println("Ingresa calificacion 3");
        int calificacion3 = cs.nextInt();

        int promedio = (calificacion + calificacion2 + calificacion3) / 3;

        System.out.println("Nombre del estudiante:" + nombre);
        System.out.println("Carrera del estudiante:" + carrera);

        if (promedio == 10) {
            System.out.println("Si aprobo y con exelencia");
        }else if (promedio >7) {
            System.out.println("Si aprobo");

        } else {
            System.out.println("No aprobo");
        }
    }
}