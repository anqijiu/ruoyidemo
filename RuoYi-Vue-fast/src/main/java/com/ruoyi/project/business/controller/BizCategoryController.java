package com.ruoyi.project.business.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.framework.aspectj.lang.annotation.Log;
import com.ruoyi.framework.aspectj.lang.enums.BusinessType;
import com.ruoyi.framework.web.controller.BaseController;
import com.ruoyi.framework.web.domain.AjaxResult;
import com.ruoyi.project.business.domain.BizCategory;
import com.ruoyi.project.business.service.IBizCategoryService;

/**
 * 商品分类Controller
 * 
 * @author wzq
 */
@RestController
@RequestMapping("/business/category")
public class BizCategoryController extends BaseController {
    @Autowired
    private IBizCategoryService bizCategoryService;

    /**
     * 查询商品分类列表
     */
    @PreAuthorize("@ss.hasPermi('business:category:list')")
    @GetMapping("/list")
    public AjaxResult list(BizCategory bizCategory) {
        List<BizCategory> list = bizCategoryService.selectBizCategoryList(bizCategory);
        return success(list);
    }

    /**
     * 获取商品分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('business:category:query')")
    @GetMapping(value = "/{categoryId}")
    public AjaxResult getInfo(@PathVariable("categoryId") Long categoryId) {
        return success(bizCategoryService.selectBizCategoryById(categoryId));
    }

    /**
     * 新增商品分类
     */
    @PreAuthorize("@ss.hasPermi('business:category:add')")
    @Log(title = "商品分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BizCategory bizCategory) {
        if (!bizCategoryService.checkCategoryNameUnique(bizCategory)) {
            return error("新增分类'" + bizCategory.getCategoryName() + "'失败，分类名称已存在");
        }
        bizCategory.setCreateBy(getUsername());
        return toAjax(bizCategoryService.insertBizCategory(bizCategory));
    }

    /**
     * 修改商品分类
     */
    @PreAuthorize("@ss.hasPermi('business:category:edit')")
    @Log(title = "商品分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody BizCategory bizCategory) {
        if (!bizCategoryService.checkCategoryNameUnique(bizCategory)) {
            return error("修改分类'" + bizCategory.getCategoryName() + "'失败，分类名称已存在");
        }
        bizCategory.setUpdateBy(getUsername());
        return toAjax(bizCategoryService.updateBizCategory(bizCategory));
    }

    /**
     * 删除商品分类
     */
    @PreAuthorize("@ss.hasPermi('business:category:remove')")
    @Log(title = "商品分类", businessType = BusinessType.DELETE)
    @DeleteMapping("/{categoryIds}")
    public AjaxResult remove(@PathVariable Long[] categoryIds) {
        return toAjax(bizCategoryService.deleteBizCategoryByIds(categoryIds));
    }
}
