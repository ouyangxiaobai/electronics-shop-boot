package cn.lichenes.entity;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;

//订单表
@Entity
@Table(name = "indent")
public class Indent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "o_id")
    private Integer oId;
    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "u_id")
    private User user;
    @ManyToOne(targetEntity = Phone.class)
    @JoinColumn(name = "p_id")
    private Phone phone;
    @Column(name = "o_time")
    private Date oTime;
    @Column(name = "o_status")
    private Integer oStatus;
    @ManyToOne(targetEntity = Address.class)
    @JoinColumn(name = "a_id")
    private Address address;
    @Column(name = "o_finish_time")
    private Date oFinshTime;

    public Integer getoId() {
        return oId;
    }

    public void setoId(Integer oId) {
        this.oId = oId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }

    public String getoTime() {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
        String str = sdf.format(oTime);
        return str;
    }

    public void setoTime(Date oTime) {
        this.oTime = oTime;
    }

    public Integer getoStatus() {
        return oStatus;
    }

    public void setoStatus(Integer oStatus) {
        this.oStatus = oStatus;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getoFinshTime() {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
        String str = sdf.format(oFinshTime);
        return str;
    }

    public void setoFinshTime(Date oFinshTime) {
        this.oFinshTime = oFinshTime;
    }
}
