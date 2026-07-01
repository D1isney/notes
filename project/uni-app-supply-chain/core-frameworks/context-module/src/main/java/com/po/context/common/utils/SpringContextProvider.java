package com.po.context.common.utils;

import org.springframework.aop.framework.AopContext;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.NoSuchBeanDefinitionException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * 提供了获取Spring应用上下文中bean实例的一系列工具方法。
 * <p>
 * 这些工具方法允许用户通过名称或类型来获取bean，并且可以查询有关bean定义的信息。
 * 此类实现了BeanFactoryPostProcessor接口，以便在Spring容器初始化后设置当前的BeanFactory。
 * </p>
 * <p>
 * 使用示例：
 * <pre>
 * // 通过名称获取bean实例
 * MyBean myBean = SpringContextUtil.getBean("myBeanName");
 *
 * // 通过类型获取bean实例
 * MyBean myBean = SpringContextUtil.getBean(MyBean.class);
 * </pre>
 * </p>
 */
@Component
public class SpringContextProvider implements ApplicationContextAware {

    /**
     * Spring应用上下文环境，用于操作和查询bean信息。
     */
    private static ApplicationContext applicationContext;


    /**
     * 根据给定的名字获取对应的bean实例。
     * <p>
     * 如果找不到对应名字的bean或者创建bean失败，将抛出BeansException。
     * </p>
     *
     * @param name 要获取的bean的名字。
     * @param <T>  返回对象的实际类型。
     * @return 与所给名字匹配的bean实例。
     * @throws BeansException 如果找不到对应名字的bean或者创建bean失败。
     */
    @SuppressWarnings("unchecked")
    public static <T> T getBean(String name) throws BeansException {
        if (applicationContext == null) {
            return null;
        }
        return (T) applicationContext.getBean(name);
    }

    /**
     * 根据给定的类型获取对应的bean实例。
     * <p>
     * 如果找不到对应类型的bean或者创建bean失败，将抛出BeansException。
     * </p>
     *
     * @param clz 要获取的bean的类型。
     * @param <T> 返回对象的实际类型。
     * @return 与所给类型匹配的bean实例。
     * @throws BeansException 如果找不到对应类型的bean或者创建bean失败。
     */
    public static <T> T getBean(Class<T> clz) throws BeansException {
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getBean(clz);
    }

    /**
     * 检查是否存在指定名称的bean定义。
     * <p>
     * 此方法用于查询Spring应用上下文中是否存在指定名称的bean定义。
     * </p>
     *
     * @param name 要检查的bean的名字。
     * @return 如果存在该名称的bean定义则返回true，否则返回false。
     */
    public static boolean containsBean(String name) {
        if (applicationContext == null) {
            return false;
        }
        return applicationContext.containsBean(name);
    }

    /**
     * 判断给定名字的bean是否被定义为单例。
     * <p>
     * 如果没有找到指定名字的bean定义，将抛出NoSuchBeanDefinitionException。
     * </p>
     *
     * @param name 要检查的bean的名字。
     * @return 如果是单例，则返回true；如果是原型（prototype）则返回false。
     * @throws NoSuchBeanDefinitionException 如果没有找到指定名字的bean定义。
     */
    public static boolean isSingleton(String name) throws NoSuchBeanDefinitionException {
        if (applicationContext == null) {
            return false;
        }
        return applicationContext.isSingleton(name);
    }

    /**
     * 获取指定名字的bean的类型。
     * <p>
     * 如果没有找到指定名字的bean定义，将抛出NoSuchBeanDefinitionException。
     * </p>
     *
     * @param name 要查询的bean的名字。
     * @return 给定名字的bean的类型。
     * @throws NoSuchBeanDefinitionException 如果没有找到指定名字的bean定义。
     */
    public static Class<?> getType(String name) throws NoSuchBeanDefinitionException {
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getType(name);
    }

    /**
     * 获取指定名字的bean的所有别名。
     * <p>
     * 如果没有找到指定名字的bean定义，将抛出NoSuchBeanDefinitionException。
     * </p>
     *
     * @param name 要查询别名的bean的名字。
     * @return 给定名字的bean的所有别名。
     * @throws NoSuchBeanDefinitionException 如果没有找到指定名字的bean定义。
     */
    public static String[] getAliases(String name) throws NoSuchBeanDefinitionException {
        if (applicationContext == null) {
            return null;
        }
        return applicationContext.getAliases(name);
    }

    /**
     * 获取当前AOP代理对象。
     * <p>
     * 此方法通常用于获取实现了某个接口的对象的AOP代理。
     * </p>
     *
     * @param invoker 通常是一个实现了某个接口的对象，此方法会尝试返回它的AOP代理。
     * @param <T> 返回对象的实际类型。
     * @return AOP代理对象。
     */
    @SuppressWarnings("unchecked")
    public static <T> T getAopProxy(T invoker) {
        return (T) AopContext.currentProxy();
    }

    /**
     * 获取spring上下文。
     * <p>
     * 此方法用于获取Spring应用上下文，以便进行进一步的操作和查询。
     * </p>
     *
     * @return Spring应用上下文。
     */
    public static ApplicationContext context() {
        return applicationContext;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        SpringContextProvider.applicationContext = applicationContext;
    }
}