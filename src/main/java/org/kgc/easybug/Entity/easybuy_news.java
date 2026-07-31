package org.kgc.easybug.Entity;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuy_news {
    private int en_id;
    private String en_title;
    private String en_content;
    private Date en_create_time;
}
