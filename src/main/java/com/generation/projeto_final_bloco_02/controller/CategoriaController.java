package com.generation.projeto_final_bloco_02.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import com.generation.projeto_final_bloco_02.repository.CategoriaRepository;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import com.generation.projeto_final_bloco_02.model.Categoria;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;


@RestController
@RequestMapping("/categorias")
public class CategoriaController {
	
	@Autowired
	private CategoriaRepository repository;
	
	@GetMapping
	public ResponseEntity<List<Categoria>> getAll() {
	    return ResponseEntity.ok(repository.findAll());
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Categoria> getById(@PathVariable Long id) {

	    return repository.findById(id)
	            .map(resposta -> ResponseEntity.ok(resposta))
	            .orElse(ResponseEntity.notFound().build());

	}
	
	@GetMapping("/nome/{nome}")
	public ResponseEntity<List<Categoria>> getByNome(@PathVariable String nome) {

	    return ResponseEntity.ok(
	            repository.findAllByNomeContainingIgnoreCase(nome));

	}
	
	@PostMapping
	public ResponseEntity<Categoria> post(
	        @RequestBody Categoria categoria) {

	    return ResponseEntity.status(HttpStatus.CREATED)
	            .body(repository.save(categoria));
	}
	
	@PutMapping
	public ResponseEntity<Categoria> put(
	        @RequestBody Categoria categoria) {

	    return ResponseEntity.ok(repository.save(categoria));
	}
	
	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id) {

	    repository.deleteById(id);

	}
	
}