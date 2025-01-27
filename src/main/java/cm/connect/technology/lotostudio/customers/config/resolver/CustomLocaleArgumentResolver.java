package cm.connect.technology.lotostudio.customers.config.resolver;

import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.method.support.ModelAndViewContainer;

import java.util.Locale;

@Component
public class CustomLocaleArgumentResolver implements HandlerMethodArgumentResolver {

    @Override
    public boolean supportsParameter(MethodParameter parameter){
        return parameter.getParameterType().equals(Locale.class);
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  org.springframework.web.bind.support.WebDataBinderFactory binderFactory){
        String acceptLanguage = webRequest.getHeader("Accept-Language");
        if(acceptLanguage != null){
            // je prends uniquement la premiere partie apres le ;
            String[] locales = acceptLanguage.split(",")[0].split(";");
            return Locale.forLanguageTag(locales[0]);
        }

        return Locale.ENGLISH; // Locale par defaut
    }
}
