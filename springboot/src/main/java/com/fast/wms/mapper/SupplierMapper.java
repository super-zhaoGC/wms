package com.fast.wms.mapper;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.fast.wms.model.entity.Supplier;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
* @author lenovo
* @description 针对表【supplier(供应商)】的数据库操作Mapper
* @createDate 2026-12-12 21:35:09
* @Entity com.fast.wms.model.entity.Supplier
*/
@Mapper
public interface SupplierMapper extends BaseMapper<Supplier> {

    Page<Supplier> selectSupplierList(@Param("page") Page<Supplier> page, @Param("supplier") Supplier supplier);
}




