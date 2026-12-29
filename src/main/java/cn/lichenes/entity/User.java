package cn.lichenes.entity;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

//用户
@Entity
@Table(name = "user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "u_id")
    private Integer uId;
    @Column(name = "u_name")
    private String uName;
    @Column(name = "u_account")
    private String uAccount;
    @Column(name = "u_password")
    private String uPassword;
    @Column(name = "u_phone")
    private String uPhone;
    @Column(name = "u_email")
    private String uEmail;
    @Column(name = "u_time")
    private Date uTime;
    @ManyToOne(targetEntity = UserStatus.class)
    @JoinColumn(name = "u_status",referencedColumnName = "id")
    private UserStatus userStatus;

    public String getuAccount() {
        return uAccount;
    }

    public void setuAccount(String uAccount) {
        this.uAccount = uAccount;
    }

    public UserStatus getUserStatus() {
        return userStatus;
    }

    public void setUserStatus(UserStatus userStatus) {
        this.userStatus = userStatus;
    }

    public Integer getuId() {
        return uId;
    }

    public void setuId(Integer uId) {
        this.uId = uId;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getuPassword() {
        return uPassword;
    }

    public void setuPassword(String uPassword) {
        this.uPassword = uPassword;
    }

    public String getuPhone() {
        return uPhone;
    }

    public void setuPhone(String uPhone) {
        this.uPhone = uPhone;
    }

    public String getuEmail() {
        return uEmail;
    }

    public void setuEmail(String uEmail) {
        this.uEmail = uEmail;
    }

    public String getuTime() {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
        String str = sdf.format(uTime);
        return str;
    }

    public void setuTime(Date uTime) {
        this.uTime = uTime;
    }

}
