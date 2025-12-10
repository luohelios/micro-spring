package org.springframework.bean.factory;

import org.springframework.bean.BeansException;

public interface BeanFactory {

    Object getBean(String name) throws BeansException;
}
