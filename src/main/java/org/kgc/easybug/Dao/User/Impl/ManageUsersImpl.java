package org.kgc.easybug.Dao.User.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.User.ManageUsers;
import org.kgc.easybug.Entity.easybuyUser;

public class ManageUsersImpl extends BaseDao implements ManageUsers {
    @Override
    public int updateUser(easybuyUser user) {
        try{
            String sql = "update easybuy_user set eu_user_id=?";
            ps=conn.prepareStatement(sql);
            ps.setString(1, user.getEu_user_id());
            ps.executeUpdate();
            return 1;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public int deleteUser(int id) {
        try{
            String sql = "delete from easybuy_user where easybuy_user.eu_user_id = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, String.valueOf(id));
            ps.executeUpdate();
            return 1;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
