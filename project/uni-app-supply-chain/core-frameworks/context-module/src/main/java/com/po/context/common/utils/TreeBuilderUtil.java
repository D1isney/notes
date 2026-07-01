package com.po.context.common.utils;

import java.lang.reflect.Method;
import java.util.*;

public class TreeBuilderUtil {

    /**
     * 根据节点列表、根节点ID、节点ID字段名、父节点ID字段名和子节点列表字段名，构建树结构。
     *
     * @param nodes 节点列表，包含所有待构建树结构的节点。
     * @param rootParentId 根节点的父节点ID，用于确定树的根节点。
     * @param idField 节点ID的字段名。
     * @param parentIdField 父节点ID的字段名。
     * @param childrenField 子节点列表的字段名。
     * @param <T> 节点的类型。
     * @return 构建好的树结构列表。
     */
    public static <T> List<T> buildTree(List<T> nodes, Object rootParentId,
                                        String idField, String parentIdField, String childrenField) {
        // 使用哈希表存储所有节点，以便快速查找父节点
        Map<Object, T> nodeMap = new HashMap<>();
        // 存储构建好的树结构
        List<T> tree = new ArrayList<>();
        try {
            // 遍历节点列表，将所有节点按ID存入哈希表
            // 将所有节点放入map中
            for (T node : nodes) {
                Method getIdMethod = node.getClass().getMethod("get" + capitalize(idField));
                Object id = getIdMethod.invoke(node);
                nodeMap.put(id, node);
            }
            // 再次遍历节点列表，根据父节点ID将节点连接成树结构
            for (T node : nodes) {
                Method getParentIdMethod = node.getClass().getMethod("get" + capitalize(parentIdField));
                Object parentId = getParentIdMethod.invoke(node);
                // 判断当前节点是否为根节点，是则加入到树结构列表
                if (Objects.equals(rootParentId,parentId)) {
                    tree.add(node);
                } else {
                    // 通过父节点ID从哈希表中找到父节点
                    T parentNode = nodeMap.get(parentId);
                    if (parentNode != null) {
                        Method getChildrenMethod = parentNode.getClass().getMethod("get" + capitalize(childrenField));
                        List<T> children = (List<T>) getChildrenMethod.invoke(parentNode);
                        // 如果父节点的子节点列表为空，则创建新的子节点列表
                        if (children == null) {
                            children = new ArrayList<>();
                            Method setChildrenMethod = parentNode.getClass().getMethod("set" + capitalize(childrenField), List.class);
                            setChildrenMethod.invoke(parentNode, children);
                        }
                        // 将当前节点添加到父节点的子节点列表中
                        children.add(node);
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return tree;
    }

    /**
     * 将字符串的第一个字母大写。
     *
     * @param str 待处理的字符串。
     * @return 处理后的字符串。
     */
    private static String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        char firstChar = str.charAt(0);
        if (Character.isUpperCase(firstChar)) {
            return str;
        } else {
            return Character.toUpperCase(firstChar) + str.substring(1);
        }
    }

}