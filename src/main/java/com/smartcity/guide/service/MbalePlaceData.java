package com.smartcity.guide.service;

import com.smartcity.guide.model.Place;
import com.smartcity.guide.model.PlaceCategory;
import com.smartcity.guide.repository.PlaceRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MbalePlaceData implements CommandLineRunner {
    private final PlaceRepository places;

    public MbalePlaceData(PlaceRepository places) {
        this.places = places;
    }

    @Override
    public void run(String... args) {
        if (places.existsByCityIgnoreCase("Mbale")) {
            return;
        }

        places.saveAll(List.of(
                place("Endiro Coffee Mbale", PlaceCategory.RESTAURANT, "Mbale",
                        "39-41 Republic Street, central Mbale",
                        "A centrally located coffee shop listed on Republic Street. A useful stop for locally "
                                + "grown Arabica and a break while exploring the city; check current hours and menu before visiting.",
                        "https://www.google.com/maps/search/?api=1&query=Endiro+Coffee+Mbale",
                        "UGX 10,000-35,000 per person (planning estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg/960px-Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg",
                        "https://commons.wikimedia.org/wiki/File:Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg"),
                place("Truffles Aroma Cafe", PlaceCategory.RESTAURANT, "Mbale",
                        "North Road, central Mbale",
                        "A cafe listed on North Road in the city centre. Consider it for a casual coffee or cafe stop; "
                                + "the menu, opening hours and availability should be confirmed locally.",
                        "https://www.google.com/maps/search/?api=1&query=Truffles+Aroma+Cafe+Mbale",
                        "UGX 10,000-40,000 per person (planning estimate)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/7/7c/Ground_Nuts_stew_with_Matooke%2C_Sweet_potatoes_and_Nakati.jpg/960px-Ground_Nuts_stew_with_Matooke%2C_Sweet_potatoes_and_Nakati.jpg",
                        "https://commons.wikimedia.org/wiki/File:Ground_Nuts_stew_with_Matooke,_Sweet_potatoes_and_Nakati.jpg"),
                place("Masaaba Restaurant", PlaceCategory.RESTAURANT, "Mbale",
                        "Mount Elgon Hotel, Plot 30 Masaba Road",
                        "A garden-facing restaurant at Mount Elgon Hotel & Spa serving Ugandan and international "
                                + "dishes, including continental, Indian and Asian-inspired options. Walk-in dining is available; "
                                + "contact the venue to check service and menu prices.",
                        "https://www.mtelgonhotelandspa.com/restaurant-mbale/",
                        "UGX 25,000-80,000 per person (planning estimate)",
                        "https://www.mtelgonhotelandspa.com/wp-content/uploads/2026/08/masaaba-restaurant-breakfast-setting-700x540.jpg",
                        "https://www.mtelgonhotelandspa.com/restaurant-mbale/"),
                place("Mount Elgon Hotel & Spa", PlaceCategory.HOTEL, "Mbale",
                        "Plot 30 Masaba Road, near the central business district",
                        "A restored 1950s heritage hotel with 65 rooms, garden and courtyard, an outdoor pool, "
                                + "Kwetu Spa, two bars and Masaaba Restaurant. Deluxe rooms and executive suites include "
                                + "breakfast; the hotel provides current rates by enquiry.",
                        "https://www.mtelgonhotelandspa.com/",
                        "Room rates by enquiry; confirm current price with the hotel",
                        "https://www.mtelgonhotelandspa.com/wp-content/uploads/2026/08/deluxe-room-seating-and-desk-1536x1024.jpg",
                        "https://www.mtelgonhotelandspa.com/"),
                place("Mbale Resort Hotel", PlaceCategory.HOTEL, "Mbale",
                        "50 Bungokho Road",
                        "A full-service hotel in Mbale listed on Bungokho Road. The regional hotel guide identifies "
                                + "it as an option with accommodation, dining, conference and wellness facilities; contact the "
                                + "property to verify current facilities, availability and room rates.",
                        "https://www.google.com/maps/search/?api=1&query=Mbale+Resort+Hotel",
                        "Room rates by enquiry; confirm current price with the hotel",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg/960px-Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg",
                        "https://commons.wikimedia.org/wiki/File:Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg"),
                place("Wanale Ridge and Wanale Falls", PlaceCategory.ATTRACTION, "Mbale",
                        "Wanale, on the outskirts of Mbale",
                        "A nearby community hiking area with steep green slopes, waterfalls, caves and wide views "
                                + "back over Mbale. Routes can be rough and slippery after rain; arrange a local guide, wear "
                                + "grippy footwear and allow half a day or more.",
                        "https://www.mtelgonhotelandspa.com/wanale-ridge/",
                        "UGX 20,000-100,000 per visitor (guide/transport planning estimate; confirm locally)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/e/e2/Wanale_hill.jpg/960px-Wanale_hill.jpg",
                        "https://commons.wikimedia.org/wiki/File:Wanale_hill.jpg"),
                place("Mount Elgon National Park", PlaceCategory.ATTRACTION, "Mbale",
                        "Budadiri and Kapkwai trail areas, Mount Elgon region",
                        "A protected extinct-volcano landscape with montane forest, waterfalls, caves, moorland "
                                + "and more than 300 recorded bird species. Options range from shorter forest walks to "
                                + "multi-day treks toward Wagagai Peak (4,321 m). Park entry, guides and trekking costs vary; "
                                + "confirm current arrangements with Uganda Wildlife Authority.",
                        "https://www.ugandawildlife.org/national-parks/mount-elgon-national-park/",
                        "Park entry and guided trek fees vary; confirm current UWA rates",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bc/Mount_Elgon-1.jpg/960px-Mount_Elgon-1.jpg",
                        "https://commons.wikimedia.org/wiki/File:Mount_Elgon-1.jpg"),
                place("Sipi Falls (regional day trip)", PlaceCategory.ATTRACTION, "Mbale",
                        "Sipi, Kapchorwa District — outside Mbale",
                        "Three main waterfalls on the Mount Elgon slopes near Kapchorwa, reached by road via "
                                + "Mbale. Local guided walks connect the falls; coffee visits and other booked activities can "
                                + "make this a full-day outing. Trails are steep and can become slippery in rain, so agree "
                                + "the route and guide before setting out.",
                        "https://www.mtelgonhotelandspa.com/sipi-falls-guide/",
                        "UGX 30,000-150,000 per visitor (guide/activity planning estimate; transport extra)",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/9/98/Sipi_Falls%2C_Uganda.jpg/960px-Sipi_Falls%2C_Uganda.jpg",
                        "https://commons.wikimedia.org/wiki/File:Sipi_Falls,_Uganda.jpg"),
                place("Bamasaaba Culture and Imbalu", PlaceCategory.ATTRACTION, "Mbale",
                        "Mbale and the Mount Elgon foothills",
                        "Learn about Bamasaaba heritage, local food such as malewa and the cultural importance "
                                + "of Mount Elgon, locally known as Masaba. Imbalu is a living community initiation tradition "
                                + "held in even-numbered years; dates and visitor access must be confirmed with local hosts, "
                                + "and photography should follow community guidance.",
                        "https://www.ugandawildlife.org/national-parks/mount-elgon-national-park/",
                        "Community activity costs vary; agree arrangements with a local host",
                        "https://upload.wikimedia.org/wikipedia/commons/thumb/b/bb/Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg/960px-Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg",
                        "https://commons.wikimedia.org/wiki/File:Drive_through_Mbale_town_IMG_0600_Drive_through_Mbale_town.jpg")));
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
