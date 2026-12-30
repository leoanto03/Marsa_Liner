app.controller('VesselDisbursementAccountCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, $filter, sharedProperties, $state, disbursementService,$controller,$window ) {  

    $scope.pageCounters = [ 5, 10, 20, 50, 100, 500, 1000 ];
    $scope.index = [];
    $scope.checked = [];
    var index = "";
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;
    $scope.isTax = false;
    
    $scope.dataLoopCount = 0;
    $scope.showEmptyLabel = false;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];

    $scope.tempList = [];

    $scope.isAgent = true
    
    $scope.disbursementAccount = {
            supplierCode : '',
            month : '',
            year : '',
            portCode : '',
            disdisbursemnetDate: '',
            companyCode:'',
            credittables : [],
           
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

    $scope.disbursementAccount.disdisbursemnetDate = todayDate;
    
    $scope.yearList = [];
    for (var i = yyyy; i >= 2010; i--) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }
    
    $http.get('app/disbursementaccounting/supplier').success(function(data) {
        console.log("supplier");
        console.log(data);
        $scope.supplierList = data;

    }).error(function(data) {
    });
    
    $http.get('app/TransQuotSel/getPort').success(function(datas) {
        $scope.portList = datas;
   //     $scope.cleardata('fpod_id');
    }).error(function(data) {

    });

    // Add
    $scope.add = function() {
        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.add', {
            isedit : false
        });
    };

    $scope.edit = function(obj) {

        if (obj.submit == 'Submitted') {

            logger.logError("Can't be Edited. Already submitted");
        } else {

            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit', {
                disbursementAcctCode : obj.disbursemnetCode,
                isedit : true
            });
        }

    };

    
    $scope.searchList = function(){
        
        if($scope.disbursementAccount.supplierCode != null && $scope.disbursementAccount.supplierCode != undefined && $scope.disbursementAccount.supplierCode != ''){
            
            if($scope.disbursementAccount.portCode != null && $scope.disbursementAccount.portCode != undefined && $scope.disbursementAccount.portCode != ''){
                
                if($scope.disbursementAccount.month != null && $scope.disbursementAccount.month != undefined && $scope.disbursementAccount.month != ''){
                    
                    if($scope.disbursementAccount.year != null && $scope.disbursementAccount.year != undefined && $scope.disbursementAccount.year != ''){
                        
                        if($scope.disbursementAccount.companyCode != null && $scope.disbursementAccount.companyCode != undefined && $scope.disbursementAccount.companyCode != ''){

                            $http.get('app/disbursementaccounting/getVesselDa?port=' + $scope.disbursementAccount.portCode +'&month=' + $scope.disbursementAccount.month +'&year=' + $scope.disbursementAccount.year +'&agent=' + $scope.disbursementAccount.supplierCode +'&companyCode=' + $scope.disbursementAccount.companyCode).success(function(data) {

                                if(data.length>0){
                                   
                                    $scope.disbursementAccount.credittables = data;
                                    logger.logSuccess("Details fetched..");
                                    
                                }else{
                                    $scope.disbursementAccount.credittables = []
                                    logger.logError("No records found.."); 
                                }
                                
                                
                            }).error(function(data) {
                            });
                            
                        }else{
                            logger.logError("Please select the Company.."); 
                        }
                    }else{
                        logger.logError("Please select the Year..");
                    }
                }else{
                    logger.logError("Please select the Month..");
                }
            }else{
                logger.logError("Please select the Port..");
            }
        }else{
            logger.logError("Please select the Agent..");
        }
        
        
    }
    
    // DA Add
    $scope.add = function(disbursementAccount,voyage,port) {
        
        var voyage = voyage;
        var port = port;
        var isedit = false;
        var vesselCode = vesselCode;
        /*var url='/#/transaction/accountpayables/disbursementaccountingt/add/?port=' + port +'&month=' + $scope.disbursementAccount.month +'&year=' + $scope.disbursementAccount.year +'&agent=' + $scope.disbursementAccount.supplierCode +'&companyCode=' + $scope.disbursementAccount.companyCode +'&vesselName=' + $scope.disbursementAccount.credittables.vesselName +'&voyageNo=' + voyage;
        window.open(url);*/
        
        $window.open('/MARSALINER/#/transaction/accountpayables/disbursementaccountingt/add/?isedit='+ isedit +'&port=' + port +'&month=' + $scope.disbursementAccount.month +'&year=' + $scope.disbursementAccount.year +'&agent=' + $scope.disbursementAccount.supplierCode +'&companyCode=' + $scope.disbursementAccount.companyCode +'&vesselCode=' + $scope.disbursementAccount.credittables.vesselCode +'&voyageNo=' + voyage);
        
        /*$state.go('app.finance.transaction.accountpayables.disbursementaccounting.add', {
            isedit : false,
            supplierCode : $scope.disbursementAccount.supplierCode,
            month : $scope.disbursementAccount.month,
            year : $scope.disbursementAccount.year,
            portCode : port,
            companyCode: $scope.disbursementAccount.companyCode,
            voyage: voyage
            
        });*/
    };
    
    
    $scope.reset = function(){
        
        $scope.disbursementAccount = {
                supplierCode : '',
                month : '',
                year : '',
                portCode : '',
                disdisbursemnetDate: '',
                companyCode:'',
                credittables : [],
               
            };
    }
    
    
    // Remarks
    
    $scope.addRemarks = function(row) {
        ngDialog.close();
        ngDialog.open({
            template : 'ocrApproval',
            scope : $scope
        });

        $scope.weekNo = row.otherCreditsDescrption;
        
        $scope.getCurrentDate = function(){
            var today = new Date();
            var dd = today.getDate();
            var mm = today.getMonth() + 1;

            var yyyy = today.getFullYear();
            if (dd < 10) { dd = '0' + dd }
            if (mm < 10) { mm = '0' + mm }
            var today = dd + '/' + mm + '/' + yyyy;
            $scope.mdaAccounting.approveDate  = today;
        }
        $scope.getCurrentDate();
            
        
        $timeout(function() {
            $('#approveDate').datetimepicker({
                format : 'DD/MM/YYYY',
                pickTime : false
            });
        }, 500);
        
        $scope.accountList = [];
        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
            $scope.accountList = datas;
        }).error(function(datas) {
        });
        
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
            $scope.disbursementAccount.companyCode=foundItemDest.id;
        }).error(function(datas) {
        });
       
    };

    $scope.getDropdownvalue();
    /*$scope.getTranslationList = function() {
        
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        
        var url = 'app/disbursementaccounting/list?limit=' + $scope.from + '&offset=' + $scope.to;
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
    };*/

 //   $scope.getTranslationList();
    $scope.viewAllocation = function(disbObj) {
        
        console.log("View Alloc ");
        console.log(disbObj);
        disbursementService.setObject(disbObj);
        $location.path('/controlscreen/provisionalAccountsAdd');
    };

});

