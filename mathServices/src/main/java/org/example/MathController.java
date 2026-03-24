package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MathController {
    @GetMapping("/trifibo")
    public int trifibo(@RequestParam int a){
        if(a==0){
            System.out.println(0);
            return 0;
        }
        if(a==1){
            System.out.println(0);
            return 0;
        }
        if(a==2){
            System.out.println(1);
            return 1;
        }
        return trifibo(trifibo(a-1)+trifibo(a-2)+trifibo(a-3));
    }
}
