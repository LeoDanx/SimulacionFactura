package com.angelehl.springboot.factura.springboot_difactura.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.angelehl.springboot.factura.springboot_difactura.models.Invoice;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController 
@RequestMapping("/invoices") 
public class InvoiceController {

    //Aqui se inyecta en realidad un proxy
    @Autowired 
    private Invoice invoice;

   
    @GetMapping("/show")
    public Invoice show(){
        return invoice;
    }

}
