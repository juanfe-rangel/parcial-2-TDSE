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
