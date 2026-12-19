package com.englishapp.serieslearning.controller;

import com.englishapp.serieslearning.viewmodel.FlashcardViewModel;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/mvvm")
public class MvvmFlashcardController {

    private final List<String[]> cards = List.of(
            new String[]{"Winter is coming.", "Зима близко."},
            new String[]{"Hello", "Привет"},
            new String[]{"The game is on.", "Игра началась."},
            new String[]{"How you doin'?", "Как дела?"},
            new String[]{"Say my name.", "Назови моё имя."}
    );

    // 1. Метод для открытия HTML-страницы
    @GetMapping("/flashcard-page")
    public String showFlashcardPage() {
        return "mvvm_flashcard"; // Ищет файл templates/mvvm_flashcard.html
    }

    // 2. Метод для отдачи JSON
    @GetMapping("/card")
    @ResponseBody
    public FlashcardViewModel getCard(@RequestParam(value = "index", defaultValue = "0") int index) {
        if (index < 0) index = 0;
        if (index >= cards.size()) index = cards.size() - 1;

        String[] card = cards.get(index);
        return new FlashcardViewModel(card[0], card[1], false, index, cards.size());
    }
}