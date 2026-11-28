"use strict";

const LUMINAR_PRICES = {
  individualCop: 15000,
  collectionRegularCop: 75000,
  collectionPromoCop: 70000,
  collectionDiscountCop: 5000,
};

const CANDLES = [
  {
    id: "citricos",
    name: "Cítricos",
    priceCop: LUMINAR_PRICES.individualCop,
    netWeight: "180 g",
    photo: "assets/foto_vela_citricos.png",
    extraPhotos: ["assets/foto_vela_citricos_sol.png"],
    label: "assets/etiqueta_citricos.png",
    careCard: "assets/tarjeta_cuidado_citricos.png",
    accent: "#F2762E",
    description: null,
    video: "assets/video_vela_citricos.mp4",
    videoPortrait: true,
  },
  {
    id: "lavanda_y_vainilla",
    name: "Lavanda y Vainilla",
    priceCop: LUMINAR_PRICES.individualCop,
    netWeight: "180 g",
    photo: "assets/foto_vela_lavanda_vainilla.jpg",
    extraPhotos: [],
    label: "assets/etiqueta_lavanda_vainilla.png",
    careCard: "assets/tarjeta_cuidado_lavanda_vainilla.png",
    accent: "#46347F",
    description: "Una combinación delicada, dulce y reconfortante.",
    video: "assets/video_vela_lavanda.mp4",
    videoPortrait: false,
  },
  {
    id: "mar",
    name: "Mar",
    priceCop: LUMINAR_PRICES.individualCop,
    netWeight: "180 g",
    photo: "assets/foto_vela_mar.png",
    extraPhotos: ["assets/foto_vela_mar_recorte.png"],
    label: "assets/etiqueta_mar.png",
    careCard: "assets/tarjeta_cuidado_mar.png",
    accent: "#6A9CC7",
    description: null,
    video: null,
    videoPortrait: false,
  },
  {
    id: "flor_de_loto",
    name: "Flor de Loto",
    priceCop: LUMINAR_PRICES.individualCop,
    netWeight: "180 g",
    photo: "assets/foto_vela_flor_de_loto.png",
    extraPhotos: [],
    label: "assets/etiqueta_flor_de_loto.png",
    careCard: "assets/tarjeta_cuidado_flor_de_loto.png",
    accent: "#E16C8E",
    description: null,
    video: null,
    videoPortrait: false,
  },
  {
    id: "bosque",
    name: "Bosque",
    priceCop: LUMINAR_PRICES.individualCop,
    netWeight: "180 g",
    photo: "assets/foto_vela_bosque.jpg",
    extraPhotos: [],
    label: "assets/etiqueta_bosque.png",
    careCard: "assets/tarjeta_cuidado_bosque.png",
    accent: "#4F6B43",
    description: null,
    video: "assets/video_vela_bosque.mp4",
    videoPortrait: false,
  },
];

const OFFICIAL_BRAND_STORY = [
  "LUMINAR nació en Pasto, Nariño, a partir de una idea compartida por cuatro jóvenes universitarios que soñaban con crear algo propio.",
  "Lo que comenzó como una pequeña iniciativa entre compañeros se convirtió en un proyecto lleno de creatividad, dedicación y ganas de emprender. Así nació LUMINAR, una marca de velas artesanales aromáticas creada con el propósito de llevar calidez, tranquilidad y pequeños momentos especiales a cada espacio.",
  "Creemos que una vela es mucho más que una fuente de luz: es una forma de crear ambientes, acompañar momentos y convertir lo cotidiano en algo especial.",
  "Cada una de nuestras velas representa el esfuerzo, la ilusión y el compromiso que hay detrás de este proyecto. Además, creemos que las cosas bonitas pueden tener más de una vida, por eso nuestros envases están pensados para que puedan reutilizarse y convertirse en algo nuevo.",
  "Desde Pasto para cada rincón de Colombia, queremos compartir nuestra pasión por los pequeños detalles y demostrar que las grandes ideas también pueden comenzar con cuatro jóvenes que se atreven a hacerlas realidad.",
  "LUMINAR: todo cambia, algo permanece.",
];

const CARE_TIPS = [
  "No dejar encendida sin vigilancia.",
  "Mantener alejada de materiales inflamables.",
  "Mantener fuera del alcance de niños y mascotas.",
  "No mover mientras está encendida o la cera está caliente.",
  "Usar sobre una superficie estable y resistente al calor.",
  "Recortar la mecha antes de encender.",
];

const CARE_CARD_SECTIONS = [
  "Ubicación · Superficie estable, plana y resistente al calor.",
  "Durante el uso · Nunca sin supervisión y fuera del alcance de niños y mascotas.",
  "Precauciones · Mantener distancia segura de objetos inflamables y no mover encendida.",
  "Recipiente caliente · Esperar a que se enfríe completamente antes de manipular o reutilizar.",
];

const FAQS = [
  {
    q: "¿Cómo realizar un pedido?",
    a: "Selecciona tus velas individuales ($15.000 COP c/u) o agrega la Colección Completa ($70.000 COP) al carrito. Luego completa el formulario con tus datos de entrega en Colombia, revisa el resumen y confirma tu pedido con estado inicial \"Pendiente de pago\". El canal de WhatsApp se activará cuando LUMINAR publique su número comercial.",
    pending: false,
  },
  {
    q: "¿Cuáles son los métodos de pago?",
    a: "Aceptamos Nequi y Transferencia bancaria. Los números de cuenta y titulares están pendientes de confirmación (puedes configurarlos en Ajustes). El pedido inicia en estado \"Pendiente de pago\" hasta confirmación real.",
    pending: true,
  },
  {
    q: "¿Cuál es la cobertura de envíos?",
    a: "Realizamos envíos a toda Colombia. Las tarifas de envío, transportadoras y tiempos estimados de entrega están pendientes de confirmación y se muestran por separado del valor de las velas.",
    pending: true,
  },
  {
    q: "¿Cómo cuidar las velas?",
    a: "Según la etiqueta oficial LUMINAR: recorta la mecha antes de encender, usa sobre superficie estable y resistente al calor, no muevas la vela encendida o con cera caliente, y mantenla alejada de materiales inflamables, niños y mascotas.",
    pending: false,
  },
  {
    q: "¿Cómo reutilizar los recipientes?",
    a: "Según la guía oficial LUMINAR \"Envases con nueva vida\", puedes transformar tus recipientes hexagonales en portalápices para tu escritorio, macetas para pequeñas plantas o joyeros para guardar tus accesorios favoritos.",
    pending: false,
  },
];

