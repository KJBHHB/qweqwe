<script setup lang="ts">
import { showToast } from 'vant';
import {ref} from "vue";
const imageSrc=ref("")
const barcode=ref("")
const position=ref()
function successCallback(data:string) {
  imageSrc.value=data;
}
function errorCallback(message:string) {
  showToast(message)
}
function onClickRight(){
  // @ts-ignore
  navigator.camera.getPicture(successCallback,errorCallback);
}
function onPositionSuccess(geo:any){
  position.value=JSON.stringify(geo);
}
function onPositionError(error:any){
  position.value=JSON.stringify(error);
}
function onButtonClick(){
  navigator.geolocation.getCurrentPosition(onPositionSuccess,onPositionError)
}
function onBarcode(){
  // @ts-ignore
  cordova.plugins.barcodeScanner.scan(
    // @ts-ignore
    function (result) {
      showToast("We got a barcode\n" +
        "Result: " + result.text + "\n" +
        "Format: " + result.format + "\n" +
        "Cancelled: " + result.cancelled);
      barcode.value=result.text;
    },
    // @ts-ignore
    function (error) {
      showToast(error)
    },
    {
      preferFrontCamera : false, // iOS and Android
      showFlipCameraButton : true, // iOS and Android
      showTorchButton : true, // iOS and Android
      torchOn: true, // Android, launch with the torch switched on (if available)
      saveHistory: true, // Android, save scan history (default false)
      prompt : "请扫描二维码", // Android
      resultDisplayDuration: 500, // Android, display scanned text for X ms. 0 suppresses it entirely, default 1500
      formats : "QR_CODE,PDF_417", // default: all but PDF_417 and RSS_EXPANDED
      orientation : "portrait", // Android only (portrait|landscape), default unset so it rotates with the device
      disableAnimations : true, // iOS
      disableSuccessBeep: false // iOS and Android
    }
  );
}
</script>

<template>
  <van-nav-bar title="标题" right-text="扫一扫" @click-right="onClickRight"/>
  <van-image :src="imageSrc"></van-image>
  <van-button @click="onButtonClick">获取手机定位</van-button>
  <van-field label="手机定位" v-model="position"></van-field>
  <van-button @click="onBarcode">扫描二维码</van-button>
  <van-field label="二维码" v-model="barcode"></van-field>
</template>

<style scoped>

</style>
