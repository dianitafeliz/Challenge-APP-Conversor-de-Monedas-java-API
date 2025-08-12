package com.challenge;


import com.google.gson.*;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class ConversorApp {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Gson gson = new GsonBuilder().setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE).setPrettyPrinting().create();
        Conexion conexion = new Conexion();




        while (true) {
            System.out.println("Escriba el número de la conversión deseada:"+ '\n' +
                    "1. Dollar -> Peso Colombiano" + '\n'  +
                    "2. Peso Colombiano -> Dollar" + '\n' +
                    "3. Peso Colombiano -> Euro " + '\n' +
                    "4. Euro -> Peso Colombiano" + '\n' +
                    "5. Real Brasileño -> Dolar"+ '\n'  +
                    "6. Dolar -> Real Brasileño" + '\n' +
                    "7. Salir");
            var opcion = teclado.nextInt();
            System.out.println("¿Qué cantidad desea convertir?");
            var cantidad = teclado.nextDouble();

            if (opcion == 0) {
                break;
            }

            switch (opcion){
                case 1: conexion.convertir(Monedas.USD,Monedas.COP,cantidad);
                break;

                case 2: conexion.convertir(Monedas.COP,Monedas.USD,cantidad);
                    break;

                case 3: conexion.convertir(Monedas.COP,Monedas.EUR,cantidad);
                    break;

                case 4: conexion.convertir(Monedas.EUR,Monedas.COP,cantidad);
                    break;

                case 5: conexion.convertir(Monedas.BRL,Monedas.USD,cantidad);
                    break;

                case 6: conexion.convertir(Monedas.USD,Monedas.BRL,cantidad);
                    break;

            }


    }


}
}



//API Key: a94cbbecbbb8c7b18d409e99