package org.springframework.bean.factory.support;

import org.springframework.bean.factory.config.BeanDefinition;

public interface BeanDefinitionRegistry {
    // 注册beanDefinition
    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
}
