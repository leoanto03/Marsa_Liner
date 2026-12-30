'use strict';
app.controller('pendingProformaSearchCtrl', function(sharedProperties, $scope, $rootScope, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $controller, $timeout) {
   
    

    $scope.vesselList = [];
    $scope.slotList = [];
    $scope.stackList = [];

    $scope.polList = [];
    $scope.podList = [];
    $scope.bookdtlList = [];
    $scope.rowCollection1 = [];
    $scope.proforma= false;
    $scope.freight=false;
   
    $scope. pendingproformasummary = {
  
       
        vesselName : '',
        vesselId : '',
        voyageNo : '',
        slot : '',
        slotshortName : '',
        stack : '',
        polMultiSelectList : [],
        podMultiSelectList : [],
        bookDtlId:''
       
     
    };

     $http.get('app/pendingproforma/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
            $scope.vesselList = data.vesselList;
            //$scope.messageHeaderList = data.polPodSummaryHeaderList;
        });
     
     
     
     $scope.$watch('pendingproformasummary.vesselId', function(newValue, oldValue) {
         $scope.pendingproformasummary.voyageNo = '';
         $scope.pendingproformasummary.sectorId = '';
         $scope.voyageList = [];
         if (newValue != '') {
             $scope.onChangeVessel($scope.pendingproformasummary.vesselId);

         }
     });
    

     $scope.onChangeVessel = function(vesselId) {
         $http.get('app/pendingproforma/voyageList?vesselCode='+vesselId).success(function(data) {

             $scope.voyageList = data;
          $scope.robList = [];
             $scope.isRobView = false;

         });
     };
     
     
     $http.get('app/pendingproforma/slot').success(function(datas) {
         $scope.slotList = datas.slotList;
     });
     
     
     $http.get('app/pendingproforma/stack').success(function(datas) {
         $scope.stackList = datas.stackList;
     });
     
     
     
  $("#pol").multiselect({
         maxHeight : 200,
         includeSelectAllOption : true,
         disableIfEmpty : true,
     });

     $("#pod").multiselect({
         maxHeight : 200,
         includeSelectAllOption : true,
         disableIfEmpty : true,
     });
     
     
     
     $scope.$watch('pendingproformasummary.voyageNo', function(newValue, oldValue) {
        // $scope.bookingSummary.sectorId = '';
        // $scope.sectorList = [];
         $scope.portList = [];
         if (newValue != '') {
             //$scope.onChangeVoyage($scope.bookingSummary.voyageNo);
             $scope.FetchPort($scope.pendingproformasummary.voyageNo);
            // $scope.getRobList();
         }
     });
     
     
      $scope.FetchPort = function(voyageNo) {
         $http.post('app/pendingproforma/pol', voyageNo).success(function(data) {
             $scope.hansonpol = [];
             angular.forEach(data.polList, function(value, key) {
                 $scope.hansonpol.push(value.id);
             });
             $scope.polList = angular.copy($scope.hansonpol);
             console.log("$scope.polList");
             console.log($scope.polList)

             $timeout(function() {
                 $('#pol').multiselect('deselectAll', false);
                 $('#pol').multiselect('updateButtonText');
                 $("#pol").multiselect('rebuild');
             }, 2, false);

         });

         $http.post('app/pendingproforma/pod', voyageNo).success(function(data) {
             $scope.hansonpod = [];
             angular.forEach(data.podList, function(value, key) {
                 $scope.hansonpod.push(value.id);
             });
             $scope.podList = angular.copy($scope.hansonpod);
             $timeout(function() {
                 $('#pod').multiselect('deselectAll', false);
                 $('#pod').multiselect('updateButtonText');
                 $("#pod").multiselect('rebuild');
             }, 2, false);

         });

     };

     
   $http.get('app/pendingproforma/bookingdtlList').success(function(data) {
         $scope.bookdtlList = data.bookdtlList;
        
     });
     
   
 $scope.pendingProformaSummary = {
           
           vesselName : '',
           vesselId : '',
           voyageNo : '',
           slot : '',
           slotshortName : '',
           stack : '',
           polMultiSelectList : [],
           podMultiSelectList : [],
           bookDtlId:'',
           pol:'',
           pod:''
       };
 
         
     
     
     
       $scope.searchpendingproformadtl = function() {
           $scope.rowCollection = [];
           $scope.proforma= true;
          
           $scope.freight=false;

           console.log(" $scope.pendingproformasummary")
           console.log($scope.pendingProformaSummary)
           
           if($scope.pendingproformasummary.vesselId != undefined && $scope.pendingproformasummary.vesselId != ''){
           
           $http.post('app/pendingproforma/searchInvoiceDtl', $scope.pendingproformasummary).success(function(data) {
               
          
               
               if (data.success == true) {

                   angular.forEach(data.invoiceBean, function(row, index) {
                       data.invoiceBean[index].printList = "both";

                   });

                   $scope.rowCollection = $scope.rowCollection.concat(data.invoiceBean);
                   console.log($scope.rowCollection)
               } else {
                   logger.logError("Error Please Try Again");
               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
           } else{
	logger.logError("Please Select Vessel!..");
}
       }
     
     
     //  $scope.searchpendingproformadtl();
   
       
       
       
       
       
       
       $scope.searchpendingtobefreight = function() {
           $scope.rowCollection1 = [];
           $scope.freight=true;
           
           $scope.proforma= false;
          
           console.log(" $scope.pendingproformasummary")
           console.log($scope.pendingProformaSummary)
           
            if($scope.pendingproformasummary.vesselId != undefined && $scope.pendingproformasummary.vesselId != ''){
	
           $http.post('app/pendingproforma/searchFreightDtl', $scope.pendingproformasummary).success(function(data) {
            
              
               if (data.success == true) {

                   angular.forEach(data.invoiceBean, function(row, index) {
                       data.invoiceBean[index].printList = "both";

                   });

                   $scope.rowCollection1 = $scope.rowCollection1.concat(data.invoiceBean);
                   console.log($scope.rowCollection)
               } else {
                   logger.logError("Error Please Try Again");
               }
           }).error(function(data) {
               logger.logError("Error Please Try Again");
           });
             } else{
	logger.logError("Please Select Vessel!..");
}
       }
     
     
   //    $scope.searchpendingtobefreight();
   
     
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
       
     
    });
   

