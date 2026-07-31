package org.kgc.easybug.Dao.Category;

public interface EditCategory {
    /**
     * 修改分类
     * @param epc_parent_id 父分类
     * @param epc_name 分类名称
     * @return 影响行数
     */
    int updateCategory(int epc_parent_id, String epc_name);
    /**
     * 添加分类
     * @param epc_parent_id 父分类
     * @param epc_name 分类名称
     * @return 影响行数
     */
    int addCategory(int epc_parent_id, String epc_name);
}
