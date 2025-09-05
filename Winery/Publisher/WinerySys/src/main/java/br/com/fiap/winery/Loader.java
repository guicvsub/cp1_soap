package br.com.fiap.winery;

import br.com.fiap.winery.WineStockServiceImplementation;
import jakarta.xml.ws.Endpoint;

public class Loader {
    public static void main(String[] args) {
        try {
            System.out.println("Iniciando serviços Winery...");
            
            // Serviço de Stock
            System.out.println("Publicando WineStockService na porta 8085...");
            Endpoint.publish("http://localhost:8085/WineStockService", new WineStockServiceImplementation());
            System.out.println("✓ Serviço Stock publicado com sucesso!");
            
            // Serviço de Warning
            System.out.println("Publicando WineryWarningService na porta 8086...");
            Endpoint.publish("http://localhost:8086/WineryWarningService", new WineWarningServiceImplementation());
            System.out.println("✓ Serviço Warning publicado com sucesso!");
            
            System.out.println("\n=== SERVIÇOS DISPONÍVEIS ===");
            System.out.println("WineStockService: http://localhost:8085/WineStockService?wsdl");
            System.out.println("WineryWarningService: http://localhost:8086/WineryWarningService?wsdl");
            System.out.println("\nPressione Ctrl+C para parar os serviços...");
            
            // Manter o programa rodando
            Thread.currentThread().join();
            
        } catch (Exception e) {
            System.err.println("Erro ao publicar serviços: " + e.getMessage());
            if (e.getCause() != null) {
                System.err.println("Causa: " + e.getCause().getMessage());
            }
            System.exit(1);
        }
    }
}
