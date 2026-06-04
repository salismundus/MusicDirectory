import java.io.*;
import java.util.*;

public class Directory {
    private ArrayList<Singer> allSingers = new ArrayList<Singer>();
    private ArrayList<Poet> allPoets = new ArrayList<Poet>();
    private ArrayList<Composer> allComposers = new ArrayList<Composer>();
    private ArrayList<Work> allWorks = new ArrayList<Work>();
    private ArrayList<Recording> allRecordings = new ArrayList<Recording>();
    private String dataFile = "music_data.txt";

    public ArrayList<Singer> getAllSingers() { return allSingers; }
    public ArrayList<Poet> getAllPoets() { return allPoets; }
    public ArrayList<Composer> getAllComposers() { return allComposers; }
    public ArrayList<Work> getAllWorks() { return allWorks; }
    public ArrayList<Recording> getAllRecordings() { return allRecordings; }

    private String dateKey(String date) {
        String[] p = date.split("\\.");
        return p[2] + p[1] + p[0];
    }

    public void load() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(dataFile));

            int singerCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < singerCount; i++) {
                String[] parts = br.readLine().split(";", -1);
                allSingers.add(new Singer(parts[0], parts[1], parts[2], parts[3], parts[4]));
            }

            int poetCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < poetCount; i++) {
                String[] parts = br.readLine().split(";", -1);
                allPoets.add(new Poet(parts[0], parts[1], parts[2], parts[3]));
            }

            int composerCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < composerCount; i++) {
                String[] parts = br.readLine().split(";", -1);
                allComposers.add(new Composer(parts[0], parts[1], parts[2], parts[3]));
            }

            int workCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < workCount; i++) {
                String[] parts = br.readLine().split(";", -1);
                String kind = parts[0];
                String title = parts[1];
                String date = parts[2];
                String fourth = parts[3];
                String poetsStr = parts[4];
                String composersStr = parts[5];

                Work w;
                if (kind.equals("classical")) {
                    w = new ClassicalWork(title, date, fourth);
                } else {
                    w = new PopularWork(title, date, fourth);
                }

                if (poetsStr.length() > 0) {
                    String[] idxs = poetsStr.split(",");
                    for (int j = 0; j < idxs.length; j++) {
                        w.addPoet(allPoets.get(Integer.parseInt(idxs[j])));
                    }
                }
                if (composersStr.length() > 0) {
                    String[] idxs = composersStr.split(",");
                    for (int j = 0; j < idxs.length; j++) {
                        w.addComposer(allComposers.get(Integer.parseInt(idxs[j])));
                    }
                }
                allWorks.add(w);
            }

            int recCount = Integer.parseInt(br.readLine());
            for (int i = 0; i < recCount; i++) {
                String[] parts = br.readLine().split(";", -1);
                int workIdx = Integer.parseInt(parts[0]);
                String singersStr = parts[1];
                String date = parts[2];

                Recording r = new Recording(allWorks.get(workIdx), date);
                if (singersStr.length() > 0) {
                    String[] idxs = singersStr.split(",");
                    for (int j = 0; j < idxs.length; j++) {
                        r.addPerformer(allSingers.get(Integer.parseInt(idxs[j])));
                    }
                }
                allRecordings.add(r);
            }

            br.close();
            System.out.println("Data loaded from file.");
        } catch (IOException e) {
            System.out.println("File not found. Creating new directory.");
        }
    }

    public void save() {
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(dataFile));

            bw.write(allSingers.size() + "\n");
            for (int i = 0; i < allSingers.size(); i++) {
                Singer s = allSingers.get(i);
                bw.write(s.getLastName() + ";" + s.getFirstName() + ";" + s.getBirthDate() + ";" +
                         s.getGender() + ";" + s.getVoice() + "\n");
            }

            bw.write(allPoets.size() + "\n");
            for (int i = 0; i < allPoets.size(); i++) {
                Poet p = allPoets.get(i);
                bw.write(p.getLastName() + ";" + p.getFirstName() + ";" + p.getBirthDate() + ";" + p.getGender() + "\n");
            }

            bw.write(allComposers.size() + "\n");
            for (int i = 0; i < allComposers.size(); i++) {
                Composer c = allComposers.get(i);
                bw.write(c.getLastName() + ";" + c.getFirstName() + ";" + c.getBirthDate() + ";" + c.getGender() + "\n");
            }

            bw.write(allWorks.size() + "\n");
            for (int i = 0; i < allWorks.size(); i++) {
                Work w = allWorks.get(i);
                String kind;
                String fourth;
                if (w.isClassical()) {
                    kind = "classical";
                    fourth = ((ClassicalWork) w).getVoiceRequirements();
                } else {
                    kind = "popular";
                    fourth = w.getGenre();
                }

                String poetsStr = "";
                for (int j = 0; j < w.getPoets().size(); j++) {
                    if (j > 0) poetsStr = poetsStr + ",";
                    poetsStr = poetsStr + allPoets.indexOf(w.getPoets().get(j));
                }
                String composersStr = "";
                for (int j = 0; j < w.getComposers().size(); j++) {
                    if (j > 0) composersStr = composersStr + ",";
                    composersStr = composersStr + allComposers.indexOf(w.getComposers().get(j));
                }

                bw.write(kind + ";" + w.getTitle() + ";" + w.getCreationDate() + ";" + fourth + ";" +
                         poetsStr + ";" + composersStr + "\n");
            }

            bw.write(allRecordings.size() + "\n");
            for (int i = 0; i < allRecordings.size(); i++) {
                Recording r = allRecordings.get(i);
                int workIdx = allWorks.indexOf(r.getWork());
                String singersStr = "";
                for (int j = 0; j < r.getPerformers().size(); j++) {
                    if (j > 0) singersStr = singersStr + ",";
                    singersStr = singersStr + allSingers.indexOf(r.getPerformers().get(j));
                }
                bw.write(workIdx + ";" + singersStr + ";" + r.getPerformanceDate() + "\n");
            }

            bw.close();
            System.out.println("Data saved to file.");
        } catch (IOException e) {
            System.out.println("Save error: " + e.getMessage());
        }
    }

    // CRUD

    public void addSinger(Singer s) { allSingers.add(s); System.out.println("Singer " + s.getLastName() + " added."); }
    public void addPoet(Poet p) { allPoets.add(p); System.out.println("Poet " + p.getLastName() + " added."); }
    public void addComposer(Composer c) { allComposers.add(c); System.out.println("Composer " + c.getLastName() + " added."); }
    public void addWork(Work w) { allWorks.add(w); System.out.println("Work " + w.getTitle() + " added."); }
    public void addRecording(Recording r) { allRecordings.add(r); System.out.println("Recording added."); }

    public void removePersonByLastName(String lastName) {
        for (int i = 0; i < allSingers.size(); i++) {
            if (allSingers.get(i).getLastName().equals(lastName)) {
                allSingers.remove(i);
                System.out.println("Singer " + lastName + " removed.");
                return;
            }
        }
        for (int i = 0; i < allPoets.size(); i++) {
            if (allPoets.get(i).getLastName().equals(lastName)) {
                allPoets.remove(i);
                System.out.println("Poet " + lastName + " removed.");
                return;
            }
        }
        for (int i = 0; i < allComposers.size(); i++) {
            if (allComposers.get(i).getLastName().equals(lastName)) {
                allComposers.remove(i);
                System.out.println("Composer " + lastName + " removed.");
                return;
            }
        }
        System.out.println("Person not found!");
    }

    public void removeWorkByTitle(String title) {
        for (int i = 0; i < allWorks.size(); i++) {
            if (allWorks.get(i).getTitle().equals(title)) {
                allWorks.remove(i);
                System.out.println("Work " + title + " removed.");
                return;
            }
        }
        System.out.println("Work not found!");
    }

    //help

    private int countWorksOfSinger(Singer s) {
        ArrayList<Work> uniq = new ArrayList<Work>();
        for (int i = 0; i < allRecordings.size(); i++) {
            Recording r = allRecordings.get(i);
            if (r.getPerformers().contains(s)) {
                if (uniq.contains(r.getWork()) == false) uniq.add(r.getWork());
            }
        }
        return uniq.size();
    }

    private String firstGenreOfComposer(Composer c) {
        for (int i = 0; i < allWorks.size(); i++) {
            if (allWorks.get(i).getComposers().contains(c)) {
                return allWorks.get(i).getGenre();
            }
        }
        return "";
    }

    private String firstTitleOfComposer(Composer c) {
        for (int i = 0; i < allWorks.size(); i++) {
            if (allWorks.get(i).getComposers().contains(c)) {
                return allWorks.get(i).getTitle();
            }
        }
        return "";
    }

    private String lastRecordingDate(Work w) {
        String best = "";
        for (int i = 0; i < allRecordings.size(); i++) {
            if (allRecordings.get(i).getWork() == w) {
                String d = allRecordings.get(i).getPerformanceDate();
                if (best.length() == 0 || dateKey(d).compareTo(dateKey(best)) > 0) {
                    best = d;
                }
            }
        }
        return best;
    }

    //1
    // sortBy: lastName / birthDate / gender / voice / workCount
    public void showSingers(String sortBy) {
        ArrayList<Singer> copy = new ArrayList<Singer>();
        for (int i = 0; i < allSingers.size(); i++) copy.add(allSingers.get(i));

        if (sortBy.equals("lastName")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getLastName().compareTo(copy.get(j).getLastName()) > 0) {
                        Singer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("birthDate")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (dateKey(copy.get(i).getBirthDate()).compareTo(dateKey(copy.get(j).getBirthDate())) > 0) {
                        Singer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("gender")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getGender().compareTo(copy.get(j).getGender()) > 0) {
                        Singer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("voice")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getVoice().compareTo(copy.get(j).getVoice()) > 0) {
                        Singer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("workCount")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (countWorksOfSinger(copy.get(i)) > countWorksOfSinger(copy.get(j))) {
                        Singer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        }

        System.out.println("\n--- Singers (sorted by " + sortBy + ") ---");
        for (int i = 0; i < copy.size(); i++) {
            Singer s = copy.get(i);
            s.print();
            System.out.println("    Works performed: " + countWorksOfSinger(s));
        }
    }

    //2
    // sortBy: lastName / birthDate / gender / genreOfWorks / workName
    public void showComposers(String sortBy) {
        ArrayList<Composer> copy = new ArrayList<Composer>();
        for (int i = 0; i < allComposers.size(); i++) copy.add(allComposers.get(i));

        if (sortBy.equals("lastName")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getLastName().compareTo(copy.get(j).getLastName()) > 0) {
                        Composer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("birthDate")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (dateKey(copy.get(i).getBirthDate()).compareTo(dateKey(copy.get(j).getBirthDate())) > 0) {
                        Composer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("gender")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getGender().compareTo(copy.get(j).getGender()) > 0) {
                        Composer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("genreOfWorks")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (firstGenreOfComposer(copy.get(i)).compareTo(firstGenreOfComposer(copy.get(j))) > 0) {
                        Composer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("workName")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (firstTitleOfComposer(copy.get(i)).compareTo(firstTitleOfComposer(copy.get(j))) > 0) {
                        Composer t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        }

        System.out.println("\n--- Composers (sorted by " + sortBy + ") ---");
        for (int i = 0; i < copy.size(); i++) {
            Composer c = copy.get(i);
            c.print();
            System.out.println("    First work: \"" + firstTitleOfComposer(c) + "\" (" + firstGenreOfComposer(c) + ")");
        }
    }

    //3
    // sortBy: title / creationDate / performanceDate
    public void showRecordingsByGenre(String genre, String sortBy, String filterType, String filterName) {
        ArrayList<Recording> copy = new ArrayList<Recording>();
        for (int i = 0; i < allRecordings.size(); i++) {
            Recording r = allRecordings.get(i);
            if (r.getWork().getGenre().equals(genre) == false) continue;

            boolean ok = false;
            if (filterType.equals("none")) {
                ok = true;
            } else if (filterType.equals("singer")) {
                for (int j = 0; j < r.getPerformers().size(); j++) {
                    if (r.getPerformers().get(j).getLastName().equals(filterName)) { ok = true; break; }
                }
            } else if (filterType.equals("poet")) {
                for (int j = 0; j < r.getWork().getPoets().size(); j++) {
                    if (r.getWork().getPoets().get(j).getLastName().equals(filterName)) { ok = true; break; }
                }
            } else if (filterType.equals("composer")) {
                for (int j = 0; j < r.getWork().getComposers().size(); j++) {
                    if (r.getWork().getComposers().get(j).getLastName().equals(filterName)) { ok = true; break; }
                }
            }
            if (ok) copy.add(r);
        }

        if (sortBy.equals("title")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getWork().getTitle().compareTo(copy.get(j).getWork().getTitle()) > 0) {
                        Recording t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("creationDate")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (dateKey(copy.get(i).getWork().getCreationDate()).compareTo(dateKey(copy.get(j).getWork().getCreationDate())) > 0) {
                        Recording t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("performanceDate")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (dateKey(copy.get(i).getPerformanceDate()).compareTo(dateKey(copy.get(j).getPerformanceDate())) > 0) {
                        Recording t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        }

        System.out.println("\n--- Recordings of genre \"" + genre + "\" (sorted by " + sortBy +
                ", filter: " + filterType + (filterType.equals("none") ? "" : " = " + filterName) + ") ---");
        for (int i = 0; i < copy.size(); i++) copy.get(i).print();
    }

    //4
    // type: popular / classical
    // sortBy: creationDate / genre
    public void showWorksByType(String type, String sortBy) {
        ArrayList<Work> copy = new ArrayList<Work>();
        for (int i = 0; i < allWorks.size(); i++) {
            if (type.equals("classical") && allWorks.get(i).isClassical()) copy.add(allWorks.get(i));
            else if (type.equals("popular") && allWorks.get(i).isClassical() == false) copy.add(allWorks.get(i));
        }

        if (sortBy.equals("creationDate")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (dateKey(copy.get(i).getCreationDate()).compareTo(dateKey(copy.get(j).getCreationDate())) > 0) {
                        Work t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        } else if (sortBy.equals("genre")) {
            for (int i = 0; i < copy.size() - 1; i++) {
                for (int j = i + 1; j < copy.size(); j++) {
                    if (copy.get(i).getGenre().compareTo(copy.get(j).getGenre()) > 0) {
                        Work t = copy.get(i); copy.set(i, copy.get(j)); copy.set(j, t);
                    }
                }
            }
        }

        System.out.println("\n--- " + type + " works (sorted by " + sortBy + ") ---");
        for (int i = 0; i < copy.size(); i++) copy.get(i).print();
    }
}
