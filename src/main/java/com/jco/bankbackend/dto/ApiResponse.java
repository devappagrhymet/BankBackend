package com.jco.bankbackend.dto;

public class ApiResponse<T> {

    private String status; // ex: "success", "error"
    private T data;        // Les données réelles (ex: un CompteBancaireDTO ou une List<CompteBancaireDTO>)
    private String message;    // Un message optionnel (ex: "Opération réussie")

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    // Constructeur pour une réponse succès
    public ApiResponse(T data) {
        this.status = "success";
        this.data = data;
        this.message = "Opération réussie";
    }

    // constructeurs pour les erreurs
      public static ApiResponse<Object> error(String message) {
        // Specify <Object> explicitly instead of using <>
        ApiResponse<Object> response = new ApiResponse<Object>(null);
        response.setStatus("error");
        response.setMessage(message);
        response.setData(null);
        return response;
    }
}
