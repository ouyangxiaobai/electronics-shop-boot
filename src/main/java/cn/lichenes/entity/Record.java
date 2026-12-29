package cn.lichenes.entity;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;

//记录表
@Entity
@Table(name = "record")
public class Record {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "r_id")
    private Integer rId;
    @Column(name = "r_time")
    private Date rTime;
    @Column(name = "r_description")
    private String rDescription;
    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "u_id")
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getrId() {
        return rId;
    }

    public void setrId(Integer rId) {
        this.rId = rId;
    }

    public String getrTime() {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
        String str = sdf.format(rTime);
        return str;
    }

    public void setrTime(Date rTime) {
        this.rTime = rTime;
    }

    public String getrDescription() {
        return rDescription;
    }

    public void setrDescription(String rDescription) {
        this.rDescription = rDescription;
    }

}
