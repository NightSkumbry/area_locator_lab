<template>
  <header class="page-header">
    <div class="header-container">
      <div class="header-left">
        <h1 class="header-name">{{ fullName }}</h1>
        <div class="header-meta">
          <span class="header-group">Группа: {{ group }}</span>
          <span class="header-variant">Вариант: {{ variant }}</span>
        </div>
      </div>
      <div class="header-right">
        <div class="header-links">
          <a href="https://github.com/NightSkumbry" target="_blank" rel="noopener">
            <img src="https://cdn.jsdelivr.net/npm/simple-icons@11.15.0/icons/github.svg" alt="GitHub" />
          </a>
          <a href="https://t.me/night_skumbry" target="_blank" rel="noopener">
            <img src="https://cdn.jsdelivr.net/npm/simple-icons@11.15.0/icons/telegram.svg" alt="Telegram" />
          </a>
          <a href="https://clck.ru/3PJJkE" target="_blank" rel="noopener">
            <img src="https://cdn.jsdelivr.net/npm/simple-icons@11.15.0/icons/youtube.svg" alt="YouTube" />
          </a>
          <a href="https://steamcommunity.com/id/night_skumbry" target="_blank" rel="noopener">
            <img src="https://cdn.jsdelivr.net/npm/simple-icons@11.15.0/icons/steam.svg" alt="Steam" />
          </a>
          <a href="https://link.brawlstars.com/invite/friend/ru?tag=899YUC9QU&token=ednadfns" target="_blank" rel="noopener">
            <img src="/images/icons8-brawl-stars-500.svg" alt="Brawl Stars" />
          </a>
          <a href="https://псж.онлайн" target="_blank" rel="noopener">
            <img src="/images/psg.png" alt="ПСЖ" />
          </a>
        </div>
      </div>
    </div>
  </header>
</template>

<script setup>
const fullName = "Осипов Вячеслав Витальевич"
const group = "P3219"
const variant = "5236"
</script>

<style scoped>
.page-header {
  border-bottom: 2px solid black;
  padding-bottom: 0.5em;
  font-family: cursive;
  font-size: 16px;
  margin-top: -0.67em;
}

.header-container {
  display: flex;
  justify-content: space-between;
  align-items: flex-start;
}

.header-left {
  display: flex;
  flex-direction: column;
}

.header-name {
  margin: 0;
  font-size: 1.5em;
}

.header-meta {
  display: flex;
  gap: 1em;
}

.header-group,
.header-variant {
  margin: 0;
}

.header-right {
  margin-top: 1.33em;
  margin-right: 0.67em;
}

.header-links {
  display: flex;
  gap: 10px;
}

.header-links img {
  width: 2em;
  height: 2em;
}
</style>