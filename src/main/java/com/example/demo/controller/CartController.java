package com.example.demo.controller;

import jakarta.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttribute;

import com.example.demo.item.Account;
import com.example.demo.item.Cart;
import com.example.demo.item.CartAccount;
import com.example.demo.item.Item;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final Cart cart;
    private final HttpSession session;

    public CartController(Cart cart, HttpSession session) 
    {
    	this.session = session;
        this.cart = cart;
    }
    
    @GetMapping({"/login"})
    public String index(Model model) {
    	session.invalidate();
        return "cartLogin";
    }
    
    @GetMapping({"/logout"})
    public String logout(Model model) {
    	session.invalidate();
        return "cartLogin";
    }
    
    @PostMapping({"/login"})
    public String login(
    		@RequestParam String name) {
    	CartAccount cartAccount = new CartAccount(name);
    	session.setAttribute("ACCOUNT", cartAccount);
        return "redirect:/cart";
    }
    
    @GetMapping({"", "/"})
    public String showCart(
            @SessionAttribute(name = "ACCOUNT", required = false) Account account,
    		Model model) {
        model.addAttribute("ACCOUNT", account);
        model.addAttribute("iList", cart.getIList());

        return "cart";
    }



    @PostMapping("/add")
    public String addCart(@RequestParam String name,
                          @RequestParam Integer price) {

        cart.getIList().add(new Item(name, price));
        return "redirect:/cart";
    }

    @GetMapping("/clear")
    public String clearCart() {
        cart.getIList().clear();
        return "redirect:/cart";
    }
}



