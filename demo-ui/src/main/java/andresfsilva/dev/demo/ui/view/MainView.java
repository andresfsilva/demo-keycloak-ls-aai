package andresfsilva.dev.demo.ui.view;

import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.spring.annotation.UIScope;
import jakarta.annotation.security.PermitAll;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.OAuth2AuthenticatedPrincipal;

@Route("")
@UIScope
@PermitAll
public class MainView extends VerticalLayout {

    public MainView() {
        String welcomeMessage = "Welcome to the demo UI, " + getUser() + "!";
        H1 title = new H1(welcomeMessage);
        add(title);
        setSizeFull();
    }

    private static String getUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        OAuth2AuthenticatedPrincipal principal = (OAuth2AuthenticatedPrincipal) authentication.getPrincipal();
        return principal.getAttribute("name");
    }
}
