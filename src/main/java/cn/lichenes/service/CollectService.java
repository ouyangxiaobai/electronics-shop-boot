package cn.lichenes.service;

import cn.lichenes.entity.Collect;
import cn.lichenes.entity.User;
import org.springframework.data.domain.Page;

public interface CollectService {
    //用户添加收藏夹
    boolean add(User user, Integer pid);
    //查看收藏夹
    Page<Collect> findAll(User user, Integer page);
    //删除收藏商品
    boolean delete(Integer id);
}
