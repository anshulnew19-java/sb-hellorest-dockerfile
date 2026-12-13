package in.ashokit.Controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.net.InetAddress;

@RestController
public class HelloRestController {

    @GetMapping("/hello/{name}")
    public ResponseEntity<String> sayHello(@PathVariable String name) throws Exception{
        InetAddress inetAddress = InetAddress.getLocalHost();
        String ipAddress = inetAddress.getHostAddress();
        String result = "Hello, " + name.toUpperCase() + " Kumar" + "\n You have received this response from IP : " + ipAddress;
        return new ResponseEntity<>(result, HttpStatus.OK);
    }
}
