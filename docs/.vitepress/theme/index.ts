import DefaultTheme from "vitepress/theme";
import type { EnhanceAppContext } from "vitepress";
import { h } from "vue";

import "./custom.css";
import ImageLightbox from "./ImageLightbox.vue";

export default {
  extends: DefaultTheme,
  Layout() {
    return h(
      DefaultTheme.Layout,
      null,
      {
        "layout-bottom": () => h(ImageLightbox),
      },
    );
  },
  enhanceApp({ app }: EnhanceAppContext) {
    app.component("ImageLightbox", ImageLightbox);
  },
};
