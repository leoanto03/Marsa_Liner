'use strict';
app.controller('classiApprovalCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog,
        $modal, utilsService, sharedProperties, $state, $stateParams, validationService, toaster) {

    $scope.rowCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.year='';
    $scope.vesselNamelist = [];
    $scope.resultBean = {};
    $scope.yearsListDrop=[];
    $scope.classITDtlPeriodList = [];
    $scope.classTDtlPeriodList = [];
    var d = new Date();
    var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }
    
    $scope.$watch('classPeriodListDtl.year', function(newValue, oldValue) {
        $http.get('app/classiapproval/classiApprovalList?year='+newValue).success(function(classiApprovalResultBean) {
            console.log(classiApprovalResultBean);
            $scope.rowCollection = classiApprovalResultBean.insuraneClassiList;
            $scope.classITDtlPeriodList = classiApprovalResultBean.classITDtlPeriodList;
            $scope.classTDtlPeriodList = classiApprovalResultBean.classTDtlPeriodList;
            $scope.year=classiApprovalResultBean.year;
            $scope.getClassPeriodList();
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    });
    
    
    
    $scope.period=1;
    $scope.periodList = [{id:1,text:'Quarter - 1'},{id:2,text:'Quarter - 2'},{id:3,text:'Quarter - 3'},{id:4,text:'Quarter - 4'}];
    $scope.instalment = [{id:1,text:'Instalment - 1'},{id:2,text:'Instalment - 2'},{id:3,text:'Instalment - 3'},{id:4,text:'Instalment - 4'},{id:5,text:'Instalment - 5'}];
    $scope.classPeriodList = [];

/*    $scope.classPeriodList={
        classApprovalId:'',
        vesselName:'',
        premium:'',
        ctype:'',
        days:'',
        class1:'',
        class2:'',
        class3:'',
        classApprovalDtlId:'',
        invoiceNo:'',
        classDate:'',
        status:'',
        class1Amount:'',
        class2Amount:'',
        class3Amount:'',
        insuranceTypeId:'',
        iflag:'',
        flag:'',
        select:'',
        period:'',
        instalment:''
    };*/
    
    $scope.classPeriodListDtl={
            classApprovalId:'',
            vesselName:'',
            premium:'',
            ctype:'',
            days:'',
            class1:'',
            class2:'',
            class3:'',
            classApprovalDtlId:'',
            invoiceNo:'',
            classDate:'',
            status:'',
            class1Amount:'',
            class2Amount:'',
            class3Amount:'',
            insuranceTypeId:'',
            iflag:'',
            flag:'',
            select:true,
            period:'',
            instalment:'',
            purchaseInvNo:'',
            otTotalDtlAmt:'',
            tTotalDtlAmt:''
        };
    
    
    $scope.$watch('period', function(newVal, oldVal) {
        $scope.getClassPeriodList();
    });
    
    $scope.$watch('classPeriodListDtl.vesselName', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/classiapproval/getClassBasedOnVslPeriod?year='+$scope.year+'&period='+$scope.period+'&vessel='+newValue).success(function(data){
            console.log(data.classPeriodList);
           $scope.classPeriodListDtl.classApprovalId = data.classPeriodList[0].classApprovalId;
           $scope.classPeriodListDtl.vesselName = data.classPeriodList[0].vesselName;
           $scope.classPeriodListDtl.ctype = data.classPeriodList[0].ctype;
           $scope.classPeriodListDtl.premium = data.classPeriodList[0].premium;
           $scope.classPeriodListDtl.days = data.classPeriodList[0].days;
           $scope.classPeriodListDtl.class1 = data.classPeriodList[0].class1;
           $scope.classPeriodListDtl.class2 = data.classPeriodList[0].class2;
           $scope.classPeriodListDtl.class3 = data.classPeriodList[0].class3;
           $scope.classPeriodListDtl.classApprovalDtlId = data.classPeriodList[0].classApprovalDtlId;
           $scope.classPeriodListDtl.invoiceNo = data.classPeriodList[0].invoiceNo;
           $scope.classPeriodListDtl.classDate = data.classPeriodList[0].classDate;
           $scope.classPeriodListDtl.class1Amount = data.classPeriodList[0].class1Amount;
           $scope.classPeriodListDtl.class2Amount = data.classPeriodList[0].class2Amount;
           $scope.classPeriodListDtl.class3Amount = data.classPeriodList[0].class3Amount;
           $scope.classPeriodListDtl.insuranceTypeId = data.classPeriodList[0].insuranceTypeId;
           $scope.classPeriodListDtl.iflag = data.classPeriodList[0].iflag;
           $scope.classPeriodListDtl.flag = data.classPeriodList[0].flag;
           $scope.classPeriodListDtl.period = data.classPeriodList[0].period;
           $scope.classPeriodListDtl.instalment = data.classPeriodList[0].instalment;
           $scope.classPeriodListDtl.otTotalDtlAmt = data.classPeriodList[0].otTotalDtlAmt;
           $scope.classPeriodListDtl.tTotalDtlAmt = data.classPeriodList[0].tTotalDtlAmt;
           
   
            //$scope.classPeriodList = data.classPeriodList;
        });
    });
    
    $scope.getClassPeriodList = function(){
        if (!utilsService.isUndefinedOrNull($scope.period)) {
        $http.get('app/classiapproval/getClassBasedOnPeriod?year='+$scope.year+'&period='+$scope.period).success(function(classiApprovalResultBean) {
            $scope.classPeriodList = classiApprovalResultBean.classPeriodList;
           //$scope.classPeriodListDtl = classiApprovalResultBean.classPeriodList;
            $scope.vesselNamelist = [];
            for(var i=0;i<classiApprovalResultBean.classPeriodList.length;i++){
                $scope.vesselNamelist.push(classiApprovalResultBean.classPeriodList[i].vesselName);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    };
    
    $scope.save = function(){
        $scope.classPeriodList = [];
        $scope.classPeriodList = $scope.classPeriodListDtl;
        console.log($scope.classPeriodList);
        console.log($scope.classPeriodListDtl);
        $scope.resultBean.year = $scope.year;
        $scope.resultBean.period = $scope.period;
        $scope.resultBean.classPeriodList = [];
        $scope.resultBean.classPeriodList.push($scope.classPeriodList);
/*        $scope.resultBean = {
            year : $scope.year,
            period : $scope.period,
            classPeriodList : $scope.classPeriodList
        };*/
        console.log( $scope.resultBean);
        $http.post('app/classiapproval/saveClassApproval', $scope.resultBean).success(function(classiApprovalResultBean) {
            if(classiApprovalResultBean.success == true){
                logger.logSuccess("Updated Successfully");
                $scope.getClassPeriodList();
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    
    $scope.updateRowC12 = function(classDtl){
        classDtl.flag = 'OT';
        $scope.resultBean.classPeriodList = [];
        $scope.resultBean.classPeriodList.push(classDtl);
        console.log( $scope.resultBean);
        $http.post('app/classiapproval/saveClass12Approval', $scope.resultBean).success(function(classiApprovalResultBean) {
            if(classiApprovalResultBean.success == true){
                logger.logSuccess("Updated Successfully");
                $scope.getClassPeriodList();
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }    
    
    $scope.updateRowC3 = function(classDtl){
        classDtl.flag = 'T';
        $scope.resultBean.classPeriodList = [];
        $scope.resultBean.classPeriodList.push(classDtl);
        console.log( $scope.resultBean);
        $http.post('app/classiapproval/saveClass3Approval', $scope.resultBean).success(function(classiApprovalResultBean) {
            if(classiApprovalResultBean.success == true){
                logger.logSuccess("Updated Successfully");
                $scope.getClassPeriodList();
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.sendMail = function(obj) {
        console.log(obj);
        if(obj.class1Amount != null && obj.class2Amount != null){
            obj.flag = 'OT';
        }else{
            obj.flag = 'T';
        }
        
        $http.post('app/classiapproval/sendMail',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Mail Sent successfully!");
            }else{
                logger.logError("Mail Failed!");
            }
         });
    }
    
    $scope.approve = function(objDtl){
        $scope.classPeriodList = [];
        $scope.classPeriodList = objDtl;
        console.log($scope.classPeriodList);
        console.log($scope.classPeriodListDtl);
        $scope.resultBean.year = $scope.year;
        $scope.resultBean.period = $scope.period;
        
        if($scope.classPeriodList.class1Amount != null && $scope.classPeriodList.class2Amount != null){
            $scope.classPeriodList.flag = 'OT';
        }else{
            $scope.classPeriodList.flag = 'T';
        }
        
        $scope.resultBean.classPeriodList = [];
        $scope.resultBean.classPeriodList.push($scope.classPeriodList);
        console.log("approve");
        console.log($scope.resultBean);
        
        /*var approveList = [];
        for(var index in $scope.classPeriodList){
            var periodObj = $scope.classPeriodList[index];
            if(periodObj.classApprovalDtlId != null && periodObj.classApprovalDtlId != '' && periodObj.status == 0 && periodObj.select == true){
                approveList.push(periodObj);
            }
        }
        var resultBean = {
           classPeriodList : approveList
        };*/
      
            $http.post('app/classiapproval/approveClassApproval', $scope.resultBean).success(function(classiApprovalResultBean) {
                if(classiApprovalResultBean.success == true){
                    logger.logSuccess("Approved Successfully");
                    $scope.getClassPeriodList();
                }else{
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        
        
    }
    
    
    $scope.checkAMtVal = function(obj,type) {
        if($scope.classPeriodListDtl.otTotalDtlAmt == null || $scope.classPeriodListDtl.otTotalDtlAmt == "" || $scope.classPeriodListDtl.otTotalDtlAmt == undefined){
            $scope.classPeriodListDtl.otTotalDtlAmt = 0;
        }
        if($scope.classPeriodListDtl.tTotalDtlAmt == null || $scope.classPeriodListDtl.tTotalDtlAmt == "" || $scope.classPeriodListDtl.tTotalDtlAmt == undefined){
            $scope.classPeriodListDtl.tTotalDtlAmt = 0;
        }
        var amtOT = parseFloat($scope.classPeriodListDtl.otTotalDtlAmt) + parseFloat(obj.class1Amount) + parseFloat(obj.class2Amount);
        var pramtOT = Math.round(parseFloat(obj.class1) * 4);
        
        var amtT = parseFloat($scope.classPeriodListDtl.tTotalDtlAmt) + parseFloat(obj.class3Amount);
        var pramtT = Math.round(parseFloat(obj.class3) * 4);
        
        if(amtOT > pramtOT){
            logger.logError("Total Actual Amount should not exceed Premium amount");
            obj.class1Amount = 0;obj.class2Amount = 0;
        }
        if(amtT > pramtT){
            logger.logError("Total Actual Amount should not exceed Premium amount");
            obj.class3Amount = 0;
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
                    url : "app/classiapproval/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                       // if (result.success) {
                            logger.logSuccess("File Uploaded Successfully");
                       /* } else {
                            logger.logError(result.message);
                        }*/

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
