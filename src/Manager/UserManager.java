package Manager;

import entities.user.User;

import java.util.List;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 4:08 pm
 */

public interface UserManager {

    public void addMember(User member);
    public void deleteMember(User member);
    public List<User> searchByUserName(String userName);
    public User searchByEmail(String email);
    public User searchByPhone(String phone);
    public User searchbyMemberId(String memberId);

}

