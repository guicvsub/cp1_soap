package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap.winery.WineryWarningService")

public class WineWarningServiceImplementation implements WineryWarningService {
    @Override
    public String sendWarn() {
        return "Estoque Insuficiente!";
    }
}
