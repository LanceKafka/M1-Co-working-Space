public class Member {
    private int memberId;
    private String name;
    private int age;
    private double bal;
    private String pin; // Added to handle the PIN from your UI

    public Member(int memberId, String name, int age, String pin) {
        this.memberId = memberId;
        this.name = name;
        this.age = age;
        this.pin = pin;
        this.bal = 0.0;
    }

    // Getters
    public int getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getPin() { return pin; }
    public double getBalance() { return bal; }
}