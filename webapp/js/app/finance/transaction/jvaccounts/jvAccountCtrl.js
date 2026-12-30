/**
 * List page
 */
app.controller('jvaccountingListctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$state,$controller) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getJVAccountList = function(limit, offset) {
        var url = 'app/jvAccount/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lJVAccountingList);
            }else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    };
    $scope.getJVAccountList();
    $scope.add = function() {
        $state.go('app.finance.transaction.jvaccounts.jvaccounting.add');
    };
   
   
    $scope.edit=function(jvAccountNo){
        $location.path("/transaction/jvaccounts/jvaccounting/edit/"+jvAccountNo);
    }
    
   $scope.deleteJVAccount = function(JvAccountCode) {
       ngDialog.close();
       ngDialog.open({
           template : 'JVAccountDeleteModal',
           scope :$scope,
           controller: $controller('jvaccountingctrlDelete', {
               $scope: $scope,
               sJvAccountCode: JvAccountCode
           })
       });
      
  };
   
   
});

app.controller('jvaccountingctrlDelete', function($scope, $http,ngDialog,logger,$location,sJvAccountCode) {
    console.log(sJvAccountCode);
    $scope.DeleteConfirm = function(){
        $http.get('app/jvAccount/delete?JvAccountCode='+sJvAccountCode).success(function(data) {
            if (data == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.jVAccountCode !== sJvAccountCode;
                });
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    
    $scope.closeJVAccountDialog = function() {
        ngDialog.close();
     };
});
app.controller('jvaccountingctrlAdd', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,ListService,$stateParams,$timeout,validationService, toaster) {

    $scope.JvAccount = {
            jvAccountDate : '',
            voyageCode : '',
            vesselCode:'',
            partnerName: '',
            partnerCode:'',
            agreementNo : '',
            currencyName:'',
            currencyCode:'',
            sharingPercentage:'',
            jvType:'',
            commencementDate:'',
            completionDate:'',
            vesselOperatorCode:'',
            revenueTotal:'',
            operatingCostTotal:'',
            finalAmount:'',
            sectorCode:'',
            detail:[],
            operatingCostDetail:{}
        }
    $scope.OperatingCost ={};
    $scope.VoyageList = [];
    $scope.VesselList = [];
    $scope.PartnerList =[];
    $scope.JVAgreementList =[];
    $scope.CurrencyList =[];
    $scope.VesselOperatorList =[];
    $scope.JVAgreementDetailList =[];
    $scope.PortList =[];
    $scope.SlotList =[];  
    $scope.PoolQuoteList =[];
    $scope.sectorCode ='';
    $scope.PoolRateList =[];
    $scope.isEdit =false;
    $scope.isOperatingCost=false;
    
    // Parameters used for Operating Cost
    $scope.OperatingCost.portCost=0.0;
    $scope.OperatingCost.agencyCost=0.0;
    $scope.OperatingCost.charterLiability=0.0;
    $scope.OperatingCost.sundryExpenses=0.0;
    $scope.OperatingCost.otherCost=0.0;
    $scope.OperatingCost.bunkerFuelOilQty=0;
    $scope.OperatingCost.bunkerFuelOilRate=0.0;
    $scope.OperatingCost.bunkerFuelOilAmt=0.0;
    $scope.OperatingCost.bunkerGasOilQty=0;
    $scope.OperatingCost.bunkerGasOilRate=0.0;
    $scope.OperatingCost.bunkerGasOilAmount=0.0;
    $scope.OperatingCost.charterHireCostTime="00:00:00";
    $scope.OperatingCost.charterHireCostRate=0.0;
    $scope.OperatingCost.charterHireCostAmount=0.0;
    $scope.OperatingCost.offHireCostTime="00:00:00";
    $scope.OperatingCost.offHireCostRate=0.0;
    $scope.OperatingCost.offHireCostAmount=0.0;
    $scope.OperatingCost.bunkerFOConsumptionQty=0;
    $scope.OperatingCost.bunkerFOConsumptionRate=0.0;
    $scope.OperatingCost.bunkerFOConsumptionAmount=0.0;
    $scope.OperatingCost.bunkerGOConsumptionQty=0;
    $scope.OperatingCost.bunkerGOConsumptionRate=0.0;
    $scope.OperatingCost.bunkerGOConsumptionAmount=0.0;
   
    $scope.save =function(objJvAccount){
        debugger;
        objJvAccount.jvAccountDate=$('#jvAccountDate').val();
        objJvAccount.commencementDate=$('#commencementDate').val();
        objJvAccount.completionDate=$('#completionDate').val();
        if($scope.isEdit==false){
            console.log(objJvAccount);
            
            $http.post('app/jvAccount/save', objJvAccount).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Created successfully!");
                    $location.path("/transaction/jvaccounts/jvaccounting/list");
                }else{
                    logger.logError("Unable to Save");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }else{
            $http.post('app/jvAccount/update', objJvAccount).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Updated successfully!");
                    $location.path("/transaction/jvaccounts/jvaccounting/list");
                }else{
                    logger.logError("Unable to Update");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
        
    }
    
    $scope.cancel =function(){
        $location.path("/transaction/jvaccounts/jvaccounting/list");
    }
    
    $scope.showOperatingCost=function(){
        if($scope.isOperatingCost){
            $scope.isOperatingCost =false;
        }else{
            $scope.isOperatingCost =true;
        }
    }
   
    $scope.calculateOperatingCost = function(OperatingCostobj){
        $scope.JvAccount.operatingCostTotal = parseFloat(OperatingCostobj.portCost) + parseFloat(OperatingCostobj.agencyCost) + parseFloat(OperatingCostobj.charterLiability) + 
        parseFloat(OperatingCostobj.sundryExpenses) + parseFloat(OperatingCostobj.otherCost)+parseFloat(OperatingCostobj.bunkerFuelOilAmt)+parseFloat(OperatingCostobj.bunkerGasOilAmount)+
        parseFloat(OperatingCostobj.charterHireCostAmount)+parseFloat(OperatingCostobj.offHireCostAmount)+parseFloat(OperatingCostobj.bunkerFOConsumptionAmount)+ 
        parseFloat(OperatingCostobj.bunkerGOConsumptionAmount);
        
        $scope.JvAccount.finalAmount=$scope.JvAccount.revenueTotal - $scope.JvAccount.operatingCostTotal;
        $scope.JvAccount.operatingCostDetail=OperatingCostobj;
    }
    
    $scope.calculateBunkerFuelOilCost = function(OperatingCostobj){
        OperatingCostobj.bunkerFuelOilAmt=parseFloat(OperatingCostobj.bunkerFuelOilQty)*parseFloat(OperatingCostobj.bunkerFuelOilRate);
        $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.calculateBunkerGasOilCost = function(OperatingCostobj){
        OperatingCostobj.bunkerGasOilAmount =parseFloat(OperatingCostobj.bunkerGasOilQty)*parseFloat(OperatingCostobj.bunkerGasOilRate);
        $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.calculateCharterHireCost =function(OperatingCostobj){
        var arrCharterHireCost = (OperatingCostobj.charterHireCostTime).split(":");
        if(arrCharterHireCost[0]!= null || arrCharterHireCost[0] == undefined || arrCharterHireCost[0] == null)
        var DayInMin =parseInt(arrCharterHireCost[0])*24*60;
        var HourInMin =parseInt(arrCharterHireCost[1])*60;
        var Min = parseInt(arrCharterHireCost[2]);
        var TotalMin = DayInMin + HourInMin +Min;
        var CharterHireCostRatePerMin = OperatingCostobj.charterHireCostRate/1440;
        OperatingCostobj.charterHireCostAmount =(parseInt(TotalMin)*parseFloat(CharterHireCostRatePerMin)).toFixed(2);
        $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.calculateOffHireCost =function(OperatingCostobj){
       var arrOffHireCost = (OperatingCostobj.offHireCostTime).split(":");
       var DayInMin =parseInt(arrOffHireCost[0])*24*60;
       var HourInMin =parseInt(arrOffHireCost[1])*60;
       var Min = parseInt(arrOffHireCost[2]);
       var TotalMin = DayInMin + HourInMin +Min;
       var OffHireCostRatePerMin = OperatingCostobj.offHireCostRate/1440;
       OperatingCostobj.offHireCostAmount =(parseInt(TotalMin)*parseFloat(OffHireCostRatePerMin)).toFixed(2);
       $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.calculateBunkerFOConsumptionCost =function(OperatingCostobj){
        OperatingCostobj.bunkerFOConsumptionAmount =parseFloat(OperatingCostobj.bunkerFOConsumptionQty)*parseFloat(OperatingCostobj.bunkerFOConsumptionRate);
        $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.calculateBunkerGOConsumptionCost =function(OperatingCostobj){
        OperatingCostobj.bunkerGOConsumptionAmount = parseFloat(OperatingCostobj.bunkerGOConsumptionQty)*parseFloat(OperatingCostobj.bunkerGOConsumptionRate);
        $scope.calculateOperatingCost(OperatingCostobj);
    }
    
    $scope.loadDetailTable = function() {
        var generalInvoiceDtlTbl = {};
        generalInvoiceDtlTbl =  {
            pol : '',
            pod : '',
            slotCode : '',
            poolQuoteCode:'',
            d20:'',
            d40 : '',
            m20 : '',
            m40 : '',
            unit20:'',
            unit40:'',
            total:'',
            amount:''
        } ;
        $scope.JvAccount.detail.push(generalInvoiceDtlTbl);
    }
    
    $scope.loadDetailTable();
    
    $scope.addRow = function(tables) {
        var row = {
                pol : '',
                pod : '',
                slotCode : '',
                poolQuoteCode:'',
                d20:'',
                d40 : '',
                m20 : '',
                m40 : '',
                unit20:'',
                unit40:'',
                total:'',
                amount:''
        };
        tables.push(row);
    };

    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.JvAccount.detail = $scope.tablerow;
    };
    
    $('#JvAccountDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })
     $('#CommencementDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })
     $('#CompletionDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })
    
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.JvAccount.jvAccountDate = today;
    $scope.JvAccount.commencementDate = today;
    $scope.JvAccount.completionDate = today;
    
    $scope.dataList =ListService.getVesselList();
    $scope.dataList.then(function(list){
        $scope.VesselList = list;
    });
    
    
    $scope.$watch('JvAccount.vesselCode', function(newValue, oldValue) {
        $scope.VoyageList =[];          
        $scope.PartnerList=[];
        $scope.PortList =[];          
        $scope.sectorCode=[];
        $scope.JvAccount.partnerName='';
        $scope.JVAgreementList=[];
        $scope.JVAgreementDetailList=[];
        $scope.JvAccount.jvType='';
        $scope.JvAccount.commencementDate='';
        $scope.JvAccount.completionDate='';
        $scope.JvAccount.sharingPercentage ='';
        $scope.JvAccount.partnerCode='';
        $scope.JvAccount.agreementNo='';
        if (newValue != '' && newValue != undefined) {

            
            $scope.dataList =ListService.getVoyageList(newValue);
            $scope.dataList.then(function(list){
                $scope.VoyageList = list;
            });
            
            $scope.dataList =ListService.getPartnerList(newValue);
            $scope.dataList.then(function(list){
                $scope.PartnerList = list;
            });
            
        
        } else {

            $scope.VoyageList =[];          
            $scope.PartnerList=[];
            $scope.PortList =[];          
            $scope.sectorCode=[];
            $scope.JvAccount.partnerName='';
            $scope.JVAgreementList=[];
            $scope.JVAgreementDetailList=[];
            $scope.JvAccount.jvType='';
            $scope.JvAccount.commencementDate='';
            $scope.JvAccount.completionDate='';
            $scope.JvAccount.sharingPercentage ='';
          
        }
    });
    $scope.$watch('JvAccount.voyageCode', function(newValue, oldValue) {
         if (newValue != '' && newValue != undefined) {
            $scope.dataList = ListService.getPortList(newValue);
            $scope.dataList.then(function(PortLists){
                $scope.PortList = PortLists;
            });
            
            $scope.dataList = ListService.getSectorCode(newValue);
            $scope.dataList.then(function(sectorList){
                angular.forEach(sectorList, function(row, index) {
                    $scope.sectorCode = row.sectorCode;
                });
            });
         }else{
               $scope.PortList =[];          
               $scope.sectorCode='';
         }
    });
    
    $scope.$watch('JvAccount.partnerCode', function(newValue, oldValue) {
        $scope.JvAccount.partnerName='';
        $scope.JVAgreementList=[];
        
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.PartnerList, function(row, index) {
                if(row.partnerCode == newValue){
                    $scope.JvAccount.partnerName= row.partnerName;
                }
            });    
   
            $scope.dataList =ListService.getJVAgreementList($scope.JvAccount.vesselCode,newValue);
            $scope.dataList.then(function(list){
                console.log("list:::::::::::::::::::::JVAGREE::::::::::");
                console.log(list);
                $scope.JVAgreementList = list;
            });
        }else{
            $scope.JvAccount.partnerName='';
            $scope.JVAgreementList=[];
        }
    });
    $scope.$watch('JvAccount.agreementNo', function(newValue, oldValue) {
        $scope.JVAgreementDetailList=[];
        $scope.JvAccount.jvType='';
        $scope.JvAccount.commencementDate='';
        $scope.JvAccount.completionDate='';
        $scope.JvAccount.sharingPercentage ='';
    if (newValue != '' && newValue != undefined) {
        $scope.dataList =ListService.getJVAgreementDetail(newValue);
        $scope.dataList.then(function(list){
            $scope.JVAgreementDetailList =list;  
            angular.forEach($scope.JVAgreementDetailList, function(row, index) {
                $scope.JvAccount.jvType=row.jvType.trim();
                $scope.JvAccount.commencementDate=ListService.getDateInDDMMYYYY(row.commencementDate);
                $scope.JvAccount.completionDate=ListService.getDateInDDMMYYYY(row.completionDate);
                $scope.JvAccount.sharingPercentage =row.sharingPercentage;
            });
        });
        }else{
            $scope.JVAgreementDetailList=[];
            $scope.JvAccount.jvType='';
            $scope.JvAccount.commencementDate='';
            $scope.JvAccount.completionDate='';
            $scope.JvAccount.sharingPercentage ='';
        }
    });
    
    $scope.dataList =ListService.getCurrencyList();
    $scope.dataList.then(function(list){
        $scope.CurrencyList = list;
    });
    
    $scope.dataList =ListService.getVesselOperatorList();
    $scope.dataList.then(function(list){
        $scope.VesselOperatorList = list;
    });
   
    $scope.dataList =ListService.getSlotList();
    $scope.dataList.then(function(list){
        $scope.SlotList = list;
    });
    
    $scope.onVesselChange = function(VesselCode) {
       
        $scope.dataList =ListService.getVoyageList(VesselCode);
        $scope.dataList.then(function(list){
            $scope.VoyageList = list;
        });
        
        $scope.dataList =ListService.getPartnerList(VesselCode);
        $scope.dataList.then(function(list){
            $scope.PartnerList = list;
        });
        
    };
    
    $scope.onPartnerChange = function(sPartnerCode) {
        angular.forEach($scope.PartnerList, function(row, index) {
            if(row.partnerCode == sPartnerCode){
                $scope.JvAccount.partnerName= row.partnerName;
            }
        });
        
        $scope.dataList =ListService.getJVAgreementList( $scope.JvAccount.vesselCode,sPartnerCode);
        $scope.dataList.then(function(list){
            $scope.JVAgreementList = list;
        });
    };
    
    $scope.onJvAgreementChange = function(AgreementNo) {
        $scope.dataList =ListService.getJVAgreementDetail(AgreementNo);
        $scope.dataList.then(function(list){
            $scope.JVAgreementDetailList =list;  
            angular.forEach($scope.JVAgreementDetailList, function(row, index) {
                $scope.JvAccount.jvType=row.jvType.trim();
                $scope.JvAccount.commencementDate=ListService.getDateInDDMMYYYY(row.commencementDate);
                $scope.JvAccount.completionDate=ListService.getDateInDDMMYYYY(row.completionDate);
                $scope.JvAccount.sharingPercentage =row.sharingPercentage;
            });
        });
        
    };
    
    $scope.onVoyageChange = function(VoyageNo) {
        $scope.dataList = ListService.getPortList(VoyageNo);
        $scope.dataList.then(function(PortLists){
            $scope.PortList = PortLists;
        });
        
        $scope.dataList = ListService.getSectorCode(VoyageNo);
        $scope.dataList.then(function(sectorList){
            angular.forEach(sectorList, function(row, index) {
                $scope.sectorCode = row.sectorCode;
            });
        });
        
        
        
    };
    
    $scope.onSlotChange = function(rowDetails) {
        var obj={};
        var isFlag =true;
        if(rowDetails.pod == "" || rowDetails.pod == undefined){
            logger.logError("Please select valid POD!...");
            isFlag =false;
        }else if(rowDetails.pol == "" || rowDetails.pol == undefined){
            logger.logError("Please select valid POL!...");
            isFlag =false;
        }else if(rowDetails.pol == rowDetails.pod){
            logger.logError("POD and POL must not be same !...");
            isFlag =false;
        }
        if(isFlag){
            obj.pol=rowDetails.pol;
            obj.pod=rowDetails.pod;
            obj.completionDate= $scope.JvAccount.completionDate;
            obj.commencementDate =$scope.JvAccount.commencementDate;
            obj.slotCode =rowDetails.slotCode;
            obj.sectorCode=$scope.sectorCode;
            $scope.dataList = ListService.getPoolQuoteList(obj);
            $scope.dataList.then(function(PoolLists){
                $scope.PoolQuoteList = PoolLists;
            });
        }
    };
    
    
    $scope.onPoolQuoteChange= function(rowDetails) {
        var obj={};
        var isFlag =true;
        if(rowDetails.pod == "" || rowDetails.pod == undefined){
            logger.logError("Please select valid POD!...");
            isFlag =false;
        }else if(rowDetails.pol == "" || rowDetails.pol == undefined){
            logger.logError("Please select valid POL!...");
            isFlag =false;
        }else if(rowDetails.pol == rowDetails.pod){
            logger.logError("POD and POL must not be same !...");
            isFlag =false;
        }
        if(isFlag){
            obj.pol=rowDetails.pol;
            obj.pod=rowDetails.pod;
            obj.slotCode =rowDetails.slotCode;
            obj.voyageCode=$scope.JvAccount.voyageCode;
            obj.poolQuoteCode = rowDetails.poolQuoteCode;
            $scope.dataList = ListService.getPoolingMatrixRate(obj);
            $scope.dataList.then(function(PoolRateLists){
                $scope.PoolRateList = PoolRateLists;
                if($scope.PoolRateList.length>0){
                angular.forEach( $scope.PoolRateList, function(row, index) {
                    rowDetails.d20=row.d20;
                    rowDetails.d40=row.d40;
                    rowDetails.m20=row.m20;
                    rowDetails.m40=row.m40;
                    rowDetails.unit20=row.d20+row.m20;
                    rowDetails.unit40=row.d40+row.m40;
                    rowDetails.total=row.d20+row.m20+row.d40+row.m40;
                });
                }else{
                    rowDetails.d20=0;
                    rowDetails.d40=0;
                    rowDetails.m20=0;
                    rowDetails.m40=0;
                    rowDetails.unit20=0;
                    rowDetails.unit40=0;
                    rowDetails.total =0;
                }
            });
        }
    }
    
    $scope.calculateRevenueTotal = function(DetailList){
        var TotalAmount=0.0;
        angular.forEach(DetailList, function(row, index) {
            TotalAmount = TotalAmount+parseFloat(row.amount);
        });
        $scope.JvAccount.revenueTotal=TotalAmount;  
        $scope.JvAccount.finalAmount=$scope.JvAccount.revenueTotal - $scope.JvAccount.operatingCostTotal;
    };
    
    var JvAccountNo=$stateParams.JvAccountNo;
    if(JvAccountNo == undefined || JvAccountNo == null || JvAccountNo ==""){
        
    }else{
        $http.get('app/jvAccount/getJvAccountDetailforEdit?JvAccountNo='+JvAccountNo).success(function(data) {
            $scope.isEdit =true;
            $scope.isOperatingCost=true;
            $scope.sectorCode = data.sectorCode;
            $scope.onVoyageChange(data.voyageCode);
            $scope.JvAccount.vesselCode = data.vesselCode;
            $scope.onVesselChange(data.vesselCode);  
            $scope.onPartnerChange(data.partnerCode);
            $scope.onJvAgreementChange(data.agreementNo);
            $timeout(function() {
                $scope.JvAccount = data;            
                $scope.JvAccount.commencementDate=ListService.getDateInDDMMYYYY(data.commencementDate);
                $scope.JvAccount.completionDate=ListService.getDateInDDMMYYYY(data.completionDate);
                $scope.JvAccount.jvAccountDate=ListService.getDateInDDMMYYYY(data.jvAccountDate);
                $scope.OperatingCost =data.operatingCostDetail;
                $scope.JvAccount.voyageCode =data.voyageCode;
                $scope.JvAccount.agreementNo =data.agreementNo;
                $scope.JvAccount.vesselOperatorCode =data.vesselOperatorCode;
                angular.forEach($scope.PartnerList, function(row, index) {
                    if(row.partnerCode == data.partnerCode){
                        $scope.JvAccount.partnerName= row.partnerName;
                    }
                });
                
         
            }, 1000);
            
            debugger;
            angular.forEach(data.detail, function(row, index) {
                debugger;
                $scope.PoolQuoteList =row.poolQuoteList;
             });
            
        }).error(function(data) {
        });
    }
 });


app.service("ListService",function($http,$q){
    
    this.getVoyageList = function(VesselCode){
        var voyageList = $q.defer();
        $http.get('app/commonUtility/voyageList?vesselCode='+VesselCode).success(function(data) {
        
            voyageList.resolve(data);
        
        }).error(function(data) {
        
            voyageList.reject("Failed to get Voyage List");
        
        });
        return voyageList.promise;
    }
    
    this.getVesselList = function(){
        var vesselList = $q.defer();
        $http.get('app/jvAccount/getVesselList').success(function(data) {
        
            vesselList.resolve(data);
        
        }).error(function(data) {
        
            vesselList.reject("Failed to get Vessel List");
        
        });
        return vesselList.promise;
    }
    
    this.getPartnerList = function(VesselCode){
        var partnerList = $q.defer();
        $http.get('app/jvAccount/getPartnerList?VesselCode='+VesselCode).success(function(data) {
        
            partnerList.resolve(data);
        
        }).error(function(data) {
        
            partnerList.reject("Failed to get Partner List");
        
        });
        return partnerList.promise;
    }
    
    this.getJVAgreementList = function(VesselCode,PartnerCode){
        var jvAgreementList = $q.defer();
        console.log("VesselCode:::::::::"+VesselCode+":::::::::::::::partnerCode:::::::::::::::::"+PartnerCode)
        $http.get('app/jvAccount/getJVAgreementList?VesselCode='+VesselCode+'&PartnerCode='+PartnerCode).success(function(data) {
        
            jvAgreementList.resolve(data);
        
        }).error(function(data) {
        
            jvAgreementList.reject("Failed to getJVAgreementList");
        
        });
        return jvAgreementList.promise;
    }
    
    this.getCurrencyList = function(){
        var CurrencyList = $q.defer();
        $http.get('app/jvAccount/getCurrencyList').success(function(data) {
        
            CurrencyList.resolve(data);
        
        }).error(function(data) {
        
            CurrencyList.reject("Failed to CurrencyList");
        
        });
        return CurrencyList.promise;
    }
    
    this.getVesselOperatorList = function(){
        var VesselOperatorList = $q.defer();
        $http.get('app/jvAccount/getVesselOperatorList').success(function(data) {
        
            VesselOperatorList.resolve(data);
        
        }).error(function(data) {
        
            VesselOperatorList.reject("Failed to VesselOperatorList");
        
        });
        return VesselOperatorList.promise;
    }
    
    this.getJVAgreementDetail =function(AgreementNo){
        var AgreementDetailList = $q.defer();
        $http.get('app/jvAccount/getJVAgreementDetail?AgreementNo='+AgreementNo).success(function(data) {
        
            AgreementDetailList.resolve(data);
        
        }).error(function(data) {
        
            AgreementDetailList.reject("Failed to AgreementDetailList");
        
        });
        return AgreementDetailList.promise;
    }
    
    this.getDateInDDMMYYYY=function convert(str) {
        var date = new Date(str),
            mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("/");
    }
    
    this.getPortList = function(VoyageNo){
        var portList = $q.defer();
        $http.get('app/jvAccount/getPortList?voyageCode='+VoyageNo).success(function(data) {
            portList.resolve(data);
        
        }).error(function(data) {
        
            portList.reject("Failed to get portList List");
        
        });
        return portList.promise;
    }
    
    this.getSlotList = function(){
        var slotList = $q.defer();
        
        $http.get('app/jvAccount/getSlotList').success(function(data) {
            slotList.resolve(data);
        }).error(function(data) {
            slotList.reject("Failed to get Slot  List");
        });
        return slotList.promise;
    }
    
    this.getPoolQuoteList = function(objJVAccouting){
        var PoolList = $q.defer();
        
        $http.post('app/jvAccount/getPoolQuoteList',objJVAccouting).success(function(data) {
            PoolList.resolve(data);
        }).error(function(data) {
            PoolList.reject("Failed to PoolList  List");
        });
        return PoolList.promise;
    }
    
    this.getPoolingMatrixRate = function(objPoolDetail){
        var PoolRateList = $q.defer();
        
        $http.post('app/jvAccount/getPoolingMatrixRate',objPoolDetail).success(function(data) {
            PoolRateList.resolve(data);
        }).error(function(data) {
            PoolRateList.reject("Failed to getPoolingMatrixRate  List");
        });
        return PoolRateList.promise;
    }
    
    this.getSectorCode = function(VoyageNo){
        var sectorList = $q.defer();
        
        $http.get('app/jvAccount/getSectorCode?voyageCode='+VoyageNo).success(function(data) {
            sectorList.resolve(data);
        }).error(function(data) {
            sectorList.reject("Failed to Sector  List");
        });
        return sectorList.promise;
    }
    
    
});

app.controller('jvaccountingViewctrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,$stateParams,ListService) {
    $scope.JvAccount = {
            jvAccountDate : '',
            voyageCode : '',
            vesselCode:'',
            partnerName: '',
            partnerCode:'',
            agreementNo : '',
            currencyName:'',
            currencyCode:'',
            sharingPercentage:'',
            jvType:'',
            commencementDate:'',
            completionDate:'',
            vesselOperatorCode:'',
            revenueTotal:'',
            operatingCostTotal:'',
            finalAmount:'',
            detail:[],
            operatingCostDetail:''
        }
    var JvAccountNo=$stateParams.JvAccountNo;
    $http.get('app/jvAccount/getJvAccountDetail?JvAccountNo='+JvAccountNo).success(function(data) {
        $scope.JvAccount = data;
        console.log($scope.JvAccount);
        $scope.JvAccount.commencementDate=ListService.getDateInDDMMYYYY(data.commencementDate);
        $scope.JvAccount.completionDate=ListService.getDateInDDMMYYYY(data.completionDate);
        $scope.JvAccount.jvAccountDate=ListService.getDateInDDMMYYYY(data.jvAccountDate);
        
        $scope.OperatingCost ={};
        $scope.OperatingCost.portCost=0.0;
        $scope.OperatingCost.agencyCost=0.0;
        $scope.OperatingCost.charterLiability=0.0;
        $scope.OperatingCost.sundryExpenses=0.0;
        $scope.OperatingCost.otherCost=0.0;
        $scope.OperatingCost.bunkerFuelOilQty=0;
        $scope.OperatingCost.bunkerFuelOilRate=0.0;
        $scope.OperatingCost.bunkerFuelOilAmt=0.0;
        $scope.OperatingCost.bunkerGasOilQty=0;
        $scope.OperatingCost.bunkerGasOilRate=0.0;
        $scope.OperatingCost.bunkerGasOilAmount=0.0;
        $scope.OperatingCost.charterHireCostTime="00:00:00";
        $scope.OperatingCost.charterHireCostRate=0.0;
        $scope.OperatingCost.charterHireCostAmount=0.0;
        $scope.OperatingCost.offHireCostTime="00:00:00";
        $scope.OperatingCost.offHireCostRate=0.0;
        $scope.OperatingCost.offHireCostAmount=0.0;
        $scope.OperatingCost.bunkerFOConsumptionQty=0;
        $scope.OperatingCost.bunkerFOConsumptionRate=0.0;
        $scope.OperatingCost.bunkerFOConsumptionAmount=0.0;
        $scope.OperatingCost.bunkerGOConsumptionQty=0;
        $scope.OperatingCost.bunkerGOConsumptionRate=0.0;
        $scope.OperatingCost.bunkerGOConsumptionAmount=0.0;
        $scope.OperatingCost =data.operatingCostDetail;
        $scope.displayedCollection=$scope.JvAccount.detail;
       
        
    }).error(function(data) {
    });
    
    $scope.close =function(){
        $location.path("/transaction/jvaccounts/jvaccounting/list");
    }
});


