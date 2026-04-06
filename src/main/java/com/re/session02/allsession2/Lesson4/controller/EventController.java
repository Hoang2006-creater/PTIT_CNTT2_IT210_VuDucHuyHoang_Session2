package com.re.session02.allsession2.Lesson4.controller;

// EventController.java
@Controller
public class EventController {

    @GetMapping("/events/search")
    public String search(@RequestParam(required = false, defaultValue = "") String keyword,
                         Model model) {
        List<Event> results = new ArrayList<>();
        results.add(new Event(1, "Hội thảo Spring Framework 2026",
                "2026-06-15", 250000.0, 50));
        results.add(new Event(2, "Workshop <script>alert('xss')</script>",
                "2026-07-20", 0.0, 0));
        results.add(new Event(3, "Tech Summit Hà Nội",
                "2026-08-10", 1500000.0, 200));

        List<Event> filtered = results.stream()
                .filter(e -> e.getName().toLowerCase().contains(keyword.toLowerCase()))
                .collect(Collectors.toList());

        model.addAttribute("events", filtered);
        model.addAttribute("keyword", keyword);
        model.addAttribute("totalFound", filtered.size());
        return "events/search";
    }
}
