<script setup lang="ts">
import { onBeforeUnmount, onMounted, ref } from "vue";

interface LightboxState {
  visible: boolean;
  src: string;
  alt: string;
}

const state = ref<LightboxState>({ visible: false, src: "", alt: "" });
const overlay = ref<HTMLElement | null>(null);

const close = () => {
  state.value.visible = false;
  state.value.src = "";
  state.value.alt = "";
};

const open = (img: HTMLImageElement) => {
  state.value.src = img.currentSrc || img.src;
  state.value.alt = img.alt || "";
  state.value.visible = true;
};

const onKeydown = (event: KeyboardEvent) => {
  if (event.key === "Escape") {
    close();
  }
};

// 滚动/滑动时自动退出灯箱
const onWheel = () => close();
const onTouchMove = () => close();

const onClick = (event: MouseEvent) => {
  const target = event.target as HTMLElement;
  const img = target.closest<HTMLImageElement>(".vp-doc img");

  // 点击图片外任意位置（遮罩）退出
  if (target.classList.contains("lightbox-overlay")) {
    close();
    return;
  }

  if (!img) return;
  if (img.closest(".lightbox")) return;

  open(img);
};

onMounted(() => {
  document.addEventListener("click", onClick);
  document.addEventListener("keydown", onKeydown);
  window.addEventListener("wheel", onWheel, { passive: true });
  document.addEventListener("touchmove", onTouchMove, { passive: true });
});

onBeforeUnmount(() => {
  document.removeEventListener("click", onClick);
  document.removeEventListener("keydown", onKeydown);
  window.removeEventListener("wheel", onWheel);
  document.removeEventListener("touchmove", onTouchMove);
});
</script>

<template>
  <Teleport to="body">
    <Transition name="lightbox-fade">
      <div
        v-if="state.visible"
        ref="overlay"
        class="lightbox-overlay"
        role="dialog"
        aria-modal="true"
        :aria-label="state.alt || '图片预览'"
        @click="close"
        @keydown.esc="close"
      >
        <span v-if="state.alt" class="lightbox-caption">{{ state.alt }}</span>
        <figure class="lightbox-figure" @click.stop>
          <img :src="state.src" :alt="state.alt" class="lightbox-image" />
        </figure>
      </div>
    </Transition>
  </Teleport>
</template>

<style scoped>
.lightbox-overlay {
  position: fixed;
  inset: 0;
  z-index: 1000;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 24px;
  background: transparent;
  backdrop-filter: blur(14px);
  cursor: zoom-out;
}

.lightbox-caption {
  position: absolute;
  top: 16px;
  left: 0;
  right: 0;
  margin: 0 auto;
  width: fit-content;
  max-width: 90%;
  overflow: hidden;
  text-overflow: ellipsis;
  white-space: nowrap;
  color: #666;
  font-size: 14px;
  pointer-events: none;
}

.lightbox-figure {
  margin: 0;
  max-width: 100%;
  max-height: 100%;
  cursor: default;
}

.lightbox-image {
  display: block;
  max-width: 100%;
  max-height: calc(100vh - 100px);
  width: auto;
  height: auto;
  margin: 0 auto;
  border-radius: 6px;
  box-shadow: 0 12px 48px rgba(0, 0, 0, 0.18);
}

/* 过渡动画 */
.lightbox-fade-enter-active,
.lightbox-fade-leave-active {
  transition: opacity 0.22s ease;
}

.lightbox-fade-enter-from,
.lightbox-fade-leave-to {
  opacity: 0;
}

.lightbox-fade-enter-active .lightbox-image,
.lightbox-fade-leave-active .lightbox-image {
  transition: transform 0.22s ease;
}

.lightbox-fade-enter-from .lightbox-image,
.lightbox-fade-leave-to .lightbox-image {
  transform: scale(0.92);
}
</style>
