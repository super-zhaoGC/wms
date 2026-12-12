package com.fast.wms.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fast.system.utils.SecurityUtils;
import com.fast.wms.model.entity.Supplier;
import com.fast.wms.service.SupplierService;
import com.fast.wms.mapper.SupplierMapper;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @author lenovo
 * @description 针对表【supplier(供应商)】的数据库操作Service实现
 * @createDate 2026-12-12 21:35:09
 */
@Service
public class SupplierServiceImpl extends ServiceImpl<SupplierMapper, Supplier> implements SupplierService {
    @Resource
    private SupplierMapper supplierMapper;

    /**
     * 分页查询供应商列表
     *
     * @param page     分页参数
     * @param supplier 查询参数
     * @return 分页结果
     */
    @Override
    public Page<Supplier> selectSupplierList(Page<Supplier> page, Supplier supplier) {
        return supplierMapper.selectSupplierList(page, supplier);
    }

    @Override
    public Supplier selectSupplierBySupplierId(Long supplierId) {
        return supplierMapper.selectById(supplierId);
    }

    @Override
    public int insertSupplier(Supplier supplier) {
        QueryWrapper<Supplier> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("supplier_code", supplier.getSupplierCode());
        Supplier exist = supplierMapper.selectOne(queryWrapper);
        if (exist != null) {
            throw new RuntimeException("供应商编码" + supplier.getSupplierCode() + "已存在");
        }
        supplier.setCreateBy(SecurityUtils.getLoginUser().getUsername());
        return supplierMapper.insert(supplier);
    }


}




