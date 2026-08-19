package com.sagun.todoapp.service;
import com.sagun.todoapp.entity.Item;
import com.sagun.todoapp.repository.ItemRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    public ItemRepository itemRepository;

    public ItemService(ItemRepository itemRepository){
        this.itemRepository=itemRepository;
    }

    public List<Item> getAllItem(){
        return itemRepository.findAll();
    }

    public Item getItemById(Long id){
        return itemRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Item not found"));
    }

    public Item addItem(Item item){
        return itemRepository.save(item);
    }


    public Item updateItem(Long itemId, String title, String description){
        Item item = itemRepository.findById(itemId).orElseThrow(()-> new EntityNotFoundException("Item not found"));
        if(item.title)
    }

}
