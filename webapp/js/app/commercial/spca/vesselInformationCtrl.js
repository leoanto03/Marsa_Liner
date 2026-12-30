'use strict';
     app.controller('vesselInformationCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state) {

         //$scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
         $scope.index=[];
         $scope.checked = [];
         var index="";
         $scope.itemsByPage = 150;
         $scope.hideUploadIcon=true;
       
         //Add
         $scope.add = function(){
             $state.go('app.commercial.spca.vesselinformation.add',{isedit:false});
         };
         $scope.edit = function(vesselInfoId){
         //    alert(disbursementAcctCode);
             $state.go('app.commercial.spca.vesselinformation.edit',{vesselInfoId:vesselInfoId,isedit:true});
         };
         
         $scope.getVesselInformationList = function() {
             $scope.dataLoopCount = 0;
             $scope.showEmptyLabel = false;
             $scope.from = 0;
             $scope.to = 100;
             $scope.rowCollection = [];

             var url = 'app/vesselinformation/list?limit=' + $scope.from + '&offset=' + $scope.to;
             $http.get(url).success(function(data) {
                 console.log(data);
                 if (data.success == true) {
                     $scope.rowCollection = $scope.rowCollection.concat(data.vesselInformationDtlBean);
                 }
             });
         };

         $scope.getVesselInformationList();
        
         
    });
     
     app.factory("GetDropDownValues", function($http) {
         var list = [];

         return {
           getVessel: function() {
               $http.get('app/disbursementaccounting/getVessel').success(function(datas) {
                   console.log("vessel");
                   console.log(datas);
                  list= datas;
               }).error(function(data) {
               });

             return list;
           },
           first: function() {
             return list;
           }
         };
       });
 
     
     
     app.controller('vesselInformationAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties,$state,$stateParams,GetDropDownValues) {
         $scope.vesselInformation = {
                
                  vesselName:'',
                  vesselCode:'',         
                 credittables: [],
                 credittables1: []
                
 
         };  
         
         
        // $scope.defaultvoyageList=[];
         
         $scope.getVesselList = function() {
             var url = 'app/loadingSummary/vesselDropDownList?formCode='+$('#form_code_id').val();
             $http.get(url).success(function(data) {
                    
                 //$scope.defaultvesselist=data.vesselList;
                 $scope.vesselList  =data.vesselList;        
             }).error(function(data) {
                 logger.logError("Error Please Try Again");
             });
         };
         
         $scope.getVesselList();
         
        // $scope.vesselList=    GetDropDownValues.getVessel();
         
         var crtable =  {
              select : '',  
              vesselInfoId:'',
              noOfReefer:0.0,
              noOfReeferPercentage:0.0,
              tcpSpeed :0.0,
              consumptionType : '',
              meCons : 0.0,
              aux1Cons:0.0,
              aux2Cons:0.0,
              aux3Cons:0.0,
              boiler: 0.0,
              fo : 0.0,
              mgo : 0.0
           
          };          
       var crtable1 =  {
               select : '',  
               vesselInfoId:'',
               noOfReefer:0.0,
               noOfReeferPercentage:0.0,
               tcpSpeed :0.0,
               consumptionType : '',
               meCons : 0.0,
               aux1Cons:0.0,
               aux2Cons:0.0,
               aux3Cons:0.0,
               boiler: 0.0,
               fo : 0.0,
               mgo : 0.0
          };    
      // alert(typeof($stateParams.isedit));
       //if($stateParams.isedit=='false'){
      //     alert("tbl load");
          $scope.vesselInformation.credittables.push(crtable);    
          $scope.vesselInformation.credittables1.push(crtable1);   
     //  }
         
         $scope.isEdit =$stateParams.isedit;
         $scope.tempDropDownObj={};
         $('.datetimepick').datetimepicker({
             format : 'DD/MM/YYYY',
         });
         
         
        $scope.submit = function(vesselInformationForm) {
             $scope.save();
         };
       
         $scope.doSum =function(rowData){
            
             rowData.fo = (parseFloat(rowData.meCons)+parseFloat(rowData.aux1Cons)+parseFloat(rowData.aux2Cons)+parseFloat(rowData.aux3Cons)+parseFloat(rowData.boiler)).toFixed(2) ;
           
         } 
         
         $scope.doSum1 =function(rowData){
             
             rowData.fo = (parseFloat(rowData.aux1Cons)+parseFloat(rowData.aux2Cons)+parseFloat(rowData.aux3Cons)+parseFloat(rowData.boiler)).toFixed(2) ;
           
         } 
         
         $scope.save = function() {
             console.log("save");
          
             console.log($scope.vesselInformation);
             if($stateParams.isedit=='false'){
                // alert("save");
                 $http.post('app/vesselinformation/save', $scope.vesselInformation).success(function(result) {
                     console.log("result:::::::vessel infor save:::::::::::");
                     console.log(result);
                     if(result) {
                         logger.logSuccess("Saved successfully!");
                         $location.path('/vesselinformation/list');
                     } else {
                         logger.logError("Error in vessel infor");
                     }
                 }).error(function(result) {
                     console.log("data" + result);
                 });
            }else{
                $http.post('app/vesselinformation/update', $scope.vesselInformation).success(function(result) {
                    console.log("result:::::::vessel infor save:::::::::::");
                    console.log(result);
                    if(result) {
                        logger.logSuccess("Saved successfully!");
                        $location.path('/vesselinformation/list');
                    } else {
                        logger.logError("Error in vessel infor");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
             }
           
         };
         
     $scope.editVesselInfo = function() {
        // alert($stateParams.isedit);
        
            if($stateParams.isedit=='true'){
              //  alert("vessel info="+$stateParams.vesselInfoId);
             //   alert("if edit");
                $http.post('app/vesselinformation/edit', $stateParams.vesselInfoId).success(function(data) {
                    console.log("edit");
                    console.log(data);    
                    console.log(data.credittables1);
                    $scope.vesselInformation=data;
                    
                   
                }).error(function(data) {
                });
            } 
     }
        $scope.editVesselInfo();
 
             
           
            //add Row 
         $scope.addRow = function(tables) {    
             console.log(tables);
     //      var len = tables.length;
           var table = {
                   select : '',  
                   vesselInfoId:'',
                   noOfReefer:0.0,
                   noOfReeferPercentage:0.0,
                   tcpSpeed :0.0,
                   consumptionType : '',
                   meCons : 0.0,
                   aux1Cons:0.0,
                   aux2Cons:0.0,
                   aux3Cons:0.0,
                   boiler: 0.0,
                   fo : 0.0,
                   mgo : 0.0
           };
           tables.push(table);
         };
         
         $scope.addRow1 = function(tables) {    
             var len = $scope.vesselInformation.credittables1.length;
             var table = {
                     select : '',  
                     vesselInfoId:'',
                     noOfReefer:0.0,
                     noOfReeferPercentage:0.0,
                     tcpSpeed :0.0,
                     consumptionType : '',
                     meCons : 0.0,
                     aux1Cons:0.0,
                     aux2Cons:0.0,
                     aux3Cons:0.0,
                     boiler: 0.0,
                     fo : 0.0,
                     mgo : 0.0
             };
             $scope.vesselInformation.credittables.push(table);
           };
           $scope.removeRow22 = function(table) {
          
           
           angular.forEach(table, function(row, index) {
               var check = row.select;// $('#section' + index + ':checked').val();
               console.log(check);
               if (check) {
                   console.log("if");
                   row.remove(index);
               } else {

               }
           });
           }
         //remove Row
         $scope.removeRow = function(table) {
             $scope.tablerow = [];
             angular.forEach(table, function(row, index) {
                 var check = row.select;// $('#section' + index + ':checked').val();
                 //console.log(check);
                 if (check == undefined || check == "") {
                     console.log("if");
                     $scope.tablerow.push(row);
                 } else {

                 }
             });
             $scope.vesselInformation.credittables=$scope.tablerow;
         };
         $scope.removeRow1 = function(table) {
             $scope.tablerow = [];
             angular.forEach(table, function(row, index) {
                 var check = row.select;// $('#section' + index + ':checked').val();
                 console.log(index);
                 if (check == undefined || check == "") {
                     $scope.tablerow.push(row);
                 } else {

                 }
             });
             $scope.vesselInformation.credittables1 = $scope.tablerow;
         };
         

         $scope.cancel = function() {
             $location.path("vesselinformation/list");
         };
         
     });
