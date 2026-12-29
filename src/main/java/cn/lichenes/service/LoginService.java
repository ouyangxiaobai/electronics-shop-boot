package cn.lichenes.service;

import cn.lichenes.entity.User;

public interface LoginService {
    //管理员登录
    User checkAdmin(String account, String password);
    //用户手机登录
    User checkPhone(String phone);
    //用户邮箱登录
    User checkEmail(String name, String pwd);
    //用户账号登录
    User checkUser(String name, String pwd);
}
