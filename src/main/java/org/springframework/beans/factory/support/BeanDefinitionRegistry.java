package org.springframework.beans.factory.support;

import org.springframework.beans.factory.config.BeanDefinition;

public interface BeanDefinitionRegistry {
    // 注册beanDefinition
    void registerBeanDefinition(String beanName, BeanDefinition beanDefinition);
}
