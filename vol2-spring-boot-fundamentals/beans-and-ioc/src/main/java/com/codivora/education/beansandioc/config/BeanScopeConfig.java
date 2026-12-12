package com.codivora.education.beansandioc.config;

import com.codivora.education.beansandioc.bean.PrototypeCounterService;
import com.codivora.education.beansandioc.bean.RequestCounterService;
import com.codivora.education.beansandioc.bean.SingletonCounterService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.context.annotation.ScopedProxyMode;
import org.springframework.web.context.WebApplicationContext;

@Configuration
public class BeanScopeConfig {

  // Singleton is the default scope -- declaring it with no @Scope at all has the same effect
  // as writing @Scope("singleton") explicitly. One shared instance for the whole container.
  @Bean
  public SingletonCounterService singletonCounterService() {
    return new SingletonCounterService();
  }

  // Prototype: a new instance is created every time the bean is requested from the container.
  @Bean
  @Scope("prototype")
  public PrototypeCounterService prototypeCounterService() {
    return new PrototypeCounterService();
  }

  // Request: one instance per HTTP request. proxyMode = TARGET_CLASS injects a CGLIB proxy
  // into the singleton controller; the proxy resolves to the real, request-scoped instance
  // only when a method is actually invoked during an active request.
  @Bean
  @Scope(value = WebApplicationContext.SCOPE_REQUEST, proxyMode = ScopedProxyMode.TARGET_CLASS)
  public RequestCounterService requestCounterService() {
    return new RequestCounterService();
  }
}
