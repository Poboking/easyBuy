package org.kgc.easybug.Dao;

import org.kgc.easybug.Entity.easybuy_user;

public interface User {

    int registerUser(easybuy_user user);
    int login(easybuy_user user);
}
