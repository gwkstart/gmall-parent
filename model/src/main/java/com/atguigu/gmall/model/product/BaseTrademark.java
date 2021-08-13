package com.atguigu.gmall.model.product;

import com.atguigu.gmall.model.base.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * <p>
 * 品牌表
 * </p>
 *
 * @author lfy
 * @since 2021-08-13
 */
@Data
@EqualsAndHashCode(callSuper = true)
@ApiModel(value="BaseTrademark对象", description="品牌表")
public class BaseTrademark extends BaseEntity {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "属性值")
    private String tmName;

    @ApiModelProperty(value = "品牌logo的图片路径")
    private String logoUrl;


}
