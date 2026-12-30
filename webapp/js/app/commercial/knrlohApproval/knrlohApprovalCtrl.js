'use strict';
app.controller('awrApprovalCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService) {
    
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
    $scope.yearsListDrop=[];
    $scope.voyageIdlist = [];
    $scope.vesselNamelist = [];
    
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
     } ];
     
/*     $scope.awrApprovalDtl={
         selectedYear:'',
         insuranceType:'',
         vesselName:'',
         quarter:'',
         dueDate:'',
         invoiceNo:'',
         calcAmount:0,
         actualAmount:0,
         totalAmount:0,
         remarks:''
     };*/
     
     $scope.awrApproval={
             selectedYear:'',
             insuranceMasterId:0,
             insuranceTypeId:0,
             brokerCode:'',
             insurerCode:'',
             fromDate:'',
             toDate:'',
             premiumValue:0,
             total:0,
             count:0,
             vesselName:'',
             vesselCode:'',
             rotation:'',
             allocType:'',
             remarks:'',
             brokerName:'',
             insurerName:'',
             vesselSolddate:'',
             amount:'',
             invoiceNo:'',
             dueDate:'',
             period:'',
             quarter:'',
             year:'',
             pInvoiceNo:'',
             status:'',
             port:'',
             voyagel:''
         };
     
     $scope.awrApprovalDtl={
             selectedYear:'',
             insuranceMasterId:0,
             insuranceTypeId:0,
             brokerCode:'',
             insurerCode:'',
             fromDate:'',
             toDate:'',
             premiumValue:0,
             total:0,
             count:0,
             vesselName:'',
             vesselCode:'',
             rotation:'',
             allocType:'',
             remarks:'',
             brokerName:'',
             insurerName:'',
             vesselSolddate:'',
             amount:'',
             invoiceNo:'',
             dueDate:'',
             period:'',
             quarter:'',
             year:'',
             pInvoiceNo:'',
             status:'',
             port:'',
             voyagel:''
         };
     
     
     
     
     $scope.awrApproval.period = 1;
     $scope.awrApproval.awrApprovalList=[];
     $scope.awrApproval.awrpDetailList=[];
    // $scope.awrApproval.hmWarRiskList=[];
     $scope.awrApproval.awrpDetailList1=[];
