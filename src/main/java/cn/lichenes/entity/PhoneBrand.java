package cn.lichenes.entity;

import javax.persistence.*;

//电子产品类型表
@Entity
@Table(name = "phone_brand")
public class PhoneBrand {

    @Id
    @Column(name = "pb_id")
    private Integer pbId;
    @Column(name = "pb_name")
    private String pbName;
    @Transient
    private Integer residue;
    @Transient
    private Integer sales;
    @Transient
    private String money;

    public Integer getResidue() {
        return residue;
    }

    public void setResidue(Integer residue) {
        this.residue = residue;
    }

    public Integer getSales() {
        return sales;
    }

    public void setSales(Integer sales) {
        this.sales = sales;
    }

    public String getMoney() {
        return money;
    }

    public void setMoney(String money) {
        this.money = money;
    }

    public Integer getPbId() {
        return pbId;
    }

    public void setPbId(Integer pbId) {
        this.pbId = pbId;
    }

    public String getPbName() {
        return pbName;
    }

    public void setPbName(String pbName) {
        this.pbName = pbName;
    }
}
