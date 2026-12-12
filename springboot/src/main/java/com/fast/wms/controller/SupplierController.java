package com.fast.wms.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.system.controller.BaseController;
import com.fast.system.domain.AjaxResult;
import com.fast.system.domain.TableDataInfo;
import com.fast.wms.model.entity.Supplier;
import com.fast.wms.service.SupplierService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/wms/supplier")
public class SupplierController extends BaseController {
    @Resource
    private SupplierService supplierService;

    @GetMapping("/selectSupplierList")
    public TableDataInfo selectSupplierList(Supplier supplier) {
        Page<Supplier> page = startPage();
        page = supplierService.selectSupplierList(page, supplier);
        return getDataTable(page);
    }

    @GetMapping("/selectSupplierBySupplierId/{supplierId}")
    public AjaxResult selectSupplierBySupplierId(@PathVariable Long supplierId) {
        return success(supplierService.selectSupplierBySupplierId(supplierId));
    }

    @PostMapping("/insertSupplier")
    public AjaxResult insertSupplier(@RequestBody Supplier supplier) {

        return toAjax(supplierService.insertSupplier(supplier));
    }
}
