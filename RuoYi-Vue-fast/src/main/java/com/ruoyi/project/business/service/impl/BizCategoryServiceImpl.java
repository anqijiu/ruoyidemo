package com.ruoyi.project.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.business.domain.BizCategory;
import com.ruoyi.project.business.mapper.BizCategoryMapper;
import com.ruoyi.project.business.service.IBizCategoryService;

/**
 * 商品分类Service业务层处理
 * 
 * @author wzq
 */
@Service
public class BizCategoryServiceImpl implements IBizCategoryService {
    @Autowired
    private BizCategoryMapper bizCategoryMapper;

    /**
     * 查询商品分类
     * 
     * @param categoryId 商品分类ID
     * @return 商品分类
     */
    @Override
    public BizCategory selectBizCategoryById(Long categoryId) {
        return bizCategoryMapper.selectBizCategoryById(categoryId);
    }

    /**
     * 查询商品分类列表
     * 
     * @param bizCategory 商品分类
     * @return 商品分类
     */
    @Override
    public List<BizCategory> selectBizCategoryList(BizCategory bizCategory) {
        return bizCategoryMapper.selectBizCategoryList(bizCategory);
    }

    /**
     * 新增商品分类
     * 
     * @param bizCategory 商品分类
     * @return 结果
     */
    @Override
    public int insertBizCategory(BizCategory bizCategory) {
        return bizCategoryMapper.insertBizCategory(bizCategory);
    }

    /**
     * 修改商品分类
     * 
     * @param bizCategory 商品分类
     * @return 结果
     */
    @Override
    public int updateBizCategory(BizCategory bizCategory) {
        return bizCategoryMapper.updateBizCategory(bizCategory);
    }

    /**
     * 批量删除商品分类
     * 
     * @param categoryIds 需要删除的商品分类ID
     * @return 结果
     */
    @Override
    public int deleteBizCategoryByIds(Long[] categoryIds) {
        return bizCategoryMapper.deleteBizCategoryByIds(categoryIds);
    }

    /**
     * 删除商品分类信息
     * 
     * @param categoryId 商品分类ID
     * @return 结果
     */
    @Override
    public int deleteBizCategoryById(Long categoryId) {
        return bizCategoryMapper.deleteBizCategoryById(categoryId);
    }

    /**
     * 校验分类名称是否唯一
     * 
     * @param bizCategory 分类信息
     * @return 结果
     */
    @Override
    public boolean checkCategoryNameUnique(BizCategory bizCategory) {
        Long categoryId = StringUtils.isNull(bizCategory.getCategoryId()) ? -1L : bizCategory.getCategoryId();
        BizCategory info = bizCategoryMapper.checkCategoryNameUnique(bizCategory.getCategoryName());
        if (StringUtils.isNotNull(info) && info.getCategoryId().longValue() != categoryId.longValue()) {
            return false;
        }
        return true;
    }
}
