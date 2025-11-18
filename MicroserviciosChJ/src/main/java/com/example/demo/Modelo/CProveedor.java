package com.example.demo.Modelo;

import jakarta.persistence.*;


@Entity
@Table(name = "Proveedor")
public class CProveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Código de proveedor
    @Column(columnDefinition = "int")
	int codpro;	
	//razon social
    @Column(columnDefinition = "varchar(100)", nullable = false)
	String rzpro;
    //numero de ruc
    @Column(columnDefinition = "varchar(11)", unique = true, nullable = false)
	String rucpro;
    //dirección
    @Column(columnDefinition = "varchar(80)", nullable = false)
	String dirpro;
	//representante legal
	@Column(columnDefinition = "varchar(100)", nullable = false)
	String replpro;
    // telefono
    @Column(columnDefinition = "varchar(20)", nullable = true)
	String telpro;
	//correo electronico
	@Column( columnDefinition = "varchar(30)", nullable = false)
	String cortra;
	//fecha de regusitro del proveedor
	@Column( columnDefinition = "date", nullable = false)
	String frepro;

    // Constructores com tods los parametros
	
    //conto sin marcar los parametros
	
    
    // Getters y Setters
	
}