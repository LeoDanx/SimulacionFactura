package com.angelehl.springboot.factura.springboot_difactura;

import java.util.Arrays;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

import com.angelehl.springboot.factura.springboot_difactura.models.Item;
import com.angelehl.springboot.factura.springboot_difactura.models.Product;

@SpringBootApplication
public class SpringbootDifacturaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringbootDifacturaApplication.class, args);
	}
}