/*     $scope.gethmSummary=function(grandTot){
         $scope.awrApproval.hmWarRiskList=[];
         var aa=["st","st","nd","rd","th","th"];
     for(var i=1;i<5;i++){
       
         var awrpdtl1={$scope.voyageIdlist = [];
                 insuranceType:'',
                 quarter:i+aa[i]+' Quarter',
                 dueDate:'',
                 invoiceNo:'',
                 calcAmount:(grandTot/4),
                 actualAmount:0,
                 totalAmount:0,
                 remarks:''
             };
         $scope.awrApproval.hmWarRiskList.push(awrpdtl1);
     }
     }*/
     var d = new Date();
     var n = d.getFullYear();
    for(var i=2015;i<=n+3;i++){
        var year={};
        year=i;
        $scope.yearsListDrop.push(year);
    }
    
    $scope.$watch('awrApprovalDtl.vesselName', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/knrlohApproval/voyDtllist?year=' + $scope.awrApproval.selectedYear + '&vessel='+newValue).success(function(data){
            console.log(data);
           // $scope.awrApprovalDtl = data.awrApprovalList[0];
            $scope.voyageIdlist = [];
            
            for(var i=0; i< data.awrApprovalList.length;i++){
                 $scope.voyageIdlist.push(data.awrApprovalList[i].voyagel);
             }
            console.log($scope.awrApprovalDtl);
            console.log(data.awrApprovalList[0]);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    
    
    $scope.$watch('awrApprovalDtl.voyagel', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        $http.post('app/knrlohApproval/vslDtllist?year=' + $scope.awrApproval.selectedYear + '&vessel='+$scope.awrApprovalDtl.vesselName + '&voyage='+newValue).success(function(data){
            console.log(data);
           // $scope.awrApprovalDtl = data.awrApprovalList[0];
            $scope.portlist = [];
            for(var i=0; i< data.awrApprovalList.length;i++){
                $scope.portlist.push(data.awrApprovalList[i]);
            }
            console.log($scope.awrApprovalDtl);
            console.log(data.awrApprovalList[0]);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    
    $scope.increaseLimit = function () {
        if ($scope.display_limit < $scope.yearListVal.length) {
            $scope.display_limit += 50;
        }
      };
    
    $scope.$watch('awrApprovalDtl.port', function(newValue, oldValue) {
        debugger;
        console.log(newValue);
        var portlist = [];
        var port="";
        portlist = newValue;
        for(var i=0;i<portlist.length;i++){
            if(port==""){port = "'"+portlist[i]+"'";}
            else{port +=",'"+ portlist[i]+"'";}    
        }
        
        $http.post('app/knrlohApproval/getDtllist?year=' + $scope.awrApproval.selectedYear + '&vessel='+$scope.awrApprovalDtl.vesselName + '&voyage='+$scope.awrApprovalDtl.voyagel + '&port='+port).success(function(data){
            console.log(data);
            //$scope.awrApprovalDtl = data.awrApprovalList[0];
            $scope.awrApprovalDtl.selectedYear= data.awrApprovalList[0].selectedYear;
            $scope.awrApprovalDtl.insuranceMasterId= data.awrApprovalList[0].insuranceMasterId;
            $scope.awrApprovalDtl.insuranceTypeId= data.awrApprovalList[0].insuranceTypeId;
            $scope.awrApprovalDtl.brokerCode= data.awrApprovalList[0].brokerCode;
            $scope.awrApprovalDtl.insurerCode= data.awrApprovalList[0].insurerCode;
            $scope.awrApprovalDtl.fromDate= data.awrApprovalList[0].fromDate;
            $scope.awrApprovalDtl.toDate= data.awrApprovalList[0].toDate;
            $scope.awrApprovalDtl.premiumValue= data.awrApprovalList[0].premiumValue;
            $scope.awrApprovalDtl.total= data.awrApprovalList[0].total;
            $scope.awrApprovalDtl.count= data.awrApprovalList[0].count;
            $scope.awrApprovalDtl.vesselName= data.awrApprovalList[0].vesselName;
            $scope.awrApprovalDtl.vesselCode= data.awrApprovalList[0].vesselCode;
            $scope.awrApprovalDtl.rotation= data.awrApprovalList[0].rotation;
            $scope.awrApprovalDtl.allocType= data.awrApprovalList[0].allocType;
            //$scope.awrApprovalDtl.remarks= data.awrApprovalList[0].remarks;
            $scope.awrApprovalDtl.brokerName= data.awrApprovalList[0].brokerName;
            $scope.awrApprovalDtl.insurerName= data.awrApprovalList[0].insurerName;
            $scope.awrApprovalDtl.vesselSolddate= data.awrApprovalList[0].vesselSolddate;
            $scope.awrApprovalDtl.amount= data.awrApprovalList[0].amount;
            $scope.awrApprovalDtl.invoiceNo= data.awrApprovalList[0].invoiceNo;
            $scope.awrApprovalDtl.dueDate= data.awrApprovalList[0].dueDate;
            $scope.awrApprovalDtl.period= data.awrApprovalList[0].period;
            $scope.awrApprovalDtl.quarter= data.awrApprovalList[0].quarter;
            $scope.awrApprovalDtl.year= data.awrApprovalList[0].year;
            $scope.awrApprovalDtl.pInvoiceNo= data.awrApprovalList[0].pInvoiceNo;
            $scope.awrApprovalDtl.status= data.awrApprovalList[0].status;
            //$scope.awrApprovalDtl.port= data.awrApprovalList[0].port;
            $scope.awrApprovalDtl.voyagel= data.awrApprovalList[0].voyagel;
            
           /* $scope.portlist = [];
            for(var i=0; i< data.awrApprovalList.length;i++){
                $scope.portlist.push(data.awrApprovalList[i].port);
            }*/
            console.log($scope.awrApprovalDtl);
            console.log(data.awrApprovalList[0]);
            //$scope.lohPeriodList = data.lohPeriodList[0];
        });
    });
    
    $scope.getawrp=function(){
        $http.post('app/knrlohApproval/list',$scope.awrApproval.selectedYear).success(function(data){
            $scope.awrApproval.awrApprovalList=data.awrApprovalList;
            $scope.awrApproval.awrpDetailList1=data.awrDtlApprovalList;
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
            
            /*$scope.gethmSummary($scope.grandTot);*/
            console.log($scope.awrApproval.awrpDetailList1);
            
            $scope.vesselNamelist = [];
            for(var i=0;i<data.awrApprovalList.length;i++){
                 if($scope.vesselNamelist.indexOf(data.awrApprovalList[i].vesselName) > -1){
                    
                }else{
                    $scope.vesselNamelist.push(data.awrApprovalList[i].vesselName);
                }                
            }
            console.log($scope.vesselNamelist);
        });
    }
    
    
    $scope.saveHm=function(){
        $scope.awrApproval.awrpDetailList = [];
        
        var portlist = [];
        var port="";
        portlist = $scope.awrApprovalDtl.port;
        for(var i=0;i<portlist.length;i++){
            if(port==""){port = "'"+portlist[i]+"'";}
            else{port +=",'"+ portlist[i]+"'";}    
        }        
        $scope.awrApprovalDtl.port = port;
        
        $scope.awrApproval.awrpDetailList.push($scope.awrApprovalDtl);
        console.log($scope.awrApproval);
        $http.post('app/knrlohApproval/save', $scope.awrApproval).success(function(datas){
            if(datas.success){
                logger.logSuccess("Saved successfully!");
                $scope.awrApproval.awrpDetailList ="";
                $scope.awrApprovalDtl ="";
            }
        })
    }
    
    $scope.updateRow=function(awrpApprovalDtl){
        $scope.awrApproval.awrpDetailList = [];
        $scope.awrApproval.awrpDetailList.push(awrpApprovalDtl);
        console.log($scope.awrApproval);
        $http.post('app/knrlohApproval/update', $scope.awrApproval).success(function(datas){
            if(datas.success){
                logger.logSuccess("Updated successfully!");
            }
        })
    }
    
    $scope.AprrovePi = function(awrpApprovalDtl){
        var approveList = [];
        if(awrpApprovalDtl.awrpDtlId != null && awrpApprovalDtl.awrpDtlId != '' && awrpApprovalDtl.status == 0){
            $scope.awrApproval.awrpDetailList = [];
            $scope.awrApproval.awrpDetailList.push(awrpApprovalDtl);
        }
        
        
        /*var resultBean = {
                awrpDetailList : $scope.awrApproval
            };*/
        var resultBean = [];
        resultBean.push($scope.awrApproval);
        console.log(resultBean);
        if($scope.awrApproval.awrpDetailList.length > 0){
            console.log(resultBean);
            $http.post('app/knrlohApproval/approveawrp', $scope.awrApproval).success(function(data) {
                if(data.success == true){
                    logger.logSuccess("Approved Successfully");
                    //$scope.getPeriodList();
                }else{
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            logger.logError("Please Try Again");
        }
        
    }
    
    
    $scope.exportExcel = function(awrpApprovalDtl){
        console.log("Export Excel");
        console.log(awrpApprovalDtl);
        
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
      
        $scope.filename="KNRLOHApproval"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
        
        $scope.awrApproval.filename="KNRLOHApproval"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        $http.post('app/knrlohApproval/exportawrp', $scope.awrApproval).success(function(data) {
            if(data.success == true){
                $('#exportXl').remove();
                $('.excel').append('<div id="exportXl"></div>');
                        var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                    
                       $('#exportXl').append(file);
                       $("#tbExcelExport").bind('click', function() {
                       });
                       $('#tbExcelExport').simulateClick('click');
                
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    
});
