package cn.lichenes.entity;

import javax.persistence.*;

//地址表
@Entity
@Table(name = "address")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "a_id")
    private Integer aId;
    @Column(name = "u_name")
    private String uName;
    @Column(name = "u_phone")
    private String uPhone;
    @Column(name = "u_address_province")
    private String uAddressProvince;
    @Column(name = "u_address_detail")
    private String uAddressDetail;
    @ManyToOne(targetEntity = User.class)
    @JoinColumn(name = "u_id")
    private User user;

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Integer getaId() {
        return aId;
    }

    public void setaId(Integer aId) {
        this.aId = aId;
    }

    public String getuName() {
        return uName;
    }

    public void setuName(String uName) {
        this.uName = uName;
    }

    public String getuPhone() {
        return uPhone;
    }

    public void setuPhone(String uPhone) {
        this.uPhone = uPhone;
    }

    public String getuAddressProvince() {
        return uAddressProvince;
    }

    public void setuAddressProvince(String uAddressProvince) {
        this.uAddressProvince = uAddressProvince;
    }

    public String getuAddressDetail() {
        return uAddressDetail;
    }

    public void setuAddressDetail(String uAddressDetail) {
        this.uAddressDetail = uAddressDetail;
    }
}
