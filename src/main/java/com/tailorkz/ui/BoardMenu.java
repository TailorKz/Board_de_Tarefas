package com.tailorkz.ui;

import com.tailorkz.persistence.entity.BoardEntity;

public class BoardMenu {
    private final BoardEntity entity;

    public BoardMenu(BoardEntity b) {
        this.entity = b;
    }

    public void execute() {
        System.out.printf("--- Board '%s' selecionado ---\n", entity.getName());
        System.out.println("Funcionalidades de card ainda a implementar.");
        System.out.println("Pressione enter para voltar ao menu principal.");
        new java.util.Scanner(System.in).nextLine();
    }
}