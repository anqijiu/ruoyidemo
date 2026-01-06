package com.ruoyi.project.business.service;

import java.util.List;
import com.ruoyi.project.business.domain.BizProduct;

/**
 * 商品Service接口
 * 
 * @author wzq
 */
public interface IBizProductService {
    /**
     * 查询商品
     * 
     * @param productId 商品ID
     * @return 商品
     */
    public BizProduct selectBizProductById(Long productId);

    /**
     * 查询商品列表
     * 
     * @param bizProduct 商品
     * @return 商品集合
     */
    public List<BizProduct> selectBizProductList(BizProduct bizProduct);

    /**
     * 新增商品
     * 
     * @param bizProduct 商品
     * @return 结果
     */
    public int insertBizProduct(BizProduct bizProduct);

    /**
     * 修改商品
     * 
     * @param bizProduct 商品
     * @return 结果
     */
    public int updateBizProduct(BizProduct bizProduct);

    /**
     * 批量删除商品
     * 
     * @param productIds 需要删除的商品ID
     * @return 结果
     */
    public int deleteBizProductByIds(Long[] productIds);

    /**
     * 删除商品信息
     * 
     * @param productId 商品ID
     * @return 结果
     */
    public int deleteBizProductById(Long productId);

    /**
     * 校验商品编码是否唯一
     * 
     * @param bizProduct 商品信息
     * @return 结果
     */
    public boolean checkProductCodeUnique(BizProduct bizProduct);
}
