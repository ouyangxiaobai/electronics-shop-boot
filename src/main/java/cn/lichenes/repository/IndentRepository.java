package cn.lichenes.repository;

import cn.lichenes.entity.Indent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IndentRepository extends JpaRepository<Indent,Integer>,JpaSpecificationExecutor<Indent>{

}
