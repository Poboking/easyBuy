package org.kgc.easybug.Dao.Category;

public interface EditCategory {
    /**
     * 检查分类是否存在
     * @param epc_name 分类名称
     * @return 分类编号
     */
    boolean checkCategoryExists(String epc_name);


    /**
     * 添加分类
     * @param epc_parent_id 父分类
     * @param epc_name 分类名称
     * @return 影响行数
     */
    int addCategory(int epc_parent_id, String epc_name);
    /**
     * 删除分类
     * @param epc_id 分类编号
     * @return 影响行数
     */
    int deleteCategory(int epc_id);
}
