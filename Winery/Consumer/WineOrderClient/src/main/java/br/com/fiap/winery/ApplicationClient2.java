package br.com.fiap.winery;

import br.com.fiap.winery.stub.WineryWarningService;
import br.com.fiap.winery.stub.WineStockService;
import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ApplicationClient2 {
    public static void main(String[] args) throws MalformedURLException  {
        final String WSDL = "http://localhost:8085/WineStockService?wsdl";
        final String TARGET = "http://winery.fiap.com.br/";
        final String NAME = "WineStockServiceImplementationService";

        URL url = new URL(WSDL);
        URL url2 = new URL("http://localhost:8086/WineryWarningService?wsdl");
        QName qName = new QName(TARGET, NAME);
        QName qName2 = new QName("http://winery.fiap.com.br/", "WineWarningServiceImplementationService");
        Service service = Service.create(url, qName);
        Service service2 = Service.create(url2, qName2);
        WineStockService wineStockService = service.getPort(WineStockService.class);
        WineryWarningService wineWarningService = service2.getPort(WineryWarningService.class);
        String order = wineStockService.placeOrder("Cabernet Reserva", 10);
        System.out.println(order);
        String warn = wineWarningService.sendWarn();
        System.out.println(warn);
    }
}





