import java.util.Scanner;

public class MenuPrincipal {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Agenda agenda = new Agenda();

        int opcion;

        do {
            System.out.println("\n-------- Agenda de Contactos --------");
            System.out.println("1. Agregar contacto");
            System.out.println("2. Buscar contacto");
            System.out.println("3. Eliminar contacto");
            System.out.println("4. Listar todos los contactos");
            System.out.println("5. Agregar grupo");
            System.out.println("6. Agregar contacto a grupo");
            System.out.println("7. Listar grupos");
            System.out.println("8. Mostrar contactos por grupo");
            System.out.println("9. Salir");
            System.out.println("-------------------------------------");
            System.out.println("Seleciona una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1:
                    System.out.println("Nombre: ");
                    String nombre = scanner.nextLine();

                    System.out.println("Teléfono: ");
                    String telefono = scanner.nextLine();

                    System.out.println("Email: ");
                    String email = scanner.nextLine();

                    Contacto contacto = new Contacto(nombre, telefono, email);
                    agenda.agregarContacto(contacto);

                    break;

                case 2:
                    System.out.println("Nombre del contacto: ");
                    nombre = scanner.nextLine();

                    Contacto encontrado = agenda.buscarContacto(nombre);

                    if (encontrado != null) {
                        System.out.println(encontrado);

                    } else {
                        System.out.println("No se encontro el contacto.");

                    }
                    break;

                case 3:
                    System.out.println("Nombre del contacto que desea eliminar: ");
                    nombre = scanner.nextLine();

                    if (agenda.eliminarContacto(nombre)){
                        System.out.println("El contacto se elimino correctamente.");

                    } else {
                        System.out.println("No se encontro el contacto.");

                    }
                    break;

                case 4:
                    agenda.listarContactos();

                    break;

                case 5:
                    System.out.println("Nombre del nuevo grupo: ");
                    String grupo = scanner.nextLine();

                    agenda.agregarGrupo(grupo);

                    break;

                case 6:
                    System.out.println("Nombre del contacto: ");
                    nombre = scanner.nextLine();

                    System.out.println("Nombre del grupo: ");
                    grupo = scanner.nextLine();

                    agenda.agregarContactoAGrupo(nombre, grupo);

                    break;

                case 7:
                    agenda.listarGrupos();

                    break;

                case 8:
                    System.out.println("Nombre del grupo: ");
                    grupo = scanner.nextLine();

                    agenda.mostrarContactosPorGrupo(grupo);

                    break;

                case 9:
                    System.out.println("Hasta la proxima.");

                    break;

                default:
                    System.out.println("Esta opción no es valida.");
            }
        } while (opcion != 9);
        scanner.close();

    }
}
