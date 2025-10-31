package com.example.contracts.exceptions.order;

public class MenuItemUnavailableException extends OrderException {
    public MenuItemUnavailableException(String menuItemId) {
        super("MENU_ITEM_UNAVAILABLE", "Позиция меню недоступна для заказа: " + menuItemId);
    }
}
