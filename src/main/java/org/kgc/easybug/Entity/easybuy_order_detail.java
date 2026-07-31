package org.kgc.easybug.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class easybuy_order_detail {
    private int eod_id;
    private int eo_id;
    private int ep_id;
    private int eod_quantity;
    private BigDecimal eod_cost;
}
