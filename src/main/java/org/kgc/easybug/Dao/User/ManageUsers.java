package org.kgc.easybug.Dao.User;

import org.kgc.easybug.Entity.easybuyUser;

public interface ManageUsers {

    public int updateUser(easybuyUser user);

    public int deleteUser(int id);
}
