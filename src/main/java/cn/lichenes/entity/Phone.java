package cn.lichenes.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

//手机表
@Entity
@Table(name = "phone")
public class Phone {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "p_id")
    private Integer pId;
    @Column(name = "p_uuid")
    private String pUuid;
    @Column(name = "p_name")
    private String pName;
    @Column(name = "p_description")
    private String pDescription;
    @Column(name = "p_price")
    private double pPrice;
    @Column(name = "p_residue")
    private Integer pResidue;
    @Column(name = "p_sales")
    private Integer pSales;
    @Column(name = "p_status")
    private Integer pStatus;
    @ManyToOne(targetEntity = PhoneBrand.class,cascade= CascadeType.PERSIST )
    @JoinColumn(name = "p_brand")
    private PhoneBrand phoneBrand;
    @OneToMany(targetEntity = PhonePicture.class)
    @JoinColumn(name = "p_id")
    private List<PhonePicture> phonePictures = new ArrayList<>();

    public List<PhonePicture> getPhonePictures() {
        return phonePictures;
    }

    public void setPhonePictures(List<PhonePicture> phonePictures) {
        this.phonePictures = phonePictures;
    }

    public PhoneBrand getPhoneBrand() {
        return phoneBrand;
    }

    public void setPhoneBrand(PhoneBrand phoneBrand) {
        this.phoneBrand = phoneBrand;
    }

    public Integer getpId() {
        return pId;
    }

    public void setpId(Integer pId) {
        this.pId = pId;
    }

    public String getpUuid() {
        return pUuid;
    }

    public void setpUuid(String pUuid) {
        this.pUuid = pUuid;
    }

    public String getpName() {
        return pName;
    }

    public void setpName(String pName) {
        this.pName = pName;
    }

    public String getpDescription() {
        return pDescription;
    }

    public void setpDescription(String pDescription) {
        this.pDescription = pDescription;
    }

    public double getpPrice() {
        return pPrice;
    }

    public void setpPrice(double pPrice) {
        this.pPrice = pPrice;
    }

    public Integer getpResidue() {
        return pResidue;
    }

    public void setpResidue(Integer pResidue) {
        this.pResidue = pResidue;
    }

    public Integer getpSales() {
        return pSales;
    }

    public void setpSales(Integer pSales) {
        this.pSales = pSales;
    }

    public Integer getpStatus() {
        return pStatus;
    }

    public void setpStatus(Integer pStatus) {
        this.pStatus = pStatus;
    }
}
