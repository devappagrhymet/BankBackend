package com.jco.bankbackend.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ApiResponse<T> {

    private String status; // ex: "success", "error"
    private T data;        // Les données réelles (ex: un CompteBancaireDTO ou une List<CompteBancaireDTO>)
    private String message;    // Un message optionnel (ex: "Opération réussie")

    // Constructeur pour une réponse succès
    public ApiResponse(T data) {
        this.status = "success";
        this.data = data;
        this.message = "Opération réussie";
    }

    // constructeurs pour les erreurs
    public static ApiResponse<Object> error(String message) {
        ApiResponse<Object> response = new ApiResponse<>();
        response.setStatus("error");
        response.setMessage(message);
        response.setData(null);
        return response;
    }
}
