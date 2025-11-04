package Models;

public class Customer {
    private int id;
    private String firstName;
    private String middleName;
    private String lastName;
    private String address;
    private String cardNumber;
    private float cardBalance;

    public Customer(int id, String firstName, String middleName, String lastName, String address, String cardNumber, float cardBalance) {
        this.id = id;
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.address = address;
        this.cardNumber = cardNumber;
        this.cardBalance = cardBalance;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFirstName()  { return firstName; }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public void setCardNumber(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    public float getCardBalance() {
        return cardBalance;
    }

    public void setCardBalance(float cardBalance) {
        this.cardBalance = cardBalance;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + ", Ім'я: " + firstName
                + ", Прізвище: " + lastName
                + ", По батькові: " + middleName
                + ", Адреса: " + address
                + ", Номер картки: " + cardNumber
                + ", Баланс: " + cardBalance;
    }
}
