package com.sagun.todoapp.service;
import com.sagun.todoapp.dto.ItemAddRequestDto;
import com.sagun.todoapp.dto.ItemAddResponseDto;
import com.sagun.todoapp.dto.ItemResponse;
import com.sagun.todoapp.dto.ItemUpdateDto;
import com.sagun.todoapp.entity.Item;
import com.sagun.todoapp.entity.User;
import com.sagun.todoapp.repository.ItemRepository;
import com.sagun.todoapp.repository.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
public class ItemService {

    private final UserRepository userRepository;
    private final ItemRepository itemRepository;


    public ItemService(ItemRepository itemRepository,UserRepository userRepository){
        this.itemRepository=itemRepository;
        this.userRepository=userRepository;
    }


    @Transactional(readOnly = true)
    public Page<ItemResponse> getAllItem(Pageable pageable ){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
        if(pageable.getSort().isSorted()) {
            List<String> allowedSortField = List.of("title", "description","createdAt");
            for (Sort.Order order : pageable.getSort()) {
                if (!allowedSortField.contains(order.getProperty())) {
                    throw new IllegalArgumentException("Invalid Sorting field"+order.getProperty());
                }
            }
        }
        Page<Item> byUserId = itemRepository.findByUserId(userId, pageable);
        Page<ItemResponse> map = byUserId.map(item -> new ItemResponse(item.getItemId(),item.getTitle(), item.getDescription(), item.isCompleted(), item.getCreatedAt()));
        return map;
    }

    public Item getItemById(Long id){
        return itemRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Item not found"));
    }

    public ItemAddResponseDto addItem(ItemAddRequestDto itemDto){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
         if(itemDto!=null){
             User user = userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("User not found"));
             Item item = new Item();
             item.setTitle(itemDto.title());
             item.setUser(user);
             item.setDescription(itemDto.description());
             Item save = itemRepository.save(item);
             String message = "Item Saved SuccessFully";
             return new ItemAddResponseDto(save.getItemId(),save.getTitle(),save.getDescription(),message,save.isCompleted(),save.getCreatedAt());
         }
         throw new IllegalArgumentException("Item must contain all the value");
    }


    public ItemResponse updateItem(ItemUpdateDto item){
        Item item1 = itemRepository.findById(item.itemId()).orElseThrow(()-> new EntityNotFoundException("Item not found"));
        if(item.title()!=null){
            String trimmedTitle = item.title().trim();

            if(trimmedTitle.length() < 3 || trimmedTitle.length() > 100){
                throw new IllegalArgumentException("Title must be between 3 to 100 characters");
            }
             item1.setTitle(trimmedTitle);
        }

        if(item.description().length()>1000 ){
            throw new IllegalArgumentException("Description cannot exceed 2000 characters");
        }

        if(item.completed()){
            item1.setCompleted(item.completed());
        }
        Item save = itemRepository.save(item1);
        return new ItemResponse(save.getItemId(),save.getTitle(),save.getDescription(),save.isCompleted(),save.getCreatedAt());
    }

    public void deleteItem(Long itemId){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Object principal = authentication.getPrincipal();
        Long userId = null;
        if(principal instanceof User user){
            userId = user.getId();
        }
        Item byId = itemRepository.findById(itemId).orElseThrow(()->new EntityNotFoundException("No item found"));
        if(!Objects.equals(userId, byId.getUser().getId())){
            throw new RuntimeException("Something went wrong");
        }
        itemRepository.delete(byId);
    }

}
