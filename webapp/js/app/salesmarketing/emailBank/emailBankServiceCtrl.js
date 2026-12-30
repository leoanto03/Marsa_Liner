'use strict';
app.factory('EMAILBANK',function($http,$q,logger){
    var EMAILBANK=new Object();
    EMAILBANK.getEmailBankServiceList=function(emailServiceBean){
        var serviceDate=$q.defer();
        $http.post('customerService/emailBankService/getEmailBankServiceList',emailServiceBean).success(function(emailBankSericeResultBean){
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
    return EMAILBANK;
    
})
app.controller('emailBankServiceCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService,EMAILBANK,$state,sharedProperties) {
    $scope.emailServiceList = [];
    $scope.emailBankServiceData=[];
    $scope.rowCollection = [];
   $scope.emailService ={
           serviceCode:''
   };
   $scope.emailBank ={
           serviceCode:'',
           emailId:''
   };
    $scope.getEmailBankServiceList=function(emailServiceBean){
     $scope.tempList=EMAILBANK.getEmailBankServiceList(emailServiceBean);
     $scope.tempList.then(function(data){
         console.log(data);
         $scope.emailServiceList=data.emailBankServiceList;
         $scope.emailBankServiceData=data.emailBankServiceData;
         $scope.rowCollection = [];
         $scope.rowCollection = $scope.rowCollection.concat($scope.emailBankServiceData);
     })
    }
    $scope.getEmailBankServiceList($scope.emailService);
   
    $scope.search = function(){
        
    }
   
    $http.get('app/commonUtility/getSector').success(function(datas) {
        $scope.sectorList = datas.commonUtilityBean;
    }).error(function(data) {

    });
    $scope.$watch('emailService.serviceCode',function(newValue,oldValue){
        if( $scope.emailService.serviceCode != null && $scope.emailService.serviceCode != ''){
            $scope.getEmailBankServiceList($scope.emailService);
        }else{
            $scope.getEmailBankServiceList($scope.emailService);
        }
    })
    $scope.add =function(){
        $location.url('customerservicedepartment/emailBankService/add');
    }
    $scope.edit =function(obj){
        $location.url('customerservicedepartment/emailBankService/add?typeofMails='+obj.typeofMails+'&serviceCode='+obj.id+'&emailId='+obj.emailId+'&countryCode=' + (obj.countryCode || ''));
    }
    $scope.emailDelete = function(obj, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'customerService/emailBankService/delete';
            $http({
                method : 'post',
                url : myURL,
                data : obj,
            }).success(function(data) {
                if (data) {
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully.");
                } else {
                    logger.logError("Please try again later.");
                }
            }).error(function(data) {
                logger.logSuccess("Please try again later.");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    };
    });