const COLOMBIA_DEPARTMENTS = [
  "Amazonas", "Antioquia", "Arauca", "Atlántico", "Bogotá D.C.", "Bolívar",
  "Boyacá", "Caldas", "Caquetá", "Casanare", "Cauca", "Cesar", "Chocó",
  "Córdoba", "Cundinamarca", "Guainía", "Guaviare", "Huila", "La Guajira",
  "Magdalena", "Meta", "Nariño", "Norte de Santander", "Putumayo", "Quindío",
  "Risaralda", "San Andrés y Providencia", "Santander", "Sucre", "Tolima",
  "Valle del Cauca", "Vaupés", "Vichada",
];

const STORAGE_KEYS = {
  cart: "luminar_web_cart_v1",
  config: "luminar_web_config_v1",
  orders: "luminar_web_orders_v1",
};

const DEFAULT_CONFIG = {
  nequiNumber: "",
  nequiHolder: "",
  bankName: "",
  bankAccountType: "",
  bankAccountNumber: "",
  bankAccountHolder: "",
  shippingFeeCop: "",
  shippingConditions: "",
  whatsappNumber: "",
  instagram: "",
  facebook: "",
  tiktok: "",
  brandHistory: "",
};

function formatCop(amount) {
  return "$" + Number(amount).toLocaleString("es-CO") + " COP";
}

function calculateCartSummary(quantities, shippingFeeCopOrNull) {
  const items = CANDLES.filter((c) => (quantities[c.id] || 0) > 0).map((c) => {
    const qty = quantities[c.id];
    return {
      candle: c,
      quantity: qty,
      lineSubtotalCop: qty * c.priceCop,
    };
  });

  const totalUnits = items.reduce((acc, item) => acc + item.quantity, 0);
  const grossSubtotalCop = items.reduce((acc, item) => acc + item.lineSubtotalCop, 0);

  // Solo aplica descuento por cada juego completo de los 5 aromas distintos
  const completeCollectionsCount =
    totalUnits === 0
      ? 0
      : Math.min(...CANDLES.map((c) => quantities[c.id] || 0));

  const collectionDiscountCop =
    completeCollectionsCount * LUMINAR_PRICES.collectionDiscountCop;
  const productsTotalCop = grossSubtotalCop - collectionDiscountCop;
  const shippingFeeCop =
    typeof shippingFeeCopOrNull === "number" && !Number.isNaN(shippingFeeCopOrNull)
      ? shippingFeeCopOrNull
      : null;

  const targetCount = completeCollectionsCount + 1;
  const missingForNext =
    totalUnits === 0
      ? CANDLES
      : CANDLES.filter((c) => (quantities[c.id] || 0) < targetCount);

  return {
    items,
    totalUnits,
    grossSubtotalCop,
    completeCollectionsCount,
    collectionDiscountCop,
    productsTotalCop,
    shippingFeeCop,
    grandTotalCop: productsTotalCop + (shippingFeeCop || 0),
    missingForNext,
  };
}

