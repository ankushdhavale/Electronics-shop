package com.pack1;

import javax.servlet.ServletContextAttributeEvent;
import javax.servlet.ServletContextAttributeListener;
import javax.servlet.ServletContextListener;
import javax.servlet.ServletRequestAttributeEvent;
import javax.servlet.ServletRequestEvent;
import javax.servlet.annotation.WebListener;

//@WebListener
public class RequestListener implements ServletContextListener ,ServletContextAttributeListener{
	public void requestInitialized(ServletRequestEvent sre) {
		System.out.println("Request Object is created.");
	}
	
	public void requestDestroyed(ServletRequestEvent sre) {
		System.out.println("Request Object is created.");
	}
	
	public void attributeAdded(ServletRequestAttributeEvent srae) {
		System.out.println("Request Object is created."+srae.getName());
	}
	
	public void attributeRemoved(ServletContextAttributeEvent scae) {
		System.out.println("Attribute removed from the context Object.");
	}
}

//@Override
//public void contextInitialized(ServletContextEvent sce) {
//	System.out.println("Context Object Created.");
//	System.out.println("Application deployed into :"+sce.getServletContext().getServerInfo());
//}
//
//@Override
//public void contextDestroyed(ServletContextEvent sce) {
//	System.out.println("Context Object Destroy.");
//}
//@Override
//public void attributeAdded(ServletContextAttributeEvent scae) {
//	System.out.println("Context Object Destroy."+scae.getName());
//}
//@Override
//public void attributeRemoved(ServletContextAttributeEvent scae) {
//	System.out.println("Attribute removed from the context Object.");
//}{
//
//}
