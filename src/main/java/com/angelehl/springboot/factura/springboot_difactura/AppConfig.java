package com.angelehl.springboot.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.PropertySource;

import com.angelehl.springboot.factura.springboot_difactura.models.Item;
import com.angelehl.springboot.factura.springboot_difactura.models.Product;

@Configuration
@PropertySource(value = "classpath:data.properties", encoding = "UTF-8") 
public class AppConfig {

    @Bean 
	List<Item> itemsInvoice(){
		Product p1 = new Product("Camara Sony",800);
		Product p2 = new Product("Bicicleta lanchi 26",1200);

        return Arrays.asList(new Item(p1,2), new Item(p2,4));
			
	
	}

	@Bean
	@Primary  
	List<Item> itemsInvoiceOffice(){

		Product p1 = new Product("Monitor Asus",700);
		Product p2 = new Product("Bicicleta Apache",1200);
		Product p3 = new Product("Impresora HP",900);
		Product p4 = new Product("Escritorio Oficina",500);

        return Arrays.asList(new Item(p1,2), new Item(p2,4),new Item(p3,7), new Item(p4,4));
			
	
	}
}
