// Cách 1: Dùng required = false + xử lý thủ công
@GetMapping("/home")
public String home(
        @CookieValue(value = "guest_name", required = false) String guestName,
        Model model) {

    if (guestName == null) {
        guestName = "Khách lạ";
    }

    model.addAttribute("message", "Chào mừng " + guestName);

    return "home-page";
}

// Cách 2 (TỐT NHẤT): Dùng defaultValue
@GetMapping("/home")
public String home(
        @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
        Model model) {

    model.addAttribute("message", "Chào mừng " + guestName);

    return "home-page";
}