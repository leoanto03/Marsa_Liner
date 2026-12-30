'use strict';

app.controller('holidayCalendarAddCtrl',function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties,$injector){
  
    
    var maybeObject = {};
    maybeObject = sharedProperties.getObject();
    console.log(maybeObject);
    $scope.HolidayDataClear={};
    $('#Holiday').show();
    $('#Commercial').hide();
    $scope.flag = true;
    $scope.commercialFlag = false;
    $scope.userId = "";
    
    $scope.userdetails = function() {
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.userId = datas.userId;
            
            if($scope.userId == 'M001' || $scope.userId=='E1134' || $scope.userId=='E046' || $scope.userId=='E403' || $scope.userId=='E868'){
                $scope.commercialFlag = true;
            }else{
                $scope.commercialFlag = false;
            }
            $scope.companyCode=datas.companyCode; 
        }).error(function(datas){ 
        });
          
    };
   $scope.userdetails();

    

    $('#fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    $('#fromDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    $('#tb_fromDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    
    $('#toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    $('#toDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    $('#tb_toDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime:false
    });
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    
 
      $scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });
    
   $scope.HolidayData={
           description : '',
           holidayId:'',
           fromDate: '',
           toDate: '', 
           port: '',
           activeFlag : 'Y',
           officeFunction: 'Y',
           option:''
           
   };
   $scope.HolidayData.fromDate = today;  
   $scope.HolidayData.toDate = today; 
   $scope.HolidayDataValidateData = {
           isEdit : false,
           };
   
   var s1="";
   
   
   $scope.cancelb = function() {
       $scope.HolidayDataClear = angular.copy($scope.HolidayData);
       $state.go('app.operations.holidaycalendar.list');

   }
  
   $scope.reset=function(){
      
       if ($scope.HolidayDataValidateData.isEdit == false){
        $scope.HolidayData.description="";
        $scope.HolidayData.activeFlag='N';}
       else
           {                   
           $scope.FetchingValues1(sharedProperties.getObject());
           }
    }
   
   $scope.showField =function(value){
       if(value == '1'){
           $scope.flag = true;
           $('#Holiday').show();
           $('#Commercial').hide();
      }else{
          $scope.flag = false;
          $('#Holiday').hide();
          $('#Commercial').show(); 
      }
  }
   
   $scope.FetchingValues1 = function(data) {
       $scope.HolidayData.fromDate = data.fromDate;
       $scope.HolidayData.toDate = data.toDate; 
       $scope.HolidayData.port = data.port; 
       $scope.HolidayData.activeFlag = data.activeFlag;
       $scope.HolidayData.officeFunction = data.officeFunction;
       $scope.HolidayData.option = data.option;
       $scope.HolidayData.description = data.description; 
       $scope.HolidayDataValidateData.isEdit = true;
          
       }           
  
   
   $scope.FetchingValues = function(data) {
       
       if (data == undefined ) {
           //$scope.HolidayData = angular.copy($scope.HolidayDataClear);
           $scope.HolidayData.option = '1';
           $scope.HolidayData.activeFlag='Y';
           $scope.HolidayData.officeFunction = 'Y';
           $scope.HolidayDataValidateData.isEdit = false;
        } else {  
             $scope.HolidayData.fromDate = data.fromDate;
             $scope.HolidayData.toDate = data.toDate; 
             $scope.HolidayData.port = data.port; 
             $scope.HolidayData.activeFlag = data.activeFlag;
             $scope.HolidayData.officeFunction = data.officeFunction; 
             $scope.HolidayData.description = data.description; 
             $scope.HolidayData.holidayId = data.holidayId; 
             $scope.HolidayData.option = data.option;
             if(data.option == 1){
                 $('#Holiday').show();
                 $('#Commercial').hide();
                 $scope.flag = true;
             }else{
                 $('#Holiday').hide();
                 $('#Commercial').show(); 
                 $scope.flag = false;
             }
             
           if (data.holidayId == undefined || data.holidayId == "") {
               $scope.HolidayDataValidateData.isEdit = false;
           } else {
               $scope.HolidayDataValidateData.isEdit = true;
           }
       }

   }
   
   $scope.FetchingValues(sharedProperties.getObject());
     
   
   
   $scope.save=function(HolidayForm,HolidayData,HolidayDataValidateData){
       
       $scope.submitted==true;
       
       if (HolidayDataValidateData.isEdit == false) 
       {   
           if($scope.flag == true){
               $scope.HolidayData.fromDate = $('#fromDate').val();
               $scope.HolidayData.toDate = $('#toDate').val(); 
           }else{
               $scope.HolidayData.fromDate = $('#fromDate1').val();
               $scope.HolidayData.toDate = $('#toDate1').val(); 
               $scope.HolidayData.activeFlag = "Y";
               $scope.HolidayData.officeFunction = "Y"; 
           }
           var fromDateParts = $scope.HolidayData.fromDate.split('/');
           var toDateParts = $scope.HolidayData.toDate.split('/');

           var fromDate = new Date(fromDateParts[2], fromDateParts[1] - 1, fromDateParts[0]);
           var toDate = new Date(toDateParts[2], toDateParts[1] - 1, toDateParts[0]);
			
        var maxDate = new Date(fromDate);
        maxDate.setDate(fromDate.getDate() + 15); // Add 15 days to From Date

        if (toDate >= fromDate && toDate <= maxDate) {  // If To Date is between From Date and 15 days later
            var addData = HolidayData;
            if ($scope.HolidayData.fromDate != null && $scope.HolidayData.fromDate != "" &&
                $scope.HolidayData.toDate != null && $scope.HolidayData.toDate != "" &&
                $scope.HolidayData.port != null && $scope.HolidayData.port != "" &&
                $scope.HolidayData.description != null && $scope.HolidayData.description != "") {

                $http.post('holidayCalender/add', addData).success(function(result) {
                    if (result) {
                            logger.logSuccess("Details Saved Successfully");
                        $state.go('app.operations.holidaycalendar.list');
                        }
                        else{
                        logger.logError("Details not added");
                    }
                }).error(function(result) {});
            } else {
                logger.logError("Please fill the Mandatory fields.");
            }
        } else {
            logger.logError("To date must be within 15 days from From Date.");
        }

    }
           
       else { 
           if($scope.flag == true){
               $scope.HolidayData.fromDate = $('#fromDate').val();
               $scope.HolidayData.toDate = $('#toDate').val(); 
           }else{
               $scope.HolidayData.fromDate = $('#fromDate1').val();
               $scope.HolidayData.toDate = $('#toDate1').val(); 
               $scope.HolidayData.activeFlag = "Y";
               $scope.HolidayData.officeFunction = "Y"; 
           } 
           var fromDateParts = $scope.HolidayData.fromDate.split('/');
           var toDateParts = $scope.HolidayData.toDate.split('/');

           var fromDate = new Date(fromDateParts[2], fromDateParts[1] - 1, fromDateParts[0]);
           var toDate = new Date(toDateParts[2], toDateParts[1] - 1, toDateParts[0]);

      var maxDate = new Date(fromDate);
        maxDate.setDate(fromDate.getDate() + 15); // Add 15 days to From Date

        if (toDate >= fromDate && toDate <= maxDate) {  // If To Date is between From Date and 15 days later
            var updateData = HolidayData;
            $http.post('holidayCalender/update', updateData).success(function(result) {
                if (result) {
                logger.logSuccess("Details updated Successfully");
                    $state.go('app.operations.holidaycalendar.list');
            }
            else{
                    logger.logError("Details not updated");
                }
            }).error(function(result) {});
        } else {
            logger.logError("To date must be within 15 days from From Date.");
        }
    }

   }
});