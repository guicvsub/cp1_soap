package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineStockService")

public class WineStockServiceImplementation implements WineStockService {
    @Override
    public String getMenu() {
        return "Cardápio de Vinhos:\n" +
                "Cabernet Sauvignon: Cabernet Reserva, Cabernet Clássico\n" +
                "Merlot: Merlot Suave, Merlot Seco\n" +
                "Chardonnay: Chardonnay Tradicional, Chardonnay Premium\n" +
                "Syrah: Syrah Envelhecido, Syrah Jovem\n";
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido confirmado!\n" +
                "Vinho: " + name + "\n" +
                "Quantidade: " + quantity;
    }
}