package com.ruoyi.project.business.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.project.business.domain.BizProduct;
import com.ruoyi.project.business.mapper.BizProductMapper;
import com.ruoyi.project.business.service.IBizProductService;

/**
 * 商品Service业务层处理
 * 
 * @author wzq
 */
@Service
public class BizProductServiceImpl implements IBizProductService {
    @Autowired
    private BizProductMapper bizProductMapper;

    /**
     * 查询商品
     * 
     * @param productId 商品ID
     * @return 商品
     */
    @Override
    public BizProduct selectBizProductById(Long productId) {
        return bizProductMapper.selectBizProductById(productId);
    }

    /**
     * 查询商品列表
     * 
     * @param bizProduct 商品
     * @return 商品
     */
    @Override
    public List<BizProduct> selectBizProductList(BizProduct bizProduct) {
        return bizProductMapper.selectBizProductList(bizProduct);
    }

    /**
     * 新增商品
     * 
     * @param bizProduct 商品
     * @return 结果
     */
    @Override
    public int insertBizProduct(BizProduct bizProduct) {
        return bizProductMapper.insertBizProduct(bizProduct);
    }

    /**
     * 修改商品
     * 
     * @param bizProduct 商品
     * @return 结果
     */
    @Override
    public int updateBizProduct(BizProduct bizProduct) {
        return bizProductMapper.updateBizProduct(bizProduct);
    }

    /**
     * 批量删除商品
     * 
     * @param productIds 需要删除的商品ID
     * @return 结果
     */
    @Override
    public int deleteBizProductByIds(Long[] productIds) {
        return bizProductMapper.deleteBizProductByIds(productIds);
    }

    /**
     * 删除商品信息
     * 
     * @param productId 商品ID
     * @return 结果
     */
    @Override
    public int deleteBizProductById(Long productId) {
        return bizProductMapper.deleteBizProductById(productId);
    }

    /**
     * 校验商品编码是否唯一
     * 
     * @param bizProduct 商品信息
     * @return 结果
     */
    @Override
    public boolean checkProductCodeUnique(BizProduct bizProduct) {
        Long productId = StringUtils.isNull(bizProduct.getProductId()) ? -1L : bizProduct.getProductId();
        BizProduct info = bizProductMapper.checkProductCodeUnique(bizProduct.getProductCode());
        if (StringUtils.isNotNull(info) && info.getProductId().longValue() != productId.longValue()) {
            return false;
        }
        return true;
    }
}
