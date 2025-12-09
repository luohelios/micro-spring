package org.springframework.test.ioc;

import org.junit.Test;
import org.springframework.bean.factory.Beanfactory;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class SimpleBeanContainerTest {
    @Test
    public void testGetBean() {
        Beanfactory beanfactory = new Beanfactory();
        beanfactory.registerBean("helloService", new HelloService());
        HelloService helloService = (HelloService) beanfactory.getBean("helloService");
        assertThat(helloService).isNotNull();
        assertThat(helloService.hello()).isEqualTo("hello");
    }

    class HelloService {
        public String hello() {
            return "hello";
        }
    }
}
