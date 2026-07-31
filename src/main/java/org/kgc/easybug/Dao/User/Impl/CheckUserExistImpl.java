package org.kgc.easybug.Dao.User.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.User.CheckUserExist;

public class CheckUserExistImpl extends BaseDao implements CheckUserExist {
    @Override
    public boolean checkUserExist(String username) {
        try{
            String sql = "select * from easybuy_user where eu_user_name=?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, username);
            rs = ps.executeQuery();
            //如果查找到则返回true，否则返回false
            if (rs.next()){
                return true;
            }else {
                return false;
            }
        }catch (Exception e){
            throw new RuntimeException(e);
        }

    }
}
