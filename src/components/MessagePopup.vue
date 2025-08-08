<template>
  <div v-if="visible" class="popup-overlay" @click="closeOnOverlay ? close() : null">
    <div class="popup-container" @click.stop>
      <div class="popup-content">
        <div class="popup-header">
          <h3>{{ title }}</h3>
          <button class="close-btn" @click="close">×</button>
        </div>
        <div class="popup-body">
          <p>{{ message }}</p>
        </div>
        <div class="popup-footer">
          <button class="btn primary" @click="close">确定</button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'MessagePopup',
  props: {
    title: {
      type: String,
      default: '提示'
    },
    message: {
      type: String,
      required: true
    },
    visible: {
      type: Boolean,
      default: false
    },
    closeOnOverlay: {
      type: Boolean,
      default: true
    }
  },
  methods: {
    close() {
      this.$emit('update:visible', false);
    }
  }
}
</script>

<style scoped>
.popup-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background-color: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
  z-index: 2000;
}

.popup-container {
  background-color: white;
  border-radius: 8px;
  width: 90%;
  max-width: 400px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.2);
  animation: popup-fade-in 0.3s ease;
}

@keyframes popup-fade-in {
  from {
    opacity: 0;
    transform: translateY(-20px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.popup-header {
  padding: 15px 20px;
  border-bottom: 1px solid #eee;
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.popup-header h3 {
  margin: 0;
  font-size: 18px;
  color: #333;
}

.close-btn {
  background: none;
  border: none;
  font-size: 24px;
  cursor: pointer;
  color: #999;
}

.close-btn:hover {
  color: #333;
}

.popup-body {
  padding: 20px;
  text-align: center;
}

.popup-body p {
  margin: 0;
  font-size: 16px;
  color: #555;
  line-height: 1.5;
}

.popup-footer {
  padding: 15px 20px;
  text-align: center;
  border-top: 1px solid #eee;
}

.btn {
  display: inline-block;
  padding: 10px 24px;
  border-radius: 4px;
  text-decoration: none;
  font-weight: 500;
  font-size: 14px;
  transition: all 0.3s;
  cursor: pointer;
  border: none;
}

.btn.primary {
  background-color: #1890ff;
  color: white;
}

.btn.primary:hover {
  background-color: #40a9ff;
}
</style> 