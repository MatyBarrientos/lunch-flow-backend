package com.lunchflow.lunchflowbackend.config;

import com.lunchflow.lunchflowbackend.model.Categoria;
import com.lunchflow.lunchflowbackend.model.MenuSemanal;
import com.lunchflow.lunchflowbackend.model.Plato;
import com.lunchflow.lunchflowbackend.model.Usuario;
import com.lunchflow.lunchflowbackend.repository.CategoriaRepository;
import com.lunchflow.lunchflowbackend.repository.MenuSemanalRepository;
import com.lunchflow.lunchflowbackend.repository.PlatoRepository;
import com.lunchflow.lunchflowbackend.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDate;
import java.time.LocalDateTime;

//@Configuration
//public class DataSeeder {
//
//    @Bean
//    CommandLineRunner initDatabase(CategoriaRepository catRepo, PlatoRepository platoRepo) {
//        return args -> {
//            if (catRepo.count() == 0) {
//                // Creamos categorías de prueba
//                Categoria comun = new Categoria();
//                comun.setNombreCategoria("Menú Común");
//                catRepo.save(comun);
//
//                Categoria celiaco = new Categoria();
//                celiaco.setNombreCategoria("Menú Celíaco");
//                catRepo.save(celiaco);
//
//                // Creamos un plato de prueba
//                Plato p1 = new Plato();
//                p1.setNombrePlato("Milanesa con Puré");
//                p1.setDescripcionPlato("Milanesa de carne vacuna con puré de papas");
//                p1.setCategoria(comun);
//                platoRepo.save(p1);
//
//                System.out.println("Base de datos inicializada con éxito.");
//            }
//        };
//    }
//}

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            CategoriaRepository catRepo,
            PlatoRepository platoRepo,
            UsuarioRepository userRepo,
            MenuSemanalRepository menuRepo) {
        return args -> {
            // 1. Crear Categorías si no existen
            if (catRepo.count() == 0) {
                Categoria comun = new Categoria();
                comun.setNombreCategoria("Común");
                catRepo.save(comun);

                Categoria celiac = new Categoria();
                celiac.setNombreCategoria("Celíaco");
                catRepo.save(celiac);

                // 2. Crear un Menú Semanal (Esta semana)
                MenuSemanal semanaActual = new MenuSemanal();
                semanaActual.setFechaInicio(LocalDate.now());
                semanaActual.setFechaFin(LocalDate.now().plusDays(7));
                semanaActual.setFechaLimitePedido(LocalDateTime.now().plusDays(2));
                menuRepo.save(semanaActual);

                // 3. Crear Platos para ese menú
                Plato p1 = new Plato();
                p1.setNombrePlato("Milanesa con Puré");
                p1.setDescripcionPlato("Carne vacuna con puré cremoso");
                p1.setCategoria(comun);
                p1.setMenuVigente(semanaActual);
                platoRepo.save(p1);

                Plato p2 = new Plato();
                p2.setNombrePlato("Ensalada Caesar");
                p2.setDescripcionPlato("Pollo, lechuga, croutons y aderezo");
                p2.setCategoria(comun);
                p2.setMenuVigente(semanaActual);
                platoRepo.save(p2);

                // 4. Crear un Usuario Admin
                if (userRepo.count() == 0) {
                    Usuario admin = new Usuario();
                    admin.setLegajoUser("M123");
                    admin.setNombreUser("Matias");
                    admin.setApellidoUser("Barrientos");
                    admin.setDniUser("36323429");
                    admin.setMailUser("matias@lunchflow.com");
                    admin.setPassUser("123456"); // Investigar algo de seguridad de Spring
                    admin.setAdminUser(true);
                    userRepo.save(admin);
                }

                System.out.println(">> ¡Base de datos poblada con éxito! <<");
            }
        };
    }
}