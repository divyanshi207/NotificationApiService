package notification.api.notificationApiService;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class NotificationApiServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotificationApiServiceApplication.class, args);
	}


    // 1: Implemented globalexceptionhandler using abstraction
    // 2: configure notification context for sharing common data using THREADLOCAL
    //3:Notification Auth filter
    //4: emtty, request and request
}
