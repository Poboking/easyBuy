package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuy_user {
    private String eu_user_id;
    private String eu_user_name;
    private String eu_password;
    private char eu_sex;
    private Date eu_birthday_code;
    private String eu_email;
    private String eu_mobile;
    private String eu_address;
    private int eu_status;
    private Date eu_create_time;
}
