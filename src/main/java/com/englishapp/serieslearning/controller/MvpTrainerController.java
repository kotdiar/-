package com.englishapp.serieslearning.controller;

import com.englishapp.serieslearning.presenter.TranslationPresenter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * View для MVP-модуля
 * Вся логика делегируется TranslationPresenter.
 */
@Controller
@RequestMapping("/mvp")
public class MvpTrainerController {

    private final TranslationPresenter presenter;

    public MvpTrainerController(TranslationPresenter presenter) {
        this.presenter = presenter;
    }

    @GetMapping("/trainer")
    public String showTrainer(Model model) {
        model.addAttribute("phrase", presenter.getPhrase());
        return "mvp_trainer";
    }

    @PostMapping("/check")
    public String checkAnswer(@RequestParam("answer") String answer, Model model) {
        // View передаёт данные Presenter'у (а не в Model напрямую)
        String result = presenter.checkAnswer(answer, presenter.getCorrectAnswer());

        model.addAttribute("phrase", presenter.getPhrase());
        model.addAttribute("result", result);
        return "mvp_trainer";
    }
}