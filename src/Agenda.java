import java.util.*;

// .contains() --> se usa para verificar si existe un elemento
// .containsKey() --> verifica si hay una clave que se llame igual a
// .isEmpty() --> Sirve para ver si una coleccion esta vacia.

public class Agenda {

    private TreeMap<String, Contacto> contactos;
    private HashSet<String> grupos;
    private HashMap<String, ArrayList<Contacto>> contactosPorGrupo;

    //Constructorr
    public Agenda(){
        contactos = new TreeMap<>();
        grupos = new HashSet<>();
        contactosPorGrupo = new HashMap<>();
    }

    // Agregar un contacto nuevo
    public void agregarContacto(Contacto contacto) {

        if (contactos.containsKey(contacto.getNombre())){
            System.out.println("Error, ya tiene guardado un contacto con ese nombre.");

            return;
        }
        contactos.put(contacto.getNombre(), contacto);
        System.out.println("El contacto se agregó correctamente.");
    }

    //Buscar un contacto
    public Contacto buscarContacto(String nombre) {
        return contactos.get(nombre);
    }

    // Eliminar un contacto
    public boolean eliminarContacto(String nombre){
        Contacto contacto = contactos.remove(nombre);

        if (contacto == null){
            return false;

        }

        //Para eliminar el contacto tambien de los grupos
        for (List<Contacto> lista : contactosPorGrupo.values()){
            lista.remove(contacto);
        }
        return true;
    }

    //Listar los contactos
    public void listarContactos(){

        if (contactos.isEmpty()) {

            System.out.println("No hay contactos registrados aún.");

            return;
        }
        for (Contacto contacto : contactos.values()) {
            System.out.println(contacto);

        }
    }

    //Agregar un grupo
    public void agregarGrupo(String nombreGrupo) {
        if (grupos.contains(nombreGrupo)){
            System.out.println("Ya existe un grupo con este nombre");

            return;
        }
        grupos.add(nombreGrupo);
        contactosPorGrupo.put(nombreGrupo, new ArrayList<>());
        System.out.println("El grupo se creó correctamente.");

    }

    //Agregar un contacto a un grupo
    public void agregarContactoAGrupo(String nombreContacto, String nombreGrupo) {
        Contacto contacto = contactos.get(nombreContacto);

        if (contacto == null) {
            System.out.println("El contacto no existe.");

            return;
        }

        if (!grupos.contains(nombreGrupo)){
            System.out.println("El grupo no existe.");

            return;
        }

        contactosPorGrupo.get(nombreGrupo).add(contacto);
        System.out.println("El contacto se agregó correctamente al grupo");
    }

    //Listar grupos
    public void listarGrupos(){

        if (grupos.isEmpty()) {
            System.out.println("No hay grupos");

            return;
        }

        for (String grupo : grupos) {
            System.out.println(grupo);
        }
    }

    //Mostrar los contactos por grupo
    public void mostrarContactosPorGrupo(String nombreGrupo){

        if (!grupos.contains(nombreGrupo)) {

            System.out.println("El grupo no existe.");

            return;
        }

        ArrayList<Contacto> lista = contactosPorGrupo.get(nombreGrupo);

        if (lista.isEmpty()) {
            System.out.println("El grupo no tiene contactos.");

            return;
        }

        System.out.println("Contactos del grupo " + nombreGrupo + ":");

        for (Contacto contacto : lista) {
            System.out.println(contacto);
        }
    }






}
