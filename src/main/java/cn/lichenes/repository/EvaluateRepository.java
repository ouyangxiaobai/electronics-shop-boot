package cn.lichenes.repository;

import cn.lichenes.entity.Evaluate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;

public interface EvaluateRepository extends JpaRepository<Evaluate,Integer>,JpaSpecificationExecutor<Evaluate>{

    List<Evaluate> findByIndent_Phone_pId(Integer id);
}
