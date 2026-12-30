'use strict';
app.controller('agencyJobListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $filter, sharedProperties, $state, disbursementService,$controller, $window ) {  

    //$scope.pageCounters = [ 5, 10, 20, 50, 100, 500, 1000 ];
    $scope.index = [];
    $scope.checked = [];
    var index = "";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.isTax = false;

    $scope.tempList = [];
 	$scope.agencyJob = {
        supplierCode : '',
        month : '',
        year : '',
        portCode : '',
        disdisbursemnetDate: '',
        formCode :'F3668',
        companyCode:'',
		voyage: '',
		status: '',
		jobType: '',
        credittables : [],
        requestBy :'',
        poRefNum : ''
       
    };

$scope.monthList=[
    
    { id: '01', text: 'January' },
    { id: '02', text: 'February' },
    { id: '03', text: 'March' },
    { id: '04', text: 'April' },
    { id: '05', text: 'May' },
    { id: '06', text: 'June' },
    { id: '07', text: 'July' },
    { id: '08', text: 'August' },
    { id: '09', text: 'September' },
    { id: '10', text: 'October' },
    { id: '11', text: 'November' },
    { id: '12', text: 'December' }
  
] 

var today = new Date();
var dd = today.getDate();
var mm = today.getMonth() + 1; // January is 0!
var yyyy = today.getFullYear();
if (dd < 10) {
    dd = '0' + dd;
}
if (mm < 10) {
    mm = '0' + mm;
}
var todayDate = dd + '/' + mm + '/' + yyyy;

$scope.agencyJob.disdisbursemnetDate = todayDate;

$scope.yearList = [];
for (var i = yyyy; i >= 2010; i--) {
    var year = {};
    year.id = i;
    year.text = '' + i;
    $scope.yearList.push(year);
}

$scope.reset = function(){
    
    $scope.agencyJob = {
            supplierCode : '',
            month : '',
            year : '',
            portCode : '',
            disdisbursemnetDate: '',
        	formCode :'F3668',
            companyCode:'',
			voyage: '',
			status: '',
			jobType: '',
            credittables : [],
            requestBy: '',
           
        };
$scope.getTranslationList();
};

$scope.getDropdownvalue = function() {
    // alert($('#form_code_id').val());
    $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
        $scope.companyList = [];
        var ii = 0;
        console.log("disbursement company");
        console.log(datas);
        var company1 = $filter('filter')(datas, {
            text : 'SSP-SIN'
        })[0];
        var company2 = $filter('filter')(datas, {
            text : 'MARSALINER-FDR'
        })[0];
        var company3 = $filter('filter')(datas, {
            text : 'SSP-MALAYSIA'
        })[0];
        var company4 = $filter('filter')(datas, {
            text : 'MARSALINER-SIN'
        })[0];
        var company5 = $filter('filter')(datas, {
            text : 'MARSALINER-MALAYSIA'
        })[0];
        if (company1 != undefined) {
            $scope.companyList.push(company1);
        }
        if (company2 != undefined) {
            $scope.companyList.push(company2);
            ii = 1;
        }
        if (company3 != undefined) {
            $scope.companyList.push(company3);
        }
        if (company4 != undefined) {
            $scope.companyList.push(company4);
        }
        if (company5 != undefined) {
            $scope.companyList.push(company5);
        }
        
        if(ii == 0){
            var data1 = {
                    baseCompany: 0,
                    companyCode: null,
                    companyCodesMapped: null,
                    companyUserId: 0,
                    filename: null,
                    id: "C0001",
                    moduleCode: null,
                    text: "MARSALINER-FDR",
                    userId: null,
                    userName: null    
            }
            
            $scope.companyList.push(data1);
        }
        
        console.log("companyList");
        console.log($scope.companyList);
        var foundItemDest = $filter('filter')($scope.companyList, {
            baseCompany : 0
        })[0];
        $scope.agencyJob.companyCode='C0001';
		$scope.getVoyageDropdownvalue();
    }).error(function(datas) {
    });
   
};

$scope.getDropdownvalue();


$scope.getVoyageDropdownvalue = function() {
	$http.post('analytical/operatingExpenses/getDropDownList',$scope.agencyJob).success(function(data) {
    	$scope.vesselList = data.vesselList;
    	$scope.voyageList = data.voyageList;
    	$scope.serviceList=data.serviceList;
    	$scope.thirdVoyageList=data.thirdVoyageList;
    	$scope.accoundHeadList=data.accountHeadList;
	}).error(function(data) {
	});
   
};
	
	
    $scope.statusList1 = [
        {id: 'Rejected', text: 'Rejected'},
       {id: 'Pending', text: 'Pending'},
       {id: 'Approved', text: 'Approved'},
       {id: 'All', text: 'All'}
     ];
        
    $scope.jobTypeList = [{id : "PORT HUSBANDRY" , text : "PORT HUSBANDRY"},{id : "CARGO RELATED" , text : "CARGO RELATED"}];
    $scope.vendorTypeList = [{id : "In House" , text : "In House"},{id : "Third Party" , text : "Third Party"}];

	

$scope.searchList = function(){
	
        $scope.rowCollection = [];
     $http.get('app/agencyJob/getSearchList?voyage=' + $scope.agencyJob.voyage + '&jobType=' + $scope.agencyJob.jobType +'&status=' + $scope.agencyJob.status).success(function(data) {
            console.log(data);
            if (data.success == true) {
                //forloop
                for(var i =0;i<data.disbursementAccountingList.length;i++){
                    var dateSplitted = data.disbursementAccountingList[i].disdisbursemnetDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.disbursementAccountingList[i].disdisbursemnetDate1=ms;
                }
                   
                $scope.rowCollection = $scope.rowCollection.concat(data.disbursementAccountingList);

                if (data.userAgent == 'True') {

                    $scope.isAgent = false

                }

                angular.forEach($scope.rowCollection, function(row, index) {
                    if(row.invNo != null){
                        var inv = row.invNo;
                        var invStatus = inv.substring(1, 4);
                        var invStatusSin = inv.substring(3,6);
                        
                        if(invStatus=='PIA' || invStatusSin=='PIA'){
                            row.status = 'Approved'
                                
                        }else if(invStatus=='PDA' || invStatusSin=='PDA'){
                            row.status = 'Draft'
                        }
                    }else{
                        if (row.submit == 'Submitted') {
                            //  row.status = 'Approved'
                              row.status = 'Submitted'
                          } else if(row.submit == 'Pending'){
                              row.status = 'Pending'

                          }  
                    }
                    
                    
                    

                });

            }

                        }).error(function(data) {
                        });
}
	
    // Add
    $scope.add = function() {
        $state.go('app.operations.agency.agencyJobadd', {
            isedit : false
        });
    };

    $scope.edit = function(obj) {

        if (obj.submit == 'Submitted') {

            logger.logError("Can't be Edited. Already submitted");
        } else {

            $state.go('app.operations.agency.agencyJobEdit', {
                disbursementAcctCode : obj.disbursemnetCode,
                isedit : true
            });
        }

    };

    $scope.deleteRow = function(disbursemnetCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/agencyJob/delete';
            $http({
                method : 'post',
                url : myURL,
                data : disbursemnetCode,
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

    $scope.approve = function(disbursementAcctCode) {
        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.view', {
            disbursementAcctCode : disbursementAcctCode,
            isedit : true,
            operation : 'approve'
        });
    };
    $scope.addExpenseType = function() {
        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.ExpensesList');
    };
    $scope.getTranslationList = function() {
        
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        
        var url = 'app/agencyJob/list?limit=' + $scope.from + '&offset=' + $scope.to;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                //forloop
                for(var i =0;i<data.disbursementAccountingList.length;i++){
                    var dateSplitted = data.disbursementAccountingList[i].disdisbursemnetDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.disbursementAccountingList[i].disdisbursemnetDate1=ms;
                }
                   
                $scope.rowCollection = $scope.rowCollection.concat(data.disbursementAccountingList);

                if (data.userAgent == 'True') {

                    $scope.isAgent = false

                }

                angular.forEach($scope.rowCollection, function(row, index) {
                    if(row.invNo != null){
                        var inv = row.invNo;
                        var invStatus = inv.substring(1, 4);
                        var invStatusSin = inv.substring(3,6);
                        
                        if(invStatus=='PIA' || invStatusSin=='PIA'){
                            row.status = 'Approved'
                                
                        }else if(invStatus=='PDA' || invStatusSin=='PDA'){
                            row.status = 'Draft'
                        }
                    }else{
                        if (row.submit == 'Submitted') {
                            //  row.status = 'Approved'
                              row.status = 'Submitted'
                          } else if(row.submit == 'Pending'){
                              row.status = 'Pending'

                          }  
                    }
                    
                    
                    

                });

            }
        });
    };

    $scope.getTranslationList();
    $scope.viewAllocation = function(disbObj) {
        
        console.log("View Alloc ");
        console.log(disbObj);
        disbursementService.setObject(disbObj);
        $location.path('/controlscreen/provisionalAccountsAdd');
    };
    
    
    
    $scope.viewPin =function(piNo){
         
            if(piNo!=''){
                $window.open("/MARSALINER/#/invoice/purchaseinvoice/purchaseinvoicePendingView/"
                        + piNo);
            }
            else{
                location.reload();
            }

    };

    $scope.viewGI =function(invoiceNo){
        
        if(invoiceNo!=''){
            $window.open("/MARSALINER/#/invoice/miscellaneousinvoice/view/"
                    + invoiceNo);
        }
        else{
            location.reload();
        }

};
});

app.controller('agencyJobAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,
        utilsService, $filter, sharedProperties, $state,$timeout, $stateParams, validationService, toaster, $window,$controller,$injector) {   
    $scope.agencyJob = {
        disbursemnetCode : '',
        disdisbursemnetDate : '',
        companyCode : '',
        companyName : '',
        supplierName : '',
        supplierCode : '',
        vesselName : '',
        vesselCode : '',
        month : 0,
        year : 0,
        voyageNo : '',
        disbursementMode : 'F',
        portName : '',
        portCode : '',
        portSequence : 0,
        agentName : '',
        slotAccName : '',
        slotAccCode : 'BA1000',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currencyCode : '',
        currencyName : '',
        exchangeRate : 0.0,
        amountLocal : 0.0,
        amountUsd : 0.0,
        description : '',
        arrivalDate : '',
        sailedDate : '',
        grt : 0,
        nrt : 0,
        status : '',
        submit:'',
        createdBy : '',
        submittedBy : '',
        monthOfYear : '',
        containerList : [],
        credittables : [],
        operationtables : [],
        requestBy: '',
        
        delDtlIds : [],
        totalLocalAmount : 0.0,
        totalUsdAmount : 0.0,
        grandTotalLocalAmount : 0.0,
        grandTotalUsdAmount : 0.0,
        outBoundLaden : 0,
        outBoundEmpty : 0,
        inBoundLaden : 0,
        inBoundEmpty : 0,
        outBoundLaden40 : 0,
        outBoundEmpty40 : 0,
        inBoundLaden40 : 0,
        inBoundEmpty40 : 0,
        indiaPort : false,
        status :'',
        files : [],
        message : ''

    };
    $scope.serviceTaxPerc = 14.0;
    $scope.swachhBharatTaxPerc = 0.5;
    $scope.krishiKalyanTaxPerc = 0.5;
    $scope.iGSTPerc = 18.0;
    $scope.sGSTPerc = 9.0;
    $scope.cGSTPerc = 9.0;
    $scope.isEdit = $stateParams.isedit;
    $scope.isBoxCommision = false;
    $scope.tempDropDownObj = {};
    $scope.chareList = [];
    $scope.fromCurrency = 0;
    $scope.toCurrency = 0;
    $scope.editSupplierCode = "";
    $rootScope.view = false; 
    
    $rootScope.aaa = true;
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    // Vessel DA
    console.log('Prem '+$location.search().agent);
    $scope.agencyJob.supplierCode = $location.search().agent;
    $scope.agencyJob.companyCode = $location.search().companyCode;
    $scope.agencyJob.vesselCode = $location.search().vesselCode;
    $scope.agencyJob.voyageNo = $location.search().voyageNo;
   /* $scope.agencyJob.month = $location.search().month;
    $scope.agencyJob.year = $location.search().year;*/
    $scope.agencyJob.portCode = $location.search().port;
    
   $scope.customerhdrList = [];
   $scope.mloList = [];
    
    $http.get('app/generalinvoice/getCustomerList').success(function(data) {
        $scope.customerhdrList  =  data;
    });
    
    
    $scope.$watch('agencyJob.customerName', function(newValue, oldValue) {

        if (newValue != '' ) {
            $http.get('app/generalinvoice/getMloList?CustomerCode=' + $scope.agencyJob.customerName+'&pol='+ null).success(function(data) {
                $scope.mloList = data;

            });
        }
    });
    
    //etd value
    $scope.$watch('[agencyJob.voyageNo,agencyJob.portCode]', function(newValue) {
        
        $scope.sPort = $scope.agencyJob.portCode.split("-");
        $scope.seq = $scope.sPort[0];
        $scope.port = $scope.sPort[1];
        if (newValue != '' ) {
            $http.get('app/agencyJob/getEtaAndEtd?voyage=' + $scope.agencyJob.voyageNo +'&seq=' + $scope.seq  +'&port=' + $scope.port).success(function(data) {
                $scope.agencyJob.eta = data.etalist[0].eta;
                $scope.agencyJob.etd = data.etalist[0].etd;

            });
        }
    });
    
    //compare jobdate and ETD date
    $scope.$watch('[agencyJob.disdisbursemnetDate,agencyJob.etd]', function(newValue) {
        debugger;
      
        if (newValue != "") {
            
        }
    });
    
    $scope.yesButton = function(){
        
       $state.go('app.operations.agency.agencyJob');
           ngDialog.close();
      
    }
    
    $rootScope.closeUpload = function() {
        ngDialog.close();
    };
// Supplier List 
    
    $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
        $scope.vendorList = datas;
        }).error(function(datas) {
    });  
//.................    
    
    $scope.selectAll = function(selectall) {

        angular.forEach($scope.agencyJob.credittables, function(row, index) {

            row.select = selectall;

        });
    }

    $scope.selectAllOpr = function(selectallOpr) {

        angular.forEach($scope.agencyJob.operationtables, function(rowOpr, index) {

            rowOpr.select = selectallOpr;

        });
    }
    
    $scope.mda = function(supplierCode) { 

        $scope.supplierCode = supplierCode;
       
        ngDialog.open({
        template : 'fileGenModal',
        scope : $scope,
        controller : $controller('empAttendenceAddStatusCtrl', {
        $scope : $scope,
        $http : $http,
        ngDialog : ngDialog,
        logger : logger,
        $injector : $injector,
        sharedProperties : sharedProperties,
        toaster : toaster,
        $rootScope : $rootScope
        }),
        closeByEscape : false,
        })

        }
   /* $scope.mda = function(){
        $http.post('app/agencyJob/mda',$scope.agencyJob).success(function(datas) { 
            
        }
    }
      */  
    
    $scope.exportPortTariff = function() {
        var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + $scope.agencyJob.voyageNo +'&vessel=' + $scope.agencyJob.vesselCode +'&port=' + $scope.agencyJob.portCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                //$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                
               // $('#portexportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/PortTariffDetails.xls" download="PortTariffDetails.xls"></a>');
                $("#tbPortExcelExport").bind('click', function() {
                 });
                 $('#tbPortExcelExport').simulateClick('click');
                 
                 logger.logSuccess("Port Tariff Details Exported successfully!");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.thcCostDetails  = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon=Number(d.getMonth())+1;
        var day=d.getDate();
        var yr=d.getFullYear();
        var ms=d.getMilliseconds();
        
        $scope.filename="THCUQRCOST"+day+""+mon+""+yr+""+n+""+s+""+ms+".xls";
        
        $scope.filenames="THCUQRCOST"+day+""+mon+""+yr+""+n+""+s+""+ms;
        
        
        var url = 'app/thcatuqr/excelDA?voyage=' + $scope.agencyJob.voyageNo +'&vessel=' + $scope.agencyJob.vesselCode+'&filename='+ $scope.filenames+'&port='+ $scope.agencyJob.portCode ;
        $http.get(url).success(function(data) {
            
            $('#sexportXl').remove();
            $('.test').append('<div id="sexportXl"></div>');
          var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#sexportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');
    
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.chargesInfo = function(row) {

        ngDialog.close();
        ngDialog.open({
            template : 'chargesInfo',
            scope : $scope
        });
        $scope.getCharges(row);
    }; 
    $scope.THCList=[];
    $scope.Transhipment=[];
    $scope.total='';
    $scope.thcDialog = function(rowOpr,agencyJob) {
        var str =agencyJob.portCode;
        var s=str.substring(2); 
   /*if(s=='PSA'){ ngDialog.close();
        ngDialog.open({
            template : 'THC',
            scope : $scope
        });
        $scope.getTHC(rowOpr);
    }
   else {*/
        if(s=='CNTAO' || s=='CNTAO' || s=='CNSHA' || s=='CNNSA' || s=='CNNGB' || s=='CNDCB' || s=='CNXMN' || s=='CNSHK' || s=='THLCH'){ ngDialog.close();
        ngDialog.open({
            template : 'THCOtherTerminal',
            scope : $scope
        });
        $scope.getTHCother(rowOpr);
    }
   else {
       ngDialog.close();
   ngDialog.open({
       template : 'THCOther',
       scope : $scope
   });
   $scope.getTHCother(rowOpr);
   }
/*}*/
    };
    $scope.getTHCother= function(rowOpr){
        var Str=$scope.agencyJob.portCode;
        $scope.agencyJob.portCode=Str.substring(2);
    var url = 'app/thcatuqr/DA?voyage=' + $scope.agencyJob.voyageNo +'&vessel=' + $scope.agencyJob.vesselCode+'&port='+ $scope.agencyJob.portCode+'&portSeq='+ $scope.agencyJob.portSequence ;
    $http.get(url).success(function(data) {
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.total=data.total;
        
    });
    }
    $scope.getTHC= function(rowOpr){
        var Str=$scope.agencyJob.portCode;
        $scope.agencyJob.portCode=Str.substring(2);
    var url = 'app/thcatuqr/DA?voyage=' + $scope.agencyJob.voyageNo +'&vessel=' + $scope.agencyJob.vesselCode+'&port='+ $scope.agencyJob.portCode+'&portSeq='+ $scope.agencyJob.portSequence ;
    $http.get(url).success(function(data) {
            $scope.THCList =data.lThcAtUqrBean[0];

            $scope.Transhipment=data.lThcAtUqrBean[1];
            $scope.total=data.total;
        
    });
    }
$scope.openDialog= function (row){
    ngDialog.close();
    $scope.port =$scope.agencyJob.portCode;
$scope.expense=row.expense;
    ngDialog.open({
        template : 'porttariff123',
        controller : $controller('PortTariffDetailAddCtrl',{
            $scope : $scope,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope,
                port : $scope.port,
                $stateParams:$stateParams,
                expense:$scope.expense
                }),

        scope : $scope
    });

    //$scope.getCharges(row);
    }
    $scope.chargesList = [];
    $scope.getCharges = function(row) {
        $http.post('app/agencyJob/agencytariffList', $scope.agencyJob).success(function(data) {
            console.log(data);
            var portCode = $scope.agencyJob.portCode.split("-");
            var port = portCode[1];
            var str = port;
            var china = str.substring(0, 2);
            $scope.port = china;           
            $scope.chargesList = data.agencyExpList; 
            $scope.boxcommission =data.agencyExpList[0].boxcommission;
        });
    }
        
    $scope.closeDialog = function() {
        ngDialog.close();
    };
    
    $scope.chargesOprInfo = function(row,agencyJob) {
        $rootScope.estTotal = 0;
        ngDialog.close();
        
        if(row.expenseTypeOpr == 'EC009'){
            ngDialog.open({
                template : 'tsThc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC003' || row.expenseTypeOpr == 'EC018'){
            ngDialog.open({
                template : 'thcCost',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC014'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC013'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC012'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC015'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC008'){
             
            $scope.getSlotCostDtlOpr(row,agencyJob);
        }else if(row.expenseTypeOpr == 'EC017'){
            ngDialog.open({
                template : 'importLift',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,agencyJob); 
        }else{
        }
        
    };
    $scope.head='';
    $scope.chargesOprList = [];
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }   

    $scope.getChargesOpr = function(row,agencyJob) {
        $scope.details.voyageCode=agencyJob.voyageNo;
        $scope.details.portCode=agencyJob.portCode;
        if(row.expenseTypeOpr == 'EC003' || row.expenseTypeOpr == 'EC018'){
            
            $scope.details.accountHeadCode='20050004';
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
                 
                 var portCode = row.portCode.split("-");
                 var port = portCode[1];
                 var str = port;
                 $scope.port = str;
                 
                 $scope.chargesOprList = response;
                 $scope.total =response[0].total;    
                 $scope.head='STEVEDORING/HANDLING CHARGES/THC PAID - LOADING';
           });   
            
        }else if(row.expenseTypeOpr == 'EC009'){
            
            $scope.details.accountHeadCode='20050017';
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
                 
                console.log("TS THC Beak Up...............");
                console.log(response);
                $scope.chargesOprList = response; 
                $scope.head=  'THC EXPENSES - TRANSHIPMENT';
                
                for (var i = 0; i < $scope.chargesOprList.length; i++) {
                    $rootScope.estTotal += $scope.chargesOprList[i].totalAmount;
                }             
           });   
            
        }else if(row.expenseTypeOpr == 'EC014'){
            $scope.details.expenseTypeOpr = 'EC014';
            $http.post('app/agencyJob/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='AGENCY CRC';
     
           });   
            
        }else if(row.expenseTypeOpr == 'EC013'){
            $scope.details.expenseTypeOpr = 'EC013';
            $http.post('app/agencyJob/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='TALLY';

           });   
            
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $http.post('app/agencyJob/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head= 'Terminal Stevedore';
           });   
            
        }else if(row.expenseTypeOpr == 'EC015' || row.expenseTypeOpr == 'EC019'){
            $scope.details.expenseTypeOpr = 'EC015';
            $http.post('app/agencyJob/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='LASHING / UNLASHING';
     
           });   
            
        }else if(row.expenseTypeOpr == 'EC017'){
            $scope.details.expenseTypeOpr = 'EC017';
            $http.post('app/agencyJob/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='Import Empty Lift on Charge';
     
           });   
            
        }else{
            /*$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
               
                 $scope.chargesOprList = response;  
                 
                 
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
                 } 
             
                  
           }); */  
        }
            
        
       
    }
    
    $scope.estimates = {

            voyageId : '',
            portCode : '',
            pod :''
    }
$scope.getSlotCostDtlOpr=function(row,agencyJob){
        
        $scope.estimates.voyageId=agencyJob.voyageNo;
        $scope.estimates.portCode=agencyJob.portCode;
        $scope.estimates.pod=agencyJob.portCode;
 //       if(row.estAmount>0){
            $http.post('app/estimates/getSlotCostDtl1',$scope.estimates).success(function(data) {
                
                    $scope.slotCostDtlList = data.slotCostDtlList; 
                    $scope.slotCostDtlObj=data.slotCostDtl;
                    console.log("Estimate slot cost dtl");
                    console.log($scope.slotCostDtlList);
                    ngDialog.open({
                        template : 'slotCostDtl',
                        scope : $scope
                    });
            });
        /*}else{
            logger.logError("Slot cost not found!.");
        }*/
        
    }
    
    
    $scope.additionalCharge =  function(row,agencyJob) { 
        if(row.expenseTypeOpr == 'EC013' || row.expenseTypeOpr == 'EC015'){
            $scope.additionalChargeKRPUS(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.additionalChargeCHINA(row,agencyJob);
        }
    }
    
    $scope.additionalChargeKRPUS = function(row,agencyJob) { 
        $rootScope.estTotal = 0;
        ngDialog.open({
        template : 'views/finance/transaction/accountpayables/agencyJobBreakup.jsp',
        scope : $scope,
        controller : $controller('additionalChargeBreakupCtrl', {
        $scope : $scope,
        row : row,
        row1 : agencyJob,
        $http : $http,
        ngDialog : ngDialog,
        logger : logger,
        $injector : $injector,
        sharedProperties : sharedProperties,
        toaster : toaster,
        $rootScope : $rootScope
        }),
        closeByEscape : false,
        })

        }
    
    
    $scope.additionalChargeCHINA = function(row,agencyJob) { 
        $rootScope.estTotal = 0;
        ngDialog.open({
        template : 'views/finance/transaction/accountpayables/agencyJobBreakup1.jsp',
        scope : $scope,
        controller : $controller('additionalChargeBreakupCtrl1', {
        $scope : $scope,
        row : row,
        row1 : agencyJob,
        $http : $http,
        ngDialog : ngDialog,
        logger : logger,
        $injector : $injector,
        sharedProperties : sharedProperties,
        toaster : toaster,
        $rootScope : $rootScope
        }),
        closeByEscape : false,
        })

        }
    
    
    $scope.refershdata=function(){
        var url = 'app/agencyJob/refresh';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.getOtherCost();
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    /*$scope.additionalCharge = function(row,agencyJob) {
        $rootScope.estTotal = 0;
        ngDialog.close();
        
      if(row.expenseTypeOpr == 'EC013'){
            ngDialog.open({
                template : 'additionalChargeTally',
                scope : $scope
            }); 
            $scope.getAdditionalCharge(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC012'){
                ngDialog.open({
                    template : 'testaa',
                    scope : $scope
                }); 
             
            $scope.getAdditionalCharge(row,agencyJob); 
        }else if(row.expenseTypeOpr == 'EC015'){
            ngDialog.open({
                template : 'additionalChargeLashing',
                scope : $scope
            }); 
            $scope.getAdditionalCharge(row,agencyJob); 
        }else{
        }
        
        
    };*/
    
    
    /*$scope.getAdditionalCharge = function(row,agencyJob) {
        $scope.details.voyageCode=agencyJob.voyageNo;
        $scope.details.portCode=agencyJob.portCode;
         if(row.expenseTypeOpr == 'EC013'){
            $scope.details.expenseTypeOpr = 'EC013';
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }else if(row.expenseTypeOpr == 'EC015'){
            $scope.details.expenseTypeOpr = 'EC015';
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }else{
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
               
                 $scope.chargesOprList = response;  
                 
                 
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
                 } 
             
                  
           });   
        }
            
        
       
    }*/
   
    
    $scope.reset = function() {

        
                $scope.agencyJob.disbursemnetCode = '';
                $scope.agencyJob.disdisbursemnetDate = '';
                $scope.agencyJob.companyCode = '';
                $scope.agencyJob.companyName = '';
                $scope.agencyJob.supplierName = '';
                $scope.agencyJob.supplierCode = '';
                $scope.agencyJob.vesselName = '';
                $scope.agencyJob.vesselCode = '';
                $scope.agencyJob.month = 0;
                $scope.agencyJob.year = 0;
                $scope.agencyJob.voyageNo = '';
                $scope.agencyJob.disbursementMode = 'F';
                $scope.agencyJob.portName = '';
                $scope.agencyJob.portCode = '';
                $scope.agencyJob.portSequence = 0;
                $scope.agencyJob.agentName = '';
                $scope.agencyJob.slotAccName = '';
                $scope.agencyJob.slotAccCode = 'BA1000';
                $scope.agencyJob.partyInvoiceNo = '';
                $scope.agencyJob.partyInvoiceDate = '';
                $scope.agencyJob.purchaseNo = '';
                $scope.agencyJob.dueDate = '';
                $scope.agencyJob.currencyCode = '';
                $scope.agencyJob.currencyName = '';
                $scope.agencyJob.exchangeRate = 0.0;
                $scope.agencyJob.amountLocal = 0.0;
                $scope.agencyJob.amountUsd = 0.0;
                $scope.agencyJob.description = '';
                $scope.agencyJob.arrivalDate = '';
                $scope.agencyJob.sailedDate = '';
                $scope.agencyJob.grt =0;
                $scope.agencyJob.nrt = 0;
                $scope.agencyJob.status = '';
                $scope.agencyJob.submit='';
                $scope.agencyJob.createdBy = '';
                $scope.agencyJob.submittedBy = '';
                $scope.agencyJob.containerList = [];
                $scope.agencyJob.credittables = [];
                $scope.agencyJob.operationtables = [];

                $scope.agencyJob.delDtlIds= [];
                $scope.agencyJob.totalLocalAmount = 0.0;
                $scope.agencyJob.totalUsdAmount = 0.0;
                $scope.agencyJob.grandTotalLocalAmount= 0.0;
                $scope.agencyJob.grandTotalUsdAmount = 0.0;
                $scope.agencyJob.outBoundLaden = 0;
                $scope.agencyJob.outBoundEmpty = 0;
                $scope.agencyJob.inBoundLaden = 0;
                $scope.agencyJob.inBoundEmpty = 0;
                $scope.agencyJob.outBoundLaden40 = 0;
                $scope.agencyJob.outBoundEmpty40 = 0;
                $scope.agencyJob.inBoundLaden40 = 0;
                $scope.agencyJob.inBoundEmpty40 = 0;
                $scope.agencyJob.indiaPort = false;
                $scope.agencyJob.status ='';
                $scope.files = [];
                $scope.agencyJob.message = '';

    }

    
    
    
    $scope.selectone = function(obj) {
        var obj1 = $filter('filter')($scope.agencyJob.credittables, {
            select : true
        }, true);

        if (obj != undefined && obj1.length == $scope.agencyJob.credittables.length) {
            $scope.selectall = true;
        } else {
            $scope.selectall = false;
        }
        
        $scope.totalAmtCal(obj);

    }

    $scope.selectoneOpr = function(obj) {
        var obj1 = $filter('filter')($scope.agencyJob.operationtables, {
            select : true
        }, true);

        if (obj != undefined && obj1.length == $scope.agencyJob.operationtables.length) {
            $scope.selectall = true;
        } else {
            $scope.selectall = false;
        }
    }

    $rootScope.uploadFile = function(element) {
       // logger.logSuccess("your file size "+ (element.files[0].size)/1024 + "
        // KB");
        logger.logSuccess("your file size "+Math.round( (element.files[0].size)/1024) + " KB");
        $scope.excelfile = element.files[0];
    }

    $scope.files = [];
    $scope.agencyJob.files = [];
    $scope.downloadNewFile = function(id) {
        
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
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
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.agencyJob.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if ($scope.checkundefined($scope.agencyJob.files)) {
                $scope.agencyJob.files = [];
            }
            $scope.agencyJob.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                disbursementid : ''
            });

        }

    }
    
    $scope.deleteuploadfiles = function(disbursemnetCode,filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
       
        var myURL = 'app/agencyJob/deleteuploadfile';
        $http({
            url : myURL,
            data : disbursemnetCode,
            method : 'post',
          
        }).success(function(data) {
            if (data == true) {
                $scope.displayedCollection.splice(index, 1);
                logger.logSuccess("File Deleted Successfully");
            } else
                logger.logError("Cannot Delete DA File!");
        }).error(function(data) {
            logger.logSuccess("Cannot Delete DA File!");
        });
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.agencyJob.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.agencyJob.files = $scope.tempfilename;

    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',

    });

    $scope.monthList = [];
    
    var month = {};
    month.id = 1;
    month.text = 'January';
    $scope.monthList.push(month);

    month = {};
    month.id = 2;
    month.text = 'February';
    $scope.monthList.push(month);

    month = {};
    month.id = 3;
    month.text = 'March';
    $scope.monthList.push(month);

    month = {};
    month.id = 4;
    month.text = 'April';
    $scope.monthList.push(month);

    month = {};
    month.id = 5;
    month.text = 'May';
    $scope.monthList.push(month);

    month = {};
    month.id = 6;
    month.text = 'June';
    $scope.monthList.push(month);

    month = {};
    month.id = 7;
    month.text = 'July';
    $scope.monthList.push(month);

    month = {};
    month.id = 8;
    month.text = 'August';
    $scope.monthList.push(month);

    month = {};
    month.id = 9;
    month.text = 'September';
    $scope.monthList.push(month);

    month = {};
    month.id = 10;
    month.text = 'October';
    $scope.monthList.push(month);

    month = {};
    month.id = 11;
    month.text = 'November';
    $scope.monthList.push(month);

    month = {};
    month.id = 12;
    month.text = 'December';
    $scope.monthList.push(month);

   

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;

    $scope.agencyJob.disdisbursemnetDate = todayDate;
    
    
    $scope.yearList = [];
    for (var i = yyyy; i >= 2010; i--) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }
    
    
    $scope.autoEntryList=[
        
        { id: 'Y', text: 'Yes' },
        { id: 'N', text: 'No' }
      
  ]
    
    
    
    $scope.$watch('agencyJob.month', function(newValue, oldValue) {
        console.log(" disdisbursemnetDate-year watch");

        if (newValue != '' ) {
          
            if ($scope.agencyJob.year !=''  && $scope.agencyJob.supplierCode !='' && $scope.agencyJob.companyCode !='')
            { 
                var year = parseInt($scope.agencyJob.year);
                var agent = $scope.agencyJob.supplierCode;
                var month = parseInt(newValue);
                var companyCode = $scope.agencyJob.companyCode;
                
                $http.get('app/agencyJob/checkagentinMSA?agent=' + $scope.agencyJob.supplierCode + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                    if(datas.status==0)
                        {
                        
                        }
                    else
                        {
                $http.get('app/agencyJob/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +year + "&companyCode=" +companyCode).success(function(data){
                     console.log(data);
                    if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true) {
                        logger.logError("Cannot save DA for the Year "+year +" and month "+month+", since MSA is not submitted for previous month.");
                        $scope.agencyJob.month='';
                        $scope.agencyJob.year='';
                    }
                    else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
                        logger.logError("Cannot save DA for the Year "+year +" and month "+month+", since MSA is already submitted for the month.");
                        $scope.agencyJob.month='';
                        $scope.agencyJob.year='';
                    }
                    else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
                        logger.logError("Cannot save DA for the Year "+year +", since the selected year is older.");
                        $scope.agencyJob.month='';
                        $scope.agencyJob.year='';
                    }
                    else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001' &&  isNaN(month) != true)  {
                        logger.logError("Please submit previous month MSA to proceed.");
                        $scope.agencyJob.month='';
                        $scope.agencyJob.year='';
                    }
                }).error(function(data) {
                });
                        }
                }).error(function(data) {
                });  
         
            }
           
        }
    });
    
    $scope.$watch('agencyJob.year', function(newValue, oldValue) {
        console.log(" disdisbursemnetDate-year watch");

        if (newValue != '' ) {
            
            
            if ($scope.agencyJob.month !='' && $scope.agencyJob.supplierCode !='' && $scope.agencyJob.companyCode!='')
            { 
                var year = parseInt(newValue);
                var agent = $scope.agencyJob.supplierCode;
                var month = parseInt($scope.agencyJob.month);
                var companyCode = $scope.agencyJob.companyCode;
                $http.get('app/agencyJob/checkagentinMSA?agent=' + agent + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                if(datas.status==0)
                {
                
                }
            else
                {
                $http.get('app/agencyJob/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +newValue + "&companyCode=" +companyCode).success(function(data){
                     console.log(data);
                     if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001') {
                         logger.logError("Cannot save DA for the Year "+newValue +" and month "+month+", since MSA is not submitted for previous month.");
                         $scope.agencyJob.month='';
                         $scope.agencyJob.year='';
                     }
                     else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Cannot save DA for the Year "+newValue +" and month "+month+", since MSA is already submitted for the month.");
                         $scope.agencyJob.month='';
                         $scope.agencyJob.year='';
                     }
                     else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Cannot save DA for the Year "+newValue +", since the selected year is older.");
                         $scope.agencyJob.month='';
                         $scope.agencyJob.year='';
                     }
                     else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Please submit previous month MSA to proceed.");
                         $scope.agencyJob.month='';
                         $scope.agencyJob.year='';
                     }
                }).error(function(data) {
                });
                }
            }).error(function(data) {
            });
            }
           
        }
    });

    $scope.submit = function(agencyJobForm, agencyJob) {
        
        $('#savebt,#updatebt').attr('disabled', true);
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        /* $scope.agencyJob.partyInvoiceDate=$('#partyInvoiceDate').val(); */
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();
        $scope.agencyJob.status = 'Queued';
        $scope.agencyJobForm = agencyJobForm;
        var errorMsg = '';
        if ($scope.agencyJob.disdisbursemnetDate == null || $scope.agencyJob.disdisbursemnetDate == '') {
            errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
        }
        /*
         * if($scope.agencyJob.partyInvoiceDate==null ||
         * $scope.agencyJob.partyInvoiceDate==''){ errorMsg+="<b>Party
         * Invoice Date-</b> Field is required!<br>"; }
         */
        if (new validationService().checkFormValidity($scope.agencyJobForm) && errorMsg == '') {
            if ($stateParams.isedit != 'true') {
               /* if ($scope.files.length > 0) {*/

                    var isExgRateValid = $scope.validateExchangeRate($scope.agencyJob);

                    if (isExgRateValid) {
                        if ($stateParams.isedit != 'true') {
                            $scope.save();
                        }
                        if ($stateParams.isedit == 'true') {
                            $scope.update();
                        }
                    } else {
                        logger.logError($scope.logValidExgRateErrorMessage);
                    }

               /* } else {
                    logger.logError("Please Select the File and Click Plus Button");
                }*/
            } else {

                /*if ($scope.agencyJob.files.length > 0) {*/

                    var isExgRateValid = $scope.validateExchangeRate($scope.agencyJob);

                    if (isExgRateValid) {
                        if ($stateParams.isedit == 'false') {
                            $scope.save();
                        }
                        if ($stateParams.isedit == 'true') {
                            $scope.update();
                        }
                    } else {
                        logger.logError($scope.logValidExgRateErrorMessage);
                    }

               /* } else {
                    logger.logError("Please Select the File and Click Plus Button");
                }*/

            }
        } else {
            $('#savebt,#updatebt').attr('disabled', false);
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.agencyJobForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
        }

    };

    $scope.save = function() {
        
        if ($scope.agencyJob.disdisbursemnetDate != '' && $scope.agencyJob.etd != '') {
            var fromDateTime = $scope.agencyJob.disdisbursemnetDate;
            var toDateTime1 = $scope.agencyJob.etd;
            var toDateTime = toDateTime1.split(" ")
           var  fDarray = fromDateTime.split(" ");
           var fromDate = fDarray[0];
           var sec ="00:00:00";
           var startTime = sec;              
           var  tDarray = toDateTime;
           var toDate = tDarray[0];
           var endTime = tDarray[1];
           
           
           fromDate = fromDate.split("/");
           fromDate = fromDate[2]+"-"+ fromDate[1]+"-"+ fromDate[0];
           var fromDT = new Date(fromDate+" "+startTime);
           toDate = toDate.split("/");
            toDate = toDate[2]+"-"+ toDate[1]+"-"+ toDate[0];
            var toDT = new Date(toDate+" "+endTime);
            if(fromDT > toDT) {           
                ngDialog.open({
                    template : 'greatThenpop',
                    scope :$scope
                });
            }else{
                
                ngDialog.open({
                    template : 'lessThenPop',
                    scope :$scope
                });
            }
        }
        
    };

    
    $scope.normalSave = function() {
        
console.log("save");
        
        $scope.autoEntryCount = 0;
        $scope.autoEntryCountOpr = 0;
        $scope.creditCount = 0;
        $scope.oprCount = 0;
        
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.agencyJob.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();
        if ($scope.agencyJob.credittables.length > 0) {
            $scope.selectcount = 1;

        } else {
            $scope.selectcount = 0;

        }
        console.log($scope.agencyJob);

        if ($scope.isEdit != "true") {
        if ($scope.selectcount > 0) {

            var yyyy = $scope.agencyJob.month;
            var yyyy1 = $scope.agencyJob.year;
            
                   

              $http.post('app/agencyJob/save', $scope.agencyJob).success(function(result) {
                  console.log("result:::::::save:::::::::::");
                  console.log(result);
                  
                  if (result.success) {

                      if(result.success){
                          
                          logger.logSuccess("Saved Succesfully!");
                          ngDialog.close();
                          $location.path('/transaction/accountpayables/agencyJobt/list');
                              

                          
                      }else{
                         
                          logger.logError("File Not Saved!");
                          ngDialog.close();
                          $location.path('/transaction/accountpayables/agencyJobt/list');  
                             
                          
                      }
                  }
                  
                  
              }).error(function(result) {
                  console.log("data" + result);
              });
              }
      
      else {
                logger.logError("Please select atleast one row!");
                $('#savebt,#updatebt').attr('disabled', false);

            }
        }
    }
    
 
    
    
    $scope.update = function() {
        console.log("update");
        
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.agencyJob.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();
        $scope.agencyJob.delDtlIds = list;
        console.log($scope.agencyJob);
        console.log($scope.agencyJob.delDtlIds);

        if ($scope.isEdit == "true") {
            /*
             * var alertmsg =
             * $scope.checkValidation($scope.agencyJob);
             * if($scope.checkundefined(alertmsg)) {
             */
            
            $scope.agencyJob.disbursemnetCode = $stateParams.disbursementAcctCode;
            $scope.agencyJob.jobCode = $stateParams.disbursementAcctCode;
            
            $http.post('app/agencyJob/update', $scope.agencyJob).success(function(result) {
                console.log("result:::::::update::::::::::");
                console.log(result);
                if (result.success) {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/agencyJob/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    
                                    $http.get('app/agencyJob/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas){
                                        
                                        if(datas.status>0){
                                            
                                            logger.logSuccess("Updated Succesfully!");
                                            $location.path('/operations/agency/agencyJob');
                                            
                                        }else{
                                           
                                            logger.logError("File Not Saved!");                                       
                                            $location.path('/operations/agency/agencyJob');
                                        }
                                        
                                     })
                                    
                                
                                
                                }
                            });
                        });

                    }else{
                        
                        logger.logSuccess("Job Updated Succesfully!");
                        $location.path('/operations/agency/agencyJob');
                    }
                    /*logger.logSuccess("Updated Succesfully!");
                    $location.path('/transaction/accountpayables/agencyJobt/list');*/
                } else {
                    logger.logError("Can't Update");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            /*
             * } else { logger.logError(alertmsg); }
             */
        } else {

        }

    };

    $scope.submitFinal = function(agencyJobForm, agencyJob) {
        
        $('#final,#updatebt').attr('disabled', true);
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        /* $scope.agencyJob.partyInvoiceDate=$('#partyInvoiceDate').val(); */
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();
        $scope.agencyJobForm = agencyJobForm;
        $scope.agencyJob.status = 'Submitted';
        var errorMsg = '';
        if ($scope.agencyJob.disdisbursemnetDate == null || $scope.agencyJob.disdisbursemnetDate == '') {
            errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
        }
        /*
         * if($scope.agencyJob.partyInvoiceDate==null ||
         * $scope.agencyJob.partyInvoiceDate==''){ errorMsg+="<b>Party
         * Invoice Date-</b> Field is required!<br>"; }
         */
        if (new validationService().checkFormValidity($scope.agencyJobForm) && errorMsg == '') {
            if ($stateParams.isedit != 'true') {
               /* if ($scope.files.length > 0) {*/

                    var isExgRateValid = $scope.validateExchangeRate($scope.agencyJob);

                    if (isExgRateValid) {
                        if ($stateParams.isedit != 'true') {
                            $scope.save();
                        }
                        if ($stateParams.isedit == 'true') {
                            $scope.update();
                        }
                    } else {
                        logger.logError($scope.logValidExgRateErrorMessage);
                    }

               /* } else {
                    logger.logError("Please Select the File and Click Plus Button");
                }*/
            } else {

                /*if ($scope.agencyJob.files.length > 0) {*/

                    var isExgRateValid = $scope.validateExchangeRate($scope.agencyJob);

                    if (isExgRateValid) {
                        if ($stateParams.isedit == 'false') {
                            $scope.save();
                        }
                        if ($stateParams.isedit == 'true') {
                            $scope.update();
                        }
                    } else {
                        logger.logError($scope.logValidExgRateErrorMessage);
                    }

               /* } else {
                    logger.logError("Please Select the File and Click Plus Button");
                }*/

            }
        } else {
            $('#savebt,#updatebt').attr('disabled', false);
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.agencyJobForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
        }

    };

    $scope.finalSave = function() {
        console.log("save");
        

        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.agencyJob.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();

        console.log($scope.agencyJob);
        $scope.selectcount = 0;
        $scope.autoEntryCount = 0;
        $scope.autoEntryCountOpr = 0;
        $scope.creditCount = 0;
        $scope.oprCount = 0;
        if ($scope.agencyJob.credittables.length > 0) {
            $scope.selectcount = 0;

        } else {
            $scope.selectcount = 1;

        }
        console.log($scope.agencyJob);
        

        angular.forEach($scope.agencyJob.credittables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.creditCount++;
                if($scope.agencyJob.supplierCode == 'VGLO0006' || $scope.agencyJob.supplierCode == 'VGLO0004'){
                    if(value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined){
                        $scope.autoEntryCount++; 
                    }   
                }
                
            }

        });

        angular.forEach($scope.agencyJob.operationtables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.oprCount++;
                if($scope.agencyJob.supplierCode == 'VGLO0006' || $scope.agencyJob.supplierCode == 'VGLO0004'){
                    if(value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined){
                        $scope.autoEntryCountOpr++; 
                    }   
                }
            }

        });

        if ($scope.isEdit == "false") {
            if ($scope.selectcount > 0) {
                /*
                 * var alertmsg =
                 * $scope.checkValidation($scope.agencyJob);
                 * if($scope.checkundefined(alertmsg)) {
                 */
                if(($scope.creditCount>0 && $scope.autoEntryCount==0) || ($scope.oprCount>0 && $scope.autoEntryCountOpr==0)){
                    $scope.agencyJob.editFlag = false;
                    $http.post('app/agencyJob/finalSave', $scope.agencyJob).success(function(result) {
                        console.log("result:::::::save:::::::::::");
                        console.log(result);
                        if (result.disbursementAccountingList[0].message == '') {
                            if (result.disbursementAccountingList[0].disDupKey) {
                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/agencyJob/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(results) {
                                                
                                                $http.get('app/agencyJob/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas){
                                                    
                                                    if(datas.status>0){
                                                        
                                                        logger.logSuccess("Submitted Succesfully");
                                                   //     $location.path('/transaction/accountpayables/agencyJobt/list');
                                                        
                                                    }else{
                                                       
                                                        logger.logError("File Not Saved!");
                                                    //    $location.path('/transaction/accountpayables/agencyJobt/list');
                                                    }
                                                    
                                                 })
                                                
                                            
                                            }
                                        });
                                    });

                                }
                                
                             //   logger.logSuccess("Submitted Succesfully!");     
                                
                           
                                if ($scope.agencyJob.supplierCode == 'VGLO0006'||$scope.agencyJob.supplierCode == 'VGLO0004')
                                {
                                if(result.disbursementAccountingList[0].debitNoteNumber != null 
                                        && result.disbursementAccountingList[0].debitNoteNumber != undefined 
                                        && result.disbursementAccountingList[0].debitNoteNumber != ""){
                                    
                                    var url = 'app/purchaseCreditNote/print?creditCode=' + result.disbursementAccountingList[0].debitNoteNumber;
                                    var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                                    wnd.print();   
                                  
                                }
                                else{
                                    logger.logError("Purchase Credit Note not generated.. Due to Expense Total Amount 0 or ExpenseType not selected !");
                                }

                                }else {
                                    $location.path('/transaction/accountpayables/agencyJobt/list');
                                }
                                      
                                
                               

                                
                            } else {
                                logger.logError("Disbursement account has Already Exist!");
                                $('#savebt,#updatebt').attr('disabled', false);
                            }
                        } else {
                            logger.logError(result.disbursementAccountingList[0].message);
                            $('#savebt,#updatebt').attr('disabled', false);
                        }
                        /*
                         * if(result) { logger.logSuccess("Saved Succesfully!");
                         * $location.path('/transaction/accountpayables/agencyJobt/list'); }
                         * else { logger.logError("Disbursement account has Already
                         * Exist!"); }
                         */
                    }).error(function(result) {
                        console.log("data" + result);
                    });
                    /*
                     * } else { logger.logError(alertmsg); }
                     */   
                }else{
                    logger.logError("Please select Auto Entry..!"); 
                }
                
            } else {
                logger.logError("Please select atleast one row!");
                $('#savebt,#updatebt').attr('disabled', false);

            }
        } else {
        }

    };
