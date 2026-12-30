'use strict';

angular.module('app', [ 'ng-backstretch']);

var app = angular.module('app');

app.controller('demoController', function($scope){
  $scope.images = [
    '/GFSimg/IMG_7751-res.jpg',
    '/GFSimg/IMG_7877-res.jpg',
    '/GFSimg/IMG_7881-res.jpg',
    '/GFSimg/IMG_8124-res.jpg',
    '/GFSimg/IMG_8130-res.jpg'
  ];
});