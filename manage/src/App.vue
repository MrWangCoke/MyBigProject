<template>
  <router-view></router-view>
</template>

<style>
/* 这一段非常重要！解决侧边栏高度不够的问题 */
html, body, #app {
  margin: 0;
  padding: 0;
  width: 100%;
  height: 100%;
}
</style>