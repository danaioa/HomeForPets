import model.*;
import service.*;
import config.DatabaseConnection;
import exception.AnimalIndisponibilException;
import exception.EntitateNegasitaException;
import interfata.Afisabil;
import java.util.Scanner;

public class Main {

    private static boolean esteAdmin(User user) {
        return user.getRol() == Rol.ADMIN;
    }

    private static boolean esteAdoptator(User user) {
        return user.getRol() == Rol.ADOPTATOR;
    }

    public static void main(String[] args) {

        DatabaseConnection.getInstance();

        Scanner scanner = new Scanner(System.in);

        AuthService authService = new AuthService();
        AnimalService animalService = new AnimalService();
        PersoanaService persoanaService = new PersoanaService();
        AdoptieService adoptieService = new AdoptieService();
        DonatieService donatieService = new DonatieService();
        ProgramareService programareService = new ProgramareService();

        User user = null;

        while (user == null) {
            System.out.println("\n===== AUTENTIFICARE =====");
            System.out.println("1. Login");
            System.out.println("2. Register adoptator");
            System.out.println("0. Iesire");
            System.out.print("Alege optiunea: ");

            int authOption = scanner.nextInt();
            scanner.nextLine();

            if (authOption == 0) {
                System.out.println("La revedere!");
                scanner.close();
                return;
            }

            if (authOption == 2) {
                System.out.print("Username nou: ");
                String usernameNou = scanner.nextLine();

                System.out.print("Parola noua: ");
                String parolaNoua = scanner.nextLine();

                authService.registerAdoptator(usernameNou, parolaNoua);
                System.out.println("Acum te poti autentifica.");
            } else if (authOption == 1) {
                System.out.print("Username: ");
                String username = scanner.nextLine();

                System.out.print("Password: ");
                String password = scanner.nextLine();

                user = authService.login(username, password);

                if (user == null) {
                    System.out.println("Username sau parola gresita.");
                }
            } else {
                System.out.println("Optiune invalida.");
            }
        }

        System.out.println("Autentificare reusita! Rol: " + user.getRol());

        int optiune;

        do {
            System.out.println("\n===== MENIU =====");

            System.out.println("2. Afiseaza animale");
            System.out.println("3. Afiseaza animale disponibile");
            System.out.println("4. Cauta animale dupa specie");

            if (esteAdoptator(user)) {
                System.out.println("6. Creeaza cerere adoptie");
                System.out.println("8. Adauga donatie");
                System.out.println("22. Adauga programare");
            }

            if (esteAdmin(user)) {
                System.out.println("1. Adauga animal");
                System.out.println("5. Adauga adoptator");
                System.out.println("7. Aproba cerere adoptie");
                System.out.println("9. Afiseaza donatii");
                System.out.println("10. Actualizeaza animal");
                System.out.println("11. Sterge animal");
                System.out.println("12. Afiseaza adoptatori");
                System.out.println("13. Actualizeaza adoptator");
                System.out.println("14. Sterge adoptator");
                System.out.println("15. Actualizeaza donatie");
                System.out.println("16. Sterge donatie");
                System.out.println("17. Afiseaza suma totala donatii");
                System.out.println("18. Adauga veterinar");
                System.out.println("19. Afiseaza veterinari");
                System.out.println("20. Actualizeaza veterinar");
                System.out.println("21. Sterge veterinar");
                System.out.println("23. Afiseaza programari");
                System.out.println("24. Actualizeaza programare");
                System.out.println("25. Sterge programare");
            }

            System.out.println("0. Iesire");

            System.out.print("Alege optiunea: ");
            optiune = scanner.nextInt();
            scanner.nextLine();

            switch (optiune) {

                case 1:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("Nume: ");
                    String nume = scanner.nextLine();

                    System.out.print("Specie: ");
                    String specie = scanner.nextLine();

                    System.out.print("Rasa: ");
                    String rasa = scanner.nextLine();

                    System.out.print("Varsta: ");
                    int varsta = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Sex: ");
                    String sex = scanner.nextLine();

                    Animal animal = new Animal(0, nume, specie, rasa, varsta, sex, true, "Buna");
                    animalService.adaugaAnimal(animal);
                    break;

                case 2:
                    animalService.afiseazaToateAnimalele();
                    break;

                case 3:
                    animalService.afiseazaAnimaleDisponibile();
                    break;

                case 4:
                    System.out.print("Introdu specie: ");
                    String specieCautata = scanner.nextLine();
                    animalService.cautaDupaSpecie(specieCautata);
                    break;

                case 5:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("Nume: ");
                    String numeAdoptator = scanner.nextLine();

                    System.out.print("Telefon: ");
                    String telefon = scanner.nextLine();

                    System.out.print("Email: ");
                    String email = scanner.nextLine();

                    System.out.print("Adresa: ");
                    String adresa = scanner.nextLine();

                    Adoptator adoptator = new Adoptator(0, numeAdoptator, telefon, email, adresa, true);
                    persoanaService.adaugaAdoptator(adoptator);
                    break;

                case 6:
                    if (!esteAdoptator(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID cerere: ");
                    int idCerere = scanner.nextInt();

                    System.out.print("ID animal: ");
                    int idAnimal = scanner.nextInt();

                    System.out.print("ID adoptator: ");
                    int idAd = scanner.nextInt();
                    scanner.nextLine();

                    Animal animalGasit = animalService.gasesteAnimalDupaId(idAnimal);
                    Adoptator adoptatorGasit = persoanaService.gasesteAdoptatorDupaId(idAd);

                    if (animalGasit == null || adoptatorGasit == null) {
                        System.out.println("Date invalide!");
                        break;
                    }

                    CerereAdoptie cerere = new CerereAdoptie(
                            idCerere,
                            animalGasit,
                            adoptatorGasit,
                            "2026-04-23",
                            "IN_ASTEPTARE"
                    );

                    try {
                        adoptieService.creeazaCerere(cerere);
                    } catch (AnimalIndisponibilException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 7:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID cerere: ");
                    int idAprobare = scanner.nextInt();
                    scanner.nextLine();

                    try {
                        adoptieService.aprobaCerere(idAprobare);
                    } catch (EntitateNegasitaException e) {
                        System.out.println(e.getMessage());
                    }
                    break;

                case 8:
                    if (!esteAdoptator(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("Nume donator: ");
                    String numeDonator = scanner.nextLine();

                    System.out.print("Suma: ");
                    double suma = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Data donatie YYYY-MM-DD: ");
                    String dataDonatie = scanner.nextLine();

                    System.out.print("Tip donatie: ");
                    String tipDonatie = scanner.nextLine();

                    Donatie donatie = new Donatie(0, numeDonator, suma, dataDonatie, tipDonatie, user.getId());
                    donatieService.adaugaDonatie(donatie);
                    break;

                case 9:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    donatieService.afiseazaDonatii();
                    break;

                case 10:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID animal de actualizat: ");
                    int idUpdate = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nume nou: ");
                    String numeNou = scanner.nextLine();

                    System.out.print("Specie noua: ");
                    String specieNoua = scanner.nextLine();

                    System.out.print("Rasa noua: ");
                    String rasaNoua = scanner.nextLine();

                    System.out.print("Varsta noua: ");
                    int varstaNoua = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Sex nou: ");
                    String sexNou = scanner.nextLine();

                    System.out.print("Disponibil pentru adoptie true/false: ");
                    boolean disponibilNou = scanner.nextBoolean();
                    scanner.nextLine();

                    System.out.print("Stare sanatate noua: ");
                    String stareNoua = scanner.nextLine();

                    Animal animalActualizat = new Animal(
                            idUpdate,
                            numeNou,
                            specieNoua,
                            rasaNoua,
                            varstaNoua,
                            sexNou,
                            disponibilNou,
                            stareNoua
                    );

                    animalService.actualizeazaAnimal(animalActualizat);
                    break;

                case 11:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID animal de sters: ");
                    int idStergere = scanner.nextInt();
                    scanner.nextLine();

                    animalService.stergeAnimal(idStergere);
                    break;

                case 12:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    persoanaService.afiseazaAdoptatori();
                    break;

                case 13:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID adoptator de actualizat: ");
                    int idAdoptatorUpdate = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nume nou: ");
                    String numeAdoptatorNou = scanner.nextLine();

                    System.out.print("Telefon nou: ");
                    String telefonNou = scanner.nextLine();

                    System.out.print("Email nou: ");
                    String emailNou = scanner.nextLine();

                    System.out.print("Adresa noua: ");
                    String adresaNoua = scanner.nextLine();

                    System.out.print("Are experienta cu animale true/false: ");
                    boolean experientaNoua = scanner.nextBoolean();
                    scanner.nextLine();

                    Adoptator adoptatorActualizat = new Adoptator(
                            idAdoptatorUpdate,
                            numeAdoptatorNou,
                            telefonNou,
                            emailNou,
                            adresaNoua,
                            experientaNoua
                    );

                    persoanaService.actualizeazaAdoptator(adoptatorActualizat);
                    break;

                case 14:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID adoptator de sters: ");
                    int idAdoptatorStergere = scanner.nextInt();
                    scanner.nextLine();

                    persoanaService.stergeAdoptator(idAdoptatorStergere);
                    break;

                case 15:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID donatie de actualizat: ");
                    int idDonatieUpdate = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nume donator nou: ");
                    String numeDonatorNou = scanner.nextLine();

                    System.out.print("Suma noua: ");
                    double sumaNoua = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.print("Data donatie noua YYYY-MM-DD: ");
                    String dataDonatieNoua = scanner.nextLine();

                    System.out.print("Tip donatie nou: ");
                    String tipDonatieNou = scanner.nextLine();

                    Donatie donatieActualizata = new Donatie(
                            idDonatieUpdate,
                            numeDonatorNou,
                            sumaNoua,
                            dataDonatieNoua,
                            tipDonatieNou
                    );

                    donatieService.actualizeazaDonatie(donatieActualizata);
                    break;

                case 16:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID donatie de sters: ");
                    int idDonatieStergere = scanner.nextInt();
                    scanner.nextLine();

                    donatieService.stergeDonatie(idDonatieStergere);
                    break;

                case 17:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.println("Suma totala donatii: " + donatieService.calculeazaSumaTotala());
                    break;

                case 18:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("Nume veterinar: ");
                    String numeVeterinar = scanner.nextLine();

                    System.out.print("Telefon: ");
                    String telefonVeterinar = scanner.nextLine();

                    System.out.print("Email: ");
                    String emailVeterinar = scanner.nextLine();

                    System.out.print("Specializare: ");
                    String specializare = scanner.nextLine();

                    System.out.print("Ani experienta: ");
                    int aniExperienta = scanner.nextInt();
                    scanner.nextLine();

                    Veterinar veterinar = new Veterinar(
                            0,
                            numeVeterinar,
                            telefonVeterinar,
                            emailVeterinar,
                            specializare,
                            aniExperienta
                    );

                    persoanaService.adaugaVeterinar(veterinar);
                    break;

                case 19:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    persoanaService.afiseazaVeterinari();
                    break;

                case 20:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID veterinar de actualizat: ");
                    int idVeterinarUpdate = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nume nou: ");
                    String numeVeterinarNou = scanner.nextLine();

                    System.out.print("Telefon nou: ");
                    String telefonVeterinarNou = scanner.nextLine();

                    System.out.print("Email nou: ");
                    String emailVeterinarNou = scanner.nextLine();

                    System.out.print("Specializare noua: ");
                    String specializareNoua = scanner.nextLine();

                    System.out.print("Ani experienta noi: ");
                    int aniExperientaNoi = scanner.nextInt();
                    scanner.nextLine();

                    Veterinar veterinarActualizat = new Veterinar(
                            idVeterinarUpdate,
                            numeVeterinarNou,
                            telefonVeterinarNou,
                            emailVeterinarNou,
                            specializareNoua,
                            aniExperientaNoi
                    );

                    persoanaService.actualizeazaVeterinar(veterinarActualizat);
                    break;

                case 21:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID veterinar de sters: ");
                    int idVeterinarStergere = scanner.nextInt();
                    scanner.nextLine();

                    persoanaService.stergeVeterinar(idVeterinarStergere);
                    break;

                case 22:
                    if (!esteAdoptator(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID animal: ");
                    int idAnimalProgramare = scanner.nextInt();

                    System.out.print("ID adoptator: ");
                    int idAdoptatorProgramare = scanner.nextInt();
                    scanner.nextLine();

                    Animal animalProgramare = animalService.gasesteAnimalDupaId(idAnimalProgramare);
                    Adoptator adoptatorProgramare = persoanaService.gasesteAdoptatorDupaId(idAdoptatorProgramare);

                    if (animalProgramare == null || adoptatorProgramare == null) {
                        System.out.println("Animal sau adoptator invalid.");
                        break;
                    }

                    System.out.print("Data programare YYYY-MM-DD: ");
                    String dataProgramare = scanner.nextLine();

                    System.out.print("Tip programare: ");
                    String tipProgramare = scanner.nextLine();

                    Programare programare = new Programare(
                            0,
                            animalProgramare,
                            adoptatorProgramare,
                            dataProgramare,
                            tipProgramare
                    );

                    programareService.adaugaProgramare(programare);

                        Afisabil afisabil = programare;
                        afisabil.afiseazaDetalii();

                        break;

                case 23:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    programareService.afiseazaProgramari();
                    break;

                case 24:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID programare de actualizat: ");
                    int idProgramareUpdate = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Data noua YYYY-MM-DD: ");
                    String dataProgramareNoua = scanner.nextLine();

                    System.out.print("Tip programare nou: ");
                    String tipProgramareNou = scanner.nextLine();

                    Programare programareActualizata = new Programare(
                            idProgramareUpdate,
                            null,
                            null,
                            dataProgramareNoua,
                            tipProgramareNou
                    );

                    programareService.actualizeazaProgramare(programareActualizata);
                    break;

                case 25:
                    if (!esteAdmin(user)) {
                        System.out.println("Nu ai permisiune pentru aceasta actiune.");
                        break;
                    }

                    System.out.print("ID programare de sters: ");
                    int idProgramareStergere = scanner.nextInt();
                    scanner.nextLine();

                    programareService.stergeProgramare(idProgramareStergere);
                    break;

                case 0:
                    System.out.println("La revedere!");
                    break;

                default:
                    System.out.println("Optiune invalida!");
            }

        } while (optiune != 0);

        scanner.close();
    }
}