/*app.controller('VesselDisbursementAccountCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal,
        utilsService, $filter, sharedProperties, $state,$timeout, $stateParams, validationService, toaster, $window,$controller,$injector) {   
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
// Supplier List 
    
    $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
        $scope.vendorList = datas;
        }).error(function(datas) {
    });  
//.................    
    
    $scope.selectAll = function(selectall) {

        angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

            row.select = selectall;

        });
    }

    $scope.selectAllOpr = function(selectallOpr) {

        angular.forEach($scope.disbursementAccount.operationtables, function(rowOpr, index) {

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
    $scope.mda = function(){
        $http.post('app/disbursementaccounting/mda',$scope.disbursementAccount).success(function(datas) { 
            
        }
    }
        
    
    $scope.exportPortTariff = function() {
        var url = 'app/portTariffDetails/portTariffExcelExportDA?voyage=' + $scope.disbursementAccount.voyageNo +'&vessel=' + $scope.disbursementAccount.vesselCode +'&port=' + $scope.disbursementAccount.portCode;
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
        
        
        var url = 'app/thcatuqr/excelDA?voyage=' + $scope.disbursementAccount.voyageNo +'&vessel=' + $scope.disbursementAccount.vesselCode+'&filename='+ $scope.filenames+'&port='+ $scope.disbursementAccount.portCode ;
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
    $scope.thcDialog = function(rowOpr,disbursementAccount) {
        var str =disbursementAccount.portCode;
        var s=str.substring(2); 
   if(s=='PSA'){ ngDialog.close();
        ngDialog.open({
            template : 'THC',
            scope : $scope
        });
        $scope.getTHC(rowOpr);
    }
   else {
       ngDialog.close();
   ngDialog.open({
       template : 'THCOther',
       scope : $scope
   });
   $scope.getTHCother(rowOpr);
}
    };
    $scope.getTHCother= function(rowOpr){
        var Str=$scope.disbursementAccount.portCode;
        $scope.disbursementAccount.portCode=Str.substring(2);
    var url = 'app/thcatuqr/DA?voyage=' + $scope.disbursementAccount.voyageNo +'&vessel=' + $scope.disbursementAccount.vesselCode+'&port='+ $scope.disbursementAccount.portCode+'&portSeq='+ $scope.disbursementAccount.portSequence ;
    $http.get(url).success(function(data) {
            $scope.THCList =data.lThcAtUqrBean[0];
            $scope.total=data.total;
        
    });
    }
    $scope.getTHC= function(rowOpr){
        var Str=$scope.disbursementAccount.portCode;
        $scope.disbursementAccount.portCode=Str.substring(2);
    var url = 'app/thcatuqr/DA?voyage=' + $scope.disbursementAccount.voyageNo +'&vessel=' + $scope.disbursementAccount.vesselCode+'&port='+ $scope.disbursementAccount.portCode+'&portSeq='+ $scope.disbursementAccount.portSequence ;
    $http.get(url).success(function(data) {
            $scope.THCList =data.lThcAtUqrBean[0];

            $scope.Transhipment=data.lThcAtUqrBean[1];
            $scope.total=data.total;
        
    });
    }
$scope.openDialog= function (row){
    ngDialog.close();
    $scope.port =$scope.disbursementAccount.portCode;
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
        $http.post('app/disbursementaccounting/agencytariffList', $scope.disbursementAccount).success(function(data) {
            console.log(data);
            var portCode = $scope.disbursementAccount.portCode.split("-");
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
    
    $scope.chargesOprInfo = function(row,disbursementAccount) {
        $rootScope.estTotal = 0;
        ngDialog.close();
        
        if(row.expenseTypeOpr == 'EC009'){
            ngDialog.open({
                template : 'tsThc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC003' || row.expenseTypeOpr == 'EC018'){
            ngDialog.open({
                template : 'thcCost',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC014'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC013'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC012'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC015'){
            ngDialog.open({
                template : 'agencyCrc',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC008'){
             
            $scope.getSlotCostDtlOpr(row,disbursementAccount);
        }else if(row.expenseTypeOpr == 'EC017'){
            ngDialog.open({
                template : 'importLift',
                scope : $scope
            }); 
            $scope.getChargesOpr(row,disbursementAccount); 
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

    $scope.getChargesOpr = function(row,disbursementAccount) {
        $scope.details.voyageCode=disbursementAccount.voyageNo;
        $scope.details.portCode=disbursementAccount.portCode;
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
            $http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='AGENCY CRC';
     
           });   
            
        }else if(row.expenseTypeOpr == 'EC013'){
            $scope.details.expenseTypeOpr = 'EC013';
            $http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='TALLY';

           });   
            
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head= 'Terminal Stevedore';
           });   
            
        }else if(row.expenseTypeOpr == 'EC015' || row.expenseTypeOpr == 'EC019'){
            $scope.details.expenseTypeOpr = 'EC015';
            $http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='LASHING / UNLASHING';
     
           });   
            
        }else if(row.expenseTypeOpr == 'EC017'){
            $scope.details.expenseTypeOpr = 'EC017';
            $http.post('app/disbursementaccounting/getCharges', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                $scope.head='Import Empty Lift on Charge';
     
           });   
            
        }else{
            $http.post('app/disbursementinvoice/getCharges', $scope.details).success(function(response) {
               
                 $scope.chargesOprList = response;  
                 
                 
                 for (var i = 0; i < $scope.chargesOprList.length; i++) {
                     $rootScope.estTotal += $scope.chargesOprList[i].estBcAmountTotal;
                 } 
             
                  
           });   
        }
            
        
       
    }
    
    $scope.estimates = {

            voyageId : '',
            portCode : '',
            pod :''
    }
$scope.getSlotCostDtlOpr=function(row,disbursementAccount){
        
        $scope.estimates.voyageId=disbursementAccount.voyageNo;
        $scope.estimates.portCode=disbursementAccount.portCode;
        $scope.estimates.pod=disbursementAccount.portCode;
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
        }else{
            logger.logError("Slot cost not found!.");
        }
        
    }
    
    
    $scope.additionalCharge =  function(row,disbursementAccount) { 
        if(row.expenseTypeOpr == 'EC013' || row.expenseTypeOpr == 'EC015'){
            $scope.additionalChargeKRPUS(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.additionalChargeCHINA(row,disbursementAccount);
        }
    }
    
    $scope.additionalChargeKRPUS = function(row,disbursementAccount) { 
        $rootScope.estTotal = 0;
        ngDialog.open({
        template : 'views/finance/transaction/accountpayables/disbursementAccountingBreakup.jsp',
        scope : $scope,
        controller : $controller('additionalChargeBreakupCtrl', {
        $scope : $scope,
        row : row,
        row1 : disbursementAccount,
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
    
    
    $scope.additionalChargeCHINA = function(row,disbursementAccount) { 
        $rootScope.estTotal = 0;
        ngDialog.open({
        template : 'views/finance/transaction/accountpayables/disbursementAccountingBreakup1.jsp',
        scope : $scope,
        controller : $controller('additionalChargeBreakupCtrl1', {
        $scope : $scope,
        row : row,
        row1 : disbursementAccount,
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
        var url = 'app/disbursementaccounting/refresh';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.getOtherCost();
                logger.logSuccess("Refreshed successfully");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.additionalCharge = function(row,disbursementAccount) {
        $rootScope.estTotal = 0;
        ngDialog.close();
        
      if(row.expenseTypeOpr == 'EC013'){
            ngDialog.open({
                template : 'additionalChargeTally',
                scope : $scope
            }); 
            $scope.getAdditionalCharge(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC012'){
                ngDialog.open({
                    template : 'testaa',
                    scope : $scope
                }); 
             
            $scope.getAdditionalCharge(row,disbursementAccount); 
        }else if(row.expenseTypeOpr == 'EC015'){
            ngDialog.open({
                template : 'additionalChargeLashing',
                scope : $scope
            }); 
            $scope.getAdditionalCharge(row,disbursementAccount); 
        }else{
        }
        
        
    };
    
    
    $scope.getAdditionalCharge = function(row,disbursementAccount) {
        $scope.details.voyageCode=disbursementAccount.voyageNo;
        $scope.details.portCode=disbursementAccount.portCode;
         if(row.expenseTypeOpr == 'EC013'){
            $scope.details.expenseTypeOpr = 'EC013';
            $http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }else if(row.expenseTypeOpr == 'EC012'){
            $scope.details.expenseTypeOpr = 'EC012';
            $http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
                 
                $scope.chargesOprList = response;  
                $scope.total = response[0].tcAmount;
                           
           });   
            
        }else if(row.expenseTypeOpr == 'EC015'){
            $scope.details.expenseTypeOpr = 'EC015';
            $http.post('app/disbursementaccounting/additionalCharge', $scope.details).success(function(response) {
                 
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
            
        
       
    }
   
    
    $scope.reset = function() {

        
                $scope.disbursementAccount.disbursemnetCode = '';
                $scope.disbursementAccount.disdisbursemnetDate = '';
                $scope.disbursementAccount.companyCode = '';
                $scope.disbursementAccount.companyName = '';
                $scope.disbursementAccount.supplierName = '';
                $scope.disbursementAccount.supplierCode = '';
                $scope.disbursementAccount.vesselName = '';
                $scope.disbursementAccount.vesselCode = '';
                $scope.disbursementAccount.month = 0;
                $scope.disbursementAccount.year = 0;
                $scope.disbursementAccount.voyageNo = '';
                $scope.disbursementAccount.disbursementMode = 'F';
                $scope.disbursementAccount.portName = '';
                $scope.disbursementAccount.portCode = '';
                $scope.disbursementAccount.portSequence = 0;
                $scope.disbursementAccount.agentName = '';
                $scope.disbursementAccount.slotAccName = '';
                $scope.disbursementAccount.slotAccCode = 'BA1000';
                $scope.disbursementAccount.partyInvoiceNo = '';
                $scope.disbursementAccount.partyInvoiceDate = '';
                $scope.disbursementAccount.purchaseNo = '';
                $scope.disbursementAccount.dueDate = '';
                $scope.disbursementAccount.currencyCode = '';
                $scope.disbursementAccount.currencyName = '';
                $scope.disbursementAccount.exchangeRate = 0.0;
                $scope.disbursementAccount.amountLocal = 0.0;
                $scope.disbursementAccount.amountUsd = 0.0;
                $scope.disbursementAccount.description = '';
                $scope.disbursementAccount.arrivalDate = '';
                $scope.disbursementAccount.sailedDate = '';
                $scope.disbursementAccount.grt =0;
                $scope.disbursementAccount.nrt = 0;
                $scope.disbursementAccount.status = '';
                $scope.disbursementAccount.submit='';
                $scope.disbursementAccount.createdBy = '';
                $scope.disbursementAccount.submittedBy = '';
                $scope.disbursementAccount.containerList = [];
                $scope.disbursementAccount.credittables = [];
                $scope.disbursementAccount.operationtables = [];

                $scope.disbursementAccount.delDtlIds= [];
                $scope.disbursementAccount.totalLocalAmount = 0.0;
                $scope.disbursementAccount.totalUsdAmount = 0.0;
                $scope.disbursementAccount.grandTotalLocalAmount= 0.0;
                $scope.disbursementAccount.grandTotalUsdAmount = 0.0;
                $scope.disbursementAccount.outBoundLaden = 0;
                $scope.disbursementAccount.outBoundEmpty = 0;
                $scope.disbursementAccount.inBoundLaden = 0;
                $scope.disbursementAccount.inBoundEmpty = 0;
                $scope.disbursementAccount.outBoundLaden40 = 0;
                $scope.disbursementAccount.outBoundEmpty40 = 0;
                $scope.disbursementAccount.inBoundLaden40 = 0;
                $scope.disbursementAccount.inBoundEmpty40 = 0;
                $scope.disbursementAccount.indiaPort = false;
                $scope.disbursementAccount.status ='';
                $scope.files = [];
                $scope.disbursementAccount.message = '';

    }

    
    
    
    $scope.selectone = function(obj) {
        var obj1 = $filter('filter')($scope.disbursementAccount.credittables, {
            select : true
        }, true);

        if (obj != undefined && obj1.length == $scope.disbursementAccount.credittables.length) {
            $scope.selectall = true;
        } else {
            $scope.selectall = false;
        }
        
        $scope.totalAmtCal(obj);

    }

    $scope.selectoneOpr = function(obj) {
        var obj1 = $filter('filter')($scope.disbursementAccount.operationtables, {
            select : true
        }, true);

        if (obj != undefined && obj1.length == $scope.disbursementAccount.operationtables.length) {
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
    $scope.disbursementAccount.files = [];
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
    
    $scope.deleteuploadfiles = function(disbursemnetCode,filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
       
        var myURL = 'app/disbursementaccounting/deleteuploadfile';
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

        angular.forEach($scope.disbursementAccount.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.disbursementAccount.files = $scope.tempfilename;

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

    $scope.disbursementAccount.disdisbursemnetDate = todayDate;
    
    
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
    
    
     * $scope.disbursementAccount.month = parseInt(mm);
     * $scope.disbursementAccount.year = yyyy;
     
    
 
     * $scope.$watch('disbursementAccount.disdisbursemnetDate',
     * function(newValue, oldValue) { console.log(" disdisbursemnetDate-year
     * watch");
     * 
     * if (newValue != '' ) {
     * 
     * var yyyy = newValue.split("/"); //yyyy[2] == '2019' && if
     * ($scope.disbursementAccount.supplierCode !='' ) { var year =
     * parseInt(yyyy[2]); var agent = $scope.disbursementAccount.supplierCode;
     * var month = parseInt(yyyy[1]);
     * $http.get('app/disbursementaccounting/checkagentinMSA?agent=' +
     * $scope.disbursementAccount.supplierCode).success(function(datas){
     * 
     * console.log(datas); if(datas.status==0) {
     *  } else {
     * $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent +
     * "&month=" + month +"&year=" +year).success(function(data){
     * console.log(data); if(data.status == 0 && $scope.isEdit !='true' && agent
     * !='VSIM0001') { logger.logError("Cannot save DA for the Year "+yyyy[2] +"
     * and month "+month+", since MSA is not submitted for previous month.");
     * $scope.disbursementAccount.month=''; $scope.disbursementAccount.year=''; }
     * else if(data.status == 2 && $scope.isEdit !='true' && agent !='VSIM0001') {
     * logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month
     * "+month+", since MSA is already submitted for the month.");
     * $scope.disbursementAccount.month=''; $scope.disbursementAccount.year=''; }
     * else if(data.status == 3 && $scope.isEdit !='true' && agent !='VSIM0001') {
     * logger.logError("Cannot save DA for the Year "+yyyy[2] +", since the
     * selected year is older."); $scope.disbursementAccount.month='';
     * $scope.disbursementAccount.year=''; } else if(data.status == 4 &&
     * $scope.isEdit !='true' && agent !='VSIM0001') { logger.logError("Please
     * submit previous month MSA to proceed.");
     * $scope.disbursementAccount.month=''; $scope.disbursementAccount.year=''; }
     * }).error(function(data) { }); } }).error(function(data) { });
     * logger.logError("Cannot save DA for the Year "+yyyy[2] +".Please Contact
     * Jean For further queries.");
     * $scope.disbursementAccount.disdisbursemnetDate=''; }
     *  } });
     
    
    
    $scope.$watch('disbursementAccount.month', function(newValue, oldValue) {
        console.log(" disdisbursemnetDate-year watch");

        if (newValue != '' ) {
            
            && $scope.disbursementAccount.year >='2019' 
            if ($scope.disbursementAccount.year !=''  && $scope.disbursementAccount.supplierCode !='' && $scope.disbursementAccount.companyCode !='')
            { 
                var year = parseInt($scope.disbursementAccount.year);
                var agent = $scope.disbursementAccount.supplierCode;
                var month = parseInt(newValue);
                var companyCode = $scope.disbursementAccount.companyCode;
                
                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                    if(datas.status==0)
                        {
                        
                        }
                    else
                        {
                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +year + "&companyCode=" +companyCode).success(function(data){
                     console.log(data);
                    if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001') {
                        logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month "+month+", since MSA is not submitted for previous month.");
                        $scope.disbursementAccount.month='';
                        $scope.disbursementAccount.year='';
                    }
                    else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                        logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month "+month+", since MSA is already submitted for the month.");
                        $scope.disbursementAccount.month='';
                        $scope.disbursementAccount.year='';
                    }
                    else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                        logger.logError("Cannot save DA for the Year "+yyyy[2] +", since the selected year is older.");
                        $scope.disbursementAccount.month='';
                        $scope.disbursementAccount.year='';
                    }
                    else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                        logger.logError("Please submit previous month MSA to proceed.");
                        $scope.disbursementAccount.month='';
                        $scope.disbursementAccount.year='';
                    }
                }).error(function(data) {
                });
                        }
                }).error(function(data) {
                });  
            logger.logError("Cannot save DA for the Year "+yyyy[2] +".Please Contact Jean For further queries.");
            $scope.disbursementAccount.disdisbursemnetDate='';
            }
           
        }
    });
    
    $scope.$watch('disbursementAccount.year', function(newValue, oldValue) {
        console.log(" disdisbursemnetDate-year watch");

        if (newValue != '' ) {
            
            
            if ($scope.disbursementAccount.month !='' && $scope.disbursementAccount.supplierCode !='' && $scope.disbursementAccount.companyCode!='')
            { 
                var year = parseInt(newValue);
                var agent = $scope.disbursementAccount.supplierCode;
                var month = parseInt($scope.disbursementAccount.month);
                var companyCode = $scope.disbursementAccount.companyCode;
                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + agent + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                if(datas.status==0)
                {
                
                }
            else
                {
                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +newValue + "&companyCode=" +companyCode).success(function(data){
                     console.log(data);
                     if(data.status == 0 &&  $scope.isEdit !='true' &&  agent !='VSIM0001') {
                         logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month "+month+", since MSA is not submitted for previous month.");
                         $scope.disbursementAccount.month='';
                         $scope.disbursementAccount.year='';
                     }
                     else if(data.status == 2 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month "+month+", since MSA is already submitted for the month.");
                         $scope.disbursementAccount.month='';
                         $scope.disbursementAccount.year='';
                     }
                     else if(data.status == 3 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Cannot save DA for the Year "+yyyy[2] +", since the selected year is older.");
                         $scope.disbursementAccount.month='';
                         $scope.disbursementAccount.year='';
                     }
                     else if(data.status == 4 &&  $scope.isEdit !='true' &&  agent !='VSIM0001')  {
                         logger.logError("Please submit previous month MSA to proceed.");
                         $scope.disbursementAccount.month='';
                         $scope.disbursementAccount.year='';
                     }
                }).error(function(data) {
                });
                }
            }).error(function(data) {
            });
            logger.logError("Cannot save DA for the Year "+yyyy[2] +".Please Contact Jean For further queries.");
            $scope.disbursementAccount.disdisbursemnetDate='';
            }
           
        }
    });

    $scope.submit = function(disbursementAccountingForm, disbursementAccount) {
        
        $('#savebt,#updatebt').attr('disabled', true);
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
         $scope.disbursementAccount.partyInvoiceDate=$('#partyInvoiceDate').val(); 
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        $scope.disbursementAccountingForm = disbursementAccountingForm;
        var errorMsg = '';
        if ($scope.disbursementAccount.disdisbursemnetDate == null || $scope.disbursementAccount.disdisbursemnetDate == '') {
            errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
        }
        
         * if($scope.disbursementAccount.partyInvoiceDate==null ||
         * $scope.disbursementAccount.partyInvoiceDate==''){ errorMsg+="<b>Party
         * Invoice Date-</b> Field is required!<br>"; }
         
        if (new validationService().checkFormValidity($scope.disbursementAccountingForm) && errorMsg == '') {
            if ($stateParams.isedit == 'false') {
                if ($scope.files.length > 0) {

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
                    logger.logError("Please Select the File and Click Plus Button");
                }
            } else {

                if ($scope.disbursementAccount.files.length > 0) {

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
                    logger.logError("Please Select the File and Click Plus Button");
                }

            }
        } else {
            $('#savebt,#updatebt').attr('disabled', false);
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.disbursementAccountingForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
        }

    };

    $scope.save = function() {
        console.log("save");
        
        $scope.autoEntryCount = 0;
        $scope.autoEntryCountOpr = 0;
        $scope.creditCount = 0;
        $scope.oprCount = 0;
        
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
        var autoCheck= false;


        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.creditCount++;
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                    if(value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined){
                        $scope.autoEntryCount++; 
                    }
                }
            }
            if(value.autoEntry=='Y'){
                if(value.vendorCode==null || value.vendorCode==''){
                    autoCheck=  true;
                }
            }

        });
        var autoCheck1= false;
        
        angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.oprCount++;
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                    if(value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined){
                        $scope.autoEntryCountOpr++; 
                    }
                }
            }
            if(value.autoEntryOpr=='Y'){
                if(value.vendorCodeOpr==null || value.vendorCodeOpr==''){
                    autoCheck1=  true;
                }
            }
        });
        
        

        if ($scope.isEdit == "false") {
            if ($scope.selectcount > 0) {

                var yyyy = $scope.disbursementAccount.month;
                var yyyy1 = $scope.disbursementAccount.year;
                
                 * var alertmsg =
                 * $scope.checkValidation($scope.disbursementAccount);
                 * if($scope.checkundefined(alertmsg)) {
                 
                
                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                    
                    if(datas.status==0)
                        {
                      if(($scope.creditCount>0 && $scope.autoEntryCount==0) || ($scope.oprCount>0 && $scope.autoEntryCountOpr==0)){
                       
                          if ($scope.files.length > 0) {
                              if(autoCheck==false && autoCheck1==false){

                              $http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
                                  console.log("result:::::::save:::::::::::");
                                  console.log(result);
                                  
                                  if (result.success) {

                                      if ($scope.files.length > 0) {

                                          angular.forEach($scope.files, function(files, index) {
                                              var frmData = new FormData();
                                              //var code = result.disbursementAcctCode();
                                              frmData.append("file", files);
                                              frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
                                              $.ajax({
                                                  type : "POST",
                                                  url : "app/disbursementaccounting/saveuploadfile",
                                                  data : frmData,
                                                  contentType : false,
                                                  processData : false,
                                                  success : function(results) {
                                                      
                                                      $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas){
                                                          
                                                          if(datas.status>0){
                                                              
                                                              logger.logSuccess("Saved Succesfully!");
                                                              $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                              
                                                          }else{
                                                             
                                                              logger.logError("File Not Saved!");
                                                              $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                          }
                                                          
                                                       })
                                                      
                                                  }
                                              });
                                          });

                                      }
                                      
                                      
                                     
                                      
                                  
                                  }
                                  
                                  
                              }).error(function(result) {
                                  console.log("data" + result);
                              });
                              }else{
                                  logger.logError("Please select vendor!");

                              }
                              }
                                     else {
                                         logger.logError("Please Upload File and then save!!");
                                       
                                     }
                          
                      }else{
                          
                          logger.logError("Please Select the Auto Entry..!"); 
                      }
                        
                  
                 
                        }
                    else
                        {
                
                if ($scope.disbursementAccount.supplierCode != 'VSIM0001')
                    {
                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + $scope.disbursementAccount.supplierCode + "&month=" + yyyy +"&year=" +yyyy1 + "&companyCode=" +$scope.disbursementAccount.companyCode).success(function(data){
                    console.log(data);
                   if(data.status != 1 && $scope.isEdit !='true')
                       {
                       logger.logError("Cannot save DA for the Year "+yyyy1 +" and month "+yyyy+", since MSA is not submitted for previous month.");
                       }
                   else{
                       
                       if(($scope.creditCount>0 && $scope.autoEntryCount==0) || ($scope.oprCount>0 && $scope.autoEntryCountOpr==0)){
                         
                           if ($scope.files.length > 0) {
                               if(autoCheck==false && autoCheck1==false){
                               $http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
                                   console.log("result:::::::save:::::::::::");
                                   console.log(result);
                                   
                                   if (result.success) {

                                       if ($scope.files.length > 0) {

                                           angular.forEach($scope.files, function(files, index) {
                                               var frmData = new FormData();
                                               //var code = result.disbursementAcctCode();
                                               frmData.append("file", files);
                                               frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
                                               $.ajax({
                                                   type : "POST",
                                                   url : "app/disbursementaccounting/saveuploadfile",
                                                   data : frmData,
                                                   contentType : false,
                                                   processData : false,
                                                   success : function(results) {
                                                       
                                                       $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas){
                                                           
                                                           if(datas.status>0){
                                                               
                                                               logger.logSuccess("Saved Succesfully!");
                                                               $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                               
                                                           }else{
                                                              
                                                               logger.logError("File Not Saved!");
                                                               $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                           }
                                                           
                                                        })
                                                       
                                                   
                                                   }
                                               });
                                           });

                                       }
                                   logger.logSuccess("Saved Succesfully!");
                                   $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                   }
                                   
                               }).error(function(result) {
                                   console.log("data" + result);
                               });
                                       }else{
                                          logger.logError("Please Select Vendor..!"); 
                                      }
                           }
                                      else {
                                          logger.logError("Please Upload File and then save!!");
                                        
                                      }
                                  
                                    * if (result.disbursementAccountingList[0].message == '') {
                                    * 
                                    * if (result.disbursementAccountingList[0].disDupKey) { if
                                    * ($scope.files.length > 0) {
                                    * 
                                    * angular.forEach($scope.files, function(files, index) {
                                    * var frmData = new FormData(); frmData.append("file",
                                    * files); frmData.append("disbursementId",
                                    * result.disbursementAccountingList[0].disbursemnetCode);
                                    * $.ajax({ type : "POST", url :
                                    * "app/disbursementaccounting/saveuploadfile", data :
                                    * frmData, contentType : false, processData : false,
                                    * success : function(result) { } }); });
                                    *  } logger.logSuccess("Saved Succesfully!");
                                    * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
                                    * else {
                                    * 
                                    * logger.logError("Disbursement account has Already
                                    * Exist!"); $('#savebt,#updatebt').attr('disabled', false); } }
                                    * else {
                                    * logger.logError(result.disbursementAccountingList[0].message);
                                    * $('#savebt,#updatebt').attr('disabled', false); }
                                    
                                   
                                    * if(result) { logger.logSuccess("Saved Succesfully!");
                                    * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
                                    * else { logger.logError("Disbursement account has Already
                                    * Exist!"); }
                                    
                          }else{
                           logger.logError("Please Select the Auto Entry..!"); 
                       }
                       
              
                }
            });
                        }
                
                else
                    {
                    if ($scope.files.length > 0) {
                        
                        $http.post('app/disbursementaccounting/save', $scope.disbursementAccount).success(function(result) {
                            console.log("result:::::::save:::::::::::");
                            console.log(result);
                            
                            
                            if (result.success) {

                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        //var code = result.disbursementAcctCode();
                                        frmData.append("file", files);
                                        frmData.append("disbursementId", result.disbursementAccountingList[0].disbursemnetCode);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/disbursementaccounting/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                                
                                                $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas){
                                                    
                                                    if(datas.status>0){
                                                        
                                                        logger.logSuccess("Saved Succesfully!");
                                                        $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                        
                                                    }else{
                                                       
                                                        logger.logError("File Not Saved!");
                                                        $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                    }
                                                    
                                                 })
                                                
                                            
                                            }
                                        });
                                    });

                                }
                            logger.logSuccess("Saved Succesfully!");
                            $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                            }
                            
                        }).error(function(result) {
                            console.log("data" + result);
                        });
                               }
                               else {
                                   logger.logError("Please Upload File and then save!!");
                                 
                               }
                    }
                }
                
            });
                
                 * } else { logger.logError(alertmsg); }
                 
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
            
             * var alertmsg =
             * $scope.checkValidation($scope.disbursementAccount);
             * if($scope.checkundefined(alertmsg)) {
             
            $http.post('app/disbursementaccounting/update', $scope.disbursementAccount).success(function(result) {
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
                                url : "app/disbursementaccounting/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    
                                    $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas){
                                        
                                        if(datas.status>0){
                                            
                                            logger.logSuccess("Updated Succesfully!");
                                            $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                            
                                        }else{
                                           
                                            logger.logError("File Not Saved!");                                       
                                            $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                        }
                                        
                                     })
                                    
                                
                                
                                }
                            });
                        });

                    }
                    logger.logSuccess("Updated Succesfully!");
                    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                } else {
                    logger.logError("Can't Update");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            
             * } else { logger.logError(alertmsg); }
             
        } else {

        }

    };

    $scope.submitFinal = function(disbursementAccountingForm, disbursementAccount) {
        
       
        
        $('#savebt,#updatebt').attr('disabled', true);
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
         $scope.disbursementAccount.partyInvoiceDate=$('#partyInvoiceDate').val(); 
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        $scope.disbursementAccountingForm = disbursementAccountingForm;
        var errorMsg = '';
        if ($scope.disbursementAccount.disdisbursemnetDate == null || $scope.disbursementAccount.disdisbursemnetDate == '') {
            errorMsg += "<b>Disbursement Date-</b> Field is required!<br>";
        }
        
        var vendorFlag =false;
        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            if (value.select == true) {
                
                if(value.expenseType != 'EC005' && ($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'))
                {
                    if(value.autoEntry=='Y'){
                    if(value.vendorCode == '' || value.vendorCode == null || value.vendorCode == undefined){
                        vendorFlag = true;
                    }
                }
                }
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                    if(value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined){
                        $scope.autoEntryCount++; 
                    }   
                }
                
                $scope.selectcount++;
            }

        });

        angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                   if(value.autoEntryOpr=='Y'){
                       if(value.vendorCodeOpr == '' || value.vendorCodeOpr == null || value.vendorCodeOpr == undefined){
                  
                        vendorFlag = true;
                    }
                }
                }
                    if(value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined){
                        $scope.autoEntryCountOpr++; 
                    }
                    
                }
                
            

        });
        
        
        
        
         * if($scope.disbursementAccount.partyInvoiceDate==null ||
         * $scope.disbursementAccount.partyInvoiceDate==''){ errorMsg+="<b>Party
         * Invoice Date-</b> Field is required!<br>"; }
         
        if (new validationService().checkFormValidity($scope.disbursementAccountingForm) && errorMsg == '') {
            if ($stateParams.isedit == 'false') {

                if (vendorFlag == false) {

                    if ($scope.files.length > 0) {

                        var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

                        if (isExgRateValid) {
                            if ($stateParams.isedit == 'false') {
                                $scope.finalSave();
                            }
                            if ($stateParams.isedit == 'true') {
                                $scope.finalUpdate();
                            }
                        } else {
                            logger.logError($scope.logValidExgRateErrorMessage);

                        }

                    } else {
                        logger.logError("Please Select the File and Click Plus Button");
                    }
                } else {
                    logger.logError("Please Select the Vendor");
                }

            } else {

                if (vendorFlag == false) {
                    if ($scope.disbursementAccount.files.length > 0) {

                        var isExgRateValid = $scope.validateExchangeRate($scope.disbursementAccount);

                        if (isExgRateValid) {
                            if ($stateParams.isedit == 'false') {
                                $scope.finalSave();
                            }
                            if ($stateParams.isedit == 'true') {

                                var year = parseInt($scope.disbursementAccount.year);
                                var agent = $scope.disbursementAccount.supplierCode;
                                var month = parseInt($scope.disbursementAccount.month);
                                var companyCode = $scope.disbursementAccount.companyCode;
                                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + $scope.disbursementAccount.supplierCode + "&companyCode=" +companyCode).success(function(datas) {

                                    console.log(datas);
                                    if (datas.status == 0) {
                                        $scope.finalUpdate();
                                    } else {
                                        $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" + year + "&companyCode=" +companyCode).success(function(data) {
                                            console.log(data);
                                            if (data.status == 0 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is not submitted for previous month.");
                                                $scope.disbursementAccount.month = '';
                                                $scope.disbursementAccount.year = '';
                                                $('#savebt,#updatebt').attr('disabled', false);

                                            } else if (data.status == 2 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
                                                logger.logError("Cannot submit DA for the Year " + year + " and month " + month + ", since MSA is already submitted for the month.");
                                                $scope.disbursementAccount.month = '';
                                                $scope.disbursementAccount.year = '';
                                                $('#savebt,#updatebt').attr('disabled', false);
                                            } else if (data.status == 3 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
                                                logger.logError("Cannot submit DA for the Year " + year + ", since the selected year is older.");
                                                $scope.disbursementAccount.month = '';
                                                $scope.disbursementAccount.year = '';
                                                $('#savebt,#updatebt').attr('disabled', false);
                                            } else if (data.status == 4 && $scope.isEdit == 'true' && agent != 'VSIM0001') {
                                                logger.logError("Please submit previous month MSA to proceed.");
                                                $scope.disbursementAccount.month = '';
                                                $scope.disbursementAccount.year = '';
                                                $('#savebt,#updatebt').attr('disabled', false);
                                            } else {
                                                $scope.finalUpdate();
                                            }
                                        }).error(function(data) {
                                        });
                                    }
                                }).error(function(data) {
                                });

                            }
                        } else {
                            logger.logError($scope.logValidExgRateErrorMessage);
                        }

                    } else {
                        logger.logError("Please Select the File and Click Plus Button");
                    }
                } else {
                    logger.logError("Please Select the Vendor");
                }

            }

        } else {
            $('#savebt,#updatebt').attr('disabled', false);
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.disbursementAccountingForm.$validationSummary) + errorMsg, 5500, 'trustedHtml');
        }

    };

    $scope.finalSave = function() {
        console.log("save");
        

        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();

        console.log($scope.disbursementAccount);
        $scope.selectcount = 0;
        $scope.autoEntryCount = 0;
        $scope.autoEntryCountOpr = 0;
        $scope.creditCount = 0;
        $scope.oprCount = 0;
        if ($scope.disbursementAccount.credittables.length > 0) {
            $scope.selectcount = 0;

        } else {
            $scope.selectcount = 1;

        }
        console.log($scope.disbursementAccount);
        

        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.creditCount++;
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                    if(value.autoEntry == '' || value.autoEntry == null || value.autoEntry == undefined){
                        $scope.autoEntryCount++; 
                    }   
                }
                
            }

        });

        angular.forEach($scope.disbursementAccount.operationtables, function(value, key) {
            if (value.select == true) {
                $scope.selectcount++;
                $scope.oprCount++;
                if($scope.disbursementAccount.supplierCode == 'VGLO0006' || $scope.disbursementAccount.supplierCode == 'VGLO0004'){
                    if(value.autoEntryOpr == '' || value.autoEntryOpr == null || value.autoEntryOpr == undefined){
                        $scope.autoEntryCountOpr++; 
                    }   
                }
            }

        });

        if ($scope.isEdit == "false") {
            if ($scope.selectcount > 0) {
                
                 * var alertmsg =
                 * $scope.checkValidation($scope.disbursementAccount);
                 * if($scope.checkundefined(alertmsg)) {
                 
                if(($scope.creditCount>0 && $scope.autoEntryCount==0) || ($scope.oprCount>0 && $scope.autoEntryCountOpr==0)){
                    $scope.disbursementAccount.editFlag = false;
                    $http.post('app/disbursementaccounting/finalSave', $scope.disbursementAccount).success(function(result) {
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
                                            url : "app/disbursementaccounting/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(results) {
                                                
                                                $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + result.disbursementAccountingList[0].disbursemnetCode).success(function(datas){
                                                    
                                                    if(datas.status>0){
                                                        
                                                        logger.logSuccess("Submitted Succesfully");
                                                   //     $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                        
                                                    }else{
                                                       
                                                        logger.logError("File Not Saved!");
                                                    //    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                                    }
                                                    
                                                 })
                                                
                                            
                                            }
                                        });
                                    });

                                }
                                
                             //   logger.logSuccess("Submitted Succesfully!");     
                                
                           
                                if ($scope.disbursementAccount.supplierCode == 'VGLO0006'||$scope.disbursementAccount.supplierCode == 'VGLO0004')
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
                                    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                }
                                      
                                
                               

                                
                            } else {
                                logger.logError("Disbursement account has Already Exist!");
                                $('#savebt,#updatebt').attr('disabled', false);
                            }
                        } else {
                            logger.logError(result.disbursementAccountingList[0].message);
                            $('#savebt,#updatebt').attr('disabled', false);
                        }
                        
                         * if(result) { logger.logSuccess("Saved Succesfully!");
                         * $location.path('/transaction/accountpayables/disbursementaccountingt/list'); }
                         * else { logger.logError("Disbursement account has Already
                         * Exist!"); }
                         
                    }).error(function(result) {
                        console.log("data" + result);
                    });
                    
                     * } else { logger.logError(alertmsg); }
                        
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
        
        // $scope.disbursementAccount.disdisbursemnetDate=$('#disdisbursemnetDate').val();
        $scope.disbursementAccount.partyInvoiceDate = $('#partyInvoiceDate').val();
        $scope.disbursementAccount.dueDate = $('#dueDate').val();
        $scope.disbursementAccount.arrivalDate = $('#arrivalDate').val();
        $scope.disbursementAccount.sailedDate = $('#sailedDate').val();
        $scope.disbursementAccount.delDtlIds = list;
        console.log($scope.disbursementAccount);
        console.log($scope.disbursementAccount.delDtlIds);

        if ($scope.isEdit == "true") {
            
             * var alertmsg =
             * $scope.checkValidation($scope.disbursementAccount);
             * if($scope.checkundefined(alertmsg)) {
             
            $scope.disbursementAccount.editFlag = true;
            $http.post('app/disbursementaccounting/finalUpdate', $scope.disbursementAccount).success(function(result) {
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
                                url : "app/disbursementaccounting/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                    
                                    $http.get('app/disbursementaccounting/checkFileUpload?daCode=' + $stateParams.disbursementAcctCode).success(function(datas){
                                        
                                        if(datas.status>0){
                                            
                                            logger.logSuccess("Submitted Succesfully");
                                       //     $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                            
                                        }else{
                                           
                                            logger.logError("File Not Saved!");
                                        //    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                                        }
                                        
                                     })
                                    
                                
                                
                                }
                            });
                        });

                    }
            //        logger.logSuccess("Submitted Succesfully!");
//                    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                    if ($scope.disbursementAccount.supplierCode == 'VGLO0006'||$scope.disbursementAccount.supplierCode == 'VGLO0004')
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
  $location.path('/transaction/accountpayables/disbursementaccountingt/list');

}
                } else {
                    logger.logError("Can't Update");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
            
             * } else { logger.logError(alertmsg); }
             
        } else {

        }

    };

    
    
    $scope.updateuploadfile = function() {
        console.log("updateuploadfile");
        
       
        if ($scope.isEdit == "false") {
            
          

           if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("disbursementId", $stateParams.disbursementAcctCode);
                            $.ajax({
                                type : "POST",
                                url : "app/disbursementaccounting/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

    
    
    
    
    
    
    
    /*
     * $scope.checkValidation = function(disbursementAccount) { var alertmsg = "<ui><h4>Please
     * fill the required fields</h4>"; var msg = "";
     * angular.forEach(disbursementAccount.credittables, function(row, index) {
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
     
    
    // debit note number print ...........
  
    
    
    $scope.exportExcel = function() {
        
        $http.post('app/disbursementaccounting/excelExport', $scope.disbursementAccount).success(function(data) {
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

    
    
    
    
    *//**
     * validate Exchange Rate on Save
     *//*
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
        
         * if ($stateParams.isview == 'true') {
         * 
         * }else{
         

        if ($stateParams.isedit == 'true') {

            $http.post('app/disbursementaccounting/edit', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("edit********************************8");
                console.log(data);
                

                $scope.editSupplierCode = data.supplierCode;
                $scope.editCurrencyCode = data.currencyCode;
                $scope.editExchangeRate = data.exchangeRate;
                $scope.disbursementAccount = data;
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                $scope.editPort = data.portCode;
                $scope.disbursementAccount.operationtables = data.operationtables;
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
                $scope.enableTaxComponent();
                $scope.tempList = data.credittables;
                $scope.tempListOpr = data.operationtables;
                var DATemp = [];
                DATemp = $scope.disbursementAccount.credittables;
                for (var i = 0; i < DATemp.length; i++) {
                    $scope.disbursementAccount.credittables[i]['isDisabled'] = true;
                }
                angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                    for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
                        $scope.disbursementAccount.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    $scope.disbursementAccount.credittables[i].rowDisabled = true;
                                    $scope.disbursementAccount.credittables[i].remarks =$scope.disbursementAccount.credittables[i].remarks;
                                    console.log("coming status")
                               
                                }
                            }
                        }
                    }
                    $http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo 
                            + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&port="+$scope.disbursementAccount.portCode 
                            + "&expense="+$scope.disbursementAccount.credittables[index].expense 
                            + "&DAnum="+$stateParams.disbursementAcctCode ).
                            success(function(data) {
//                    $scope.debitNoteNumber123 = data.debitNoteNumber;
                    $scope.disbursementAccount.credittables[index].debitNoteNumber = data.debitNoteNumber;

                    });  
                })
                
                
                angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

                        $http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo 
                                + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&port="+$scope.disbursementAccount.portCode 
                                + "&expense="+$scope.disbursementAccount.operationtables[index].expenseOpr
                                + "&DAnum="+$stateParams.disbursementAcctCode ).
                                success(function(data) {
                        $scope.debitNoteNumber123 = data.debitNoteNumber;
                        $scope.disbursementAccount.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

                        }); 
                });   
                
                
                
            }).error(function(data) {
            });

        }
    }
    $scope.editDisbursementAcct();

   
  
    $scope.approveDisbursement = function() {
        
        if ($stateParams.isedit == 'true') {
            $http.post('app/disbursementaccounting/approve', $stateParams.disbursementAcctCode).success(function(data) {
                console.log("approve");

                if (data.success) {
                    logger.logSuccess("Approved Succesfully!");
                    $location.path('/transaction/accountpayables/disbursementaccountingt/list');
                } else {
                    logger.logError("Unable to Approve");
                }
            }).error(function(data) {
            });
        }
    }

    $scope.getDropdownvalueHeader = function() {
        
        $http.get('app/disbursementaccounting/getVessel').success(function(datas) {
            console.log("vessel");
            console.log(datas);
            $scope.vesselList = datas;
        }).error(function(data) {
        });

        
        $http.get('app/disbursementaccounting/supplier').success(function(data) {
            console.log("supplier");
            console.log(data);
            $scope.supplierList = data;

        }).error(function(data) {
        });

        $http.get('app/disbursementaccounting/currency').success(function(datas) {
            $scope.currencyList = datas;
        }).error(function(data) {
        });

        $http.get('app/disbursementaccounting/slotAccList').success(function(datas) {
            $scope.slotAccList = datas;
            // $scope.disbursementAccount.slotAccCode='BA1000';
        }).error(function(data) {
        });

        $http.get('app/disbursementaccounting/subGroupAcctList').success(function(datas) {
            $scope.subGroupAcctLsit = datas;
            console.log("::::::::::::::subGroupAcctLsit::::::::::::::::::");
            console.log($scope.subGroupAcctLsit);
        }).error(function(data) {
        });
    };
    $scope.getDropdownvalueHeader();

    $scope.getVoyage = function(vesselId,company) {
        $http.get('app/disbursementaccounting/getVoyage?vessel='+vesselId+"&company="+company).success(function(data) {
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
    
    
    if ($stateParams.isedit == 'false'){
        
        $scope.$watchCollection('[disbursementAccount.supplierCode,disbursementAccount.companyCode]', function(newVal, oldVal) {
        
            if (newVal != '' && newVal != undefined) {
                $http.get('app/disbursementaccounting/mda?supplierCode=' + $scope.disbursementAccount.supplierCode + '&companyCode=' + $scope.disbursementAccount.companyCode).success(function(datas) {
                    $scope.disbursementAccount.monthOfYear = datas.monthOfYear;
                }).error(function(datas) {
                });
            }
            
        });
        
        $scope.$watch('disbursementAccount.supplierCode', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.get('app/disbursementaccounting/mda?supplierCode='+ newValue).success(function(datas) {
                    $scope.disbursementAccount.monthOfYear = datas.monthOfYear;
                }).error(function(datas) {
                });
            }
        });   
    }
    
    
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
        
            $http.get('app/disbursementaccounting/getSector?voyageNo=' +newValue).success(function(datas) {
                console.log("Sector");
               // alert("I m here ");
                console.log(datas);
                if(datas!=null && datas!=undefined)
                    $scope.disbursementAccount.sectorCode = datas[0].sector;
            }).error(function(data) {
            });
            $scope.refreshCosting($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode, $scope.disbursementAccount.supplierCode);
            //$scope.checkvessel($scope.disbursementAccount.voyageNo);
        }
    });
    $scope.$watch('disbursementAccount.supplierCode', function(newValue, oldValue) {
        console.log("supplier watch");

        console.log($scope.tempDropDownObj);
        if (newValue != '') {
            
            if ($scope.editSupplierCode != newValue) {
                $scope.setCurrency($scope.tempDropDownObj);
                $scope.setCurrencyDtl();
            } else {
                if ($scope.tempDropDownObj.currencyCode != undefined) {
                    $scope.disbursementAccount.currencyCode = $scope.tempDropDownObj.currencyCode;
                }
                if ($scope.disbursementAccount.currencyCode != null && $scope.disbursementAccount.currencyCode != '') {

                    $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.disbursementAccount.currencyCode).success(function(data) {
                        if (data.success) {

                            $scope.fromCurrency = data.fromCurrency;
                            $scope.toCurrency = data.toCurrency;
                        }
                    }).error(function(data) {
                    });

                }
            }
            
             * if($scope.disbursementAccount.disdisbursemnetDate != '') { var
             * date= $scope.disbursementAccount.disdisbursemnetDate;
             * 
             * var yyyy = date.split("/"); if (yyyy[2] == '2019' ) {
             * if($scope.disbursementAccount.year !=''){ var year =
             * $scope.disbursementAccount.year; }else{ var year =
             * parseInt(yyyy[2]); } if($scope.disbursementAccount.month!=''){
             * var month = $scope.disbursementAccount.month; }else{ var month =
             * parseInt(yyyy[1]); } // var year = parseInt(yyyy[2]); var agent =
             * newValue; // var month = parseInt(yyyy[1]);
             * $http.get('app/disbursementaccounting/checkagentinMSA?agent=' +
             * agent).success(function(datas){
             * 
             * console.log(datas); if(datas.status==0) {
             *  } else {
             * $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' +
             * agent + "&month=" + month +"&year="
             * +year).success(function(data){ console.log(data); if(data.status !=
             * 1 && $scope.isEdit !='true' && agent!='VSIM0001') {
             * logger.logError("Cannot save DA for the Year "+yyyy[2] +" and
             * month "+month+", since MSA is not submitted for previous
             * month."); $scope.disbursementAccount.disdisbursemnetDate=''; }
             * }).error(function(data) { }); } }).error(function(data) { }); //} }
             
            
            if ($scope.disbursementAccount.month!='' && $scope.disbursementAccount.year !='')
            { 
                var year = parseInt($scope.disbursementAccount.year);
                var agent = newValue;
                var month = parseInt($scope.disbursementAccount.month);
                var companyCode = $scope.disbursementAccount.companyCode;
                $http.get('app/disbursementaccounting/checkagentinMSA?agent=' + agent + "&companyCode=" +companyCode).success(function(datas){
                    
                    console.log(datas);
                    if(datas.status==0)
                        {      
                        
                        }
                    else
                        {
                $http.get('app/disbursementaccounting/checkMsaForDisDate?agent=' + agent + "&month=" + month + "&year=" +year + "&companyCode=" +companyCode).success(function(data){
                     console.log(data);
                    if(data.status != 1 &&  $scope.isEdit !='true' && agent != 'VSIM0001')
                        {
                        logger.logError("Cannot save DA for the Year "+yyyy[2] +" and month "+month+", since MSA is not submitted for previous month.");
                        $scope.disbursementAccount.year='';
                        $scope.disbursementAccount.month=''
                        };
                }).error(function(data) {
                });
                }
                }).error(function(data) {
                });
            logger.logError("Cannot save DA for the Year "+yyyy[2] +".Please Contact Jean For further queries.");
            $scope.disbursementAccount.disdisbursemnetDate='';
            }
            // $scope.setCurrencyDtl();
            $scope.calculateAmtBCtoTCAll();
            $scope.editSupplierCode = "";
        }
    });

    
     * $scope.$watch('disbursementAccount.currencyCode', function(newValue,
     * oldValue) {
     * 
     * $scope.disbursementAccount.exchangeRate=0; if(newValue != ''){
     * if($scope.tempDropDownObj.exchangeRate!=undefined){
     * $scope.disbursementAccount.exchangeRate =
     * $scope.tempDropDownObj.exchangeRate; } } });
     

    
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
     
    $scope.setCurrencyDtl = function() {
        // alert("Set curr dtl:
        // "+$scope.editCurrencyCode+"="+$scope.disbursementAccount.currencyCode);
        var i = 0;
        angular.forEach($scope.disbursementAccount.credittables, function(value, key) {
            if ($stateParams.isedit != 'true') {

                $scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
                $scope.disbursementAccount.credittables[i].exchangeRate = $scope.disbursementAccount.exchangeRate;
            } else {
                $scope.disbursementAccount.credittables[i].currency = $scope.disbursementAccount.currencyCode;
                $scope.disbursementAccount.credittables[i].exchangeRate = $scope.disbursementAccount.exchangeRate;
                $scope.amountCalculationexchange($scope.disbursementAccount.exchangeRate, i, $scope.disbursementAccount.credittables[i]);
            }
            i++;
        });
    }
    $scope.refreshCosting = function(voyageNo, portCode, supplierCode) {
        var msg = false;
        var url = 'app/agencyTariffDetails/refresh?voyage=' + $scope.disbursementAccount.voyageNo;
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
        $http.get('app/disbursementaccounting/getvoyagecount?voyageNo=' + voyageNo + "&portCode=" + portCode).success(function(data) {
            console.log('port');
            console.log(data);
            $scope.voyagecount = data.status;

        }).error(function(data) {
        });

    };

    var portRef = false;
    
    $scope.refreshPortCost = function() {
        
        if( $scope.disbursementAccount.voyageNo != '' &&  $scope.disbursementAccount.voyageNo != undefined &&  $scope.disbursementAccount.voyageNo != null){
            
            $http.get('app/disbursementaccounting/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
                console.log(datas);
                if (datas.status == "false") {
                    $http.get('app/portTariffDetails/chargesData?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode).success(function(data) {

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
                    $http.get('app/portTariffDetails/chargesData?voyage=' + $scope.disbursementAccount.voyageNo + "&vessel=" + $scope.disbursementAccount.vesselCode).success(function(data) {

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
        $http.get('app/disbursementaccounting/getVesselOperator?voyageNo=' + $scope.disbursementAccount.voyageNo).success(function(datas) {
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

    $scope.getPort = function(voyageNo, portCode, supplierCode) {
        $http.get('app/disbursementaccounting/port?voyageNo=' + voyageNo + "&supplierCode=" + supplierCode).success(function(data) {
            console.log('port');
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

    $scope.$watch('disbursementAccount.portCode', function(newValue, oldValue) {
        if (newValue != '') {
            
            if ($scope.disbursementAccount.companyCode != "") {
                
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
                    $scope.checkvoyage($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
                    $scope.enableTaxComponent();
                }else{
                    
                    $scope.checkvessel($scope.disbursementAccount.voyageNo, $scope.disbursementAccount.portCode);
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
    
    
    if (true) {
        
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

                
                 * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
                 * oldValue) { if (newValue != '' && newValue != undefined) {
                 * 
                 * $scope.companyCurrency=datas.CurrencyCode;
                 * }).error(function(datas) { }); } });
                 

            }
            
            $http.post('app/disbursementaccounting/containerQtyList', $scope.disbursementAccount).success(function(data) {
                console.log("container QTY list");
                console.log(data);
                $scope.disbursementAccount.containerList = data.disbursementAcctBean.containerList;
                $scope.disbursementAccount.arrivalDate = data.disbursementAcctBean.arrivalDate;
                $scope.disbursementAccount.sailedDate = data.disbursementAcctBean.sailedDate;
                $scope.disbursementAccount.indiaPort = data.disbursementAcctBean.indiaPort;
                $scope.agencyTariffList = data.agencyTariffList;
                console.log("Agency tariff list");
                console.log($scope.agencyTariffList);
              //  $scope.tempList = data.disbursementAcctBean1.credittables;
              //  $scope.tempOprList = data.disbursementAcctBean1.operationtables;
                $scope.tempList = data.creditTableList;
                $scope.tempOprList = data.oprTableList;
                
                // ///

                
                 * if ($stateParams.isedit == 'true') {
                 
               // alert($stateParams.isedit);
                if ($stateParams.isedit != 'true' || $stateParams.operation == 'view') {
                //$http.get('app/disbursementaccounting/exRateWithSailing?currencyCode=' + $scope.disbursementAccount.currencyCode+"&sailedDate="+$scope.disbursementAccount.sailedDate).success(function(data) {
                    $scope.disbursementAccount.exchangeRate=  data.exchangeRate;
                    $scope.setCurrencyDtl();
                }).error(function(data) {
                });
                }
                $scope.disbursementAccount.credittables = [];
                var exRate = 0;
                if ($scope.disbursementAccount.exchangeRate == '') {
                    exRate = 0;
                } else {
                    exRate = $scope.disbursementAccount.exchangeRate;
                }

                for ( var key in $scope.agencyTariffList) {

                    $scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));

                }
                

                angular.forEach($scope.chareList, function(row, index) {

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

                });
                    angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
                       

                        for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
                            $scope.disbursementAccount.credittables[i].rowDisabled = false;
                            if ($scope.tempList != null && $scope.tempList != 0) {
                                for (var j = 0; j < $scope.tempList.length; j++) {

                                    if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                        //$scope.disbursementAccount.credittables[i].rowDisabled = true;
                                        console.log("coming status")
                                        $scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
                                        $scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
                                        $scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                        $scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                        $scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                        $scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                        $scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;
                                        $scope.disbursementAccount.credittables[i].daCode = $scope.tempList[j].daCode;
                                        $scope.disbursementAccount.credittables[i].chkIndTax = $scope.tempList[j].chkIndTax;
                                        
                                        if($scope.tempList[j].daCode != '' && $scope.tempList[j].daCode != "" && $scope.tempList[j].daCode != null){
                                            
                                            if($scope.disbursementAccount.disbursemnetCode!=$scope.tempList[j].daCode){
                                                $scope.disbursementAccount.credittables[i].rowDisabled = true;
                                            }else{
                                                $scope.disbursementAccount.credittables[i].rowDisabled = false;
                                                $scope.disbursementAccount.credittables[i].select = true;
                                                
                                            }
                                        }
      
                                    }

                                }
                            }
                        }
                        if (row.rowDisabled == false && row.expenseType == 'EC001') {
                            row.actualtcAmount = 0.0;
                            row.actualbcAmount = 0.0;
                        }
                    });


//                  angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

                      for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
                          $scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
                          if ($scope.tempOprList != null && $scope.tempOprList != 0) {
                              for (var j = 0; j < $scope.tempOprList.length; j++) {

                                  if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr== $scope.tempOprList[j].expenseTypeOpr) {
                                      $scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
                                      $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
                                      $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
                                      $scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
                                      $scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
                                      $scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
                                      $scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
                                      $scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;
                                      $scope.disbursementAccount.operationtables[i].daCodeOpr = $scope.tempOprList[j].daCodeOpr;
                                      

                                  }
//                                  else{
//                                      $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
//                                      $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
//                                  }

                              }
                          }
//                          else{
//                              $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
//                              $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
//                          }
                      }
//                      if (row.rowoprDisabled == false && row.expenseType == 'EC001') {
//                          row.actualtcAmount = 0.0;
//                          row.actualbcAmount = 0.0;
//                      }
//                  });
                  

                
                if ($stateParams.isedit == 'false') {
                    angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                        if(row.expenseType != 'EC005' ){
                            
                            if ((row.expenseType == 'EC001' || row.select == false) && (row.daCode=='' || row.daCode==null || row.daCode==undefined)) {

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
                
                 * } else { $scope.calculateAmtBCtoTCAll(); }
                 
            }).error(function(data) {
            });
            $scope.disbursementAccount.portCode = portcode;
            
        };
    }
    
    
    
    $scope.exportContainer = function(portObj) {
        
        $scope.disbursementAccount.status = portObj;
        $http.post('app/disbursementaccounting/exportContainerDetails', $scope.disbursementAccount).success(function(data) {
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

            
             * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
             * oldValue) { if (newValue != '' && newValue != undefined) {
             * 
             * $scope.companyCurrency=datas.CurrencyCode;
             * }).error(function(datas) { }); } });
             

        }
        $http.post('app/disbursementaccounting/exportContainerDetails', $scope.disbursementAccount).success(function(data) {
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

            
             * if ($stateParams.isedit == 'true') {
             
           // alert($stateParams.isedit);
            if ($stateParams.isedit != 'true') {
            //$http.get('app/disbursementaccounting/exRateWithSailing?currencyCode=' + $scope.disbursementAccount.currencyCode+"&sailedDate="+$scope.disbursementAccount.sailedDate).success(function(data) {
                $scope.disbursementAccount.exchangeRate=  data.exchangeRate;
                $scope.setCurrencyDtl();
            }).error(function(data) {
            });
            }
            $scope.disbursementAccount.credittables = [];
            var exRate = 0;
            if ($scope.disbursementAccount.exchangeRate == '') {
                exRate = 0;
            } else {
                exRate = $scope.disbursementAccount.exchangeRate;
            }

            for ( var key in $scope.agencyTariffList) {

                $scope.addagencyTariffRow('EC005', key, $scope.agencyTariffList[key], exRate, ($scope.agencyTariffList[key] * exRate).toFixed(2));

            }

            angular.forEach($scope.chareList, function(row, index) {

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

            });
                angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
                    ;

                    for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
                        $scope.disbursementAccount.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    $scope.disbursementAccount.credittables[i].rowDisabled = true;
                                    console.log("coming status")
                                    $scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
                                    $scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
                                    $scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                    $scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                    $scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                    $scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                    $scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;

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
                angular.forEach($scope.disbursementAccount.credittables, function(row, index) {

                    if (row.expenseType == 'EC001' || row.select == false) {

                        row.actualtcAmount = 0.0;
                        row.actualbcAmount = 0.0;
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
            
             * } else { $scope.calculateAmtBCtoTCAll(); }
             
        }).error(function(data) {
        });
      //  $scope.disbursementAccount.portCode = portcode;
        
    };
    
    if($stateParams.isedit == 'true'){
        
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

                
                 * $scope.$watch('disbursementAccount.voyageNo', function(newValue,
                 * oldValue) { if (newValue != '' && newValue != undefined) {
                 * 
                 * $scope.companyCurrency=datas.CurrencyCode;
                 * }).error(function(datas) { }); } });
                 

            }
            $http.post('app/disbursementaccounting/containerQtyList', $scope.disbursementAccount).success(function(data) {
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
                $scope.tempOprList = data.disbursementAcctBean1.operationtables;
                
                
                
                angular.forEach($scope.disbursementAccount.credittables, function(row, index) {
                    

                    for (var i = 0; i < $scope.disbursementAccount.credittables.length; i++) {
                        $scope.disbursementAccount.credittables[i].rowDisabled = false;
                        if ($scope.tempList != null && $scope.tempList != 0) {
                            for (var j = 0; j < $scope.tempList.length; j++) {

                                if ($scope.disbursementAccount.credittables[i].expense == $scope.tempList[j].expense && $scope.disbursementAccount.credittables[i].expenseType == $scope.tempList[j].expenseType) {
                                    $scope.disbursementAccount.credittables[i].rowDisabled = true;
                                    console.log("coming status")
                                    $scope.disbursementAccount.credittables[i].actualtcAmount = $scope.tempList[j].actualtcAmount;
                                    $scope.disbursementAccount.credittables[i].actualbcAmount = $scope.tempList[j].actualbcAmount;
                                    $scope.disbursementAccount.credittables[i].tcTax = $scope.tempList[j].tcTax;
                                    $scope.disbursementAccount.credittables[i].bcTax = $scope.tempList[j].bcTax;
                                    $scope.disbursementAccount.credittables[i].dtlSeqId = $scope.tempList[j].dtlSeqId;
                                    $scope.disbursementAccount.credittables[i].exchangeRate = $scope.tempList[j].exchangeRate;
                                    $scope.disbursementAccount.credittables[i].remarks = $scope.tempList[j].remarks;
                                    $scope.disbursementAccount.credittables[i].daCode = $scope.tempList[j].daCode;

                                }

                            }
                        }
                    }
                    
                });
                
                
                for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
                    $scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
                    if ($scope.tempOprList != null && $scope.tempOprList != 0) {
                        for (var j = 0; j < $scope.tempOprList.length; j++) {

                            if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr== $scope.tempOprList[j].expenseTypeOpr) {
                                $scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
                                $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
                                $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
                                $scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
                                $scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
                                $scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
                                $scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
                                $scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;
                                $scope.disbursementAccount.operationtables[i].daCodeOpr = $scope.tempOprList[j].daCodeOpr;
                                

                            }
//                            else{
//                                $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
//                                $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
//                            }

                        }
                    }
//                    else{
//                        $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = '';
//                        $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = '';
//                    }
                }

                // ///

                
                 * if ($stateParams.isedit == 'true') {
                 
                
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
                
                 * } else { $scope.calculateAmtBCtoTCAll(); }
                 
            }).error(function(data) {
            });
            $scope.disbursementAccount.portCode = portcode;
        };
    }
    
    
    
    

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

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

    $scope.bcToTcHdrAmtCalculation = function(bcAmount) {

        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.disbursementAccount.tcAmount != undefined && $scope.disbursementAccount.tcAmount != 0 && $scope.disbursementAccount.tcAmount != "") {
                var tcAmount = Number((parseFloat($scope.disbursementAccount.tcAmount) / parseFloat(bcAmount)));
                $scope.disbursementAccount.exchangeRate = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                // $scope.totalCalculation();
            } else if ($scope.disbursementAccount.exchangeRate != undefined && $scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.disbursementAccount.exchangeRate));
                $scope.disbursementAccount.gstActual = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                $scope.calculategst();

                // $scope.totalCalculation();
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.disbursementAccount.exchangeRate));
                $scope.disbursementAccount.gstActual = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
                $scope.calculategst();

                // $scope.totalCalculation();
            }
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

    
     * var d=new Date(); var year=d.getFullYear(); var month=d.getMonth()+1; if
     * (month<10){ month="0" + month; }; var day=d.getDate(); if(day<10){
     * day="0" + day; }
     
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
        
        if ($scope.disbursementAccount.indiaPort) {
            if(row.tcAmount != '' && row.tcAmount != 0 ){
                row.bcTaxAsp = ((row.bcAmount * 0.18)).toFixed(2);
                row.tcTaxAsp = ((row.tcAmount * 0.18)).toFixed(2); 
            } 
        }
        
    }

    $scope.calIntraStateGSTAmount = function(row) {
        
        // alert($scope.disbursementAccount.indiaPort);alert(row.chkIndTax);
        if (row.expense != "ED039" && row.chkIndTax == 'Y') {
            if ($scope.disbursementAccount.indiaPort) {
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
            if ($scope.disbursementAccount.indiaPort) {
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
    
    
    
    $scope.$watch('disbursementAccount.portCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($stateParams.isedit != 'true') {
                $scope.getOtherCost(); 
            }
        }
    });
    
    $scope.getOtherCost = function(){
        
        $http.get('app/disbursementaccounting/getOptExpenses').success(function(datas) {
            $scope.OptexpenseTypeList = datas.expCodeList;
            $scope.disbursementAccount.operationtables =[];
            angular.forEach($scope.OptexpenseTypeList, function(rowOpr, index) {
                $scope.addRowOpNew(rowOpr.expenseTypeOpr, rowOpr.expenseOpr, 0, $scope.disbursementAccount.exchangeRate , 0);
            });
            $scope.operationExpTypeDisableCond();

          //  $scope.removeEmptyCost();
            
        }).error(function(datas) {
        });
        
    }
    
  // operation Expense Type Disble Condition ...................
    
$scope.operationExpTypeDisableCond = function(){

    angular.forEach($scope.disbursementAccount.operationtables, function(row, index) {

        for (var i = 0; i < $scope.disbursementAccount.operationtables.length; i++) {
            $scope.disbursementAccount.operationtables[i].rowoprDisabled = false;
            if ($scope.tempOprList != null && $scope.tempOprList != 0) {
                for (var j = 0; j < $scope.tempOprList.length; j++) {

                    if ($scope.disbursementAccount.operationtables[i].expenseOpr == $scope.tempOprList[j].expenseOpr && $scope.disbursementAccount.operationtables[i].expenseTypeOpr== $scope.tempOprList[j].expenseTypeOpr) {
                        $scope.disbursementAccount.operationtables[i].rowoprDisabled = true;
                        console.log("coming status")
                        $scope.disbursementAccount.operationtables[i].actualtcAmountOpr = $scope.tempOprList[j].actualtcAmountOpr;
                        $scope.disbursementAccount.operationtables[i].actualbcAmountOpr = $scope.tempOprList[j].actualbcAmountOpr;
                        $scope.disbursementAccount.operationtables[i].tcTaxOpr = $scope.tempOprList[j].tcTaxOpr;
                        $scope.disbursementAccount.operationtables[i].bcTaxOpr = $scope.tempOprList[j].bcTaxOpr;
                        $scope.disbursementAccount.operationtables[i].dtlSeqIdOpr = $scope.tempOprList[j].dtlSeqIdOpr;
                        $scope.disbursementAccount.operationtables[i].exchangeRateOpr = $scope.tempOprList[j].exchangeRateOpr;
                        $scope.disbursementAccount.operationtables[i].remarksOpr = $scope.tempOprList[j].remarksOpr;
                       


                    }

                }
            }
         
        }
//        if (row.rowoprDisabled == false && row.expenseType == 'EC001') {
//            row.actualtcAmount = 0.0;
//            row.actualbcAmount = 0.0;
//        }
        if ($stateParams.isedit == 'true'){
            
            $http.get('app/disbursementaccounting/getdebitNoteNo?voyageNo=' + $scope.disbursementAccount.voyageNo 
                    + "&vessel=" + $scope.disbursementAccount.vesselCode+ "&port="+$scope.disbursementAccount.portCode 
                    + "&expense="+$scope.disbursementAccount.operationtables[index].expenseOpr
                    + "&DAnum="+$stateParams.disbursementAcctCode ).
                    success(function(data) {
            $scope.debitNoteNumber123 = data.debitNoteNumber;
            $scope.disbursementAccount.operationtables[index].debitNoteNumberopr = data.debitNoteNumber;

            }); 
        }
    });
    
}
    
    //........................END ...........................
    
    
    
 $scope.addRowOpNew = function(expType, exp, cost, exRate, tcAmt) {
        
        var len = $scope.disbursementAccount.operationtables.length;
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
        table1.currencyOpr = $scope.disbursementAccount.currencyCode;
        table1.exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
        $scope.disbursementAccount.operationtables.push(table1);
    };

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
        table.currency = $scope.disbursementAccount.currencyCode;
        table.exchangeRate = $scope.disbursementAccount.exchangeRate;
        $scope.disbursementAccount.credittables.push(table);
        $scope.calTaxAmount(table);
    };

    
     * $scope.getExchnageRate = function(currencyCode) { console.log("get
     * exchange rate"); $http.post('app/disbursementaccounting/getExchangeRate',
     * currencyCode).success(function(data) { console.log("exchange rate");
     * console.log(data); $scope.disbursementAccount.exchangeRate =
     * data.exchangeRate; }).error(function(data) { }); };
     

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
        $http.post('app/disbursementaccounting/getAcctHead', $item.acctType).success(function(datas) {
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
    
     * $scope.fetchAcctHeadDescription =
     * function(accountHeadCode,index,row,acctHeadList){ row.description = "";
     * if(accountHeadCode!=null){ angular.forEach(acctHeadList, function (item,
     * key) { if(accountHeadCode==acctHeadList[key].accountHeadCode){
     * row.description = acctHeadList[key].accountHeadCode+"-
     * "+acctHeadList[key].accountHeadName; } }); }else{ row.description = ""; } }
     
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
        $location.path("transaction/accountpayables/disbursementaccountingt/list");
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
            $scope.disbursementAccount.companyCode=foundItemDest.id;
        }).error(function(datas) {
        });
        $http.get('app/disbursementaccounting/getExpense').success(function(datas) {
            $scope.expenseTypeList = datas;
        }).error(function(datas) {
        });
        $http.get('app/disbursementaccounting/getOperationExpense').success(function(datas) {
            $scope.OperationexpenseTypeList = datas;
        }).error(function(datas) {
        });

        
         * $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
         * $scope.supplierList = datas; }).error(function(datas) { });
         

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
         

    };

    $scope.getDropdownvalue();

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

        // $scope.disbursementAccount.credittables.push(table);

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

        // $scope.disbursementAccount.operationtables.push(table1);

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
        table1.currencyOpr = $scope.disbursementAccount.currencyCode;
        table1.exchangeRateOpr = $scope.disbursementAccount.exchangeRate;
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
        $scope.disbursementAccount.operationtables = $scope.tablerow;
        $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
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

    *//**
     * Calculate bc and tc amount with Exchange Rate
     *//*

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
         

    }

    *//**
     * amount calculation on detail table
     *//*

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

                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.actualbcAmount = 0;
                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            }
        }
    }

    $scope.calculategst = function() {
        
        if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined) {

            $scope.disbursementAccount.totalActualTCAmount = ($scope.disbursementAccount.totalActualTCAmount + parseFloat($scope.disbursementAccount.gstActual));
            $scope.disbursementAccount.totalActualBCAmount = ($scope.disbursementAccount.totalActualBCAmount + parseFloat($scope.disbursementAccount.gstlocalActual));
        }
    }

    $scope.totalAmtCal= function(obj){
        $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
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
                $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat((row.tcAmount*0.18).toFixed(2));
                $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat((row.bcAmount*0.18).toFixed(2));
                
                $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            } else {
                $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            }
            if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined && row.chkIndTax!='N') {

                $scope.disbursementAccount.totalActualTCAmount = totalActualTCAmount + ($scope.disbursementAccount.gstActual);
                $scope.disbursementAccount.totalActualBCAmount = totalActualBCAmount + ($scope.disbursementAccount.gstlocalActual);
            } else {
                $scope.disbursementAccount.totalActualTCAmount = parseFloat(totalActualTCAmount.toFixed(2));
                $scope.disbursementAccount.totalActualBCAmount = parseFloat(totalActualBCAmount.toFixed(2));
            }

            }
        });
 //       if(row.chkIndTax!='N'){
         
            if ($scope.disbursementAccount.gst != undefined && $scope.disbursementAccount.gstlocal != undefined ) {
                $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gst.toFixed(2));
                $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2)) + parseFloat($scope.disbursementAccount.gstlocal.toFixed(2));
            } else {
                $scope.disbursementAccount.totalTCAmount = parseFloat(totalTCAmount.toFixed(2));
                $scope.disbursementAccount.totalBCAmount = parseFloat(totalBCAmount.toFixed(2));
            }
//        }
            if ($scope.disbursementAccount.gstActual != undefined && $scope.disbursementAccount.gstlocalActual != undefined ) {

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

                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
            } else {
                rowOpr.actualbcAmountOpr = 0;
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
            }
        }
    }

    $scope.amountCalcBctoTc = function(exchagerate, index, row) {
        
        if (exchagerate > 0) {

           
             * if (!isNaN(parseFloat(row.bcAmount, 10))) {
             * 
             * var tcAmt = (isNaN(parseFloat(row.bcAmount, 10)) ? 0 :
             * row.bcAmount) * parseFloat(exchagerate); row.tcAmount =
             * parseFloat(tcAmt).toFixed(2);
             *  } else {
             * 
             * row.bcAmount = 0; row.tcAmount = 0; }
             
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
        $scope.disbursementAccount.totalTCAmountOpr = totalTCAmountOpr.toFixed(2);
        $scope.disbursementAccount.totalBCAmountOpr = totalBCAmountOpr.toFixed(2);

        $scope.disbursementAccount.totalActualTCAmountOpr = totalActualTCAmountOpr.toFixed(2);
        $scope.disbursementAccount.totalActualBCAmountOpr = totalActualBCAmountOpr.toFixed(2);

        $scope.disbursementAccount.grandtotalTCAmount =parseFloat($scope.disbursementAccount.totalTCAmountOpr) +parseFloat($scope.disbursementAccount.totalTCAmount);
        $scope.disbursementAccount.grandtotalBCAmount =parseFloat($scope.disbursementAccount.totalBCAmountOpr) +parseFloat($scope.disbursementAccount.totalBCAmount);

        $scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount); 
        $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount); 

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

                var port = $scope.disbursementAccount.portCode;
                    
                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;
               

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                
   //             var port = $scope.disbursementAccount.portCode;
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
            //             
            // if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
            //                 
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //                 
            // $scope.disbursementAccount.totalActualTCAmount = totalAmt;
            // }
            // else{
            //                 
            // $scope.disbursementAccount.totalActualTCAmount =
            // row.actualtcAmount;
            // }
            //            
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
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
                
                var port = $scope.disbursementAccount.portCode;
                    
                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmount) + PerAmt;

                    var PerAmt = (parseFloat(row.bcAmount) * 10) / 100
                    var totalPerAmtless = parseFloat(row.bcAmount) - PerAmt;   

               

                var bcAmt = parseFloat(tcAmount) / row.exchangeRate;
                
 //               var port = $scope.disbursementAccount.portCode;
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
            //             
            // if(!isNaN($scope.disbursementAccount.totalActualTCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualTCAmount).toFixed(2);
            //                 
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(tcAmount) ;
            //                 
            // $scope.disbursementAccount.totalActualTCAmount = totalAmt;
            // }
            // else{
            //                 
            // $scope.disbursementAccount.totalActualTCAmount =
            // row.actualtcAmount;
            // }
            //            
            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            row.actualbcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            if (row.actualbcAmount != 0) {
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        }

    }

    // operation

    $scope.bcamountCalculation = function(actualtcAmountOpr, index, rowOpr) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
            var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
            rowOpr.actualbcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOpr();
        } else {
            $scope.disbursementAccount.exchangeRate = 1.0;
            var bcAmt = (parseFloat(actualtcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
            rowOpr.actualbcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOpr();
        }

    }

    $scope.totalAmountCalculationOpr = function() {
        
        var crDtlRowDatas = $scope.disbursementAccount.operationtables;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].actualbcAmountOpr);
            tcAmt += parseFloat(crDtlRowDatas[key].actualtcAmountOpr);
            $scope.disbursementAccount.totalActualBCAmountOpr = bcAmt.toFixed(2);
            $scope.disbursementAccount.totalActualTCAmountOpr = tcAmt.toFixed(2);

        });
        
        $scope.disbursementAccount.grandtotalTCAmount =parseFloat($scope.disbursementAccount.totalTCAmountOpr) +parseFloat($scope.disbursementAccount.totalTCAmount);
        $scope.disbursementAccount.grandtotalBCAmount =parseFloat($scope.disbursementAccount.totalBCAmountOpr) +parseFloat($scope.disbursementAccount.totalBCAmount);

        $scope.disbursementAccount.grandtotalActualTCAmount = parseFloat($scope.disbursementAccount.totalActualTCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualTCAmount); 
        $scope.disbursementAccount.grandtotalActualBCAmount = parseFloat($scope.disbursementAccount.totalActualBCAmountOpr) + parseFloat($scope.disbursementAccount.totalActualBCAmount); 
    }

    $scope.totalbcamountCalculation = function(tcAmountOpr, index, rowOpr) {

        // row.tcamount =parseFloat(tcamount);
        if ($scope.disbursementAccount.exchangeRate != 0 && $scope.disbursementAccount.exchangeRate != "") {
            var bcAmt = (parseFloat(tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
            rowOpr.bcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOprTotal();
        } else {
            $scope.disbursementAccount.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcAmountOpr) / $scope.disbursementAccount.exchangeRate).toFixed(2);
            rowOpr.bcAmountOpr = bcAmt;
            $scope.totalAmountCalculationOprTotal();
        }

    }

    $scope.totalAmountCalculationOprTotal = function() {
        
        var crDtlRowDatas = $scope.disbursementAccount.operationtables;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].bcAmountOpr);
            tcAmt += parseFloat(crDtlRowDatas[key].tcAmountOpr);
            $scope.disbursementAccount.totalBCAmountOpr = bcAmt.toFixed(2);
            $scope.disbursementAccount.totalTCAmountOpr = tcAmt.toFixed(2);

        });

    }

 // operation

    
    $scope.actualamountCalculationTCTableOpr = function(tcAmountOpr, index, rowOpr) {

        if (rowOpr.expenseTypeOpr == "" || rowOpr.expenseTypeOpr == null || rowOpr.expenseTypeOpr == undefined) {
            rowOpr.actualbcAmountOpr = 0;
            rowOpr.actualtcAmountOpr = 0;
            logger.logerror("Please select Expense Type");
            
        }else if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr =="EC008"  ){
            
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
                               
                           } else if($scope.disbursementAccount.supplierCode != 'VSIM0006'){
                               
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
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
            } else {
                rowOpr.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }
        }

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
            
        }
             * else if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr
             * =="EC008" ){
             
            
            if(row.bcAmountOpr =="" || row.bcAmountOpr == null || row.bcAmountOpr == undefined || row.bcAmountOpr =="0"){
                row.bcAmountOpr = 0;
            }
            
            if (!isNaN(tcAmount) && tcAmount != 0) {
                if (parseFloat(row.exchangeRateOpr) != 0 && row.exchangeRateOpr != "" && !isNaN(row.exchangeRateOpr)) {
                    row.select = true;
                    var bcAmt = Math.floor((parseFloat(tcAmount) / row.exchangeRateOpr) * 100) / 100;

                    var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                    var totalPerAmt = parseFloat(row.bcAmountOpr) + PerAmt;
                    var port = $scope.disbursementAccount.portCode;

                    if((row.expenseTypeOpr == "EC003" && port.includes("PSA") ) || (row.expenseTypeOpr == "EC018" && port.includes("PSA") )){
                        var PerAmt = (parseFloat(row.bcAmountOpr) )
                        var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;   
                    }else{
                        var PerAmt = (parseFloat(row.bcAmountOpr) * 10) / 100
                        var totalPerAmtless = parseFloat(row.bcAmountOpr) - PerAmt;   
                    }
                    

                    var bcAmt = parseFloat(tcAmount) / row.exchangeRateOpr;
         //           var port = $scope.disbursementAccount.portCode;
                    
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
                                
                            } else if($scope.disbursementAccount.supplierCode != 'VSIM0006'){
                                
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
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);

            } else {
                row.actualbcAmountOpr = 0;
                $scope.calTaxAmountOpr(row);
                if (row.actualbcAmountOpr != 0) {
                    logger.logError("Please enter the TC Amount in Row" + (index + 1));
                }
            }
         } 
        
    }

 
    $scope.actualamountCalculationBCTableOpr = function(bcAmountOpr, index, rowOpr) {

        if(rowOpr.expenseTypeOpr == "EC003" || rowOpr.expenseTypeOpr == "EC018" || rowOpr.expenseTypeOpr =="EC008" || rowOpr.expenseTypeOpr =="EC009" || rowOpr.expenseTypeOpr =="EC012" || rowOpr.expenseTypeOpr =="EC013" || rowOpr.expenseTypeOpr =="EC014" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019"){
         // if($scope.disbursementAccount.agent != 'VSIM0006' &&
            // rowOpr.expenseTypeOpr !="EC008"){

            
            if (rowOpr.actualbcAmountOpr != "" && !isNaN(rowOpr.actualbcAmountOpr)) {
                if (parseFloat(rowOpr.actualtcAmountOpr) != 0 && rowOpr.actualtcAmountOpr != "" && !isNaN(rowOpr.actualtcAmountOpr)) {
                    rowOpr.exchangeRateOpr = (parseFloat(rowOpr.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                    $scope.calTaxAmountOpr(rowOpr);
                    
                    var port = $scope.disbursementAccount.portCode;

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
    
                $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
            } else {
                rowOpr.actualtcAmountOpr = 0;
                $scope.calTaxAmountOpr(rowOpr);
                logger.logError("Please enter the BC Amount in Row" + (index + 1));
            }
        }
        
    }
    
    
    $scope.actualamountCalculationBCTableCondOpr = function(bcAmountOpr, index, row) {
        
        if(row.expenseTypeOpr == "EC003" || row.expenseTypeOpr == "EC018" || row.expenseTypeOpr =="EC008" || row.expenseTypeOpr =="EC009" || row.expenseTypeOpr =="EC012" || row.expenseTypeOpr =="EC013" || row.expenseTypeOpr == "EC020" || row.expenseTypeOpr =="EC014" || row.expenseTypeOpr =="EC011" || row.expenseTypeOpr =="EC015" || row.expenseTypeOpr =="EC019"){
            
           // if($scope.disbursementAccount.agent != 'VSIM0006' &&
            // row.expenseTypeOpr !="EC008"){

        
            if (bcAmountOpr != 0) {
                if (row.actualbcAmountOpr != "" && !isNaN(row.actualbcAmountOpr) && parseFloat(row.actualbcAmountOpr) != 0) {
                   // if (parseFloat(row.actualtcAmountOpr) != 0 && row.actualtcAmountOpr != "" && !isNaN(row.actualtcAmountOpr)) {
                        
                    var tcAmt = Math.floor((parseFloat(bcAmountOpr) * row.exchangeRateOpr) * 100) / 100;
                    row.actualtcAmountOpr = parseFloat(tcAmt).toFixed(2);
                      //  row.exchangeRateOpr = (parseFloat(row.tcAmountOpr) / parseFloat(bcAmountOpr)).toFixed(2);
                        $scope.calTaxAmountOpr(row);
                        row.select = true;
                        var port = $scope.disbursementAccount.portCode;
                        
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

                    } else {
                        row.actualbcAmountOpr = 0;
                        row.exchangeRateOpr = 0;
                        $scope.calTaxAmountOpr(row);
                        logger.logError("Please enter the TC Amount in Row" + (index + 1));
                    }
    
                    $scope.calculateTotalAmountOpr($scope.disbursementAccount.operationtables);
    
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
                
                var port = $scope.disbursementAccount.portCode;
                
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
                
                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
            } else {
                row.actualbcAmount = 0;
                row.exchangeRate = 0;
                $scope.calTaxAmount(row);
                // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
                logger.logError("Please enter the TC Amount in Row" + (index + 1));
            }

            // if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
            // {
            // var beforeAmount=
            // parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
            //                     
            // var totalAmt = parseFloat(beforeAmount) + parseFloat(bcAmount) ;
            //                     
            // $scope.disbursementAccount.totalActualBCAmount = totalAmt;
            // }
            // else{
            //                     
            // $scope.disbursementAccount.totalActualBCAmount =
            // row.actualbcAmount;
            // }

            $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

        } else {
            //row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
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
                    var port = $scope.disbursementAccount.portCode;
                    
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
                                
                                 if ($scope.voyagecount == "false"){ 
                                logger.logError("Actual BC Amount should not decrease less than 10 Percentage")
                                row.actualbcAmount = ""
                                 } 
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

                // if(!isNaN($scope.disbursementAccount.totalActualBCAmount))
                // {
                // var beforeAmount=
                // parseFloat($scope.disbursementAccount.totalActualBCAmount).toFixed(2);
                //                     
                // var totalAmt = parseFloat(beforeAmount) +
                // parseFloat(bcAmount) ;
                //                     
                // $scope.disbursementAccount.totalActualBCAmount = totalAmt;
                // }
                // else{
                //                     
                // $scope.disbursementAccount.totalActualBCAmount =
                // row.actualbcAmount;
                // }

                $scope.calculateTotalAmount($scope.disbursementAccount.credittables);

            }
        } else {
           // row.actualtcAmount = 0;
            $scope.calTaxAmount(row);
            // $scope.calculateTotalAmount($scope.disbursementAccount.credittables);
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
    
 
   
     * $scope.uploadfile = function() {  console.log("testing")
     * 
     * if ($scope.files.length > 0) {
     * 
     * angular.forEach($scope.files, function(files, index) { $.ajax({ type :
     * "POST", url : "app/disbursementaccounting/saveuploadfile", data :
     * frmData, contentType : false, processData : false, success :
     * function(result) { } }); });
     *  } logger.logSuccess("Updated Succesfully!");
     * $location.path('/transaction/accountpayables/disbursementaccountingt/list');
     * else { logger.logError("Can't Update"); }
     * 
     *  }
     
 
    
    
    
   
  
});*/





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





