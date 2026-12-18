package com.aryan.dmartPathardiPhata;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Hello {
    void hello (){
        System.out.println("Hello I am Viraj Nice to meet You lets play carrom ");
    }
}
