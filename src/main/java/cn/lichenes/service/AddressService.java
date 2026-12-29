package cn.lichenes.service;

import cn.lichenes.entity.Address;
import cn.lichenes.entity.User;

import java.util.List;

public interface AddressService {
    //用户查看地址
    List<Address> findAll(User user);
    //用户添加地址
    boolean add(Address address);
    //用户删除地址
    boolean delete(Integer id);
}
