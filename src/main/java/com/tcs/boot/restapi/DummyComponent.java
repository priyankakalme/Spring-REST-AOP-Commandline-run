package com.tcs.boot.restapi;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
//@Profile(value={"dev"})
public class DummyComponent {

       @Value("${sample.data}")
       String data;

       @Value(("${server.port}"))
       String port;



    public DummyComponent() {
    }

    public DummyComponent(String data) {

        System.out.println(data);
    }

    @PostConstruct
    public void method(){
        System.out.println(data);
        System.out.println(port);
    }
}