//    
//    $scope.callDialog = function($scope, debitNoteNo, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope) {
//
//      ngDialog.open({
//      scope: $scope,
////      template : 'views/finance/controlscreen/claimapprovermapping/claimapprovermappingEdit',
//     
////      template: 'views/finance/transaction/accountpayables/DebitNoteEditfromDA',
//
//      template: 'debitNote',
//      controller: $controller('debitNoteViewCtrl', {
//          $scope: $scope,
//          debitNoteNo: debitNoteNo,
//          $http:$http,
//          ngDialog:ngDialog,
//          logger:logger,
//          $injector:$injector, 
//          sharedProperties:sharedProperties, 
//          toaster:toaster,
//          $rootScope:$rootScope,
//          validationService:validationService
//      }),
//      className: 'ngdialog-theme-plain',
//      showClose: false,
//      closeByDocument: false,
//      closeByEscape: false,
//      preCloseCallback : $scope.getList                       
//      
//      
//      });
//    }
    
    $scope.finalUpdate = function() {
        console.log("update");
        
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.agencyJob.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.agencyJob.dueDate = $('#dueDate').val();
        $scope.agencyJob.arrivalDate = $('#arrivalDate').val();
        $scope.agencyJob.sailedDate = $('#sailedDate').val();
        $scope.agencyJob.delDtlIds = list;
        console.log($scope.agencyJob);
        console.log($scope.agencyJob.delDtlIds);

        if ($scope.isEdit == "true") {
            /*
             * var alertmsg =
             * $scope.checkValidation($scope.agencyJob);
             * if($scope.checkundefined(alertmsg)) {
             */
            $scope.agencyJob.editFlag = true;
            $http.post('app/agencyJob/finalUpdate', $scope.agencyJob).success(function(result) {
                console.log("result:::::::update::::::::::");
                console.log(result);
                if (result) {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/agencyJob/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    
                                    $http.get('app/agencyJob/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas){
                                        
                                        if(datas.status>0){
                                            
                                            logger.logSuccess("Submitted Succesfully");
                                       //     $location.path('/transaction/accountpayables/agencyJobt/list');
                                            
                                        }else{
                                           
                                            logger.logError("File Not Saved!");
                                        //    $location.path('/transaction/accountpayables/agencyJobt/list');
                                        }
                                        
                                     })
                                    
                                
                                
                                }
                            });
                        });

                    }
            //        logger.logSuccess("Submitted Succesfully!");
//                    $location.path('/transaction/accountpayables/agencyJobt/list');
                    if ($scope.agencyJob.supplierCode == 'VGLO0006'||$scope.agencyJob.supplierCode == 'VGLO0004')
{
                    if(result.disbursementAccountingList[0].debitNoteNumber != null 
                            && result.disbursementAccountingList[0].debitNoteNumber != undefined 
                           && result.disbursementAccountingList[0].debitNoteNumber != ""){
                        
                        var url = 'app/debitnote/print?debitNoteNo=' + result.disbursementAccountingList[0].debitNoteNumber;
                        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                        wnd.print();   
//                        $scope.callDialog($scope, result.disbursementAccountingList[0].debitNoteNumber, $http, ngDialog, logger, $injector, sharedProperties,
//                                toaster, $rootScope);                               
                    }
                    else{
                        logger.logError("Debit Note not generated.. Cause  Expense Total Amount 0 or ExpenseType not selected !");

                    }
}else {
  $location.path('/transaction/accountpayables/agencyJobt/list');

}
                } else {
                    logger.logError("Can't Update");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            /*
             * } else { logger.logError(alertmsg); }
             */
        } else {

        }

    };

    
    
  /*  $scope.updateuploadfile = function() {
        console.log("updateuploadfile");
        
       
        if ($scope.isEdit == "false") {
            
          

           if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/agencyJob/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

    
    
    
    
    
    
    
    /*
     * $scope.checkValidation = function(agencyJob) { var alertmsg = "<ui><h4>Please
     * fill the required fields</h4>"; var msg = "";
     * angular.forEach(agencyJob.credittables, function(row, index) {
     * if (row.select == true) {
     * 
     * if ($scope.checkundefined(row.actualtcAmount) && row.actualtcAmount != 0) {
     * msg = msg + "<li> Row :" + (index + 1) + "# TC Amount :Field is
     * required.</li>"; }else if($scope.checkundefined(row.actualbcAmount) &&
     * row.actualbcAmount != 0){ msg = msg + "<li> Row :" + (index + 1) + "# BC
     * Amount :Field is required.</li>"; } } });
     * 
     * alertmsg = alertmsg + msg + "</ui>"; if ($scope.checkundefined(msg)) {
     * return ''; } else { return alertmsg; } }
     */
    
    // debit note number print ...........
  
    
    
    $scope.exportExcel = function() {
        
        $http.post('app/agencyJob/excelExport', $scope.agencyJob).success(function(data) {
            if (data.success == true) {
                $("#disAcctExport").bind('click', function() {
                });
                $('#disAcctExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    
    
    
    
    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(agencyJob) {
        
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(agencyJob.exchangeRate) < $scope.fromCurrency || parseFloat(agencyJob.exchangeRate) > $scope.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br><br>";
            agencyJob.exchangeRate = 0;
            isFlag = false;

        }
        var disDtlLength = agencyJob.credittables.length;
       /* if (disDtlLength > 0) {
            angular.forEach(agencyJob.credittables, function(row, index) {

                if (parseFloat(row.exchangeRate) < $scope.fromCurrency || parseFloat(row.exchangeRate) > $scope.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br>";

                        row.exchangeRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency;

                        row.exchangeRate = 0;
                    }
                }
            });
            loggerMsg = HdrLogErrMessage + DtlLogErrMessage;
            if (loggerMsg != "") {
                isFlag = false;
                $scope.logValidExgRateErrorMessage = loggerMsg;
            }
        }*/

        return isFlag;
    }

    $scope.arrEdit = false;
    $scope.editDisbursementAcct = function() {
        
        $scope.operation = $stateParams.operation;
        
        if($scope.operation == 'view'){
            $rootScope.view = true; 
         }else{
             $rootScope.view = false;  
         }

        if ($stateParams.disbursementAcctCode == undefined || $stateParams.disbursementAcctCode == null || $stateParams.disbursementAcctCode == "") {

            $stateParams.disbursementAcctCode = $location.search().disbursementAcctCode
        }

        if ($stateParams.isedit == undefined || $stateParams.isedit == null || $stateParams.isedit == "") {

            $stateParams.isedit = $location.search().isedit
        }
        if ($stateParams.isview == undefined || $stateParams.isview == null || $stateParams.isview == "") {
            
            $rootScope.view = false;
            $stateParams.isview = $location.search().isview
        }
        /*
         * if ($stateParams.isview == 'true') {
         * 
         * }else{
         */

        if ($stateParams.isedit == 'true') {

            $http.post('app/agencyJob/edit', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                

                $scope.editSupplierCode = data.supplierCode;
                $scope.editCurrencyCode = data.currencyCode;
                $scope.editExchangeRate = data.exchangeRate;
                $scope.agencyJob = data;
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
                $scope.editPort = data.portCode;
                $scope.agencyJob.operationtables = data.operationtables;
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
                $scope.enableTaxComponent();
                $scope.tempList = data.credittables;
                $scope.tempListOpr = data.operationtables;
                var DATemp = [];
                DATemp = $scope.agencyJob.credittables;
                for (var i = 0; i < DATemp.length; i++) {
                    $scope.agencyJob.credittables[i]['isDisabled'] = true;
                }
                angular.forEach($scope.agencyJob.credittables, function(row, index) {

                    for (var i = 0; i < $scope.agencyJob.credittables.length; i++) {
                        $scope.agencyJob.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.agencyJob.credittables[i].expense == $scope.tempList[j].expense && $scope.agencyJob.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    $scope.agencyJob.credittables[i].rowDisabled = true;
                                    $scope.agencyJob.credittables[i].remarks =$scope.agencyJob.credittables[i].remarks;
                                    console.log("coming status")
                               
                                }
                            }
                        }
                    }
                    $http.get('app/agencyJob/getdebitNoteNo?voyageNo=' + $scope.agencyJob.voyageNo 
                            + "&vessel=" + $scope.agencyJob.vesselCode+ "&port="+$scope.agencyJob.portCode 
                            + "&expense="+$scope.agencyJob.credittables[index].expense 
                            + "&DAnum="+$stateParams.disbursementAcctCode ).
                            success(function(data) {
//                    $scope.debitNoteNumber123 = data.debitNoteNumber;
                    $scope.agencyJob.credittables[index].debitNoteNumber = data.debitNoteNumber;

                    });  
                })
                
                
                angular.forEach($scope.agencyJob.operationtables, function(row, index) {

                        $http.get('app/agencyJob/getdebitNoteNo?voyageNo=' + $scope.agencyJob.voyageNo 
                                + "&vessel=" + $scope.agencyJob.vesselCode+ "&port="+$scope.agencyJob.portCode 
                                + "&expense="+$scope.agencyJob.operationtables[index].expenseOpr
                                + "&DAnum="+$stateParams.disbursementAcctCode ).
                                success(function(data) {
                        $scope.debitNoteNumber123 = data.debitNoteNumber;
                        $scope.agencyJob.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

                        }); 
                });   
                
                
                
            }).error(function(data) {
            });

        }
    }
    $scope.editDisbursementAcct();

   
  
    $scope.approveDisbursement = function() {
        
        if ($stateParams.isedit == 'true') {
            $http.post('app/agencyJob/approve', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("approve");

                if (data.success) {
                    logger.logSuccess("Approved Succesfully!");
                    $location.path('/transaction/accountpayables/agencyJobt/list');
                } else {
                    logger.logError("Unable to Approve");
                }
            }).error(function(data) {
            });
        }
    }

    $scope.getDropdownvalueHeader = function() {
        
        $http.get('app/agencyJob/getVessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;
        }).error(function(data) {
        });

        
        $http.get('app/agencyJob/supplier').success(function(data) {
            console.log("supplier");
            console.log(data);
            $scope.supplierList = data;

        }).error(function(data) {
        });

        $http.get('app/agencyJob/currency').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(data) {
        });

        $http.get('app/agencyJob/slotAccList').success(function(datas) {
            $scope.slotAccList = datas;
            // $scope.agencyJob.slotAccCode='BA1000';
        }).error(function(data) {
        });

        $http.get('app/agencyJob/subGroupAcctList').success(function(datas) {
            $scope.subGroupAcctLsit = datas;
            console.log("::::::::::::::subGroupAcctLsit::::::::::::::::::");
            console.log($scope.subGroupAcctLsit);
        }).error(function(data) {
        });
    };
    $scope.getDropdownvalueHeader();

    $scope.getVoyage = function(vesselId,company) {
        $scope.vesselId=vesselId;
         $scope.company=company;
        $http.get('app/agencyJob/getVoyage?vessel='+$scope.vesselId+"&company="+ $scope.company).success(function(data) {
            console.log("voyage");
            console.log(data);
            $scope.voyageList = data;
        }).error(function(data) {
        });

    };
    
 
    
    
    $scope.getVoyage1 = function(vesselId) {
        console.log("vessel code");
        console.log(vesselId);
    };

    $scope.$watch('agencyJob.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
                
              /*  if($scope.agencyJob.vesselCode != '' && $scope.agencyJob.vesselCode != null)
                    $scope.getVoyage($scope.agencyJob.vesselCode,$scope.agencyJob.companyCode);*/
                
            }).error(function(datas) {
            });
        }
    });
    
    
    $scope.$watch('agencyJob.vesselCode', function(newValue, oldValue) {
        // $scope.agencyJob.voyageNo = '';
        console.log("vessel code11");
        console.log($scope.agencyJob.vesselCode);
        $scope.voyageList = [];
        if (newValue != '') {
            if ($scope.tempDropDownObj.grt != undefined)
                $scope.agencyJob.grt = $scope.tempDropDownObj.grt;
            if ($scope.tempDropDownObj.nrt != undefined)
                $scope.agencyJob.nrt = $scope.tempDropDownObj.nrt;
            
            console.log($scope.agencyJob.companyCode);
            $scope.getVoyage($scope.agencyJob.vesselCode,$scope.agencyJob.companyCode);
        }
    });

    $scope.$watch('agencyJob.voyageNo', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
        
            $http.get('app/agencyJob/getSector?voyageNo=' +newValue).success(function(datas) {
                console.log("Sector");
               // alert("I m here ");
                console.log(datas);
                if(datas!=null && datas!=undefined)
                    $scope.agencyJob.sectorCode = datas[0].sector;
            }).error(function(data) {
            });
           // $scope.refreshCosting($scope.agencyJob.voyageNo, $scope.agencyJob.portCode, $scope.agencyJob.supplierCode);
            //$scope.checkvessel($scope.agencyJob.voyageNo);
            
            $scope.getPort(newValue, $scope.agencyJob.portCode, $scope.agencyJob.supplierCode);
        }
    });
    $scope.$watch('agencyJob.supplierCode', function(newValue, oldValue) {
        console.log("supplier watch");

        console.log($scope.tempDropDownObj);
        if (newValue != '') {
            
            if ($scope.editSupplierCode != newValue) {
                $scope.setCurrency($scope.tempDropDownObj);
                $scope.setCurrencyDtl();
            } else {
                if ($scope.tempDropDownObj.currencyCode != undefined) {
                    $scope.agencyJob.currencyCode = $scope.tempDropDownObj.currencyCode;
                }
                if ($scope.agencyJob.currencyCode != null && $scope.agencyJob.currencyCode != '') {

                    $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.agencyJob.currencyCode).success(function(data) {
                        if (data.success) {

                            $scope.fromCurrency = data.fromCurrency;
                            $scope.toCurrency = data.toCurrency;
                        }
                    }).error(function(data) {
                    });

                }
            }
          
            $scope.editSupplierCode = "";
        }
    });

    /*
     * $scope.$watch('agencyJob.currencyCode', function(newValue,
     * oldValue) {
     * 
     * $scope.agencyJob.exchangeRate=0; if(newValue != ''){
     * if($scope.tempDropDownObj.exchangeRate!=undefined){
     * $scope.agencyJob.exchangeRate =
     * $scope.tempDropDownObj.exchangeRate; } } });
     */

    /*
     * $scope.$watch('agencyJob.currencyCode', function(newValue,
     * oldValue) { if (newValue != '' && newValue != undefined) {
     * if($scope.editCurrencyCode!=newValue){
     * $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
     * $scope.agencyJob.exchangeRate=data;
     * if(!isNaN($scope.agencyJob.totalBCAmount)){
     * if(!isNaN($scope.agencyJob.exchangeRate)){
     * $scope.agencyJob.amountUsd=parseFloat($scope.agencyJob.totalBCAmount).toFixed(2);
     * $scope.agencyJob.amountLocal=(parseFloat($scope.agencyJob.totalBCAmount)*parseFloat($scope.agencyJob.exchangeRate)).toFixed(2); } }
     * $scope.setCurrencyDtl(); }).error(function(data) { }); }else{
     * $scope.agencyJob.exchangeRate=$scope.editExchangeRate;
     * $scope.setCurrencyDtl(); } } });
     */
    $scope.setCurrencyDtl = function() {
        // alert("Set curr dtl:
        // "+$scope.editCurrencyCode+"="+$scope.agencyJob.currencyCode);
        var i = 0;
        angular.forEach($scope.agencyJob.credittables, function(value, key) {
            if ($stateParams.isedit != 'true') {

                $scope.agencyJob.credittables[i].currency = $scope.agencyJob.currencyCode;
                $scope.agencyJob.credittables[i].exchangeRate = $scope.agencyJob.exchangeRate;
            } else {
                $scope.agencyJob.credittables[i].currency = $scope.agencyJob.currencyCode;
                $scope.agencyJob.credittables[i].exchangeRate = $scope.agencyJob.exchangeRate;
                $scope.amountCalculationexchange($scope.agencyJob.exchangeRate, i, $scope.agencyJob.credittables[i]);
            }
            i++;
        });
    }
    $scope.refreshCosting = function(voyageNo, portCode, supplierCode) {
        var msg = false;
        var url = 'app/agencyJob/refreshtraiff?voyage=' + $scope.agencyJob.voyageNo;
        $http.get(url).success(function(datass) {
            $scope.getPort(voyageNo, portCode, supplierCode);
        }).error(function(data) {
            $scope.getPort(voyageNo, portCode, supplierCode);
            // logger.logError("Please try again later.");
        });
        return msg;
    }
    $scope.voyagecount = "false";
    $scope.checkvoyage = function(voyageNo, portCode, supplierCode) {
        $http.get('app/agencyJob/getvoyagecount?voyageNo=' + voyageNo + "&portCode=" + portCode).success(function(data) {
            console.log('port');
            console.log(data);
            $scope.voyagecount = data.status;

        }).error(function(data) {
        });

    };

    var portRef = false;
    
    $scope.refreshPortCost = function() {
        
        if( $scope.agencyJob.voyageNo != '' &&  $scope.agencyJob.voyageNo != undefined &&  $scope.agencyJob.voyageNo != null){
            
            $http.get('app/agencyJob/getVesselOperator?voyageNo=' + $scope.agencyJob.voyageNo).success(function(datas) {
                console.log(datas);
                if (datas.status == "false") {
                    $http.get('app/portTariffDetails/chargesData?voyage=' + $scope.agencyJob.voyageNo + "&vessel=" + $scope.agencyJob.vesselCode).success(function(data) {

                        console.log("Charge Detailes.................................");
                        console.log(data);
                        $scope.portstatus = false;

                        $scope.chareList = data.lPortTariffBean;
                        portRef =true;
                        
                        if ($scope.isEdit == "true") {
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
                        }
                    });
                } else {
                    $http.get('app/portTariffDetails/chargesData?voyage=' + $scope.agencyJob.voyageNo + "&vessel=" + $scope.agencyJob.vesselCode).success(function(data) {

                        console.log("Charge Detailes.................................");
                        console.log(data);

                        $scope.chareList = data.lPortTariffBean
                        $scope.portstatus = true;
                        portRef =true;
                        
                        if ($scope.isEdit == "true") {
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
                        }

                    });
                }
            }).error(function(data) {

            });
        }else{
            logger.logError("Please select the voyage and refresh");
        }
    }
    
    $scope.portstatus = false;
    $scope.checkvessel = function(voyageNo, port) {
        $http.get('app/agencyJob/getVesselOperator?voyageNo=' + $scope.agencyJob.voyageNo).success(function(datas) {
            console.log(datas);
            if (datas.status == "false") {
                $http.get('app/portTariffDetails/portTariffRefreshDA?voyage=' + $scope.agencyJob.voyageNo + "&vessel=" + $scope.agencyJob.vesselCode+ "&portCode=" + port).success(function(data) {

                    console.log("Charge Detailes.................................");
                    console.log(data);
                    $scope.portstatus = false;
                    $scope.chareList = data.lPortTariffBean
                    
                    if($stateParams.operation != undefined){
                        if ($stateParams.operation == 'view') {
                            $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                        }else{
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
        
                        }
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                    $scope.checkvoyage($scope.agencyJob.voyageNo, $scope.agencyJob.portCode);
                    $scope.enableTaxComponent();
                    
                });
            } else {

                    console.log("Non MARSALINER Voyage.................................");
                    $scope.portstatus = true;
                    
                    if($stateParams.operation != undefined){
                        if ($stateParams.operation == 'view') {
                            $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                        }else{
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
        
                        }
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                    $scope.checkvoyage($scope.agencyJob.voyageNo, $scope.agencyJob.portCode);
                    $scope.enableTaxComponent();

            }
        }).error(function(data) {

        });
    }

    $scope.getPort = function(voyageNo, portCode, supplierCode) {
        $http.get('app/agencyJob/port?voyageNo=' + voyageNo + "&supplierCode=" + supplierCode).success(function(data) {
            console.log('port');
            console.log(data);
            $scope.portList = data;
            $scope.agencyJob.portCode = portCode;

        }).error(function(data) {
        });

    };

    $scope.isExpSel = true;
    $scope.$watch('agencyJob.companyCode', function(newValue, oldValue) {
        
        if (newValue != '') {

            if ($scope.isEdit == "false") {

                $scope.isExpSel = false;
                $scope.isExpText = true

            }
            $scope.agencyJob.portCode = '';

        }
    });

    $scope.$watch('agencyJob.portCode', function(newValue, oldValue) {
        if (newValue != '') {
            
            if ($scope.agencyJob.companyCode != "") {
                
                if(portRef == true){
                    if($stateParams.operation != undefined){
                        if ($stateParams.operation == 'view') {
                            $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                        }else{
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
                        }
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                    $scope.checkvoyage($scope.agencyJob.voyageNo, $scope.agencyJob.portCode);
                    $scope.enableTaxComponent();
                }else{
                    
                    $scope.checkvessel($scope.agencyJob.voyageNo, $scope.agencyJob.portCode);
                }

            } else {
                logger.logError("Please select Company");

            }
            $scope.gststatus = false;
            var portCode = newValue.split("-");
            var port = portCode[1];
            if (port == "PICT" || port == "QICT") {
                $scope.gststatus = true;
            }
        }
    });
    
    
    $scope.exportContainer = function(portObj) {
        
        $scope.agencyJob.status = portObj;
        $http.post('app/agencyJob/exportContainerDetails', $scope.agencyJob).success(function(data) {
            if (data.success == true) {

                $('#sexportXX').remove();
                $('.test1').append('<div id="sexportXX"></div>');
              var file='<a id="daloading" stype="display:none" href="filePath/DA Loading Details.xlsx" download="DA Loading Details.xlsx"></a>'
                    
               $('#sexportXX').append(file);
               $("#daloading").bind('click', function() {
               });
               $('#daloading').simulateClick('click');
                       
                       
               logger.logSuccess("Exported successfully!");
               
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        
       /* console.log(portObj);
        // $scope.chareList=[];
        if (portObj.portSequence != undefined) {
            $scope.agencyJob.portCode = portObj.id;
        }
        if (portObj.id != undefined) {
            $scope.agencyJob.portSequence = portObj.portSequence;
        }
        var portcode = $scope.agencyJob.portCode;
        // /////

        var voyageNo = $scope.agencyJob.voyageNo.split("-");
        var vessel = voyageNo[0]

        var portCode = $scope.agencyJob.portCode.split("-");
        var port = portCode[1];
        var portSequ = portCode[0];
        if (portcode != null && portcode != undefined) {
            if (portcode.indexOf("-") != -1) {
                var portArr = portcode.split("-");
                $scope.agencyJob.portCode = portArr[1];
            }
            // ////

            
             * $scope.$watch('agencyJob.voyageNo', function(newValue,
             * oldValue) { if (newValue != '' && newValue != undefined) {
             * 
             * $scope.companyCurrency=datas.CurrencyCode;
             * }).error(function(datas) { }); } });
             

        }
        $http.post('app/agencyJob/exportContainerDetails', $scope.agencyJob).success(function(data) {
            console.log("container QTY list");
            console.log(data);
            $scope.agencyJob.containerList = data.disbursementAcctBean.containerList;
            $scope.agencyJob.arrivalDate = data.disbursementAcctBean.arrivalDate;
            $scope.agencyJob.sailedDate = data.disbursementAcctBean.sailedDate;
            $scope.agencyJob.indiaPort = data.disbursementAcctBean.indiaPort;
            $scope.agencyTariffList = data.agencyTariffList;
            console.log("Agency tariff list");
            console.log($scope.agencyTariffList);
            $scope.tempList = data.disbursementAcctBean1.credittables;

            // ///

            
             * if ($stateParams.isedit == 'true') {
             
           // alert($stateParams.isedit);
            if ($stateParams.isedit != 'true') {
            //$http.get('app/agencyJob/exRateWithSailing?currencyCode=' + $scope.agencyJob.currencyCode+"&sailedDate="+$scope.agencyJob.sailedDate).success(function(data) {
                $scope.agencyJob.exchangeRate=  data.exchangeRate;
                $scope.setCurrencyDtl();
            }).error(function(data) {
            });
            }
            $scope.agencyJob.credittables = [];
            var exRate = 0;
            if ($scope.agencyJob.exchangeRate == '') {
                exRate = 0;
            } else {
                exRate = $scope.agencyJob.exchangeRate;
            }

            for ( var key in $scope.agencyTariffList) {

                $scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));

            }

            angular.forEach($scope.chareList, function(row, index) {

                if (port == row.portCode && portSequ == row.portseq) {
                    $scope.agencyJob.gstlocal = row.gst;
                    $scope.agencyJob.gst = row.gstlocal * exRate;
                    $scope.calList = row.calcTariff;

                    angular.forEach($scope.calList, function(value, index) {

                        if (value.chargeUsd != null) {
                            if ($scope.portstatus == true) {
                                if (value.chargeType == 'AUDIT FEE') {
                                    if(value.currency == 'USD'){
                                        
                                        $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));

                                        
                                    }else{
                                        
                                        $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
                                        
                                    }

                                }
                            } else {
                               
                                if(value.currency == 'USD'){
                                    
                                    $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));

                                    
                                }else{
                                    
                                    $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
                                    
                                }
                            }
                        }
                    });

                }

            });
                angular.forEach($scope.agencyJob.credittables, function(row, index) {
                    ;

                    for (var i = 0; i < $scope.agencyJob.credittables.length; i++) {
                        $scope.agencyJob.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.agencyJob.credittables[i].expense == $scope.tempList[j].expense && $scope.agencyJob.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    $scope.agencyJob.credittables[i].rowDisabled = true;
                                    console.log("coming status")
                                    $scope.agencyJob.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
                                    $scope.agencyJob.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
                                    $scope.agencyJob.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                    $scope.agencyJob.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                    $scope.agencyJob.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                    $scope.agencyJob.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                    $scope.agencyJob.credittables[i].remarks = $scope.tempList[j].remarks;

                                }

                            }
                        }
                    }
                    if (row.rowDisabled == false && row.expenseType == 'EC001') {
                        row.actualtcAmount = 0.0;
                        row.actualbcAmount = 0.0;
                    }
                });
            
            if ($stateParams.isedit == 'false') {
                angular.forEach($scope.agencyJob.credittables, function(row, index) {

                    if (row.expenseType == 'EC001' || row.select == false) {

                        row.actualtcAmount = 0.0;
                        row.actualbcAmount = 0.0;
                    }
                });
            }

            // D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
            var inCont = $scope.agencyJob.containerList[1];
            var outCont = $scope.agencyJob.containerList[0];
            $scope.agencyJob.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
            $scope.agencyJob.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
            $scope.agencyJob.inBoundEmpty = parseInt(inCont.m20);
            $scope.agencyJob.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
            $scope.agencyJob.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
            $scope.agencyJob.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
            $scope.agencyJob.outBoundEmpty = parseInt(outCont.m20);
            $scope.agencyJob.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

            $scope.calculateTotalAmount($scope.agencyJob.credittables);
            $scope.calculateAmtBCtoTCAll();
            
             * } else { $scope.calculateAmtBCtoTCAll(); }
             
        }).error(function(data) {
        });*/
      //  $scope.agencyJob.portCode = portcode;
        
    };
    
    if($stateParams.isedit == 'true'){
        
        $scope.getDisbursementAcctContainerListview = function(portObj) {
            console.log(portObj);
            // $scope.chareList=[];
            if (portObj.portSequence != undefined) {
                $scope.agencyJob.portCode = portObj.id;
            }
            if (portObj.id != undefined) {
                $scope.agencyJob.portSequence = portObj.portSequence;
            }
            var portcode = $scope.agencyJob.portCode;
            // /////

            var voyageNo = $scope.agencyJob.voyageNo.split("-");
            var vessel = voyageNo[0]

            var portCode = $scope.agencyJob.portCode.split("-");
            var port = portCode[1];
            var portSequ = portCode[0];
            if (portcode != null && portcode != undefined) {
                if (portcode.indexOf("-") != -1) {
                    var portArr = portcode.split("-");
                    $scope.agencyJob.portCode = portArr[1];
                }
                // ////

                /*
                 * $scope.$watch('agencyJob.voyageNo', function(newValue,
                 * oldValue) { if (newValue != '' && newValue != undefined) {
                 * 
                 * $scope.companyCurrency=datas.CurrencyCode;
                 * }).error(function(datas) { }); } });
                 */

            }
            $http.post('app/agencyJob/containerQtyList', $scope.agencyJob).success(function(data) {
                console.log("container QTY list");
                console.log(data);
                $scope.agencyJob.containerList = data.disbursementAcctBean.containerList;
                $scope.agencyJob.arrivalDate = data.disbursementAcctBean.arrivalDate;
                $scope.agencyJob.sailedDate = data.disbursementAcctBean.sailedDate;
                $scope.agencyJob.indiaPort = data.disbursementAcctBean.indiaPort;
                $scope.agencyTariffList = data.agencyTariffList;
                console.log("Agency tariff list");
                console.log($scope.agencyTariffList);
                $scope.tempList = data.disbursementAcctBean1.credittables;
                $scope.tempOprList = data.disbursementAcctBean1.operationtables;
                
                
                
                angular.forEach($scope.agencyJob.credittables, function(row, index) {
                    

                    for (var i = 0; i < $scope.agencyJob.credittables.length; i++) {
                        $scope.agencyJob.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.agencyJob.credittables[i].expense == $scope.tempList[j].expense && $scope.agencyJob.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    /*$scope.agencyJob.credittables[i].rowDisabled = true;
                                    console.log("coming status")
                                    $scope.agencyJob.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
                                    $scope.agencyJob.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
                                    $scope.agencyJob.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                    $scope.agencyJob.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                    $scope.agencyJob.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                    $scope.agencyJob.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                    $scope.agencyJob.credittables[i].remarks = $scope.tempList[j].remarks;*/
                                    $scope.agencyJob.credittables[i].daCode = $scope.tempList[j].daCode;

                                }

                            }
                        }
                    }
                    
                });
                
                
                for (var i = 0; i < $scope.agencyJob.operationtables.length; i++) {
                    $scope.agencyJob.operationtables[i].rowoprDisabled = false;
                    if ($scope.tempOprList != null && $scope.tempOprList != 0) {
                        for (var j = 0; j < $scope.tempOprList.length; j++) {

                            if ($scope.agencyJob.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.agencyJob.operationtables[i].expenseTypeOpr== $scope.tempOprList[j].expenseTypeOpr) {
                                /*$scope.agencyJob.operationtables[i].rowoprDisabled = true;
                                $scope.agencyJob.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
                                $scope.agencyJob.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
                                $scope.agencyJob.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
                                $scope.agencyJob.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
                                $scope.agencyJob.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
                                $scope.agencyJob.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
                                $scope.agencyJob.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;*/
                                $scope.agencyJob.operationtables[i].daCodeOpr = $scope.tempOprList[j].daCodeOpr;
                                

                            }
//                            else{
//                                $scope.agencyJob.operationtables[i].actualtcAmountOpr = '';
//                                $scope.agencyJob.operationtables[i].actualbcAmountOpr = '';
//                            }

                        }
                    }
//                    else{
//                        $scope.agencyJob.operationtables[i].actualtcAmountOpr = '';
//                        $scope.agencyJob.operationtables[i].actualbcAmountOpr = '';
//                    }
                }

                // ///

                /*
                 * if ($stateParams.isedit == 'true') {
                 */
                /*
                 * $scope.agencyJob.credittables = []; var exRate = 0; if
                 * ($scope.agencyJob.exchangeRate == '') { exRate = 0; }
                 * else { exRate = $scope.agencyJob.exchangeRate; }
                 * 
                 * for ( var key in $scope.agencyTariffList) {
                 * 
                 * $scope.addagencyTariffRow('EC005', key,
                 * $scope.agencyTariffList[key], exRate,
                 * ($scope.agencyTariffList[key] * exRate).toFixed(2));
                 *  }
                 * 
                 * angular.forEach($scope.chareList, function(row, index) {
                 * 
                 * if (port == row.portCode && portSequ == row.portseq) {
                 * $scope.agencyJob.gstlocal = row.gst;
                 * $scope.agencyJob.gst = row.gstlocal * exRate;
                 * $scope.calList = row.calcTariff;
                 * 
                 * angular.forEach($scope.calList, function(value, index) {
                 * 
                 * if (value.chargeUsd != null) { if ($scope.portstatus == true) {
                 * if (value.chargeType == 'AUDIT FEE') {
                 * $scope.addagencyTariffRow('EC001', value.chargeType,
                 * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
                 *  } } else { //
                 * $scope.addagencyTariffRow('EC001',key,key,exRate,(key*exRate).toFixed(2));
                 * $scope.addagencyTariffRow('EC001', value.chargeType,
                 * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2)); } }
                 * });
                 *  }
                 * 
                 * });
                 */
                    /*
                     * angular.forEach($scope.agencyJob.credittables,
                     * function(row, index) {
                     * 
                     * for (var i = 0; i <
                     * $scope.agencyJob.credittables.length; i++) {
                     * $scope.agencyJob.credittables[i].rowDisabled =
                     * false; if ($scope.tempList != null && $scope.tempList != 0) {
                     * for (var j = 0; j < $scope.tempList.length; j++) {
                     * 
                     * if ($scope.agencyJob.credittables[i].expense ==
                     * $scope.tempList[j].expense &&
                     * $scope.agencyJob.credittables[i].expenseType ==
                     * $scope.tempList[j].expenseType) {
                     * $scope.agencyJob.credittables[i].rowDisabled =
                     * true; console.log("coming status")
                     * $scope.agencyJob.credittables[i].actualtcAmount =
                     * $scope.tempList[j].actualtcAmount;
                     * $scope.agencyJob.credittables[i].actualbcAmount =
                     * $scope.tempList[j].actualbcAmount;
                     * $scope.agencyJob.credittables[i].tcTax =
                     * $scope.tempList[j].tcTax;
                     * $scope.agencyJob.credittables[i].bcTax =
                     * $scope.tempList[j].bcTax;
                     * $scope.agencyJob.credittables[i].dtlSeqId =
                     * $scope.tempList[j].dtlSeqId;
                     * $scope.agencyJob.credittables[i].exchangeRate =
                     * $scope.tempList[j].exchangeRate;
                     *  }
                     *  } } } if (row.rowDisabled == false && row.expenseType ==
                     * 'EC001') { row.actualtcAmount = 0.0; row.actualbcAmount =
                     * 0.0; } });
                     */
                
                if ($stateParams.isedit == 'false') {
                    angular.forEach($scope.agencyJob.credittables, function(row, index) {

                        if(row.expenseType != 'EC005' ){
                            if (row.expenseType == 'EC001' || row.select == false) {
        
                                row.actualtcAmount = 0.0;
                                row.actualbcAmount = 0.0;
                            }
                        }
                    });
                }

                // D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
                var inCont = $scope.agencyJob.containerList[1];
                var outCont = $scope.agencyJob.containerList[0];
                $scope.agencyJob.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
                $scope.agencyJob.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
                $scope.agencyJob.inBoundEmpty = parseInt(inCont.m20);
                $scope.agencyJob.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
                $scope.agencyJob.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
                $scope.agencyJob.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
                $scope.agencyJob.outBoundEmpty = parseInt(outCont.m20);
                $scope.agencyJob.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

                $scope.calculateTotalAmount($scope.agencyJob.credittables);
                $scope.calculateAmtBCtoTCAll();
                /*
                 * } else { $scope.calculateAmtBCtoTCAll(); }
                 */
            }).error(function(data) {
            });
            $scope.agencyJob.portCode = portcode;
        };
    }
    
    
    
    

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.agencyJob.exchangeRate != undefined && $scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agencyJob.exchangeRate));
                $scope.agencyJob.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculategst();
            } else {
                $scope.agentCorrection.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agencyJob.exchangeRate));
                $scope.agencyJob.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculategst();

            }
        } else {
            $scope.agencyJob.gstlocalActual = '';
        }

    }

    $scope.bcToTcHdrAmtCalculation = function(bcAmount) {

        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.agencyJob.tcAmount != undefined && $scope.agencyJob.tcAmount != 0 && $scope.agencyJob.tcAmount != "") {
                var tcAmount = Number((parseFloat($scope.agencyJob.tcAmount) / parseFloat(bcAmount)));
                $scope.agencyJob.exchangeRate = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                // $scope.totalCalculation();
            } else if ($scope.agencyJob.exchangeRate != undefined && $scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.agencyJob.exchangeRate));
                $scope.agencyJob.gstActual = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                $scope.calculategst();

                // $scope.totalCalculation();
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.agencyJob.exchangeRate));
                $scope.agencyJob.gstActual = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
                $scope.calculategst();

                // $scope.totalCalculation();
            }
        }
    }

    $scope.calculateAmtBCtoTCAll = function() {
        
        angular.forEach($scope.agencyJob.credittables, function(row, index) {
            if (row.bcAmount != "") {
                if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                    console.log("test");
                    if (row.isDiabled) {
                        row.tcAmount = (row.exchangeRate * parseFloat(row.bcAmount)).toFixed(2);
                        $scope.calTaxAmount(row);
                    }
                    // row.tcAmount =
                    // (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
                    // $scope.calTaxAmount(row);
                    $scope.calculateTotalAmount($scope.agencyJob.credittables);
                } else {
                    // row.bcAmount =0;
                    row.tcAmount = 0;
                    $scope.calTaxAmount(row);
                    $scope.calculateTotalAmount($scope.agencyJob.credittables);
                }

            } else {
                row.tcAmount = 0;
                row.bcAmount = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            }
        });
        $scope.calculateTotalAmount($scope.agencyJob.credittables);
    }

    $scope.calculateAmtBCtoTCAllOpr = function() {
        
        angular.forEach($scope.agencyJob.operationtables, function(rowOpr, index) {
            if (rowOpr.bcAmountOpr != "") {
                if ($scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "" && !isNaN($scope.agencyJob.exchangeRate)) {
                    console.log("test");
                    if (rowOpr.isDiabled) {
                        rowOpr.tcAmountOpr = (rowOpr.exchangeRateOpr * parseFloat(rowOpr.bcAmountOpr)).toFixed(2);
                        $scope.calTaxAmountOpr(rowOpr);
                    }
                    // row.tcAmount =
                    // (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
                    // $scope.calTaxAmount(row);
                    $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
                } else {
                    // row.bcAmount =0;
                    rowOpr.tcAmountOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
                }

            } else {
                rowOpr.tcAmountOpr = 0;
                rowOpr.bcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
            }
        });
        $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
    }

    /*
     * var d=new Date(); var year=d.getFullYear(); var month=d.getMonth()+1; if
     * (month<10){ month="0" + month; }; var day=d.getDate(); if(day<10){
     * day="0" + day; }
     */
    // $scope.agencyJob.disdisbursemnetDate = day + "/" + month + "/"
    // + year;
    $scope.isGST = false;
    $scope.enableTaxComponent = function() {
        // $scope.agencyJob.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        if ($scope.agencyJob.disdisbursemnetDate != undefined && $scope.agencyJob.disdisbursemnetDate.length == 10) {
            var disbursement = $scope.agencyJob.disdisbursemnetDate.split('/');
            var dDateObj = new Date(disbursement[2], disbursement[1] - 1, disbursement[0]);
            var serviceTaxLastDate = new Date(2016, 5, 30);
            if (serviceTaxLastDate < dDateObj) {
                $scope.isGST = true;
            } else {
                $scope.isGST = false;
            }
        }
    };
    $scope.calTaxAmount = function(row) {
        
        if ($scope.isGST == true) {
            if (row.isInterState == true) {
                $scope.calInterStateGSTAmount(row);
            } else {
                $scope.calIntraStateGSTAmount(row);
            }
        } else {
            $scope.calServiceTaxAmount(row);
        }
    }

    $scope.calServiceTaxAmount = function(row) {
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
                    row.serviceTax = ((row.actualtcAmount * $scope.serviceTaxPerc) / 100).toFixed(2);
                    row.swachhBharatTax = ((row.actualtcAmount * $scope.swachhBharatTaxPerc) / 100).toFixed(2);
                    row.krishiKalyanTax = ((row.actualtcAmount * $scope.krishiKalyanTaxPerc) / 100).toFixed(2);
                } else {
                    row.serviceTax = 0;
                    row.swachhBharatTax = 0;
                    row.krishiKalyanTax = 0;
                }
            } else {

                row.serviceTax = 0;
                row.swachhBharatTax = 0;
                row.krishiKalyanTax = 0;
            }
        } else {
            row.serviceTax = 0;
            row.swachhBharatTax = 0;
            row.krishiKalyanTax = 0;
        }
        var tcTaxVal = (parseFloat(row.serviceTax) + parseFloat(row.swachhBharatTax) + parseFloat(row.krishiKalyanTax)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
    }

    $scope.calInterStateGSTAmount = function(row) {
        
        // alert($scope.agencyJob.indiaPort);alert(row.chkIndTax);
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
                    row.iGST = ((row.actualtcAmount * $scope.iGSTPerc) / 100).toFixed(2);
                } else {
                    row.iGST = 0;
                }
            } else {
                row.iGST = 0;
            }
        } else {
            row.iGST = 0;
        }
        var tcTaxVal = (parseFloat(row.iGST)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
        
        if ($scope.agencyJob.indiaPort) {
            if(row.tcAmount != '' && row.tcAmount != 0 ){
                row.bcTaxAsp = ((row.bcAmount * 0.18)).toFixed(2);
                row.tcTaxAsp = ((row.tcAmount * 0.18)).toFixed(2); 
            } 
        }
        
    }

    $scope.calIntraStateGSTAmount = function(row) {
        
        // alert($scope.agencyJob.indiaPort);alert(row.chkIndTax);
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0 ) {
                    row.sGST = ((row.actualtcAmount * $scope.sGSTPerc) / 100).toFixed(2);
                    row.cGST = ((row.actualtcAmount * $scope.cGSTPerc) / 100).toFixed(2);
                    
                }else {
                    row.sGST = 0;
                    row.cGST = 0;
                }
            } else {
                row.sGST = 0;
                row.cGST = 0;
            }
        } else {
            row.sGST = 0;
            row.cGST = 0;
        }
            if ($scope.agencyJob.indiaPort) {
                if(row.tcAmount != '' && row.tcAmount != 0 ){
                    row.bcTaxAsp = ((row.bcAmount * 0.18)).toFixed(2);
                    row.tcTaxAsp = ((row.tcAmount * 0.18)).toFixed(2); 
                } 
            }
        
        var tcTaxVal = (parseFloat(row.sGST) + parseFloat(row.cGST)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
    }

    $scope.chkIndTax = function(row) {
        if (row.chkIndTax == 'N') {
            row.serviceTax = 0;
            row.swachhBharatTax = 0;
            row.krishiKalyanTax = 0;
            row.bcTax = 0;
            row.tcTax = 0;
            row.isInterState = false;
            row.iGST = 0;
            row.sGST = 0;
            row.cGST = 0;
            row.bcTaxAsp = 0;
            row.tcTaxAsp = 0;
        } else {
            $scope.calTaxAmount(row);
        }
        $scope.calculateAmtBCtoTCAll();
    }
    
    
    
    $scope.$watch('agencyJob.portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($stateParams.isedit != 'true') {
                $scope.getOtherCost(); 
            }
        }
    });
    
    $scope.getOtherCost = function(){
        
        $http.get('app/agencyJob/getOptExpenses').success(function(datas) {
            $scope.OptexpenseTypeList = datas.expCodeList;
            $scope.agencyJob.operationtables =[];
            angular.forEach($scope.OptexpenseTypeList, function(rowOpr, index) {
                $scope.addRowOpNew(rowOpr.expenseTypeOpr, rowOpr.expenseOpr, 0, $scope.agencyJob.exchangeRate , 0);
            });
            $scope.operationExpTypeDisableCond();

          //  $scope.removeEmptyCost();
            
        }).error(function(datas) {
        });
        
    }
    
  // operation Expense Type Disble Condition ...................
    
