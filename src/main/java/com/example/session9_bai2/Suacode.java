//package com.example.session9_bai2;
//
//@GetMapping("/home")
//public String homePage(
//        @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
//        Model model) {
//
//    if ("Khách lạ".equals(guestName)) {
//        model.addAttribute("msg", "Chào khách lạ!");
//    } else {
//        model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
//    }
//
//    return "home-page";
//}
