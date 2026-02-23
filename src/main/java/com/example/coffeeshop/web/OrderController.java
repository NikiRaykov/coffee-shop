package com.example.coffeeshop.web;

import com.example.coffeeshop.model.binding.OrderBindingModel;
import com.example.coffeeshop.model.service.OrderServiceModel;
import com.example.coffeeshop.service.OrderService;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;
    private final ModelMapper modelMapper;

    public OrderController(OrderService orderService, ModelMapper modelMapper) {
        this.orderService = orderService;
        this.modelMapper = modelMapper;
    }

    @GetMapping("/add")
    public String addOrder(){
        return "order-add";
    }


    @PostMapping("/add")
    public String addConfirm(@Valid OrderBindingModel orderBindingModel,
                           BindingResult bindingResult,
                           RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("orderBindingModel", orderBindingModel);
            redirectAttributes.addFlashAttribute("org.springframework.validation.BindingResult.orderBindingModel",
                    bindingResult);


            return "redirect:add";
        }

        // TODO Add TODB
        orderService.addOrder(modelMapper.map(orderBindingModel, OrderServiceModel.class));


        return "redirect:/";
    }

    @GetMapping("/ready/{id}")
    public String ready(@PathVariable Long id) {
        orderService.readyOrder(id);

        return "redirect:/";

    }

    @ModelAttribute("orderBindingModel")
    public OrderBindingModel orderBindingModel(){
        return new OrderBindingModel();
    }

}
