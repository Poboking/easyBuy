package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuy_product_category {
    private int epc_id;
    private String epc_name;
    private int epc_parent_id;
}
