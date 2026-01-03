package Manager.impl;

import Manager.UserManager;
import entities.user.User;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 4:30 pm
 */

public class UserManagerImpl implements UserManager {
    private List<User> users = new ArrayList<User>();
    public UserManagerImpl(List<User> users) {
        this.users = users;
    }
    public UserManagerImpl() {

    }


    @Override
    public void addMember(User member) {
        users.add(member);
    }

    @Override
    public void deleteMember(User member) {
        users.remove(member);

    }

    @Override
    public List<User> searchByUserName(String userName) {
      return  users.stream().filter(u->u.getName().equals(userName)).collect(Collectors.toList());
    }

    @Override
    public User searchByEmail(String email) {
       return  users.stream().filter(u->u.getEmail().equals(email)).toList().get(0);
    }

    @Override
    public User searchByPhone(String phone) {
        return users.stream()
                .filter(u -> u.getPhoneNumber().equals(phone))
                .findFirst() // Returns Optional<User>
                .orElseThrow(() -> new RuntimeException("User not found")); // Returns null if no user is found
    }

    @Override
    public User searchbyMemberId(String memberId) {
        return users.stream().filter(u->u.getUserId().equals(UUID.fromString(memberId))).toList().get(0);
    }
}
