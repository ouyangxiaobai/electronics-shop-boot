package cn.lichenes.entity;

import javax.persistence.*;

//手机图片表
@Entity
@Table(name = "phone_picture")
public class PhonePicture {

    @Id
    @Column(name = "pic_name")
    private String picName;
    @Column(name = "pic_address")
    private String picAddress;

    public String getPicName() {
        return picName;
    }

    public void setPicName(String picName) {
        this.picName = picName;
    }

    public String getPicAddress() {
        return picAddress;
    }

    public void setPicAddress(String picAddress) {
        this.picAddress = picAddress;
    }
}
