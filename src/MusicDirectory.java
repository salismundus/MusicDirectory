import java.util.*;

public class MusicDirectory {
    private static Scanner scanner = new Scanner(System.in);
    private static Directory dir = new Directory();

    public static void main(String[] args) {
        dir.load();
        initTestData();

        while (true) {
            System.out.println("\n===== MUSIC DIRECTORY =====");
            System.out.println("1. Show singers (with sorting)");
            System.out.println("2. Show composers (with sorting)");
            System.out.println("3. Show recordings of given genre (with sorting and filter)");
            System.out.println("4. Show popular or classical works (with sorting)");
            System.out.println("5. Add singer / poet / composer");
            System.out.println("6. Add work (popular / classical)");
            System.out.println("7. Add recording");
            System.out.println("8. Remove person by last name");
            System.out.println("9. Remove work by title");
            System.out.println("10. Save and exit");
            System.out.print("Your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                System.out.print("Sort by (lastName/birthDate/gender/voice/workCount): ");
                String sort = scanner.nextLine();
                dir.showSingers(sort);
            } else if (choice == 2) {
                System.out.print("Sort by (lastName/birthDate/gender/genreOfWorks/workName): ");
                String sort = scanner.nextLine();
                dir.showComposers(sort);
            } else if (choice == 3) {
                System.out.print("Genre (jazz/pop/rock/classical): ");
                String genre = scanner.nextLine();
                System.out.print("Sort by (title/creationDate/performanceDate): ");
                String sort = scanner.nextLine();
                System.out.print("Filter (none/singer/poet/composer): ");
                String filterType = scanner.nextLine();
                String filterName = "";
                if (filterType.equals("none") == false) {
                    System.out.print("Last name to filter by: ");
                    filterName = scanner.nextLine();
                }
                dir.showRecordingsByGenre(genre, sort, filterType, filterName);
            } else if (choice == 4) {
                System.out.print("Type (popular/classical): ");
                String type = scanner.nextLine();
                System.out.print("Sort by (creationDate/genre): ");
                String sort = scanner.nextLine();
                dir.showWorksByType(type, sort);
            } else if (choice == 5) {
                addPerson();
            } else if (choice == 6) {
                addWork();
            } else if (choice == 7) {
                addRecording();
            } else if (choice == 8) {
                System.out.print("Last name: ");
                String name = scanner.nextLine();
                dir.removePersonByLastName(name);
            } else if (choice == 9) {
                System.out.print("Title: ");
                String title = scanner.nextLine();
                dir.removeWorkByTitle(title);
            } else if (choice == 10) {
                dir.save();
                System.out.println("Bye!");
                break;
            } else {
                System.out.println("Wrong choice!");
            }
        }
    }

    private static void addPerson() {
        System.out.print("Kind (singer/poet/composer): ");
        String kind = scanner.nextLine();
        System.out.print("Last name: ");
        String lastName = scanner.nextLine();
        System.out.print("First name: ");
        String firstName = scanner.nextLine();
        System.out.print("Birth date (DD.MM.YYYY): ");
        String birth = scanner.nextLine();
        System.out.print("Gender (M/F): ");
        String gender = scanner.nextLine();

        if (kind.equals("singer")) {
            System.out.print("Voice (bass/bariton/tenor/soprano/kontralto): ");
            String voice = scanner.nextLine();
            dir.addSinger(new Singer(lastName, firstName, birth, gender, voice));
        } else if (kind.equals("poet")) {
            dir.addPoet(new Poet(lastName, firstName, birth, gender));
        } else if (kind.equals("composer")) {
            dir.addComposer(new Composer(lastName, firstName, birth, gender));
        } else {
            System.out.println("Unknown kind!");
        }
    }

    private static void addWork() {
        System.out.print("Type (popular/classical): ");
        String type = scanner.nextLine();
        System.out.print("Title: ");
        String title = scanner.nextLine();
        System.out.print("Creation date (DD.MM.YYYY): ");
        String date = scanner.nextLine();

        Work w;
        if (type.equals("classical")) {
            System.out.print("Voice requirements: ");
            String vr = scanner.nextLine();
            w = new ClassicalWork(title, date, vr);
        } else {
            System.out.print("Genre (jazz/pop/rock): ");
            String genre = scanner.nextLine();
            w = new PopularWork(title, date, genre);
        }

        System.out.print("Poet last names (comma separated, empty if none): ");
        String poetsLine = scanner.nextLine();
        if (poetsLine.length() > 0) {
            String[] names = poetsLine.split(",");
            for (int i = 0; i < names.length; i++) {
                Poet p = findPoet(names[i].trim());
                if (p != null) w.addPoet(p);
                else System.out.println("Poet " + names[i].trim() + " not found.");
            }
        }
        System.out.print("Composer last names (comma separated, empty if none): ");
        String compLine = scanner.nextLine();
        if (compLine.length() > 0) {
            String[] names = compLine.split(",");
            for (int i = 0; i < names.length; i++) {
                Composer c = findComposer(names[i].trim());
                if (c != null) w.addComposer(c);
                else System.out.println("Composer " + names[i].trim() + " not found.");
            }
        }

        dir.addWork(w);
    }

