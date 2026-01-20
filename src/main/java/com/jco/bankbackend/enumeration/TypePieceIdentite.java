package com.jco.bankbackend.enumeration;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum TypePieceIdentite {
    @JsonProperty("PASSEPORT")
    PASSEPORT,
    @JsonProperty("CARTE")
    CARTE,
}
