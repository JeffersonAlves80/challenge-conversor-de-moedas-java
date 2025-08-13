package model;

import org.json.JSONObject;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

public class CurrencyConverter {
    private final Map<String, Double> rates;
    private final DecimalFormat df = new DecimalFormat("#,##0.00");

    public CurrencyConverter(JSONObject exchangeData) {
        JSONObject ratesData = exchangeData.getJSONObject("conversion_rates");
        this.rates = new HashMap<>();

        rates.put("USD-ARS", ratesData.getDouble("ARS"));
        rates.put("USD-BRL", ratesData.getDouble("BRL"));
        rates.put("USD-COP", ratesData.getDouble("COP"));
        rates.put("USD-EUR", ratesData.getDouble("EUR"));

        rates.put("ARS-USD", 1 / rates.get("USD-ARS"));
        rates.put("BRL-USD", 1 / rates.get("USD-BRL"));
        rates.put("COP-USD", 1 / rates.get("USD-COP"));
        rates.put("EUR-USD", 1 / rates.get("USD-EUR"));
    }

    public String convert(String fromCurrency, String toCurrency, double amount) {
        String key = fromCurrency + "-" + toCurrency;
        if (!rates.containsKey(key)) {
            throw new IllegalArgumentException("Par de moedas não suportado");
        }

        double result = amount * rates.get(key);
        return df.format(result);
    }
}