package org.springframework.bean.factory.config;

public interface SingletonBeanRegistry {
    Object getSingleton(String beanName);
}
