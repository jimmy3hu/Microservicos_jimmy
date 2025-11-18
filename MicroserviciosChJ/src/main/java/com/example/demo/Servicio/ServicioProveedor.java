package com.example.demo.Servicio;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Interfaz.IProveedor;
import com.example.demo.Modelo.CProveedor;



@Service
public class ServicioProveedor {
    @Autowired
    IProveedor ipro;

    //
	public List<CProveedor> ListarProveedors(){
		return ipro.findAll();
	}
	
	// para buscar por numero de ruc
	public CProveedor BuscarRuc(String ruc) {
		Optional<CProveedor> reg = ipro.findByRucpro(ruc);
		if (reg.isPresent())
			return reg.get();
		else {
			return null;
		}
	}

    // para guardar Proveedor

	public CProveedor GuardarProveedor(CProveedor t) {
		try {
			return ipro.save(t);
			
		} catch (Exception e) {
			return null;
		}
		
	}
	// para eliminar por ruc
	public boolean EliminarProveedor(String ruc) {
		Optional<CProveedor> reg=ipro.findByRucpro(ruc);
		if (reg.isPresent()) {
			try {
				
				ipro.deleteById( reg.get().getCodpro());
				return true;
				
			} catch (Exception e) {
				return false;
			}
		}
		else
			return false;
	}
    //para actualizar proveedor
    public CProveedor ActualizarProveedor(CProveedor ob) {
		if (ipro.findById(ob.getCodpro()).isPresent()) {
			CProveedor ac=ipro.findById(ob.getCodpro()).get();
			if(ob.getRucpro()==null) ob.setRucpro(ac.getRucpro());
			if(ob.getRzpro()==null) ob.setRzpro(ac.getRzpro());
			if(ob.getDirpro()==null) ob.setDirpro(ac.getDirpro());
			if(ob.getTelpro()==null) ob.setTelpro(ac.getTelpro());
			return ipro.save(ob);
		}
		else
			return null;
	}

}
