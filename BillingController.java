package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class BillingController {

    @Autowired
    private ProductRepository productRepository; // டேட்டாபேஸ் உடன் பேச இது உதவும்

    @GetMapping("/")
    public String index(Model model) {
        // 1. டேட்டாபேஸில் உள்ள அனைத்துப் பொருட்களையும் எடுக்கிறது
        List<Product> billList = productRepository.findAll();
        model.addAttribute("items", billList);

        // 2. மொத்தத் தொகையைக் கணக்கிடுகிறது
        double grandTotal = billList.stream().mapToDouble(Product::getTotal).sum();
        model.addAttribute("grandTotal", grandTotal);

        return "index";
    }

    @PostMapping("/add")
    public String addItem(@RequestParam String name, @RequestParam double price, @RequestParam int qty) {
        // 3. புதிய பொருளை உருவாக்கி டேட்டாபேஸில் சேமிக்கிறது (Save)
        productRepository.save(new Product(name, price, qty));
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteItem(@PathVariable Long id) {
        // 4. ஐடி (ID) மூலம் ஒரு பொருளை மட்டும் நீக்குகிறது
        productRepository.deleteById(id);
        return "redirect:/";
    }

    @GetMapping("/clear")
    public String clearBill() {
        // 5. டேபிள்ல இருக்கிற எல்லா டேட்டாவையும் அழிக்கிறது
        productRepository.deleteAll();
        return "redirect:/";
    }
}