package com.example.springmvc.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import com.example.springmvc.model.Order;
import com.example.springmvc.model.Person;


@Configuration
@EnableWebMvc
@ComponentScan(basePackages = "com.example.springmvc")
public class WebConfig {

    @Bean
    public InternalResourceViewResolver viewResolver() {
        InternalResourceViewResolver resolver = new InternalResourceViewResolver();
        // project places JSPs under /WEB-INF/views/ so use that prefix
        resolver.setPrefix("/WEB-INF/views/");
        resolver.setSuffix(".jsp");
        return resolver;
    }

    @Bean(initMethod = "init", destroyMethod = "destroy")
    @Scope("prototype")
    public Person person(){
        Person p = new Person("Alice", 30);
        return p;
    }

    @Bean(name = "person2", initMethod = "init", destroyMethod = "destroy")
    @Scope("prototype")
    public Person person2(){
        Person p = new Person("Loc", 21);
        return p;
    }

    @Bean
    @Autowired // Spring sẽ tự động tiêm bean Person vào đây
    @Qualifier("person2") // Chỉ định sử dụng bean person2 (trong trường hợp có nhiều bean Person)
    public Order order(Person person){
        return new Order(person);
    }
}
