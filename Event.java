 class Event {
    private String name, date;

    public Event(String name, String date) {
        this.name = name;
        this.date = date;
    }

    public String getName() { return name; }
    public String getDate() { return date; }

    public void show() {
        System.out.println(name + " on " + date);
    }
}
