import java.util.*;

public class AgendaApp {


    static class Contacto {
        private int id;
        private String nombre;
        private String telefono;
        private String email;

        public Contacto(int id, String nombre, String telefono, String email) {
            this.id = id;
            this.nombre = nombre;
            this.telefono = telefono;
            this.email = email;
        }

        public int getId() { return id; }
        public String getNombre() { return nombre; }
        public String getTelefono() { return telefono; }
        public String getEmail() { return email; }

        public void setNombre(String nombre) { this.nombre = nombre; }
        public void setTelefono(String telefono) { this.telefono = telefono; }
        public void setEmail(String email) { this.email = email; }

        @Override
        public String toString() {
            return String.format("#%d | %s | %s | %s", id, nombre, telefono, email);
        }
    }


    private final List<Contacto> contactos = new ArrayList<>();
    private int nextId = 1;
    private final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new AgendaApp().run();
    }

    private void run() {
        while (true) {
            System.out.println("\n=== Agenda de Contactos ===");
            System.out.println("1) Listar");
            System.out.println("2) Añadir");
            System.out.println("3) Buscar");
            System.out.println("4) Borrar");
            System.out.println("5) Salir");
            System.out.print("Elige opción: ");
            String opt = sc.nextLine().trim();

            switch (opt) {
                case "1": listar(); break;
                case "2": anadir(); break;
                case "3": buscar(); break;
                case "4": borrar(); break;
                case "5": System.out.println("¡Hasta luego!"); return;
                default:  System.out.println("Opción no válida.");
            }
        }
    }

    private void listar() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos.");
            return;
        }
        System.out.println("\nID | NOMBRE | TELÉFONO | EMAIL");
        for (Contacto c : contactos) System.out.println(c);
    }

    private void anadir() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        if (nombre.isEmpty()) { System.out.println("El nombre no puede estar vacío."); return; }

        System.out.print("Teléfono: ");
        String tel = sc.nextLine().trim();

        System.out.print("Email: ");
        String email = sc.nextLine().trim();

        Contacto c = new Contacto(nextId++, nombre, tel, email);
        contactos.add(c);
        System.out.println("Añadido: " + c);
    }

    private void buscar() {
        System.out.print("Buscar por nombre o teléfono o email: ");
        String q = sc.nextLine().trim().toLowerCase();
        if (q.isEmpty()) { System.out.println("Búsqueda vacía."); return; }

        List<Contacto> res = new ArrayList<>();
        for (Contacto c : contactos) {
            if (c.getNombre().toLowerCase().contains(q) ||
                c.getTelefono().toLowerCase().contains(q) ||
                c.getEmail().toLowerCase().contains(q)) {
                res.add(c);
            }
        }
        if (res.isEmpty()) System.out.println("Sin resultados.");
        else {
            System.out.println("Resultados:");
            for (Contacto c : res) System.out.println("  " + c);
        }
    }

    private void borrar() {
        System.out.print("ID a borrar: ");
        String s = sc.nextLine().trim();
        int id;
        try { id = Integer.parseInt(s); }
        catch (NumberFormatException e) { System.out.println("ID inválido."); return; }

        Contacto encontrado = null;
        for (Contacto c : contactos) if (c.getId() == id) { encontrado = c; break; }
        if (encontrado == null) { System.out.println("No existe ese ID."); return; }

        contactos.remove(encontrado);
        System.out.println("Borrado: " + encontrado);
    }
}
