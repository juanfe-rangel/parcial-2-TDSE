### funcionamiento del math service
se realiza la conexion con la instancia del mathService con:

ssh -i "llaves parcial.pem" ec2-user@ec2-18-208-160-213.compute-1.amazonaws.com
en la terminal

<img width="582" height="365" alt="image" src="https://github.com/user-attachments/assets/5b963056-a941-40a6-8bb4-8f2264c52905" />

se inicializa la instancia desplegada en aws con:

java -jar mathServices-0.0.1-SNAPSHOT.jar

<img width="572" height="368" alt="image" src="https://github.com/user-attachments/assets/09680094-400b-4975-b51f-9096da74f8b2" />

acontinuacion pruebas de su funcionamiento con postman:

<img width="861" height="493" alt="image" src="https://github.com/user-attachments/assets/8370ccc6-fdc0-4e1b-aa7c-88c9002ed862" />
<img width="893" height="529" alt="image" src="https://github.com/user-attachments/assets/f9f693c9-85c1-49d5-8b62-9b8912455c46" />

## logica de math services
dentro de math services se encuentran las clases mathController la cual es la que contiene el endpoint que se invoca en las pruebas de postman y la clase rest service application

el codigo es el siguiente:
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

la logica consiste en una funcion recurrente en donde se definen 3 casos base principales y para todo n >= 3 este calculara el valor de la suma de los 3 trifibo anteriores

## proxy
se realiza la conexion con la instancia del proxy en ec2 con el comando
ssh -i "llaves parcial.pem" ec2-user@ec2-18-208-160-213.compute-1.amazonaws.com

<img width="579" height="220" alt="image" src="https://github.com/user-attachments/assets/0c52a9da-ab31-4fba-a50e-0a682731d6ab" />

se inicia la maquina con el comando

java -jar proxyParcial-0.0.1-SNAPSHOT.jar
<img width="562" height="288" alt="image" src="https://github.com/user-attachments/assets/4de133c6-ef31-48ed-813f-64559433ae76" />

## logica de proxy
dentro de proxy se encuentran las clases proxyController la cual es la que contiene las url de los dos servicios desplegados de math service y la que define si se entra a la primera de ser posible o a la segunda si no lo es (con base con el codigo proporcionado para el parcial) 

package org.example;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;


public class ProxyController {
    private static final String server1 ="http://ec2-32-192-76-32.compute-1.amazonaws.com:8080";
    private static final String server2 ="http://ec2-13-219-75-4.compute-1.amazonaws.com:8080";
    @GetMapping("/trifibo")
    public String trifibo(@RequestParam int a){
        try{
            return get(server1+"/"+"trifibo"+"?"+"a="+a);
        }catch (IOException e) {
            try {
                return get(server2+"/"+"trifibo"+"?"+"a="+a);
            }catch (IOException ex){
                throw new RuntimeException(ex);
            }
        }
    }
    private String get(String url) throws IOException{
        URL obj = new URL(url);
        HttpURLConnection con = (HttpURLConnection) obj.openConnection();
        con.setRequestMethod("GET");

        //The following invocation perform the connection implicitly before getting the code
        int responseCode = con.getResponseCode();
        System.out.println("GET Response Code :: " + responseCode);

        if (responseCode == HttpURLConnection.HTTP_OK) { // success
            BufferedReader in = new BufferedReader(new InputStreamReader(
                    con.getInputStream()));
            String inputLine;
            StringBuffer response = new StringBuffer();

            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            return response.toString();
        } else {
            return "GET request not worked";
        }
    }
}


