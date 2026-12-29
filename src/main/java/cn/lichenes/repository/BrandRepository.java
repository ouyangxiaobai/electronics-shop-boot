package cn.lichenes.repository;

import cn.lichenes.entity.PhoneBrand;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface BrandRepository extends JpaRepository<PhoneBrand,Integer>,JpaSpecificationExecutor<PhoneBrand>{

    PhoneBrand findByPbName(String name);

}
