package br.com.automacaoapi.config;

public final class ApiConfig {

    private static final String DEFAULT_BASE_URI = "https://jsonplaceholder.typicode.com";

    private ApiConfig() {
    }

    public static String baseUri() {
        String systemProperty = System.getProperty("api.baseUri");
        if (systemProperty != null && !systemProperty.trim().isEmpty()) {
            return systemProperty;
        }

        String environmentVariable = System.getenv("API_BASE_URI");
        if (environmentVariable != null && !environmentVariable.trim().isEmpty()) {
            return environmentVariable;
        }

        return DEFAULT_BASE_URI;
    }
}