$scope.operationExpTypeDisableCond = function(){

    angular.forEach($scope.agencyJob.operationtables, function(row, index) {

        for (var i = 0; i < $scope.agencyJob.operationtables.length; i++) {
            $scope.agencyJob.operationtables[i].rowoprDisabled = false;
            if ($scope.tempOprList != null && $scope.tempOprList != 0) {
                for (var j = 0; j < $scope.tempOprList.length; j++) {

                    if ($scope.agencyJob.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.agencyJob.operationtables[i].expenseTypeOpr== $scope.tempOprList[j].expenseTypeOpr) {
                        $scope.agencyJob.operationtables[i].rowoprDisabled = true;
                        console.log("coming status")
                        $scope.agencyJob.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
                        $scope.agencyJob.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
                        $scope.agencyJob.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
                        $scope.agencyJob.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
                        $scope.agencyJob.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
                        $scope.agencyJob.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
                        $scope.agencyJob.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;
                       


                    }

                }
            }
         
        }
//        if (row.rowoprDisabled == false && row.expenseType == 'EC001') {
//            row.actualtcAmount = 0.0;
//            row.actualbcAmount = 0.0;
//        }
        if ($stateParams.isedit == 'true'){
            
            $http.get('app/agencyJob/getdebitNoteNo?voyageNo=' + $scope.agencyJob.voyageNo 
                    + "&vessel=" + $scope.agencyJob.vesselCode+ "&port="+$scope.agencyJob.portCode 
                    + "&expense="+$scope.agencyJob.operationtables[index].expenseOpr
                    + "&DAnum="+$stateParams.disbursementAcctCode ).
                    success(function(data) {
            $scope.debitNoteNumber123 = data.debitNoteNumber;
            $scope.agencyJob.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

            }); 
        }
    });
    
}
    
    //........................END ...........................
    
    
    
 $scope.addRowOpNew = function(expType, exp, cost, exRate, tcAmt) {
        
        var len = $scope.agencyJob.operationtables.length;
        var table1 = {
            siNo : 1,
            expenseTypeOpr : expType,
            expenseOpr : exp,
            subGrpCodeOpr : '',
            accountHeadCodeOpr : '',
            subAccountCodeOpr : '',
            invoiceNoOpr : '',
            refIdOpr : '',
            shortDetailOpr : '',
            dtlSeqIdOpr : 0,
            currencyOpr : '',
            exchangeRateOpr : '',
            bcAmountOpr : '',
            tcAmountOpr : '',
            voyageCodeOpr : '',
            vesselCodeOpr : '',
            sectorCodeOpr : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,
            rowoprDisabled : '',
            serviceTaxOpr : 0,
            swachhBharatTaxOpr : 0,
            krishiKalyanTaxOpr : 0,
            tcTaxOpr : 0,
            bcTaxOpr : 0,
            chkIndTaxOpr : 'N',
            select : '',
            debitNoteNumberopr:'',
            autoEntryOpr:''
        };
        table1.siNo = len + 1;
        table1.currencyOpr = $scope.agencyJob.currencyCode;
        table1.exchangeRateOpr = $scope.agencyJob.exchangeRate;
        $scope.agencyJob.operationtables.push(table1);
    };

    $scope.addagencyTariffRow = function(expType, exp, cost, exRate, tcAmt) {
        var len = $scope.agencyJob.credittables.length;
        var table = {
            siNo : 1,
            expenseType : expType,
            expense : exp,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : cost,
            tcAmount : tcAmt,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : true,
            rowDisabled : '',
            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N',
            actualbcAmount : cost,
            actualtcAmount : tcAmt,
            allocType : false,
            vendorCode:'',
            select:false,
            bcTaxAsp : 0,
            tcTaxAsp : 0,
            autoEntry:''
        };
        table.siNo = len + 1;
        table.currency = $scope.agencyJob.currencyCode;
        table.exchangeRate = exRate;
        $scope.agencyJob.credittables.push(table);
        $scope.calTaxAmount(table);
    };

    /*
     * $scope.getExchnageRate = function(currencyCode) { console.log("get
     * exchange rate"); $http.post('app/agencyJob/getExchangeRate',
     * currencyCode).success(function(data) { console.log("exchange rate");
     * console.log(data); $scope.agencyJob.exchangeRate =
     * data.exchangeRate; }).error(function(data) { }); };
     */

    $scope.setExchangeRate = function($item, $model, $label) {
        console.log("::::::::::::::exchange rate::::::::::::::::::");
        console.log($item);
        $scope.agencyJob.exchangeRate = $item.exchangeRate;
        console.log($item);
    };

    $scope.fetchAcctHeadDescription = function($item, row, $value) {
        console.log("::::::::::::::getAcctHead::::::::::::::::::");
        console.log($item);
        console.log(row);
        console.log($value);
        row.subGroupAcctCode = $item.id;
        row.subGroupAcct = $item.text;
        row.acctType = $item.acctType;
        console.log(row.subGroupAcct);
        $http.post('app/agencyJob/getAcctHead', $item.acctType).success(function(datas) {
            console.log("::::::::::::::getAcctHead 11111111::::::::::::::::::");
            $scope.acctHeadList = datas;

            console.log($scope.acctHeadList);
        }).error(function(data) {
        });

    };
    $scope.setAcctHeadCode = function($item, row, $value) {
        console.log("::::::::::::::getAcctHead::::::::::::::::::");
        console.log($item);
        console.log(row);
        console.log($value);
        row.accountHeadCode = $item.id;
        row.accountHead = $item.text;
        console.log(row.accountHead);

    };
    $scope.setCurrency = function(obj) {
        // alert("setCurrency");
        console.log("Exchagne reate");
        console.log(obj);

        if (obj.currencyCode != undefined) {
            $scope.agencyJob.currencyCode = obj.currencyCode;
        }
        if ($scope.agencyJob.currencyCode != null && $scope.agencyJob.currencyCode != '') {

            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.agencyJob.currencyCode).success(function(data) {
                if (data.success) {

                    $scope.fromCurrency = data.fromCurrency;
                    $scope.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

            $scope.setCurrencyDtl();
        }
        if (obj.exchangeRate != undefined) {
            console.log(obj.exchangeRate);
            $scope.agencyJob.exchangeRate = obj.exchangeRate;
        }

    };

    $scope.loadCrTable = function() {
        var containertbl = {};
        containertbl.crTblRow = [ {
            containerType : 'Loading',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        }, {
            containerType : 'Discharged',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        }, {
            containerType : 'Total',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        } ];
        $scope.agencyJob.containerList.push(containertbl);

    }

    $scope.loadCrTable();
    /*
     * $scope.fetchAcctHeadDescription =
     * function(accountHeadCode,index,row,acctHeadList){ row.description = "";
     * if(accountHeadCode!=null){ angular.forEach(acctHeadList, function (item,
     * key) { if(accountHeadCode==acctHeadList[key].accountHeadCode){
     * row.description = acctHeadList[key].accountHeadCode+"-
     * "+acctHeadList[key].accountHeadName; } }); }else{ row.description = ""; } }
     */
    $scope.reverse = function(id) {
        // alert(id);
    }

    $scope.convertToFloat = function(value) {
        console.log(typeof (value));
        if (value != null && (value != "" || value != 'NaN')) {
            return parseFloat(value);
        } else {
            return 0;
        }
    }
    $scope.cancel = function() {
        $location.path('/operations/agency/agencyJob');
    };

    $scope.getDropdownvalue = function() {
        // alert($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = [];
            var ii = 0;
            console.log("disbursement company");
            console.log(datas);
            var company1 = $filter('filter')(datas, {
                text : 'SSP-SIN'
            })[0];
            var company2 = $filter('filter')(datas, {
                text : 'MARSALINER-FDR'
            })[0];
            var company3 = $filter('filter')(datas, {
                text : 'SSP-MALAYSIA'
            })[0];
            var company4 = $filter('filter')(datas, {
                text : 'MARSALINER-SIN'
            })[0];
            var company5 = $filter('filter')(datas, {
                text : 'MARSALINER-MALAYSIA'
            })[0];
            if (company1 != undefined) {
                $scope.companyList.push(company1);
            }
            if (company2 != undefined) {
                $scope.companyList.push(company2);
                ii = 1;
            }
            if (company3 != undefined) {
                $scope.companyList.push(company3);
            }
            if (company4 != undefined) {
                $scope.companyList.push(company4);
            }
            if (company5 != undefined) {
                $scope.companyList.push(company5);
            }
            
            if(ii == 0){
                var data1 = {
                        baseCompany: 0,
                        companyCode: null,
                        companyCodesMapped: null,
                        companyUserId: 0,
                        filename: null,
                        id: "C0001",
                        moduleCode: null,
                        text: "MARSALINER-FDR",
                        userId: null,
                        userName: null    
                }
                
                $scope.companyList.push(data1);
            }
            
            console.log("companyList");
            console.log($scope.companyList);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 0
            })[0];
            $scope.agencyJob.companyCode=foundItemDest.id;
        }).error(function(datas) {
        });
        
        
        $scope.jobTypeList = [{id : "PORT HUSBANDRY" , text : "PORT HUSBANDRY"},{id : "CARGO RELATED" , text : "CARGO RELATED"}];
        $scope.vendorTypeList = [{id : "In House" , text : "In House"},{id : "Third Party" , text : "Third Party"}];
        
        
        $http.get('app/agencyJob/getExpense').success(function(datas) {
            $scope.jobList = datas;
            console.log("Job List");
            console.log(datas);
        }).error(function(datas) {
        });
        $http.get('app/agencyJob/getOperationExpense').success(function(datas) {
            $scope.OperationexpenseTypeList = datas;
        }).error(function(datas) {
        });

        /*
         * $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
         * $scope.supplierList = datas; }).error(function(datas) { });
         */

        $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
            $scope.purchaseOrderList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData = $scope.accountList;

        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSubAccountList').success(function(datas) {
            $scope.subAccountList = datas;
        }).error(function(datas) {
        });

        /*
         * $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
         * $scope.currencyList = datas; }).error(function(datas) { });
         * 
         * 
         * $http.get('app/commonUtility/getVoyageList').success(function(datas) {
         * $scope.voyageList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getVesselList').success(function(datas) {
         * $scope.vesselList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getSectorList').success(function(datas) {
         * $scope.sectorList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
         * $scope.employeeList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getPortList').success(function(datas) {
         * $scope.portList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
         * $scope.departmentList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getAgentList').success(function(datas) {
         * $scope.agentList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getCountryList').success(function(datas) {
         * $scope.countryList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getCustomerList').success(function(datas) {
         * $scope.customerList = datas; }).error(function(datas) { });
         * 
         * $http.get('app/commonUtility/getDesignationList').success(function(datas) {
         * $scope.designationList = datas; }).error(function(datas) { });
         */

    };

    $scope.getDropdownvalue();
    
    
    $scope.totalCalculationCost = function(credittables) {
        
        var totalCostAmount = 0.0;
        angular.forEach(credittables, function(row, index) {
            var costAmount = 0.0;
            if (isNaN(row.actualCost) || row.actualCost == "" || row.actualCost == null) {
                costAmount = 0;
            } else {
                costAmount = row.actualCost;
            }

            totalCostAmount += parseFloat(costAmount,2);

        });
        
        $scope.agencyJob.totalCostAmount = totalCostAmount;
    }

    $scope.totalCalculationFee = function(credittables) {
        
        var totalCostAmount = 0.0;
        angular.forEach(credittables, function(row, index) {
            var costAmount = 0.0;
            if (isNaN(row.feeAmount) || row.feeAmount == "" || row.feeAmount == null) {
                costAmount = 0;
            } else {
                costAmount = row.feeAmount;
            }

            totalCostAmount += parseFloat(costAmount,2);

        });
        
        $scope.agencyJob.totalFeeAmount = totalCostAmount;
    }

    $scope.loadTable = function() {

        var table = {};
        table = {
            siNo : 1,
            expenseType : '',
            expense : '',
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,

            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N',
            select : ''
        };

         $scope.agencyJob.credittables.push(table);

    }

    $scope.loadTable();

    $scope.addRow = function(credittables) {
        
        var len = credittables.length;
        var table = {
            siNo : 1,
            expenseType : '',
            expense : '',
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : 0,
            tcAmount : 0,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,

            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            iGst : 0,
            sGst : 0,
            cGst : 0,
            isInterState : true,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N',
            vendorCode:'',
            select:false
        };
        table.siNo = len + 1;
        table.currency = $scope.agencyJob.currencyCode;
        table.exchangeRate = $scope.agencyJob.exchangeRate;
        credittables.push(table);
    };
    var list = [];

    $scope.removeRow = function(credittables) {
        
        $scope.tablerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
                list.push(row.dtlSeqId);
            }
        });
        $scope.agencyJob.credittables = $scope.tablerow;
        $scope.calculateTotalAmount($scope.agencyJob.credittables);
    };

    $scope.loadTable = function() {

        var table1 = {};
        table1 = {
            siNo : 1,
            expenseTypeOpr : '',
            expenseOpr : '',
            subGrpCodeOpr : '',
            accountHeadCodeOpr : '',
            subAccountCodeOpr : '',
            invoiceNoOpr : '',
            refIdOpr : '',
            shortDetailOpr : '',
            dtlSeqIdOpr : 0,
            currencyOpr : '',
            exchangeRateOpr : '',
            bcAmountOpr : '',
            tcAmountOpr : '',
            voyageCodeOpr : '',
            vesselCodeOpr : '',
            sectorCodeOpr : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,
            serviceTaxOpr : 0,
            swachhBharatTaxOpr : 0,
            krishiKalyanTaxOpr : 0,
            tcTaxOpr : 0,
            bcTaxOpr : 0,
            chkIndTaxOpr : 'N',
            select : '',
            vendorCodeOpr:''
        };

        // $scope.agencyJob.operationtables.push(table1);

    }

    $scope.loadTable();

    $scope.addRowOp = function(operationtables) {
        
        var len = operationtables.length;
        var table1 = {
            siNo : 1,
            expenseTypeOpr : '',
            expenseOpr : '',
            subGrpCodeOpr : '',
            accountHeadCodeOpr : '',
            subAccountCodeOpr : '',
            invoiceNoOpr : '',
            refIdOpr : '',
            shortDetailOpr : '',
            dtlSeqIdOpr : 0,
            currencyOpr : '',
            exchangeRateOpr : '',
            bcAmountOpr : '',
            tcAmountOpr : '',
            voyageCodeOpr : '',
            vesselCodeOpr : '',
            sectorCodeOpr : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,
            serviceTaxOpr : 0,
            swachhBharatTaxOpr : 0,
            krishiKalyanTaxOpr : 0,
            tcTaxOpr : 0,
            bcTaxOpr : 0,
            chkIndTaxOpr : 'N',
            select : ''
        };
        table1.siNo = len + 1;
        table1.currencyOpr = $scope.agencyJob.currencyCode;
        table1.exchangeRateOpr = $scope.agencyJob.exchangeRate;
        operationtables.push(table1);
    };
    var list = [];

    $scope.removeRowOp = function(operationtables) {
        
        $scope.tablerow = [];
        angular.forEach(operationtables, function(rowOpr, index) {
            var check = rowOpr.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(rowOpr);
            } else {
                list.push(rowOpr.dtlSeqIdOpr);
            }
        });
        $scope.agencyJob.operationtables = $scope.tablerow;
        $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
    };

    // BC to TC Amt on header
    $scope.amountCalculation = function(bcamount) {

        if (bcamount > 0) {
            if ($scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
                $scope.agencyJob.exchangeRate = ($scope.agencyJob.tcAmount / parseFloat(bcamount)).toFixed(2);
            }
            if ($scope.agencyJob.tcAmount == 0) {
                // $scope.agencyJob.exchangeRate=1;
                $scope.agencyJob.tcAmount = parseFloat(bcamount) * $scope.agencyJob.exchangeRate;
            } else {
                // $scope.agencyJob.exchangeRate=1.0;
                $scope.agencyJob.exchangeRate = ($scope.agencyJob.tcAmount / parseFloat(bcamount)).toFixed(2);
            }
        } else {
        }
    }

    // TC to BC Amt on header
    $scope.amountLocalCalculation = function(amountLocal) {
        if ($scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
            var bcAmt = parseFloat(amountLocal) / $scope.agencyJob.exchangeRate;
            $scope.agencyJob.amountUsd = parseFloat(bcAmt).toFixed(2);
        } else {
            // $scope.agencyJob.exchangeRate=1.0;
            var bcAmt = parseFloat(amountLocal) / $scope.agencyJob.exchangeRate;
            $scope.agencyJob.amountUsd = parseFloat(bcAmt).toFixed(2);
        }

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */

    $scope.exchageratehdrVal = function(excahgerate) {
        if (excahgerate > 0) {
            console.log("from currency: " + $scope.fromCurrency + " : " + $scope.toCurrency);
            if (parseFloat(excahgerate) < $scope.fromCurrency || parseFloat(excahgerate) > $scope.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                $scope.agencyJob.exchangeRate = 0;
            }

        }
    }

    $scope.exchageratehdr = function(excahgerate) {
        if (excahgerate > 0) {

            $scope.calculateTotalAmount($scope.agencyJob.credittables);
        }

        /*
         * if(excahgerate>0){ console.log("exchagne hdr="+excahgerate);
         * if(!isNaN($scope.agencyJob.amountLocal)){
         * console.log("exchagne hdr="+excahgerate); var bcAmt =
         * Math.floor(((isNaN(parseFloat(
         * $scope.agencyJob.amountLocal, 10))?0:
         * $scope.agencyJob.amountLocal) /
         * parseFloat(excahgerate))*100)/100; //var tcAmt =
         * Math.floor(((isNaN(parseFloat($scope.agencyJob.amountUsd,
         * 10))?0:$scope.agencyJob.amountUsd) *
         * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
         * amt="+isNaN($scope.agencyJob.amountLocal)); //
         * $scope.agencyJob.amountLocal =
         * parseFloat(tcAmt).toFixed(2); $scope.agencyJob.amountUsd =
         * parseFloat(bcAmt).toFixed(2); }else{
         * $scope.calculateTotalAmount($scope.agencyJob.credittables); }
         * 
         * if(!isNaN($scope.agencyJob.amountUsd)){ // var bcAmt =
         * Math.floor(((isNaN(parseFloat(
         * $scope.agencyJob.amountLocal, 10))?0:
         * $scope.agencyJob.amountLocal) /
         * parseFloat(excahgerate))*100)/100; var tcAmt =
         * Math.floor(((isNaN(parseFloat($scope.agencyJob.amountUsd,
         * 10))?0:$scope.agencyJob.amountUsd) *
         * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
         * amt="+isNaN($scope.agencyJob.amountLocal));
         * $scope.agencyJob.amountLocal =
         * parseFloat(tcAmt).toFixed(2); // $scope.agencyJob.amountUsd =
         * parseFloat(bcAmt).toFixed(2); }else{
         * $scope.calculateTotalAmount($scope.agencyJob.credittables); } }
         */

    }

    /**
     * amount calculation on detail table
     */

    // BC to TC, exgRate on detail
    $scope.amountCalculationBCTable = function(bcAmount, index, row) {

        if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
            if (parseFloat(row.tcAmount) != 0 && row.tcAmount != "" && !isNaN(row.tcAmount)) {
                console.log("test");
                row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                row.bcAmount = 0;
                row.exchangeRate = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        } else {
            row.tcAmount = 0;
            $scope.calTaxAmount(row);
            $scope.calculateTotalAmount($scope.agencyJob.credittables);
            logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }

    // BC to ExchRate on detail
    $scope.bcToExchangeRate = function(bcAmount, index, row) {

        if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
            if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                console.log("test");
                row.tcAmount = (row.exchangeRate * parseFloat(bcAmount)).toFixed(2);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                row.bcAmount = 0;
                row.tcAmount = 0;
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            }
        } else {
            row.tcAmount = 0;
            $scope.calculateTotalAmount($scope.agencyJob.credittables);
        }
    }

    // tc to bc amt on detail
    $scope.amountCalculationTCTable = function(tcAmount, index, row) {
        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.bcAmount = 0;
            row.tcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount)) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;
                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                row.bcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.bcAmount = 0;
                row.tcAmount = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }
        } else {
            row.bcAmount = 0;
            $scope.calTaxAmount(row);
            $scope.calculateTotalAmount($scope.agencyJob.credittables);
            logger.logError("Please enter the TC Amount in Row" + (index + 1));
        }
    }

    // tc to bc amt on detail
    $scope.bcAmtCalcChangeCurrency = function(tcAmount, exchangeRate, indx) {
        if (!isNaN(tcAmount)) {
            if (exchangeRate != 0 && exchangeRate != "" && !isNaN(exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;
                var bcAmt = parseFloat(tcAmount) / exchangeRate;
                $scope.agencyJob.credittables[indx].bcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                $scope.agencyJob.credittables[indx].bcAmount = 0;
                $scope.agencyJob.credittables[indx].tcAmount = 0;
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            }
        } else {
            row.bcAmount = 0;

            $scope.calculateTotalAmount($scope.agencyJob.credittables);
        }
    }
    $scope.amountCalculationexchangeVal = function(exchagerate, index, row) {
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < $scope.fromCurrency || parseFloat(exchagerate) > $scope.toCurrency) {
                logger.logError("Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                row.exchangeRate = 0;
            }
            $scope.calTaxAmount(row);
            $scope.amountCalculationexchange(exchagerate, index, row);
        }
    }

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
        
        if (row.isDisabled) {
            
            if (exchagerate > 0) {

                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }
            }
            
            $scope.amountCalcBctoTc(exchagerate, index, row);
        } else {
            if (exchagerate > 0) {

                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }

                // For Actual Amount

                if (isNaN(parseFloat(row.actualtcAmount, 10))) {
                    if (isNaN(parseFloat(row.actualbcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);

                        row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                        row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
                        row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                }

                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                row.actualbcAmount = 0;
                $scope.calculateTotalAmount($scope.agencyJob.credittables);
            }
        }
    }

    $scope.calculategst = function() {
        
        if ($scope.agencyJob.gstActual != undefined && $scope.agencyJob.gstlocalActual != undefined) {

            $scope.agencyJob.totalActualTCAmount = ($scope.agencyJob.totalActualTCAmount + parseFloat($scope.agencyJob.gstActual));
            $scope.agencyJob.totalActualBCAmount = ($scope.agencyJob.totalActualBCAmount + parseFloat($scope.agencyJob.gstlocalActual));
        }
    }

    $scope.totalAmtCal= function(obj){
        $scope.calculateTotalAmount($scope.agencyJob.credittables);
    }
    
    $scope.calculateTotalAmount = function(credittables) {
        
        // alert("calc");
        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalActualBCAmount = 0.0, totalActualTCAmount = 0.0;
        angular.forEach(credittables, function(row, index) {
            if(row.select==true){
            var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0, bcTaxAsp = 0, tcTaxAsp = 0
            if (isNaN(row.bcAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.bcAmount;
                if (row.chkIndTax!='N') {
                    bcTaxAsp = parseFloat(bcAmount*0.18)   
                }else{
                    bcTaxAsp = 0; 
                }
                
            }

            if (isNaN(row.tcAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.tcAmount;
                if (row.chkIndTax!='N') {
                    tcTaxAsp = parseFloat(tcAmount*0.18)  
                }else{
                    tcTaxAsp = 0; 
                }
                
            }

            if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
                actualbcAmount = 0;
            } else {
                actualbcAmount = row.actualbcAmount;
            }

            if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
                actualtcAmount = 0;
            } else {
                actualtcAmount = row.actualtcAmount;
            }

 //           if ( row.chkIndTax!='N') {
              totalBCAmount = totalBCAmount + parseFloat(bcAmount) + parseFloat(bcTaxAsp);
              totalTCAmount = totalTCAmount + parseFloat(tcAmount) + parseFloat(tcTaxAsp);

              totalActualBCAmount = totalActualBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
              totalActualTCAmount = totalActualTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);  
  //          }
            
            
            if ( row.chkIndTax!='N') {
               /* $scope.agencyJob.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
                $scope.agencyJob.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));*/
                
                $scope.agencyJob.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.agencyJob.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            } else {
                $scope.agencyJob.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.agencyJob.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            }
            if ($scope.agencyJob.gstActual != undefined && $scope.agencyJob.gstlocalActual != undefined && row.chkIndTax!='N') {

                $scope.agencyJob.totalActualTCAmount = totalActualTCAmount + ($scope.agencyJob.gstActual);
                $scope.agencyJob.totalActualBCAmount = totalActualBCAmount + ($scope.agencyJob.gstlocalActual);
            } else {
                $scope.agencyJob.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
                $scope.agencyJob.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
            }

            }
        });
 //       if(row.chkIndTax!='N'){
         
           /* if ($scope.agencyJob.gst != undefined && $scope.agencyJob.gstlocal != undefined ) {
                $scope.agencyJob.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat($scope.agencyJob.gst.toFixed(2));
                $scope.agencyJob.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat($scope.agencyJob.gstlocal.toFixed(2));
            } else {
                $scope.agencyJob.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.agencyJob.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            }
//        }
            if ($scope.agencyJob.gstActual != undefined && $scope.agencyJob.gstlocalActual != undefined ) {

                $scope.agencyJob.totalActualTCAmount = totalActualTCAmount + ($scope.agencyJob.gstActual);
                $scope.agencyJob.totalActualBCAmount = totalActualBCAmount + ($scope.agencyJob.gstlocalActual);
            } else {
                $scope.agencyJob.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
                $scope.agencyJob.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
            }*/
            
        
        
        if ($scope.agencyJob.totalTCAmountOpr != undefined && $scope.agencyJob.totalBCAmountOpr != undefined) {
            $scope.agencyJob.grandtotalTCAmount =parseFloat((isNaN($scope.agencyJob.totalTCAmountOpr) ? 0 : $scope.agencyJob.totalTCAmountOpr)) +parseFloat($scope.agencyJob.totalTCAmount);
            $scope.agencyJob.grandtotalBCAmount =parseFloat((isNaN($scope.agencyJob.totalBCAmountOpr) ? 0 : $scope.agencyJob.totalBCAmountOpr)) +parseFloat($scope.agencyJob.totalBCAmount);
        }else{
            
        $scope.agencyJob.grandtotalTCAmount =parseFloat($scope.agencyJob.totalTCAmount);
        $scope.agencyJob.grandtotalBCAmount =parseFloat($scope.agencyJob.totalBCAmount);

        }
        
        if ($scope.agencyJob.totalActualTCAmountOpr != undefined && $scope.agencyJob.totalActualBCAmountOpr != undefined) {
            $scope.agencyJob.grandtotalActualTCAmount = parseFloat((isNaN($scope.agencyJob.totalActualTCAmountOpr) ? 0 : $scope.agencyJob.totalActualTCAmountOpr)) + parseFloat($scope.agencyJob.totalActualTCAmount); 
            $scope.agencyJob.grandtotalActualBCAmount = parseFloat((isNaN($scope.agencyJob.totalActualBCAmountOpr) ? 0 : $scope.agencyJob.totalActualBCAmountOpr)) + parseFloat($scope.agencyJob.totalActualBCAmount); 
        }else{
        $scope.agencyJob.grandtotalActualTCAmount =  parseFloat($scope.agencyJob.totalActualTCAmount); 
        $scope.agencyJob.grandtotalActualBCAmount = parseFloat($scope.agencyJob.totalActualBCAmount); 
        }
        if (!isNaN($scope.agencyJob.exchangeRate)) {
            if ($scope.agencyJob.exchangeRate > 0) {
                $scope.agencyJob.amountUsd = $scope.agencyJob.totalBCAmount;
                $scope.agencyJob.amountLocal = ($scope.agencyJob.totalBCAmount * $scope.agencyJob.exchangeRate).toFixed(2);
            } else {
                $scope.agencyJob.amountUsd = 0;
                $scope.agencyJob.amountLocal = 0;
            }
        }
    };
    $scope.agencyJob.grandtotalTCAmount =parseFloat($scope.agencyJob.totalTCAmount);
    $scope.agencyJob.grandtotalBCAmount =parseFloat($scope.agencyJob.totalBCAmount);

    $scope.agencyJob.grandtotalActualTCAmount =  parseFloat($scope.agencyJob.totalActualTCAmount); 
    $scope.agencyJob.grandtotalActualBCAmount = parseFloat($scope.agencyJob.totalActualBCAmount); 

    $scope.calculateExchageRateHdr = function(exchagerateOpr, index, rowOpr) {
        
        if (excahgerate > 0) {

            if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
                
                if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
            }

        } else {
            $scope.agentCorrection.bcAmount = parseFloat(0).toFixed(2);
        }

    }

    $scope.calculateExchageRateHdr = function(exchagerateOpr, index, rowOpr) {
        
        if (excahgerate > 0) {

            if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
                
                if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
            }

        } else {
            $scope.agentCorrection.bcAmount = parseFloat(0).toFixed(2);
        }

    }

    // operation table

    $scope.amountCalculationexchangeValOpr = function(exchagerateOpr, index, rowOpr) {
        if (exchagerateOpr > 0) {
            if (parseFloat(exchagerateOpr) < $scope.fromCurrency || parseFloat(exchagerateOpr) > $scope.toCurrency) {
                logger.logError("Row " + rowOpr.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowOpr.exchangeRateOpr = 0;
            }
            $scope.calTaxAmountOpr(rowOpr);
            $scope.amountCalculationexchangeOpr(exchagerateOpr, index, rowOpr);
        }
    }

    $scope.amountCalculationexchangeOpr = function(exchagerateOpr, index, rowOpr) {
        
        if (rowOpr.isDisabled) {
            
            
            if (exchagerateOpr > 0) {

                
                if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
                    if (isNaN(parseFloat(rowOpr.bcAmountOpr, 10))) {
                        var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);

                        rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                        rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    } else {
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);
                        rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    }
                } else {
                    var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
                    rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                }
            }
            $scope.amountCalcBctoTcOpr(exchagerateOpr, index, rowOpr);
            
        } else {
            if (exchagerateOpr > 0) {

               
                if (isNaN(parseFloat(rowOpr.tcAmountOpr, 10))) {
                    if (isNaN(parseFloat(rowOpr.bcAmountOpr, 10))) {
                        var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);

                        rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                        rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    } else {
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.bcAmountOpr, 10)) ? 0 : rowOpr.bcAmountOpr) * parseFloat(exchagerateOpr);
                        rowOpr.tcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    }
                } else {
                    var bcAmtOpr = (isNaN(parseFloat(rowOpr.tcAmountOpr, 10)) ? 0 : rowOpr.tcAmountOpr) / parseFloat(exchagerateOpr);
                    rowOpr.bcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                }
                 

                // For Actual Amount

                if (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10))) {
                    if (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10))) {
                        var bcAmtOpr = (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10)) ? 0 : rowOpr.actualtcAmountOpr) / parseFloat(exchagerateOpr);
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10)) ? 0 : rowOpr.actualbcAmountOpr) * parseFloat(exchagerateOpr);

                        rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                        rowOpr.actualtcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    } else {
                        var tcAmtOpr = (isNaN(parseFloat(rowOpr.actualbcAmountOpr, 10)) ? 0 : rowOpr.actualbcAmountOpr) * parseFloat(exchagerateOpr);
                        rowOpr.actualtcAmountOpr = parseFloat(tcAmtOpr).toFixed(2);
                    }
                } else {
                    var bcAmtOpr = (isNaN(parseFloat(rowOpr.actualtcAmountOpr, 10)) ? 0 : rowOpr.actualtcAmountOpr) / parseFloat(exchagerateOpr);
                    rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                }

                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
            } else {
                rowOpr.actualbcAmountOpr = 0;
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
            }
        }
    }

    $scope.amountCalcBctoTc = function(exchagerate, index, row) {
        
        if (exchagerate > 0) {

           /*
             * if (!isNaN(parseFloat(row.bcAmount, 10))) {
             * 
             * var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 :
             * row.bcAmount) * parseFloat(exchagerate); row.tcAmount =
             * parseFloat(tcAmt).toFixed(2);
             *  } else {
             * 
             * row.bcAmount = 0; row.tcAmount = 0; }
             */
            // / Actual

            if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
                row.actualbcAmount = 0;
            }

            if (!isNaN(parseFloat(row.actualbcAmount, 10))) {

                var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
                row.actualtcAmount = parseFloat(tcAmt).toFixed(2);

            } else {

                row.bcAmount = 0;
                row.tcAmount = 0;
            }

            $scope.calculateTotalAmount($scope.agencyJob.credittables);
        } else {
            row.tcAmount = 0;
            $scope.calculateTotalAmount($scope.agencyJob.credittables);
        }
    }

    $scope.calculateTotalAmountOpr = function(operationtables) {
        // alert("calc");
        var totalBCAmountOpr = 0.0, totalTCAmountOpr = 0.0;
        var totalActualBCAmountOpr = 0.0, totalActualTCAmountOpr = 0.0;
        angular.forEach(operationtables, function(rowOpr, index) {
            var bcAmountOpr = 0, tcAmountOpr = 0, actualbcAmountOpr = 0, actualtcAmountOpr = 0
            if (isNaN(rowOpr.bcAmountOpr)) {
                bcAmountOpr = 0;
                
            } else if (rowOpr.bcAmountOpr == "") {
                tcAmountOpr = 0;
                
            }else {
                bcAmountOpr = rowOpr.bcAmountOpr;
            }

            if (isNaN(rowOpr.tcAmountOpr)) {
                tcAmountOpr = 0;
                
            } else if (rowOpr.tcAmountOpr == "") {
                tcAmountOpr = 0;
                
            } else  {
                tcAmountOpr = rowOpr.tcAmountOpr;
            }

            if (isNaN(rowOpr.actualbcAmountOpr) || rowOpr.actualbcAmountOpr == "") {
                actualbcAmountOpr = 0;
            } else {
                actualbcAmountOpr = rowOpr.actualbcAmountOpr;
            }

            if (isNaN(rowOpr.actualtcAmountOpr) || rowOpr.actualtcAmountOpr == "") {
                actualtcAmountOpr = 0;
            } else {
                actualtcAmountOpr = rowOpr.actualtcAmountOpr;
            }

            totalBCAmountOpr = totalBCAmountOpr + parseFloat(bcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
            totalTCAmountOpr = totalTCAmountOpr + parseFloat(tcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

            totalActualBCAmountOpr = totalActualBCAmountOpr + parseFloat(actualbcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
            totalActualTCAmountOpr = totalActualTCAmountOpr + parseFloat(actualtcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

        });
        $scope.agencyJob.totalTCAmountOpr = totalTCAmountOpr.toFixed(2);
        $scope.agencyJob.totalBCAmountOpr = totalBCAmountOpr.toFixed(2);

        $scope.agencyJob.totalActualTCAmountOpr = totalActualTCAmountOpr.toFixed(2);
        $scope.agencyJob.totalActualBCAmountOpr = totalActualBCAmountOpr.toFixed(2);

        $scope.agencyJob.grandtotalTCAmount =parseFloat($scope.agencyJob.totalTCAmountOpr) +parseFloat($scope.agencyJob.totalTCAmount);
        $scope.agencyJob.grandtotalBCAmount =parseFloat($scope.agencyJob.totalBCAmountOpr) +parseFloat($scope.agencyJob.totalBCAmount);

        $scope.agencyJob.grandtotalActualTCAmount = parseFloat($scope.agencyJob.totalActualTCAmountOpr) + parseFloat($scope.agencyJob.totalActualTCAmount); 
        $scope.agencyJob.grandtotalActualBCAmount = parseFloat($scope.agencyJob.totalActualBCAmountOpr) + parseFloat($scope.agencyJob.totalActualBCAmount); 

        if (!isNaN($scope.agencyJob.exchangeRateOpr)) {
            if ($scope.agencyJob.exchangeRateOpr > 0) {
                $scope.agencyJob.amountUsd = $scope.agencyJob.totalBCAmountOpr;
                $scope.agencyJob.amountLocal = ($scope.agencyJob.totalBCAmountOpr * $scope.agencyJob.exchangeRateOpr).toFixed(2);
            } else {
                $scope.agencyJob.amountUsd = 0;
                $scope.agencyJob.amountLocal = 0;
            }
        }
    };

    // Actual

    $scope.actualamountCalculationTCTable = function(tcAmount, index, row) {

        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.actualbcAmount = 0;
            row.actualtcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount)) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;

                var port = $scope.agencyJob.portCode;
                    
                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;
               

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                
   //             var port = $scope.agencyJob.portCode;
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")))
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);  
                }else if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);  
                }else{
                    
                    if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                            || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                        
                    }else{
                        if (bcAmt > totalPerAmt) {
                            if ($scope.voyagecount == "false") {

                                logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                row.actualtcAmount = ""
                            } else {
                                row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                                $scope.calTaxAmount(row);
                            }
                        } else {

                            row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                            $scope.calTaxAmount(row);
                        }
                      
                    }
                    
                   }
                

                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.actualbcAmount = 0;
                row.actualtcAmount = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }
            //             
            // if(!isNaN($scope.agencyJob.totalActualTCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.agencyJob.totalActualTCAmount).toFixed(2);
            //                 
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //                 
            // $scope.agencyJob.totalActualTCAmount = totalAmt;
            // }
            // else{
            //                 
            // $scope.agencyJob.totalActualTCAmount =
            // row.actualtcAmount;
            // }
            //            
            $scope.calculateTotalAmount($scope.agencyJob.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            if (row.actualbcAmount != 0) {

                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        }

    }
    // for less then 10% validation
    $scope.actualamountCalculationTCTableCond = function(tcAmount, index, row) {

        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.actualbcAmount = 0;
            row.actualtcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount) && tcAmount != 0) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                
               row.select = true;
                var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRate) * 100) / 100;
                
                var port = $scope.agencyJob.portCode;
                    
                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;   

               

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                
 //               var port = $scope.agencyJob.portCode;
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")) )
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                   
                }else if(row.expense == "IMMIGRATION CLEARANCE CHARGES" && port.includes("AEKHL")){
                    
                    if(tcAmount < 66 || tcAmount > 132 ){
                        logger.logError("Actual TC Amount should between 66 to 132")
                        row.actualtcAmount = ""
                            row.select = false;
                    }
                                       
                }else if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                   
               
                }else{
                    if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                            || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                        
                    }else{
                        if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                                || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                            
                        }else{
                            if (bcAmt > totalPerAmt) {

                                logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                row.actualtcAmount = ""
                                    row.select = false;

                            } else if (bcAmt < totalPerAmtless) {
                                
                                if((port.includes("ADANI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
                                    
                                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                                    $scope.calTaxAmount(row);
                                    
                                }else{
                                  
                                    logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                    row.actualtcAmount = ""
                                        row.select = false;
                                }
                                

                            } else {

                                row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                                $scope.calTaxAmount(row);
                            }  
                           
                        }
                        }
                   
                }
                

                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.actualbcAmount = 0;
                row.actualtcAmount = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }
            //             
            // if(!isNaN($scope.agencyJob.totalActualTCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.agencyJob.totalActualTCAmount).toFixed(2);
            //                 
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //                 
            // $scope.agencyJob.totalActualTCAmount = totalAmt;
            // }
            // else{
            //                 
            // $scope.agencyJob.totalActualTCAmount =
            // row.actualtcAmount;
            // }
            //            
            $scope.calculateTotalAmount($scope.agencyJob.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            if (row.actualbcAmount != 0) {
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        }

    }

    // operation

    $scope.bcamountCalculation = function(actualtcAmountOpr, index, rowOpr) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
            var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.agencyJob.exchangeRate).toFixed(2);
            rowOpr.actualbcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOpr();
        } else {
            $scope.agencyJob.exchangeRate = 1.0;
            var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.agencyJob.exchangeRate).toFixed(2);
            rowOpr.actualbcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOpr();
        }

    }

    $scope.totalAmountCalculationOpr = function() {
        
        var crDtlRowDatas = $scope.agencyJob.operationtables;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].actualbcAmountOpr);
            tcAmt += parseFloat(crDtlRowDatas[key].actualtcAmountOpr);
            $scope.agencyJob.totalActualBCAmountOpr = bcAmt.toFixed(2);
            $scope.agencyJob.totalActualTCAmountOpr = tcAmt.toFixed(2);

        });
        
        $scope.agencyJob.grandtotalTCAmount =parseFloat($scope.agencyJob.totalTCAmountOpr) +parseFloat($scope.agencyJob.totalTCAmount);
        $scope.agencyJob.grandtotalBCAmount =parseFloat($scope.agencyJob.totalBCAmountOpr) +parseFloat($scope.agencyJob.totalBCAmount);

        $scope.agencyJob.grandtotalActualTCAmount = parseFloat($scope.agencyJob.totalActualTCAmountOpr) + parseFloat($scope.agencyJob.totalActualTCAmount); 
        $scope.agencyJob.grandtotalActualBCAmount = parseFloat($scope.agencyJob.totalActualBCAmountOpr) + parseFloat($scope.agencyJob.totalActualBCAmount); 
    }

    $scope.totalbcamountCalculation = function(tcAmountOpr, index, rowOpr) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.agencyJob.exchangeRate != 0 && $scope.agencyJob.exchangeRate != "") {
            var bcAmt = (parseFloat(tcAmountOpr) / $scope.agencyJob.exchangeRate).toFixed(2);
            rowOpr.bcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOprTotal();
        } else {
            $scope.agencyJob.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcAmountOpr) / $scope.agencyJob.exchangeRate).toFixed(2);
            rowOpr.bcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOprTotal();
        }

    }

    $scope.totalAmountCalculationOprTotal = function() {
        
        var crDtlRowDatas = $scope.agencyJob.operationtables;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].bcAmountOpr);
            tcAmt += parseFloat(crDtlRowDatas[key].tcAmountOpr);
            $scope.agencyJob.totalBCAmountOpr = bcAmt.toFixed(2);
            $scope.agencyJob.totalTCAmountOpr = tcAmt.toFixed(2);

        });

    }

 // operation

    
    $scope.actualamountCalculationTCTableOpr = function(tcAmountOpr, index, rowOpr) {

        if (rowOpr.expenseTypeOpr == "" || rowOpr.expenseTypeOpr == null || rowOpr.expenseTypeOpr == undefined) {
            rowOpr.actualbcAmountOpr = 0;
            rowOpr.actualtcAmountOpr = 0;
            logger.logerror("Please select Expense Type");
            
        }/*else if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr =="EC008"  ){*/
            
            if(rowOpr.bcAmountOpr =="" || rowOpr.bcAmountOpr == null || rowOpr.bcAmountOpr == undefined || rowOpr.bcAmountOpr =="0"){
                rowOpr.bcAmountOpr = 0;
            }
            
            if (!isNaN(tcAmountOpr)) {
                if (parseFloat(rowOpr.exchangeRateOpr) != 0 && rowOpr.exchangeRateOpr != "" && !isNaN(rowOpr.exchangeRateOpr)) {
    
                    var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
                    var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;
    
                    var bcAmtOpr = parseFloat(tcAmountOpr) / rowOpr.exchangeRateOpr;
    
                    if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr =="EC008" || rowOpr.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019" ){
                        if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                            
                            row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                            
                        } else if(rowOpr.expenseTypeOpr !="EC008"){
                           if(row.expenseTypeOpr =="EC012" && port.includes("CNDCB") ){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               //$scope.calTaxAmountOpr(row);
                              
                           }else{

                               if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                       || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                                   
                               }else{
                                   if (bcAmtOpr > totalPerAmtOpr) {
                                       if ($scope.voyagecount == "false") {
                   
                                           logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                           rowOpr.actualtcAmountOpr = ""
                                       } else {
                                           rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                           $scope.calTaxAmountOpr(rowOpr);
                                       }
                                   } else if (bcAmtOpr < totalPerAmtOpr) {
                                       if ($scope.voyagecount == "false" && (rowOpr.expenseTypeOpr != "EC020")) {
                   
                                           logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                           rowOpr.actualtcAmountOpr = ""
                                       } else {
                                           rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                           $scope.calTaxAmountOpr(rowOpr);
                                       }
                                   }
                   
                                   else {
                                       
                                       if(rowOpr.expenseTypeOpr != "EC020"){
                                           
                                           rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                           $scope.calTaxAmountOpr(rowOpr);
                                           
                                           }else{
                                               
                                               if(bcAmtOpr > parseFloat(rowOpr.bcAmountOpr) && $scope.voyagecount == "false"){
                                                   
                                                   logger.logError("Actual BC Amount should not greater than BC amount")
                                                   rowOpr.actualtcAmountOpr = ""
                                                      
                                                   
                                                   
                                               }else{
                                                   
                                                   rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                                   $scope.calTaxAmountOpr(rowOpr);
                                                   
                                               }
                                               
                                               
                                           }
                                   }
                                       
                               }
                       }
                       
                           }else{
                           
                           if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                   || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               
                           } else if($scope.agencyJob.supplierCode != 'VSIM0006'){
                               
                               if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                       || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                                   
                               }else{
                                   if (bcAmtOpr > totalPerAmtOpr) {
                                       if ($scope.voyagecount == "false") {
                   
                                           logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                           rowOpr.actualtcAmountOpr = ""
                                       } else {
                                           rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                           $scope.calTaxAmountOpr(rowOpr);
                                       }
                                   } else if (bcAmtOpr < totalPerAmtOpr) {
                                       if ($scope.voyagecount == "false") {
                   
                                           logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                           rowOpr.actualtcAmountOpr = ""
                                       } else {
                                           rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                           $scope.calTaxAmountOpr(rowOpr);
                                       }
                                   }
                                     
                               }

                          }
                           
                           else {
                               
                               rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                               $scope.calTaxAmountOpr(rowOpr);
                           }
                           
                       }
                        
                    }else {
                        
                        rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                        $scope.calTaxAmountOpr(rowOpr);
                    }
                } else {
                    rowOpr.actualbcAmountOpr = 0;
                    rowOpr.actualtcAmountOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
                }
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
    
            } else {
                rowOpr.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        /*}*/

    }
    
    
   // EC003 = THC
  // EC008 = Slot
   // EC009 = T/S THC
    // for less then 10% validation
    $scope.actualamountCalculationTCTableCondOpr = function(tcAmount, index, row) {

        if (row.expenseTypeOpr == "" || row.expenseTypeOpr == null || row.expenseTypeOpr == undefined) {
            row.actualbcAmountOpr = 0;
            row.actualtcAmountOpr = 0;
            logger.logerror("Please select Expense Type");
            
        }/*
             * else if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr
             * =="EC008" ){
             */
            
            if(row.bcAmountOpr =="" || row.bcAmountOpr == null || row.bcAmountOpr == undefined || row.bcAmountOpr =="0"){
                row.bcAmountOpr = 0;
            }
            
            if (!isNaN(tcAmount) && tcAmount != 0) {
                if (parseFloat(row.exchangeRateOpr) != 0 && row.exchangeRateOpr != "" && !isNaN(row.exchangeRateOpr)) {
                    row.select = true;
                    var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRateOpr) * 100) / 100;

                    var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
                    var port = $scope.agencyJob.portCode;

                    if((row.expenseTypeOpr == "EC003" && port.includes("PSA") ) || (row.expenseTypeOpr == "EC018" && port.includes("PSA") )){
                        var PerAmt = (parseFloat(row.bcAmountOpr) )
                        var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;   
                    }else{
                        var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                        var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;   
                    }
                    

                    var bcAmt = parseFloat(tcAmount) / row.exchangeRateOpr;
         //           var port = $scope.agencyJob.portCode;
                    
                    if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr =="EC008"  || row.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013" || row.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019" ){
                        if(row.expenseTypeOpr !="EC008" ){
                            
                            if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                    || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                                
                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                
                            } else if((row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013") && (port.includes("CNDCB")|| port.includes("CNNGB") || 
                                   port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO") || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK")) ){
                                
                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                //$scope.calTaxAmountOpr(row);
                                
                               
                            }else if((row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013" || row.expenseTypeOpr =="EC015") && port.includes("KRPUS") ){
                                
                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               
                            }else{
                                
                                if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                                    
                                }else{
                                    if (bcAmt > totalPerAmt) {
                                        
                                        logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                        row.actualtcAmountOpr = ""
                                            row.select = false;
            
                                    } else if (bcAmt < totalPerAmtless) {
            
                                        if (row.expenseTypeOpr != "EC020"){
                                        logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                        row.actualtcAmountOpr = ""
                                            row.select = false;
                                        }else{
                                            row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                            $scope.calTaxAmountOpr(row);
                                        }
            
                                    } else {
            
                                        
                                        if(row.expenseTypeOpr != "EC020"){
                                            
                                            row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                            $scope.calTaxAmountOpr(row);
                                            
                                            }else{
                                                
                                                if( parseFloat(bcAmt).toFixed(2) > parseFloat(row.bcAmountOpr)){
                                                    
                                                    logger.logError("Actual BC Amount should not greater than BC amount")
                                                    row.actualtcAmountOpr = ""
                                                        row.select = false;  
                                                    
                                                    
                                                }else{
                                                    
                                                    row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                                    $scope.calTaxAmountOpr(row); 
                                                    
                                                }
                                                
                                                
                                            }
                                    }
                                   
                                }
                                }
                            
                        
                    
                        }else{
                            if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                    || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                                
                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                
                            } else if($scope.agencyJob.supplierCode != 'VSIM0006'){
                                
                                if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                                    
                                }else{
                                    if (bcAmt > totalPerAmt) {

                                        logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                        row.actualtcAmountOpr = "";
                                        row.select = false;

                                    } else if (bcAmt < totalPerAmtless) {

                                        logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                        row.actualtcAmountOpr = "";
                                        row.select = false;

                                    } else {

                                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                        $scope.calTaxAmountOpr(row);
                                    }
                                
                                
                                
                                  
                                }

                               }else{
                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                $scope.calTaxAmountOpr(row);
                            }
                           
                        }
                    
                    }else{
                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                        $scope.calTaxAmountOpr(row);
                    }
                } else {
                    row.actualbcAmountOpr = 0;
                    row.actualtcAmountOpr = 0;
                    $scope.calTaxAmountOpr(row);
                    logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
                }
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);

            } else {
                row.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(row);
                if (row.actualbcAmountOpr != 0) {
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }
            }
        /* } */
        
    }

 
    $scope.actualamountCalculationBCTableOpr = function(bcAmountOpr, index, rowOpr) {

        if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr =="EC008" || rowOpr.expenseTypeOpr =="EC009" || rowOpr.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019"){
         // if($scope.agencyJob.agent != 'VSIM0006' &&
            // rowOpr.expenseTypeOpr !="EC008"){

            
            if (rowOpr.actualbcAmountOpr != "" && !isNaN(rowOpr.actualbcAmountOpr)) {
                if (parseFloat(rowOpr.actualtcAmountOpr) != 0 && rowOpr.actualtcAmountOpr != "" && !isNaN(rowOpr.actualtcAmountOpr)) {
                    rowOpr.exchangeRateOpr = (parseFloat(rowOpr.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                    $scope.calTaxAmountOpr(rowOpr);
                    
                    var port = $scope.agencyJob.portCode;

                    if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                            || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                        var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) ) 
                        var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;
                        
                    }else{
                        var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
                        var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;  
                    }
    
    
                    if (bcAmountOpr > totalPerAmtOpr) {
                        if ($scope.voyagecount == "false") {
    
                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            rowOpr.actualbcAmountOpr = ""
                        }
                    } else if (bcAmountOpr < totalPerAmtOpr) {
                        if ($scope.voyagecount == "false") {
    
                            if(rowOpr.expenseTypeOpr != "EC020"){
                            logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                            rowOpr.actualbcAmountOpr = ""
                            }
                        }
                    }else{
                        if(rowOpr.expenseTypeOpr == "EC020"){
                            if ($scope.voyagecount == "false") {
                                
                                if(bcAmountOpr>parseFloat(rowOpr.bcAmountOpr))
                                
                                logger.logError("Actual BC Amount should not greater than BC amount")
                                rowOpr.actualbcAmountOpr = ""
                            }
                            }
                            
                            
                        }

    
                } else {
                    rowOpr.actualbcAmountOpr = 0;
                    rowOpr.exchangeRateOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }
    
                $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
    
            } else {
                rowOpr.actualtcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the BC Amount in Row" + (index + 1));
            }
        }
        
    }
    
    
    $scope.actualamountCalculationBCTableCondOpr = function(bcAmountOpr, index, row) {
        
        if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr =="EC008" || row.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC014" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019"){
            
           // if($scope.agencyJob.agent != 'VSIM0006' &&
            // row.expenseTypeOpr !="EC008"){

        
            if (bcAmountOpr != 0) {
                if (row.actualbcAmountOpr != "" && !isNaN(row.actualbcAmountOpr) && parseFloat(row.actualbcAmountOpr) != 0) {
                   // if (parseFloat(row.actualtcAmountOpr) != 0 && row.actualtcAmountOpr != "" && !isNaN(row.actualtcAmountOpr)) {
                        
                    var tcAmt = Math.floor((parseFloat(bcAmountOpr) * row.exchangeRateOpr) * 100) / 100;
                    row.actualtcAmountOpr = parseFloat(tcAmt).toFixed(2);
                      //  row.exchangeRateOpr = (parseFloat(row.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                        $scope.calTaxAmountOpr(row);
                        row.select = true;
                        var port = $scope.agencyJob.portCode;
                        
                        if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                            var PerAmt = (parseFloat(row.bcAmountOpr)) 
                            var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
        
                            var PerAmt = (parseFloat(row.bcAmountOpr)) 
                            var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;
                            
                        }else{
                            var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                            var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
        
                            var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                            var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;   
                        }
    
                      
                        
                       
    
                            if (bcAmountOpr > totalPerAmt) {
                                if ($scope.voyagecount == "false") {
    
                                    logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                    row.actualbcAmountOpr = ""
                                }
                            } else if (bcAmountOpr < totalPerAmtless) {
                                if(row.expenseTypeOpr != "EC020"){
                                logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                row.actualbcAmountOpr = ""
                            }
                            }else{
                                if(row.expenseTypeOpr == "EC020"){
                                    if ($scope.voyagecount == "false") {
                                        
                                        if(bcAmountOpr>parseFloat(row.bcAmountOpr))
                                        
                                        logger.logError("Actual BC Amount should not greater than BC amount")
                                        row.actualbcAmountOpr = ""
                                    }
                                    }
                                    
                                    
                                }

                    /*} else {
                        row.actualbcAmountOpr = 0;
                        row.exchangeRateOpr = 0;
                        $scope.calTaxAmountOpr(row);
                        logger.logError("Please enter the TC Amount in Row" + (index + 1));
                    }*/
    
                    $scope.calculateTotalAmountOpr($scope.agencyJob.operationtables);
    
                }
            } else {
              //  row.actualtcAmountOpr = 0;
                $scope.calTaxAmountOpr(row);
                logger.logError("Please enter the BC Amount in Row" + (index + 1));
            }
            }
        
    }
    
    //

    $scope.actualamountCalculationBCTable = function(bcAmount, index, row) {

        if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount)) {
   //         if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
                console.log("test");
                var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
                row.actualtcAmount =  parseFloat(tcAmt).toFixed(2);
                //row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                $scope.calTaxAmount(row);
                
                var port = $scope.agencyJob.portCode;
                
                if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK")){
                    
                    var PerAmt = (parseFloat(row.bcAmount))
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt; 
                }else{
                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;  
                }

                

                
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")) )
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
                    $scope.calTaxAmount(row);
 }else{
                    
                    if (bcAmount > totalPerAmt) {
                        if ($scope.voyagecount == "false") {

                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            row.actualbcAmount = ""
                        }
                    }
                }
                
                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            /*} else {
                row.actualbcAmount = 0;
                row.exchangeRate = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.agencyJob.credittables);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }*/

            // if(!isNaN($scope.agencyJob.totalActualBCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.agencyJob.totalActualBCAmount).toFixed(2);
            //                     
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(bcAmount) ;
            //                     
            // $scope.agencyJob.totalActualBCAmount = totalAmt;
            // }
            // else{
            //                     
            // $scope.agencyJob.totalActualBCAmount =
            // row.actualbcAmount;
            // }

            $scope.calculateTotalAmount($scope.agencyJob.credittables);

        } else {
            //row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            //logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }

    // for less then 10% condition
    $scope.actualamountCalculationBCTableCond = function(bcAmount, index, row) {
        if (bcAmount != 0) {
            if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount) && parseFloat(row.actualbcAmount) != 0) {
   //             if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
                    console.log("test");
                    var tcAmt = Math.floor((parseFloat(bcAmount) * row.exchangeRate) * 100) / 100;
                    row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
                   // row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                    $scope.calTaxAmount(row);
                    row.select = true;
                    var port = $scope.agencyJob.portCode;
                    
                    if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                            || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK")){
                        
                        var PerAmt = (parseFloat(row.bcAmount))
                        var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                        var PerAmt = (parseFloat(row.bcAmount))
                        var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;
                    }else{
                        var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                        var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                        var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                        var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;  
                    }

                    

                    
                    if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")))  
                            || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                            || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                        
                        row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
                        $scope.calTaxAmount(row);
                    }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                        
                        row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
                        $scope.calTaxAmount(row);

                       
                    }else{
                        if (bcAmount > totalPerAmt) {
                            if ($scope.voyagecount == "false") {

                                logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                row.actualbcAmount = ""
                            }
                        } else if (bcAmount < totalPerAmtless) {

                            
                            if((port.includes("ADANI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
                                
                                
                                
                            }else{
                                
                                /* if ($scope.voyagecount == "false"){ */
                                logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                row.actualbcAmount = ""
                                /* } */
                            }
                            

                        }
                    }
                   

                    // $scope.calculateTotalAmount($scope.agencyJob.credittables);
                /*} else {
                    row.actualbcAmount = 0;
                    row.exchangeRate = 0;
                    $scope.calTaxAmount(row);
                    // $scope.calculateTotalAmount($scope.agencyJob.credittables);
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }*/

                // if(!isNaN($scope.agencyJob.totalActualBCAmount))
                // {
                // var beforeAmount=
                // parseFloat($scope.agencyJob.totalActualBCAmount).toFixed(2);
                //                     
                // var totalAmt = parseFloat(beforeAmount) +
                // parseFloat(bcAmount) ;
                //                     
                // $scope.agencyJob.totalActualBCAmount = totalAmt;
                // }
                // else{
                //                     
                // $scope.agencyJob.totalActualBCAmount =
                // row.actualbcAmount;
                // }

                $scope.calculateTotalAmount($scope.agencyJob.credittables);

            }
        } else {
           // row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.agencyJob.credittables);
            //logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }

    

    
    $scope.calTaxAmountOpr = function(rowOpr) {
        
        if ($scope.isGST == true) {
            if (rowOpr.isInterStateOpr == true) {
                $scope.calInterStateGSTAmountOpr(rowOpr);
            } else {
                $scope.calIntraStateGSTAmountOpr(rowOpr);
            }
        } else {
            $scope.calServiceTaxAmountOpr(rowOpr);
        }
    }
    
    $scope.calInterStateGSTAmountOpr = function(rowOpr) {
        
        // alert($scope.agencyJob.indiaPort);alert(row.chkIndTax);
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.iGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.iGSTPerc) / 100).toFixed(2);
                } else {
                    rowOpr.iGSTOpr = 0;
                }
            } else {
                rowOpr.iGSTOpr = 0;
            }
        } else {
            rowOpr.iGSTOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.iGSTOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if ($scope.agencyJob.exchangeRate > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.agencyJob.exchangeRate).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }

    $scope.calIntraStateGSTAmountOpr = function(rowOpr) {
        
        // alert($scope.agencyJob.indiaPort);alert(row.chkIndTax);
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.sGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.sGSTPerc) / 100).toFixed(2);
                    rowOpr.cGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.cGSTPerc) / 100).toFixed(2);
                } else {
                    rowOpr.sGSTOpr = 0;
                    rowOpr.cGSTOpr = 0;
                }
            } else {
                rowOpr.sGSTOpr = 0;
                rowOpr.cGSTOpr = 0;
            }
        } else {
            rowOpr.sGSTOpr = 0;
            rowOpr.cGSTOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.sGSTOpr) + parseFloat(rowOpr.cGSTOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if ($scope.agencyJob.exchangeRate > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.agencyJob.exchangeRate).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }

    $scope.calServiceTaxAmountOpr = function(rowOpr) {
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.agencyJob.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.serviceTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.serviceTaxPercOpr) / 100).toFixed(2);
                    rowOpr.swachhBharatTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.swachhBharatTaxPercOpr) / 100).toFixed(2);
                    rowOpr.krishiKalyanTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.krishiKalyanTaxPercOpr) / 100).toFixed(2);
                } else {
                    rowOpr.serviceTaxOpr = 0;
                    rowOpr.swachhBharatTaxOpr = 0;
                    rowOpr.krishiKalyanTaxOpr = 0;
                }
            } else {

                rowOpr.serviceTaxOpr = 0;
                rowOpr.swachhBharatTaxOpr = 0;
                rowOpr.krishiKalyanTaxOpr = 0;
            }
        } else {
            rowOpr.serviceTaxOpr = 0;
            rowOpr.swachhBharatTaxOpr = 0;
            rowOpr.krishiKalyanTaxOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.serviceTaxOpr) + parseFloat(rowOpr.swachhBharatTaxOpr) + parseFloat(rowOpr.krishiKalyanTaxOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if (rowOpr.exchangeRateOpr > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / rowOpr.exchangeRateOpr).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }
    
 
   /*
     * $scope.uploadfile = function() {  console.log("testing")
     * 
     * if ($scope.files.length > 0) {
     * 
     * angular.forEach($scope.files, function(files, index) { $.ajax({ type :
     * "POST", url : "app/agencyJob/saveuploadfile", data :
     * frmData, contentType : false, processData : false, success :
     * function(result) { } }); });
     *  } logger.logSuccess("Updated Succesfully!");
     * $location.path('/transaction/accountpayables/agencyJobt/list');
     * else { logger.logError("Can't Update"); }
     * 
     *  }
     */
 
    
    $scope.updateuploadfile = function() {
        console.log("updateuploadfile");
        

        if ($scope.isEdit == "true") {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/agencyJob/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    logger.logSuccess("Upload file Updated Succesfully!");
                    $location.path('/transaction/accountpayables/agencyJobt/list');
        } 

    };
    
    
    $scope.changedExrate= function(exchangeRate){
        
        var exchangeRate=parseFloat($scope.agencyJob.exchangeRate)
        
        for(var i=0 ;i<$scope.agencyJob.credittables.length ;i++){      
               
            if($scope.agencyJob.credittables[i].actualtcAmount > 0){
                
            }else{
                $scope.agencyJob.credittables[i].exchangeRate = exchangeRate;
            }
            
        }
        
        for(var j=0 ;j<$scope.agencyJob.operationtables.length ;j++){
            
            if($scope.agencyJob.operationtables[j].actualtcAmountOpr > 0){
                
            }else{
                $scope.agencyJob.operationtables[j].exchangeRateOpr = exchangeRate;
            }
        }
               
       }
  
});


