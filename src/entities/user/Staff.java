package entities.user;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 3:15 pm
 */

public class Staff extends User {
    private StaffRole role = StaffRole.LIBRARIAN;

    public Staff(String name, String email, String address,  StaffRole role, String phoneNumber) {
        super(name, email, address, phoneNumber);
        this.role = role;
    }
    public StaffRole getRole() {
        return role;
    }
    public void setRole(StaffRole role) {
        this.role = role;
    }
    public boolean canDelete() {
        return role == StaffRole.LIBRARIAN ||role == StaffRole.SUPERADMIN;
    }
}
