package com.example.contracts.exceptions.order;

public class MenuItemNotFoundException extends OrderException {
    public MenuItemNotFoundException(String menuItemId) {
        super("MENU_ITEM_NOT_FOUND", "Позиция меню не найдена: " + menuItemId);
    }
}