app.controller('debitNoteViewCtrl', function($scope, $state, $http, ngDialog, logger, debitNoteNo, $injector, sharedProperties, toaster, $rootScope,validationService,$location) {
    $scope.debitNoteTable = false;
    
    var debitNoteNo = debitNoteNo;
    if(debitNoteNo != null && debitNoteNo != undefined){
    $scope.viewDr=true;
    
    $http.get('app/debitnote/getDebitNoteForview?debitNoteNo=' + debitNoteNo).success(function(data) {
        $scope.DebitNoteMasterData = data;
        $scope.DebitNoteMasterData.debittables = data.debittables;
        console.log("$scope.DebitNoteMasterData::::::VIEW DATA:::::::::::::::;");
        console.log($scope.DebitNoteMasterData);
        
        var drDtlRowDatas = $scope.DebitNoteMasterData.debittables;
        var bcAmt=0,tcAmt=0;
        $scope.debitnoteDtlTotalAmt={ totalBCAmount:0.0, totalTCAmount:0.0 }
        angular.forEach(drDtlRowDatas, function (item, key) {
            bcAmt += parseFloat(drDtlRowDatas[key].bcAmount);
            tcAmt += parseFloat(drDtlRowDatas[key].tcAmount);
            $scope.debitnoteDtlTotalAmt.totalBCAmount=bcAmt.toFixed(2);
            $scope.debitnoteDtlTotalAmt.totalTCAmount=tcAmt.toFixed(2);
         });
        
    }).error(function(data) {
        logger.logError("Unable to Get Data");
    });
    }
    
//    var debitNoteNo1 = $location.search().debitNoteNo1;
//   if(debitNoteNo1 != null && debitNoteNo1 != undefined){
//    $scope.viewDr=true;
//    $http.get('app/debitnote/getDebitNoteForview?debitNoteNo=' + debitNoteNo1).success(function(data) {
//        $scope.debitNoteTable = true;
//        $scope.DebitNoteMasterData = data;
//        console.log("$scope.DebitNoteMasterData::::::VIEW DATA:::::::::::::::;");
//        console.log($scope.DebitNoteMasterData);
//        
//        var drDtlRowDatas = $scope.DebitNoteMasterData.debittables;
//        var bcAmt=0,tcAmt=0;
//        $scope.debitnoteDtlTotalAmt={ totalBCAmount:0.0, totalTCAmount:0.0 }
//        angular.forEach(drDtlRowDatas, function (item, key) {
//            bcAmt += parseFloat(drDtlRowDatas[key].tcAmount);
//            tcAmt += parseFloat(drDtlRowDatas[key].bcAmount);
//            $scope.debitnoteDtlTotalAmt.totalBCAmount=bcAmt.toFixed(2);
//            $scope.debitnoteDtlTotalAmt.totalTCAmount=tcAmt.toFixed(2);
//         });
//        
//    }).error(function(data) {
//        logger.logError("Unable to Get Data");
//    });
//   }
    
    $scope.cancel = function() {
//        $location.path("/transaction/debitnote");
        ngDialog.close();
        $location.path('/transaction/accountpayables/agencyJobt/list');

    };

    $scope.cancel1 = function() {
//        $state.go('app.reports.finance.invoiceInformation');
        ngDialog.close();
        $location.path('/transaction/accountpayables/agencyJobt/list');

    };
    
    /**
     * print Debit Note
     */
    $scope.printDebitNoteDiv = function(debitNoteNo){
        var url = 'app/debitnote/print?debitNoteNo=' + debitNoteNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
});



app.controller('tableViewCtrl', function($scope,$http, $filter,logger){
    $scope.$watch('DebitNoteMasterData.debittables[trIndex].drdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if(newValue == '10080001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });
            }
            
            
            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }
            
         /*   else if(newValue == '20010001'){
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }*/
            
            else if(newValue == '10070001'){
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            }
            
            else if (newValue == '20010002') {
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });  
               
            }else if(newValue == '20010004'){

                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;                    
                    }).error(function(datas) {
                });   
            }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList = datas;
                    $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =true;
                    }).error(function(datas) {
                });   
            } else{
                $scope.DebitNoteMasterData.debittables[$scope.$index].subAccountCodeList=[];
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSubAccountCode =false;
            }
            
                $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
                $scope.DebitNoteMasterData.debittables[$scope.$index].attributeList=datas;
                if(newValue==oldValue){
                    $scope.isOnChange =false;
                }else{
                    $scope.isOnChange =true;
                }
                if(!$scope.viewDr || $scope.isOnChange){
                $scope.DebitNoteMasterData.debittables[$scope.$index].voyageCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].vesselCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].sectorCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].employeeCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].portSequence='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].departmentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].agentCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].countryCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].customerCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].supplierCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].designationCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].costCenter='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].companyCode='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityGO='';
                $scope.DebitNoteMasterData.debittables[$scope.$index].quantityFO='';
                }
                
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isService=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isLocation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=false;
                $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=false;
             
                angular.forEach($scope.DebitNoteMasterData.debittables[$scope.$index].attributeList, function(row, rowindex) {
                    if(row.attributeName == "Voyage"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVoyage=true;
                    }else if(row.attributeName == "Vessel"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isVessel=true;
                    }else if(row.attributeName == "Service"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isService=true;
                    }else if(row.attributeName == "Employee"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isEmployee=true;
                    }else if(row.attributeName == "Port"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPort=true;
                    }else if(row.attributeName == "Department"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDepartment=true;
                    }else if(row.attributeName == "Agent"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isAgent=true;
                    }else if(row.attributeName == "Location"){
                        $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isLocation=true;
                    }else if(row.attributeName == "Customer"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCustomer=true;
                    }else if(row.attributeName == "Supplier"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isSupplier=true;
                    }else if(row.attributeName == "Designation"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isDesignation=true;
                    }else if(row.attributeName == "Cost Center"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCostCenter=true;
                    }else if(row.attributeName == "Company"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isCompany=true;
                    }else if(row.attributeName == "Quantity (MT) GO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityGO=true;
                    }else if(row.attributeName == "Quantity (MT) FO"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isQuantityFO=true;
                    }else if(row.attributeName == "Port with Sequence"){
                        $scope.DebitNoteMasterData.debittables[$scope.$index].isPortSequence=true;
                    }
                    });
                }).error(function(datas) {
            });
        }
    });
});












