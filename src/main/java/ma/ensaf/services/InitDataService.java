package ma.ensaf.services;

import ma.ensaf.entities.Role;
import ma.ensaf.entities.User;
import ma.ensaf.repositories.RoleRepository;
import ma.ensaf.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;

@Service
public class InitDataService implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si les données existent déjà
        if (roleRepository.count() == 0) {
            // Créer les rôles
            Role adminRole = new Role("ADMIN");
            Role pharmacienRole = new Role("PHARMACIEN");
            Role caissierRole = new Role("CAISSIER");
            Role clientRole = new Role("CLIENT");

            roleRepository.saveAll(Arrays.asList(adminRole, pharmacienRole, caissierRole, clientRole));

            // Créer les utilisateurs
            User admin = new User("admin", passwordEncoder.encode("admin123"), true);
            admin.setRoles(Arrays.asList(adminRole));

            User pharmacien = new User("pharma", passwordEncoder.encode("pharma123"), true);
            pharmacien.setRoles(Arrays.asList(pharmacienRole));

            User caissier = new User("caisse", passwordEncoder.encode("caisse123"), true);
            caissier.setRoles(Arrays.asList(caissierRole));

            User client = new User("client", passwordEncoder.encode("client123"), true);
            client.setRoles(Arrays.asList(clientRole));

            userRepository.saveAll(Arrays.asList(admin, pharmacien, caissier, client));

            System.out.println("✅ Utilisateurs de test créés avec succès !");
        }
    }
}