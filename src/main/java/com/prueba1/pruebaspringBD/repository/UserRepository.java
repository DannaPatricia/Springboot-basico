package com.prueba1.pruebaspringBD.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.prueba1.pruebaspringBD.model.User;

// ESTE ARCHIVO ES LA INTERFAZ QUE EXTENDERA EL CONTROLADOR, esto quiere decir que esta interfaz incluye
// todos aquellos metodos que se usaran para manipular o interactuar con una tabla de la BD (en este caso el usuario)
// vamos que contiene las querys escritas con una sintaxis especifica de spring data o algo asi

// En esta interfaz haremos que extienda de otra interfaz (que herede), especificando ademas el tipo de entidad,
// y el tipo de valor de su Id, en este caso long como se declaro en el modelo
// Se hace uso de la interfaz de JPARepository para HEREDAR algunos metodos (querys) como:
// userRepository.save(new User()); → crear o actualizar
// userRepository.findById(1L); → buscar por ID
// userRepository.findAll(); -> listar todos
// userRepository.deleteById(2L); → borrar por ID
public interface UserRepository extends JpaRepository<User, Long>{
    // Spring Data genera la consulta automáticamente usando JPQL o Criteria API.
    // Optional<T> -> es una clase contenedora que representa un valor que puede estar presente o no para evitar NullException
    // En lugar de usar if-else para verificar nulls y lanzar excepciones
    // Usar esta clase permite acceder a sus metodos de clase como el orElse o ifPresent 
    // para proporcionar un valor por defecto o ejecutar código solo si el valor está presente. 

    // query para encontrar un usuario por su nombre
    // Optional<User> -> una "cajita" que puede contener un objeto User o estar vacia
    Optional<User> findByUsername(String username);
}
