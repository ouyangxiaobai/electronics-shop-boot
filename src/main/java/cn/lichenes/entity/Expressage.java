package cn.lichenes.entity;

import javax.persistence.*;

//快递表
@Entity
@Table(name = "expressage")
public class Expressage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "e_id")
    private Integer eId;
    @Column(name = "e_name")
    private String eName;

    public Integer geteId() {
        return eId;
    }

    public void seteId(Integer eId) {
        this.eId = eId;
    }

    public String geteName() {
        return eName;
    }

    public void seteName(String eName) {
        this.eName = eName;
    }
}
