#查询某个sku真正的平台属性值
select si.id,si.sku_name,sav.attr_id,sav.value_id,
       bai.attr_name,bav.value_name
FROM sku_info si
    left join sku_attr_value sav
on si.id = sav.sku_id
    left join  base_attr_info bai
    on bai.id = sav.attr_id
    left join base_attr_value bav
    on bav.id = sav.value_id
where si.id = 51

#查询某个sku的销售属性值
select si.id,si.sku_name,ssav.sale_attr_value_id,
       spuav.sale_attr_name,
       spuav.sale_attr_value_name
from sku_info si
    left join sku_sale_attr_value ssav
on si.id = ssav.sku_id
    left join spu_sale_attr_value spuav
    on ssav.sale_attr_value_id = spuav.id
where si.id = 51

#查询某个sku的图片信息
select si2.id,si2.sku_name,simage.img_url,simage.is_default
from sku_info si2
left join sku_image simage
on si2.id = simage.sku_id
where si2.id = 51