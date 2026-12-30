'use strict';
app.factory('EMAILBANKADD',function($http,$q,logger){
    var EMAILBANKADD=new Object();
    EMAILBANKADD.getServiceList=function(){
        var serviceDate=$q.defer();
        $http.post('customerService/emailBankService/getServiceList').success(function(emailBankSericeResultBean){
            if(emailBankSericeResultBean.success=true){
                serviceDate.resolve(emailBankSericeResultBean);
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return serviceDate.promise;
    }
    return EMAILBANKADD;
    
})
app.controller('emailBankServiceAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,EMAILBANKADD,$state,sharedProperties) {
    $scope.serviceList = [];
    $scope.emailBankServiceList=[];
    $scope.rowCollection = [];
    $scope.countryList = [];
   $scope.emailService ={
           serviceCode:'',
           emailId:'',
           flag:'',
           typeofMails:'',
           countryCode: '',
           country_name: ''
   };
   
   $scope.typeEmailsList=[];
   $scope.getTypeEmails = function() {
	   $scope.typeEmailsList = [
	        { id: "service", text: "Service Wise" },
	        { id: "port", text: "Port Wise" },
	        { id: "customer", text: "Customer Wise" },
	        { id: "country", text: "Country Wise" } 
	    ];
   }
   
   $scope.getTypeEmails();
   $http.get('app/Quotation/getMloMaster').success(function(datas) {
       $scope.mloList = datas.lQuotationBean;
   }).error(function(data) {

   });
   $http.get('app/commonUtility/getSector').success(function(datas) {
       $scope.sectorList = datas.commonUtilityBean;
   }).error(function(data) {

   });
   $http.get('app/Quotation/getPort').success(function(datas) {
       $scope.portList = datas.lQuotationBean;

   }).error(function(data) {

   });
   
   $http.get('app/commonUtility/getCountryList').success(function(datas) {
	    $scope.countryList = datas; 
	}).error(function(data) {
	    logger.logError("Error fetching country list");
	});

    $scope.getServiceList=function(){
     $scope.tempList=EMAILBANKADD.getServiceList();
     $scope.tempList.then(function(data){
         console.log(data);
         $scope.serviceList=data.serviceList;
        
     })
    }
   // $scope.getServiceList();
    
    if( $location.search().serviceCode != undefined && $location.search().emailId != undefined){
        $scope.emailService.serviceCode=$location.search().serviceCode;
        $scope.emailService.emailId=$location.search().emailId;
        $scope.emailService.typeofMails=$location.search().typeofMails;
        $scope.emailService.countryCode = $location.search().countryCode;
        $scope.emailService.country_name = $location.search().country_name;
    }
    
    $scope.save = function() {
        var isValid=true;
        var warningMsg="";
        var isValidEmail=false;
       /* var arr=[];
        if($scope.emailService.emailId != ''){
            arr[0]=$scope.emailService.emailId;
            if($scope.emailService.emailId.indexOf(",")!=-1){
                arr=  $scope.emailService.emailId.split(",");
            }
            for(var i=0;i<arr.length;i++){
                if(isValidEmail)
                isValidEmail=$scope.checkMail(arr[i]);
            }
            
        }*/
        if($scope.emailService.serviceCode == undefined  || $scope.emailService.serviceCode == null  || $scope.emailService.serviceCode == ''){
            isValid=false;
            warningMsg=warningMsg+"<li>Please Select Service Code</li>"
        }if($scope.emailService.emailId == undefined  || $scope.emailService.emailId == null || $scope.emailService.emailId == ''){
            isValid=false;
            warningMsg=warningMsg+"<li>Please Enter Email Id</li>"
        }/*else if(!isValidEmail){
            isValid=false;
            warningMsg="<li>Please Enter Valid Email Id</li>"
        }*/
        if(isValid){
            debugger;
            if( $location.search().serviceCode != undefined && $location.search().emailId != undefined){
                $scope.emailService.flag='E';
            }else{
                $scope.emailService.flag='S'; 
            }
            if($scope.emailService.flag=='S' && $scope.emailService.typeofMails !=='country'){
                var myURL = 'customerService/emailBankService/checkduplication';
                $http({
                    method : 'post',
                    url : myURL,
                    data : $scope.emailService,
                }).success(function(data) {
                    if (data) {
                        logger.logError("Emails for the "+$scope.emailService.serviceCode+" is already defined. Please use edit option to add or modify emails.");                         
                    } else {
                        var myURL = 'customerService/emailBankService/save';
                        $http({
                            method : 'post',
                            url : myURL,
                            data : $scope.emailService,
                        }).success(function(data) {
                            if (data) {
                                logger.logSuccess("Saved Successfully.");
                                $location.url('customerservicedepartment/emailBankService');
                            } else {
                                logger.logError("Please try again later.");
                            }
                        }).error(function(data) {
                            logger.logSuccess("Please try again later.");
                        });
                    }
                }).error(function(data) {
                    logger.logSuccess("Please try again later.");
                });
            }else{
                if($scope.emailService.flag=='E' && $location.search().serviceCode!=$scope.emailService.serviceCode){
                    logger.logError("Not allow to edit "+$scope.emailService.typeofMails+ " details");
                    
                }else{
               
                var myURL = 'customerService/emailBankService/save';
                $http({
                    method : 'post',
                    url : myURL,
                    data : $scope.emailService,
                }).success(function(data) {
                    if (data) {
                        logger.logSuccess("Saved Successfully.");
                        $location.url('customerservicedepartment/emailBankService');
                    } else {
                        logger.logError("Please try again later.");
                    }
                }).error(function(data) {
                    logger.logSuccess("Please try again later.");
                });
                
                }
            }
            
            
           
        }else{
            logger.logError(warningMsg);
        }
    };
    $scope.checkMail =function(emailIds){
        var ids=[];
        var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
        var isValid=true;
        if(emailIds.indexOf(',') != -1){
            ids=emailIds.split(',');
            for(var index in ids){
                if(!regex.test(ids[index]))
                    {
                    isValid=false;
                    break;
                    }
            }
        }else{
            isValid=regex.test(emailIds)
        }
        return isValid;
    }
    $scope.cancel= function(){
        $location.url('customerservicedepartment/emailBankService');
    }
   
    });
