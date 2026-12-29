package cn.lichenes.repository;

import cn.lichenes.entity.PhonePicture;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface PictureRepository extends JpaRepository<PhonePicture,String>,JpaSpecificationExecutor<PhonePicture>{
}
