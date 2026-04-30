package Clases;

public class Titular {
    private String dni;
    private String nombre;
    private String apellido;
    private String telefono;
    private String mail;

        public String getdni() {return this.dni;}
    public void setdni (String valor) { this.dni = valor;}

    public String getnombre() {return this.nombre;}
    public void setnombre (String valor) { this.nombre = valor;}

    public String getapellido() {return this.apellido;}
    public void setapellido (String valor) { this.apellido = valor;}

    public String gettelefono() {return this.telefono;}
    public void settelefono (String valor) { this.telefono = valor;}

    public String getmail() {return this.mail;}
    public void setmail (String valor) { this.mail = valor;}
    
    public Titular(String dni, String nombre, String apellido, String telefono, String mail) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.mail = mail;
    }

    public String nombreCompleto() {
        return nombre + " " + apellido;
    }
}