package com.englishapp.serieslearning.presenter;

import org.springframework.stereotype.Component;

/**
 * Presenter для MVP-паттерна.
 * View не знает о Model, всё идёт через Presenter.
 */
@Component
public class TranslationPresenter {

    /**
     * Обрабатывает ответ пользователя.
     * @param userAnswer — то, что ввёл пользователь
     * @param correctAnswer — правильный перевод
     * @return сообщение для View
     */
    public String checkAnswer(String userAnswer, String correctAnswer) {
        if (userAnswer == null || userAnswer.trim().isEmpty()) {
            return "Введите ответ!";
        }

        if (userAnswer.trim().equalsIgnoreCase(correctAnswer.trim())) {
            return "✅ Верно! +10 баллов";
        } else {
            return "❌ Неверно. Правильный ответ: " + correctAnswer;
        }
    }

    /**
     * Возвращает следующую фразу (в реальном проекте — из БД через Model).
     */
    public String getPhrase() {
        return "Winter is coming.";
    }

    /**
     * Возвращает правильный перевод текущей фразы.
     */
    public String getCorrectAnswer() {
        return "Зима близко.";
    }
}