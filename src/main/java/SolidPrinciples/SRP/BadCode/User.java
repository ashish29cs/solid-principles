package SolidPrinciples.SRP.BadCode;

public class User {
    public String name;
    public String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Methods related to User properties
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // This method violates SRP as it handles saving user data to a database
    public void saveUserToDatabase() {
        System.out.println("Saving user " + this.name + " to the database.");
        // Imagine complex database interaction logic here
    }

    // This method violates SRP as it handles sending emails
    public void sendEmail(String message) {
        System.out.println("Sending email to " + this.email + ": " + message);
        // Imagine complex email sending logic here
    }
}