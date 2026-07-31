package org.kgc.easybug.Dao.User;

import org.kgc.easybug.Entity.easybuyUser;

public interface User {

    int registerUser(easybuyUser user);
    int login(easybuyUser user);
}
