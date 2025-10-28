import colas.Cola;
import java.util.Scanner;
import pilas.Pila;


public class Main{
    public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            Pila pila = new Pila();
            Cola cola = new Cola();
            int input = 0;

            do {
                System.out.println("\n=== MENÚ PRINCIPAL ===");
                System.out.println("1. Probar Pila");
                System.out.println("2. Probar Cola");
                System.out.println("3. Salir");
                System.out.print("Opción: ");
                input = scanner.nextInt();

                switch (input) {
                    case 1:
                        menuPila(scanner, pila);
                        break;
                    case 2:
                        menuCola(scanner, cola);
                        break;
                    case 3:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción inválida. Por favor, intente de nuevo.");
                        break;
                }

            } while (input != 3);

            scanner.close();
    }

    public static void menuPila(Scanner scanner, Pila pila) {
        int opcionPila;
        do {
            System.out.println("\n--- PILA ---");
            System.out.println("1. Push (agregar)");
            System.out.println("2. Pop (eliminar)");
            System.out.println("3. Peek (ver tope)");
            System.out.println("4. Is Empty");
            System.out.println("5. Volver");
            System.out.print("Opción: ");
            opcionPila = scanner.nextInt();

            switch (opcionPila) {
                case 1:
                    System.out.print("Ingrese un número para agregar a la pila: ");
                    int valorPush = scanner.nextInt();
                    pila.push(valorPush);
                    System.out.println(valorPush + " agregado a la pila.");
                    break;

                case 2:
                    if (!pila.isEmpty()) {
                        int valorPop = pila.peak(); 
                        pila.pop();
                        System.out.println(valorPop + " eliminado de la pila.");
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;

                case 3:
                    if (!pila.isEmpty()) {
                        System.out.println("Tope de la pila: " + pila.peak());
                    } else {
                        System.out.println("La pila está vacía.");
                    }
                    break;

                case 4:
                    System.out.println("¿Está vacía?: " + pila.isEmpty());
                    break;

                case 5:
                    System.out.println("Volviendo al menú principal...");
                    break;

                default:
                    System.out.println("Opción inválida. Por favor, intente de nuevo.");
                    break;
            }

            } while (opcionPila != 5);

        
        };
    

















        
    public static void menuCola(Scanner scanner, Cola cola )
    {
            int opcionCola;
            do{
                System.out.println("\n--- Cola ---");
                System.out.println("1. Enqueue (Encolar)");
                System.out.println("2. Dequeue (Eliminar primero)");
                System.out.println("3. Peek (ver tope)");
                System.out.println("4. Mostrar cola");
                System.out.println("5. Esta vacio");
                System.out.println("6. Volver");
                opcionCola = scanner.nextInt();

                switch (opcionCola)
                {
                    case 1:
                        System.out.println("\n Ingrese el numero a encolar");
                        int numero = scanner.nextInt();
                        cola.enqueue(numero);
                        System.out.println("Ingresado correctamente");
                        break;
                    case 2:
                        System.out.println("El numero Desencolado es: "+ cola.dequeue());
                        break;
                    case 3:
                        System.out.println("El primer numero en la fila es :" + cola.peek());
                        break;
                    case 4:
                        cola.mostrar();
                        break;
                    case 5:
                        if (cola.isEmpty()){
                            System.out.println("La cola esta vacia");
                        }
                        else
                        {
                            System.out.println("La  cola no esta vacia");
                        };
                        break; 
                    default:
                        System.out.println("Opcion incorrecta");               
                }
            } while (opcionCola != 6);
            
            
        }

    }