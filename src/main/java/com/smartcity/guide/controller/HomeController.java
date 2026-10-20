package com.smartcity.guide.controller;

import com.smartcity.guide.model.PlaceCategory;
import com.smartcity.guide.repository.PlaceRepository;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    private final PlaceRepository places;

    public HomeController(PlaceRepository places) {
        this.places = places;
    }

    @GetMapping("/")
    @SuppressWarnings("null")
    public String home(
            @Nullable @RequestParam(required = false) PlaceCategory category,
            @NonNull @RequestParam(required = false, defaultValue = "") String location,
            Model model) {
        boolean mbaleGuide = location.toLowerCase(java.util.Locale.ROOT).contains("mbale");
        String cityName = mbaleGuide ? "Mbale" : "Kampala";
        model.addAttribute("places", places.search(category, location.trim()));
        model.addAttribute("categories", PlaceCategory.values());
        model.addAttribute("selectedCategory", category);
        model.addAttribute("location", location);
        model.addAttribute("cityName", cityName);
        model.addAttribute("mbaleGuide", mbaleGuide);
        return "index";
    }
}
