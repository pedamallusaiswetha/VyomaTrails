package com.example.demo;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TravelController {

    private final Map<String, List<Map<String, String>>> gemsDB = new HashMap<>();
    private final Map<String, List<Map<String, String>>> foodDB = new HashMap<>();

    public TravelController() {
        initData();
    }

    private void initData() {
        // Format: City, "Place1,Place2,Place3,Place4", "Food1,Food2,Food3"
        addCity("andhra pradesh", "Vijayawada Temple,Visakhapatnam Beach,Araku Valley,Amaravati", "Pulihora,Ariselu,Pootharekulu");
        addCity("telangana", "Charminar,Golconda Fort,Hussain Sagar,Ramoji Film City", "Biryani,Double ka Meetha,Irani Chai");
        addCity("kerala", "Munnar,Alleppey,Wayanad,Thekkady", "Sadya,Appam,Puttu");
        addCity("tamil nadu", "Ooty,Kodaikanal,Marina Beach,Mahabalipuram", "Pongal,Vada,Idli");
        addCity("maharashtra", "Shaniwar Wada,Gateway of India,Ajanta Caves,Lonavala", "Misal Pav,Puran Poli,Vada Pav");
        addCity("karnataka", "Mysore Palace,Hampi,Coorg,Bangalore Palace", "Bisi Bele Bath,Mysore Pak,Masala Dosa");
        addCity("goa", "Baga Beach,Dudhsagar Falls,Basilica of Bom Jesus,Palolem Beach", "Fish Curry,Bebinca,Poi");
        addCity("rajasthan", "Amer Fort,City Palace,Mehrangarh Fort,Jaisalmer Fort", "Dal Baati Churma,Ghevar,Ker Sangri");
        addCity("punjab", "Golden Temple,Jallianwala Bagh,Wagah Border,Rock Garden", "Makki di Roti,Sarson da Saag,Amritsari Kulcha");
        addCity("west bengal", "Victoria Memorial,Howrah Bridge,Sundarbans,Darjeeling", "Rasgulla,Sandesh,Mishti Doi");
        addCity("gujarat", "Statue of Unity,Sabarmati Ashram,Rann of Kutch,Gir National Park", "Dhokla,Thepla,Khandvi");
        addCity("himachal pradesh", "Shimla,Manali,Rohtang Pass,Dharamshala", "Siddu,Dham,Babru");
        addCity("uttarakhand", "Rishikesh,Nainital,Mussoorie,Haridwar", "Aloo Gutke,Bal Mithai,Singori");
        addCity("uttar pradesh", "Taj Mahal,Varanasi Ghats,Lucknow Residency,Agra Fort", "Lucknawi Biryani,Petha,Tunday Kabab");
        addCity("jammu and kashmir", "Dal Lake,Gulmarg,Sonamarg,Pahalgam", "Rogan Josh,Kahwa,Wazwan");
        addCity("odisha", "Konark Sun Temple,Puri Beach,Chilika Lake,Udayagiri Caves", "Dalma,Chhena Poda,Santula");
        addCity("bihar", "Bodh Gaya,Golghar,Nalanda,Vaishali", "Litti Chokha,Sattu Paratha,Khaja");
        addCity("assam", "Kaziranga,Kamakhya Temple,Manas Park,Majuli", "Masor Tenga,Pitha,Khar");
        addCity("madhya pradesh", "Khajuraho,Sanchi Stupa,Ujjain,Pachmarhi", "Poha,Dal Bafla,Bhutte Ki Kees");
        addCity("haryana", "Kurukshetra,Sultanpur,Pinjore Gardens,Panipat", "Bajra Khichdi,Kadhi,Singri Ki Sabzi");
        addCity("chhattisgarh", "Chitrakoot Falls,Sirpur,Bastar,Mainpat", "Chilla,Muthiya,Fara");
        addCity("jharkhand", "Deoghar,Hundru Falls,Baidyanath Temple,Dalma Hills", "Dhuska,Pittha,Handia");
        addCity("nagaland", "Kohima,Dimapur,Dzukou Valley,Khonoma", "Smoked Pork,Bamboo Shoot,Galho");
        addCity("manipur", "Imphal,Loktak Lake,Kangla Fort,Keibul Lamjao", "Eromba,Kangshoi,Singju");
        addCity("mizoram", "Aizawl,Phawngpui,Reiek,Vantawng Falls", "Bai,Sawhchiar,Vawksa Rep");
        addCity("meghalaya", "Shillong,Dawki,Cherrapunji,Nohkalikai Falls", "Jadoh,Nakham Bitchi,Dohneiiong");
        addCity("tripura", "Ujjayanta Palace,Neermahal,Unakoti,Sepahijala", "Mui Borok,Chakhwi,Kasoi Bwtwi");
        addCity("sikkim", "Gangtok,Tsomgo Lake,Nathula Pass,Yumthang Valley", "Momos,Thukpa,Phagshapa");
    }

    private void addCity(String city, String gems, String food) {
        List<Map<String, String>> gList = new ArrayList<>();
        for (String g : gems.split(",")) gList.add(create(g.trim(), "Must visit place"));
        gemsDB.put(city, gList);

        List<Map<String, String>> fList = new ArrayList<>();
        for (String f : food.split(",")) fList.add(create(f.trim(), "Local delicacy"));
        foodDB.put(city, fList);
    }

    @GetMapping("/search")
    public Map<String, Object> getRadiusData(@RequestParam String query) {
        String q = query.toLowerCase().trim();
        Map<String, Object> response = new HashMap<>();
        
        if (gemsDB.containsKey(q)) {
            response.put("gems", gemsDB.get(q));
            response.put("food", foodDB.get(q));
        } else {
            response.put("gems", Collections.singletonList(create("City Not Found", "Try another location")));
            response.put("food", Collections.singletonList(create("N/A", "N/A")));
        }
        return response;
    }

    private Map<String, String> create(String n, String d) {
        Map<String, String> m = new HashMap<>();
        m.put("name", n);
        m.put("desc", d);
        return m;
    }
}