package es.merlinsoftware;

import es.merlinsoftware.pojo.ProductSales;
import es.merlinsoftware.pojo.ProductStock;

import java.util.*;
import java.util.stream.Collectors;

public class Solution {

    public static List<Long> sortProductsByScores(int stockWeight, int salesWeight,
                                                  List<ProductStock> productsStockInformation,
                                                  List<ProductSales> productsSalesInformation)
        throws UnknownError{

        // Se crea un Map para almacenar los pares clave-valor
        Map<Long, Double> combinedTotal = new HashMap<>();

        // En caso de que los pesos introducidos no sean coherentes se lanza una excepción genérica
        if(stockWeight + salesWeight != 100) {
            throw new UnknownError();
        }

        // Se introduce en el Map un par clave-valor por cada elemento de la lista de productos en stock, y se
        // calcula el valor en función del peso seleccionado
        for(ProductStock productStock : productsStockInformation) {
            combinedTotal.put(productStock.getProductId(), (stockWeight * 0.01) * productStock.getAvailableStock());
        }

        // Se calcula el valor de cada uno de los elementos de la lista de productos vendidos en función del peso
        // seleccionado, y posteriormente se suma al valor obtenido para los productos en stock
        productsSalesInformation.forEach(p -> {
            combinedTotal.merge(p.getProductId(), (salesWeight * 0.01) * p.getSalesAmount(), Double::sum);
        });

        // Se ordenan los pares en función del valor de manera desdendente, y se devuelve una lista con únicamente
        // las claves, es decir, los 'productId'
        return combinedTotal.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());
    }

}
