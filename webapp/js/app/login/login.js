'use strict';

angular.module('app', [ 'ng-backstretch']);

var app = angular.module('app');

app.controller('demoController', function($scope){
  $scope.images = [
    'img/WaterContainerShip_2.gif'
    /*'img/loginscreen31.jpg'*/
  ];
  
  
  $scope.user = {
          email : '',
          encryptemail : '',
          encryptpassword:''
      }


  

  $scope.loginencrypt = function() {
      $scope.user.encryptemail = commonEncrypt($scope.user.email);
      $scope.user.encryptpassword = commonEncrypt($scope.user.password);
console.log( $scope.user.encryptemail,$scope.user.encryptpassword)
  }


  function commonDecrypt(value) {
      if (value != null && value != "" && value != undefined) {
          var secretkeys = "7061737323313233";
          var key = CryptoJS.enc.Utf8.parse(secretkeys);
          var iv = CryptoJS.enc.Utf8.parse(secretkeys);
          var decrypted = CryptoJS.AES.decrypt(value, key, {
              keySize : 16,
              iv : iv,
              mode : CryptoJS.mode.CBC,
              padding : CryptoJS.pad.Pkcs7,
          });

          return decrypted.toString(CryptoJS.enc.Utf8);
      } else
          return "";
  }

  function commonEncrypt(value) {
      if (value != null && value != "" && value != undefined) {
          var secretkeys = "7061737323313233";
          var key = CryptoJS.enc.Utf8.parse(secretkeys);
          var iv = CryptoJS.enc.Utf8.parse(secretkeys);
          var encrypted = CryptoJS.AES.encrypt(value, key, {
              keySize : 16,
              iv : iv,
              mode : CryptoJS.mode.CBC,
              padding : CryptoJS.pad.Pkcs7,
          });
          // let eHex = CryptoJS.enc.Hex.stringify(encrypted.ciphertext);
          return encrypted.toString();
      } else
          return "";

  }
    
});


app.controller('demoControllerCustomer', function($scope){
    $scope.customerImages = [
      'img/slider3.jpg'
      /*'img/loginscreen31.jpg'*/
    ];
 

/*$scope.user = {
        email : '',
        encryptemail : '',
        encryptpassword:''
    }


$scope.loginencrypt();

$scope.loginencrypt = function() {
    $scope.user.encryptemail = commonDecrypt("vfdsdc");
    $scope.user.encryptpassword = commonDecrypt("hbds");
       }


function commonDecrypt(value) {
    if (value != null && value != "" && value != undefined) {
        var secretkeys = "7061737323313233";
        var key = CryptoJS.enc.Utf8.parse(secretkeys);
        var iv = CryptoJS.enc.Utf8.parse(secretkeys);
        var decrypted = CryptoJS.AES.decrypt(value, key, {
            keySize : 16,
            iv : iv,
            mode : CryptoJS.mode.CBC,
            padding : CryptoJS.pad.Pkcs7,
        });

        return decrypted.toString(CryptoJS.enc.Utf8);
    } else
        return "";
}

function commonEncrypt(value) {
    if (value != null && value != "" && value != undefined) {
        var secretkeys = "7061737323313233";
        var key = CryptoJS.enc.Utf8.parse(secretkeys);
        var iv = CryptoJS.enc.Utf8.parse(secretkeys);
        var encrypted = CryptoJS.AES.encrypt(value, key, {
            keySize : 16,
            iv : iv,
            mode : CryptoJS.mode.CBC,
            padding : CryptoJS.pad.Pkcs7,
        });
        // let eHex = CryptoJS.enc.Hex.stringify(encrypted.ciphertext);
        return encrypted.toString();
    } else
        return "";

}*/

});