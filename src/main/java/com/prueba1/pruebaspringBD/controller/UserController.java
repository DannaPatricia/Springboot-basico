package com.prueba1.pruebaspringBD.controller;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prueba1.pruebaspringBD.dto.LoginRequestDto;
import com.prueba1.pruebaspringBD.model.User;
import com.prueba1.pruebaspringBD.repository.UserRepository;


// ESTE ARCHIVO ES EL CONTROLADOR, es el que implementa todas las querys declaradas para esta tabla (Users)
// en el controlador no se hara uso de la palabra clave implement para implementar la interfaz porque spring ya lo hace
// automáticamente gracias a las anotaciones
@RestController
@RequestMapping("api/user")
// @CrossOrigin(origins = "http://localhost:4200") // para permitir Angular más adelante
public class UserController {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    // Spring se encarga de ofrecer los metodos de la clase que implementa la interfaz
    // Inyeccion de la interfaz (de dependencias) por constructor, en lugar de ser creada en la misma clases
    public UserController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ResponseEntity -> Es una clase de Spring que representa toda la respuesta HTTP que el endpoint devuelve:
        // Codigo de estado (200, 404, 500, etc.).
        // Encabezados (headers).
        // Cuerpo (el JSON o datos que se mandasn al cliente).

    // Metodo .map de la clase Optional -> Si hay un valor dentro del Optional → aplicale una funcion y devuelve un nuevo Optional con el resultado
    // Metodo .build -> Construye el ResponseEntity, o la respuesta. Solo en casos para not found o no content que devulevn un builder
    // GET all
    @GetMapping
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // GET por id de user
    @GetMapping("/{id}")
    // ResponseEntity<User> -> significa que el cuerpo de la respuesta es un User
    // ResponseEntity.ok(cuerpo de la respuesta)
    public ResponseEntity<User> getUserbyId(@PathVariable Long id) {
        return userRepository.findById(id)
        // el map es para para transformar un valor que puede o no existir.
            .map(ResponseEntity::ok) //equivale a -> .map(user -> ResponseEntity.ok(user)) esto es un lambda creo, no se que es eso
            .orElse(ResponseEntity.notFound().build());
    }
   
    // GET por nombre de user
    @GetMapping("/userName/{name}")
    public ResponseEntity<User> getUserbyName(@PathVariable String name) {
        return userRepository.findByUsername(name)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    

    // UPDATE
    // @RequesteBody -> toma el JSON del cuerpo y lo convierte a User
    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User userData) {
        return userRepository.findById(id)
        .map(user -> {
            // el map detecta que el optional tienen un valor no nulo, se realiza la logica
            // y el map devuelve el optional User transformado en ResponseEntity
            // (si hay un valor lo transofrma, sino nada)
            user.setUsername(userData.getUsername());
            return ResponseEntity.ok(userRepository.save(user));
        })
        .orElse(ResponseEntity.notFound().build());
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id){
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
            // se indica com respeusta una operacion exitosa sin cuerpo (JSON): codigo 204
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // INICIO DE SESION
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginRequestDto userData) {
        return userRepository.findByUsername(userData.getUsername())
        .map(user -> {
            if (passwordEncoder.matches(userData.getPassword(), user.getPassword())) {
                return ResponseEntity.ok("User correcto");
            } else {
                return ResponseEntity.status(401).body("Usuario o Contraseña incorrecta");
            }
        })
        .orElse(ResponseEntity.status(401).body("Usuario o contraseña incorrecta"));
    }
    
    // POST (crear user)
    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        userRepository.save(user);
        return ResponseEntity.ok("User registrado con exito");
    }
}
