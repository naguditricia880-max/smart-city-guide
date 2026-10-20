package com.smartcity.guide.service;

import com.smartcity.guide.model.Place;
import com.smartcity.guide.model.PlaceCategory;
import com.smartcity.guide.repository.PlaceRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class KampalaPlaceData implements CommandLineRunner {
    private final PlaceRepository places;

    public KampalaPlaceData(PlaceRepository places) {
        this.places = places;
    }

    @Override
    public void run(String... args) {
        if (places.existsByCityIgnoreCase("Kampala")) {
            return;
        }

        List<Place> starterPlaces = List.of(
                place("Cafe Javas - Kira Road", PlaceCategory.RESTAURANT, "Kampala",
                        "Kira Road, Kamwokya",
                        "A popular all-day cafe and casual restaurant serving breakfast, coffee, burgers, "
                                + "grills and desserts. A convenient stop near the Kira Road and Acacia area.",
                        "https://www.cafejavas.co.ug/", "UGX 20,000-70,000 per person (estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7c/Ground_Nuts_stew_with_Matooke%2C_Sweet_potatoes_and_Nakati.jpg/960px-Ground_Nuts_stew_with_Matooke%2C_Sweet_potatoes_and_Nakati.jpg",
                        "https://commons.wikimedia.org/wiki/File:Ground_Nuts_stew_with_Matooke,_Sweet_potatoes_and_Nakati.jpg"),
                place("2K Restaurant", PlaceCategory.RESTAURANT, "Kampala",
                        "Bugolobi, Kampala",
                        "A long-running Indian restaurant known for North Indian dishes, curries, tandoori "
                                + "specialties and a broad vegetarian selection. Check current opening hours before visiting.",
                        "https://www.google.com/maps/search/?api=1&query=2K+Restaurant+Bugolobi+Kampala",
                        "UGX 35,000-100,000 per person (estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/d/d4/Ladies_serving_food.jpg/960px-Ladies_serving_food.jpg",
                        "https://commons.wikimedia.org/wiki/File:Ladies_serving_food.jpg"),
                place("The Lawns", PlaceCategory.RESTAURANT, "Kampala",
                        "Kololo, Kampala",
                        "A garden restaurant and leisure venue in Kololo with outdoor seating and a relaxed "
                                + "setting for meals and social gatherings. Confirm reservations and current menu prices directly.",
                        "https://www.google.com/maps/search/?api=1&query=The+Lawns+Kampala",
                        "UGX 40,000-120,000 per person (estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/7/78/Chef_Tom_Wandera_at_work.jpg",
                        "https://commons.wikimedia.org/wiki/File:Chef_Tom_Wandera_at_work.jpg"),
                place("Kampala Serena Hotel", PlaceCategory.HOTEL, "Kampala",
                        "Kintu Road, Nakasero",
                        "A five-star city hotel set in landscaped gardens near central Kampala. The hotel lists "
                                + "186 rooms and suites, several dining options, a swimming pool, spa and conference facilities.",
                        "https://www.serenahotels.com/kampala", "UGX 900,000-2,500,000 per room/night (estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/a/a4/Kampala_Serena_Hotel.jpg/960px-Kampala_Serena_Hotel.jpg",
                        "https://commons.wikimedia.org/wiki/File:Kampala_Serena_Hotel.jpg"),
                place("Mestil Hotel & Residences", PlaceCategory.HOTEL, "Kampala",
                        "20 Barracks Drive, Nsambya",
                        "An all-suite hotel and residence on Nsambya Hill, suited to longer stays, families "
                                + "and business travellers. The property highlights self-contained accommodation and city views.",
                        "https://www.mestilhotels.com/", "UGX 500,000-1,500,000 per room/night (estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/4/40/Kampala_sunset_20221101.jpg/960px-Kampala_sunset_20221101.jpg",
                        "https://commons.wikimedia.org/wiki/File:Kampala_sunset_20221101.jpg"),
                place("Uganda Museum", PlaceCategory.ATTRACTION, "Kampala",
                        "Plot 5 Kira Road, Kamwokya",
                        "Uganda's national museum presents exhibits on the country's cultural heritage, "
                                + "archaeology, history, natural history and traditional life. Allow time to explore the galleries.",
                        "https://www.google.com/maps/search/?api=1&query=Uganda+Museum+Kampala",
                        "UGX 10,000-50,000 per visitor (estimate; check current admission)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7b/Uganda_Museum%2C_kampala.jpg/960px-Uganda_Museum%2C_kampala.jpg",
                        "https://commons.wikimedia.org/wiki/File:Uganda_Museum,_kampala.jpg"),
                place("Ndere Cultural Centre", PlaceCategory.ATTRACTION, "Kampala",
                        "Ntinda, Kisasi Road",
                        "A cultural centre known for performances of Ugandan music, dance and storytelling. "
                                + "Performance schedules and ticket packages vary, so check with the venue before travelling.",
                        "https://www.ndere.com/", "UGX 30,000-150,000 per visitor (estimate; varies by show)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/4/43/Ndere_Sherehe_Show_at_Ndere_Centre.jpg/960px-Ndere_Sherehe_Show_at_Ndere_Centre.jpg",
                        "https://commons.wikimedia.org/wiki/File:Ndere_Sherehe_Show_at_Ndere_Centre.jpg"),
                place("Kasubi Tombs", PlaceCategory.ATTRACTION, "Kampala",
                        "Kasubi, Kampala",
                        "A UNESCO World Heritage Site and important spiritual centre for the Baganda. "
                                + "The royal burial grounds preserve living cultural practices and traditional Ganda architecture.",
                        "https://whc.unesco.org/en/list/1022/",
                        "UGX 10,000-50,000 per visitor (estimate; confirm access and fees)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/7/76/Kampala_Kasubi_Tombs.jpg/960px-Kampala_Kasubi_Tombs.jpg",
                        "https://commons.wikimedia.org/wiki/File:Kampala_Kasubi_Tombs.jpg"),
                place("Bahai House of Worship", PlaceCategory.ATTRACTION, "Kampala",
                        "Kikaya Hill, Kampala",
                        "The African Bahai House of Worship stands on Kikaya Hill amid landscaped grounds. "
                                + "Visitors can enjoy the gardens and quiet surroundings; observe the site's worship and visitor guidance.",
                        "https://www.google.com/maps/search/?api=1&query=Bahai+Temple+Kampala",
                        "Free entry; donations and transport are extra (confirm visiting hours)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/e/ed/Bahai_Temple%2C_Kikaya%2C_Kampala%2C_Uganda.jpg/960px-Bahai_Temple%2C_Kikaya%2C_Kampala%2C_Uganda.jpg",
                        "https://commons.wikimedia.org/wiki/File:Bahai_Temple,_Kikaya,_Kampala,_Uganda.jpg"));
        places.saveAll(starterPlaces);
    }

    private Place place(
            String name,
            PlaceCategory category,
            String city,
            String address,
            String description,
            String website,
            String priceRange,
            String imageUrl,
            String imageSourceUrl) {
        Place place = new Place();
        place.setName(name);
        place.setCategory(category);
        place.setCity(city);
        place.setAddress(address);
        place.setDescription(description);
        place.setWebsite(website);
        place.setPriceRange(priceRange);
        place.setImageUrl(imageUrl);
        place.setImageSourceUrl(imageSourceUrl);
        return place;
    }
}
