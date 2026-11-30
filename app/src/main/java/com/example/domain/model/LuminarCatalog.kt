package com.example.domain.model

import com.example.R
import com.example.ui.theme.LuminarBlue
import com.example.ui.theme.LuminarBlueSoft
import com.example.ui.theme.LuminarForest
import com.example.ui.theme.LuminarForestSoft
import com.example.ui.theme.LuminarOrange
import com.example.ui.theme.LuminarOrangeSoft
import com.example.ui.theme.LuminarRose
import com.example.ui.theme.LuminarRoseSoft
import com.example.ui.theme.LuminarViolet
import com.example.ui.theme.LuminarVioletSoft

object LuminarCatalog {
    const val BRAND_NAME = "LUMINAR"
    const val SLOGAN = "Todo cambia, algo permanece"
    const val HERO_MESSAGE = "Enciende momentos, transforma espacios"
    const val NET_WEIGHT = "180 g"

    const val INDIVIDUAL_PRICE_COP = 15_000
    const val COLLECTION_REGULAR_PRICE_COP = 75_000
    const val COLLECTION_PROMO_PRICE_COP = 70_000
    const val COLLECTION_DISCOUNT_COP = 5_000

    // Official back-label details directly from IDENTIDAD_LUMINAR PDF
    const val DECLARED_INGREDIENTS = "Cera vegetal, fragancia, aceites esenciales."
    const val ORIGIN_LABEL = "Luminar · Pasto, Nariño"
    const val NATIONAL_COVERAGE = "Envíos a toda Colombia"
    const val DEFAULT_DEDICATION_MESSAGE =
        "Que esta vela ilumine tus días y te recuerde lo especial que eres. Con cariño."

    val officialStoryParagraphs = listOf(
        "LUMINAR nació en Pasto, Nariño, a partir de una idea compartida por cuatro jóvenes universitarios que soñaban con crear algo propio.",
        "Lo que comenzó como una pequeña iniciativa entre compañeros se convirtió en un proyecto lleno de creatividad, dedicación y ganas de emprender. Así nació LUMINAR, una marca de velas artesanales aromáticas creada con el propósito de llevar calidez, tranquilidad y pequeños momentos especiales a cada espacio.",
        "Creemos que una vela es mucho más que una fuente de luz: es una forma de crear ambientes, acompañar momentos y convertir lo cotidiano en algo especial.",
        "Cada una de nuestras velas representa el esfuerzo, la ilusión y el compromiso que hay detrás de este proyecto. Además, creemos que las cosas bonitas pueden tener más de una vida, por eso nuestros envases están pensados para que puedan reutilizarse y convertirse en algo nuevo.",
        "Desde Pasto para cada rincón de Colombia, queremos compartir nuestra pasión por los pequeños detalles y demostrar que las grandes ideas también pueden comenzar con cuatro jóvenes que se atreven a hacerlas realidad.",
        "LUMINAR: todo cambia, algo permanece."
    )

    val careInstructionsFromLabel = listOf(
        "No dejar encendida sin vigilancia.",
        "Mantener alejada de materiales inflamables.",
        "Mantener fuera del alcance de niños y mascotas.",
        "No mover mientras está encendida o la cera está caliente.",
        "Usar sobre una superficie estable y resistente al calor.",
        "Recortar la mecha antes de encender."
    )

