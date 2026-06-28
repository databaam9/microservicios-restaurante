package com.Restaurante.Cliente.Controller;


import com.Restaurante.Cliente.Model.Cliente;
import com.Restaurante.Cliente.Service.ClienteService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;
    @GetMapping

    public ResponseEntity<List<Cliente>> listar() {

        List<Cliente> clientes = clienteService.findAll();

        if(clientes.isEmpty()){
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clientes);
    }

    @PostMapping

    public ResponseEntity<Cliente> guardar(@Valid @RequestBody Cliente cliente){

        Cliente nuevoCliente = clienteService.save(cliente);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(nuevoCliente);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscar(@PathVariable Integer id){

        try{
            Cliente cliente = clienteService.findById(id);
            return ResponseEntity.ok(cliente);
        }
        catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(
            @PathVariable Integer id,
            @Valid @RequestBody Cliente cliente){

        try{

            Cliente cli = clienteService.findById(id);

            cli.setClienteId(id);
            cli.setNombre(cliente.getNombre());
            cli.setTelefono(cliente.getTelefono());
            cli.setEmail(cliente.getEmail());
            cli.setDireccion(cliente.getDireccion());

            clienteService.save(cli);

            return ResponseEntity.ok(cli);

        }catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id){

        try{
            clienteService.delete(id);
            return ResponseEntity.noContent().build();
        }catch(Exception e){
            return ResponseEntity.notFound().build();
        }
    }
}
