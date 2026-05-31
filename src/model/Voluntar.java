package model;

public class Voluntar extends Persoana {
    private String rol;
    private String program;

    public Voluntar() {
    }

    public Voluntar(int id, String nume, String telefon, String email,
                    String rol, String program) {
        super(id, nume, telefon, email);
        this.rol = rol;
        this.program = program;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    @Override
    public String toString() {
        return "Voluntar{" +
                "id=" + id +
                ", nume='" + nume + '\'' +
                ", telefon='" + telefon + '\'' +
                ", email='" + email + '\'' +
                ", rol='" + rol + '\'' +
                ", program='" + program + '\'' +
                '}';
    }
}