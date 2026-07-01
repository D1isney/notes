package com.po.context.domain.vo;

/**
 * 键值对视图对象类，用于表示键值对的数据结构。
 * <p>
 * 该类泛型化地表示了一个键值对，其中K代表键的类型，V代表值的类型。
 * 它提供了获取和设置键和值的方法，并且重写了toString方法以便于打印和调试。
 * </p>
 *
 * @param <K> 键的类型
 * @param <V> 值的类型
 */
public class KeyValueVO<K, V> {
    /**
     * 键。
     */
    private K key;

    /**
     * 值。
     */
    private V value;

    /**
     * 获取键的值。
     *
     * @return 键的值
     */
    public K getKey() {
        return key;
    }

    /**
     * 设置键的值。
     *
     * @param key 键的值
     */
    public void setKey(K key) {
        this.key = key;
    }

    /**
     * 获取值的值。
     *
     * @return 值的值
     */
    public V getValue() {
        return value;
    }

    /**
     * 设置值的值。
     *
     * @param value 值的值
     */
    public void setValue(V value) {
        this.value = value;
    }

    /**
     * 返回键值对的字符串表示形式。
     *
     * @return 键值对的字符串表示形式
     */
    @Override
    public String toString() {
        return "KeyValueVO{" +
                "value=" + key +
                ", label=" + value +
                '}';
    }
}