app.controller('tableCtrl', function($scope, $http, $filter, logger , $rootScope, $timeout) {
//    alert(5);
    /*
     * $scope.$watch('disbursementAccount.credittables[trIndex].accountHeadCode',
     * function(newValue, oldValue) { if (newValue != '' && newValue !=
     * undefined) {
     * 
     * if(newValue == '10080001'){
     * $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
     * $scope.disbursementAccount.credittables[$scope.$index].subAccountCodeList =
     * datas;
     * $scope.disbursementAccount.credittables[$scope.$index].isSubAccountCode
     * =true; }).error(function(datas) { }); }else if(newValue == '20010001'){
     * $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
     * $scope.disbursementAccount.credittables[$scope.$index].subAccountCodeList =
     * datas;
     * $scope.disbursementAccount.credittables[$scope.$index].isSubAccountCode=true;
     * }).error(function(datas) { }); }else if(newValue == '10070001'){
     * $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
     * $scope.disbursementAccount.credittables[$scope.$index].subAccountCodeList =
     * datas;
     * $scope.disbursementAccount.credittables[$scope.$index].isSubAccountCode=true;
     * }).error(function(datas) { }); }else{
     * $scope.disbursementAccount.credittables[$scope.$index].subAccountCodeList=[];
     * $scope.disbursementAccount.credittables[$scope.$index].isSubAccountCode=false; }
     * 
     * $http.get('app/commonUtility/getAttributesList?accountCode='+newValue).success(function(datas) {
     * $scope.disbursementAccount.credittables[$scope.$index].attributeList=datas;
     * if(newValue==oldValue){ $scope.isOnChange =false; }else{
     * $scope.isOnChange =true; } if($scope.isEdit=="false" ||
     * $scope.isOnChange){
     * 
     * $scope.disbursementAccount.credittables[$scope.$index].voyageCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].vesselCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].sectorCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].employeeCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].portCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].portSequence='';
     * $scope.disbursementAccount.credittables[$scope.$index].departmentCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].agentCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].countryCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].customerCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].supplierCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].designationCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].costCenter=''; //
     * commented for inter-company transaction
     * $scope.disbursementAccount.credittables[$scope.$index].companyCode='';
     * $scope.disbursementAccount.credittables[$scope.$index].quantityGO='';
     * $scope.disbursementAccount.credittables[$scope.$index].quantityFO=''; }
     * 
     * $scope.disbursementAccount.credittables[$scope.$index].isVoyage=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isVessel=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isService=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isEmployee=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isPort=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isDepartment=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isAgent=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isLocation=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isCustomer=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isSupplier=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isDesignation=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isCostCenter=false; //
     * commented for inter-company transaction
     * $scope.disbursementAccount.credittables[$scope.$index].isCompany=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isQuantityGO=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isQuantityFO=false;
     * $scope.disbursementAccount.credittables[$scope.$index].isPortSequence=false;
     * 
     * angular.forEach($scope.disbursementAccount.credittables[$scope.$index].attributeList,
     * function(row, rowindex) { if(row.attributeName == "Voyage"){
     * $scope.disbursementAccount.credittables[$scope.$index].isVoyage=true;
     * }else if(row.attributeName == "Vessel"){
     * $scope.disbursementAccount.credittables[$scope.$index].isVessel=true;
     * }else if(row.attributeName == "Service"){
     * $scope.disbursementAccount.credittables[$scope.$index].isService=true;
     * }else if(row.attributeName == "Employee"){
     * $scope.disbursementAccount.credittables[$scope.$index].isEmployee=true;
     * }else if(row.attributeName == "Port"){
     * $scope.disbursementAccount.credittables[$scope.$index].isPort=true; }else
     * if(row.attributeName == "Department"){
     * $scope.disbursementAccount.credittables[$scope.$index].isDepartment=true;
     * }else if(row.attributeName == "Agent"){
     * $scope.disbursementAccount.credittables[$scope.$index].isAgent=true;
     * }else if(row.attributeName == "Location"){
     * $scope.disbursementAccount.credittables[$scope.$index].isLocation=true;
     * }else if(row.attributeName == "Customer"){
     * $scope.disbursementAccount.credittables[$scope.$index].isCustomer=true;
     * }else if(row.attributeName == "Supplier"){
     * $scope.disbursementAccount.credittables[$scope.$index].isSupplier=true;
     * }else if(row.attributeName == "Designation"){
     * $scope.disbursementAccount.credittables[$scope.$index].isDesignation=true;
     * }else if(row.attributeName == "Cost Center"){
     * $scope.disbursementAccount.credittables[$scope.$index].isCostCenter=true;
     * }else if(row.attributeName == "Company"){
     * $scope.disbursementAccount.credittables[$scope.$index].isCompany=true;
     * }else if(row.attributeName == "Quantity (MT) GO"){
     * $scope.disbursementAccount.credittables[$scope.$index].isQuantityGO=true;
     * }else if(row.attributeName == "Quantity (MT) FO"){
     * $scope.disbursementAccount.credittables[$scope.$index].isQuantityFO=true;
     * }else if(row.attributeName == "Port with Sequence"){
     * $scope.disbursementAccount.credittables[$scope.$index].isPortSequence=true; }
     * }); }).error(function(datas) { });
     * 
     * 
     * angular.forEach($scope.accountList, function(value, indexs) { if(newValue ==
     * value.accountHeadCode){
     * $scope.disbursementAccount.credittables[$scope.$index].currency=value.currency; //
     * get exchange rate for currency
     * $http.get('app/commonUtility/getExchangeRate?currencyCode='+value.currency).success(function(data) {
     * $scope.disbursementAccount.credittables[$scope.$index].exchangeRate=data;
     * }).error(function(data) { }); } }); }else{
     * $scope.disbursementAccount.credittables[$scope.$index].currency='';
     * $scope.disbursementAccount.credittables[$scope.$index].exchangeRate='';
     * $scope.disbursementAccount.credittables[$scope.$index].subAccountCodeList =
     * []; } });
     */

    /*
     * if (newValue != '' && newValue != undefined) {
     * angular.forEach($scope.disbursementAccount.operationtables,function(row,
     * index) { if(row.expenseType == 'EC005'){ if (oldValue != 'EC005' &&
     * $scope.$index == index) { document.getElementById("tcAmount"+index).value =
     * 0; document.getElementById("bcAmount"+index).value = 0; row.tcAmount =
     * 0;row.bcAmount = 0; } document.getElementById("tcAmount"+index).readOnly =
     * true; document.getElementById("bcAmount"+index).readOnly = true; }else{
     * document.getElementById("tcAmount"+index).readOnly = false;
     * document.getElementById("bcAmount"+index).readOnly = false; } }); }
     * 
     * $scope.calculateTotalAmount($scope.disbursementAccount.operationtables);
     */

    // alert("hi0000000000000")
    /*
     * $scope.$watch('disbursementAccount.supplierCode', function(newValue,
     * oldValue) { console.log("supplier watch");
     * 
     * 
     * if(newValue != ''){
     * $scope.disbursementAccount.operationtables[0].currencyOpr =
     * $scope.disbursementAccount.currencyCode
     * $scope.disbursementAccount.operationtables[0].exchangeRateOpr =
     * $scope.disbursementAccount.exchangeRate } });
     */

    

    // debit note number print ...........
    $scope.printdebitNote = function(debitNoteNumber){
        var url = 'app/debitnote/print?debitNoteNo=' + debitNoteNumber;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print(); 
    }  
  
    
    
    $scope.$watch('disbursementAccount.currencyCode', function(newValue, oldValue) {
        console.log("supplier watch");

        if (newValue != '') {
            $scope.disbursementAccount.operationtables[0].currencyOpr = newValue;
            $scope.disbursementAccount.operationtables[0].exchangeRateOpr = $scope.disbursementAccount.exchangeRate;

        }
    });

    $scope.chkIndTaxOpr = function(rowOpr) {
        // alert("hii");
        if (rowOpr.chkIndTaxOpr == 'N') {
            rowOpr.serviceTaxOpr = 0;
            rowOpr.swachhBharatTaxOpr = 0;
            rowOpr.krishiKalyanTaxOpr = 0;
            rowOpr.bcTaxOpr = 0;
            rowOpr.tcTaxOpr = 0;
            rowOpr.isInterStateOpr = false;
            rowOpr.iGSTOpr = 0;
            rowOpr.sGSTOpr = 0;
            rowOpr.cGSTOpr = 0;
        } else {
            $scope.calTaxAmountOpr(rowOpr);
        }
        $scope.calculateAmtBCtoTCAllOpr();
    }

    $scope.calTaxAmountOpr = function(rowOpr) {
        
        if ($scope.isGST == true) {
            if (rowOpr.isInterStateOpr == true) {
                $scope.calInterStateGSTAmountOpr(rowOpr);
            } else {
                $scope.calIntraStateGSTAmountOpr(rowOpr);
            }
        } else {
            $scope.calServiceTaxAmountOpr(rowOpr);
        }
    }

    $scope.calculateAmtBCtoTCAllOpr = function() {
        
        angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {
            if (rowOpr.bcAmountOpr != "") {
                if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "" && !isNaN($scope.disbursementAccount.exchangeRate)) {
                    console.log("test");
                    if (rowOpr.isDiabled) {
                        rowOpr.tcAmountOpr = (rowOpr.exchangeRateOpr * parseFloat(rowOpr.bcAmountOpr)).toFixed(2);
                        $scope.calTaxAmountOpr(rowOpr);
                    }
                    // row.tcAmount =
                    // (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
                    // $scope.calTaxAmount(row);
                    $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
                } else {
                    // row.bcAmount =0;
                    rowOpr.tcAmountOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
                }

            } else {
                rowOpr.tcAmountOpr = 0;
                rowOpr.bcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
            }
        });
        $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    }

    $scope.calInterStateGSTAmountOpr = function(rowOpr) {
        
        // alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.iGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.iGSTPerc) / 100).toFixed(2);
                } else {
                    rowOpr.iGSTOpr = 0;
                }
            } else {
                rowOpr.iGSTOpr = 0;
            }
        } else {
            rowOpr.iGSTOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.iGSTOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if ($scope.disbursementAccount.exchangeRate > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }

    $scope.calIntraStateGSTAmountOpr = function(rowOpr) {
        
        // alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.sGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.sGSTPerc) / 100).toFixed(2);
                    rowOpr.cGSTOpr = ((rowOpr.actualtcAmountOpr * $scope.cGSTPerc) / 100).toFixed(2);
                } else {
                    rowOpr.sGSTOpr = 0;
                    rowOpr.cGSTOpr = 0;
                }
            } else {
                rowOpr.sGSTOpr = 0;
                rowOpr.cGSTOpr = 0;
            }
        } else {
            rowOpr.sGSTOpr = 0;
            rowOpr.cGSTOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.sGSTOpr) + parseFloat(rowOpr.cGSTOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if ($scope.disbursementAccount.exchangeRate > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / $scope.disbursementAccount.exchangeRate).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }

    $scope.calServiceTaxAmountOpr = function(rowOpr) {
        if (rowOpr.expenseOpr != "ED039" && rowOpr.chkIndTaxOpr == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (rowOpr.actualtcAmountOpr != '' && rowOpr.actualtcAmountOpr != 0) {
                    rowOpr.serviceTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.serviceTaxPercOpr) / 100).toFixed(2);
                    rowOpr.swachhBharatTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.swachhBharatTaxPercOpr) / 100).toFixed(2);
                    rowOpr.krishiKalyanTaxOpr = ((rowOpr.actualtcAmountOpr * $scope.krishiKalyanTaxPercOpr) / 100).toFixed(2);
                } else {
                    rowOpr.serviceTaxOpr = 0;
                    rowOpr.swachhBharatTaxOpr = 0;
                    rowOpr.krishiKalyanTaxOpr = 0;
                }
            } else {

                rowOpr.serviceTaxOpr = 0;
                rowOpr.swachhBharatTaxOpr = 0;
                rowOpr.krishiKalyanTaxOpr = 0;
            }
        } else {
            rowOpr.serviceTaxOpr = 0;
            rowOpr.swachhBharatTaxOpr = 0;
            rowOpr.krishiKalyanTaxOpr = 0;
        }
        var tcTaxValOpr = (parseFloat(rowOpr.serviceTaxOpr) + parseFloat(rowOpr.swachhBharatTaxOpr) + parseFloat(rowOpr.krishiKalyanTaxOpr)).toFixed(2);
        rowOpr.tcTaxOpr = tcTaxValOpr;
        if (rowOpr.exchangeRateOpr > 0) {
            rowOpr.bcTaxOpr = (tcTaxValOpr / rowOpr.exchangeRateOpr).toFixed(2);
        } else {
            rowOpr.bcTaxOpr = 0;
        }
    }
    

    $rootScope.aaa =true;

    $scope.$watchCollection('[disbursementAccount.operationtables[trIndex].expenseTypeOpr,disbursementAccount.voyageNo,disbursementAccount.portCode,disbursementAccount.supplierCode,disbursementAccount.companyCode,disbursementAccount.slotAccCode]', function(newVal, oldVal) {

        console.log("Expense Operator");
        console.log($scope.disbursementAccount.operationtables[$scope.$index]);
        console.log($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr);
        $http.post('app/agencyJob/getdisbursementExpList', $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr).success(function(datas) {
            console.log("expense list");
            console.log(datas);
            $scope.expenseListOpr = datas.portExpList;
            console.log($scope.disbursementAccount.companyCode);

            $http.get('app/agencyJob/getOprExpenses?expenseTypeOpr=' + $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr + '&voyageNo=' + $scope.disbursementAccount.voyageNo + '&portCode=' + $scope.disbursementAccount.portCode + '&supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode + '&slotAccCode=' + $scope.disbursementAccount.slotAccCode).success(function(resultBean) {
                
                if ($scope.isEdit == "false") {

                    if ($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC001') {

                        $scope.isExpSelOpr = false;
                        $scope.isExpTextOpr = true

                    } else {

                        $scope.isExpSelOpr = true;
                        $scope.isExpTextOpr = false
                    }

                }

                console.log(resultBean);
                if (resultBean.success == true) {
                    
                   if($rootScope.view != true){

                    if($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC010'){
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 0;
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 0;
                    }
                    
                    if($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC003' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC018'){
                        $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                        $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            var tcAmt = 0;
                            if(parseFloat($scope.disbursementAccount.exchangeRate).toFixed(2) == 1.00){
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                            }else{
                                tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = tcAmt;
                            }
                           
                            
                            $scope.totalAmountCalculationOprTotal();
                           
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }else if($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC012' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC013' || 
                            $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC014' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC015' 
                          || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC016' || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC017' 
                              || $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC019'){
                        if(resultBean.disbursementAccountingDetailBean != null){
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                        }
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = tcAmt;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }
                    else if( $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC011'){
                        
                        if (resultBean.disbursementAcctBean.sailedDate!=undefined && resultBean.disbursementAcctBean.sailedDate !=null &&
                                resultBean.disbursementAcctBean.sailedDate!=''){
                        var today1= "01/01/2021";
                        var dayDiff = moment(today1, "DD/MM/YYYY").diff(moment(resultBean.disbursementAcctBean.sailedDate, "DD/MM/YYYY"),'day');
                        }else{
                            var today1= "01/01/2021";
                            var dayDiff = moment(today1, "DD/MM/YYYY").diff(moment($scope.disbursementAccount.arrivalDate, "DD/MM/YYYY"),'day');
                        }
                        
                        if(resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined){
                            
                            if(dayDiff<=0){
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 885;
                            if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                                var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
                                $scope.totalAmountCalculationOprTotal();
                            } else {
                                $scope.disbursementAccount.exchangeRate = 1.0;
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr =  885;
                                $scope.totalAmountCalculationOprTotal();
                            }
                            }else{
                                
                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = 590;
                                if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                                    var bcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
                                    $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = bcAmt;
                                    $scope.totalAmountCalculationOprTotal();
                                } else {
                                    $scope.disbursementAccount.exchangeRate = 1.0;
                                    $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr =  590;
                                    $scope.totalAmountCalculationOprTotal();
                                }  
                                
                            }
                        }else{
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                                var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                                $scope.totalAmountCalculationOprTotal();
                            } else {
                                $scope.disbursementAccount.exchangeRate = 1.0;
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                                $scope.totalAmountCalculationOprTotal();
                            }
                        }
                        
                    }
                    
                else if( $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC020'){
                        
                        if(resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined){
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 250;
                            if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                                var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                                $scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr=$scope.disbursementAccount.exchangeRate;
                                $scope.totalAmountCalculationOprTotal();
                            } else {
                                $scope.disbursementAccount.exchangeRate = 1.0;
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr =  250;
                                $scope.totalAmountCalculationOprTotal();
                            }
                        }else{
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                                var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                                $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                                $scope.totalAmountCalculationOprTotal();
                            } else {
                                $scope.disbursementAccount.exchangeRate = 1.0;
                                $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                                $scope.totalAmountCalculationOprTotal();
                            }
                        }
                        
                    }
                    
                else if( $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC021'){
                    
                    if(resultBean.disbursementAccountingDetailBean.tcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.tcAmountOpr != undefined){
                        $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 100;
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {

                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr=$scope.disbursementAccount.exchangeRate;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = 100;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }else{
                        $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }
                    
                }
                else if( $scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr == 'EC022'){
                    
                    if(resultBean.disbursementAccountingDetailBean.bcAmountOpr > 0 && resultBean.disbursementAccountingDetailBean.bcAmountOpr != undefined){
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.disbursementAccount.operationtables[$scope.$index].exchangeRateOpr=$scope.disbursementAccount.exchangeRate;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.bcAmountOpr;
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }else{
                        /*$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            $scope.totalAmountCalculationOprTotal();
                        }*/
                    }
                    
                }  
                    
                    
                    else{
                        if(resultBean.disbursementAccountingDetailBean != null){
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                        }
                        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                            var tcAmt = (parseFloat($scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr) * $scope.disbursementAccount.exchangeRate).toFixed(2);
                            $scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr = tcAmt;
                            $scope.totalAmountCalculationOprTotal();
                        } else {
                            $scope.disbursementAccount.exchangeRate = 1.0;
                            $scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr = resultBean.disbursementAccountingDetailBean.tcAmountOpr;
                            $scope.totalAmountCalculationOprTotal();
                        }
                    }
                    
                    
          //          $scope.getTcAmt(disbursementAccount.operationtables);
                   console.log("Flag ::::::: "+$scope.oprList);

                    $scope.totalAmountCalculationOprTotal = function() {
                        
                        var crDtlRowDatas = $scope.disbursementAccount.operationtables;
                        var bcAmt = 0, tcAmt = 0;
                        angular.forEach(crDtlRowDatas, function(item, key) {
                            bcAmt += parseFloat(crDtlRowDatas[key].$scope.disbursementAccount.operationtables[$scope.$index].bcAmountOpr);
                            tcAmt += parseFloat(crDtlRowDatas[key].actualtcAmountOpr.$scope.disbursementAccount.operationtables[$scope.$index].tcAmountOpr);
                            $scope.disbursementAccount.totalTCAmountOpr = bcAmt.toFixed(2);
                            $scope.disbursementAccount.totalBCAmountOpr = tcAmt.toFixed(2);

                        });

                    }
                    
                    
                    //$scope.removeEmptyCost($scope.disbursementAccount.operationtables[$scope.$index].expenseTypeOpr);
                }
                
              }      
              /*  $scope.oprList = false;
                for(var i=0;$scope.disbursementAccount.operationtables.length>i;i++){
                    if($scope.disbursementAccount.operationtables[i].tcAmountOpr>0){
                        $scope.oprList = true;  
                    }
                    
                }*/
                
                $scope.getOprCheck();
            }).error(function(resultBean) {
            });

        });
    });
    
    
    $scope.getOprCheck=function(){
        var count=0;
        angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {
                var check = row.tcAmountOpr;
                if ((check > 0 && check != undefined && check != '') || (row.expenseTypeOpr=='EC010')) {
                    count++;
                    
                }
               
        });
        ;
        if(count>0){
           // $('#loading-bar-spinner').hide();
            $rootScope.aaa = true;  
        }else{
           // $('#loading-bar-spinner').hide();
            $rootScope.aaa = false;  
        }
    }
    
    
    /*$scope.getTcAmt=function(operationtables){
        $scope.oprList = false;
        angular.forEach(operationtables, function(row, index) {
                var check = row.tcAmountOpr;
                if (check > 0 && check != undefined && check != '') {
                    $scope.oprList = true;
                }
                $('#loading-bar-spinner').hide();
        });   
    }*/

    /*
     * $scope.$watch('disbursementAccount.operationtables[trIndex].expenseTypeOpr',
     * function(newValue, oldValue) {
     * 
     * if (newValue != '' && newValue != undefined) {
     * $http.post('app/agencyJob/getdisbursementExpList',newValue).success(function(datas) {
     * console.log("expense list"); console.log(datas); $scope.expenseList =
     * datas.portExpList;
     * 
     * 
     * if($scope.isEdit=="false"){
     * 
     * if(newValue=='EC001'){
     * 
     * 
     * if($scope.disbursementAccount.companyCode=='C0001'){
     * 
     * $scope.isExpSel=false; $scope.isExpText=true } else{
     * 
     * $scope.isExpSel=true; $scope.isExpText=false } } else{
     * 
     * $scope.isExpSel=true; $scope.isExpText=false } }
     * 
     * 
     * }).error(function(data) { }); }else{
     * $scope.disbursementAccount.operationtables[$scope.$index].vesselCode='';
     * $scope.disbursementAccount.operationtables[$scope.$index].sectorCode=''; }
     * 
     * 
     * 
     * $scope.calculateTotalAmount($scope.disbursementAccount.operationtables);
     * });
     */

    $scope.$watch('disbursementAccount.credittables[trIndex].expenseType', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            $http.post('app/agencyJob/getdisbursementExpList', newValue).success(function(datas) {
                console.log("expense list");
                console.log(datas);
                $scope.expenseList = datas.portExpList;

                if ($scope.isEdit == "false") {

                    if (newValue == 'EC001') {

                        $scope.isExpSel = false;
                        $scope.isExpText = true

                    } else {

                        $scope.isExpSel = true;
                        $scope.isExpText = false
                    }

                } else {

                    if (newValue == 'EC001') {

                        $scope.isExpSel = false;
                        $scope.isExpText = true

                    } else {

                        $scope.isExpSel = true;
                        $scope.isExpText = false
                    }
                }

            }).error(function(data) {
            });
        } else {
            $scope.disbursementAccount.credittables[$scope.$index].vesselCode = '';
            $scope.disbursementAccount.credittables[$scope.$index].sectorCode = '';
        }

        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
                if (row.expenseType == 'EC005') {
                    if (oldValue != 'EC005' && $scope.$index == index) {
                        document.getElementById("tcAmount" + index).value = 0;
                        document.getElementById("bcAmount" + index).value = 0;
                        row.tcAmount = 0;
                        row.bcAmount = 0;
                    }
                    document.getElementById("tcAmount" + index).readOnly = true;
                    document.getElementById("bcAmount" + index).readOnly = true;
                } else {
                    document.getElementById("tcAmount" + index).readOnly = false;
                    document.getElementById("bcAmount" + index).readOnly = false;
                }
            });
        }

        $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
    });
    $scope.isBoxCommision = false;
    $scope.$watch('disbursementAccount.credittables[trIndex].expense', function(newValue, oldValue) {

        angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
            
            if (!$scope.isBoxCommision) {
                if (row.expense == 'ED038') {
                    
                    $scope.isBoxCommision = true;
                }
            }

            if (row.expenseType != '' && row.expenseType != undefined) {
                if ((row.expenseType == 'EC005' && row.expense != 'ED038') && (row.expenseType == 'EC005' && row.expense != 'ED019')) {
                    if ((oldValue != 'ED038' && $scope.$index == index) && (oldValue != 'ED019' && $scope.$index == index)) {
                        /*
                         * document.getElementById("tcAmount" + index).value =
                         * 0; document.getElementById("bcAmount" + index).value =
                         * 0;
                         */
                        document.getElementById("tcAmount" + index).readOnly = false;
                        document.getElementById("bcAmount" + index).readOnly = false;
                        
                    }
                }
            }
        });
        console.log($scope.isBoxCommision);

    });

    /* Voyage On Change............... */

    /*$scope.$watch('disbursementAccount.credittables[trIndex].voyageCode',
            function(newValue, oldValue) { if (newValue != '' && newValue !=
                undefined) {

                angular.forEach($scope.voyageList, function(value, indexs) { if(newValue ==
                    value.voyageCode){
                    $scope.disbursementAccount.credittables[$scope.$index].vesselCode=value.vesselCode;
                    $scope.disbursementAccount.credittables[$scope.$index].sectorCode=value.sectorCode; }
                }); }else{
                    $scope.disbursementAccount.credittables[$scope.$index].vesselCode='';
                    $scope.disbursementAccount.credittables[$scope.$index].sectorCode=''; }
    });*/


    /*
     * $scope.$watch('disbursementAccount.credittables[trIndex].currency',
     * function(newValue, oldValue) { if (newValue != '' && newValue !=
     * undefined) {
     * $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
     * 
     * $scope.disbursementAccount.credittables[$scope.$index].exchangeRate=data;
     * $scope.bcAmtCalcChangeCurrency($scope.disbursementAccount.credittables[$scope.$index].tcAmount
     * ,data,$scope.$index)
     * $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
     * 
     * }).error(function(data) { }); } });
     */
});

