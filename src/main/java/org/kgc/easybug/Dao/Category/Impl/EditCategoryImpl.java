package org.kgc.easybug.Dao.Category.Impl;

import org.kgc.easybug.Dao.BaseDao;
import org.kgc.easybug.Dao.Category.EditCategory;

public class EditCategoryImpl extends BaseDao implements EditCategory {
    @Override
    public int updateCategory(int epc_parent_id, String epc_name) {
        try{
            String sql = "update easybuy_product_category set epc_parent_id=?, epc_name=? ";
            ps=conn.prepareStatement(sql);
            ps.setInt(1, epc_parent_id);
            ps.setString(2, epc_name);
            ps.executeUpdate();
            return 1;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public int addCategory(int epc_parent_id, String epc_name) {
        try{
            String sql="insert into easybuy_product_category (epc_parent_id, epc_name) values (?, ?)";
            ps=conn.prepareStatement(sql);
            ps.setInt(1, epc_parent_id);
            ps.setString(2, epc_name);
            ps.executeUpdate();
            return 1;
        }catch (Exception e){
            throw new RuntimeException(e);
        }
    }
}
