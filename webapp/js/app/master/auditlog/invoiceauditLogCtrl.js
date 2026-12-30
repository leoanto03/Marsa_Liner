'use strict';
app.controller('invoiceauditLogCtrl', function($scope, $state, $timeout, $rootScope, $http, $location, logger, $log, ngDialog, utilsService, $injector, sharedProperties, toaster,$stateParams) {
    $scope.rowCollection = [];
    $scope.displayedCollection = [];

   // $scope.isHide = true;
    $scope.vesselList=[];
    $scope.voyageList=[];
    $scope.InvoiceAuditReport = {
            voyage : '',
           vessel : '',
           fromDate : ''
       }
       //Get Vessel dropDown
       var formCode = $('#form_code_id').val();
    console.log(formCode);
       $http.post('app/cargoArrival/vessel', formCode).success(function(data) {
           $scope.vesselList = data.vesselList;
       });
       
       $scope.$watch('InvoiceAuditReport.vessel', function(newValue, oldValue) {

           if (newValue != '' && newValue != undefined) {
               $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                   $scope.voyageList = data;

                
               });
           }
       });
       
       $scope.$watch('InvoiceAuditReport.fromDate', function(newValue, oldValue) {
          var oldDate =  $scope.InvoiceAuditReport.fromDate;
      var dateChanged= oldDate.replace("/", "-");
          $scope.InvoiceAuditReport.fromDate = dateChanged;
      
       });
       $scope.$watch('InvoiceAuditReport.toDate', function(newValue, oldValue) {
           var oldDate =  $scope.InvoiceAuditReport.toDate;
       var dateChanged= oldDate.replace("/", "-");
           $scope.InvoiceAuditReport.toDate = dateChanged;
        });
       
    //Navigating to View Form
   /* $scope.view = function(refername)
    
    {
        console.log("refername") 
        console.log(refername)
        $location.url('/invoiceauditlog/invoiceViewPage/'+refername);
    };*/


});
