package com.challenge;


import com.google.gson.annotations.SerializedName;

public record Datos(
        @SerializedName("base_code")
        String moneda1, // igual campo "base_code"
        @SerializedName("target_code")
        String moneda2, // igual campo "target_code"
        @SerializedName("conversion_rate")
        double conversion_rate, // igual campo "conversion_rate"
        @SerializedName("conversion_result")
        double conversion_result // igual campo "conversion_result"

) {

    @Override
    public String toString() {
        return "Conversión:\n"+
                "Moneda Origen ='" + moneda1 + '\n' +
                ", Moneda Destino='" + moneda2 + '\n' +
                ", Taza=" + conversion_rate + '\n' +
                ", Resultado de la Conversion=" + conversion_result
                ;    }
}