app.controller('tableDisbursementCtrl', function($scope, $http, $filter, logger) {
});

/*
 * $scope.$watch('disbursementAccount.operationtables[trIndex].expenseTypeOpr',
 * function(newValue, oldValue) {
 * 
 * if (newValue != '' && newValue != undefined) {
 * $http.post('app/agencyJob/getdisbursementExpList',newValue).success(function(datas) {
 * console.log("expense list"); console.log(datas); $scope.expenseListOP =
 * datas.portExpList;
 * 
 * 
 * if($scope.isEdit=="false"){
 * 
 * if(newValue=='EC001'){
 * 
 * 
 * if($scope.disbursementAccount.companyCode=='C0001'){
 * 
 * $scope.isExpSel=false; $scope.isExpText=true } else{
 * 
 * $scope.isExpSel=true; $scope.isExpText=false } } else{
 * 
 * $scope.isExpSel=true; $scope.isExpText=false } }
 * 
 * 
 * }).error(function(data) { }); }else{
 * $scope.disbursementAccount.operationtables[$scope.$index].vesselCodeOpr='';
 * $scope.disbursementAccount.operationtables[$scope.$index].sectorCodeOpr=''; }
 * 
 * });
 */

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
};

// For mda to da prov Allocation
app.controller('mdaProvAllocation', function($scope, $rootScope, $http, $injector,
        $controller, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, $state,
        $stateParams, validationService, toaster, $window, disbursementService) {
    $scope.disbursementAccount = {
        disbursemnetCode : '',
        disdisbursemnetDate : '',
        companyCode : '',
        companyName : '',
        supplierName : '',
        supplierCode : '',
        vesselName : '',
        vesselCode : '',
        month : 0,
        year : 0,
        voyageNo : '',
        disbursementMode : 'F',
        portName : '',
        portCode : '',
        portSequence : 0,
        agentName : '',
        slotAccName : '',
        slotAccCode : 'BA1000',
        partyInvoiceNo : '',
        partyInvoiceDate : '',
        purchaseNo : '',
        dueDate : '',
        currencyCode : '',
        currencyName : '',
        exchangeRate : 0.0,
        amountLocal : 0.0,
        amountUsd : 0.0,
        description : '',
        arrivalDate : '',
        sailedDate : '',
        grt : 0,
        nrt : 0,
        status : '',
        createdBy : '',
        submittedBy : '',
        containerList : [],
        credittables : [],
        operationtables : [],
        delDtlIds : [],
        totalLocalAmount : 0.0,
        totalUsdAmount : 0.0,
        grandTotalLocalAmount : 0.0,
        grandTotalUsdAmount : 0.0,
        outBoundLaden : 0,
        outBoundEmpty : 0,
        inBoundLaden : 0,
        inBoundEmpty : 0,
        outBoundLaden40 : 0,
        outBoundEmpty40 : 0,
        inBoundLaden40 : 0,
        inBoundEmpty40 : 0,
        indiaPort : false,
        files : []

    };
    $scope.serviceTaxPerc = 14.0;
    $scope.swachhBharatTaxPerc = 0.5;
    $scope.krishiKalyanTaxPerc = 0.5;
    $scope.iGSTPerc = 18.0;
    $scope.sGSTPerc = 9.0;
    $scope.cGSTPerc = 9.0;
    $scope.isEdit = $stateParams.isedit;
    $scope.isBoxCommision = false;
    $scope.tempDropDownObj = {};

    $scope.monthYear = $location.search().monthYear;

    // $scope.disbursementAccount.companyCode = 'C0001'

    $scope.fromCurrency = 0;
    $scope.toCurrency = 0;
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $rootScope.uploadFile = function(element) {
        logger.logSuccess("your file size "+Math.round( (element.files[0].size)/1024) + " KB");

        $scope.excelfile = element.files[0];
    }

    $scope.files = [];
    $scope.disbursementAccount.files = [];
    $scope.downloadNewFile = function(id) {
        
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#tbnewExport" + id).simulateClick('click');
    }
    
    $scope.exportExcel = function() {
        
        $http.post('app/agencyJob/excelExport', $scope.disbursementAccount).success(function(data) {
            if (data.success == true) {
                $("#disAcctExport").bind('click', function() {
                });
                $('#disAcctExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    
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
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.disbursementAccount.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if ($scope.checkundefined($scope.disbursementAccount.files)) {
                $scope.disbursementAccount.files = [];
            }
            $scope.disbursementAccount.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                disbursementid : ''
            });

        }

    }

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',

    });

    $scope.monthList = [];
    
    var month = {};
    month.id = 1;
    month.text = 'January';
    $scope.monthList.push(month);

    month = {};
    month.id = 2;
    month.text = 'February';
    $scope.monthList.push(month);

    month = {};
    month.id = 3;
    month.text = 'March';
    $scope.monthList.push(month);

    month = {};
    month.id = 4;
    month.text = 'April';
    $scope.monthList.push(month);

    month = {};
    month.id = 5;
    month.text = 'May';
    $scope.monthList.push(month);

    month = {};
    month.id = 6;
    month.text = 'June';
    $scope.monthList.push(month);

    month = {};
    month.id = 7;
    month.text = 'July';
    $scope.monthList.push(month);

    month = {};
    month.id = 8;
    month.text = 'August';
    $scope.monthList.push(month);

    month = {};
    month.id = 9;
    month.text = 'September';
    $scope.monthList.push(month);

    month = {};
    month.id = 10;
    month.text = 'October';
    $scope.monthList.push(month);

    month = {};
    month.id = 11;
    month.text = 'November';
    $scope.monthList.push(month);

    month = {};
    month.id = 12;
    month.text = 'December';
    $scope.monthList.push(month);

    $scope.yearList = [];
    for (var i = 2010; i <= 2025; i++) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;

    $scope.disbursementAccount.disdisbursemnetDate = todayDate;
    $scope.disbursementAccount.month = parseInt(mm);
    $scope.disbursementAccount.year = yyyy;

    $scope.submit = function(disbursementAccountingForm, disbursementAccount) {
        
        
        $('#savebt,#updatebt').attr('disabled', true);
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        /* $scope.disbursementAccount.partyInvoiceDate=$('#partyInvoiceDate').val(); */
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        $scope.agencyJobForm = disbursementAccountingForm;
        var errorMsg = '';
        if ($scope.disbursementAccount.disdisbursemnetDate == null || $scope.disbursementAccount.disdisbursemnetDate == '') {
            errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
        }
        /*
         * if($scope.disbursementAccount.partyInvoiceDate==null ||
         * $scope.disbursementAccount.partyInvoiceDate==''){ errorMsg+="<b>Party
         * Invoice Date-</b> Field is required!<br>"; }
         */
        if (new validationService().checkFormValidity($scope.agencyJobForm) && errorMsg == '') {
            var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

            if (isExgRateValid) {
                if ($stateParams.isedit == 'false') {
                    $scope.save();
                }
                if ($stateParams.isedit == 'true') {
                    $scope.update();
                }
            } else {
                logger.logError($scope.logValidExgRateErrorMessage);
            }
        } else {
            $('#savebt,#updatebt').attr('disabled', false);
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.agencyJobForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
        }

    };

    $scope.save = function() {
        console.log("save");
        

        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        if ($scope.disbursementAccount.credittables.length > 0) {
            $scope.selectcount = 0;

        } else {
            $scope.selectcount = 1;

        }
        console.log($scope.disbursementAccount);
        

        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
            }

        });
      
        angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
            }
          

        });

        if ($scope.isEdit == "false") {
            if ($scope.selectcount > 0) {

                if ($scope.files.length > 0) {
                        $http.post('app/agencyJob/save', $scope.disbursementAccount).success(function(result) {
                            console.log("result:::::::save:::::::::::");
                            console.log(result);
                            if (result.disbursementAccountingList[0].disDupKey) {
                               // if ($scope.files.length > 0) {
        
                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/agencyJob/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                            }
                                        });
                                    });
        
                               // }
                                logger.logSuccess("Saved Succesfully!");
                                $location.path('/transaction/accountpayables/agencyJobt/list');
                            } else {
                                logger.logError("Disbursement account has Already Exist!");
                                $('#savebt,#updatebt').attr('disabled', false);
                            }/*
                                 * if(result) { logger.logSuccess("Saved
                                 * Succesfully!");
                                 * $location.path('/transaction/accountpayables/agencyJobt/list'); }
                                 * else { logger.logError("Disbursement account has
                                 * Already Exist!"); }
                                 */
                            
                        }).error(function(result) {
                            console.log("data" + result);
                        });
                   
                    
                }else{
                    logger.logError("Please upload file to save DA!");
                }

            } else {
                logger.logError("Please select atleast one row!");
                $('#savebt,#updatebt').attr('disabled', false);

            }
        } else {

        }

    };

    $scope.update = function() {
        console.log("update");
        
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        $scope.disbursementAccount.delDtlIds = list;
        console.log($scope.disbursementAccount);
        console.log($scope.disbursementAccount.delDtlIds);

        if ($scope.isEdit == "true") {
            
            $http.post('app/agencyJob/update', $scope.disbursementAccount).success(function(result) {
                console.log("result:::::::update::::::::::");
                console.log(result);
                if (result) {

                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/agencyJob/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    logger.logSuccess("Updated Succesfully!");
                    $location.path('/transaction/accountpayables/agencyJobt/list');
                } else {
                    logger.logError("Can't Update");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        } else {

        }

    };

    
    
    
$scope.exportContainer = function(portObj) {
        
        $scope.disbursementAccount.status = portObj;
        $http.post('app/agencyJob/exportContainerDetails', $scope.disbursementAccount).success(function(data) {
            if (data.success == true) {
                
                $('#sexportXX').remove();
                $('.test1').append('<div id="sexportXX"></div>');
              var file='<a id="daloading" stype="display:none" href="filePath/DA Loading Details.xlsx" download="DA Loading Details.xlsx"></a>'
                    
               $('#sexportXX').append(file);
               $("#daloading").bind('click', function() {
               });
               $('#daloading').simulateClick('click');
                       
                       
               logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
       
        
    };

    /**
     * validate Exchange Rate on Save
     */
    $scope.logValidExgRateErrorMessage = "";

    $scope.validateExchangeRate = function(disbursementAccount) {
        
        var HdrLogErrMessage = "", DtlLogErrMessage = "", loggerMsg = "", isFlag = true;
        if (parseFloat(disbursementAccount.exchangeRate) < $scope.fromCurrency || parseFloat(disbursementAccount.exchangeRate) > $scope.toCurrency) {
            HdrLogErrMessage = "Header: Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br><br>";
            disbursementAccount.exchangeRate = 0;
            isFlag = false;

        }
        var disDtlLength = disbursementAccount.credittables.length;
        if (disDtlLength > 0) {
            angular.forEach(disbursementAccount.credittables, function(row, index) {

                if (parseFloat(row.exchangeRate) < $scope.fromCurrency || parseFloat(row.exchangeRate) > $scope.toCurrency) {
                    if (DtlLogErrMessage == "") {
                        DtlLogErrMessage = "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency + "<br>";

                        row.exchangeRate = 0;

                    } else {
                        DtlLogErrMessage += "Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency;

                        row.exchangeRate = 0;
                    }
                }
            });
            loggerMsg = HdrLogErrMessage + DtlLogErrMessage;
            if (loggerMsg != "") {
                isFlag = false;
                $scope.logValidExgRateErrorMessage = loggerMsg;
            }
        }

        return isFlag;
    }

    $scope.calculategst = function() {
        
        if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined) {

            $scope.disbursementAccount.totalActualTCAmount = ($scope.disbursementAccount.totalActualTCAmount + parseFloat($scope.disbursementAccount.gstActual));
            $scope.disbursementAccount.totalActualBCAmount = ($scope.disbursementAccount.totalActualBCAmount + parseFloat($scope.disbursementAccount.gstlocalActual));
        }
    }

    $scope.arrEdit = false;
    $scope.editDisbursementAcct = function() {
        
        $scope.operation = $stateParams.operation;

        if ($stateParams.disbursementAcctCode == undefined || $stateParams.disbursementAcctCode == null || $stateParams.disbursementAcctCode == "") {

            $stateParams.disbursementAcctCode = $location.search().disbursementAcctCode
        }

        if ($stateParams.isedit == undefined || $stateParams.isedit == null || $stateParams.isedit == "") {

            $stateParams.isedit = $location.search().isedit
        }

        if ($stateParams.isedit == 'true') {

            $http.post('app/agencyJob/edit', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("edit********************************8");
                console.log(data);

                $scope.editCurrencyCode = data.currencyCode;
                $scope.editExchangeRate = data.exchangeRate;
                $scope.disbursementAccount = data;
                var DATemp = [];
                DATemp = $scope.disbursementAccount.credittables;
                
                for (var i = 0; i < DATemp.length; i++) {
                    $scope.disbursementAccount.credittables[i]['isDisabled'] = true;
//                  $http.get('app/agencyJob/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo 
//                          + "&vessel=" + $scope.disbursementAccount.vesselName+ "&port="+$scope.disbursementAccount.portCode 
//                          + "&expense="+$scope.disbursementAccount.credittables[i].expense 
//                          + "&DAnum="+$stateParams.disbursementAcctCode ).
//                          success(function(data) {
//                              $scope.disbursementAccount.credittables[i].debitNoteNumber = data.debitNoteNumber;
//                  });         
//                

                }
                
//                $scope.disbursementAccount.operationtables = data.operationtables;
//                var DATempOpr = [];
//                DATempOpr = data.operationtables;
//                for (var i = 0; i < DATempOpr.length; i++) {
//                    $scope.disbursementAccount.operationtables[i]['isDisabled'] = true;
//                  $http.get('app/agencyJob/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo 
//                          + "&vessel=" + $scope.disbursementAccount.vesselName+ "&port="+$scope.disbursementAccount.portCode 
//                          + "&expense="+$scope.disbursementAccount.operationtables[i].expenseOprDesc 
//                          + "&DAnum="+$stateParams.disbursementAcctCode ).
//                          success(function(data) {
//                              $scope.disbursementAccount.operationtables[i].debitNoteNumber = data.debitNoteNumber;
//                  });         
////                
//
//                }
                
                $scope.calculategst();
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                $scope.editPort = data.portCode;
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);

                // for(var i =0;i<=data.files.length; i++){
                // $scope.disbursementAccount.files.push(data.files[i]);
                // }
                $scope.enableTaxComponent();
            }).error(function(data) {
            });

        }
    }
    $scope.editDisbursementAcct();

    $scope.approveDisbursement = function() {
        
        if ($stateParams.isedit == 'true') {
            $http.post('app/agencyJob/approve', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("approve");

                if (data.success) {
                    logger.logSuccess("Approved Succesfully!");
                    $location.path('/transaction/accountpayables/agencyJobt/list');
                } else {
                    logger.logError("Unable to Approve");
                }
            }).error(function(data) {
            });
        }
    }

    $scope.getDropdownvalueHeader = function() {
        
        $http.get('app/agencyJob/getVessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;
        }).error(function(data) {
        });
        
      
        

        $http.get('app/agencyJob/supplier').success(function(data) {
            console.log("supplier");
            console.log(data);
            $scope.supplierList = data;

        }).error(function(data) {
        });

        $http.get('app/agencyJob/currency').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(data) {
        });

        $http.get('app/agencyJob/slotAccList').success(function(datas) {
            $scope.slotAccList = datas;
            // $scope.disbursementAccount.slotAccCode='BA1000';
        }).error(function(data) {
        });

        $http.get('app/agencyJob/subGroupAcctList').success(function(datas) {
            $scope.subGroupAcctLsit = datas;
            console.log("::::::::::::::subGroupAcctLsit::::::::::::::::::");
            console.log($scope.subGroupAcctLsit);
        }).error(function(data) {
        });
    };
    $scope.getDropdownvalueHeader();

   /* $scope.getVoyage = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {
            console.log("voyage");
            console.log(data);
            $scope.voyageList = data;
        }).error(function(data) {
        });

    };*/
    
    $scope.getVoyage1 = function(vesselId) {
        console.log("vessel code");
        console.log(vesselId);
    };

    $scope.$watch('disbursementAccount.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
                
                if($scope.disbursementAccount.vesselCode != '' && $scope.disbursementAccount.vesselCode != null)
                    $scope.getVoyage($scope.disbursementAccount.vesselCode,$scope.disbursementAccount.companyCode);
                
            }).error(function(datas) {
            });
        }
    });
    $scope.$watch('disbursementAccount.vesselCode', function(newValue, oldValue) {
        // $scope.disbursementAccount.voyageNo = '';
        console.log("vessel code11");
        console.log($scope.disbursementAccount.vesselCode);
        $scope.voyageList = [];
        if (newValue != '') {
            if ($scope.tempDropDownObj.grt != undefined)
                $scope.disbursementAccount.grt = $scope.tempDropDownObj.grt;
            if ($scope.tempDropDownObj.nrt != undefined)
                $scope.disbursementAccount.nrt = $scope.tempDropDownObj.nrt;
            
            console.log($scope.disbursementAccount.companyCode);
            $scope.getVoyage($scope.disbursementAccount.vesselCode,$scope.disbursementAccount.companyCode);
        }
    });

    $scope.$watch('disbursementAccount.voyageNo', function(newValue, oldValue) {
        $scope.portList = [];
        if (newValue != '') {
        
            $http.get('app/agencyJob/getSector?voyageNo=' +newValue).success(function(datas) {
                console.log("Sector");
               // alert("I m here ");
                console.log(datas);
                if(datas!=null && datas!=undefined)
                    $scope.disbursementAccount.sectorCode = datas[0].sector;
            }).error(function(data) {
            });
            $scope.refreshCosting($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode, $scope.disbursementAccount.supplierCode);
           // $scope.checkvessel($scope.disbursementAccount.voyageNo);
        }
    });
    
    $scope.$watch('disbursementAccount.supplierCode', function(newValue, oldValue) {
        console.log("supplier watch");

        console.log($scope.tempDropDownObj);
        if (newValue != '') {
            if ($scope.editCurrencyCode != newValue) {
                $scope.setCurrency($scope.tempDropDownObj);
            } else {

            }
            $scope.setCurrencyDtl();
        }
    });

    /*
     * $scope.$watch('disbursementAccount.currencyCode', function(newValue,
     * oldValue) {
     * 
     * $scope.disbursementAccount.exchangeRate=0; if(newValue != ''){
     * if($scope.tempDropDownObj.exchangeRate!=undefined){
     * $scope.disbursementAccount.exchangeRate =
     * $scope.tempDropDownObj.exchangeRate; } } });
     */

    /*
     * $scope.$watch('disbursementAccount.currencyCode', function(newValue,
     * oldValue) { if (newValue != '' && newValue != undefined) {
     * if($scope.editCurrencyCode!=newValue){
     * $http.get('app/commonUtility/getExchangeRate?currencyCode='+newValue).success(function(data) {
     * $scope.disbursementAccount.exchangeRate=data;
     * if(!isNaN($scope.disbursementAccount.totalBCAmount)){
     * if(!isNaN($scope.disbursementAccount.exchangeRate)){
     * $scope.disbursementAccount.amountUsd=parseFloat($scope.disbursementAccount.totalBCAmount).toFixed(2);
     * $scope.disbursementAccount.amountLocal=(parseFloat($scope.disbursementAccount.totalBCAmount)*parseFloat($scope.disbursementAccount.exchangeRate)).toFixed(2); } }
     * $scope.setCurrencyDtl(); }).error(function(data) { }); }else{
     * $scope.disbursementAccount.exchangeRate=$scope.editExchangeRate;
     * $scope.setCurrencyDtl(); } } });
     */
    $scope.setCurrencyDtl = function() {
        // alert("Set curr dtl:
        // "+$scope.editCurrencyCode+"="+$scope.disbursementAccount.currencyCode);
        var i = 0;
             
        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            
            if ($stateParams.isedit != 'true') {
            
                $scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
                $scope.disbursementAccount.credittables[i].exchangeRate = $scope.disbursementAccount.exchangeRate;
                    //value.exchangeRate;
            } else {
                $scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
                $scope.disbursementAccount.credittables[i].exchangeRate = value.exchangeRate;
                $scope.amountCalculationexchange(value.exchangeRate, i, $scope.disbursementAccount.credittables[i]);
            }
            i++;
        });
    }
    $scope.refreshCosting = function(voyageNo, portCode, supplierCode) {
        var msg = false;
        var url = 'app/agencyJob/refreshtraiff?voyage=' + $scope.disbursementAccount.voyageNo;
        $http.get(url).success(function(datass) {
            $scope.getPort(voyageNo, portCode, supplierCode);
        }).error(function(data) {
            $scope.getPort(voyageNo, portCode, supplierCode);
            // logger.logError("Please try again later.");
        });
        return msg;
    }

    $scope.getPort = function(voyageNo, portCode, supplierCode) {
        $http.get('app/agencyJob/port?voyageNo=' + voyageNo + "&supplierCode=" + supplierCode).success(function(data) {
            console.log('port1');
            console.log(data);
            $scope.portList = data;
            $scope.disbursementAccount.portCode = portCode;

        }).error(function(data) {
        });

    };

    $scope.isExpSel = true;
    $scope.$watch('disbursementAccount.companyCode', function(newValue, oldValue) {
        
        if (newValue != '') {

            if ($scope.isEdit == "false") {

                $scope.isExpSel = false;
                $scope.isExpText = true

            }
            $scope.disbursementAccount.portCode = '';

        }
    });
    
    
    $scope.voyagecount = "false";
    $scope.checkvoyage = function(voyageNo, portCode, supplierCode) {
        $http.get('app/agencyJob/getvoyagecount?voyageNo=' + voyageNo + "&portCode=" + portCode).success(function(data) {
            console.log('port');
            console.log(data);
            $scope.voyagecount = data.status;

        }).error(function(data) {
        });

    };
    
    $scope.checkvessel = function(voyageNo, port) {
        $http.get('app/agencyJob/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
            console.log(datas);
            if (datas.status == "false") {
                $http.get('app/portTariffDetails/portTariffRefreshDA?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&portCode=" + port).success(function(data) {

                    console.log("Charge Detailes.................................");
                    console.log(data);
                    $scope.portstatus = false;
                    $scope.chareList = data.lPortTariffBean
                    
                    if($stateParams.operation != undefined){
                        if ($stateParams.operation == 'view') {
                            $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                        }else{
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
        
                        }
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                    $scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
                    $scope.enableTaxComponent();
                    
                });
            } else {

                    console.log("Non MARSALINER Voyage.................................");
                    $scope.portstatus = true;
                    
                    if($stateParams.operation != undefined){
                        if ($stateParams.operation == 'view') {
                            $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                        }else{
                            $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
        
                        }
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                    $scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
                    $scope.enableTaxComponent();

            }
        }).error(function(data) {

        });
    }

    $scope.$watch('disbursementAccount.portCode', function(newValue, oldValue) {
        
        if (newValue != '') {
            
            $scope.checkvessel($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);

            if ($scope.disbursementAccount.companyCode != "") {

                if($stateParams.operation != undefined){
                    if ($stateParams.operation == 'approve') {
                        $scope.getDisbursementAcctContainerListview($scope.tempDropDownObj);
                    }else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);
 
                    }}else{
                        $scope.getDisbursementAcctContainerList($scope.tempDropDownObj);

                    }
                $scope.enableTaxComponent();
                $scope.gststatus = false;
                var portCode = newValue.split("-");
                var port = portCode[1];
                if (port == "PICT" || port == "QICT") {
                    $scope.gststatus = true;
                    $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                }

            } else {
                logger.logError("Please select Company");

            }
        }
    });
    $scope.getDisbursementAcctContainerList = function(portObj) {
        
        console.log(portObj);
        // $scope.chareList=[];
        if (portObj.portSequence != undefined) {
            $scope.disbursementAccount.portCode = portObj.id;
        }
        if (portObj.id != undefined) {
            $scope.disbursementAccount.portSequence = portObj.portSequence;
        }
        var portcode = $scope.disbursementAccount.portCode;
        // /////

        var voyageNo = $scope.disbursementAccount.voyageNo.split("-");
        var vessel = voyageNo[0]

        var portCode = $scope.disbursementAccount.portCode.split("-");
        var port = portCode[1];
        var portSequ = portCode[0];
        if (portcode != null && portcode != undefined) {
            if (portcode.indexOf("-") != -1) {
                var portArr = portcode.split("-");
                $scope.disbursementAccount.portCode = portArr[1];
            }
            // ////
            $scope.portstatus = false;

            $scope.checkvessel = function(voyageNo , port) {
                
                $http.get('app/agencyJob/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
                    console.log(datas);
                    if (datas.status == "false") {
                        $http.get('app/portTariffDetails/portTariffRefreshDA?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&portCode=" + $scope.disbursementAccount.portCode).success(function(data) {

                            console.log("Charge Detailes.................................");
                            console.log(data);
                            $scope.portstatus = false;

                            $scope.chareList = data.lPortTariffBean
                        });
                    } else {
                        $http.get('app/portTariffDetails/portTariffRefreshDA?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&portCode=" + $scope.disbursementAccount.portCode).success(function(data) {

                            console.log("Charge Detailes.................................");
                            console.log(data);

                            $scope.chareList = data.lPortTariffBean
                            $scope.portstatus = true;

                        });
                    }

                }).error(function(data) {

                });
            }
            $http.post('app/agencyJob/containerQtyList', $scope.disbursementAccount).success(function(data) {
                console.log("container QTY list");
                console.log(data);
                $scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
                $scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
                $scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
                $scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
                $scope.agencyTariffList = data.agencyTariffList;
                console.log("Agency tariff list");
                console.log($scope.agencyTariffList);
                $scope.tempList = data.disbursementAcctBean1.credittables;

                // ///
                

              //  if ($stateParams.isedit == 'false') {
                    if (true) {
                    
                  //  $scope.disbursementAccount.credittables = [];
                    var exRate = 0;
                    if ($scope.disbursementAccount.exchangeRate == '') {
                        exRate = 0;
                    } else {
                        exRate = $scope.disbursementAccount.exchangeRate;
                    }

                   for ( var key in $scope.agencyTariffList) {

                        $scope.addagencyTariffRowtempList('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));

                    }

                   /* angular.forEach($scope.chareList, function(row, index) {

                        if (port == row.portCode && portSequ == row.portseq) {
                            $scope.disbursementAccount.gstlocal = row.gst;
                            $scope.disbursementAccount.gst = row.gstlocal * exRate;
                            $scope.calList = row.calcTariff;

                            angular.forEach($scope.calList, function(value, index) {

                                if (value.chargeUsd != null) {
                                    if ($scope.portstatus == true) {
                                        if (value.chargeType == 'AUDIT FEE') {
                                            if(value.currency == 'USD'){
                                                
                                                $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));

                                                
                                            }else{
                                                
                                                $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
                                                
                                            }

                                        }
                                    } else {
                                       
                                        if(value.currency == 'USD'){
                                            
                                            $scope.addagencyTariffRow('EC001', value.chargeType, value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));

                                            
                                        }else{
                                            
                                            $scope.addagencyTariffRow('EC001', value.chargeType, (value.chargeLocal/exRate).toFixed(2), exRate, value.chargeLocal);
                                            
                                        }
                                    }
                                }
                            });

                        }

                    });*/

                    angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                        for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
                            $scope.disbursementAccount.credittables[i].rowDisabled = false;
                            if ($scope.tempList != null && $scope.tempList != 0) {
                                for (var j = 0; j < $scope.tempList.length; j++) {

                                    if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                        //$scope.disbursementAccount.credittables[i].rowDisabled = true;
                                        console.log("coming status")
                                        $scope.disbursementAccount.credittables[i].tcAmount = $scope.tempList[j].tcAmount;
                                        $scope.disbursementAccount.credittables[i].bcAmount = $scope.tempList[j].bcAmount;
                                        
                                        /*$scope.disbursementAccount.credittables[i].tcAmount = $scope.tempList[j].actualtcAmount;
                                        $scope.disbursementAccount.credittables[i].bcAmount = $scope.tempList[j].actualbcAmount;*/
                                        
                            /*            $scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                        $scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                        $scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                        $scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                        $scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;
                                        $scope.disbursementAccount.credittables[i].chkIndTax = $scope.tempList[j].chkIndTax;*/
                                    }

                                }
                            }
                        }
//                        if (row.rowDisabled == false && row.expenseType == 'EC001') {
//                            row.actualtcAmount = 0.0;
//                            row.actualbcAmount = 0.0;
//                        }
                    });

                    if ($stateParams.isedit == 'false') {
                        angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                            if(row.expenseType != 'EC005' ){
                                if (row.expenseType == 'EC001' || row.select == false) {
    
                                    row.actualtcAmount = 0.0;
                                    row.actualbcAmount = 0.0;
                                }
                            }
                        });
                    }

                    // D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
                    var inCont = $scope.disbursementAccount.containerList[1];
                    var outCont = $scope.disbursementAccount.containerList[0];
                    $scope.disbursementAccount.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
                    $scope.disbursementAccount.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
                    $scope.disbursementAccount.inBoundEmpty = parseInt(inCont.m20);
                    $scope.disbursementAccount.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
                    $scope.disbursementAccount.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
                    $scope.disbursementAccount.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
                    $scope.disbursementAccount.outBoundEmpty = parseInt(outCont.m20);
                    $scope.disbursementAccount.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

                    // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                    $scope.calculateAmtBCtoTCAll();
                } else {
                    $scope.calculateAmtBCtoTCAll();
                }
            }).error(function(data) {
            });
            $scope.disbursementAccount.portCode = portcode;
        }
        ;
    }

    
    $scope.getDisbursementAcctContainerListview = function(portObj) {
        console.log(portObj);
        // $scope.chareList=[];
        if (portObj.portSequence != undefined) {
            $scope.disbursementAccount.portCode = portObj.id;
        }
        if (portObj.id != undefined) {
            $scope.disbursementAccount.portSequence = portObj.portSequence;
        }
        var portcode = $scope.disbursementAccount.portCode;
        // /////

        var voyageNo = $scope.disbursementAccount.voyageNo.split("-");
        var vessel = voyageNo[0]

        var portCode = $scope.disbursementAccount.portCode.split("-");
        var port = portCode[1];
        var portSequ = portCode[0];
        if (portcode != null && portcode != undefined) {
            if (portcode.indexOf("-") != -1) {
                var portArr = portcode.split("-");
                $scope.disbursementAccount.portCode = portArr[1];
            }
            // ////

            /*
             * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
             * oldValue) { if (newValue != '' && newValue != undefined) {
             * 
             * $scope.companyCurrency=datas.CurrencyCode;
             * }).error(function(datas) { }); } });
             */

        }
        $http.post('app/agencyJob/containerQtyList', $scope.disbursementAccount).success(function(data) {
            console.log("container QTY list");
            console.log(data);
            $scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
            $scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
            $scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
            $scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
            $scope.agencyTariffList = data.agencyTariffList;
            console.log("Agency tariff list");
            console.log($scope.agencyTariffList);
            $scope.tempList = data.disbursementAcctBean1.credittables;

            // ///

            /*
             * if ($stateParams.isedit == 'true') {
             */
            /*
             * $scope.disbursementAccount.credittables = []; var exRate = 0; if
             * ($scope.disbursementAccount.exchangeRate == '') { exRate = 0; }
             * else { exRate = $scope.disbursementAccount.exchangeRate; }
             * 
             * for ( var key in $scope.agencyTariffList) {
             * 
             * $scope.addagencyTariffRow('EC005', key,
             * $scope.agencyTariffList[key], exRate,
             * ($scope.agencyTariffList[key] * exRate).toFixed(2));
             *  }
             * 
             * angular.forEach($scope.chareList, function(row, index) {
             * 
             * if (port == row.portCode && portSequ == row.portseq) {
             * $scope.disbursementAccount.gstlocal = row.gst;
             * $scope.disbursementAccount.gst = row.gstlocal * exRate;
             * $scope.calList = row.calcTariff;
             * 
             * angular.forEach($scope.calList, function(value, index) {
             * 
             * if (value.chargeUsd != null) { if ($scope.portstatus == true) {
             * if (value.chargeType == 'AUDIT FEE') {
             * $scope.addagencyTariffRow('EC001', value.chargeType,
             * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2));
             *  } } else { //
             * $scope.addagencyTariffRow('EC001',key,key,exRate,(key*exRate).toFixed(2));
             * $scope.addagencyTariffRow('EC001', value.chargeType,
             * value.chargeUsd, exRate, (value.chargeUsd * exRate).toFixed(2)); } }
             * });
             *  }
             * 
             * });
             */
                /*
                 * angular.forEach($scope.disbursementAccount.credittables,
                 * function(row, index) {
                 * 
                 * for (var i = 0; i <
                 * $scope.disbursementAccount.credittables.length; i++) {
                 * $scope.disbursementAccount.credittables[i].rowDisabled =
                 * false; if ($scope.tempList != null && $scope.tempList != 0) {
                 * for (var j = 0; j < $scope.tempList.length; j++) {
                 * 
                 * if ($scope.disbursementAccount.credittables[i].expense ==
                 * $scope.tempList[j].expense &&
                 * $scope.disbursementAccount.credittables[i].expenseType ==
                 * $scope.tempList[j].expenseType) {
                 * $scope.disbursementAccount.credittables[i].rowDisabled =
                 * true; console.log("coming status")
                 * $scope.disbursementAccount.credittables[i].actualtcAmount =
                 * $scope.tempList[j].actualtcAmount;
                 * $scope.disbursementAccount.credittables[i].actualbcAmount =
                 * $scope.tempList[j].actualbcAmount;
                 * $scope.disbursementAccount.credittables[i].tcTax =
                 * $scope.tempList[j].tcTax;
                 * $scope.disbursementAccount.credittables[i].bcTax =
                 * $scope.tempList[j].bcTax;
                 * $scope.disbursementAccount.credittables[i].dtlSeqId =
                 * $scope.tempList[j].dtlSeqId;
                 * $scope.disbursementAccount.credittables[i].exchangeRate =
                 * $scope.tempList[j].exchangeRate;
                 *  }
                 *  } } } if (row.rowDisabled == false && row.expenseType ==
                 * 'EC001') { row.actualtcAmount = 0.0; row.actualbcAmount =
                 * 0.0; } });
                 */
            
            if ($stateParams.isedit == 'false') {
                angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                    if(row.expenseType != 'EC005' ){
                        if (row.expenseType == 'EC001' || row.select == false) {
    
                            row.actualtcAmount = 0.0;
                            row.actualbcAmount = 0.0;
                        }
                    }
                });
            }

            // D20+D40+D45+R20+R40+OOG40+OOG20+RI20+RI40+FLEXI_20+FLEXI_40+IMCO_20+IMCO_40
            var inCont = $scope.disbursementAccount.containerList[1];
            var outCont = $scope.disbursementAccount.containerList[0];
            $scope.disbursementAccount.inBoundLaden = parseInt(inCont.d20) + parseInt(inCont.r20) + parseInt(inCont.rI20) + parseInt(inCont.oog20) + parseInt(inCont.flexi20) + parseInt(inCont.im20);
            $scope.disbursementAccount.inBoundLaden40 = parseInt(inCont.d40) + parseInt(inCont.d45) + parseInt(inCont.r40) + parseInt(inCont.rI40) + parseInt(inCont.oog40) + parseInt(inCont.flexi40) + parseInt(inCont.im40);
            $scope.disbursementAccount.inBoundEmpty = parseInt(inCont.m20);
            $scope.disbursementAccount.inBoundEmpty40 = parseInt(inCont.m40) + parseInt(inCont.m45);
            $scope.disbursementAccount.outBoundLaden = parseInt(outCont.d20) + parseInt(outCont.r20) + parseInt(outCont.rI20) + parseInt(outCont.oog20) + parseInt(outCont.flexi20) + parseInt(outCont.im20);
            $scope.disbursementAccount.outBoundLaden40 = parseInt(outCont.d40) + parseInt(outCont.d45) + parseInt(outCont.r40) + parseInt(outCont.rI40) + parseInt(outCont.oog40) + parseInt(outCont.flexi40) + parseInt(outCont.im40);
            $scope.disbursementAccount.outBoundEmpty = parseInt(outCont.m20);
            $scope.disbursementAccount.outBoundEmpty40 = parseInt(outCont.m40) + parseInt(outCont.m45);

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            $scope.calculateAmtBCtoTCAll();
            /*
             * } else { $scope.calculateAmtBCtoTCAll(); }
             */
        }).error(function(data) {
        });
        $scope.disbursementAccount.portCode = portcode;
    };
    
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.disbursementAccount.exchangeRate != undefined && $scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.disbursementAccount.exchangeRate));
                $scope.disbursementAccount.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculategst();
            } else {
                $scope.agentCorrection.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.disbursementAccount.exchangeRate));
                $scope.disbursementAccount.gstlocalActual = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculategst();

            }
        } else {
            $scope.disbursementAccount.gstlocalActual = '';
        }

    }

    $scope.calculateAmtBCtoTCAll = function() {
        
        angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
            if (row.bcAmount != "") {
                if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                    console.log("test");
                    if (row.isDiabled) {
                        row.tcAmount = (row.exchangeRate * parseFloat(row.bcAmount)).toFixed(2);
                        $scope.calTaxAmount(row);
                    }
                    // row.tcAmount =
                    // (row.exchangeRate*parseFloat(row.bcAmount)).toFixed(2);
                    // $scope.calTaxAmount(row);
                    $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                } else {
                    // row.bcAmount =0;
                    row.tcAmount = 0;
                    $scope.calTaxAmount(row);
                    $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                }

            } else {
                row.tcAmount = 0;
                row.bcAmount = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            }
        });
        $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
    }

    /*
     * var d=new Date(); var year=d.getFullYear(); var month=d.getMonth()+1; if
     * (month<10){ month="0" + month; }; var day=d.getDate(); if(day<10){
     * day="0" + day; }
     */
    // $scope.disbursementAccount.disdisbursemnetDate = day + "/" + month + "/"
    // + year;
    $scope.isGST = false;
    $scope.enableTaxComponent = function() {
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        if ($scope.disbursementAccount.disdisbursemnetDate != undefined && $scope.disbursementAccount.disdisbursemnetDate.length == 10) {
            var disbursement = $scope.disbursementAccount.disdisbursemnetDate.split('/');
            var dDateObj = new Date(disbursement[2], disbursement[1] - 1, disbursement[0]);
            var serviceTaxLastDate = new Date(2016, 5, 30);
            if (serviceTaxLastDate < dDateObj) {
                $scope.isGST = true;
            } else {
                $scope.isGST = false;
            }
        }
    };

    $scope.calTaxAmount = function(row) {
        
        if ($scope.isGST == true) {
            if (row.isInterState == true) {
                $scope.calInterStateGSTAmount(row);
            } else {
                $scope.calIntraStateGSTAmount(row);
            }
        } else {
            $scope.calServiceTaxAmount(row);
        }
    }

    $scope.calServiceTaxAmount = function(row) {
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
                    row.serviceTax = ((row.actualtcAmount * $scope.serviceTaxPerc) / 100).toFixed(2);
                    row.swachhBharatTax = ((row.actualtcAmount * $scope.swachhBharatTaxPerc) / 100).toFixed(2);
                    row.krishiKalyanTax = ((row.actualtcAmount * $scope.krishiKalyanTaxPerc) / 100).toFixed(2);
                } else {
                    row.serviceTax = 0;
                    row.swachhBharatTax = 0;
                    row.krishiKalyanTax = 0;
                }
            } else {

                row.serviceTax = 0;
                row.swachhBharatTax = 0;
                row.krishiKalyanTax = 0;
            }
        } else {
            row.serviceTax = 0;
            row.swachhBharatTax = 0;
            row.krishiKalyanTax = 0;
        }
        var tcTaxVal = (parseFloat(row.serviceTax) + parseFloat(row.swachhBharatTax) + parseFloat(row.krishiKalyanTax)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
    }

    $scope.calInterStateGSTAmount = function(row) {
        
        // alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
                    row.iGST = ((row.actualtcAmount * $scope.iGSTPerc) / 100).toFixed(2);
                } else {
                    row.iGST = 0;
                }
            } else {
                row.iGST = 0;
            }
        } else {
            row.iGST = 0;
        }
        var tcTaxVal = (parseFloat(row.iGST)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
        
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                row.bcTaxAsp = ((row.bcAmount * $scope.iGSTPerc) / 100).toFixed(2);
                row.tcTaxAsp = ((row.tcAmount * $scope.iGSTPerc) / 100).toFixed(2);
                
            }
        }
        
    }

    $scope.calIntraStateGSTAmount = function(row) {
        
        // alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
                if (row.actualtcAmount != '' && row.actualtcAmount != 0) {
                    row.sGST = ((row.actualtcAmount * $scope.sGSTPerc) / 100).toFixed(2);
                    row.cGST = ((row.actualtcAmount * $scope.cGSTPerc) / 100).toFixed(2);
                } else {
                    row.sGST = 0;
                    row.cGST = 0;
                }
            } else {
                row.sGST = 0;
                row.cGST = 0;
            }
        } else {
            row.sGST = 0;
            row.cGST = 0;
        }
        var tcTaxVal = (parseFloat(row.sGST) + parseFloat(row.cGST)).toFixed(2);
        row.tcTax = tcTaxVal;
        if (row.exchangeRate > 0) {
            row.bcTax = (tcTaxVal / row.exchangeRate).toFixed(2);
        } else {
            row.bcTax = 0;
        }
    }

    $scope.chkIndTax = function(row) {
        if (row.chkIndTax == 'N') {
            row.serviceTax = 0;
            row.swachhBharatTax = 0;
            row.krishiKalyanTax = 0;
            row.bcTax = 0;
            row.tcTax = 0;
            row.isInterState = false;
            row.iGST = 0;
            row.sGST = 0;
            row.cGST = 0;
        } else {
            $scope.calTaxAmount(row);
        }
        $scope.calculateAmtBCtoTCAll();
    }

    $scope.addagencyTariffRow = function(expType, exp, cost, exRate, tcAmt) {
        var len = $scope.disbursementAccount.credittables.length;
        var table = {
            siNo : 1,
            expenseType : expType,
            expense : exp,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : cost,
            tcAmount : tcAmt,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : true,
            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N',
            actualbcAmount : cost,
            actualtcAmount : tcAmt,
        };
        table.siNo = len + 1;
        table.currency = $scope.disbursementAccount.currencyCode;
        table.exchangeRate = exRate;
        $scope.disbursementAccount.credittables.push(table);
        $scope.calTaxAmount(table);
    };
    
    
    $scope.addagencyTariffRowtempList = function(expType, exp, cost, exRate, tcAmt) {
        var len = $scope.tempList.length;
        var table = {
            siNo : 1,
            expenseType : expType,
            expense : exp,
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : cost,
            tcAmount : tcAmt,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : true,
            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N',
            actualbcAmount : cost,
            actualtcAmount : tcAmt,
        };
        table.siNo = len + 1;
        table.currency = $scope.disbursementAccount.currencyCode;
        //table.exchangeRate = $scope.disbursementAccount.exchangeRate;
        table.exchangeRate = exRate;
        $scope.tempList.push(table);
        $scope.calTaxAmount(table);
    };

    /*
     * $scope.getExchnageRate = function(currencyCode) { console.log("get
     * exchange rate"); $http.post('app/agencyJob/getExchangeRate',
     * currencyCode).success(function(data) { console.log("exchange rate");
     * console.log(data); $scope.disbursementAccount.exchangeRate =
     * data.exchangeRate; }).error(function(data) { }); };
     */

    $scope.setExchangeRate = function($item, $model, $label) {
        console.log("::::::::::::::exchange rate::::::::::::::::::");
        console.log($item);
        $scope.disbursementAccount.exchangeRate = $item.exchangeRate;
        console.log($item);
    };

    $scope.fetchAcctHeadDescription = function($item, row, $value) {
        console.log("::::::::::::::getAcctHead::::::::::::::::::");
        console.log($item);
        console.log(row);
        console.log($value);
        row.subGroupAcctCode = $item.id;
        row.subGroupAcct = $item.text;
        row.acctType = $item.acctType;
        console.log(row.subGroupAcct);
        $http.post('app/agencyJob/getAcctHead', $item.acctType).success(function(datas) {
            console.log("::::::::::::::getAcctHead 11111111::::::::::::::::::");
            $scope.acctHeadList = datas;

            console.log($scope.acctHeadList);
        }).error(function(data) {
        });

    };
    $scope.setAcctHeadCode = function($item, row, $value) {
        console.log("::::::::::::::getAcctHead::::::::::::::::::");
        console.log($item);
        console.log(row);
        console.log($value);
        row.accountHeadCode = $item.id;
        row.accountHead = $item.text;
        console.log(row.accountHead);

    };
    $scope.setCurrency = function(obj) {
        // alert("setCurrency");
        console.log("Exchagne reate");
        console.log(obj);

        if (obj.currencyCode != undefined) {
            $scope.disbursementAccount.currencyCode = obj.currencyCode;
        }
        if ($scope.disbursementAccount.currencyCode != null && $scope.disbursementAccount.currencyCode != '') {

            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.disbursementAccount.currencyCode).success(function(data) {
                if (data.success) {

                    $scope.fromCurrency = data.fromCurrency;
                    $scope.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

            $scope.setCurrencyDtl();
        }
        if (obj.exchangeRate != undefined) {
            console.log(obj.exchangeRate);
            $scope.disbursementAccount.exchangeRate = obj.exchangeRate;
        }

    };

    $scope.loadCrTable = function() {
        var containertbl = {};
        containertbl.crTblRow = [ {
            containerType : 'Loading',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        }, {
            containerType : 'Discharged',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        }, {
            containerType : 'Total',
            M20 : 0,
            M40 : 0,
            M45 : 0,
            D20 : 0,
            D40 : 0,
            D45 : 0,
            R20 : 0,
            R40 : 0,
            OOG20 : 0,
            OOG40 : 0,
            RI20 : 0,
            RI40 : 0,
            totalTues : 0
        } ];
        $scope.disbursementAccount.containerList.push(containertbl);

    }

    $scope.loadCrTable();

    $scope.reverse = function(id) {
        // alert(id);
    }

    $scope.convertToFloat = function(value) {
        console.log(typeof (value));
        if (value != null && (value != "" || value != 'NaN')) {
            return parseFloat(value);
        } else {
            return 0;
        }
    }
    $scope.cancel = function() {
        $location.path("transaction/accountpayables/agencyJobt/list");
    };

    $scope.getDropdownvalue = function() {
        // alert($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = [];
            var ii =0;
            console.log("disbursement company");
            console.log(datas);
            var company1 = $filter('filter')(datas, {
                text : 'SSP-SIN'
            })[0];
            var company2 = $filter('filter')(datas, {
                text : 'MARSALINER-FDR'
            })[0];
            var company3 = $filter('filter')(datas, {
                text : 'SIMA-MALAYSIA'
            })[0];
            var company4 = $filter('filter')(datas, {
                text : 'MARSALINER-SIN'
            })[0];
            var company5 = $filter('filter')(datas, {
                text : 'MARSALINER-MALAYSIA'
            })[0];
            if (company1 != undefined) {
                $scope.companyList.push(company1);
            }
            if (company2 != undefined) {
                $scope.companyList.push(company2);
                ii = 1;
            }
            if (company3 != undefined) {
                $scope.companyList.push(company3);
            }
            if (company4 != undefined) {
                $scope.companyList.push(company4);
            }
            if (company5 != undefined) {
                $scope.companyList.push(company5);
            }
            
            if(ii == 0){

                var data1 = {
                        baseCompany: 0,
                        companyCode: null,
                        companyCodesMapped: null,
                        companyUserId: 0,
                        filename: null,
                        id: "C0001",
                        moduleCode: null,
                        text: "MARSALINER-FDR",
                        userId: null,
                        userName: null    
                }
                
                $scope.companyList.push(data1);
            
            }
            console.log("companyList");
            console.log($scope.companyList);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            // $scope.disbursementAccount.companyCode=foundItemDest.id;
        }).error(function(datas) {
        });
        $http.get('app/agencyJob/getExpense').success(function(datas) {
            $scope.expenseTypeList = datas;
        }).error(function(datas) {
        });

        $http.get('app/agencyJob/getOperationExpense').success(function(datas) {
            $scope.OperationexpenseTypeList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getPurchaseNo').success(function(datas) {
            $scope.purchaseOrderList = datas;
        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
            $scope.accountListData = $scope.accountList;

        }).error(function(datas) {
        });

        $http.get('app/purchaseinvoice/getSubAccountList').success(function(datas) {
            $scope.subAccountList = datas;
        }).error(function(datas) {
        });

    };

    $scope.getDropdownvalue();

    $http.get('app/commonUtility/getCompanyList').success(function(datas) {
        $scope.companyList = datas;
    }).error(function(datas) {
    });

    $scope.loadTable = function() {

        var table = {};
        table = {
            siNo : 1,
            expenseType : '',
            expense : '',
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : '',
            tcAmount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,
            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N'
        };

        $scope.disbursementAccount.credittables.push(table);

    }

    $scope.loadTable();

    $scope.addRow = function(credittables) {
        
        var len = credittables.length;
        var table = {
            siNo : 1,
            jobType : '',
            jobName : '',
            subGrpCode : '',
            accountHeadCode : '',
            subAccountCode : '',
            invoiceNo : '',
            refId : '',
            shortDetail : '',
            dtlSeqId : 0,
            currency : '',
            exchangeRate : '',
            bcAmount : 0,
            tcAmount : 0,
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            isSubAccountCode : false,
            attributeList : [],
            subAccountCodeList : [],
            isDisabled : false,
            serviceTax : 0,
            swachhBharatTax : 0,
            krishiKalyanTax : 0,
            iGst : 0,
            sGst : 0,
            cGst : 0,
            isInterState : true,
            tcTax : 0,
            bcTax : 0,
            chkIndTax : 'N'
        };
        table.siNo = len + 1;
        table.currency = $scope.disbursementAccount.currencyCode;
        table.exchangeRate = $scope.disbursementAccount.exchangeRate;
        credittables.push(table);
    };
    var list = [];

    $scope.removeRow = function(credittables) {
        
        $scope.tablerow = [];
        angular.forEach(credittables, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
                list.push(row.dtlSeqId);
            }
        });
        $scope.disbursementAccount.credittables = $scope.tablerow;
        $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
    };

    // BC to TC Amt on header
    $scope.amountCalculation = function(bcamount) {

        if (bcamount > 0) {
            if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                $scope.disbursementAccount.exchangeRate = ($scope.disbursementAccount.tcAmount / parseFloat(bcamount)).toFixed(2);
            }
            if ($scope.disbursementAccount.tcAmount == 0) {
                // $scope.disbursementAccount.exchangeRate=1;
                $scope.disbursementAccount.tcAmount = parseFloat(bcamount) * $scope.disbursementAccount.exchangeRate;
            } else {
                // $scope.disbursementAccount.exchangeRate=1.0;
                $scope.disbursementAccount.exchangeRate = ($scope.disbursementAccount.tcAmount / parseFloat(bcamount)).toFixed(2);
            }
        } else {
        }
    }

    // TC to BC Amt on header
    $scope.amountLocalCalculation = function(amountLocal) {
        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
            var bcAmt = parseFloat(amountLocal) / $scope.disbursementAccount.exchangeRate;
            $scope.disbursementAccount.amountUsd = parseFloat(bcAmt).toFixed(2);
        } else {
            // $scope.disbursementAccount.exchangeRate=1.0;
            var bcAmt = parseFloat(amountLocal) / $scope.disbursementAccount.exchangeRate;
            $scope.disbursementAccount.amountUsd = parseFloat(bcAmt).toFixed(2);
        }

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */

    $scope.exchageratehdrVal = function(excahgerate) {
        if (excahgerate > 0) {
            console.log("from currency: " + $scope.fromCurrency + " : " + $scope.toCurrency);
            if (parseFloat(excahgerate) < $scope.fromCurrency || parseFloat(excahgerate) > $scope.toCurrency) {
                logger.logError("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                $scope.disbursementAccount.exchangeRate = 0;
            }

        }
    }

    $scope.exchageratehdr = function(excahgerate) {
        if (excahgerate > 0) {

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
        }

        /*
         * if(excahgerate>0){ console.log("exchagne hdr="+excahgerate);
         * if(!isNaN($scope.disbursementAccount.amountLocal)){
         * console.log("exchagne hdr="+excahgerate); var bcAmt =
         * Math.floor(((isNaN(parseFloat(
         * $scope.disbursementAccount.amountLocal, 10))?0:
         * $scope.disbursementAccount.amountLocal) /
         * parseFloat(excahgerate))*100)/100; //var tcAmt =
         * Math.floor(((isNaN(parseFloat($scope.disbursementAccount.amountUsd,
         * 10))?0:$scope.disbursementAccount.amountUsd) *
         * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
         * amt="+isNaN($scope.disbursementAccount.amountLocal)); //
         * $scope.disbursementAccount.amountLocal =
         * parseFloat(tcAmt).toFixed(2); $scope.disbursementAccount.amountUsd =
         * parseFloat(bcAmt).toFixed(2); }else{
         * $scope.calculateTotalAmount($scope.disbursementAccount.credittables); }
         * 
         * if(!isNaN($scope.disbursementAccount.amountUsd)){ // var bcAmt =
         * Math.floor(((isNaN(parseFloat(
         * $scope.disbursementAccount.amountLocal, 10))?0:
         * $scope.disbursementAccount.amountLocal) /
         * parseFloat(excahgerate))*100)/100; var tcAmt =
         * Math.floor(((isNaN(parseFloat($scope.disbursementAccount.amountUsd,
         * 10))?0:$scope.disbursementAccount.amountUsd) *
         * parseFloat(excahgerate))*100)/100; console.log("exchagne hdr bc
         * amt="+isNaN($scope.disbursementAccount.amountLocal));
         * $scope.disbursementAccount.amountLocal =
         * parseFloat(tcAmt).toFixed(2); // $scope.disbursementAccount.amountUsd =
         * parseFloat(bcAmt).toFixed(2); }else{
         * $scope.calculateTotalAmount($scope.disbursementAccount.credittables); } }
         */

    }

    /**
     * amount calculation on detail table
     */

    // BC to TC, exgRate on detail
    $scope.amountCalculationBCTable = function(bcAmount, index, row) {

        if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
            if (parseFloat(row.tcAmount) != 0 && row.tcAmount != "" && !isNaN(row.tcAmount)) {
                console.log("test");
                row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.bcAmount = 0;
                row.exchangeRate = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        } else {
            row.tcAmount = 0;
            $scope.calTaxAmount(row);
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }

    // BC to ExchRate on detail
    $scope.bcToExchangeRate = function(bcAmount, index, row) {

        if (row.bcAmount != "" && !isNaN(row.bcAmount)) {
            if (row.exchangeRate != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                console.log("test");
                row.tcAmount = (row.exchangeRate * parseFloat(bcAmount)).toFixed(2);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.bcAmount = 0;
                row.tcAmount = 0;
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            }
        } else {
            row.tcAmount = 0;
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
        }
    }

    // tc to bc amt on detail
    $scope.amountCalculationTCTable = function(tcAmount, index, row) {
        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.bcAmount = 0;
            row.tcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount)) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;
                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                row.bcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.bcAmount = 0;
                row.tcAmount = 0;
                $scope.calTaxAmount(row);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }
        } else {
            row.bcAmount = 0;
            $scope.calTaxAmount(row);
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the TC Amount in Row" + (index + 1));
        }
    }

    // tc to bc amt on detail
    $scope.bcAmtCalcChangeCurrency = function(tcAmount, exchangeRate, indx) {
        if (!isNaN(tcAmount)) {
            if (exchangeRate != 0 && exchangeRate != "" && !isNaN(exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;
                var bcAmt = parseFloat(tcAmount) / exchangeRate;
                $scope.disbursementAccount.credittables[indx].bcAmount = parseFloat(bcAmt).toFixed(2);
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                $scope.disbursementAccount.credittables[indx].bcAmount = 0;
                $scope.disbursementAccount.credittables[indx].tcAmount = 0;
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            }
        } else {
            row.bcAmount = 0;

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
        }
    }
    $scope.amountCalculationexchangeVal = function(exchagerate, index, row) {
        if (exchagerate > 0) {
            if (parseFloat(exchagerate) < $scope.fromCurrency || parseFloat(exchagerate) > $scope.toCurrency) {
                logger.logError("Row " + row.siNo + " : Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                row.exchangeRate = 0;
            }
            $scope.calTaxAmount(row);
            $scope.amountCalculationexchange(exchagerate, index, row);
        }
    }

    $scope.amountCalculationexchange = function(exchagerate, index, row) {
        
        if (row.isDisabled) {
            $scope.amountCalcBctoTc(exchagerate, index, row);
        } else {
            if (exchagerate > 0) {

                if (isNaN(parseFloat(row.tcAmount, 10))) {
                    if (isNaN(parseFloat(row.bcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);

                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.tcAmount, 10)) ? 0 : row.tcAmount) / parseFloat(exchagerate);
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }

                // For Actual Amount

                if (isNaN(parseFloat(row.actualtcAmount, 10))) {
                    if (isNaN(parseFloat(row.actualbcAmount, 10))) {
                        var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
                        var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);

                        row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                        row.actualtcAmount = parseFloat(tcAmt).toFixed(2);
                    } else {
                        var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
                        row.actualtcAmount = parseFloat(row.actualtcAmount).toFixed(2);
                    }
                } else {
                    var bcAmt = (isNaN(parseFloat(row.actualtcAmount, 10)) ? 0 : row.actualtcAmount) / parseFloat(exchagerate);
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                }

                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.actualbcAmount = 0;
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            }
        }
    }

    $scope.amountCalcBctoTc = function(exchagerate, index, row) {
        
        if (exchagerate > 0) {

            if (!isNaN(parseFloat(row.bcAmount, 10))) {

                var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 : row.bcAmount) * parseFloat(exchagerate);
                row.tcAmount = parseFloat(tcAmt).toFixed(2);

            } else {

                row.bcAmount = 0;
                row.tcAmount = 0;
            }
            // / Actual

            if (!isNaN(parseFloat(row.actualbcAmount, 10))) {

                var tcAmt = (isNaN(parseFloat(row.actualbcAmount, 10)) ? 0 : row.actualbcAmount) * parseFloat(exchagerate);
                row.actualtcAmount = parseFloat(row.actualtcAmount).toFixed(2);

            } else {

                row.bcAmount = 0;
                row.tcAmount = 0;
            }

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
        } else {
            row.tcAmount = 0;
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
        }
    }

    $scope.calculateTotalAmountOpr = function(operationtables) {
        // alert("calc");
        var totalBCAmountOpr = 0.0, totalTCAmountOpr = 0.0;
        var totalActualBCAmountOpr = 0.0, totalActualTCAmountOpr = 0.0;
        angular.forEach(operationtables, function(rowOpr, index) {
            var bcAmountOpr = 0, tcAmountOpr = 0, actualbcAmountOpr = 0, actualtcAmountOpr = 0
            if (isNaN(rowOpr.bcAmountOpr)) {
                bcAmountOpr = 0;
            } else {
                bcAmountOpr = rowOpr.bcAmountOpr;
            }

            if (isNaN(rowOpr.tcAmountOpr)) {
                tcAmountOpr = 0;
            } else {
                tcAmountOpr = rowOpr.tcAmountOpr;
            }

            if (isNaN(rowOpr.actualbcAmountOpr) || rowOpr.actualbcAmountOpr == "") {
                actualbcAmountOpr = 0;
            } else {
                actualbcAmountOpr = rowOpr.actualbcAmountOpr;
            }

            if (isNaN(rowOpr.actualtcAmountOpr) || rowOpr.actualtcAmountOpr == "") {
                actualtcAmountOpr = 0;
            } else {
                actualtcAmountOpr = rowOpr.actualtcAmountOpr;
            }

            totalBCAmountOpr = totalBCAmountOpr + parseFloat(bcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
            totalTCAmountOpr = totalTCAmountOpr + parseFloat(tcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

            totalActualBCAmountOpr = totalActualBCAmountOpr + parseFloat(actualbcAmountOpr) + parseFloat(rowOpr.bcTaxOpr);
            totalActualTCAmountOpr = totalActualTCAmountOpr + parseFloat(actualtcAmountOpr) + parseFloat(rowOpr.tcTaxOpr);

        });
        $scope.disbursementAccount.totalTCAmountOpr = totalTCAmountOpr.toFixed(2);
        $scope.disbursementAccount.totalBCAmountOpr = totalBCAmountOpr.toFixed(2);

        $scope.disbursementAccount.totalActualTCAmountOpr = totalActualTCAmountOpr.toFixed(2);
        $scope.disbursementAccount.totalActualBCAmountOpr = totalActualBCAmountOpr.toFixed(2);

        if (!isNaN($scope.disbursementAccount.exchangeRateOpr)) {
            if ($scope.disbursementAccount.exchangeRateOpr > 0) {
                $scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmountOpr;
                $scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmountOpr * $scope.disbursementAccount.exchangeRateOpr).toFixed(2);
            } else {
                $scope.disbursementAccount.amountUsd = 0;
                $scope.disbursementAccount.amountLocal = 0;
            }
        }
    };
    
    $scope.disbursementAccount.grandtotalTCAmount =parseFloat($scope.disbursementAccount.totalTCAmountOpr) +parseFloat($scope.disbursementAccount.totalTCAmount);
    $scope.disbursementAccount.grandtotalBCAmount =parseFloat($scope.disbursementAccount.totalBCAmountOpr) +parseFloat($scope.disbursementAccount.totalBCAmount);

    $scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount); 
    $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount); 
