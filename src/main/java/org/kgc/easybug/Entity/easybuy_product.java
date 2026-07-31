package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuy_product {
    private int ep_id;
    private String ep_name;
    private String ep_description;
    private BigDecimal ep_price;
    private int ep_stock;
    private int epc_id;
    private int epc_child_id;
    private String ep_file_name;
}
