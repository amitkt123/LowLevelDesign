package entities.user;

import java.util.Random;

/**
 * Author: Amit Tiwari
 * Date: 01/01/26
 * Time: 3:15 pm
 */
public class Member extends User {

    private MembershipStatus membershipStatus = MembershipStatus.ACTIVE;
    private MemberType memberType= MemberType.STUDENT;

    public Member(String name, String email, String address, String phoneNumber, MembershipStatus membershipStatus, MemberType memberType) {
        super(name, email, address, phoneNumber);
        this.membershipStatus = membershipStatus;
        this.memberType = memberType;

    }
    public MembershipStatus getMembershipStatus() {
        return membershipStatus;
    }
    public void setMembershipStatus(MembershipStatus membershipStatus) {
        this.membershipStatus = membershipStatus;
    }


    public MemberType getMemberType() {
        return memberType;
    }

}
