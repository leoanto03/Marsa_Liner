'use strict';
app.controller('lohApprovalCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster) {

    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.lohApproval = {
            lohApprovalId:0,
            insuranceMasterId:0,
            amount:0,
            noOfDays:0,
            sum:'',
            gt:'',
            built:'',
            dwt:'',
            lohClass:'',
            premium:'',
            rate:'',
            vesselName:'',
            quarter1:'',
            quarter2:'',
            quarter3:'',
            quarter4:'',
            quarter5:'',
            quarter6:'',
            period:0,
            year:'',
            createdBy:''
    };
    $scope.lohApprovedDetailList = [];
    $scope.lohApproval.period = 1;
    // $scope.lohApproval.year = '2015';
    $scope.$watch('lohApproval.year', function(newValue, oldValue) {
        $http.get('app/lohapproval/lohList?year=' + $scope.lohApproval.year + '&period=' + $scope.lohApproval.period).success(function(lohApprovalResultBean) {
            console.log(lohApprovalResultBean);
            $scope.rowCollection = lohApprovalResultBean.insuraneLohList;
            //$scope.lohApproval.year = lohApprovalResultBean.year;
            $scope.lohApprovedDetailList = lohApprovalResultBean.lohAprdDetailList;
            $scope.getPeriodList();
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    });
    $scope.lohPeriodListDtl ={
            amount:0,
            approvedBy:'',
            insuranceTypeId:'',
            invoiceNo:'',
            lohApprovalDtlId:'',
            lohApprovalId:'',
            lohDate:'',
            pamount:'',
            pramount:'',
            prpamount:'',
            remarks:'',
            select:'',
            status:'',
            vesselName:'',
            purchaseInvNO:'',
            quarter:'',
            instalment:'',
            totalDtlAmt:''
    };

    $scope.instalment = [{id:1,text:'Instalment - 1'},{id:2,text:'Instalment - 2'},{id:3,text:'Instalment - 3'},{id:4,text:'Instalment - 4'},{id:5,text:'Instalment - 5'}];


    $scope.periodList = [ {
        id : 1,
        text : 'Quarter - 1'
    }, {
        id : 2,
        text : 'Quarter - 2'
    }, {
        id : 3,
        text : 'Quarter - 3'
    }, {
        id : 4,
        text : 'Quarter - 4'
    }, {
        id : 5,
        text : 'Quarter - 5'
    }, {
        id : 6,
        text : 'Quarter - 6'
    } ];
    $scope.lohPeriodList = [];
    $scope.vesselNamelist = [];
    $scope.lohApproval.lohDetailList = [];
    $scope.yearsListDrop=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }
    
    $scope.$watch('lohApproval.period', function(newVal, oldVal) {
        $scope.getPeriodList();
    });
    
    $scope.$watch('lohPeriodListDtl.vesselName', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/lohapproval/getLohBasedOnVslPeriod?year=' + $scope.lohApproval.year + '&period=' + $scope.lohApproval.period + '&vessel='+newValue).success(function(data){
            console.log(data);
            $scope.lohPeriodListDtl.pamount = data.lohPeriodList[0].pamount;
            $scope.lohPeriodListDtl.insuranceTypeId = data.lohPeriodList[0].insuranceTypeId;
            $scope.lohPeriodListDtl.lohApprovalDtlId = data.lohPeriodList[0].lohApprovalDtlId;
            $scope.lohPeriodListDtl.status = data.lohPeriodList[0].status;
            $scope.lohPeriodListDtl.totalDtlAmt = data.lohPeriodList[0].totalDtlAmt;
            console.log(data.lohPeriodList[0].pamount);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    $scope.getPeriodList = function() {
        if (!utilsService.isUndefinedOrNull($scope.lohApproval.period)) {
            $http.get('app/lohapproval/getLohBasedOnPeriod?year=' + $scope.lohApproval.year + '&period=' + $scope.lohApproval.period).success(function(lohApprovalResultBean) {
                $scope.lohPeriodList = lohApprovalResultBean.lohPeriodList;
                //$scope.lohPeriodListDtl = lohApprovalResultBean.lohPeriodList;
                console.log($scope.lohPeriodList);
                $scope.vesselNamelist = [];
                for(var i=0;i<lohApprovalResultBean.lohPeriodList.length;i++){
                    $scope.vesselNamelist.push(lohApprovalResultBean.lohPeriodList[i].vesselName);
                }
                console.log($scope.vesselNamelist);
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
    }
    
    $scope.save = function(lohApprovalForm) {
        debugger;
        $scope.lohApproval.lohDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.lohApproval.lohDetailList.push($scope.lohPeriodListDtl);
        console.log("SAVE LOH");
        console.log($scope.lohApproval);
        $http.post("app/lohapproval/saveLoh", $scope.lohApproval).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Saved Successfully!");
                $scope.getPeriodList();
            } else {
                logger.logError("Not Saved!");
            }
        });
    }
    
    $scope.updateRow = function(lohApprovalDtl) {
        debugger;
        $scope.lohApproval.lohDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.lohApproval.lohDetailList.push(lohApprovalDtl);
        console.log("editLoh LOH");
        console.log($scope.lohApproval);
        $http.post("app/lohapproval/editLoh", $scope.lohApproval).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Updated Successfully!");
                $scope.getPeriodList();
            } else {
                logger.logError("Not Saved!");
            }
        });
    }
    
    $scope.approve = function(){
        var approveList = [];
        /*for(var index in $scope.lohPeriodListDtl){
            console.log($scope.lohPeriodListDtl);
            var periodObj = $scope.lohPeriodListDtl[index];
            if(periodObj.lohApprovalDtlId != null && periodObj.lohApprovalDtlId != '' && periodObj.status == 0 && periodObj.select == true){
                approveList.push(periodObj);
            }
        }*/
        $scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        var periodObj = $scope.lohPeriodListDtl;
        console.log(periodObj);
        if(periodObj.lohApprovalDtlId != null && periodObj.lohApprovalDtlId != '' && periodObj.status == 0 && periodObj.select == true){
            approveList.push(periodObj);
        }
        approveList.push(periodObj);
        var resultBean = {
            lohDetailList : approveList
        };
        if(approveList.length > 0){
            console.log(resultBean);
            $http.post('app/lohapproval/approveLoh', resultBean).success(function(lohApprovalResultBean) {
                if(lohApprovalResultBean.success == true){
                    logger.logSuccess("Approved Successfully");
                    $scope.getPeriodList();
                }else{
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please Select Checkbox to Approve");
        }
        
    }
    
    $scope.AprrovePi = function(lohApprovalDtl){
        var approveList = [];
        if(lohApprovalDtl.lohApprovalDtlId != null && lohApprovalDtl.lohApprovalDtlId != '' && lohApprovalDtl.status == 0){
            approveList.push(lohApprovalDtl);
        }
        var resultBean = {
            lohDetailList : approveList
        };
        console.log(resultBean);
        if(approveList.length > 0){
            console.log(resultBean);
            $http.post('app/lohapproval/approveLoh', resultBean).success(function(lohApprovalResultBean) {
                if(lohApprovalResultBean.success == true){
                    logger.logSuccess("Approved Successfully");
                    $scope.getPeriodList();
                }else{
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please Select Checkbox to Approve");
        }
        
    }
    
    $scope.sendMail = function(obj) {
        console.log(obj);
        $http.post('app/lohapproval/sendMail',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Mail Sent successfully!");
            }else{
                logger.logError("Mail Failed!");
            }
         });
    }
    
    
    $scope.checkAMtVal = function(obj) {
        if($scope.lohPeriodListDtl.totalDtlAmt == null || $scope.lohPeriodListDtl.totalDtlAmt == "" || $scope.lohPeriodListDtl.totalDtlAmt == undefined){
            $scope.lohPeriodListDtl.totalDtlAmt = 0;
        }
        var amt = parseFloat($scope.lohPeriodListDtl.totalDtlAmt) + parseFloat(obj.amount);
        var pramt = Math.round(parseFloat(obj.pamount) * 6);
        if(amt > pramt){
            logger.logError("Total Actual Amount should not exceed Premium amount");
            obj.amount = 0;
        }
    }
    
    

});

