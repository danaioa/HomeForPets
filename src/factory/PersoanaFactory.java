package factory;

import model.*;

public class PersoanaFactory {

    public static Persoana creeazaPersoana(
            String tip,
            int id,
            String nume,
            String telefon,
            String email
    ) {
        if (tip.equalsIgnoreCase("adoptator")) {
            return new Adoptator(id, nume, telefon, email, "Necunoscuta", false);
        }

        if (tip.equalsIgnoreCase("veterinar")) {
            return new Veterinar(id, nume, telefon, email, "Generala", 0);
        }

        if (tip.equalsIgnoreCase("voluntar")) {
            return new Voluntar(id, nume, telefon, email, "Ajutor", "Flexibil");
        }

        return null;
    }
}