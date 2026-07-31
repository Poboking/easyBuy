package org.kgc.easybug.Dao.User;
//检查用户是否存在
public interface CheckUser {
    boolean checkUserExist(String username); // 检查用户是否存在

    boolean checkUserLogin(String username, String password); // 检查用户登录

    int judgeUserOrRoot(String username); // 判断是用户或管理员
}
