class Hackathon extends Event {

    public Hackathon(String name, String date) {
        super(name, date);
    }

    @Override
    public void show() {
        System.out.println("Hackathon: " + getName() + " | Date: " + getDate());
    }
}