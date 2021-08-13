package com.atguigu.gmall.product.service.impl;

import com.atguigu.gmall.model.product.BaseAttrInfo;
import com.atguigu.gmall.model.product.BaseAttrValue;
import com.atguigu.gmall.product.mapper.BaseAttrInfoMapper;
import com.atguigu.gmall.product.mapper.BaseAttrValueMapper;
import com.atguigu.gmall.product.service.BaseAttrInfoService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.util.List;

/**
 * @author gwk
 * @create 2021 -08 -10 1:39
 */

/**
 * 只是操作代表的Service,可以extends ServiceImpl<表Mapper,表的Bean> implements 表Service
 */
@Slf4j
@Service
public class BaseAttrInfoServiceImpl extends ServiceImpl<BaseAttrInfoMapper, BaseAttrInfo> implements BaseAttrInfoService {
// @Autowired  //只要实现类继承了 extends ServiceImpl<BaseAttrInfoMapper,BaseAttrInfo 就自动带上
    // BaseAttrInfoMapper baseAttrInfoMapper;
    @Autowired
    BaseAttrInfoMapper baseAttrInfoMapper;

    @Autowired
    BaseAttrValueMapper baseAttrValueMapper;

    @Override
    public List<BaseAttrInfo> attrInfoList(Long category1Id, Long category2Id, Long category3Id) {
        return baseAttrInfoMapper.getAttrInfoList(category1Id,category2Id,category3Id);
    }
    @Transactional(rollbackFor = Exception.class)
    @Override
    public void saveInfoAndValue(BaseAttrInfo baseAttrInfo) {
        //保存属性名
        baseAttrInfoMapper.insert(baseAttrInfo);
        //获取到刚才保留的记录的Id
        Long id = baseAttrInfo.getId();
        //保存属性值
        List<BaseAttrValue> attrValueList = baseAttrInfo.getAttrValueList();
        for (BaseAttrValue baseAttrValue : attrValueList) {
            if (!CollectionUtils.isEmpty(attrValueList)){
                baseAttrValue.setAttrId(id);
                baseAttrValueMapper.insert(baseAttrValue);
            }
        }
    }

    @Override
    public void updateInfoValue(BaseAttrInfo baseAttrInfo) {
        //属性名更新
        baseAttrInfoMapper.updateById(baseAttrInfo);
        //属性名id
        Long id = baseAttrInfo.getId();
        //属性值更新
        List<BaseAttrValue> attrValueList = baseAttrInfo.getAttrValueList();

        //以前 ：1，2
        //现在 ：1，x,y,z
        //把以前的全部删除
        QueryWrapper<BaseAttrValue> wrapper = new QueryWrapper<>();
        wrapper.eq("attr_id",id);
        baseAttrValueMapper.delete(wrapper);


        //删除完成后新增所有
        for (BaseAttrValue baseAttrValue : attrValueList) {
            baseAttrValue.setAttrId(id);
            baseAttrValueMapper.insert(baseAttrValue);
        }
    }

    @Override
    public void saveOrUpdateInfoAndValue(BaseAttrInfo baseAttrInfo) {
        //新增
        if (baseAttrInfo.getId() == null){
            saveInfoAndValue(baseAttrInfo);
        }else {
            updateInfoValue(baseAttrInfo);
        }
    }
}
