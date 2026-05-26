package models;

public class Account {
    private int id;
    private String name;
    private String number;
    private double balance;

    public Account(int id, String name, String number, double balance) {
        this.id = id;
        this.name = name;
        this.number = number;
        this.balance = balance;
    }
    public Account(String name, String number, double balance) {
        this.name = name;
        this.number = number;
        this.balance = balance;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getNumber() {
        return number;
    }
    public void setNumber(String number) {
        this.number = number;
    }
    public double getBalance() {
        return balance;
    }
    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "{" +
                "\"id\": " + id +
                ", \"name\": '" + name + '\'' +
                ", \"number\": '" + number + '\'' +
                ", \"balance\": " + balance +
                '}';
    }
}
