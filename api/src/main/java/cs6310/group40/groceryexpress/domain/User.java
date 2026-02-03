package cs6310.group40.groceryexpress.domain;

public abstract class User {

    protected String account;
    protected String firstName;
    protected String lastName;
    protected String phone;

    public User(String account, String firstName, String lastName, String phone) {
        this.account = account;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    public String getFullName(){
        return firstName + "_" + lastName;
    }

    @Override
    public String toString() {
        return "name:" + getFullName() +
                ",phone:" + phone;
    }
}
