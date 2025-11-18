package com.example.demo.Interfaz;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Modelo.CProveedor;


public interface IProveedor extends JpaRepository<CProveedor,Integer> {
    
    //PARA BUSCAR LO QUE NOS PIDE SE PONE AKI
    Optional<CProveedor> findByRucpro(String ruc);;
		
	

}
