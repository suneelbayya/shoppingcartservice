package ecommerce.springboot.microservice.shoppingcartservice.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/shoppingcartservice")
public class ShoppingCartController {

    @PostMapping("/addToCart")
    public String addToCart() {
        return "Item added to cart successfully";
    }

    @GetMapping("/fetchCartItems")
    public String fetchCartItems() {
        return "Fetched all cart items successfully";
    }
}