    val candles: List<CandleProduct> = listOf(
        CandleProduct(
            id = CandleId.CITRICOS,
            name = "Cítricos",
            priceCop = INDIVIDUAL_PRICE_COP,
            netWeight = NET_WEIGHT,
            photoRes = R.drawable.foto_vela_citricos,
            labelRes = R.drawable.etiqueta_citricos,
            careCardRes = R.drawable.tarjeta_cuidado_citricos,
            accentColor = LuminarOrange,
            softContainerColor = LuminarOrangeSoft,
            labelDescription = null,
            presentationVideoRes = R.raw.video_vela_citricos,
            presentationVideoAspectRatio = 9f / 16f
        ),
        CandleProduct(
            id = CandleId.LAVANDA_Y_VAINILLA,
            name = "Lavanda y Vainilla",
            priceCop = INDIVIDUAL_PRICE_COP,
            netWeight = NET_WEIGHT,
            photoRes = R.drawable.foto_vela_lavanda_vainilla,
            labelRes = R.drawable.etiqueta_lavanda_vainilla,
            careCardRes = R.drawable.tarjeta_cuidado_lavanda_vainilla,
            accentColor = LuminarViolet,
            softContainerColor = LuminarVioletSoft,
            labelDescription = "Una combinación delicada, dulce y reconfortante.",
            presentationVideoRes = R.raw.video_vela_lavanda
        ),
        CandleProduct(
            id = CandleId.MAR,
            name = "Mar",
            priceCop = INDIVIDUAL_PRICE_COP,
            netWeight = NET_WEIGHT,
            photoRes = R.drawable.foto_vela_mar,
            labelRes = R.drawable.etiqueta_mar,
            careCardRes = R.drawable.tarjeta_cuidado_mar,
            accentColor = LuminarBlue,
            softContainerColor = LuminarBlueSoft,
            labelDescription = null,
            presentationVideoRes = R.raw.video_vela_mar,
            presentationVideoAspectRatio = 16f / 9f
        ),
        CandleProduct(
            id = CandleId.FLOR_DE_LOTO,
            name = "Flor de Loto",
            priceCop = INDIVIDUAL_PRICE_COP,
            netWeight = NET_WEIGHT,
            photoRes = R.drawable.foto_vela_flor_de_loto,
            labelRes = R.drawable.etiqueta_flor_de_loto,
            careCardRes = R.drawable.tarjeta_cuidado_flor_de_loto,
            accentColor = LuminarRose,
            softContainerColor = LuminarRoseSoft,
            labelDescription = null
        ),
        CandleProduct(
            id = CandleId.BOSQUE,
            name = "Bosque",
            priceCop = INDIVIDUAL_PRICE_COP,
            netWeight = NET_WEIGHT,
            photoRes = R.drawable.foto_vela_bosque,
            labelRes = R.drawable.etiqueta_bosque,
            careCardRes = R.drawable.tarjeta_cuidado_bosque,
            accentColor = LuminarForest,
            softContainerColor = LuminarForestSoft,
            labelDescription = null,
            presentationVideoRes = R.raw.video_vela_bosque,
            presentationVideoAspectRatio = 16f / 9f
        )
    )

    fun byId(id: CandleId): CandleProduct = candles.first { it.id == id }

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            id = "pedido",
            question = "¿Cómo realizar un pedido?",
            answer = "Puedes seleccionar tus aromas individuales ($15.000 COP c/u) o agregar la Colección Completa ($70.000 COP) directamente al carrito. Luego completa el formulario con tus datos de entrega en Colombia, revisa el resumen y confirma tu pedido con estado inicial \"Pendiente de pago\". El canal de pedidos por WhatsApp se habilitará cuando LUMINAR publique su número comercial."
        ),
        FaqItem(
            id = "pago",
            question = "¿Cuáles son los métodos de pago?",
            answer = "Contemplamos pagos mediante Nequi y Transferencia bancaria. Los números de cuenta y titulares están pendientes de confirmación (puedes consultar o configurar los datos en la sección Ajustes de tienda). Tu pedido queda en estado \"Pendiente de pago\" hasta recibir confirmación real.",
            isPendingConfirmation = true
        ),
        FaqItem(
            id = "envios",
            question = "¿Cuál es la cobertura de envíos?",
            answer = "Realizamos envíos a toda Colombia. Las tarifas de envío, transportadoras aliadas y tiempos estimados de entrega están pendientes de confirmación y se muestran por separado del valor de las velas.",
            isPendingConfirmation = true
        ),
        FaqItem(
            id = "cuidado",
            question = "¿Cómo cuidar las velas?",
            answer = "Según las indicaciones oficiales de la etiqueta LUMINAR: recorta la mecha antes de encender, usa la vela sobre una superficie estable y resistente al calor, no la muevas mientras está encendida o con cera caliente, mantenla alejada de materiales inflamables, niños y mascotas, y no la dejes encendida sin vigilancia."
        ),
        FaqItem(
            id = "reutilizacion",
            question = "¿Cómo reutilizar los recipientes?",
            answer = "Según la guía oficial LUMINAR \"Envases con nueva vida\", puedes transformar tus recipientes hexagonales en portalápices para tu escritorio, macetas para pequeñas plantas o joyeros para guardar tus accesorios favoritos.",
            isPendingConfirmation = false
        )
    )

    val colombianDepartments: List<String> = listOf(
        "Amazonas",
        "Antioquia",
        "Arauca",
        "Atlántico",
        "Bogotá D.C.",
        "Bolívar",
        "Boyacá",
        "Caldas",
        "Caquetá",
        "Casanare",
        "Cauca",
        "Cesar",
        "Chocó",
        "Córdoba",
        "Cundinamarca",
        "Guainía",
        "Guaviare",
        "Huila",
        "La Guajira",
        "Magdalena",
        "Meta",
        "Nariño",
        "Norte de Santander",
        "Putumayo",
        "Quindío",
        "Risaralda",
        "San Andrés y Providencia",
        "Santander",
        "Sucre",
        "Tolima",
        "Valle del Cauca",
        "Vaupés",
        "Vichada"
    )
}
