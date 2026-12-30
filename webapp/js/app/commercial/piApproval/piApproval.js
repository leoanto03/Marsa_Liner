'use strict';
app.controller('piApprovalCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window, $timeout,validationService,toaster,
                                        $controller,$stateParams,$state) {
    
    $scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150 ];
    $scope.index=[];
    $scope.checked = [];
    var index="";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon=true;
    $scope.hideDeleteIcon=true;
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.insuranceTypePIBean={
            clubCode:'',
            clubName :'',
            fromDate:'',
            grt:'',
            rate:'',
            xsLoss:'',
            adjustment:'',
            brokerName :'',
            toDate:'',
            pniPremium:'',
            fdndPremium:'',
            totalFdndPniPremium:'',
            collisionClaims:'',
            fixednfloatingObjects:'',
            cargoClaims:'',
            crewClaims:'',
            allOtherClaims :'',
            selectedYear:''
    }
    
    $scope.piApproval={
     
        };
    
    $scope.piApprovalDtl={
            selectedYear:'',
            vesselName:'',
            insuranceType:'',
            quarter:'',
            dueDate:'',
            invoiceNo:'',
            calcAmount:0,
            actualAmount:0,
            totalAmount:0,
            remarks:'',
            instalment:''
        };
    
    $scope.piDtl={
            vesselName:'',
            insuranceType:'',
            quarter:'',
            dueDate:'',
            invoiceNo:'',
            calcAmount:0,
            actualAmount:0,
            totalAmount:0,
            remarks:'',
            isApprove:'',
            instalment:'',
            totalDtlAmt:''
        };
    
    
    $scope.vesselNamelist = [];
    $scope.quarterlist = [];
    for(var i=1;i<5;i++){
        var aa=["st","st","nd","rd","th","th"];
        $scope.quarterlist.push(i+aa[i]+' Quarter');
    }
    $scope.instalment = [{id:1,text:'Instalment - 1'},{id:2,text:'Instalment - 2'},{id:3,text:'Instalment - 3'},{id:4,text:'Instalment - 4'},{id:5,text:'Instalment - 5'}];


    $scope.tempDisplayCollection=[];
    $scope.piApproval.PIApprovalList = [];
    $scope.piApproval.PIList=[];  
    $scope.PiApprovedDetailList = [];
    $scope.getPIApproval=function(){
        $http.post('app/piApproval/list',$scope.insuranceTypePIBean.selectedYear).success(function(data){
            console.log("List");
            console.log(data);
            $scope.displayedCollection =data.lPIApprovalBean;
            $scope.tempDisplayCollection=angular.copy($scope.displayedCollection);
            $scope.piApproval.PIApprovalList = data.lPIApprovalBean;
            $scope.totPIPremium =data.totPIPremium;
            $scope.totalTotPIPremium =data.totalTotPIPremium;
            $scope.totAdjustment=data.totAdjustment;
            $scope.totFDD=data.totFDD;
            $scope.totalPIFDD =data.totalPIFDD;
            $scope.PiApprovedDetailList =data.lPIApproveDtlBean;
            
            for(var i=0;i<data.lPIApprovalBean.length;i++){
                $scope.vesselNamelist.push(data.lPIApprovalBean[i].vesselName);
            }
        });
     }
    
 $scope.approvedList = function() {
        
        if($scope.insuranceTypePIBean.selectedYear != null && $scope.insuranceTypePIBean.selectedYear !=''){
     
        $location.url('/insurance/piapprovalApproveList?year=' + $scope.insuranceTypePIBean.selectedYear);
        
        }
        else{
            
            logger.logError("Please select year");
            
        }
        
    }
    
    var approvedListyear =$location.search().year;
    
    if(approvedListyear != null && approvedListyear != undefined){
        
        $http.post('app/piApproval/approvedList',approvedListyear).success(function(data) {
            
            $scope.rowCollection = data.approvedList;
            
           
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    $scope.backToPiApproval = function() {
        
         $state.go('app.insurance.piapproval');   

    }
    
    $scope.$watch('piDtl.vesselName', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/piApproval/vslPIlist?year=' + $scope.insuranceTypePIBean.selectedYear + '&vessel='+newValue).success(function(data){
            console.log(data);
            $scope.piDtl.calcAmount = data.lPIApproveDtlBean[0].calcAmount;
            $scope.piDtl.totalDtlAmt = data.lPIApproveDtlBean[0].totalDtlAmt;
            console.log(data.lohPeriodList[0].pamount);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    
    
    $scope.getPIApprove=function(){   
        $scope.piApproval.PIList=[];
        $scope.piApproval.PIList.push($scope.piDtl);
        console.log($scope.piApproval);
        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Do you want to proceed approval ?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            var obj={
                    "pIList":    $scope.piApproval.PIList,
                    "pIApprovalList":$scope.piApproval.PIApprovalList
                  };
                  console.log(obj);
                  $http.post('app/piApproval/approve',obj).success(function(data){
                     console.log(data);
                     if(data.success){
                         logger.logSuccess("Saved successfully!");
                     }else{
                         logger.logError("Saved Failed!");
                     }
                  });
        })
    }
    
    $scope.updateRow = function(obj) {
        $http.post('app/piApproval/update',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Updated successfully!");
            }else{
                logger.logError("Updated Failed!");
            }
         });
    }
    
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    
    $scope.AprrovePi = function(obj) {
        $scope.piApproval.PIList=[];
        $scope.piApproval.PIList.push(obj);
        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">  Do you want to proceed approval ?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) {
            var obj={
                    "pIList":    $scope.piApproval.PIList,
                    "pIApprovalList":$scope.piApproval.PIApprovalList
                  };
            
            $http.post('app/piApproval/AprrovePi',obj).success(function(data){
                console.log(data);
                if(data.success){
                    logger.logSuccess("Approved successfully!");
                    $scope.getPIApproval();
                }else{
                    logger.logError("Aprroved Failed!");
                }
             });
        })
    }
    
    
    $scope.sendMail = function(obj) {
        $scope.piApproval.PIList=[];
        $scope.piApproval.PIList.push(obj);
        
        var obj={
                "pIList":    $scope.piApproval.PIList,
                "pIApprovalList":$scope.piApproval.PIApprovalList
              };
        
        $http.post('app/piApproval/sendMail',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Mail Sent successfully!");
            }else{
                logger.logError("Mail Failed!");
            }
         });
    }
    
    
    $scope.checkAMtVal = function(obj) {
        if($scope.piDtl.totalDtlAmt == null || $scope.piDtl.totalDtlAmt == "" || $scope.piDtl.totalDtlAmt == undefined){
            $scope.piDtl.totalDtlAmt = 0;
        }
        var amt = parseFloat($scope.piDtl.totalDtlAmt) + parseFloat(obj.actualAmount);
        var pramt = Math.round(parseFloat(obj.calcAmount));
        if(amt > pramt){
            logger.logError("Total Actual Amount should not exceed Premium amount");
            obj.actualAmount = 0;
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
                    url : "app/piApproval/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        console.log("result")
                        console.log(result)
                        if (result.success) {
                            logger.logSuccess(result.message);
                           // logger.logSuccess("Uploaded Successfully");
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
 
