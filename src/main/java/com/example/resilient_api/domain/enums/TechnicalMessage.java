package com.example.resilient_api.domain.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public enum TechnicalMessage {

    INTERNAL_ERROR("500","Something went wrong, please try again", ""),
    INTERNAL_ERROR_IN_ADAPTERS("PRC501","Something went wrong in adapters, please try again", ""),
    INVALID_REQUEST("400", "Bad Request, please verify data", ""),
    INVALID_PARAMETERS(INVALID_REQUEST.getCode(), "Bad Parameters, please verify data", ""),
    INVALID_EMAIL("403", "Invalid email, please verify", "email"),
    INVALID_MESSAGE_ID("404", "Invalid Message ID, please verify", "messageId"),
    UNSUPPORTED_OPERATION("501", "Method not supported, please try again", ""),
    USER_CREATED("201", "User created successfully", ""),
    TECHNOLOGY_CREATED("201", "Technology created successfully", ""),
    TECHNOLOGY_ALREADY_EXISTS("400", "La tecnologia ya está registrada.", ""),
    TECHNOLOGY_NAME_REQUIRED("400", "El nombre de la tecnologia es obligatorio.", "name"),
    TECHNOLOGY_DESCRIPTION_REQUIRED("400", "La descripcion de la tecnologia es obligatoria.", "description"),
    TECHNOLOGY_NAME_MAX_LENGTH("400", "El nombre de la tecnologia no puede superar 50 caracteres.", "name"),
    TECHNOLOGY_DESCRIPTION_MAX_LENGTH("400", "La descripcion de la tecnologia no puede superar 90 caracteres.", "description"),
    TECHNOLOGY_IDS_REQUIRED("400", "Debe enviar al menos un idTecnologies.", "idTecnologies"),
    ADAPTER_RESPONSE_NOT_FOUND("404-0", "invalid email, please verify", ""),
    USER_ALREADY_EXISTS("400","El usuario ya está registrado." ,"" ),
    TECHNOLGY_ELIMINATION("400", "No se puedieron eliminar las tecnologias", ""),
    TECHNOLGY_ELIMINATION_IDS("400", "La cantidad de ids buscados no corresponden a los ids eliminados", "");

    private final String code;
    private final String message;
    private final String param;
}