// Browser App State & DOM Controller
if (typeof document !== "undefined") {
  const state = {
    cart: loadJson(STORAGE_KEYS.cart, {}),
    config: { ...DEFAULT_CONFIG, ...loadJson(STORAGE_KEYS.config, {}) },
    orders: loadJson(STORAGE_KEYS.orders, []),
    checkoutStep: "form", // "form" | "review" | "receipt"
    formDraft: {
      fullName: "",
      phone: "",
      department: "",
      city: "",
      address: "",
      paymentMethod: "Nequi",
      notes: "",
    },
    formErrors: {},
    latestOrder: null,
  };

  function loadJson(key, fallback) {
    try {
      const raw = localStorage.getItem(key);
      return raw ? JSON.parse(raw) : fallback;
    } catch {
      return fallback;
    }
  }

  function saveJson(key, value) {
    try {
      localStorage.setItem(key, JSON.stringify(value));
    } catch {
      // Ignore storage quota errors gracefully
    }
  }

  function parseShippingFee() {
    const digits = String(state.config.shippingFeeCop || "").replace(/\D/g, "");
    return digits ? parseInt(digits, 10) : null;
  }

  function showToast(msg) {
    const banner = document.getElementById("toastBanner");
    if (!banner) return;
    banner.textContent = msg;
    banner.hidden = false;
    clearTimeout(showToast._timer);
    showToast._timer = setTimeout(() => {
      banner.hidden = true;
    }, 3000);
  }

  function el(tag, attrs = {}, children = []) {
    const node = document.createElement(tag);
    Object.entries(attrs).forEach(([k, v]) => {
      if (k === "className") node.className = v;
      else if (k === "textContent") node.textContent = v;
      else if (k.startsWith("on") && typeof v === "function") {
        node.addEventListener(k.slice(2).toLowerCase(), v);
      } else if (v !== null && v !== undefined && v !== false) {
        node.setAttribute(k, v === true ? "" : String(v));
      }
    });
    (Array.isArray(children) ? children : [children]).forEach((child) => {
      if (child !== null && child !== undefined) {
        node.appendChild(
          typeof child === "string" ? document.createTextNode(child) : child
        );
      }
    });
    return node;
  }

  function addCandle(id) {
    state.cart[id] = (state.cart[id] || 0) + 1;
    saveJson(STORAGE_KEYS.cart, state.cart);
    renderCatalog();
    updateCartBadge();
    showToast("Vela agregada al carrito");
  }

  function decrementCandle(id) {
    const qty = state.cart[id] || 0;
    if (qty <= 1) delete state.cart[id];
    else state.cart[id] = qty - 1;
    saveJson(STORAGE_KEYS.cart, state.cart);
    renderCatalog();
    updateCartBadge();
  }

  function removeCandle(id) {
    delete state.cart[id];
    saveJson(STORAGE_KEYS.cart, state.cart);
    renderCatalog();
    updateCartBadge();
  }

  function addCompleteCollection() {
    CANDLES.forEach((c) => {
      state.cart[c.id] = (state.cart[c.id] || 0) + 1;
    });
    saveJson(STORAGE_KEYS.cart, state.cart);
    renderCatalog();
    updateCartBadge();
    showToast("Colección Completa (5 velas · $70.000 COP) agregada");
  }

  function bindAdaptiveVideoShell(video, shell, fallbackPortrait) {
    if (!video || !shell) return;
    const applyRatio = () => {
      const w = video.videoWidth;
      const h = video.videoHeight;
      if (w > 0 && h > 0) {
        shell.style.aspectRatio = `${w} / ${h}`;
        shell.dataset.orientation = w < h ? "portrait" : "landscape";
      }
    };
    shell.dataset.orientation = fallbackPortrait ? "portrait" : "landscape";
    shell.style.aspectRatio = fallbackPortrait ? "9 / 16" : "16 / 9";
    if (video.readyState >= 1) applyRatio();
    video.addEventListener("loadedmetadata", applyRatio);
  }

  function openImageLightbox(src, titleText, altText) {
    const modal = document.getElementById("imageLightboxModal");
    const title = document.getElementById("lightboxTitle");
    const body = document.getElementById("lightboxBody");
    if (!modal || !title || !body) return;
    title.textContent = titleText;
    body.replaceChildren(
      el("img", {
        src,
        alt: altText,
        style: "width: 100%; border-radius: 16px; border: 1px solid #dcccb6;",
      })
    );
    modal.showModal();
  }

  function updateCartBadge() {
    const summary = calculateCartSummary(state.cart, parseShippingFee());
    const badge = document.getElementById("cartCountBadge");
    if (badge) {
      if (summary.totalUnits > 0) {
        badge.hidden = false;
        badge.textContent = String(summary.totalUnits);
      } else {
        badge.hidden = true;
      }
    }
    const floatingBtn = document.getElementById("floatingCartBtn");
    const floatingLabel = document.getElementById("floatingCartLabel");
    if (floatingBtn && floatingLabel) {
      if (summary.totalUnits > 0) {
        floatingBtn.hidden = false;
        floatingLabel.textContent = `${summary.totalUnits} ${summary.totalUnits === 1 ? "vela" : "velas"} · ${formatCop(summary.productsTotalCop)}`;
      } else {
        floatingBtn.hidden = true;
      }
    }
  }

  function renderCatalog() {
    const grid = document.getElementById("catalogGrid");
    if (!grid) return;
    grid.replaceChildren();

    CANDLES.forEach((candle) => {
      const qty = state.cart[candle.id] || 0;
      const imgAttrs = {
        src: candle.photo,
        alt: `Vela artesanal LUMINAR aroma ${candle.name}`,
      };
      if (candle.id === "lavanda_y_vainilla") {
        imgAttrs.style = "object-position: 28% bottom;";
      }
      const media = el("div", { className: "product-media", onClick: () => openProductDetail(candle) }, [
        el("img", imgAttrs),
      ]);

      const metaRow = el("div", { className: "product-meta-row" }, [
        el("span", { className: "meta-pill" }, [
          el("span", { className: "accent-dot" }),
          `Cont. Neto ${candle.netWeight}`,
        ]),
        candle.video
          ? el("button", {
              type: "button",
              className: "video-tag-btn",
              textContent: "▶ Ver video",
              onClick: () => openProductDetail(candle),
            })
          : null,
      ]);

      const actionArea =
        qty === 0
          ? el("button", {
              type: "button",
              className: "btn btn-primary",
              textContent: "Agregar al carrito",
              onClick: () => addCandle(candle.id),
            })
          : el("div", { className: "stepper" }, [
              el("button", { type: "button", textContent: "−", "aria-label": "Disminuir", onClick: () => decrementCandle(candle.id) }),
              el("span", { textContent: `${qty} en carrito` }),
              el("button", { type: "button", textContent: "+", "aria-label": "Aumentar", onClick: () => addCandle(candle.id) }),
            ]);

      const card = el(
        "article",
        { className: "product-card", style: `--card-accent: ${candle.accent};` },
        [
          media,
          el("div", { className: "product-body" }, [
            metaRow,
            el("div", { className: "product-title-row" }, [
              el("h3", { textContent: candle.name }),
              el("span", { className: "product-price", textContent: formatCop(candle.priceCop) }),
            ]),
            el("p", {
              className: "product-desc",
              textContent: candle.description || "Vela artesanal · Cera vegetal, fragancia, aceites esenciales.",
            }),
            el("div", { className: "product-actions" }, [
              el("button", {
                type: "button",
                className: "btn btn-outline btn-sm",
                textContent: "Detalles",
                onClick: () => openProductDetail(candle),
              }),
              actionArea,
            ]),
          ]),
        ]
      );
      grid.appendChild(card);
    });
  }

  function renderAromasShowcase() {
    const list = document.getElementById("aromasShowcaseList");
    if (!list) return;
    list.replaceChildren();

    CANDLES.forEach((candle) => {
      const card = el(
        "article",
        {
          className: "aroma-row-card",
          style: `--card-accent: ${candle.accent};`,
          onClick: () => openProductDetail(candle),
        },
        [
          el("div", { className: "aroma-row-top" }, [
            el("img", { src: candle.photo, alt: candle.name, className: "aroma-row-photo" }),
            el("div", { className: "aroma-row-info" }, [
              el("h3", { textContent: candle.name }),
              el("p", {
                textContent:
                  candle.description ||
                  "Espacio preparado para incorporar la descripción oficial de este aroma.",
              }),
            ]),
          ]),
          el("img", {
            src: candle.label,
            alt: `Etiqueta oficial LUMINAR ${candle.name}`,
            className: "aroma-row-label",
          }),
        ]
      );
      list.appendChild(card);
    });
  }

  function renderFaqs() {
    const list = document.getElementById("faqList");
    if (!list) return;
    list.replaceChildren();
    FAQS.forEach((faq, index) => {
      const details = el("details", { className: "faq-item", open: index === 0 }, [
        el("summary", { textContent: faq.q }),
        el("p", { className: "faq-answer", textContent: faq.a }),
        faq.pending
          ? el("span", { className: "pending-pill", textContent: "Pendiente de confirmación comercial" })
          : null,
      ]);
      list.appendChild(details);
    });
  }

  function renderCareCardsStrip() {
    const strip = document.getElementById("careCardsStrip");
    if (!strip) return;
    strip.replaceChildren();
    CANDLES.forEach((candle) => {
      strip.appendChild(
        el(
          "article",
          {
            className: "care-card-tile",
            style: `--card-accent: ${candle.accent};`,
            onClick: () => openProductDetail(candle),
          },
          [
            el("img", {
              src: candle.careCard,
              alt: `Tarjeta de uso y cuidado LUMINAR ${candle.name}`,
            }),
            el("strong", { textContent: candle.name }),
            el("span", { textContent: "Ver tarjeta y cuidados" }),
          ]
        )
      );
    });
  }

  function renderDynamicBrandInfo() {
    const historyEl = document.getElementById("brandHistoryDisplay");
    if (historyEl) {
      historyEl.replaceChildren();
      const custom = state.config.brandHistory.trim();
      const paragraphs = custom
        ? custom.split(/\n+/).filter((p) => p.trim())
        : OFFICIAL_BRAND_STORY;
      paragraphs.forEach((text) => {
        historyEl.appendChild(el("p", { textContent: text }));
      });
    }
    const footerContact = document.getElementById("footerContactInfo");
    if (footerContact) {
      footerContact.replaceChildren();
      const lines = [];
      if (state.config.whatsappNumber) lines.push(`WhatsApp: ${state.config.whatsappNumber}`);
      if (state.config.instagram) lines.push(`Instagram: ${state.config.instagram}`);
      if (state.config.facebook) lines.push(`Facebook: ${state.config.facebook}`);
      if (state.config.tiktok) lines.push(`TikTok: ${state.config.tiktok}`);
      if (lines.length === 0) {
        footerContact.appendChild(
          el("p", {
            className: "footer-small",
            textContent: "WhatsApp comercial y redes sociales oficiales: espacios preparados para su publicación cuando estén disponibles.",
          })
        );
      } else {
        lines.forEach((l) => footerContact.appendChild(el("p", { className: "footer-small", textContent: l })));
      }
    }
  }

  function openProductDetail(candle) {
    const modal = document.getElementById("productDetailModal");
    const title = document.getElementById("detailTitle");
    const body = document.getElementById("detailBody");
    title.textContent = `${candle.name} · ${formatCop(candle.priceCop)}`;
    body.replaceChildren();

    let showVideo = Boolean(candle.video);

    const mediaHolder = el("div");
    function renderMedia() {
      mediaHolder.querySelectorAll("video").forEach((v) => v.pause());
      mediaHolder.replaceChildren();
      if (candle.video && showVideo) {
        const video = el("video", {
          controls: true,
          playsinline: true,
          poster: candle.photo,
        });
        video.appendChild(el("source", { src: candle.video, type: "video/mp4" }));
        const shell = el("div", { className: "adaptive-video-shell" }, video);
        bindAdaptiveVideoShell(video, shell, candle.videoPortrait);
        mediaHolder.appendChild(shell);
      } else {
        mediaHolder.appendChild(
          el("img", {
            src: candle.photo,
            alt: `Fotografía oficial ${candle.name}`,
            style: "border-radius: 18px; width: 100%; max-height: 300px; object-fit: cover;",
          })
        );
      }
    }

    if (candle.video) {
      const btnVideo = el("button", {
        type: "button",
        className: "pill-toggle active",
        textContent: "Presentación en video",
      });
      const btnPhoto = el("button", {
        type: "button",
        className: "pill-toggle",
        textContent: "Fotografía",
      });
      btnVideo.addEventListener("click", () => {
        showVideo = true;
        btnVideo.classList.add("active");
        btnPhoto.classList.remove("active");
        renderMedia();
      });
      btnPhoto.addEventListener("click", () => {
        showVideo = false;
        btnPhoto.classList.add("active");
        btnVideo.classList.remove("active");
        renderMedia();
      });
      body.appendChild(el("div", { className: "media-toggle-row" }, [btnVideo, btnPhoto]));
    }

    renderMedia();
    body.appendChild(mediaHolder);
    body.appendChild(el("p", { textContent: `Contenido neto: ${candle.netWeight} · Precio: ${formatCop(candle.priceCop)}` }));
    body.appendChild(
      el("p", {
        textContent:
          candle.description ||
          "Descripción del aroma pendiente de confirmación por LUMINAR.",
      })
    );
    if (candle.extraPhotos && candle.extraPhotos.length > 0) {
      body.appendChild(el("h3", { textContent: "Galería del producto" }));
      body.appendChild(
        el(
          "div",
          { className: "detail-gallery-strip" },
          [candle.photo, ...candle.extraPhotos].map((src) =>
            el("img", { src, alt: `Vista ${candle.name}` })
          )
        )
      );
    }
    body.appendChild(el("h3", { textContent: "Tarjeta de uso y cuidado (incluida con esta vela)" }));
    const careList = el("ul", { style: "margin:0; padding-left:18px; display:grid; gap:4px; font-size:0.88rem;" });
    CARE_CARD_SECTIONS.forEach((item) => careList.appendChild(el("li", { textContent: item })));
    body.appendChild(
      el("div", { className: "detail-care-box" }, [
        el("img", {
          src: candle.careCard,
          alt: `Tarjeta de uso y cuidado ${candle.name}`,
        }),
        careList,
      ])
    );
    body.appendChild(el("h3", { textContent: "Etiqueta original" }));
    body.appendChild(el("img", { src: candle.label, alt: `Etiqueta ${candle.name}`, style: "border-radius: 14px; border: 1px solid #d8c9b4;" }));
    body.appendChild(el("h3", { textContent: "Ingredientes y cuidados (etiqueta posterior)" }));
    body.appendChild(el("p", { textContent: "Ingredientes: Cera vegetal, fragancia, aceites esenciales. Elaborado por Luminar · Pasto, Nariño." }));
    body.appendChild(el("img", { src: "assets/etiqueta_reverso.png", alt: "Etiqueta posterior LUMINAR", style: "border-radius: 14px;" }));
    const ul = el("ul");
    CARE_TIPS.forEach((tip) => ul.appendChild(el("li", { textContent: tip })));
    body.appendChild(ul);
    body.appendChild(
      el("button", {
        type: "button",
        className: "btn btn-primary btn-lg btn-block",
        textContent: `Agregar al carrito · ${formatCop(candle.priceCop)}`,
        onClick: () => {
          addCandle(candle.id);
          modal.close();
        },
      })
    );
    modal.showModal();
  }

  function renderCartModal() {
    const body = document.getElementById("cartModalBody");
    if (!body) return;
    body.replaceChildren();

    if (state.checkoutStep === "receipt" && state.latestOrder) {
      const order = state.latestOrder;
      body.appendChild(el("span", { className: "status-pill", textContent: `Estado: ${order.status}` }));
      body.appendChild(el("h3", { textContent: `Pedido ${order.orderNumber}` }));
      body.appendChild(
        el("p", {
          textContent:
            "Tu pedido quedó registrado localmente en este navegador. No se simula cobro ni verificación automática: permanece en estado \"Pendiente de pago\".",
        })
      );
      body.appendChild(el("p", { textContent: `Total productos: ${formatCop(order.productsTotalCop)}` }));
      body.appendChild(
        el("p", {
          textContent: `Envío (${order.city}, ${order.department}): ${
            order.shippingFeeCop !== null ? formatCop(order.shippingFeeCop) : "Por confirmar"
          }`,
        })
      );
      body.appendChild(el("p", { textContent: `Método de pago: ${order.paymentMethod}` }));
      body.appendChild(
        el("button", {
          type: "button",
          className: "btn btn-outline btn-block",
          textContent: "Copiar resumen del pedido",
          onClick: async () => {
            try {
              await navigator.clipboard.writeText(buildOrderSummaryText(order));
              showToast("Resumen copiado al portapapeles");
            } catch {
              showToast("No fue posible copiar automáticamente");
            }
          },
        })
      );
      body.appendChild(
        el("button", {
          type: "button",
          className: "btn btn-primary btn-block",
          textContent: "Listo",
          onClick: () => {
            state.checkoutStep = "form";
            state.latestOrder = null;
            document.getElementById("cartModal").close();
          },
        })
      );
      return;
    }

    const summary = calculateCartSummary(state.cart, parseShippingFee());
    if (summary.totalUnits === 0) {
      body.appendChild(
        el("img", {
          src: "assets/foto_empaque_coleccion_completa.jpg",
          alt: "Colección Completa LUMINAR",
          style: "border-radius: 16px;",
        })
      );
      body.appendChild(el("h3", { textContent: "Tu carrito está vacío" }));
      body.appendChild(
        el("p", {
          textContent: "Agrega velas individuales a $15.000 COP c/u o la Colección Completa de 5 velas por $70.000 COP.",
        })
      );
      body.appendChild(
        el("button", {
          type: "button",
          className: "btn btn-gold btn-block",
          textContent: "Agregar Colección Completa ($70.000 COP)",
          onClick: () => {
            addCompleteCollection();
            renderCartModal();
          },
        })
      );
      return;
    }

    if (summary.completeCollectionsCount > 0) {
      body.appendChild(
        el("div", { className: "collection-banner" }, [
          el("img", { src: "assets/foto_empaque_coleccion_completa.jpg", alt: "Empaque Colección Completa" }),
          el("div", {}, [
            el("strong", {
              textContent:
                summary.completeCollectionsCount === 1
                  ? "¡Colección Completa aplicada!"
                  : `¡${summary.completeCollectionsCount} Colecciones Completas aplicadas!`,
            }),
            el("p", {
              style: "margin: 2px 0 0; font-size: 0.85rem;",
              textContent: `5 velas: $75.000 COP → $70.000 COP. Ahorro: -${formatCop(summary.collectionDiscountCop)}.`,
            }),
          ]),
        ])
      );
    } else if (summary.missingForNext.length > 0 && summary.missingForNext.length < 5) {
      body.appendChild(
        el("p", {
          style: "background:#fff6d6; padding:10px 12px; border-radius:12px; margin:0; font-size:0.86rem;",
          textContent: `El descuento de $5.000 COP aplica solo al reunir los 5 aromas distintos. Te faltan: ${summary.missingForNext.map((c) => c.name).join(", ")}.`,
        })
      );
    }

    summary.items.forEach(({ candle, quantity, lineSubtotalCop }) => {
      body.appendChild(
        el("div", { className: "cart-line" }, [
          el("img", { src: candle.photo, alt: candle.name }),
          el("div", { className: "cart-line-info" }, [
            el("strong", { textContent: candle.name }),
            el("div", {
              style: "font-size: 0.84rem; color: #61567d;",
              textContent: `${formatCop(candle.priceCop)} c/u · Subtotal: ${formatCop(lineSubtotalCop)}`,
            }),
          ]),
          el("div", { className: "stepper", style: "flex: 0 0 auto; min-width: 110px;" }, [
            el("button", {
              type: "button",
              textContent: "−",
              onClick: () => {
                decrementCandle(candle.id);
                renderCartModal();
              },
            }),
            el("span", { textContent: String(quantity) }),
            el("button", {
              type: "button",
              textContent: "+",
              onClick: () => {
                addCandle(candle.id);
                renderCartModal();
              },
            }),
          ]),
          el("button", {
            type: "button",
            className: "btn btn-outline btn-sm",
            textContent: "Quitar",
            onClick: () => {
              removeCandle(candle.id);
              renderCartModal();
            },
          }),
        ])
      );
    });

    const totalsBox = el("div", { className: "totals-box" }, [
      el("div", { className: "total-row" }, [
        el("span", { textContent: `Subtotal productos (${summary.totalUnits} velas)` }),
        el("span", { textContent: formatCop(summary.grossSubtotalCop) }),
      ]),
      summary.collectionDiscountCop > 0
        ? el("div", { className: "total-row", style: "color: #4F6B43;" }, [
            el("span", { textContent: `Descuento Colección Completa (${summary.completeCollectionsCount})` }),
            el("span", { textContent: `-${formatCop(summary.collectionDiscountCop)}` }),
          ])
        : null,
      el("div", { className: "total-row bold" }, [
        el("span", { textContent: "Total productos" }),
        el("span", { textContent: formatCop(summary.productsTotalCop) }),
      ]),
      el("div", { className: "total-row" }, [
        el("span", { textContent: "Costo de envío (por separado)" }),
        el("span", {
          textContent:
            summary.shippingFeeCop !== null ? formatCop(summary.shippingFeeCop) : "Por confirmar",
        }),
      ]),
      summary.shippingFeeCop !== null
        ? el("div", { className: "total-row bold" }, [
            el("span", { textContent: "Total estimado (productos + envío)" }),
            el("span", { textContent: formatCop(summary.grandTotalCop) }),
          ])
        : null,
      state.config.shippingConditions.trim()
        ? el("p", {
            style: "margin:2px 0 0; font-size:0.82rem; color:#61567d;",
            textContent: `Envío: ${state.config.shippingConditions.trim()}`,
          })
        : null,
    ]);
    body.appendChild(totalsBox);

    if (state.checkoutStep === "review") {
      const d = state.formDraft;
      body.appendChild(el("h3", { textContent: "Resumen antes de confirmar" }));
      body.appendChild(el("p", { textContent: `Cliente: ${d.fullName} · Tel: ${d.phone}` }));
      body.appendChild(el("p", { textContent: `Entrega: ${d.address}, ${d.city}, ${d.department}` }));
      body.appendChild(el("p", { textContent: `Pago: ${d.paymentMethod} (Estado inicial: Pendiente de pago)` }));
      body.appendChild(
        el("div", { style: "display:flex; gap:10px;" }, [
          el("button", {
            type: "button",
            className: "btn btn-outline",
            textContent: "Volver a editar",
            onClick: () => {
              state.checkoutStep = "form";
              renderCartModal();
            },
          }),
          el("button", {
            type: "button",
            className: "btn btn-primary",
            style: "flex:1;",
            textContent: "Confirmar pedido",
            onClick: () => confirmOrder(summary),
          }),
        ])
      );
      return;
    }

    // Checkout form
    body.appendChild(el("h3", { textContent: "Datos de entrega en Colombia" }));
    const form = el("form", { className: "form-grid", novalidate: true });

    form.appendChild(createInputField("Nombre completo *", "fullName", "text", state.formDraft.fullName, state.formErrors.fullName));
    form.appendChild(createInputField("Número de teléfono *", "phone", "tel", state.formDraft.phone, state.formErrors.phone));

    const deptSelect = el("select", { id: "field_department" }, [
      el("option", { value: "", textContent: "Selecciona un departamento" }),
      ...COLOMBIA_DEPARTMENTS.map((d) =>
        el("option", { value: d, textContent: d, selected: state.formDraft.department === d })
      ),
    ]);
    deptSelect.value = state.formDraft.department || "";
    deptSelect.addEventListener("change", (e) => {
      state.formDraft.department = e.target.value;
      delete state.formErrors.department;
    });
    form.appendChild(
      el("div", { className: "field-group" }, [
        el("label", { for: "field_department", textContent: "Departamento *" }),
        deptSelect,
        state.formErrors.department ? el("span", { className: "field-error", textContent: state.formErrors.department }) : null,
      ])
    );

    form.appendChild(createInputField("Ciudad o municipio *", "city", "text", state.formDraft.city, state.formErrors.city));
    form.appendChild(createInputField("Dirección de entrega *", "address", "text", state.formDraft.address, state.formErrors.address));
    form.appendChild(createInputField("Notas adicionales (opcional)", "notes", "text", state.formDraft.notes, null));

    const paymentInfoNequi =
      state.config.nequiNumber && state.config.nequiHolder
        ? `Nequi: ${state.config.nequiNumber} · Titular: ${state.config.nequiHolder}`
        : "Datos de cuenta Nequi pendientes de configuración en Ajustes.";
    const paymentInfoBank =
      state.config.bankName && state.config.bankAccountNumber && state.config.bankAccountHolder
        ? `${state.config.bankName} (${state.config.bankAccountType || "Cuenta"}): ${state.config.bankAccountNumber} · Titular: ${state.config.bankAccountHolder}`
        : "Datos bancarios pendientes de configuración en Ajustes.";

    ["Nequi", "Transferencia bancaria"].forEach((method) => {
      const selected = state.formDraft.paymentMethod === method;
      const card = el(
        "label",
        {
          className: `payment-card${selected ? " selected" : ""}`,
          onClick: () => {
            state.formDraft.paymentMethod = method;
            renderCartModal();
          },
        },
        [
          el("div", { style: "display:flex; align-items:center; gap:8px;" }, [
            el("input", { type: "radio", name: "paymentMethod", value: method, checked: selected }),
            el("strong", { textContent: method }),
          ]),
          selected
            ? el("span", {
                style: "font-size:0.84rem; color:#61567d;",
                textContent: method === "Nequi" ? paymentInfoNequi : paymentInfoBank,
              })
            : null,
        ]
      );
      form.appendChild(card);
    });

    form.addEventListener("submit", (e) => {
      e.preventDefault();
      const d = state.formDraft;
      const errors = {};
      if (d.fullName.trim().length < 3) errors.fullName = "Ingresa tu nombre completo";
      if (d.phone.replace(/\D/g, "").length < 7) errors.phone = "Ingresa un teléfono válido";
      if (!d.department) errors.department = "Selecciona un departamento";
      if (d.city.trim().length < 2) errors.city = "Ingresa tu ciudad o municipio";
      if (d.address.trim().length < 5) errors.address = "Ingresa tu dirección de entrega";
      state.formErrors = errors;
      if (Object.keys(errors).length === 0) {
        state.checkoutStep = "review";
      }
      renderCartModal();
    });

    form.appendChild(
      el("button", {
        type: "submit",
        className: "btn btn-primary btn-lg btn-block",
        textContent: "Revisar resumen del pedido",
      })
    );
    body.appendChild(form);
  }

  function createInputField(labelText, key, type, value, errorText) {
    const input = el("input", {
      id: `field_${key}`,
      type,
      value: value || "",
    });
    input.addEventListener("input", (e) => {
      state.formDraft[key] = e.target.value;
      delete state.formErrors[key];
    });
    return el("div", { className: "field-group" }, [
      el("label", { for: `field_${key}`, textContent: labelText }),
      input,
      errorText ? el("span", { className: "field-error", textContent: errorText }) : null,
    ]);
  }

  function confirmOrder(summary) {
    const d = state.formDraft;
    const now = new Date();
    const orderNumber = "LUM-" + String(now.getTime()).slice(-6);
    const order = {
      orderNumber,
      createdAt: now.toLocaleString("es-CO"),
      customerName: d.fullName.trim(),
      customerPhone: d.phone.trim(),
      department: d.department,
      city: d.city.trim(),
      address: d.address.trim(),
      notes: d.notes.trim(),
      paymentMethod: d.paymentMethod,
      items: summary.items.map((i) => ({
        name: i.candle.name,
        quantity: i.quantity,
        lineSubtotalCop: i.lineSubtotalCop,
      })),
      grossSubtotalCop: summary.grossSubtotalCop,
      collectionDiscountCop: summary.collectionDiscountCop,
      productsTotalCop: summary.productsTotalCop,
      shippingFeeCop: summary.shippingFeeCop,
      status: "Pendiente de pago",
    };

    state.orders.unshift(order);
    saveJson(STORAGE_KEYS.orders, state.orders);
    state.cart = {};
    saveJson(STORAGE_KEYS.cart, state.cart);
    state.formDraft = {
      fullName: "",
      phone: "",
      department: "",
      city: "",
      address: "",
      paymentMethod: "Nequi",
      notes: "",
    };
    state.latestOrder = order;
    state.checkoutStep = "receipt";
    renderCatalog();
    updateCartBadge();
    renderCartModal();
    showToast(`Pedido ${order.orderNumber} registrado (Pendiente de pago)`);
  }

  function buildOrderSummaryText(order) {
    const itemsText = order.items
      .map((i) => `- ${i.quantity}x ${i.name}: ${formatCop(i.lineSubtotalCop)}`)
      .join("\n");
    const shipping =
      order.shippingFeeCop !== null ? formatCop(order.shippingFeeCop) : "Por confirmar";
    return [
      `PEDIDO ${order.orderNumber} — LUMINAR`,
      `Estado: ${order.status}`,
      `Fecha: ${order.createdAt}`,
      "",
      "Productos:",
      itemsText,
      `Subtotal: ${formatCop(order.grossSubtotalCop)}`,
      order.collectionDiscountCop > 0
        ? `Descuento Colección Completa: -${formatCop(order.collectionDiscountCop)}`
        : null,
      `Total productos: ${formatCop(order.productsTotalCop)}`,
      `Envío (${order.city}, ${order.department}): ${shipping}`,
      "",
      `Cliente: ${order.customerName}`,
      `Teléfono: ${order.customerPhone}`,
      `Dirección: ${order.address}, ${order.city}, ${order.department}`,
      `Método de pago: ${order.paymentMethod}`,
      order.notes ? `Notas: ${order.notes}` : null,
    ]
      .filter((line) => line !== null)
      .join("\n");
  }

  function renderConfigModal() {
    const body = document.getElementById("configModalBody");
    if (!body) return;
    body.replaceChildren();

    body.appendChild(
      el("p", {
        style: "margin:0; color:#61567d; font-size:0.9rem;",
        textContent:
          "Campos editables guardados en este navegador (localStorage). LUMINAR no inventa cuentas bancarias, tarifas de envío ni canales hasta que los ingreses aquí.",
      })
    );

    const draft = { ...state.config };
    const fields = [
      ["nequiNumber", "Número Nequi (pendiente)"],
      ["nequiHolder", "Titular cuenta Nequi (pendiente)"],
      ["bankName", "Banco transferencia (pendiente)"],
      ["bankAccountType", "Tipo de cuenta (Ahorros / Corriente)"],
      ["bankAccountNumber", "Número de cuenta bancaria (pendiente)"],
      ["bankAccountHolder", "Titular cuenta bancaria (pendiente)"],
      ["shippingFeeCop", "Tarifa estándar de envío en COP (dejar vacío si es por confirmar)"],
      ["shippingConditions", "Condiciones y tiempos de envío (pendiente)"],
      ["whatsappNumber", "Número comercial de WhatsApp (cuando esté disponible)"],
      ["instagram", "Instagram oficial (opcional)"],
      ["facebook", "Facebook oficial (opcional)"],
      ["tiktok", "TikTok oficial (opcional)"],
      ["brandHistory", "Historia oficial de LUMINAR (opcional)"],
    ];

    const form = el("form", { className: "form-grid" });
    fields.forEach(([key, label]) => {
      const input =
        key === "brandHistory"
          ? el("textarea", { rows: 3 })
          : el("input", { type: "text", value: draft[key] || "" });
      if (key === "brandHistory") {
        input.value = draft[key] || "";
      }
      input.addEventListener("input", (e) => {
        draft[key] = e.target.value;
      });
      form.appendChild(el("div", { className: "field-group" }, [el("label", { textContent: label }), input]));
    });

    form.appendChild(
      el("button", {
        type: "submit",
        className: "btn btn-primary btn-block",
        textContent: "Guardar configuración local",
      })
    );
    form.addEventListener("submit", (e) => {
      e.preventDefault();
      state.config = draft;
      saveJson(STORAGE_KEYS.config, state.config);
      renderDynamicBrandInfo();
      showToast("Configuración guardada localmente");
      document.getElementById("configModal").close();
    });
    body.appendChild(form);

    body.appendChild(el("h3", { textContent: `Pedidos locales (${state.orders.length})` }));
    if (state.orders.length === 0) {
      body.appendChild(el("p", { textContent: "Aún no hay pedidos registrados en este navegador." }));
    } else {
      state.orders.forEach((o) => {
        body.appendChild(
          el("div", { className: "totals-box" }, [
            el("div", { className: "total-row" }, [
              el("strong", { textContent: o.orderNumber }),
              el("span", { className: "status-pill", textContent: o.status }),
            ]),
            el("span", { textContent: `${o.customerName} · ${o.city}, ${o.department}` }),
            el("span", {
              textContent: `Productos: ${formatCop(o.productsTotalCop)} · ${o.paymentMethod}`,
            }),
          ])
        );
      });
    }
  }

  function init() {
    renderCatalog();
    renderCareCardsStrip();
    renderAromasShowcase();
    renderFaqs();
    renderDynamicBrandInfo();
    updateCartBadge();

    document.querySelectorAll("[data-adaptive-video]").forEach((shell) => {
      const video = shell.querySelector("video");
      if (video) {
        const src = video.querySelector("source")?.getAttribute("src") || "";
        const isPortraitDefault =
          src.includes("presentacion_coleccion") ||
          src.includes("vela_citricos") ||
          src.includes("segunda_vida") ||
          src.includes("opinion_cliente");
        bindAdaptiveVideoShell(video, shell, isPortraitDefault);
      }
    });

    document.getElementById("heroPhotoTab").addEventListener("click", () => {
      document.getElementById("heroPhotoTab").classList.add("active");
      document.getElementById("heroVideoTab").classList.remove("active");
      document.getElementById("heroPhotoView").hidden = false;
      document.getElementById("heroVideoView").hidden = true;
      document.getElementById("heroVideoEl").pause();
    });
    document.getElementById("heroVideoTab").addEventListener("click", () => {
      document.getElementById("heroVideoTab").classList.add("active");
      document.getElementById("heroPhotoTab").classList.remove("active");
      document.getElementById("heroPhotoView").hidden = true;
      document.getElementById("heroVideoView").hidden = false;
    });

    document.getElementById("packagingFullBtn").addEventListener("click", () => {
      document.getElementById("packagingFullBtn").classList.add("active");
      document.getElementById("packagingEmptyBtn").classList.remove("active");
      document.getElementById("packagingPreviewImg").src = "assets/foto_empaque_coleccion_completa.jpg";
    });
    document.getElementById("packagingEmptyBtn").addEventListener("click", () => {
      document.getElementById("packagingEmptyBtn").classList.add("active");
      document.getElementById("packagingFullBtn").classList.remove("active");
      document.getElementById("packagingPreviewImg").src = "assets/foto_empaque_coleccion_vacio.png";
    });

    document.getElementById("heroAddCollectionBtn").addEventListener("click", addCompleteCollection);
    document.getElementById("promoAddCollectionBtn").addEventListener("click", addCompleteCollection);

    const openCart = () => {
      state.checkoutStep = "form";
      renderCartModal();
      document.getElementById("cartModal").showModal();
    };
    document.getElementById("openCartBtn").addEventListener("click", openCart);
    document.getElementById("floatingCartBtn").addEventListener("click", openCart);
    document.getElementById("closeCartBtn").addEventListener("click", () => {
      document.getElementById("cartModal").close();
    });

    const detailModal = document.getElementById("productDetailModal");
    detailModal.addEventListener("close", () => {
      detailModal.querySelectorAll("video").forEach((v) => v.pause());
    });
    document.getElementById("closeDetailBtn").addEventListener("click", () => {
      detailModal.close();
    });

    const openInfographic = () => {
      openImageLightbox(
        "assets/infografia_segunda_vida.png",
        "LUMINAR · Envases con nueva vida",
        "Infografía LUMINAR: Portalápices, Macetas y Joyeros"
      );
    };
    document.getElementById("openInfographicBtn").addEventListener("click", openInfographic);
    document.getElementById("infographicPreviewImg").addEventListener("click", openInfographic);
    document.getElementById("closeLightboxBtn").addEventListener("click", () => {
      document.getElementById("imageLightboxModal").close();
    });

    document.getElementById("openConfigBtn").addEventListener("click", () => {
      renderConfigModal();
      document.getElementById("configModal").showModal();
    });
    document.getElementById("closeConfigBtn").addEventListener("click", () => {
      document.getElementById("configModal").close();
    });

    document.querySelectorAll("dialog.luminar-dialog").forEach((dlg) => {
      dlg.addEventListener("click", (e) => {
        if (e.target === dlg) dlg.close();
      });
    });
  }

  document.addEventListener("DOMContentLoaded", init);
}

if (typeof module !== "undefined" && module.exports) {
  module.exports = { calculateCartSummary, LUMINAR_PRICES, CANDLES };
}
