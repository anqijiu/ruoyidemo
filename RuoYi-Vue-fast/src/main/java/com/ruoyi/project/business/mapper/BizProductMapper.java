package com.ruoyi.project.business.mapper;

import java.util.List;
import com.ruoyi.project.business.domain.BizProduct;

/**
 * 商品Mapper接口
 * 
 * @author wzq
 */
public interface BizProductMapper {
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
     * 删除商品
     * 
     * @param productId 商品ID
     * @return 结果
     */
    public int deleteBizProductById(Long productId);

    /**
     * 批量删除商品
     * 
     * @param productIds 需要删除的数据ID
     * @return 结果
     */
    public int deleteBizProductByIds(Long[] productIds);

    /**
     * 校验商品编码是否唯一
     * 
     * @param productCode 商品编码
     * @return 结果
     */
    public BizProduct checkProductCodeUnique(String productCode);
}
