'use strict';
app.controller('exchangeRateAddCtrl', function($scope, $rootScope,$stateParams, $http,$injector,
        $location, logger, utilsService,$state,$window,$timeout,toaster,sharedProperties,validationService) {
    
    $scope.currencyList = [];
    $scope.bookCurrencyList = [];
    $scope.bookCurrencyOldList = [];
    $scope.exchangeRateData = {
            currencyCode : '', bookCurrency:'', exchangeRateValue : '', 
            exchangeRateDate : '', sourceDate:'', copyDate:''            
    };
   
    $scope.isEdit = false;
    $scope.excelfile=[];
    
    
    $('#txtExchangeRateDate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    
    $('#txtExchangeRateDate1').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    
    $('#sourceDate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    
    
    $('#sourceDateDiv').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
    
    $('#copyDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    /**
    * fetch Current Date into PQ Date, Valid From Date
    */
    $scope.getCurrentDate = function(){
         var d=new Date();
         var year=d.getFullYear();
         var month=d.getMonth()+1;
         if (month<10){
             month="0" + month;
         };
         var day=d.getDate();
         if(day<10){
             day="0" + day;
         }
         $scope.date=day + "/" + month + "/" + year;
         $scope.exchangeRateData.exchangeRateDate=$scope.date;
         $scope.exchangeRateData.sourceDate=$scope.date;
         $scope.exchangeRateData.copyDate=$scope.date;
    }
    $scope.getCurrentDate();
       
    
    /**
    * validation
    */
    $scope.isexchangeRate=true;
    $scope.validate = function(exchangeRateForm, exchangeRateData) {
         if (new validationService().checkFormValidity($scope.exchangeRateForm)) {
             if(!$scope.isEdit){
                 $scope.validateExchangeRateValue(exchangeRateData.currencyCode,exchangeRateData.exchangeRateValue,exchangeRateForm, exchangeRateData);
             }else{
                 $scope.validateExchangeRateValue(exchangeRateData.currencyCode,exchangeRateData.exchangeRateValue,exchangeRateForm, exchangeRateData);
             }
         } else {
             toaster.pop('error', "Please fill the required fields", 
                     logger.getErrorHtmlNew($scope.exchangeRateForm.$validationSummary), 555000, 'trustedHtml');
         }
     };
     
     /**
      * Dropdown functionality
      */
     $scope.getDropdownValue = function(){
         $http.get('app/exchangerate/getCurrencyList').success(function(datas) {
             $scope.currencyList = datas.currencyList;
         }).error(function(data) {
         });
         
        /* $http.get('app/exchangerate/getBookCurrencyList').success(function(datas) {
             $scope.bookCurrencyList = datas.currencyList;
         }).error(function(data) {
         });*/
     }
     $scope.getDropdownValue();
     
     /**
      * Filter 'Book Currency List' when 'Currency' selection based 
      */
     $scope.loadCurrencyDetails = function(){
         $scope.$watch('exchangeRateData.currencyCode', function(newVal, oldVal, currencyObj) {
             debugger;
             if(currencyObj.bookCurrencyList.length>0){
                 if(newVal !=undefined && newVal !="" && newVal !=null){
                     $scope.bookCurrencyList = $scope.bookCurrencyList.filter(function(obj) {
                         debugger;
                         return obj.id !== newVal;
                     });
                 }    
             }           
         });    
     }
     
     /**
      * Filter 'Currency List', when 'Book Currency' selection based 
      */
     $scope.loadBookCurrencyDetails = function(){
         $scope.$watch('exchangeRateData.bookCurrency', function(newVal, oldVal) {
             if(newVal !=undefined && newVal !="" && newVal !=null){
               /*  $scope.currencyList = $scope.currencyList.filter(function(obj) {
                     return obj.id !== newVal;
                 });*/
             }
         });    
     }
  
     $scope.validateExchangeRateValue = function(currencyCode,exRateValue,exchangeRateForm, exchangeRateData){
         if(currencyCode!="" && currencyCode!=undefined && currencyCode!=null){
             $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+currencyCode).success(function(data) {
                 debugger;
                 var result = data;
                 if(result.success){
                     debugger;
                     
                     if($scope.currencyObj == undefined){
                         $scope.currencyObj ={
                                 fromCurrency : '',
                                 toCurrency :''
                         }
                     }
                     $scope.currencyObj.fromCurrency=result.fromCurrency;
                     $scope.currencyObj.toCurrency=result.toCurrency;                   
                     if (parseFloat(exRateValue) < $scope.currencyObj.fromCurrency || parseFloat(exRateValue) > $scope.currencyObj.toCurrency) {
                         logger.logError("Please Enter Exchange Rate Between "+$scope.currencyObj.fromCurrency+" and "+
                                 $scope.currencyObj.toCurrency);
                         $scope.exchangeRateData.exchangeRateValue='';   
                       //  $scope.isexchangeRate=false;
                     } else{
                         $scope.exchangeRateData.exchangeRateValue=exRateValue;
                        // $scope.isexchangeRate=true;
                         $scope.save(exchangeRateForm,exchangeRateData);  
                     }
                 }else{
                     logger.logError("Exchange Rate is unavailble");        
                 }                           
             }).error(function(data) {
             });
         }else{
             logger.logError("Please Select Currency");
         }        
     }
    
     
     var exchangeRateObj = angular.copy($scope.exchangeRateData,exchangeRateObj);
     var arrayOfValues = Object.keys(exchangeRateObj);
     $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
       var _lastUpdatedValue = null;
       angular.forEach(watchGroupList, function(value) {
           if (newValuesObj[value] != oldValuesObj[value])
               _lastUpdatedValue = value;
       });
       $scope.selectedObj = newValuesObj;
       return _lastUpdatedValue;
   };

   //To load Dependent DropDown 
   $scope.loadDropDown = function(changedVariable) {
       switch (changedVariable) {
           case "currencyCode":
               $scope.loadCurrencyDetails();
               break;
           case "bookCurrency":
               $scope.loadBookCurrencyDetails();
               break;  
         }
   };

   //To watch a Object Collection
   $scope.$watchCollection('exchangeRateData', function(newVal, oldVal) {
       if(newVal !=undefined){
           var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
           if (angular.isDefined(last_changed) && last_changed != null) {
               $scope.loadDropDown(last_changed);
           }
       }
   },true);
   
     /**
      * Save and Update Functionality
     */
     
     $scope.save = function(exchangeRateForm, exchangeRateData) {
         $scope.exchangeRateData.exchangeRateDate=$('#txtExchangeRateDate').val();
         $scope.exchangeRateData.sourceDate=$('#txtExchangeRateDate').val();
         $scope.exchangeRateData.copyDate=$('#txtExchangeRateDate').val();
         if(!$scope.isEdit){
     
             $http.post('app/exchangerate/save', $scope.exchangeRateData).success(function(result) {
                 if (result) {
                     logger.logSuccess("Saved successfully!");
                     $state.go('app.finance.controlscreen.exchangerate');
                 } else {
                     logger.logError("Exchange Rate Already Exists!");
                     //$state.go('app.finance.controlscreen.exchangerate');
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
             
         }else{
             $http.post('app/exchangerate/update', $scope.exchangeRateData).success(function(result) {
                 if (result==true) {
                     logger.logSuccess("Updated successfully!");
                     $state.go('app.finance.controlscreen.exchangerate');
                 } else {
                     logger.logError("Not Updated!");
                     $state.go('app.finance.controlscreen.exchangerate');
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
         }
        
     }
     /**
      * Edit functionality
     */
     var exchangeRateCodes = $stateParams.exchangeRateCode;
     if(exchangeRateCodes != 0 && exchangeRateCodes != undefined && exchangeRateCodes != ""){
         $scope.isEdit = true;           
         $http.post("app/exchangerate/getExchangeRateListOnEdit",exchangeRateCodes).success(function(response) {
             console.log(response);
             $scope.exchangeRateData = response;             
         });
     }
     $rootScope.uploadFile = function(element){
	  const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
         $scope.excelfile = element.files[0];
     }
     
     $scope.uploadExchangeRate = function(){
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split(".");
         for(var i=0;i<fName.length;i++){
             if(fName[i] == "xls" || fName[i] == "xlsx"){
                 var frmData=new FormData();
                 frmData.append("file",excelfile);
                 $.ajax({
                     type : "POST",
                     url : "app/exchangerate/uploadfile",
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){
                             logger.logSuccess("File Uploaded Successfully");
                             $state.go('app.finance.controlscreen.exchangerate');
                         }else{
                             logger.logError("Fail to Upload");    
                             $state.go('app.finance.controlscreen.exchangerate');
                         }                         
                     }
                    
                 });
             }
             
         }
     }
    /**
     * Copy Functionality
    */
    $scope.copyExchangeRate = function(){
        $scope.exchangeRateData.copyDate=  $('#copyDate').val();
        $scope.exchangeRateData.sourceDate=  $('#sourceDate').val();
        if($scope.exchangeRateData.sourceDate!="" && $scope.exchangeRateData.copyDate!=""){
            var isValid=true;
            
            $scope.exchangeRateData.copyDate=  $scope.exchangeRateData.copyDate;
            $scope.exchangeRateData.sourceDate=  $scope.exchangeRateData.sourceDate;
            
            if($scope.exchangeRateData.copyDate == $scope.exchangeRateData.sourceDate){
                isValid=false;
            }
            
            if(isValid){
                $http.post('app/exchangerate/copyExgRate', $scope.exchangeRateData).success(function(result) {
                    if (result) {
                        logger.logSuccess("Saved successfully!");
                        $state.go('app.finance.controlscreen.exchangerate');
                    } else {
                        logger.logError("There is no Record for these date range!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });                    
            }else{
                logger.logError("Source Date and Copy Date Should be Different!");
                isValid=true;
            }
        }else{
            if($scope.exchangeRateData.sourceDate=="")
                logger.logError("Please Select a Source Date...!");
            else if($scope.exchangeRateData.copyDate=="")
                logger.logError("Please Select a Copy Date...!");
        }
    };
    
    $scope.exchangeRateDataClear = angular.copy($scope.exchangeRateData);

    $scope.cancelExchangeRate = function() {
        $scope.exchangeRateData = angular.copy($scope.exchangeRateDataClear);
        $state.go('app.finance.controlscreen.exchangerate');
    }
     
     $scope.cancel = function() {
         $state.go('app.finance.controlscreen.exchangerate');    
     };
});
