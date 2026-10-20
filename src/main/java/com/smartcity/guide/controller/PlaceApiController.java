package com.smartcity.guide.controller;

import com.smartcity.guide.model.Place;
import com.smartcity.guide.model.PlaceCategory;
import com.smartcity.guide.repository.PlaceRepository;
import java.util.List;
import org.springframework.lang.NonNull;
import org.springframework.lang.Nullable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/places")
public class PlaceApiController {
    private final PlaceRepository places;

    public PlaceApiController(PlaceRepository places) {
        this.places = places;
    }

    @GetMapping
    @SuppressWarnings("null")
    public List<Place> search(
            @Nullable @RequestParam(required = false) PlaceCategory category,
            @NonNull @RequestParam(required = false, defaultValue = "") String location) {
        return places.search(category, location.trim());
    }
}
