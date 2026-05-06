package com.zharhouse;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class CollectionController {

    private final CollectiblesManager manager;

    public CollectionController() {

        manager = new CollectiblesManager();

        manager.loadFromCSV("collection_Russian.csv");
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @ResponseBody
    @GetMapping("/collectibles")
    public List<Collectible> getAllCollectibles() {

        return manager.getAllCollectibles();
    }

    @ResponseBody
    @GetMapping("/statistics")
    public String getStatistics() {

        return YearEstimate.statistics(manager.getAllCollectibles());
    }
}