    private static void addRecording() {
        System.out.print("Work title: ");
        String title = scanner.nextLine();
        Work w = null;
        for (int i = 0; i < dir.getAllWorks().size(); i++) {
            if (dir.getAllWorks().get(i).getTitle().equals(title)) {
                w = dir.getAllWorks().get(i);
                break;
            }
        }
        if (w == null) { System.out.println("Work not found!"); return; }

        System.out.print("Performance date (DD.MM.YYYY): ");
        String date = scanner.nextLine();
        Recording r = new Recording(w, date);

        System.out.print("Singer last names (comma separated): ");
        String singersLine = scanner.nextLine();
        if (singersLine.length() > 0) {
            String[] names = singersLine.split(",");
            for (int i = 0; i < names.length; i++) {
                Singer s = findSinger(names[i].trim());
                if (s != null) r.addPerformer(s);
                else System.out.println("Singer " + names[i].trim() + " not found.");
            }
        }

        dir.addRecording(r);
    }

    private static Singer findSinger(String lastName) {
        for (int i = 0; i < dir.getAllSingers().size(); i++) {
            if (dir.getAllSingers().get(i).getLastName().equals(lastName)) return dir.getAllSingers().get(i);
        }
        return null;
    }

    private static Poet findPoet(String lastName) {
        for (int i = 0; i < dir.getAllPoets().size(); i++) {
            if (dir.getAllPoets().get(i).getLastName().equals(lastName)) return dir.getAllPoets().get(i);
        }
        return null;
    }

    private static Composer findComposer(String lastName) {
        for (int i = 0; i < dir.getAllComposers().size(); i++) {
            if (dir.getAllComposers().get(i).getLastName().equals(lastName)) return dir.getAllComposers().get(i);
        }
        return null;
    }

    private static void initTestData() {
        if (dir.getAllSingers().isEmpty() && dir.getAllPoets().isEmpty() && dir.getAllComposers().isEmpty()) {
            // Singers
            Singer s1 = new Singer("Pavarotti", "Luciano", "12.10.1935", "M", "tenor");
            Singer s2 = new Singer("Callas", "Maria", "02.12.1923", "F", "soprano");
            Singer s3 = new Singer("Sinatra", "Frank", "12.12.1915", "M", "bariton");
            dir.addSinger(s1); dir.addSinger(s2); dir.addSinger(s3);

            // Poets
            Poet p1 = new Poet("Pushkin", "Aleksandr", "06.06.1799", "M");
            Poet p2 = new Poet("Lennon", "John", "09.10.1940", "M");
            dir.addPoet(p1); dir.addPoet(p2);

            // Composers
            Composer c1 = new Composer("Mozart", "Wolfgang", "27.01.1756", "M");
            Composer c2 = new Composer("McCartney", "Paul", "18.06.1942", "M");
            dir.addComposer(c1); dir.addComposer(c2);

            // Works
            ClassicalWork w1 = new ClassicalWork("Magic Flute", "01.01.1791", "soprano + tenor");
            w1.addComposer(c1);
            dir.addWork(w1);

            PopularWork w2 = new PopularWork("Yesterday", "01.01.1965", "pop");
            w2.addPoet(p2);
            w2.addComposer(c2);
            dir.addWork(w2);

            PopularWork w3 = new PopularWork("My Way", "01.01.1969", "jazz");
            dir.addWork(w3);

            // Recordings
            Recording r1 = new Recording(w1, "15.05.1990");
            r1.addPerformer(s1); r1.addPerformer(s2);
            dir.addRecording(r1);

            Recording r2 = new Recording(w2, "20.06.2000");
            r2.addPerformer(s1);
            dir.addRecording(r2);

            Recording r3 = new Recording(w3, "10.10.1970");
            r3.addPerformer(s3);
            dir.addRecording(r3);
        }
    }
}
