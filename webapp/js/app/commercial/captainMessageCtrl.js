'use strict';
     app.controller('captainmessageCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state) {

         $scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
         $scope.index=[];
         $scope.checked = [];
         var index="";
         $scope.itemsByPage = 150;
         $scope.hideUploadIcon=true;
         $scope.hideAddIcon=true;
         $scope.hideEditIcon=true;
         $scope.captainMessage = {   
                 id:'',
                 text:'',
                 msgType:'ALL',
                 msgContent:'',
                 toMailId:'',
                 vesselName:'',
                 vesselCode:'',         
                 voyageNo:'',
                 fromDate:'',
                 toDate:''               
        };    
         $('.datetimepick').datetimepicker({
             format : 'DD/MM/YYYY',
         });
         //Add
         $scope.add = function(){
             $state.go('app.commercial.spca.vesselinformation.add',{isedit:false});
         };
         $scope.edit = function(vesselInfoId){
             $state.go('app.commercial.spca.vesselinformation.edit',{vesselInfoId:vesselInfoId,isedit:true});
         };
        
         
       /*  $scope.$watch('captainMessage.vesselCode', function(newValue, oldValue) {          
                console.log("vessel code");
                $scope.voyageList = [];
                if(newValue != ''){
                    $scope.getVoyage($scope.captainMessage.vesselCode);
                }
            });
         */
         
         
         $scope.getVessel= function() {
           //  var vesselList = $q.defer();               
              $http.get('app/spcareport/getVessel').success(function(data) {
                  console.log(data);
                  $scope.vesselList=data;
              }).error(function(data) {
            //      vesselList.reject("Failed to get Vessel List");
              });
           //   return vesselList.promise;
          }
         $scope.getVessel();
         
         $scope.getVoyage = function(vesselId) {     
             $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
                 console.log("voyage");
                 console.log(data);
                 $scope.voyageList = data;
             }).error(function(data) {
             });
         };
         $scope.onSearch = function() {
             $scope.dataLoopCount = 0;
             $scope.showEmptyLabel = false;
             $scope.from = 0;
             $scope.to = 100;
             $scope.rowCollection = [];
             
             $scope.captainMessage.fromDate=$('#fromDate').val();
             $scope.captainMessage.toDate=$('#toDate').val();
             
              console.log($scope.captainMessage);
              
              
             var url = 'app/captainmessage/list';
             $http.post(url,$scope.captainMessage).success(function(data) {
                 console.log(data);
                 if (data.success == true) {
                    $scope.rowCollection = $scope.rowCollection.concat(data.captainMessageBeanList);
                 }
             });
         };
         $scope.onSearch();
         
         $scope.exportExcel = function() {     
             $http.post('app/captainmessage/exportExcel', $scope.captainMessage).success(function(data) {
                 console.log("export report");
                 console.log(data);
                 if (data.success == true) {
                     $('#btnRowDivId').append('<a id="captainMsglink" stype="display:block" href="filePath/Captain_Message_ALL.xls" download="Captain_Message_ALL.xls"></a>');
                     $("#captainMsglink").bind('click', function() {
                     });
                     $('#captainMsglink').simulateClick('click');

                 } else {
                     if ($scope.dataLoopCount == 0) {
                         $scope.showEmptyLabel = true;
                     }
                     logger.logError("Error Please Try Again");
                 }
             }).error(function(data) {
             });
         };
         
         
         $scope.resetCaptainMsg = function() {     
             $scope.captainMessage=$scope.captainMessage1 = {   
                     id:'',
                     text:'',
                     msgType:'ALL',
                     msgContent:'',
                     toMailId:'',
                     vesselName:'',
                     vesselCode:'',         
                     voyageNo:'',
                     fromDate:'',
                     toDate:''               
            };    
         }
    });
     
     $.fn.simulateClick = function() {
         return this.each(function() {
             if ('createEvent' in document) {
                 var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                 evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                 this.dispatchEvent(evt);
             } else {
                 this.click(); // IE
             }
         });
     }
     
