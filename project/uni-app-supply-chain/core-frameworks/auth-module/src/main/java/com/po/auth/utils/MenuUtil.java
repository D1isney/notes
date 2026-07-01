package com.po.auth.utils;

import cn.hutool.core.collection.CollUtil;
import com.po.auth.constant.SysMenuConstant;
import com.po.context.constant.NumberConstant;
import com.po.auth.domain.entity.SysMenu;
import com.po.auth.domain.vo.Meta;
import com.po.auth.domain.vo.RouterVO;
import com.po.context.constant.auth.MenuTypeEnum;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class MenuUtil {

    /**
     * 构造菜单、路由数据
     *
     * @param sysMenuList 菜单列表
     * @param pid      pid
     * @return {@link List}<{@link RouterVO}>
     */
    public static List<RouterVO> makeRouter(List<SysMenu> sysMenuList, Long pid){
        //构建存放路由数据的容器
        List<RouterVO> list = new ArrayList<>();
        //判断menuList是否为空
        Optional.ofNullable(sysMenuList).orElse(new ArrayList<>())
                .stream()
                .filter(item -> item != null && item.getParentId().equals(pid))
                .forEach(item ->{
                    //菜单数据类型
                    RouterVO router = new RouterVO();
                    router.setName(item.getMenuName());
                    router.setPath(item.getPath());
                    //设置children 递归调用：自己调用自己
                    List<RouterVO> children = makeRouter(sysMenuList, item.getId());
                    if(CollUtil.isNotEmpty(children) && MenuTypeEnum.CATALOGUE.getCode().equals(item.getMenuType())){
                        router.setRedirect(children.get(NumberConstant.ZERO_INTEGER).getPath());
                    }
                    router.setChildren(children);
                    if(Objects.equals(item.getParentId(), SysMenuConstant.ROOT_PARENT_ID)){
                        String oldComponent = item.getComponent();
                        router.setComponent("Layout");
                        if (CollUtil.isEmpty(children)) {
                            router.setRedirect(router.getPath() + "/index");
                            List<RouterVO> newChildren = new ArrayList<>();
                            RouterVO vo = new RouterVO();
                            vo.setPath("index");
                            vo.setComponent(oldComponent);
                            vo.setName(router.getName());
                            vo.setMeta(new Meta(
                                    item.getMenuName(),
                                    item.getMenuIcon(),
                                    item.getMenuPermission()
                            ));
                            newChildren.add(vo);
                            router.setChildren(newChildren);
                        }
                    }else{
                        router.setComponent(item.getComponent());
                    }
                    router.setMeta(new Meta(
                            item.getMenuName(),
                            item.getMenuIcon(),
                            item.getMenuPermission()
                    ));
                    list.add(router);
                });
        return  list;
    }
}
