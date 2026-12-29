package cn.lichenes.repository;

import cn.lichenes.entity.Record;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface RecordRepository extends JpaRepository<Record,Integer> , JpaSpecificationExecutor<Record>{

}
