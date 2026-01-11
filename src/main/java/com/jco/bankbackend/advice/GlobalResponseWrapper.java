package com.jco.bankbackend.advice;

import com.jco.bankbackend.dto.ApiResponse;
import org.springframework.core.MethodParameter;
import org.springframework.http.MediaType;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseBodyAdvice;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

@RestControllerAdvice
public class GlobalResponseWrapper implements ResponseBodyAdvice<Object> {

    @Override
    public boolean supports(MethodParameter returnType, Class<? extends HttpMessageConverter<?>> converterType) {
        // Appliquer ce wrapper à toutes les réponses de tous les contrôleurs
        // (Vous pourriez ajouter de la logique pour exclure certains contrôleurs si besoin)
        return true;
    }

    @Override
    public Object beforeBodyWrite(Object body,
                                  MethodParameter returnType,
                                  MediaType selectedContentType,
                                  Class<? extends HttpMessageConverter<?>> selectedConverterType,
                                  ServerHttpRequest request,
                                  ServerHttpResponse response) {

        // Si la réponse est déjà une ApiResponse (ex: une erreur gérée), ne pas la wrapper à nouveau
        if (body instanceof ApiResponse<?>) {
            return body;
        }

        // C'est ici que vous emballez la réponse originale
        // Le "body" est ce que votre contrôleur a retourné (ex: un CompteBancaireDTO)
        return new ApiResponse<>(body);
    }

    @ExceptionHandler(Exception.class) // Gère toutes les exceptions non capturées
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) // Met le code HTTP à 500
    public ApiResponse<Object> handleGlobalException(Exception ex) {
        // Utilise notre wrapper pour formater l'erreur
        return ApiResponse.error("Erreur serveur : " + ex.getMessage());
    }

    // On peut ajouter des gestionnaires plus spécifiques
    @ExceptionHandler(RuntimeException.class) // Exemple pour une ressource non trouvée
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiResponse<Object> handleNotFound(RuntimeException ex) {
        return ApiResponse.error(ex.getMessage());
    }
}
