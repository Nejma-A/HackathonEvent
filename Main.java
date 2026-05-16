import java.util.ArrayList;
// Main class
public class Main {
    public static void main(String[] args) {

        ArrayList<Event> list = new ArrayList<>();

        list.add(new Hackathon("AI Hackathon", "2026-06-10"));
        list.add(new Hackathon("Web Hackathon", "2026-07-01"));

        for (Event e : list) {
            e.show();
        }
    }
}
