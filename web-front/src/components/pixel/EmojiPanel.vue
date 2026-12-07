<template>
  <div class="emoji-panel">
    <button v-for="e in emojiList" :key="e.codes" type="button" @click="$emit('select', e.char)">{{ e.char }}</button>
  </div>
</template>

<script setup>
  import emojiList from '@/assets/blog/emjio/emjio.json';

  defineEmits(['select']);
</script>
