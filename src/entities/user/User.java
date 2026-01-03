package entities.user;

import java.util.UUID;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 2:49 pm
 */

public class User {
    private String name;
    private String email;
    private String address;
    private String phoneNumber;
    private UUID userId;

    public User(String name, String email, String address, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.userId = UUID.randomUUID();
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getAddress() {
        return address;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public UUID getUserId() {
        return userId;
    }

}
