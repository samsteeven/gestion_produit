package com.eadl.gestion_produit.controllers;

import com.eadl.gestion_produit.dto.ProductDTO;
import com.eadl.gestion_produit.requests.CreateProductRequest;
import com.eadl.gestion_produit.services.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * Contrôleur REST pour la gestion des produits.
 * Expose les endpoints de l'API CRUD pour les produits.
 *
 * Base URL: /api/products
 */
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@CrossOrigin(origins = "*") // Permet les requêtes depuis n'importe quelle origine (à adapter en production)
public class ProductController {

    private final ProductService productService;

    /**
     * GET /api/products
     * Récupère la liste de tous les produits.
     *
     * @return 200 OK avec la liste des produits
     *
     * Exemple de réponse:
     * [
     *   {
     *     "id": 1,
     *     "nom": "Ordinateur portable",
     *     "description": "PC portable 15 pouces",
     *     "prix": 899.99,
     *     "quantiteStock": 15,
     *     "categorie": "Électronique",
     *     "actif": true,
     *     "dateCreation": "2024-01-15T10:30:00",
     *     "dateModification": "2024-01-15T10:30:00"
     *   }
     * ]
     */
    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> products = productService.getAllProducts();
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/{id}
     * Récupère un produit spécifique par son identifiant.
     *
     * @param id Identifiant du produit
     * @return 200 OK avec le produit trouvé
     *         404 NOT FOUND si le produit n'existe pas
     *
     * Exemple: GET /api/products/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        ProductDTO product = productService.getProductById(id);
        return ResponseEntity.ok(product);
    }

    /**
     * POST /api/products
     * Crée un nouveau produit.
     *
     * @param request Corps de la requête contenant les données du produit
     * @return 201 CREATED avec le produit créé
     *         400 BAD REQUEST si les données sont invalides
     *
     * Exemple de corps de requête:
     * {
     *   "nom": "Smartphone",
     *   "description": "Téléphone haut de gamme",
     *   "prix": 699.99,
     *   "quantiteStock": 50,
     *   "categorie": "Électronique",
     *   "actif": true
     * }
     */
    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@Valid @RequestBody CreateProductRequest request) {
        ProductDTO createdProduct = productService.createProduct(request);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    /**
     * PUT /api/products/{id}
     * Met à jour un produit existant.
     *
     * @param id Identifiant du produit à mettre à jour
     * @param request Corps de la requête avec les nouvelles données
     * @return 200 OK avec le produit mis à jour
     *         404 NOT FOUND si le produit n'existe pas
     *         400 BAD REQUEST si les données sont invalides
     *
     * Exemple: PUT /api/products/1
     * Corps identique à POST
     */
    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(
            @PathVariable Long id,
            @Valid @RequestBody CreateProductRequest request) {
        ProductDTO updatedProduct = productService.updateProduct(id, request);
        return ResponseEntity.ok(updatedProduct);
    }

    /**
     * DELETE /api/products/{id}
     * Supprime un produit.
     *
     * @param id Identifiant du produit à supprimer
     * @return 204 NO CONTENT si la suppression réussit
     *         404 NOT FOUND si le produit n'existe pas
     *
     * Exemple: DELETE /api/products/1
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * GET /api/products/categorie/{categorie}
     * Récupère tous les produits d'une catégorie spécifique.
     *
     * @param categorie Nom de la catégorie
     * @return 200 OK avec la liste des produits
     *
     * Exemple: GET /api/products/categorie/Électronique
     */
    @GetMapping("/categorie/{categorie}")
    public ResponseEntity<List<ProductDTO>> getProductsByCategorie(@PathVariable String categorie) {
        List<ProductDTO> products = productService.getProductsByCategorie(categorie);
        return ResponseEntity.ok(products);
    }

    /**
     * GET /api/products/actifs
     * Récupère uniquement les produits actifs.
     *
     * @return 200 OK avec la liste des produits actifs
     *
     * Exemple: GET /api/products/actifs
     */
    @GetMapping("/actifs")
    public ResponseEntity<List<ProductDTO>> getActiveProducts() {
        List<ProductDTO> products = productService.getActiveProducts();
        return ResponseEntity.ok(products);
    }
}