// approvetotalgrand
    $scope.calculateTotalAmount = function(credittables) {
        
        // alert("calc");
        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalActualBCAmount = 0.0, totalActualTCAmount = 0.0;
        angular.forEach(credittables, function(row, index) {
            var bcAmount = 0, tcAmount = 0, actualbcAmount = 0, actualtcAmount = 0
            if (isNaN(row.bcAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.bcAmount;
            }

            if (isNaN(row.tcAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.tcAmount;
            }

            if (isNaN(row.actualbcAmount) || row.actualbcAmount == "" || row.actualbcAmount == null) {
                actualbcAmount = 0;
            } else {
                actualbcAmount = row.actualbcAmount;
            }

            if (isNaN(row.actualtcAmount) || row.actualtcAmount == "" || row.actualtcAmount == null) {
                actualtcAmount = 0;
            } else {
                actualtcAmount = row.actualtcAmount;
            }

            totalBCAmount = totalBCAmount + parseFloat(bcAmount);
            totalTCAmount = totalTCAmount + parseFloat(tcAmount);

            totalActualBCAmount = totalActualBCAmount + parseFloat(actualbcAmount) + parseFloat(row.bcTax);
            totalActualTCAmount = totalActualTCAmount + parseFloat(actualtcAmount) + parseFloat(row.tcTax);

        });
        if ($scope.disbursementAccount.gst != undefined && $scope.disbursementAccount.gstlocal != undefined) {
            $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gst.toFixed(2));
            $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gstlocal.toFixed(2));
        } else {
            $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
            $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
        }
        if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined) {

            $scope.disbursementAccount.totalActualTCAmount = totalActualTCAmount + ($scope.disbursementAccount.gstActual);
            $scope.disbursementAccount.totalActualBCAmount = totalActualBCAmount + ($scope.disbursementAccount.gstlocalActual);
        } else {
            $scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
            $scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
        }
        
        if ($scope.disbursementAccount.totalTCAmountOpr != undefined && $scope.disbursementAccount.totalBCAmountOpr != undefined) {
            $scope.disbursementAccount.grandtotalTCAmount =parseFloat((isNaN($scope.disbursementAccount.totalTCAmountOpr) ? 0 : $scope.disbursementAccount.totalTCAmountOpr)) +parseFloat($scope.disbursementAccount.totalTCAmount);
            $scope.disbursementAccount.grandtotalBCAmount =parseFloat((isNaN($scope.disbursementAccount.totalBCAmountOpr) ? 0 : $scope.disbursementAccount.totalBCAmountOpr)) +parseFloat($scope.disbursementAccount.totalBCAmount);
        }else{
            
        $scope.disbursementAccount.grandtotalTCAmount =parseFloat($scope.disbursementAccount.totalTCAmount);
        $scope.disbursementAccount.grandtotalBCAmount =parseFloat($scope.disbursementAccount.totalBCAmount);

        }
        if ($scope.disbursementAccount.totalActualTCAmountOpr != undefined && $scope.disbursementAccount.totalActualBCAmountOpr != undefined) {
            $scope.disbursementAccount.grandtotalActualTCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualTCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualTCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualTCAmount); 
            $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat((isNaN($scope.disbursementAccount.totalActualBCAmountOpr) ? 0 : $scope.disbursementAccount.totalActualBCAmountOpr)) + parseFloat($scope.disbursementAccount.totalActualBCAmount); 
        }else{
        $scope.disbursementAccount.grandtotalActualTCAmount =  parseFloat($scope.disbursementAccount.totalActualTCAmount); 
        $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmount); 
        }
        if (!isNaN($scope.disbursementAccount.exchangeRate)) {
            if ($scope.disbursementAccount.exchangeRate > 0) {
                $scope.disbursementAccount.amountUsd = $scope.disbursementAccount.totalBCAmount;
                $scope.disbursementAccount.amountLocal = ($scope.disbursementAccount.totalBCAmount * $scope.disbursementAccount.exchangeRate).toFixed(2);
            } else {
                $scope.disbursementAccount.amountUsd = 0;
                $scope.disbursementAccount.amountLocal = 0;
            }
        }
    };
    $scope.disbursementAccount.grandtotalTCAmount =parseFloat($scope.disbursementAccount.totalTCAmount);
    $scope.disbursementAccount.grandtotalBCAmount =parseFloat($scope.disbursementAccount.totalBCAmount);

    $scope.disbursementAccount.grandtotalActualTCAmount =  parseFloat($scope.disbursementAccount.totalActualTCAmount); 
    $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmount); 
    /*
     * $scope.calculateTotalAmount = function(credittables) { // alert("calc");
     * var totalBCAmount = 0.0, totalTCAmount = 0.0; var totalActualBCAmount =
     * 0.0, totalActualTCAmount = 0.0; angular.forEach(credittables,
     * function(row, index) { var bcAmount = 0, tcAmount = 0, actualbcAmount =
     * 0, actualtcAmount = 0 if (isNaN(row.bcAmount)) { bcAmount = 0; } else {
     * bcAmount = row.bcAmount; }
     * 
     * if (isNaN(row.bcAmount)) { tcAmount = 0; } else { tcAmount =
     * row.tcAmount; }
     * 
     * if (isNaN(row.actualbcAmount)) { actualbcAmount = 0; } else {
     * actualbcAmount = row.actualbcAmount; }
     * 
     * if (isNaN(row.actualtcAmount)) { actualtcAmount = 0; } else {
     * actualtcAmount = row.actualtcAmount; }
     * 
     * totalBCAmount = totalBCAmount + parseFloat(bcAmount) +
     * parseFloat(row.bcTax); totalTCAmount = totalTCAmount +
     * parseFloat(tcAmount) + parseFloat(row.tcTax);
     * 
     * totalActualBCAmount = totalActualBCAmount + parseFloat(actualbcAmount) +
     * parseFloat(row.bcTax); totalActualTCAmount = totalActualTCAmount +
     * parseFloat(actualtcAmount) + parseFloat(row.tcTax);
     * 
     * }); $scope.disbursementAccount.totalTCAmount = totalTCAmount.toFixed(2);
     * $scope.disbursementAccount.totalBCAmount = totalBCAmount.toFixed(2);
     * 
     * $scope.disbursementAccount.totalActualTCAmount =
     * totalActualTCAmount.toFixed(2);
     * $scope.disbursementAccount.totalActualBCAmount =
     * totalActualBCAmount.toFixed(2);
     * 
     * if (!isNaN($scope.disbursementAccount.exchangeRate)) { if
     * ($scope.disbursementAccount.exchangeRate > 0) {
     * $scope.disbursementAccount.amountUsd =
     * $scope.disbursementAccount.totalBCAmount;
     * $scope.disbursementAccount.amountLocal =
     * ($scope.disbursementAccount.totalBCAmount *
     * $scope.disbursementAccount.exchangeRate).toFixed(2); } else {
     * $scope.disbursementAccount.amountUsd = 0;
     * $scope.disbursementAccount.amountLocal = 0; } } };
     */

    // Actual
    $scope.actualamountCalculationTCTable = function(tcAmount, index, row) {

        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.actualbcAmount = 0;
            row.actualtcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount)) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;

                var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

                var port = $scope.disbursementAccount.portCode;
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")))
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);

                   
                }else if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);  
                } else{
                    
                    if (bcAmt > totalPerAmt) {
                        if ($scope.voyagecount == "false") {

                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            row.actualtcAmount = ""
                        } else {

                            row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                            $scope.calTaxAmount(row);
                        }
                    }

                    else {

                        row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                        $scope.calTaxAmount(row);
                    }
                }
               

                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.actualbcAmount = 0;
                row.actualtcAmount = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }

            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
            //             
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //             
            // $scope.disbursementAccount.totalActualTCAmount = totalAmt;

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the TC Amount in Row" + (index + 1));
        }

    }
    // for less then 10% condition

    $scope.actualamountCalculationTCTableCond = function(tcAmount, index, row) {
        if (row.expenseType == "" || row.expenseType == null || row.expenseType == undefined) {
            row.actualbcAmount = 0;
            row.actualtcAmount = 0;
            logger.logerror("Please select Expense Type");
        }
        if (!isNaN(tcAmount) && tcAmount != 0) {
            if (parseFloat(row.exchangeRate) != 0 && row.exchangeRate != "" && !isNaN(row.exchangeRate)) {
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100)/100;
                
                row.select = true;

                var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;

                var port = $scope.disbursementAccount.portCode;
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")))  
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);
                   
                }else if(row.expense == "IMMIGRATION CLEARANCE CHARGES" && port.includes("AEKHL")){
                    
                    if(tcAmount < 66 || tcAmount > 132 ){
                        logger.logError("Actual TC Amount should between 66 to 132")
                        row.actualtcAmount = ""
                        row.select = false;
                    }
                                       
                }else if((port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNTAO") || port.includes("CNXMN") || port.includes("CNDCB")
                        || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                    
                    row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                    $scope.calTaxAmount(row);  
                }else{
                    
                    row.select = true;
                    if (bcAmt > totalPerAmt) {
                        if ($scope.voyagecount == "false") {

                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            row.actualtcAmount = ""
                            row.select = false;
                        } else {

                            row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                            $scope.calTaxAmount(row);
                        }
                    } else if (bcAmt < totalPerAmtless) {
                        

                        
                        if((port.includes("ADANI") && (row.expense == "HATCH COVER CHARGES" || row.expense == "GEAR BOX CHARGES"))){
                            
                            row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                            $scope.calTaxAmount(row);
                            
                        }else{
                          
                            /* if ($scope.voyagecount == "false"){ */

                            logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                            row.actualtcAmount = ""
                            row.select = false;
                            /*
                             * }else{
                             * 
                             * row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                             * $scope.calTaxAmount(row); }
                             */
                        }
                        
                    
                    } else {

                        row.actualbcAmount = parseFloat(bcAmt).toFixed(2);
                        $scope.calTaxAmount(row);
                    }
                    
                }
                

                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                // row.exchangeRate=1.0;
                // var bcAmt = Math.floor((parseFloat(tcAmount) /
                // row.exchangeRate)*100/100);
                row.actualbcAmount = 0;
                row.actualtcAmount = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
            }

            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
            //             
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //             
            // $scope.disbursementAccount.totalActualTCAmount = totalAmt;

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the TC Amount in Row" + (index + 1));
        }

    }

    //

    $scope.actualamountCalculationBCTable = function(bcAmount, index, row) {

        if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount)) {
            if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
                console.log("test");
                row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                $scope.calTaxAmount(row);

                var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                var port = $scope.disbursementAccount.portCode;
                if((row.expense == "GARBAGE" && ( port.includes("SAJUB") || port.includes("SADMM") || port.includes("SARGT")  || port.includes("SAJED") || port.includes("SASCT") || port.includes("NCT")) )  
                        || (port.includes("JEA") && row.expense == "TUG USAGE CHRGS") || (port.includes("CNSHK") && row.expense == "HKG 2 ND PILOTAGE PACKAGE") 
                        || (port.includes("INHZA") && row.expense == "GANGWAY CHARGES")){
                    
                    row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
                    $scope.calTaxAmount(row);
 }else if(row.expense == "Terminal Stevedore" && ( port.includes("CNDCB") )){
                    
                    row.actualbcAmount = parseFloat(bcAmount).toFixed(2);
                    $scope.calTaxAmount(row);
                   
                }else{
                    
                    if (bcAmount > totalPerAmt) {
                        if ($scope.voyagecount == "false") {

                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            row.actualbcAmount = ""
                        }
                    }
                    
                }
                

                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.actualbcAmount = 0;
                row.exchangeRate = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }

            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
            //                 
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(bcAmount) ;
            //                 
            // $scope.disbursementAccount.totalActualBCAmount = totalAmt;

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }
    // FOR LESS THEN 10% CONDITION
    $scope.actualamountCalculationBCTableCond = function(bcAmount, index, row) {
        if (bcAmount != 0) {
            if (row.actualbcAmount != "" && !isNaN(row.actualbcAmount) && parseFloat(row.actualbcAmount) != 0) {
                if (parseFloat(row.actualtcAmount) != 0 && row.actualtcAmount != "" && !isNaN(row.actualtcAmount)) {
                    console.log("test");
                    row.exchangeRate = (parseFloat(row.tcAmount) / parseFloat(bcAmount)).toFixed(2);
                    $scope.calTaxAmount(row);

                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;

                    if (bcAmount > totalPerAmt) {
                        if ($scope.voyagecount == "false") {

                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            row.actualbcAmount = ""
                        }
                    } else if (bcAmount < totalPerAmtless) {
                        /* if ($scope.voyagecount == "false"){ */

                        logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                        row.actualbcAmount = ""
                        /* } */
                    }

                    // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                } else {
                    row.actualbcAmount = 0;
                    row.exchangeRate = 0;
                    $scope.calTaxAmount(row);
                    // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }

                // var beforeAmount=
                // parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
                //                 
                // var totalAmt = parseFloat(beforeAmount) +
                // parseFloat(bcAmount) ;
                //                 
                // $scope.disbursementAccount.totalActualBCAmount = totalAmt;

                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

            }
        } else {
            row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            logger.logError("Please enter the BC Amount in Row" + (index + 1));
        }
    }

    

 // operation

    
    $scope.actualamountCalculationTCTableOpr = function(tcAmountOpr, index, rowOpr) {

        if (rowOpr.expenseTypeOpr == "" || rowOpr.expenseTypeOpr == null || rowOpr.expenseTypeOpr == undefined) {
            rowOpr.actualbcAmountOpr = 0;
            rowOpr.actualtcAmountOpr = 0;
            logger.logerror("Please select Expense Type");
            
        }/*else if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr =="EC008"  ){*/
            
            if(rowOpr.bcAmountOpr =="" || rowOpr.bcAmountOpr == null || rowOpr.bcAmountOpr == undefined || rowOpr.bcAmountOpr =="0"){
                rowOpr.bcAmountOpr = 0;
            }
            
            if (!isNaN(tcAmountOpr)) {
                if (parseFloat(rowOpr.exchangeRateOpr) != 0 && rowOpr.exchangeRateOpr != "" && !isNaN(rowOpr.exchangeRateOpr)) {
    
                    var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
                    var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;
    
                    var bcAmtOpr = parseFloat(tcAmountOpr) / rowOpr.exchangeRateOpr;
    
                    if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr =="EC008" || rowOpr.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019"){
                        if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                            
                            row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                            
                        } else if(rowOpr.expenseTypeOpr !="EC008"){
                           if(row.expenseTypeOpr =="EC012" && port.includes("CNDCB") ){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               //$scope.calTaxAmountOpr(row);
                              
                           }else{


                        if (bcAmtOpr > totalPerAmtOpr) {
                            if ($scope.voyagecount == "false") {
        
                                logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                rowOpr.actualtcAmountOpr = ""
                            } else {
                                rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                $scope.calTaxAmountOpr(rowOpr);
                            }
                        } else if (bcAmtOpr < totalPerAmtOpr) {
                            if ($scope.voyagecount == "false" && (rowOpr.expenseTypeOpr != "EC020")) {
        
                                logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                rowOpr.actualtcAmountOpr = ""
                            } else {
                                rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                $scope.calTaxAmountOpr(rowOpr);
                            }
                        }
        
                        else {
        
                        
                            
                            if(rowOpr.expenseTypeOpr != "EC020"){
                                
                                rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                $scope.calTaxAmountOpr(rowOpr);
                                
                                }else{
                                    
                                    if(bcAmtOpr > parseFloat(rowOpr.bcAmountOpr)){
                                        
                                        logger.logError("Actual BC Amount should not greater than BC amount")
                                        rowOpr.actualtcAmountOpr = ""
                                        
                                        
                                    }else{
                                        
                                        rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                        $scope.calTaxAmountOpr(rowOpr);
                                        
                                    }
                                    
                                    
                                }
                        }
                           }
                       
                           }else{
                           
                           if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                   || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && rowOpr.expenseTypeOpr =="EC009")){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               
                           } else if($scope.disbursementAccount.supplierCode != 'VSIM0006'){

                           if (bcAmtOpr > totalPerAmtOpr) {
                               if ($scope.voyagecount == "false") {
           
                                   logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                   rowOpr.actualtcAmountOpr = ""
                               } else {
                                   rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                   $scope.calTaxAmountOpr(rowOpr);
                               }
                           } else if (bcAmtOpr < totalPerAmtOpr) {
                               if ($scope.voyagecount == "false") {
           
                                   logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                   rowOpr.actualtcAmountOpr = ""
                               } else {
                                   rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                                   $scope.calTaxAmountOpr(rowOpr);
                               }
                           }
                           }
                           
                           else {
                               
                               rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                               $scope.calTaxAmountOpr(rowOpr);
                           }
                           
                       }
                        
                    }else {
                        
                        rowOpr.actualbcAmountOpr = parseFloat(bcAmtOpr).toFixed(2);
                        $scope.calTaxAmountOpr(rowOpr);
                    }
                } else {
                    rowOpr.actualbcAmountOpr = 0;
                    rowOpr.actualtcAmountOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
                }
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
            } else {
                rowOpr.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        /*}*/

    }
    
    
   // EC003 = THC
  // EC008 = Slot
   // EC009 = T/S THC
    // for less then 10% validation
    $scope.actualamountCalculationTCTableCondOpr = function(tcAmount, index, row) {

        if (row.expenseTypeOpr == "" || row.expenseTypeOpr == null || row.expenseTypeOpr == undefined) {
            row.actualbcAmountOpr = 0;
            row.actualtcAmountOpr = 0;
            logger.logerror("Please select Expense Type");
            
        }/*
             * else if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr
             * =="EC008" ){
             */
            
            if(row.bcAmountOpr =="" || row.bcAmountOpr == null || row.bcAmountOpr == undefined || row.bcAmountOpr =="0"){
                row.bcAmountOpr = 0;
            }
            
            if (!isNaN(tcAmount) && tcAmount != 0) {
                row.select = true;
                if (parseFloat(row.exchangeRateOpr) != 0 && row.exchangeRateOpr != "" && !isNaN(row.exchangeRateOpr)) {
                    var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRateOpr) * 100) / 100;

                    var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;

                    var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                    var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;

                    var bcAmt = parseFloat(tcAmount) / row.exchangeRateOpr;
                    
                    if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr =="EC008" || row.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015"  || row.expenseTypeOpr =="EC019"){
                    // if($scope.disbursementAccount.agent != 'VSIM0006' &&
                    // row.expenseTypeOpr !="EC008"){
                       if(row.expenseTypeOpr != "EC008" ){
                           if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                   || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               
                           } else if((row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013") && (port.includes("CNDCB")|| port.includes("CNNGB") || 
                                   port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO") || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK"))){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               //$scope.calTaxAmountOpr(row);
                              
                           }else if((row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013" || row.expenseTypeOpr =="EC015") && port.includes("KRPUS") ){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                              
                           } else{

                                if (bcAmt > totalPerAmt) {
        
                                    logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                    row.actualtcAmountOpr = ""
                                    row.select = false;
        
                                } else if (bcAmt < totalPerAmtless) {
                                    
                                    if(row.expenseTypeOpr !="EC020"){
        
                                    logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                    row.actualtcAmountOpr = ""
                                    row.select = false;
                                    }else{
                                        
                                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                        $scope.calTaxAmountOpr(row);
                                        
                                    }
        
                                } else {
        
                                  
                                    
                                    if(row.expenseTypeOpr != "EC020"){
                                        
                                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                        $scope.calTaxAmountOpr(row);
                                        
                                        }else{
                                            
                                            if(bcAmt > parseFloat(row.bcAmountOpr)){
                                                
                                                logger.logError("Actual BC Amount should not greater than BC amount")
                                                row.actualtcAmountOpr = ""
                                                    row.select = false;  
                                                
                                                
                                            }else{
                                                
                                                row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                                $scope.calTaxAmountOpr(row);
                                                
                                            }
                                            
                                            
                                        }
                                }
                           
                           }
                       }else{
                           if(port.includes("CNDCB")|| port.includes("CNNGB") || port.includes("CNSHA") || port.includes("CNXMN") || port.includes("CNTAO")
                                   || port.includes("KRPUS") || port.includes("PSA") || port.includes("CNSHK") || (port.includes("INCOK") && row.expenseTypeOpr =="EC009")){
                               
                               row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                               
                           } else if($scope.disbursementAccount.supplierCode != 'VSIM0006'){
                               if (bcAmt > totalPerAmt) {

                                   logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                   row.actualtcAmountOpr = ""
                                   row.select = false;

                               } else if (bcAmt < totalPerAmtless) {

                                   logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                   row.actualtcAmountOpr = ""
                                   row.select = false;

                               } else {

                                   row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                                   $scope.calTaxAmountOpr(row);
                               }

                           }

                       else {

                           row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                           $scope.calTaxAmountOpr(row);
                       }
                           
                       }
                }
                    
                    
                    
                    else{
                        row.actualbcAmountOpr = parseFloat(bcAmt).toFixed(2);
                        $scope.calTaxAmountOpr(row);
                    }
                } else {
                    row.actualbcAmountOpr = 0;
                    row.actualtcAmountOpr = 0;
                    $scope.calTaxAmountOpr(row);
                    logger.logError("Please enter the Exchange Rate in Row" + (index + 1));
                }
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);

            } else {
                row.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(row);
                if (row.actualbcAmountOpr != 0) {
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }
            }
        /* } */
        
    }

 
    $scope.actualamountCalculationBCTableOpr = function(bcAmountOpr, index, rowOpr) {

        if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr =="EC008"  || rowOpr.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019" ){
           // if($scope.disbursementAccount.agent != 'VSIM0006' &&
            // rowOpr.expenseTypeOpr !="EC008"){

            if (rowOpr.actualbcAmountOpr != "" && !isNaN(rowOpr.actualbcAmountOpr)) {
                if (parseFloat(rowOpr.actualtcAmountOpr) != 0 && rowOpr.actualtcAmountOpr != "" && !isNaN(rowOpr.actualtcAmountOpr)) {
                    rowOpr.exchangeRateOpr = (parseFloat(rowOpr.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                    $scope.calTaxAmountOpr(rowOpr);
    
                    var PerAmtOpr = (parseFloat(rowOpr.bcAmountOpr) * 10) / 100
                    var totalPerAmtOpr = parseFloat(rowOpr.bcAmountOpr) + PerAmtOpr;
    
                    if (bcAmountOpr > totalPerAmtOpr) {
                        if ($scope.voyagecount == "false") {
    
                            logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                            rowOpr.actualbcAmountOpr = ""
                        }
                    } else if (bcAmountOpr < totalPerAmtOpr) {
                        if ($scope.voyagecount == "false") {
                            if(rowOpr.expenseTypeOpr != "EC020"){
                            logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                            rowOpr.actualbcAmountOpr = ""
                            }
                        }
                    }
                      else{
                        if(rowOpr.expenseTypeOpr == "EC020"){
                        if ($scope.voyagecount == "false") {
                            
                            if(bcAmountOpr>parseFloat(rowOpr.bcAmountOpr))
                            
                            logger.logError("Actual BC Amount should not greater than BC amount")
                            rowOpr.actualbcAmountOpr = ""
                        }
                        }
                        
                        
                    }
    
                } else {
                    rowOpr.actualbcAmountOpr = 0;
                    rowOpr.exchangeRateOpr = 0;
                    $scope.calTaxAmountOpr(rowOpr);
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }
    
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
            } else {
                rowOpr.actualtcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the BC Amount in Row" + (index + 1));
            }
        }
        
    }
    
    
    $scope.actualamountCalculationBCTableCondOpr = function(bcAmountOpr, index, row) {
        
        if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr =="EC008"  || row.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019" ){
           // if($scope.disbursementAccount.agent != 'VSIM0006' &&
            // row.expenseTypeOpr !="EC008"){
            if (bcAmountOpr != 0) {
                if (row.actualbcAmountOpr != "" && !isNaN(row.actualbcAmountOpr) && parseFloat(row.actualbcAmountOpr) != 0) {
                    if (parseFloat(row.actualtcAmountOpr) != 0 && row.actualtcAmountOpr != "" && !isNaN(row.actualtcAmountOpr)) {
                        
                        row.exchangeRateOpr = (parseFloat(row.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                        $scope.calTaxAmountOpr(row);
    
                        var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                        var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
    
                        var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                        var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;
    
                            if (bcAmountOpr > totalPerAmt) {
                                if ($scope.voyagecount == "false") {
    
                                    logger.logError("Actual BC Amount should not increase more than 10 Percentage")
                                    row.actualbcAmountOpr = ""
                                }
                            } else if (bcAmountOpr < totalPerAmtless) {
                                
                                if(row.expenseTypeOpr != "EC020"){
                                
                                logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                row.actualbcAmountOpr = ""
                                }
                            }
                            else{
                                if(row.expenseTypeOpr == "EC020"){
                                if ($scope.voyagecount == "false") {
                                    
                                    if(bcAmountOpr>parseFloat(row.bcAmountOpr))
                                    
                                    logger.logError("Actual BC Amount should not greater than BC amount")
                                    row.actualbcAmountOpr = ""
                                }
                                }
                                
                                
                            }
                    } else {
                        row.actualbcAmountOpr = 0;
                        row.exchangeRateOpr = 0;
                        $scope.calTaxAmountOpr(row);
                        logger.logError("Please enter the TC Amount in Row" + (index + 1));
                    }
    
                    $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
                }
            } else {
                row.actualtcAmountOpr = 0;
                $scope.calTaxAmountOpr(row);
                logger.logError("Please enter the BC Amount in Row" + (index + 1));
            }
        }
        
    }
    
    //
       
    $scope.approveProAllocation = function(disbursementAccount) {
        

        var obj = {

            supplierCode : disbursementAccount.supplierCode,
            supplierName : disbursementAccount.supplierName,
            vesselName : disbursementAccount.vesselName,
            vesselCode : disbursementAccount.vesselCode,
            voyageNo : disbursementAccount.voyageNo,
            monthOfYear : $scope.monthYear,
            portCode : disbursementAccount.portCode,
        }

        disbursementService.setObject(obj);

        $window.open('/MARSALINER/#/controlscreen/provisionalAccountsAdd?portCode=' + obj.portCode + '&monthOfYear=' + obj.monthOfYear + '&supplierCode=' + obj.supplierCode + '&supplierName=' + obj.supplierName + '&vesselCode=' + obj.vesselCode + '&vesselName=' + obj.vesselName + '&voyageNo=' + obj.voyageNo);

    }

    $scope.rejectAllocation = function(disbursementAccount) {
        

        var obj = {

            supplierCode : disbursementAccount.supplierCode,
            supplierName : disbursementAccount.supplierName,
            vesselName : disbursementAccount.vesselName,
            vesselCode : disbursementAccount.vesselCode,
            voyageNo : disbursementAccount.voyageNo,
            monthOfYear : $scope.monthYear,
            portCode : disbursementAccount.portCode,
        }

        disbursementService.setObject(obj);

        $window.open('/MARSALINER/#/controlscreen/provisionalAccountsAdd?portCode=' + obj.portCode + '&monthOfYear=' + obj.monthOfYear + '&supplierCode=' + obj.supplierCode + '&supplierName=' + obj.supplierName + '&vesselCode=' + obj.vesselCode + '&vesselName=' + obj.vesselName + '&voyageNo=' + obj.voyageNo);

    }

});
'use strict';
app.controller('empAttendenceAddStatusCtrl', function($scope,$stateParams, $rootScope, $http,$injector, $location, logger, $log, ngDialog, $modal, utilsService,validationService,toaster,sharedProperties, $state) { 


$scope.index=[];
$scope.checked = [];
var index="";
$scope.itemsByPage =150 ;
$scope.offsetCount = 0;
$scope.limitCount = 1000;
$scope.isDelete = true;
$scope.numPages = 0;
$scope.edit = false;


$scope.supplierstat = {
supplierCode: '',
monthYear:''    
};

if($scope.disbursementAccount.supplierCode != "" && $scope.disbursementAccount.supplierCode != undefined && $scope.disbursementAccount.supplierCode == null){
 
    $http.post('app/agencyJob/mda?supplierCode='+$scope.disbursementAccount.supplierCode).success(function(datas){
        $scope.supplierstat.monthYear = datas.monthOfYear;
        
    });
}

        
$scope.cancel =function(){
$scope.search();
ngDialog.close();

}



$scope.supplierstat.supplierCode = $scope.supplierCode;
$scope.supplierstat.monthYear = $scope.monthYear;
$scope.disbursementAccount.monthOfYear = $scope.monthYear







}); //controller end

