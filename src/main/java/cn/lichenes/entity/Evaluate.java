package cn.lichenes.entity;

import javax.persistence.*;
import java.text.SimpleDateFormat;
import java.util.Date;

//评价表
@Entity
@Table(name = "evaluate")
public class Evaluate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "e_id")
    private Integer eId;
    @Column(name = "e_time")
    private Date eTime;
    @Column(name = "e_content")
    private String eContent;
    @OneToOne(targetEntity = Indent.class)
    @JoinColumn(name = "o_id")
    private Indent indent;

    public Integer geteId() {
        return eId;
    }

    public void seteId(Integer eId) {
        this.eId = eId;
    }

    public String geteTime() {
        SimpleDateFormat sdf =new SimpleDateFormat("yyyy-MM-dd HH:mm:ss" );
        String str = sdf.format(eTime);
        return str;
    }

    public void seteTime(Date eTime) {
        this.eTime = eTime;
    }

    public String geteContent() {
        return eContent;
    }

    public void seteContent(String eContent) {
        this.eContent = eContent;
    }

    public Indent getIndent() {
        return indent;
    }

    public void setIndent(Indent indent) {
        this.indent = indent;
    }
}
