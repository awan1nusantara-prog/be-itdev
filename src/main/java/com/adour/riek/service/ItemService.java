package com.adour.riek.service;

import com.adour.riek.dto.ItemDTO;

import java.util.List;

/*
 * @author {Open Class Programming}
 * Abdur Rahman Wahid - X-Sari
 * +62 813 8522 9903
 * Created 13/08/2026 - 14:35
 */
public interface ItemService {
    ItemDTO createItem(ItemDTO itemDTO);
    List<ItemDTO> getAllItems();
    ItemDTO getItemById(Long id);
    ItemDTO updateItemById(Long id, ItemDTO itemDTO);
    void deleteItem(Long id);
}
