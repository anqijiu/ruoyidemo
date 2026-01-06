package com.ruoyi.project.business.mapper;

import java.util.List;
import com.ruoyi.project.business.domain.BizCategory;

/**
 * 商品分类Mapper接口
 * 
 * @author wzq
 */
public interface BizCategoryMapper {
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
     * 删除商品分类
     * 
     * @param categoryId 商品分类ID
     * @return 结果
     */
    public int deleteBizCategoryById(Long categoryId);

    /**
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteBizCategoryByIds(Long[] categoryIds);

    /**
     * 校验分类名称是否唯一
     * 
     * @param categoryName 分类名称
     * @return 结果
     */
    public BizCategory checkCategoryNameUnique(String categoryName);
}
