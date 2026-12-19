package com.englishapp.serieslearning.viewmodel;

/**
 * ViewModel для MVVM-паттерна.
 * Хранит состояние представления (какая карточка, перевёрнута ли она).
 */
public class FlashcardViewModel {

    private String englishText;
    private String russianText;
    private boolean flipped;
    private int currentIndex;
    private int totalCards;

    public FlashcardViewModel(String englishText, String russianText,
                              boolean flipped, int currentIndex, int totalCards) {
        this.englishText = englishText;
        this.russianText = russianText;
        this.flipped = flipped;
        this.currentIndex = currentIndex;
        this.totalCards = totalCards;
    }

    // Геттеры (без сеттеров — состояние меняется на клиенте, потом отправляется обратно)
    public String getEnglishText() { return englishText; }
    public String getRussianText() { return russianText; }
    public boolean isFlipped() { return flipped; }
    public int getCurrentIndex() { return currentIndex; }
    public int getTotalCards() { return totalCards; }
}