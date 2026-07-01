package com.po.context.strategy.convert;

import java.util.ArrayList;
import java.util.List;

/**
 * 提供一个数据转换的接口。
 * @param <S>
 * @param <T>
 */
public interface DataConvertStrategy<S,T>{

    T convert(S source);

    default List<T> convert(List<S> source){
        List<T> result = new ArrayList<T>();
        for(S s : source){
            result.add(convert(s));
        }
        return result;
    }
}