app.controller('additionalChargeBreakupCtrl', function($scope,row,row1, ngDialog,toaster, $stateParams,$injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties,$controller, $window) {
    
   
    /*$scope.disbursementAccount = {
            disbursemnetCode : '',
            disdisbursemnetDate : '',
            companyCode : '',
            companyName : '',
            supplierName : '',
            supplierCode : '',
            vesselName : '',
            vesselCode : '',
            month : 0,
            year : 0,
            voyageNo : '',
            disbursementMode : 'F',
            portName : '',
            portCode : '',
            portSequence : 0,
            agentName : '',
            slotAccName : '',
            slotAccCode : 'BA1000',
            partyInvoiceNo : '',
            partyInvoiceDate : '',
            purchaseNo : '',
            dueDate : '',
            currencyCode : '',
            currencyName : '',
            exchangeRate : 0.0,
            amountLocal : 0.0,
            amountUsd : 0.0,
            description : '',
            arrivalDate : '',
            sailedDate : '',
            grt : 0,
            nrt : 0,
            status : '',
            submit:'',
            createdBy : '',
            submittedBy : '',
            monthOfYear : '',
            containerList : [],
            credittables : [],
            operationtables : [],

            delDtlIds : [],
            totalLocalAmount : 0.0,
            totalUsdAmount : 0.0,
            grandTotalLocalAmount : 0.0,
            grandTotalUsdAmount : 0.0,
            outBoundLaden : 0,
            outBoundEmpty : 0,
            inBoundLaden : 0,
            inBoundEmpty : 0,
            outBoundLaden40 : 0,
            outBoundEmpty40 : 0,
            inBoundLaden40 : 0,
            inBoundEmpty40 : 0,
            indiaPort : false,
            status :'',
            files : [],
            message : ''

        };*/
    
    
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }
    
    $scope.tally=false;
    $scope.lashing=false;
    var portCode = row1.portCode.split("-");
    var port = portCode[1];
    $scope.port = port;
    
    
        $scope.details.voyageCode=row1.voyageNo;
        $scope.details.portCode=row1.portCode;
        
         if(row.expenseTypeOpr == 'EC013'){
            $scope.details.expenseTypeOpr = 'EC013';
            $scope.tally=true; 
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.additionalChargeLoad = response.credittables; 
                $scope.additionalChargeDischarge = response.operationtables;  
                $scope.total1 = response.totalActualTCAmount;
                $scope.total2 = response.totalActualBCAmount;
                           
           });   
            
        }/*else if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $scope.port = port;
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }*/else if(row.expenseTypeOpr == 'EC015' || row.expenseTypeOpr == 'EC019'){
            $scope.details.expenseTypeOpr = 'EC015';
            $scope.lashing=true; 
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.additionalChargeLoad = response.credittables; 
                $scope.additionalChargeDischarge = response.operationtables;  
                $scope.total1 = response.totalActualTCAmount;
                $scope.total2 = response.totalActualBCAmount;
                           
           });   
            
        }else{
            /*$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
               
                 $scope.chargesOprList = response;  
                 
                 
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
                 } 
             
                  
           }); */  
        }
            
        
       
    
    
  //edit
    /*var agencyTariffCode = $scope.agencyTariffCode 
    if(agencyTariffCode != null){

          $http.post($stateParams.tenantid+'/app/agencyTariffDetails/edit', agencyTariffCode).success(function(datas) {
                if (datas.success == true) {
                    $scope.agencyTariffView=datas.lAgencyTariffDetailViewBean[0];
                    $scope.agencyTariffViewNextVoyList=datas.lAgencyTariffDetailViewBeanNextVoyage;
                    $scope.agencyTariffViewNextVoy=datas.lAgencyTariffDetailViewBeanNextVoyage[0];
                }
            });
    }*/
    
    
    
    
    
    
    $scope.cancel=function(){
        
        ngDialog.close();
    }
    /*$scope.viewbreakUp=function(agencyTariffView){
        ;
        var data =agencyTariffView.port+"_"+agencyTariffView.voyage;
        $location.path("/controlscreen/tariff/agencytariffbreakupCalc/"+data);
    }*/
    /*$scope.viewbreakUp=function(agencyTariffView){
        ;
        var agencyTariffCode =agencyTariffView.port+"_"+agencyTariffView.voyage;
    $state.go('app.finance.controlscreen.agencytariffdetail.view1',{agencyTariffCode:agencyTariffCode});
    }*/
});



app.controller('additionalChargeBreakupCtrl1', function($scope,row,row1, ngDialog,toaster, $stateParams,$injector, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties,$controller, $window) {
    
    
    $scope.details = {

            voyageCode : '',
            portCode : '',
            accountHeadCode : '',
            expenseTypeOpr :''
            
    }
    
    $scope.tally=false;
    $scope.lashing=false;
    var portCode = row1.portCode.split("-");
    var port = portCode[1];
    $scope.port = port;
    
    
        $scope.details.voyageCode=row1.voyageNo;
        $scope.details.portCode=row1.portCode;
        
          if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $scope.port = port;
            $http.post('app/agencyJob/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.additionalChargeLoad = response.credittables; 
                $scope.additionalChargeDischarge = response.operationtables;  
                $scope.total1 = response.totalActualTCAmount;
                $scope.total2 = response.totalActualBCAmount;
                           
           });   
            
        }else{
            /*$http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
               
                 $scope.chargesOprList = response;  
                 
                 
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
                 } 
             
                  
           }); */  
        }
            
  
    
    $scope.cancel=function(){
        
        ngDialog.close();
    }
    
});
app.controller('PortTariffDetailAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams,port,expense) {

    //$scope.vesselList = [];
    //$scope.voyageList = [];
    //$scope.testcalculaton = [];
    //$scope.portTariffUnit = [];
    $scope.edit = false;
    $scope.expense=expense;
    $scope.port12 = port;
    var s = $scope.port12.substring(0,1);
    $scope.portsequence = s;
    $scope.port123 = $scope.port12.substring(2);



    $scope.porttariff = {
        "tariffCode" : $stateParams.tariffcode,
        "portCode" : '',
        "arrivalDate" : new Date(),
        "berthedDate" : new Date(),
        "departureDate" : new Date(),
        "tugBerthNo" : "",
        "tugUnberthNo" : "",
        "tugHrsBerth" : "",
        "tugHrsUnberth" : "",
        "currency" : "",
        "exchangeRate" : '',
        "othrs" : '',
        "granehrs" : '',
        "distons" : '',
        "loadtons" : '',
        "pilotage" : '',
        "unberth" : '',
        "hatchcover" : '',
        "gearbox" : '',
        "units" : '1',
        "nohrs" : '',
        "nomoves" : '',
        "noday" : '1',
        "na" : '1',
        "grt" : '',
        "nrt" : '',
        "assist" : '1',
        "nocall" : '1',
        "tughrs" : '4',
        "berthhrs" : '',
        "anchhrs" : '',
        "tcall" : '1',
        "loa" : '',
        "total":0.0,
        "totalUsd":0.0
    };
    $scope.porttariff.vesselCode;
    /*$scope.porttariffs = {
        vessel : '',
        voyage : '',
        port : ''
    }*/
    $scope.cancel = function() {
        $location.path('/portTariffDetails/List');
    }
    $scope.getDropdownvalue = function() {
        
        
        
        

        $http.get('app/portTariffDetails/vessel?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.vesselList = datas.lPortTariffBean;
            var str =$scope.expense ;
            var res = str.replace("&", "@");

            $scope.obj = {
                vessel : $scope.disbursementAccount.vesselCode,
                voyage : $scope.disbursementAccount.voyageNo,
                port : $scope.port123,
                portseq : $scope.portsequence,
                expense1:res,

                grt : $scope.porttariff.grt
            }
            $http.post('app/portTariffDetails/editDetails1', $scope.obj).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;
                $http.get('app/portTariffDetails/portTariffTest1?vessel='+$scope.portTariffdetails[0].vesselCode+"&voyage="
                        +$scope.portTariffdetails[0].voyageCode+"&port="+$scope.portTariffdetails[0].portCode+"&portseq="+$scope.portTariffdetails[0].portseq+"&expense1="+res).success(function(handdatas) {
                            
                            handsontableforport(handdatas.listData);
                }).error(function(data) {

                });
              
                $scope.porttariff.vesselCode = $scope.portTariffdetails[0].vesselCode;
                $scope.porttariff.voyageCode = $scope.portTariffdetails[0].voyageCode;
                $scope.porttariff.portCode = $scope.portTariffdetails[0].portCode;
                $scope.porttariff.portseq = $scope.portTariffdetails[0].portseq;
                $scope.vessel = $scope.portTariffdetails[0].vesselCode;
                $scope.voyage = $scope.portTariffdetails[0].voyageCode;
                $scope.port = $scope.portTariffdetails[0].portseq + '-' + $scope.portTariffdetails[0].portCode;
                var obj = $filter('filter')($scope.vesselList, {
                    vesselCode : $scope.portTariffdetails[0].vesselCode
                });
                
                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag)) + (parseFloat(tagsail));
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $scope.porttariff.arrivalDate = $scope.portTariffdetails[0].arrivalDate;
                $scope.porttariff.berthedDate = $scope.portTariffdetails[0].berthedDate;
                $scope.porttariff.departureDate = $scope.portTariffdetails[0].departureDate;
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

            
            }).error(function(data) {

            });
        }).error(function(data) {

        });

    }
    $('#arrivalDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#berthedDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $('#departureDateTime').datetimepicker({
        format : 'DD/MM/YYYY HH:mm'
    })
    $scope.getDropdownvalue();

    $scope.onSubmit = function(porttariff) {

        $scope.porttariff.vesselCode = $scope.porttariff.vesselCode;
        $scope.porttariff.voyageCode = $scope.porttariff.voyageCode;
        $scope.porttariff.portCode = $scope.porttariff.portCode;
        $scope.porttariff.portseq = $scope.porttariff.portseq;
        $scope.porttariff.portCode = $scope.porttariff.portCode;
        $scope.porttariff.vessel = $scope.porttariffs.vesselCode;
        $scope.porttariff.voyage = $scope.porttariffs.voyageCode;
        $scope.porttariff.port = $scope.porttariff.portCode;

        $scope.porttariff.tariffCode = $stateParams.tariffcode;

        $scope.porttariff.arrivalDate = $filter('date')($('#arrivalDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.departureDate = $filter('date')($('#departureDate').val(), 'MM/dd/yyyy HH:mm');
        $scope.porttariff.berthedDate = $filter('date')($('#berthedDate').val(), 'MM/dd/yyyy HH:mm');
         console.log($scope.porttariff);

        $http.post('app/agencyJob/updatetraiff', $scope.porttariff).success(function(datas) {
            if (datas.success == true) {
                logger.logSuccess("Data Updated Successfully");
                $location.path('/portTariffDetails/List');
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.onSelectportseq = function($item) {
        if ($scope.porttariffs.port != '' && $scope.porttariffs.port != undefined) {

            $scope.obj = {
                vesselCode : $scope.porttariffs.vessel.vesselCode,
                voyageCode : $scope.porttariffs.voyage.voyageCode,
                portCode : $scope.porttariffs.port.portCode,
                portseq : $scope.porttariffs.port.portseq,
                grt : $scope.porttariff.grt
            }
            $scope.portTariffdetails = [];
            $http.post('app/portTariffDetails/vesseldetails', $scope.obj).success(function(datas) {
                $scope.portTariffdetails = datas.lPortTariffBean;

                $scope.porttariff.arrivalDate = new Date($scope.portTariffdetails[0].arrivalDate);
                $scope.porttariff.berthedDate = new Date($scope.portTariffdetails[0].berthedDate);
                $scope.porttariff.departureDate = new Date($scope.portTariffdetails[0].departureDate);
                $scope.porttariff.tugBerthNo = $scope.portTariffdetails[0].tugBerthNo;
                $scope.porttariff.tugUnberthNo = $scope.portTariffdetails[0].tugUnberthNo;
                $scope.porttariff.tugHrsBerth = $scope.portTariffdetails[0].tugHrsBerth;
                $scope.porttariff.tugHrsUnberth = $scope.portTariffdetails[0].tugHrsUnberth;
                $scope.porttariff.currency = $scope.portTariffdetails[0].currency;
                $scope.porttariff.hatchcover = $scope.portTariffdetails[0].hatchcover;
                $scope.porttariff.gearbox = $scope.portTariffdetails[0].gearbox;
                $scope.porttariff.nohrs = $scope.portTariffdetails[0].nohrs;
                $scope.porttariff.nomoves = $scope.portTariffdetails[0].nomoves;
                $scope.porttariff.grt = $scope.portTariffdetails[0].grt;
                $scope.porttariff.nrt = $scope.portTariffdetails[0].nrt;
                $scope.porttariff.loa = $scope.portTariffdetails[0].loa;
                $scope.porttariff.loadtons = $scope.portTariffdetails[0].loadtons;
                $scope.porttariff.distons = $scope.portTariffdetails[0].distons;
                $scope.porttariff.exchangeRate = $scope.portTariffdetails[0].exchangeRate;

                var tag = $scope.porttariff.tugBerthNo;
                var berth = $scope.porttariff.tugHrsBerth;
                var tagsail = $scope.porttariff.tugUnberthNo;
                var unberth = $scope.porttariff.tugHrsUnberth;

                $scope.porttariff.noday = parseInt(Math.ceil($scope.porttariff.nohrs / 24));

                var arr = [];
                arr[0] = berth;
                if (berth != null) {

                    if (berth.indexOf(":") != -1)
                        arr = berth.split(":");
                }

                var BERTHHRS = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsBerth = BERTHHRS;
                var arr = [];
                arr[0] = unberth;
                if (unberth != null) {

                    if (unberth.indexOf(":") != -1)
                        arr = unberth.split(":");
                }

                var UNBERTH = parseFloat(arr[0] == null || arr[0] == '' ? "1" : arr[0]);
                $scope.porttariff.tugHrsUnberth = UNBERTH;
                $scope.porttariff.tughrs = (parseFloat(tag) * BERTHHRS) + (parseFloat(tagsail) * UNBERTH);
                $scope.porttariff.tughrs = Math.round($scope.porttariff.tughrs);
                if ($scope.porttariff.tughrs == 0)
                    $scope.porttariff.tughrs = 4;

                $http.post('app/portTariffDetails/CalculationPortdetails', $scope.porttariff).success(function(datas) {

                    var data = [];

                    var date1 = new Date($scope.porttariff.departureDate);
                    var date2 = new Date($scope.porttariff.berthedDate);
                    var diff = date1.getTime() - date2.getTime();
                    var days = Math.abs(diff / (1000 * 60 * 60 * 24));

                    var diffDays = $scope.porttariff.othrs;

                    var dataa = [ [ "VESSEL", $scope.porttariffs.vessel.vesselCode, "Voyage ", $scope.porttariffs.voyage.voyageCode, "", "", "", "" ], [ "NO OF DAYS", parseFloat(Math.round($scope.porttariff.nohrs / 24)).toFixed(2), "NO OF TUG HOURS", parseFloat(parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo)).toFixed(2), "", "", "", "" ], [ "PORT", $scope.porttariff.portCode, "NO OF HOURS", $scope.porttariff.nohrs.toFixed(2), "", "", "", "" ], [ "GRT", $scope.porttariff.grt, "NRT", $scope.porttariff.nrt, "", "", "", "" ], [ "HATCH COVER MOVES", $scope.porttariff.hatchcover, "GEAR BOX", $scope.porttariff.gearbox, "", "", "", "" ], [ "BERTHED ON", $scope.porttariff.berthedDate, "SAILED ON", $scope.porttariff.departureDate, "ARRIVAL TIME", $scope.porttariff.arrivalDate, "", "" ], [ "UNITS (8HR SLAB)", parseFloat(days * 24).toFixed(2), "", "", "", "", "" ], [ " ", "", " ", "", "", "", "", "" ], [ " ", "", "RATE", "Currency", "Exchange Rate", "Calculation", "Local", "USD" ] ]

                    var portList = [];
                    angular.forEach(datas.listData, function(list, idx) {

                        angular.forEach(list, function(calcu, idx) {
                            var details = [];
                            if (idx != 0 && idx != list.length - 2 && idx != list.length - 1 && idx != list.length - 3 && idx != list.length - 4) {

                                details.push(calcu[0]);
                                details.push(calcu[2]);
                                details.push(calcu[1]);

                                if (calcu[3] != undefined && calcu[3] != '') {
                                    details.push(list[0]);
                                    details.push(list[list.length - 3]);
                                    details.push(calcu[3]);
                                    details.push(calcu[4].toFixed(2));
                                    var usdvalue = parseFloat(parseFloat(calcu[4]) / parseFloat(list[list.length - 3])).toFixed(2);
                                    var resusd = isNaN(usdvalue) ? "" : usdvalue;
                                    details.push(resusd);

                                } else {
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                    details.push("");
                                }
                                details.push(list[list.length - 2]);
                                //  details.push(list[list.length - 3]);
                                dataa.push(details)
                            }

                        });

                    });
                    console.log(dataa);
                    var total = 0.0;
                    var totalusd = 0.0;
                    angular.forEach(dataa, function(list, idx) {
                        if (list[6] != "" && list[7] != "") {

                            total = parseFloat(total) + parseFloat(isNaN(list[6]) ? 0 : list[6]);
                            totalusd = parseFloat(totalusd) + parseFloat(isNaN(list[7]) ? 0 : list[7]);
                            console.log(total + '---' + totalusd);
                        }
                    });
                    var servicecount = 0;
                    if (servicecount > 0) {
                        dataa.push([ "", "", "", "", "", "SERVICE TAX", parseFloat((total * 14) / 100).toFixed(2), parseFloat((totalusd * 14) / 100).toFixed(2) ]);
                        total = total + (total * 14) / 100;
                        totalusd = totalusd + (totalusd * 14) / 100

                    }
                    dataa.push([ "", "", "", "", "", "TOTAL", parseFloat(total).toFixed(2), parseFloat(totalusd).toFixed(2) ]);
                    handsontableforport(dataa);

                    $scope.tabdata = angular.copy(datas.lPortTariffBean);
                }).error(function(data) {

                });
            }).error(function(data) {

            });

        }

    };

    

    function handsontableforport(data) {
     
//        alert(6);
      
        var hot = $("#detailsdata").handsontable({
            data: data,
            minSpareRows: 1,
            colHeaders: true,
            rowHeaders: true,
            contextMenu: true,
            manualColumnResize: true,
            colWidths : [ 100, 150, 150, 150, 150, 150, 150, 150 ],
            formulas: true,
            afterChange: function(changedCells, source) {
                console.log(source, 'changedCells: ', changedCells);
                if(source === 'alter' || source === 'edit' || source === 'autofill' || source === "loadData") {
                    changedCells = JSON.parse(JSON.stringify(changedCells));
                    
                  var handsondata = $("#detailsdata").handsontable("getData");
                  
                  console.log(handsondata);
                    
                    
                    var rowi, coli, newVal, computedVal;
                  
                    for(var i=0; i<handsondata.length; i++) {
                        if(data[i].length>0 && data[i][1]!=null && data[i][1]=="TOTAL"){

                          var  localVal = this.plugin.matrix.getItem(
                                    this.plugin.utils.translateCellCoords({row: i, col: 6})
                            );
                          var  localUsdVal = this.plugin.matrix.getItem(
                                  this.plugin.utils.translateCellCoords({row: i, col: 7})
                          );
                            if(localVal) {
                                    $scope.porttariff.total=localVal.value; 
                            }  
                            if(localUsdVal) {
                                $scope.porttariff.totalUsd=localUsdVal.value;
                             
                        }  
                    
                        }
                    }
                    
                }
            }
          })
    }

    $scope.grtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 1, parseFloat($scope.porttariff.grt).toFixed(2));
    }
    $scope.nrtchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 3, 3, parseFloat($scope.porttariff.nrt).toFixed(2));
    }
    $scope.nohrschange = function() {
        var days = Math.round($scope.porttariff.nohrs / 24)
        $('#detailsdata').handsontable('setDataAtCell', 1, 1, days.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 2, 3, parseFloat($scope.porttariff.nohrs).toFixed(2));
    }
    $scope.gearboxchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 3, parseFloat($scope.porttariff.gearbox).toFixed(2));
    }
    $scope.hatchcoverchange = function() {
        $('#detailsdata').handsontable('setDataAtCell', 4, 1, parseFloat($scope.porttariff.hatchcover).toFixed(2));
    }

    $scope.tugBerthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }
    $scope.tugUnberthNochange = function() {
        var tughrs = parseInt($scope.porttariff.tugBerthNo) + parseInt($scope.porttariff.tugUnberthNo);
        $('#detailsdata').handsontable('setDataAtCell', 1, 3, tughrs.toFixed(2));
    }

    $("#departureDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 3, $("#departureDate").val());

    });
    $("#arrivalDateTime").on("dp.change", function(e) {

        $('#detailsdata').handsontable('setDataAtCell', 5, 5, $("#arrivalDate").val());
    });

    $("#berthedDateTime").on("dp.change", function(e) {

        var date1 = new Date($("#departureDate").val());
        var date2 = new Date($("#berthedDate").val());
        var diff = date1.getTime() - date2.getTime();
        var days = Math.abs(diff / (1000 * 60 * 60 * 24));

        var diffDays = days * 24;

        $("#detailsdata").handsontable("setDataAtCell", 2, 3, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 6, 1, diffDays.toFixed(2));
        $('#detailsdata').handsontable('setDataAtCell', 5, 1, $("#berthedDate").val());
    });

    function firstRowRenderer(instance, td, row, col, prop, value, cellProperties) {
        Handsontable.renderers.TextRenderer.apply(this, arguments);
        td.style.fontWeight = 'bold';
        td.style.color = '#ffffff';
        td.style.background = '#5F9EA0';
    }
    
    
    
    /*$scope.refershdata=function(){
        var url = 'app/agencyJob/refresh';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.onSearch();
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }*/

    });



