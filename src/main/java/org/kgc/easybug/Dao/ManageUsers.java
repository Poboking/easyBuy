package org.kgc.easybug.Dao;

import org.kgc.easybug.Entity.easybuy_user;

public interface ManageUsers {

    public int updateUser(easybuy_user user);

    public int deleteUser(int id);
}
