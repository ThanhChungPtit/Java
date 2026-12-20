import java.util.*;

public class OOP005 {
    static class Note {
        int id;
        String content;
        String date; // raw: MMMDDYY

        public Note(int id, String content, String date) {
            this.id = id;
            this.content = content;
            this.date = date;
        }

        // Format MMMDDYY -> DD MMM YY
        public String formattedDate() {
            String mmm = date.substring(0, 3);
            String dd = date.substring(3, 5);
            String yy = date.substring(5, 7);
            return dd + " " + mmm + " " + yy;
        }
    }

    static class Account {
        String id;
        String name;
        List<Note> notes = new ArrayList<>();
        int noteCounter = 1;

        public Account(String id, String name) {
            this.id = id;
            this.name = name;
        }

        public void addNote(String date, String content) {
            notes.add(new Note(noteCounter++, content, date));
        }

        public void receiveNote(Note note) {
            notes.add(new Note(noteCounter++, note.content, note.date));
        }

        public Note getNoteById(int noteId) {
            for (Note n : notes) {
                if (n.id == noteId) return n;
            }
            return null;
        }
    }

    static boolean isValidDate(String date) {
        if (date.length() != 7) return false;
        String[] months = {"Jan","Feb","Mar","Apr","May","Jun",
                           "Jul","Aug","Sep","Oct","Nov","Dec"};
        String mmm = date.substring(0, 3);
        boolean validMonth = false;
        for (String m : months) if (m.equals(mmm)) { validMonth = true; break; }
        if (!validMonth) return false;
        try {
            int dd = Integer.parseInt(date.substring(3, 5));
            Integer.parseInt(date.substring(5, 7));
            if (dd < 1 || dd > 31) return false;
        } catch (NumberFormatException e) {
            return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean invalid = false;

        int n = Integer.parseInt(sc.nextLine().trim());
        Map<String, Account> accounts = new LinkedHashMap<>();

        for (int i = 0; i < n; i++) {
            String name = sc.nextLine().trim();
            String id = String.format("%03d", i + 1);
            accounts.put(id, new Account(id, name));
        }

        List<String> lines = new ArrayList<>();
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (!line.trim().isEmpty()) lines.add(line);
        }

        for (String line : lines) {
            String[] parts = line.trim().split(" ", 4);
            if (parts.length < 3) { invalid = true; break; }

            String accId = parts[0];
            String action = parts[1];

            if (!accounts.containsKey(accId)) { invalid = true; break; }
            Account acc = accounts.get(accId);

            if (action.equals("Add")) {
                if (parts.length < 4) { invalid = true; break; }
                String date = parts[2];
                String content = parts[3];
                if (!isValidDate(date)) { invalid = true; break; }
                acc.addNote(date, content);

            } else if (action.equals("Share")) {
                if (parts.length < 4) { invalid = true; break; }
                String targetId = parts[2];
                int noteId;
                try {
                    noteId = Integer.parseInt(parts[3].trim());
                } catch (NumberFormatException e) { invalid = true; break; }

                if (!accounts.containsKey(targetId)) { invalid = true; break; }
                Account target = accounts.get(targetId);
                Note note = acc.getNoteById(noteId);
                if (note == null) { invalid = true; break; }
                target.receiveNote(note);

            } else {
                invalid = true; break;
            }
        }

        if (invalid) {
            System.out.println("invalid input");
            return;
        }

        for (Account acc : accounts.values()) {
            System.out.println("Account: " + acc.name);
            for (Note note : acc.notes) {
                System.out.println(note.formattedDate() + " | " + note.content);
            }
        }
    }
}