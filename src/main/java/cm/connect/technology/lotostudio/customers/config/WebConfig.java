package cm.connect.technology.lotostudio.customers.config;

import cm.connect.technology.lotostudio.customers.config.resolver.CustomLocaleArgumentResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    private final CustomLocaleArgumentResolver localeArgumentResolver;

    public WebConfig(CustomLocaleArgumentResolver localeArgumentResolver){
        this.localeArgumentResolver = localeArgumentResolver;
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers){
        resolvers.add(localeArgumentResolver);
    }
}
