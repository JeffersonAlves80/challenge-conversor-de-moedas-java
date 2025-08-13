package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ApiConfig {
    private static final String PROPERTIES_FILE = "api.properties";
    private static final String API_KEY_PROPERTY = "exchange.api.key";
    private static final String BASE_URL_PROPERTY = "exchange.api.base.url";

    private static final Properties properties = new Properties();

    static {
        loadConfiguration();
        validateConfiguration();
    }

    public static String getApiKey() {
        return properties.getProperty(API_KEY_PROPERTY);
    }

    public static String getBaseUrl() {
        return properties.getProperty(BASE_URL_PROPERTY);
    }

    private static void loadConfiguration() {
        try (InputStream input = ApiConfig.class.getClassLoader().getResourceAsStream(PROPERTIES_FILE)) {
            if (input == null) {
                throw new RuntimeException("Arquivo de configuração não encontrado: " + PROPERTIES_FILE);
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Erro ao carregar configurações da API", e);
        }
    }

    private static void validateConfiguration() {
        if (getApiKey() == null || getApiKey().isBlank()) {
            throw new RuntimeException("Chave da API não configurada. Defina " + API_KEY_PROPERTY + " em " + PROPERTIES_FILE);
        }

        if (getBaseUrl() == null || getBaseUrl().isBlank()) {
            throw new RuntimeException("URL base não configurada. Defina " + BASE_URL_PROPERTY + " em " + PROPERTIES_FILE);
        }

        if (!getApiKey().matches("[a-fA-F0-9]{32}")) {
            throw new RuntimeException("Formato de chave API inválido. Deve ser um hash MD5 de 32 caracteres");
        }
    }
}