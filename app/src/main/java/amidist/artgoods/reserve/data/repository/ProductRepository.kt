package amidist.artgoods.reserve.data.repository

import amidist.artgoods.reserve.data.model.Product
import amidist.artgoods.reserve.data.model.ProductCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class ProductRepository {
    private val products: List<Product> = listOf(
        Product(
            id = 1,
            title = "Artist Acrylic Colour Set",
            description = "A 24-colour acrylic set with saturated pigments for canvas, wood, paper, and mixed-media craft work. The fast-drying formula layers cleanly and keeps edges crisp for studio studies or weekend projects.",
            category = ProductCategory.PAINTS,
            price = 29.90,
            imageUrl = "https://images.unsplash.com/photo-1760269721450-6717c4333a10?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 2,
            title = "Watercolour Travel Palette",
            description = "Compact half-pan watercolours selected for sketchbooks, greeting cards, and plein-air studies. Includes transparent brights, earth tones, and a mixing tray for clean gradients.",
            category = ProductCategory.PAINTS,
            price = 24.50,
            imageUrl = "https://images.unsplash.com/photo-1601220959415-375d328bddc4?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 3,
            title = "Synthetic Brush Roll",
            description = "Ten resilient brushes for acrylic, gouache, and watercolour. Round, flat, and angled heads hold a precise point while the canvas wrap keeps tools organised between sessions.",
            category = ProductCategory.BRUSHES,
            price = 18.75,
            imageUrl = "https://images.unsplash.com/photo-1516962080544-eac695c93791?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 4,
            title = "Primed Cotton Canvas Pack",
            description = "Six medium-grain cotton canvases stretched over pine frames. The triple-primed surface accepts acrylics, oils, markers, and collage materials without extra preparation.",
            category = ProductCategory.CANVAS,
            price = 34.00,
            imageUrl = "https://images.unsplash.com/photo-1693592398532-cb18d3b01d07?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 5,
            title = "Mixed Media Paper Pad",
            description = "Heavyweight 250 gsm paper for ink, pencil, gouache, collage, and marker tests. Micro-perforated pages make it easy to remove clean presentation sheets.",
            category = ProductCategory.CANVAS,
            price = 16.40,
            imageUrl = "https://images.unsplash.com/photo-1527239441953-caffd968d952?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 6,
            title = "Graphite Sketching Tin",
            description = "A balanced drawing tin with graphite grades from 2H to 8B, kneaded eraser, blending stump, and sharpener. Built for tonal studies, figure drawing, and design drafts.",
            category = ProductCategory.DRAWING,
            price = 13.95,
            imageUrl = "https://images.unsplash.com/photo-1565359184520-fcff70f99c24?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 7,
            title = "Dual Tip Marker Collection",
            description = "Alcohol markers with brush and chisel tips for illustration, lettering, and product mockups. The curated palette blends smoothly from soft neutrals to vivid accents.",
            category = ProductCategory.DRAWING,
            price = 42.00,
            imageUrl = "https://images.unsplash.com/photo-1679785580069-657e6d23698c?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 8,
            title = "Beginner Embroidery Kit",
            description = "Everything needed for a calm hand-stitch project: hoop, cotton fabric, colour-coded threads, needle set, pattern guide, and finishing backing.",
            category = ProductCategory.CRAFTS,
            price = 21.20,
            imageUrl = "https://images.unsplash.com/photo-1622378158084-f2221260e688?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 9,
            title = "Paper Craft Essentials Box",
            description = "Card stock, patterned sheets, glue dots, metallic stickers, and precision blades packed for scrapbooking, handmade invitations, and decorative packaging.",
            category = ProductCategory.CRAFTS,
            price = 27.60,
            imageUrl = "https://images.unsplash.com/photo-1516783154360-123b392d0833?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 10,
            title = "Studio Easel Table Stand",
            description = "A folding beechwood easel for desks, workshops, and window displays. The adjustable ledge supports small canvases, sketch boards, and framed craft pieces.",
            category = ProductCategory.DECOR,
            price = 31.80,
            imageUrl = "https://images.unsplash.com/photo-1580493113011-ad79f792a7c2?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 11,
            title = "Decorative Gilding Flakes",
            description = "Lightweight metallic flakes for cards, resin pieces, canvas accents, and seasonal decor. Use with tacky glue or size to add controlled highlights.",
            category = ProductCategory.DECOR,
            price = 9.90,
            imageUrl = "https://images.unsplash.com/photo-1572107833346-add549545c63?auto=format&fit=crop&w=900&q=80"
        ),
        Product(
            id = 12,
            title = "Ceramic Palette and Mixing Set",
            description = "A smooth ceramic palette with deep wells, palette knife, and cleaning sponge. Ideal for controlled colour mixing with watercolour, gouache, inks, and acrylic washes.",
            category = ProductCategory.PAINTS,
            price = 19.30,
            imageUrl = "https://images.unsplash.com/photo-1591693898234-f2bba7c8beaa?auto=format&fit=crop&w=900&q=80"
        ),
    )

    fun observeById(id: Int): Flow<Product?> {
        val item = products.find { it.id == id }
        return flowOf(item)
    }

    fun getById(id: Int): Product? {
        return products.find { it.id == id }
    }

    fun observeAll(): Flow<List<Product>> {
        return flowOf(products)
    }
}
