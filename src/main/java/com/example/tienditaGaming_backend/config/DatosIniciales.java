package com.example.tienditaGaming_backend.config;

import com.example.tienditaGaming_backend.model.Producto;
import com.example.tienditaGaming_backend.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class DatosIniciales implements CommandLineRunner {
    private final ProductoRepository repository;

    public DatosIniciales(ProductoRepository repository){this.repository=repository;}

    @Override
    public void run(String... args) {
        if (repository.count() > 0) {
            return;
        }
        repository.saveAll(List.of(
                new Producto("PlayStation 5 Slim", "consola", 549990, 1,
                        "Consola de nueva generación con SSD ultrarápido, 1TB de almacenamiento y soporte para juegos en 4K a 120 FPS.",
                        "https://images.unsplash.com/photo-1606813907291-d86efa9b94db?w=600"),
                new Producto("Xbox Series X", "consola", 499990, 1,
                        "La consola más potente de Microsoft, con 12 TFLOPS de potencia gráfica, SSD de 1TB y Quick Resume.",
                        "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?w=600"),
                new Producto("Nintendo Switch OLED", "consola", 349990, 1,
                        "Consola híbrida con pantalla OLED de 7 pulgadas, 64GB de almacenamiento y modo portátil o dock.",
                        "https://images.unsplash.com/photo-1578303512597-81e6cc155b3e?w=600"),
                new Producto("Steam Deck OLED", "consola", 599990, 1,
                        "PC portátil de Valve con pantalla HDR OLED, 1TB de SSD y acceso a toda tu biblioteca de Steam.",
                        "src/assets/imageProductos/Steam-Deck-OLED-screen-171996733.webp"),
                new Producto("Xbox Series S", "consola", 299990, 1,
                        "La consola digital más compacta de Xbox, ideal para gaming en 1440p con Game Pass.",
                        "https://images.unsplash.com/photo-1621259182978-fbf93132d53d?w=600"),
                new Producto("Logitech G502 HERO", "periferico", 49990, 1,
                        "Mouse gamer con sensor HERO 25K de 25.600 DPI, 11 botones programables y pesos ajustables.",
                        "https://images.unsplash.com/photo-1527864550417-7fd91fc51a46?w=600"),
                new Producto("Razer BlackWidow V4", "periferico", 129990, 1,
                        "Teclado mecánico con switches Razer Green, retroiluminación Chroma RGB y reposamuñecas magnético.",
                        "https://images.unsplash.com/photo-1587829741301-dc798b83add3?w=600"),
                new Producto("HyperX Cloud II", "periferico", 79990, 1,
                        "Audífonos gamer con sonido envolvente 7.1 virtual, micrófono con cancelación de ruido y almohadillas de memory foam.",
                        "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=600"),
                new Producto("Razer Huntsman Mini", "periferico", 99990, 1,
                        "Teclado mecánico 60% con switches ópticos Razer, ideal para setups compactos y esports.",
                        "https://images.unsplash.com/photo-1595044426077-d36d9236d54a?w=600"),
                new Producto("Logitech G Pro X Superlight", "periferico", 149990, 1,
                        "Mouse inalámbrico ultraliviano de 63g con sensor HERO 25K, usado por pro players de esports.",
                        "https://images.unsplash.com/photo-1615663245857-ac93bb7c39e7?w=600"),
                new Producto("DualSense PS5", "periferico", 69990, 1,
                        "Control inalámbrico para PS5 con gatillos adaptativos, respuesta háptica y micrófono integrado.",
                        "https://images.unsplash.com/photo-1606144042614-b2417e99c4e3?w=600"),
                new Producto("Elgato Stream Deck MK.2", "periferico", 149990, 1,
                        "Controlador con 15 teclas LCD personalizables para streaming, atajos y automatización.",
                        "https://images.unsplash.com/photo-1598550476439-6847785fcea6?w=600"),
                new Producto("Secretlab TITAN Evo", "periferico", 449990, 1,
                        "Silla gamer ergonómica con soporte lumbar ajustable, reposabrazos 4D y tapizado de cuero sintético.",
                        "https://images.unsplash.com/photo-1598300042247-d088f8ab3a91?w=600"),
                new Producto("SteelSeries Arctis Nova Pro", "periferico", 349990, 1,
                        "Audífonos inalámbricos premium con audio Hi-Res, ANC activo y batería intercambiable en caliente.",
                        "https://images.unsplash.com/photo-1618366712010-f4ae9c647dcb?w=600"),
                new Producto("Elden Ring", "videojuego", 59990, 1,
                        "RPG de acción de mundo abierto creado por FromSoftware y George R. R. Martin. GOTY 2022.",
                        "https://images.unsplash.com/photo-1653396280182-6f6a3b3d4b3a?w=600"),
                new Producto("The Legend of Zelda: Tears of the Kingdom", "videojuego", 59990, 1,
                        "Aventura épica de Nintendo para Switch con mundo abierto, físicas avanzadas y libertad total de exploración.",
                        "https://images.unsplash.com/photo-1605901309584-818e25960a8f?w=600"),
                new Producto("God of War Ragnarök", "videojuego", 49990, 1,
                        "Kratos y Atreus se enfrentan al Ragnarök en esta épica aventura nórdica para PlayStation.",
                        "https://images.unsplash.com/photo-1657804222277-2c0f3d2c5b64?w=600"),
                new Producto("Cyberpunk 2077", "videojuego", 39990, 1,
                        "RPG de mundo abierto ambientado en Night City, con la expansión Phantom Liberty disponible.",
                        "https://images.unsplash.com/photo-1611974789855-9c2a0a7236a3?w=600"),
                new Producto("Red Dead Redemption 2", "videojuego", 44990, 1,
                        "Western de mundo abierto de Rockstar con una historia épica sobre la banda de Van der Linde.",
                        "https://images.unsplash.com/photo-1607853202273-797f1c22a38e?w=600"),
                new Producto("Hollow Knight", "videojuego", 14990, 1,
                        "Metroidvania indie aclamado por su ambientación, dificultad y diseño de niveles en el reino de Hallownest.",
                        "https://images.unsplash.com/photo-1612287230202-1ff1d85d1bdf?w=600")
        ));

    }
}
