package org.springframework.bean.factory;

import java.util.HashMap;

public class Beanfactory {
    private HashMap<String, Object> beanMap = new HashMap<>();

    public void registerBean(String name, Object bean) {
        beanMap.put(name, bean);
    }

    public Object getBean(String name) {
        return beanMap.get(name);
    }
}
