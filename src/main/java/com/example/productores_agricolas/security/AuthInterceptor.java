package com.example.productores_agricolas.security;

import com.example.productores_agricolas.dto.UsuarioToken;
import com.example.productores_agricolas.services.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Arrays;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    private final JwtService jwt;

    public AuthInterceptor(JwtService jwt) {
        this.jwt = jwt;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // Las peticiones preflight de CORS (OPTIONS) no llevan token
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            return true;
        }

        // 401: sin token o con token inválido
        UsuarioToken usuario = jwt.leerToken(request.getHeader("Authorization"));
        request.setAttribute("usuario", usuario);

        // 403: el endpoint pide un rol que el usuario no tiene
        if (handler instanceof HandlerMethod metodo) {
            RequiereRol requiere = metodo.getMethodAnnotation(RequiereRol.class);
            if (requiere != null && Arrays.stream(requiere.value())
                    .noneMatch(rol -> rol.equalsIgnoreCase(usuario.role()))) {
                throw new ResponseStatusException(HttpStatus.FORBIDDEN, "No tienes permiso para esta acción");
            }
        }
        return true;
    }
}
