'use strict';
app.controller('ewriApprovalCtrl', function($scope,$controller, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window,sharedProperties, $timeout,validationService,toaster) {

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
    $scope.toBePaid=[];
    $scope.displayedCollection = [];
     $scope.yearsListDrop=[];
     $scope.apprTotal = 0;
     $scope.toBePaid=0.0;
     $scope.hmApprovalDtl={
         selectedYear:'',
         vesselName:'',
         insuranceType:'',
         quarter:'',
         dueDate:'',
         invoiceNo:'',
         calcAmount:0,
         actualAmount:0,
         totalAmount:0,
         remarks:''
     };
     
     $scope.hmDtl={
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
             totalHMDtlAmt:'',
             totalWARDtlAmt:''
         };
     $scope.hmDtl1={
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
             totalHMDtlAmt:'',
             totalWARDtlAmt:''
         };
     $scope.hmApprovalDtl.hmApprovalList=[];
     $scope.hmApprovalDtl.hmIVList=[];
     $scope.hmApprovalDtl.hmWarRiskList=[];
     $scope.hmVesselList = [];
     $scope.vesselNamelist = [];
     $scope.quarterlist = [];
     $scope.approvedhmIVList = [];
     $scope.approvedhmWarRiskList = [];
     for(var i=1;i<5;i++){
         var aa=["st","st","nd","rd","th","th"];
         $scope.quarterlist.push(i+aa[i]+' Quarter');
     }
     $scope.gethmSummary=function(grandTot){
         $scope.hmApprovalDtl.hmWarRiskList=[];
         $scope.hmApprovalDtl.hmIVList=[];
         var aa=["st","st","nd","rd","th","th"];
     for(var i=1;i<5;i++){
         var hmDtl={
                 vesselName:'',
                 insuranceType:'',
                 quarter:i+aa[i]+' Quarter',
                 dueDate:'',
                 invoiceNo:'',
                 calcAmount:(grandTot/4),
                 actualAmount:0,
                 totalAmount:0,
                 remarks:''
             };
         var hmDtl1={
                 vesselName:'',
                 insuranceType:'',
                 quarter:i+aa[i]+' Quarter',
                 dueDate:'',
                 invoiceNo:'',
                 calcAmount:(grandTot/4),
                 actualAmount:0,
                 totalAmount:0,
                 remarks:''
             };
         
         $scope.hmApprovalDtl.hmIVList.push(hmDtl);
         $scope.hmApprovalDtl.hmWarRiskList.push(hmDtl1);
     }
     }
     var d = new Date();
     var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }
    
    
    $http.get('app/ewApproval/getCLVessel').success(function(data){
        $scope.hmVesselList = data.commonUtilityBean
    })
    
    $scope.$watch('hmDtl1.vesselName', function(newValue, oldValue) {
        console.log(newValue);
        $http.post('app/ewApproval/getVesselQtrAmt?year='+$scope.hmApprovalDtl.selectedYear+'&vessel='+newValue).success(function(data){
            //$scope.hmDtl1.calcAmount=data.grandTot;
            $scope.hmDtl1.insuranceTypeId = data.lhmApproval[0].insuranceTypeId;
            $scope.hmDtl1.clApprovalDtlId = data.lhmApproval[0].clApprovalDtlId;
            $scope.hmDtl1.calcAmount=data.lhmApproval[0].total/4;
            $scope.hmDtl1.totalWARDtlAmt=data.totPremValue;
        });
    });
    
    
    $scope.getHMApproval=function(){
        $http.post('app/ewApproval/list?selYear='+$scope.hmApprovalDtl.selectedYear+'&selVessel='+$scope.hmApprovalDtl.selectedVessel).success(function(data){
            console.log(data);
          //##
            $scope.hmApprovalDtl.hmApprovalList=data.lhmApproval;
//            $scope.approvedhmIVList = data.hmIVList;
         //##
            $scope.approvedhmWarRiskList = data.hmWarRiskList;
            $scope.totalValue=data.totalValue;
            $scope.totalIncValue=data.totalIncValue;
            $scope.totPremValue=data.totPremValue;
            $scope.totPremIValue=data.totPremIValue;
            $scope.totIssuanceFee=data.totIssuanceFee;
            $scope.totPreIssuanceFee=data.totPreIssuanceFee;
            $scope.totPremWarRisk=data.totPremWarRisk;
            $scope.totPremIssuWarRisk=data.totPremIssuWarRisk;
            $scope.totWar=data.totWar;
            $scope.grandTot=data.grandTot;
            $scope.vesselName=data.vesselName.substring(0,data.vesselName.length-1);
            $scope.gethmSummary($scope.grandTot);
            $scope.vesselNamelist = [];
            for(var i=0;i<data.lhmApproval.length;i++){
                $scope.vesselNamelist.push(data.lhmApproval[i].vesselName);
            }
            console.log($scope.vesselNamelist);
        });
        $scope.toBePaid=0.0;
        $timeout(function () {
            $http.post('app/ewApproval/approvedList?year=' + $scope.hmApprovalDtl.selectedYear+'&vessel='+$scope.hmApprovalDtl.selectedVessel).success(function(data) {
                $scope.apprTotal =0;
                $scope.approvedList = data.approvedList;
                for(var i =0;i<$scope.approvedList.length;i++){
                    $scope.apprTotal=$scope.apprTotal+$scope.approvedList[i].actualAmount;
                }
                $scope.toBePaid =parseFloat($scope.grandTot)-parseFloat($scope.apprTotal) ; 
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }, 1000);
        
       
    }
    $scope.approveHm=function(){
//        if($scope.hmApprovalDtl.toBePaid>$scope.hmApprovalDtl.amount){
            $scope.hmApprovalDtl.hmIVList=[];
            $scope.hmApprovalDtl.hmWarRiskList=[];
            $scope.hmApprovalDtl.hmIVList.push($scope.hmDtl);
            $scope.hmApprovalDtl.hmWarRiskList.push($scope.hmDtl1);
            console.log($scope.hmApprovalDtl);
            $http.post('app/ewApproval/save', $scope.hmApprovalDtl).success(function(datas){
                console.log($scope.hmApprovalDtl);
                if(datas.success){
                    logger.logSuccess("Saved successfully!");
                    $state.reload();
                }
            })
//        }
    }
    
    $scope.approvedEWList = function() {
        if($scope.hmApprovalDtl.selectedYear != null && $scope.hmApprovalDtl.selectedYear !=''){
            $http.get('app/ewApproval/approvedList?year=' + $scope.hmApprovalDtl.selectedYear+'&vessel='+$scope.hmApprovalDtl.selectedVessel).success(function(data) {
                $scope.apprTotal =0;
                $scope.approvedList = data.approvedList;
                for(var i =0;i<$scope.approvedList.length;i++){
                    $scope.apprTotal=$scope.apprTotal+$scope.approvedList[i].actualAmount;
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            ngDialog.open({
                scope : $scope,
                template : 'views/insurance/ewriApproval/EWApprPop',
                controller : $controller('PopAApprCtrl', {
                    $scope : $scope,
//                    tbappObj : tbappObj,
//                    hdrList : hdrList,
//                    apprTotal : $scope.apprTotal,
//                    year : year,
//                    vessel : vessel,
                    $http : $http,
                    ngDialog : ngDialog,
                    logger : logger,
                    sharedProperties : sharedProperties,
                    toaster : toaster,
                    $rootScope : $rootScope
                }),
//                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false
//                preCloseCallback : $scope.getList
            });
        } else{
           
        }
    }
    
    $scope.updateRow = function(obj) {
        $http.post('app/ewApproval/update',obj).success(function(data){
            console.log(data);
            if(data.success){
                logger.logSuccess("Updated successfully!");
            }else{
                logger.logError("Updated Failed!");
            }
         });
    }
    
    
    $scope.Aprroverow=function(obj){
        
        $http.post('app/ewApproval/list',$scope.hmApprovalDtl.selectedYear).success(function(data){
            console.log(data);
            $scope.hmApprovalDtl.hmApprovalList=data.lhmApproval;  
        });
        $scope.hmApprovalDtl.hmIVList=[];
        $scope.hmApprovalDtl.hmIVList.push(obj);
        $scope.hmApprovalDtl.hmApprovalList= $scope.hmApprovalDtl.hmApprovalList;
        console.log($scope.hmApprovalDtl);
        $http.post('app/ewApproval/AprroveWarRisk', $scope.hmApprovalDtl).success(function(datas){
            console.log($scope.hmApprovalDtl);
            if(datas.success){
                logger.logSuccess("Saved successfully!");
            }
        })
    }
    
 $scope.AprroveWarRisk=function(obj){
     if($scope.toBePaid >= obj.actualAmount ){
        
        $http.post('app/ewApproval/list',$scope.hmApprovalDtl.selectedYear).success(function(data){
            console.log(data);
            $scope.hmApprovalDtl.hmApprovalList=data.lhmApproval;  
        });
        $scope.hmApprovalDtl.hmIVList=[];
        $scope.hmApprovalDtl.hmIVList.push(obj);
        $scope.hmApprovalDtl.hmApprovalList= $scope.hmApprovalDtl.hmApprovalList;
        console.log($scope.hmApprovalDtl);
        $http.post('app/ewApproval/AprroveWarRisk', $scope.hmApprovalDtl).success(function(datas){
            console.log($scope.hmApprovalDtl);
            if(datas.success){
                logger.logSuccess("Saved successfully!");
            }
        })
 }else{
     logger.logError("Not Allowed! Exceeds total premium");
 }
    }
 
 
 $scope.sendMail = function(obj) {
     $http.post('app/ewApproval/sendMail',obj).success(function(data){
         console.log(data);
         if(data.success){
             logger.logSuccess("Mail Sent successfully!");
         }else{
             logger.logError("Mail Failed!");
         }
      });
 } 
 
 $scope.checkAMtVal = function(obj,type) {
     if($scope.hmDtl.totalHMDtlAmt == null || $scope.hmDtl.totalHMDtlAmt == "" || $scope.hmDtl.totalHMDtlAmt == undefined){
         $scope.hmDtl.totalHMDtlAmt = 0;
     }
     if($scope.hmDtl1.totalWARDtlAmt == null || $scope.hmDtl1.totalWARDtlAmt == "" || $scope.hmDtl1.totalWARDtlAmt == undefined){
         $scope.hmDtl1.totalWARDtlAmt = 0;
     }
     var amtHMD = parseFloat($scope.hmDtl.totalHMDtlAmt) + parseFloat(obj.actualAmount);
     var pramtHMD = Math.round(parseFloat(obj.calcAmount));
     
     var amtWAR = parseFloat($scope.hmDtl1.totalWARDtlAmt) + parseFloat(obj.actualAmount);
     var pramtWAR = Math.round(parseFloat(obj.calcAmount));
     
//     if(amtHMD > pramtHMD && type == 'HM'){
//         logger.logError("Total Actual Amount should not exceed Premium amount");
//         obj.actualAmount = 0;
//     }
     if(amtWAR > pramtWAR && type == 'WAR'){
//         logger.logError("Total Actual Amount should not exceed Premium amount");
//         obj.actualAmount = 0;
     }
 }
 
 
 $scope.popInfo = function(tbappObj ){
     $scope.callDialog($scope, tbappObj,$scope.rowCollection,$scope.hmApprovalDtl.selectedYear, $scope.toBePaid,$scope.hmApprovalDtl.selectedVessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope)
 }
 

 $scope.callDialog = function($scope, tbappObj,toBePaid,hdrList,year,vessel, $http, ngDialog, logger, sharedProperties, toaster, $rootScope){
     ngDialog.open({
         scope : $scope,
         template : 'views/insurance/ewriApproval/EWinfoPop',
         controller : $controller('PopAddCtrl', {
             $scope : $scope,
             tbappObj : tbappObj,
             hdrList : hdrList,
             apprTotal : $scope.apprTotal,
             toBePaid : $scope.toBePaid,
             year : year,
             vessel : vessel,
             $http : $http,
             ngDialog : ngDialog,
             logger : logger,
             sharedProperties : sharedProperties,
             toaster : toaster,
             $rootScope : $rootScope
         }),
//         className : 'ngdialog-theme-plain',
         showClose : false,
         closeByDocument : false,
         closeByEscape : false
//         preCloseCallback : $scope.getList
     });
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
                 url : "app/ewApproval/uploadfile",
                 data : frmData,
                 contentType : false,
                 processData : false,
                 success : function(result) {
                     console.log("result")
                     console.log(result)
                     if(result.success){
                         logger.logSuccess(result.message);
                     }else{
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

app.controller('PopAddCtrl', function($scope, tbappObj,hdrList,apprTotal ,year,toBePaid,vessel, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService, $location, $controller) {
    
    var count=0;
    $scope.subjectList = [];
    $scope.tmpAppr = tbappObj;
    $scope.apprTotal = apprTotal;
    $scope.toBePaid = toBePaid;
    $scope.cancelpop = function() {
        ngDialog.close();
    };

});

app.controller('PopAApprCtrl', function($scope,   $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope, validationService, $location, $controller) {
    
    var count=0;
    $scope.subjectList = [];
    $scope.cancelpop = function() {
        ngDialog.close();
    };

});
