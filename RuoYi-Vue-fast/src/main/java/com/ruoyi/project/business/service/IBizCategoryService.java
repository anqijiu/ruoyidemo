package com.ruoyi.project.business.service;

import java.util.List;
import com.ruoyi.project.business.domain.BizCategory;

/**
 * 商品分类Service接口
 * 
 * @author wzq
 */
public interface IBizCategoryService {
    /**
     * 查询商品分类
     * 
     * @param categoryId 商品分类ID
     * @return 商品分类
     */
    public BizCategory selectBizCategoryById(Long categoryId);

    /**
     * 查询商品分类列表
     * 
     * @param bizCategory 商品分类
     * @return 商品分类集合
     */
    public List<BizCategory> selectBizCategoryList(BizCategory bizCategory);

    /**
     * 新增商品分类
     * 
     * @param bizCategory 商品分类
     * @return 结果
     */
    public int insertBizCategory(BizCategory bizCategory);

    /**
     * 修改商品分类
     * 
     * @param bizCategory 商品分类
     * @return 结果
     */
    public int updateBizCategory(BizCategory bizCategory);

    /**
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的商品分类ID
     * @return 结果
     */
    public int deleteBizCategoryByIds(Long[] categoryIds);

    /**
     * 删除商品分类信息
     * 
     * @param categoryId 商品分类ID
     * @return 结果
     */
    public int deleteBizCategoryById(Long categoryId);

    /**
     * 校验分类名称是否唯一
     * 
     * @param bizCategory 分类信息
     * @return 结果
     */
    public boolean checkCategoryNameUnique(BizCategory bizCategory);
}
