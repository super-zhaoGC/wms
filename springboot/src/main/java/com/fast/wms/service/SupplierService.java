package com.fast.wms.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.wms.model.entity.Supplier;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author lenovo
 * @description 针对表【supplier(供应商)】的数据库操作Service
 * @createDate 2026-12-12 21:35:09
 */
public interface SupplierService {

    Page<Supplier> selectSupplierList(Page<Supplier> page, Supplier supplier);


    Supplier selectSupplierBySupplierId(Long supplierId);

    int insertSupplier(Supplier supplier);
}
