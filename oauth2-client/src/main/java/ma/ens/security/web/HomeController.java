package ma.ens.security.web;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Connexion sécurisée");
        return "index";
    }

    @GetMapping("/profile")
    public String profile(Model model, @AuthenticationPrincipal OAuth2User user) {
        String fullName = readAttribute(user, "name", "Utilisateur Google");
        String email = readAttribute(user, "email", "Email non disponible");
        String picture = readAttribute(user, "picture", "https://www.gravatar.com/avatar?d=mp&s=200");
        String givenName = readAttribute(user, "given_name", fullName);
        String locale = readAttribute(user, "locale", "Non renseignée");

        model.addAttribute("name", fullName);
        model.addAttribute("email", email);
        model.addAttribute("picture", picture);
        model.addAttribute("givenName", givenName);
        model.addAttribute("locale", locale);
        model.addAttribute("profileComplete", !"Email non disponible".equals(email));

        return "profile";
    }

    private String readAttribute(OAuth2User user, String key, String defaultValue) {
        Object value = user.getAttribute(key);
        if (value == null) {
            return defaultValue;
        }
        String text = value.toString().trim();
        return text.isEmpty() ? defaultValue : text;
    }
}
