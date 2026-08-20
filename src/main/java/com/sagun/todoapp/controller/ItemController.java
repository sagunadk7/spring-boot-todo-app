package com.sagun.todoapp.controller;

import com.sagun.todoapp.dto.ItemAddRequestDto;
import com.sagun.todoapp.dto.ItemAddResponseDto;
import com.sagun.todoapp.dto.ItemResponse;
import com.sagun.todoapp.dto.ItemUpdateDto;
import com.sagun.todoapp.entity.Item;
import com.sagun.todoapp.service.ItemService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/items")
public class ItemController {

    private final ItemService service;

    public ItemController(ItemService service) {
        this.service = service;
    }

    @GetMapping("/user")
    public ResponseEntity<Page<ItemResponse>> getUserItem(Pageable pageable){
        return ResponseEntity.ok(service.getAllItem(pageable));
    }

    @PatchMapping("/user")
    public ResponseEntity<ItemResponse> patchItem(@RequestBody ItemUpdateDto item){
        return ResponseEntity.ok(service.updateItem(item));
    }


    @PostMapping("/user")
    public ResponseEntity<ItemAddResponseDto> addItem(@RequestBody ItemAddRequestDto itemDto){
        return ResponseEntity.ok(service.addItem(itemDto));
    }

    @DeleteMapping("/user/{itemId}")
    public ResponseEntity<?> deleteItem (@PathVariable Long itemId){
        service.deleteItem(itemId);
        return ResponseEntity.ok().build();
    }

}
