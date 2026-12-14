package com.example.tienditaGaming_backend.config;

import com.example.tienditaGaming_backend.model.Blog;
import com.example.tienditaGaming_backend.model.Producto;
import com.example.tienditaGaming_backend.model.Rol;
import com.example.tienditaGaming_backend.model.Usuario;
import com.example.tienditaGaming_backend.repository.BlogRepository;
import com.example.tienditaGaming_backend.repository.ProductoRepository;
import com.example.tienditaGaming_backend.repository.UsuarioRepository;
import com.example.tienditaGaming_backend.util.HashUtil;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DatosIniciales implements CommandLineRunner {
    private final ProductoRepository repository;
    private final UsuarioRepository usuarios;
    private final BlogRepository blogs;

    public DatosIniciales(ProductoRepository repository, UsuarioRepository usuarios, BlogRepository blogs){
        this.repository=repository;
        this.usuarios=usuarios;
        this.blogs=blogs;
    }

    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.saveAll(List.of(
                new Producto("PlayStation 5 Slim", "consola", 549990, 12,
                        "Consola de nueva generación con SSD ultrarápido, 1TB de almacenamiento y soporte para juegos en 4K a 120 FPS.",
                        "https://images.unsplash.com/photo-1606813907291-d86efa9b94db?w=600"),
                new Producto("Xbox Series X", "consola", 499990, 8,
                        "La consola más potente de Microsoft, con 12 TFLOPS de potencia gráfica, SSD de 1TB y Quick Resume.",
                        "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?w=600"),
                new Producto("Nintendo Switch OLED", "consola", 349990, 25,
                        "Consola híbrida con pantalla OLED de 7 pulgadas, 64GB de almacenamiento y modo portátil o dock.",
                        "https://images.unsplash.com/photo-1578303512597-81e6cc155b3e?w=600"),
                new Producto("Steam Deck OLED", "consola", 599990, 6,
                        "PC portátil de Valve con pantalla HDR OLED, 1TB de SSD y acceso a toda tu biblioteca de Steam.",
                        "src/assets/imageProductos/Steam-Deck-OLED-screen-171996733.webp"),
                new Producto("Xbox Series S", "consola", 299990, 15,
                        "La consola digital más compacta de Xbox, ideal para gaming en 1440p con Game Pass.",
                        "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?w=600"),
                new Producto("Logitech G502 HERO", "periferico", 49990, 32,
                        "Mouse gamer con sensor HERO 25K de 25.600 DPI, 11 botones programables y pesos ajustables.",
                        "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=600"),
                new Producto("Razer BlackWidow V4", "periferico", 129990, 18,
                        "Teclado mecánico con switches Razer Green, retroiluminación Chroma RGB y reposamuñecas magnético.",
                        "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=600"),
                new Producto("HyperX Cloud II", "periferico", 79990, 24,
                        "Audífonos gamer con sonido envolvente 7.1 virtual, micrófono con cancelación de ruido y almohadillas de memory foam.",
                        "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=600"),
                new Producto("Razer Huntsman Mini", "periferico", 99990, 21,
                        "Teclado mecánico 60% con switches ópticos Razer, ideal para setups compactos y esports.",
                        "https://images.unsplash.com/photo-1595044426077-d36d9236d54a?w=600"),
                new Producto("Logitech G Pro X Superlight", "periferico", 149990, 14,
                        "Mouse inalámbrico ultraliviano de 63g con sensor HERO 25K, usado por pro players de esports.",
                        "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=600"),
                new Producto("DualSense PS5", "periferico", 69990, 27,
                        "Control inalámbrico para PS5 con gatillos adaptativos, respuesta háptica y micrófono integrado.",
                        "https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?w=600"),
                new Producto("Elgato Stream Deck MK.2", "periferico", 149990, 9,
                        "Controlador con 15 teclas LCD personalizables para streaming, atajos y automatización.",
                        "https://images.unsplash.com/photo-1598550476439-6847785fcea6?w=600"),
                new Producto("Secretlab TITAN Evo", "periferico", 449990, 5,
                        "Silla gamer ergonómica con soporte lumbar ajustable, reposabrazos 4D y tapizado de cuero sintético.",
                        "https://images.unsplash.com/photo-1598300042247-d088f8ab3a91?w=600"),
                new Producto("SteelSeries Arctis Nova Pro", "periferico", 349990, 11,
                        "Audífonos inalámbricos premium con audio Hi-Res, ANC activo y batería intercambiable en caliente.",
                        "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=600"),
                new Producto("Elden Ring", "videojuego", 59990, 40,
                        "RPG de acción de mundo abierto creado por FromSoftware y George R. R. Martin. GOTY 2022.",
                        "https://images.unsplash.com/photo-1653396280182-6f6a3b3d4b3a?w=600"),
                new Producto("The Legend of Zelda: Tears of the Kingdom", "videojuego", 59990, 33,
                        "Aventura épica de Nintendo para Switch con mundo abierto, físicas avanzadas y libertad total de exploración.",
                        "https://images.unsplash.com/photo-1605901309584-818e25960a8f?w=600"),
                new Producto("God of War Ragnarök", "videojuego", 49990, 19,
                        "Kratos y Atreus se enfrentan al Ragnarök en esta épica aventura nórdica para PlayStation.",
                        "https://images.unsplash.com/photo-1657804222277-2c0f3d2c5b64?w=600"),
                new Producto("Cyberpunk 2077", "videojuego", 39990, 28,
                        "RPG de mundo abierto ambientado en Night City, con la expansión Phantom Liberty disponible.",
                        "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=600"),
                new Producto("Red Dead Redemption 2", "videojuego", 44990, 16,
                        "Western de mundo abierto de Rockstar con una historia épica sobre la banda de Van der Linde.",
                        "https://images.unsplash.com/photo-1607853202273-797f1c22a38e?w=600"),
                new Producto("Hollow Knight", "videojuego", 14990, 45,
                        "Metroidvania indie aclamado por su ambientación, dificultad y diseño de niveles en el reino de Hallownest.",
                        "https://images.unsplash.com/photo-1612287230202-1ff1d85d1bdf?w=600")
            ));
        }

        seedAdmin();
        seedBlogs();
        seedGalerias();
    }

    // Miniatura de cada producto: su propia imagen y las de otros productos de
    // la misma categoria, para que la vista de detalle tenga una galeria real.
    private void seedGalerias() {
        List<Producto> productos = repository.findAll();
        for (Producto producto : productos) {
            if (producto.getGaleria() != null && !producto.getGaleria().isBlank()) {
                continue;
            }
            List<String> imagenes = new ArrayList<>();
            imagenes.add(producto.getImagen());
            for (Producto otro : productos) {
                if (otro.getId().equals(producto.getId())) {
                    continue;
                }
                if (!otro.getCategoria().equalsIgnoreCase(producto.getCategoria())) {
                    continue;
                }
                if (imagenes.contains(otro.getImagen())) {
                    continue;
                }
                imagenes.add(otro.getImagen());
                if (imagenes.size() == 3) {
                    break;
                }
            }
            producto.setGaleria(String.join(",", imagenes));
            repository.save(producto);
        }
    }

    // Cuenta de administrador para poder entrar al panel de la tienda.
    private void seedAdmin() {
        if (usuarios.count() > 0) {
            return;
        }
        String salt = HashUtil.nuevoSalt();
        usuarios.save(new Usuario(
                "Administrador",
                "admin@duoc.cl",
                HashUtil.hash("Admin123", salt),
                salt,
                "+56912345678",
                "Metropolitana",
                "Santiago",
                Rol.ADMIN,
                LocalDateTime.now()));
    }

    // Las dos entradas de blog que pide la pauta.
    private void seedBlogs() {
        if (blogs.count() > 0) {
            return;
        }
        blogs.saveAll(List.of(
                new Blog("Como elegir tu consola en 2026",
                        "PlayStation, Xbox o Switch: como se decide cual conviene en tu casa.",
                        "Elegir consola es mirar tres cosas: en que television vas a jugar, cuanta memoria tenes disponible y si compras mas juegos fisicos o digitales. "
                                + "La PlayStation 5 es la opcion mas completa para quien tiene un televisor 4K y quiere titles exclusivos; la Xbox Series X rinde igual en 4K "
                                + "y suma Game Pass con un catalogo enorme; la Switch se lleva por donde quiera y sirve para jugar con toda la familia. "
                                + "En GameStart revisamos cada alternativa con sus fortalezas y te ayudamos a elegir sin apurarte.",
                        "https://images.unsplash.com/photo-1486401899868-0e435ed85128?w=900",
                        LocalDateTime.now().minusDays(4)),
                new Blog("Setup gaming: los perifericos que si importan",
                        "Mouse, teclado y audifonos: por donde partir sin gastar de mas.",
                        "El setup marca la diferencia en la partida, pero no hace falta gastar la mitad del sueldo en periféricos. "
                                + "Un mouse con sensor de 25000 DPI, un teclado mecanico con switches durables y unos audifonos con sonido envolvente "
                                + "cubren el 90% de las necesidades. El monitor es la otra mitad de la ecuacion: un panel de 144 Hz a 1080p "
                                + "hoy es mucho mas accesible que hace un par de años. "
                                + "En esta guia te contamos que periférico conviene comprar primero y cuales pueden esperar.",
                        "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=900",
                        LocalDateTime.now().minusDays(11))));
    }
}
