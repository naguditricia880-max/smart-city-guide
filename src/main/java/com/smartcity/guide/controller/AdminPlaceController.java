package com.smartcity.guide.controller;

import com.smartcity.guide.model.Place;
import com.smartcity.guide.model.PlaceCategory;
import com.smartcity.guide.repository.PlaceRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.validation.BindingResult;

@Controller
public class AdminPlaceController {
    private final PlaceRepository places;

    public AdminPlaceController(PlaceRepository places) {
        this.places = places;
    }

    @GetMapping("/admin/places")
    public String list(Model model) {
        model.addAttribute("places", places.findAll());
        return "admin/places";
    }

    @GetMapping("/admin/places/new")
    public String newPlace(Model model) {
        addFormOptions(model);
        model.addAttribute("place", new Place());
        return "admin/place-form";
    }

    @GetMapping("/admin/places/{id}/edit")
    public String editPlace(@NonNull @PathVariable Long id, Model model) {
        addFormOptions(model);
        model.addAttribute("place", findPlace(id));
        return "admin/place-form";
    }

    @PostMapping("/admin/places")
    public String create(
            @Valid @NonNull @ModelAttribute("place") Place place,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            addFormOptions(model);
            return "admin/place-form";
        }
        places.save(place);
        return "redirect:/admin/places";
    }

    @PostMapping("/admin/places/{id}")
    public String update(
            @NonNull @PathVariable Long id,
            @Valid @NonNull @ModelAttribute("place") Place place,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            addFormOptions(model);
            return "admin/place-form";
        }
        Place existing = findPlace(id);
        existing.setName(place.getName());
        existing.setCategory(place.getCategory());
        existing.setCity(place.getCity());
        existing.setAddress(place.getAddress());
        existing.setDescription(place.getDescription());
        existing.setWebsite(place.getWebsite());
        existing.setImageUrl(place.getImageUrl());
        existing.setImageSourceUrl(place.getImageSourceUrl());
        existing.setPriceRange(place.getPriceRange());
        places.save(existing);
        return "redirect:/admin/places";
    }

    @PostMapping("/admin/places/{id}/delete")
    public String delete(@NonNull @PathVariable Long id) {
        places.delete(findPlace(id));
        return "redirect:/admin/places";
    }

    @SuppressWarnings("null")
    private @NonNull Place findPlace(@NonNull Long id) {
        return places.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    private void addFormOptions(Model model) {
        model.addAttribute("categories", PlaceCategory.values());
    }
}
