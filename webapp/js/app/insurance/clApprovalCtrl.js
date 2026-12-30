'use strict';
app.controller('clApprovalCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster,$controller) {

    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.clVesselList = [];
    $scope.apprTotal = 0;
    
    $scope.clApproval = {
            insuranceMasterId:0,
            brokerCode:0,
            clubCode:'',
            fromDate:'',
            toDate:'',
            noOfDays:0,
            minNoOfDays:0,
            ratePni:0,
            premiumPni:0,
            rateDthhnm:0,
            premiumDthhnm:0,
            valueFdnd:0,
            premiumFdnd:0,
            valueBunker:0,
            rateBunker:0,
            premiumBunker:0,
            totalPremium:0,
            perDayPremium:0,
            grt:0,
            insuranceTypeId:0,
             
            vesselName:'',
            quarter1:'',
            quarter2:'',
            quarter3:'',
            quarter4:'',
            instalment:'',
            year:'',
            sum:'',
            premium:'',
    };
    
    $scope.clPeriodListDtl ={
            amount:0,
            approvedBy:'',
            insuranceTypeId:'',
            invoiceNo:'',
            clApprovalDtlId:'',
            clApprovalId:'',
            clDate:'',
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
    $scope.periodList = [ {id : 1,text : 'Quarter - 1'}, {id : 2,text : 'Quarter - 2'}, {id : 3,text : 'Quarter - 3'}, {id : 4,text : 'Quarter - 4'}];
    $scope.vesselNamelist = [];
    $scope.yearsListDrop=[];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }

    $scope.clApproval.period = 1;
    
    
//    $scope.$watch('clApproval.year', function(newValue, oldValue) {
//        $http.get('app/clapproval/clList?year=' + $scope.clApproval.year + '&period=' + $scope.clApproval.period).success(function(lohApprovalResultBean) {
//            console.log(lohApprovalResultBean);
//            $scope.rowCollection = lohApprovalResultBean.insuraneLohList;
//            $scope.lohApprovedDetailList = lohApprovalResultBean.lohAprdDetailList;
//            $scope.getPeriodList();
//        }).error(function(data) {
//            logger.logError("Error Please Try Again");
//        });
//    });
    
    $http.get('app/clapproval/getCLVessel').success(function(data){
        $scope.clVesselList = data.commonUtilityBean
    })
    
    
    $scope.getClList = function() {
        
        if($scope.clApproval.year != null && $scope.clApproval.year !=''){
            
            $http.get('app/clapproval/clList?year=' + $scope.clApproval.year + '&period=' + $scope.clApproval.period+'&vessel=' + $scope.clApproval.vessel).success(function(lohApprovalResultBean) {
                console.log(lohApprovalResultBean);
                $scope.rowCollection = lohApprovalResultBean.insuraneLohList;
                $scope.lohApprovedDetailList = lohApprovalResultBean.lohAprdDetailList;
                
                $scope.rowCollectionFull = lohApprovalResultBean.insuraneLohListNew;
                $scope.lohApprovedDetailListFull = lohApprovalResultBean.lohAprdDetailListNew;
                
                $scope.getPeriodList();
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
            $http.get('app/clapproval/approvedList?year=' + $scope.clApproval.year+'&vessel='+$scope.clApproval.vessel).success(function(data) {
                $scope.approvedListVslList = data.approvedListVsl;
                $scope.apprTotal = 0;
                for(var i =0;i<$scope.approvedListVslList.length;i++){
                    $scope.apprTotal=$scope.apprTotal+$scope.approvedListVslList[i].amount;
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        else{
            
            logger.logError("Please select year");
            
        }
        
    }
    
    $scope.approvedList = function() {
        
        if($scope.clApproval.year != null && $scope.clApproval.year !=''){
     
        $location.url('/insurance/clapprovedList?year=' + $scope.clApproval.year+'&vsl='+$scope.clApproval.vessel);
        
        }
        else{
            
            logger.logError("Please select year");
            
        }
        
    }
    
    var approvedListyear =$location.search().year;
    var approvedListVsl =$location.search().vsl;
    if(approvedListyear != null && approvedListyear != undefined){
        
        $http.get('app/clapproval/approvedList?year=' + approvedListyear+'&vessel='+approvedListVsl).success(function(data) {
            
            $scope.rowCollection = data.approvedList;
            $scope.approvedListVslList = data.approvedListVsl;
            for(var i =0;i<$scope.approvedListVslList.length;i++){
                $scope.apprTotal=$scope.apprTotal+$scope.approvedListVslList[i].amount;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    $scope.backToClApproval = function() {
        
         $state.go('app.insurance.master.clapproval');   

    }
  
    
    $scope.getPeriodList = function() {
        if (!utilsService.isUndefinedOrNull($scope.clApproval.period)) {
            $http.get('app/clapproval/getclBasedOnPeriod?year=' + $scope.clApproval.year + '&period=' + $scope.clApproval.period).success(function(lohApprovalResultBean) {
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
    
    $scope.$watch('clPeriodListDtl.vesselName', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/clapproval/getClBasedOnVslPeriod?year=' + $scope.clApproval.year + '&period=' + $scope.clApproval.period + '&vessel='+newValue).success(function(data){
            console.log(data);
            $scope.clPeriodListDtl.pamount = data.lohPeriodList[0].pamount;
            $scope.clPeriodListDtl.insuranceTypeId = data.lohPeriodList[0].insuranceTypeId;
            $scope.clPeriodListDtl.clApprovalDtlId = data.lohPeriodList[0].clApprovalDtlId;
            $scope.clPeriodListDtl.status = data.lohPeriodList[0].status;
            $scope.clPeriodListDtl.totalDtlAmt = data.lohPeriodList[0].totalDtlAmt;
            console.log(data.lohPeriodList[0].pamount);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    
    $scope.save = function(clApprovalForm) {
        debugger;
        $scope.clApproval.clDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.clApproval.clDetailList.push($scope.clPeriodListDtl);
        console.log("SAVE LOH");
        console.log($scope.clApproval);
        $http.post("app/clapproval/saveCl", $scope.clApproval).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Saved Successfully!");
                $scope.$scope.getClList();
            } else {
                logger.logError("Not Saved!");
            }
        });
    }
    
    $scope.updateRow = function(clApprovalDtl) {
        debugger;
        $scope.clApproval.clDetailList = [];
        //$scope.lohPeriodListDtl.quarter=$scope.lohApproval.period.text;
        $scope.clApproval.clDetailList.push(clApprovalDtl);
        console.log("editLoh LOH");
        console.log($scope.clApproval);
        $http.post("app/clapproval/editCl", $scope.clApproval).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Updated Successfully!");
                $scope.getPeriodList();
            } else {
                logger.logError("Not Saved!");
            }
        });
    }
    
    $scope.AprrovePi = function(clApprovalDtl){
        var approveList = [];

//        if(clApprovalDtl.toBePaid>=clApprovalDtl.amount){
            if(clApprovalDtl.clApprovalDtlId != null && clApprovalDtl.clApprovalDtlId != '' && clApprovalDtl.status == 0){
                approveList.push(clApprovalDtl);
            }
            var resultBean = {
                clDetailList : approveList
            };
            console.log(resultBean);
            if(approveList.length > 0){
                console.log(resultBean);
                $http.post('app/clapproval/approveCl', resultBean).success(function(lohApprovalResultBean) {
                    if(lohApprovalResultBean.success == true){
                        logger.logSuccess("Approved Successfully");
                        $scope.getClList();
                    }else{
                        logger.logError("Error Please Try Again");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please Select Checkbox to Approve");
            }
//        }else{
//            logger.logError("Not Allowed! Exceeds total premium");
//        }
        
    }
    $scope.popInfo = function(tbappObj ){
        $scope.callDialog($scope, tbappObj,$scope.rowCollection,$scope.clApproval.year ,$scope.clApproval.vessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope)
    }
    
    $scope.deleteRow = function(tbappObj ){
        ngDialog.openConfirm().then(function() {
            var url = 'app/clapproval/deleteCl?clApprovalDtlId=' + tbappObj.clApprovalDtlId;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Deleted successfully");
                    $scope.getClList();
                } else {
                    logger.logError("You Can't Delete this Record, Related Data Exist");
                }
            }).error(function(data) {
                logger.logGeneric(data.message, data.type);
                // logger.logSuccess("Error in Delete Vessel Master!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    }
    

    $scope.callDialog = function($scope, tbappObj,hdrList,year,vessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope){
        ngDialog.open({
            scope : $scope,
            template : 'views/insurance/master/CLinfoPop',
            controller : $controller('PopAddCtrl', {
                $scope : $scope,
                tbappObj : tbappObj,
                hdrList : hdrList,
                apprTotal : $scope.apprTotal,
                year : year,
                vessel : vessel,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
//            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false
//            preCloseCallback : $scope.getList
        });
    }
    
    $scope.sendMail = function(obj) {
        console.log(obj);
        $http.post('app/clapproval/sendMail',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Mail Sent successfully!");
            }else{
                logger.logError("Mail Failed!");
            }
         });
    }   
    
    $scope.checkAMtVal = function(obj) {
        if($scope.clPeriodListDtl.totalDtlAmt == null || $scope.clPeriodListDtl.totalDtlAmt == "" || $scope.clPeriodListDtl.totalDtlAmt == undefined){
            $scope.clPeriodListDtl.totalDtlAmt = 0;
        }
        var amt = parseFloat($scope.clPeriodListDtl.totalDtlAmt) + parseFloat(obj.amount);
        var pramt = Math.round(parseFloat(obj.pamount) * 6);
        if(amt > pramt){
            logger.logError("Total Actual Amount should not exceed Premium amount");
            obj.amount = 0;
        }
    }
    
    $scope.fileUpload = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileUpload',
            scope : $scope
        });
    };
    
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
    };

       
    
    $rootScope.fileupload = function() {
        
        console.log("upload file");
        if($scope.excelfile != undefined && $scope.excelfile.size > 0){
            ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "xlsx") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/clapproval/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                         if (result.success) {
                            logger.logSuccess("File Uploaded Successfully");
                         } else {
                            logger.logError(result.message);
                        } 

                    }

                });
            }

        }
      }else{
          logger.logError('Please choose a file !')
      }
    }
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $scope.downloadFile=function(){
        $("#tbPdfExport").bind('click', function() {
        });
        $('#tbPdfExport').simulateClick('click');
    }
    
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

});

app.controller('PopAddCtrl', function($scope, tbappObj,hdrList,apprTotal ,year,vessel, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService, $location, $controller) {
    
    var count=0;
    $scope.subjectList = [];
    $scope.tmpAppr = tbappObj;
    $scope.apprTotal = apprTotal;
    $scope.cancelpop = function() {
        ngDialog.close();
    };

    

});
