package cn.lichenes.entity;

import javax.persistence.*;

//收藏表
@Entity
@Table(name = "collect")
public class Collect {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "c_id")
    private Integer cId;
    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "u_id")
    private User user;
    @ManyToOne(targetEntity = Phone.class)
    @JoinColumn(name = "p_id")
    private Phone phone;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getcId() {
        return cId;
    }

    public void setcId(Integer cId) {
        this.cId = cId;
    }

    public Phone getPhone() {
        return phone;
    }

    public void setPhone(Phone phone) {
        this.phone = phone;
    }
}
