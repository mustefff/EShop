package com.eshop.controller;

import com.eshop.model.*;
import com.eshop.repository.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.IanaLinkRelations;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;

@RestController
@RequestMapping("/api")
@Tag(name = "E-shop API", description = "Simple E-shop REST Level 3 API")
public class EshopController {
    
    @Autowired private UserRepository userRepository;
    @Autowired private CategoryRepository categoryRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private OrderRepository orderRepository;
    
    // === USERS ===
    @GetMapping("/users")
    public CollectionModel<EntityModel<User>> getAllUsers() {
        List<EntityModel<User>> users = userRepository.findAll().stream()
                .map(user -> EntityModel.of(user)
                        // Ajoute le lien "self" pour cet utilisateur
                        .add(linkTo(methodOn(EshopController.class).getUserById(user.getId())).withSelfRel())
                        // Ajoute le lien "users" pour retourner à la liste
                        .add(linkTo(methodOn(EshopController.class).getAllUsers()).withRel("users")))
                .collect(Collectors.toList());

        return CollectionModel.of(users)
                // Ajoute le lien "self" pour la collection complète
                .add(linkTo(methodOn(EshopController.class).getAllUsers()).withSelfRel());
    }
    
    @GetMapping("/users/{id}")
    @Operation(summary = "Get user by ID")
    public ResponseEntity<EntityModel<User>> getUserById(@PathVariable Long id) {
        return userRepository.findById(id)
                .map(user -> EntityModel.of(user)
                    .add(linkTo(methodOn(EshopController.class).getUserById(user.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllUsers()).withRel("users")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/users")
    @Operation(summary = "Create new user")
    public ResponseEntity<EntityModel<User>> createUser(@Valid @RequestBody User user) {
        User savedUser = userRepository.save(user);
        EntityModel<User> userModel = EntityModel.of(savedUser)
                .add(linkTo(methodOn(EshopController.class).getUserById(savedUser.getId())).withSelfRel())
                .add(linkTo(methodOn(EshopController.class).getAllUsers()).withRel("users"));
        
        return ResponseEntity.created(userModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(userModel);
    }
    
    // === CATEGORIES ===
    @GetMapping("/categories")
    @Operation(summary = "Get all categories")
    public CollectionModel<EntityModel<Category>> getAllCategories() {
        List<EntityModel<Category>> categories = categoryRepository.findAll().stream()
                .map(category -> EntityModel.of(category)
                    .add(linkTo(methodOn(EshopController.class).getCategoryById(category.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllCategories()).withRel("categories")))
                .collect(Collectors.toList());
        
        return CollectionModel.of(categories)
                .add(linkTo(methodOn(EshopController.class).getAllCategories()).withSelfRel());
    }
    
    @GetMapping("/categories/{id}")
    @Operation(summary = "Get category by ID")
    public ResponseEntity<EntityModel<Category>> getCategoryById(@PathVariable Long id) {
        return categoryRepository.findById(id)
                .map(category -> EntityModel.of(category)
                    .add(linkTo(methodOn(EshopController.class).getCategoryById(category.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllCategories()).withRel("categories")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/categories")
    @Operation(summary = "Create new category")
    public ResponseEntity<EntityModel<Category>> createCategory(@Valid @RequestBody Category category) {
        Category savedCategory = categoryRepository.save(category);
        EntityModel<Category> categoryModel = EntityModel.of(savedCategory)
                .add(linkTo(methodOn(EshopController.class).getCategoryById(savedCategory.getId())).withSelfRel())
                .add(linkTo(methodOn(EshopController.class).getAllCategories()).withRel("categories"));
        
        return ResponseEntity.created(categoryModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(categoryModel);
    }
    
    // === PRODUCTS ===
    @GetMapping("/products")
    @Operation(summary = "Get all products")
    public CollectionModel<EntityModel<Product>> getAllProducts() {
        List<EntityModel<Product>> products = productRepository.findAll().stream()
                .map(product -> EntityModel.of(product)
                    .add(linkTo(methodOn(EshopController.class).getProductById(product.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllProducts()).withRel("products")))
                .collect(Collectors.toList());
        
        return CollectionModel.of(products)
                .add(linkTo(methodOn(EshopController.class).getAllProducts()).withSelfRel());
    }
    
    @GetMapping("/products/{id}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<EntityModel<Product>> getProductById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(product -> EntityModel.of(product)
                    .add(linkTo(methodOn(EshopController.class).getProductById(product.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllProducts()).withRel("products")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/products")
    @Operation(summary = "Create new product")
    public ResponseEntity<EntityModel<Product>> createProduct(@Valid @RequestBody Product product) {
        Product savedProduct = productRepository.save(product);
        EntityModel<Product> productModel = EntityModel.of(savedProduct)
                .add(linkTo(methodOn(EshopController.class).getProductById(savedProduct.getId())).withSelfRel())
                .add(linkTo(methodOn(EshopController.class).getAllProducts()).withRel("products"));
        
        return ResponseEntity.created(productModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(productModel);
    }
    
    // === ORDERS ===
    @GetMapping("/orders")
    @Operation(summary = "Get all orders")
    public CollectionModel<EntityModel<Order>> getAllOrders() {
        List<EntityModel<Order>> orders = orderRepository.findAll().stream()
                .map(order -> EntityModel.of(order)
                    .add(linkTo(methodOn(EshopController.class).getOrderById(order.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllOrders()).withRel("orders")))
                .collect(Collectors.toList());
        
        return CollectionModel.of(orders)
                .add(linkTo(methodOn(EshopController.class).getAllOrders()).withSelfRel());
    }
    
    @GetMapping("/orders/{id}")
    @Operation(summary = "Get order by ID")
    public ResponseEntity<EntityModel<Order>> getOrderById(@PathVariable Long id) {
        return orderRepository.findById(id)
                .map(order -> EntityModel.of(order)
                    .add(linkTo(methodOn(EshopController.class).getOrderById(order.getId())).withSelfRel())
                    .add(linkTo(methodOn(EshopController.class).getAllOrders()).withRel("orders")))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping("/orders")
    @Operation(summary = "Create new order")
    public ResponseEntity<EntityModel<Order>> createOrder(@Valid @RequestBody Order order) {
        Order savedOrder = orderRepository.save(order);
        EntityModel<Order> orderModel = EntityModel.of(savedOrder)
                .add(linkTo(methodOn(EshopController.class).getOrderById(savedOrder.getId())).withSelfRel())
                .add(linkTo(methodOn(EshopController.class).getAllOrders()).withRel("orders"));
        
        return ResponseEntity.created(orderModel.getRequiredLink(IanaLinkRelations.SELF).toUri())
                .body(orderModel);
    }
}
