package com.example.demo.Controlador;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Modelo.CProveedor;
import com.example.demo.Servicio.ServicioProveedor;


@RestController
@RequestMapping("/Proveedor")


public class ControladorProveedor {
	@Autowired
	ServicioProveedor st;
	@GetMapping
	private List<CProveedor> ListaraTrabajadores(){
		return st.ListarProveedors();
	}
	//buscar por nro ruc
	@GetMapping("/Ruc/{ruc}")
		private CProveedor BuscarRuc(@PathVariable("ruc") String dato) {
			return st.BuscarRuc(dato);
			
		}
	//GuardarProveedor
	@PostMapping
	private CProveedor GuardarProveedor(@RequestBody CProveedor tr) {
		return st.GuardarProveedor(tr);
	}
	//eliminar nro de ruc
	@DeleteMapping("/Ruc/{ruc}")
	private String EliminarProveedor(@PathVariable("ruc")String valorRuc) {
		if (st.EliminarProveedor(valorRuc))
			return "Elimino exitoso el nro de RUC => "+valorRuc;
		else
			return "Imposible eliminar el nro del RUC => "+valorRuc;
			
		}
		//actualizar proveedor
	@PutMapping
	private CProveedor ActualizarProveedor(@RequestBody CProveedor tr) {
		return st.ActualizarProveedor(tr);
		
	}

}
