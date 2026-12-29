package cn.lichenes.service;


import cn.lichenes.entity.Record;
import org.springframework.data.domain.Page;

import java.util.Date;

public interface RecordService {

    //添加日志
    void insert(Record record);
    //查看所有操作记录
    Page<Record> findAll(Integer page, Date beginTime, Date endTime);
}
