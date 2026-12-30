<!-- settings -->
<div class="panel-heading">Settings</div>
<div class="panel-body">
 <div class="m-b-sm">
  <label class="i-switch bg-info pull-right">
   <input type="checkbox" ng-model="app.settings.headerFixed">
   <i></i>
  </label>
  Fixed header
 </div>
 <div>
  <label class="i-switch bg-info pull-right">
   <input type="checkbox" ng-model="app.settings.footerFixed">
   <i></i>
  </label>
  Fixed Footer
 </div>
 <div class="text-center padding-top-20">
  <button class="btn btn-danger" ng-click="clearLocalStorage()">
   <i class="glyphicon glyphicon-refresh"></i>
   Clear Local Storage
  </button>
 </div>
</div>
<div class="wrapper b-t b-light bg-light lter r-b">
 <div class="row row-sm">
  <div class="col-xs-12">
   <label class="i-checks block m-b" ng-click="settheme(1)">
    <input type="radio" ng-model="app.settings.themeID" value="1">
    <span class="block bg-light clearfix pos-rlt">
     <span class="active pos-abt w-full h-full bg-black-opacity text-center">
      <i class="glyphicon glyphicon-ok text-white m-t-xs"></i>
     </span>
     <b class="custom-color-1"></b>
    </span>
   </label>
   <label class="i-checks block m-b" ng-click="settheme(2)">
    <input type="radio" ng-model="app.settings.themeID" value="2">
    <span class="block bg-light clearfix pos-rlt">
     <span class="active pos-abt w-full h-full bg-black-opacity text-center">
      <i class="glyphicon glyphicon-ok text-white m-t-xs"></i>
     </span>
     <b class="custom-color-2"></b>
    </span>
   </label>
   <label class="i-checks block m-b" ng-click="settheme(3)">
    <input type="radio" ng-model="app.settings.themeID" value="3">
    <span class="block bg-light clearfix pos-rlt">
     <span class="active pos-abt w-full h-full bg-black-opacity text-center">
      <i class="glyphicon glyphicon-ok text-white m-t-xs"></i>
     </span>
     <b class="custom-color-3"></b>
    </span>
   </label>
   <label class="i-checks block" ng-click="settheme(4)">
    <input type="radio" ng-model="app.settings.themeID" value="4">
    <span class="block bg-light clearfix pos-rlt">
     <span class="active pos-abt w-full h-full bg-black-opacity text-center">
      <i class="glyphicon glyphicon-ok text-white m-t-xs"></i>
     </span>
     <b class="custom-color-4"></b>
    </span>
   </label>
   <label class="i-checks block" ng-click="settheme(5)">
    <input type="radio" ng-model="app.settings.themeID" value="5">
    <span class="block bg-light clearfix pos-rlt">
     <span class="active pos-abt w-full h-full bg-black-opacity text-center">
      <i class="glyphicon glyphicon-ok text-white m-t-xs"></i>
     </span>
     <b class="custom-color-5" style="background: red;"></b>
    </span>
   </label>
  </div>
 </div>
</div>
<!-- /settings -->