package cn.lichenes.repository;


import cn.lichenes.entity.Collect;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CollectRepository extends JpaRepository<Collect,Integer>,JpaSpecificationExecutor<Collect> {
}
