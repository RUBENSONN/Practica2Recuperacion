package entities;

public class Alumno {

    // ===== ATRIBUTOS (8, todos privados) =====
    private int id;
    private String nombre;
    private String apellido;
    private int edad;
    private String email;
    private double notaMedia;
    private boolean repetidor;
    private String curso;

    // ===== CONSTRUCTOR VACÍO =====
    public Alumno() {
    }

    // ===== CONSTRUCTOR COMPLETO =====
    public Alumno(int id, String nombre, String apellido, int edad,
                  String email, double notaMedia, boolean repetidor, String curso) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.email = email;
        this.notaMedia = notaMedia;
        this.repetidor = repetidor;
        this.curso = curso;
    }

    // ===== GETTERS Y SETTERS =====
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public double getNotaMedia() {
        return notaMedia;
    }

    public void setNotaMedia(double notaMedia) {
        this.notaMedia = notaMedia;
    }

    public boolean isRepetidor() {
        return repetidor;
    }

    public void setRepetidor(boolean repetidor) {
        this.repetidor = repetidor;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }

    // ===== MÉTODOS ESTÁTICOS =====
    public static boolean aprobado(double nota) {
        return nota >= 5.0;
    }

    public static double calcularMedia(double n1, double n2, double n3) {
        return (n1 + n2 + n3) / 3;
    }
}
