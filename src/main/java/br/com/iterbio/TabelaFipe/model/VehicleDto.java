package br.com.iterbio.TabelaFipe.model;

import com.fasterxml.jackson.annotation.JsonAlias;

public record VehicleDto(
        @JsonAlias("TipoVeiculo") String vehicleType,
        @JsonAlias("Valor") String price,
        @JsonAlias("Marca") String make,
        @JsonAlias("Modelo") String model,
        @JsonAlias("AnoModelo") Integer modelYear,
        @JsonAlias("Combustivel") String fuelType,
        @JsonAlias("CodigoFipe") String fipeCode,
        @JsonAlias("MesReferencia") String referenceMonth,
        @JsonAlias("SiglaCombustivel") String fuelAbbrev

) {
}
