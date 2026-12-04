
package com.example.productores_agricolas.security;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final AuthInterceptor authInterceptor;
    private final String[] origenes;

    public WebConfig(
            AuthInterceptor authInterceptor,
            @Value("${app.cors.origenes:}") String origenesConfigurados
    ) {
        this.authInterceptor = authInterceptor;

        // Orígenes permitidos para desarrollo local.
        List<String> lista = new ArrayList<>(
                List.of(
                        "http://localhost:*",
                        "http://127.0.0.1:*"
                )
        );

        // Agregar los orígenes configurados en Render.
        Arrays.stream(origenesConfigurados.split(","))
                .map(String::trim)
                .filter(o -> !o.isEmpty() && !o.equals("*"))
                .forEach(lista::add);

        this.origenes = lista.toArray(String[]::new);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(authInterceptor)
                .addPathPatterns("/api/**")
                .excludePathPatterns(
                        "/api/auth/login",
                        "/api/auth/registro",
                        "/api/auth/roles",
                        "/api/health",
                        "/api/health/**"
                );
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry.addMapping("/api/**")
                .allowedOriginPatterns(origenes)
                .allowedMethods(
                        "GET",
                        "POST",
                        "PUT",
                        "PATCH",
                        "DELETE",
                        "OPTIONS"
                )
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}

