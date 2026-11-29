package com.angelehl.springboot.factura.springboot_difactura.models;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
@RequestScope 
public class Invoice {


    @Autowired 
    private Client client;

    @Value("${invoice.description.office}")
    private String description;

    @Autowired 
    @Qualifier("itemsInvoiceOffice")//Es el nombre del metodo que quiero inyectar
    private List<Item> items;

    //Se ejecuta despues de que se haya inicializado la instancia
    //o sea que el constructor se haya inicializado
    //tambien despues de que hayan inyectado todos los componente asociados
    //a esta clase
    @PostConstruct 
    public void init(){
        System.out.println("Creando el componente de la factura");
        client.setName(client.getName().concat(" Guzman"));
        description = description.concat(" del cliente: ").concat(client.getName()).concat(" ").concat(client.getLastname());
    
    }

    //S eejcuta al terminar el contexto generado por el contendedor
    @PreDestroy 
    public void destroy(){
        System.out.println("Destruyendo el componente o bean invoice");
    }

    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public List<Item> getItems() {
        return items;
    }
    public void setItems(List<Item> items) {
        this.items = items;
    }

    public int getTotal(){

          //De forma clasica
        //int total = 0;
        // for(Item it: items){
        //     total+= it.getImporte();
        // }

        return items.stream()
        .map(it ->it.getImporte())//se convierte el flujo en un tipo numerico para que pueda utilizarse
        //adecuadamente en reduce
        .reduce(0, (sum, importe)->sum+importe);

    }

    

}
