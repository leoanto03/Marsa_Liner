'use strict';
app.controller('mdaListCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,
        sharedProperties, $state, $window, $controller, $stateParams) {

    debugger;
    //$scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = false;
    $scope.hideDownloadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideDownloadIcon = false;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;

    $scope.getMdaList = function() {

        $http.get('app/mdaaccounting/getMdaAgentList').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaList)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lMdaList);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getMdaList();

    $scope.addMonthlyDisbursement = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : objMdaBean.supplierCode
        });
    }

    $scope.viewMonthlyDisbursement = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : objMdaBean.supplierCode
        });
    }

    $scope.approve = function(objMdaBean) {
        sharedProperties.setObject(objMdaBean);
        $state.go('app.finance.transaction.disbursementaccounting.mdaapprove', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });

        /*
         * $http.post('app/mdaaccounting/approve',
         * objMdaBean).success(function(datas) { debugger; if(datas.success){
         * logger.logSuccess("Approved successfully"); $scope.getMdaList();
         * 
         * $state.transitionTo($state.current, $stateParams, { reload: true });
         * }else{ logger.logError("Unable to approve"); }
         * 
         * 
         * }).error(function(datas) { logger.logError("Error Please Try Again");
         * });
         */
    }

});

app.controller('mdaCtrl', function($scope, $rootScope, $http, $location, logger, $log,
        ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams) {

    debugger;
    //$scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.initial = {};
    $scope.isAdd = false;
    $scope.hideDownloadIcon = true;
    $scope.remittancesOpenBal = 0;
    $scope.showExcel = true;

    $scope.mdaAcc = {

        year : '',
        month : '',
        supplierCode : ''
    }

    $scope.getDropDown = function() {
        $http.get('app/mdaaccounting/dropDown').success(function(datas) {
            // $scope.monthList = datas.monthList;
            $scope.yearList = datas.yearList;
        }).error(function(datas) {
        });
    }
    $scope.getDropDown();

    $http.get('app/disbursementaccounting/supplier').success(function(data) {
        console.log("supplier");
        console.log(data);
        $scope.supplierList = data;

    }).error(function(data) {
    });

    $scope.monthList = [];
    debugger;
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

    $scope.mdaAccounting = {

        userAgent : '',
        userId : ''
    }

    $scope.agent = $stateParams.agentCode;
    /*
     * $scope.getMdaList = function() {
     * 
     * $http.post('app/mdaaccounting/getMdaList',
     * $scope.mdaAcc).success(function(data) { if (data.success == true &&
     * !utilsService.isUndefinedOrNull(data.lMdaList)) { $scope.rowCollection =
     * data.lMdaList; $scope.mdaAccounting.userAgent = data.userAgent;
     * $scope.mdaAccounting.userId = data.userId;
     * 
     * angular.forEach($scope.rowCollection, function(row, index) {
     * 
     * if (row.status == 'P') {
     * 
     * row.status1 = 'Pending' } else if (row.status == 'A') {
     * 
     * row.status1 = 'Approved' }
     * 
     * else if (row.status == 'R') {
     * 
     * row.status1 = 'Rejected' } else if (row.status == 'PA') {
     * 
     * row.status1 = 'Partialy Approved' } else if (row.status == 'NA') {
     * 
     * row.status1 = 'Not Allocated' }
     * 
     * }); } }).error(function(data) { logger.logError("Error Please Try
     * Again"); }); };
     * 
     * $scope.getMdaList();
     */

    $scope.addAgentDisbursement = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mdaAgentYear',{agentCode:objMdaBean.supplierCode,companyCode:objMdaBean.companyCode});
    };
    

    
    $http.post('app/mdaaccounting/getMdaListAgent', $scope.mdaAcc).success(function(data) {
        if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaList)) {
            $scope.rowCollection = data.lMdaList;
            $scope.mdaAccounting.userAgent = data.userAgent;
            $scope.mdaAccounting.userId = data.userId;

            angular.forEach($scope.rowCollection, function(row, index) {
                row.status1 = 'Pending'
                /*if (row.status == 'P') {

                    row.status1 = 'Pending'

                } else if (row.status == 'A') {

                    row.status1 = 'Approved'
                }

                else if (row.status == 'R') {

                    row.status1 = 'Rejected'
                } else if (row.status == 'PA') {

                    row.status1 = 'Partialy Approved'
                } else if (row.status == 'NA') {

                    row.status1 = 'Not Allocated'
                }*/

            });

        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.search = function() {

        $http.post('app/mdaaccounting/getMdaList', $scope.mdaAcc).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaList)) {
                $scope.rowCollection = data.lMdaList;
                $scope.mdaAccounting.userAgent = data.userAgent;
                $scope.mdaAccounting.userId = data.userId;

                angular.forEach($scope.rowCollection, function(row, index) {

                    if (row.status == 'P') {

                        row.status1 = 'Pending'

                    } else if (row.status == 'A') {

                        row.status1 = 'Approved'
                    }

                    else if (row.status == 'R') {

                        row.status1 = 'Rejected'
                    } else if (row.status == 'PA') {

                        row.status1 = 'Partialy Approved'
                    } else if (row.status == 'NA') {

                        row.status1 = 'Pending'
                    }

                });

            } else {

                $scope.rowCollection = [];
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
   
    
    
   /* $scope.addAgentDisbursement = function(objMdaBean, trIndex) {
       // alert(trIndex);
        $scope.level1index = trIndex;
        console.log(objMdaBean);
        $http.get('app/mdaaccounting/getSupplierYear?agent=' + objMdaBean.supplierCode + '&companyCode=' + objMdaBean.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lSupplierYearList)) {

                $scope.rowCollection[trIndex].subList = data.lSupplierYearList;
                $scope.rowCollection[trIndex].userAgent = data.userAgent;
                $scope.rowCollection[trIndex].userId = data.userId;
                
                angular.forEach($scope.rowCollection[trIndex].subList, function(row, index) {
                    row.year = row.year;
                    if (row.status == 'P') {

                        row.status1 = 'Pending'

                    } else if (row.status == 'A') {

                        row.status1 = 'Approved'
                    }

                    else if (row.status == 'R') {

                        row.status1 = 'Rejected'
                    } else if (row.status == 'PA') {

                        row.status1 = 'Partialy Approved'
                    } else if (row.status == 'NA') {

                        row.status1 = 'Not Allocated'
                    }

                });

            }
        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
    }
*/
    


    

    $scope.addMonthlyDisbursement = function(objMdaBean) {
        console.log(objMdaBean);
        $state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            agentName : objMdaBean.supplierName,
            monYear : objMdaBean.monthOfYear,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });
    }

    $scope.viewMonthlyDisbursement = function(objMdaBean) {
        console.log(objMdaBean);
        $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });
    }

    

    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }
    $scope.approve = function(objMdaBean) {

        $state.go('app.finance.transaction.disbursementaccounting.mdaapprove', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });

        /*
         * $http.post('app/mdaaccounting/approve',
         * objMdaBean).success(function(datas) { debugger; if(datas.success){
         * logger.logSuccess("Approved successfully"); $scope.getMdaList();
         * 
         * $state.transitionTo($state.current, $stateParams, { reload: true });
         * }else{ logger.logError("Unable to approve"); }
         * 
         * 
         * }).error(function(datas) { logger.logError("Error Please Try Again");
         * });
         */
    }
    
    // ADDED BY SUNDAR FOR MDA LIST EXPORT (MSA Status Download)
    
    $scope.excel = function(){
        var url = 'app/mdaaccounting/exportMsaValues';
         $http.get(url).success(function(data) {
            if (data.success ) {
                $("#MSAExport").bind('click', function() {
                });
                $('#MSAExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            }else{
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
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
    
    // END

});


app.controller('mdaCtrlAdd1', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams, disbursementService) {

    $scope.toggleBlock = function(blockId) {
        $('#' + blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    debugger;
    $scope.agent = $stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;

    $scope.agentName = $stateParams.agentName;
    $scope.monthOfYear = $stateParams.monYear;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;
    var curYear = today.getFullYear();

    $scope.itemsByPage = 12;
    
    $scope.addMonthlyDisbursement = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mdaAdd', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });
    }
    
    $scope.addMonthlyDisbursementNonAgent = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mdaAddNonAgent', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName
        });
    }

    $scope.viewMonthlyDisbursement = function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName,
            submitStatus : objMdaBean.submitstatus,
            status : objMdaBean.status
        });
    }

    
    $scope.editMonthlyDisbursement = function(objMdaBean) {
        console.log(objMdaBean);
        $state.go('app.finance.transaction.disbursementaccounting.mdaEdit', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName,
            submitStatus : objMdaBean.submitstatus
        });
    }
    $scope.approve = function(objMdaBean) {
        sharedProperties.setObject(objMdaBean);
        $state.go('app.finance.transaction.disbursementaccounting.mdaapprove', {
            agentCode : objMdaBean.supplierCode,
            month : objMdaBean.month,
            year : objMdaBean.year,
            companyCode : objMdaBean.companyCode,
            companyName : objMdaBean.companyName,
            submitStatus : objMdaBean.submitstatus
        });
    }
    $scope.mdaAcc = {

        curYear : '',
        month : '',
        year : ''
    }
    
    $scope.addNILMSA = function() {
        
        $http.get('app/mdaaccounting/getSubmitNilMsa?agent=' + $stateParams.agentCode + '&companyCode=' + $stateParams.companyCode).success(function(data) {
            debugger;

            if (data.success == true && !utilsService.isUndefinedOrNull(data.nilMSaList)) {
                debugger;    
                console.log(data);
                
                if(data.nilMSaList[0].description == 'Pending'){
                    
                    $state.go('app.finance.transaction.disbursementaccounting.mda', {
                                               agentCode : $scope.agent
                                           });
                   logger.logSuccess("Pending MSA available for the month : "+data.nilMSaList[0].monthOfYear);                      
                }else{
                    
                    $state.go('app.finance.transaction.disbursementaccounting.mdaSubmitNil', {
                        agentCode : $stateParams.agentCode,
                        month : $stateParams.month,
                        year : $stateParams.year,
                        companyCode : $stateParams.companyCode,
                        companyName : $stateParams.companyName
                    });
                    
                    $scope.getSubmitNilMsa();
                }
       
            }
        });
    }
    

    // $scope.mnth = $scope.monthOfYear.split("-")
    // $scope.mdaAcc.month = $scope.mnth[0];
    $scope.mdaAcc.year = $scope.year;

    $scope.mdaAcc.curYear = curYear.toString();

    $scope.rowCollection = [];
    
    

    $scope.mdaAccounting = {
        supplierCode : '',
        supplierName : '',
        month : 0,
        year : 0,
        monthOfYear : '',
        companyCode : '',
        companyName : '',
        lMdaMonthlyList : [],
        lOtherCostList : [],
        lRemittancePaidList : [],
        lRemittanceReceivedList : [],
        lAgentsCollectionMade : [],
        lAgencyMonitoringFeeList : [],
        lOtherCreditlist : [],
        exchangeRate : '',
        tcAmountOpenBal : '',
        bcAmountOpenBal : '',
        closingTcAmount : '',
        closingBcAmount : '',
        nilMsa : 'N',
        exgAmountTC:'',
        jvNo:''

    }

    $scope.mdaAccounting.companyCode = $stateParams.companyCode;

 
    
    var closingTcAmount = 0;
    var closingBcAmount = 0;

    var daTotalTcAmount = 0;
    var daTotalBcAmount = 0;

    var otherCostTotalTcAmount = 0;
    var otherCostTotalBcAmount = 0;

    var remittancePaidTotalTcAmount = 0;
    var remittancePaidTotalBcAmount = 0;

    var remittanceReciTotalTcAmount = 0;
    var remittanceReciTotalBcAmount = 0;

    var otherCreditTotalTcAmount = 0;
    var otherCreditTotalBcAmount = 0;

    var freightModeTotalTcAmount = 0;
    var freightModeTotalBcAmount = 0;
    
    var agencyMonitoringTotalTcAmount = 0;
    var agencyMonitoringTotalBcAmount = 0;

    var toMdaProAllo = true;

    $scope.viewDisProvision = function(obj) {

      $window.open('/MARSALINER/#/controlscreen/mdaProAllo?disbursementAcctCode=' + obj.disbursementCode + '&isedit=' + toMdaProAllo + '&monthYear=' + obj.monthOfYear);

        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

    };

    
    $scope.agent=$stateParams.agentCode;
    $scope.getMonthlyDisbursementList = function() {
        debugger
        $http.get('app/mdaaccounting/getSupplierMonth?agent=' + $scope.agent + '&companyCode=' + $scope.companyCode+ '&year=' + $scope.year).success(function(data) {

            $scope.rowCollection = data.lSupplierMonthList;
            $scope.mdaAccounting.userAgent = data.userAgent;
            $scope.mdaAccounting.userId = data.userId;
            
            angular.forEach($scope.rowCollection, function(row, index) {
                row.year = row.year;
                if (row.status == 'P') {

                    row.status1 = 'Pending'

                } else if (row.status == 'A') {

                    row.status1 = 'Approved'
                }

                else if (row.status == 'R') {

                    row.status1 = 'Rejected'
                } else if (row.status == 'PA') {

                    row.status1 = 'Partialy Approved'
                } else if (row.status == 'NA') {

                    row.status1 = 'Pending'
                }

            });

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getMonthlyDisbursementList();
    
    
   
    
    $scope.getSupplierCurrency = function(agentCode) {
        debugger;
        $http.post('app/purchaseinvoice/getSupplierCur', agentCode).success(function(datas) {
            debugger;
            $scope.supplierCur = datas;
            $scope.currency = $scope.supplierCur[0].currency;
            $scope.exchangeRate = $scope.supplierCur[0].exchangeRate;
            $scope.fromCurrency = $scope.supplierCur[0].fromCurrency;
            $scope.toCurrency = $scope.supplierCur[0].toCurrency;

            $scope.mdaAccounting.exchangeRate = $scope.supplierCur[0].exchangeRate;

        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.mdaAccounting.exchangeRate != undefined && $scope.mdaAccounting.exchangeRate != 0 && $scope.mdaAccounting.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.mdaAccounting.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }

        $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount) + parseFloat(tcAmount)
        $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)

        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    $scope.calculateExchageRateHdr = function(excahgerate) {
        debugger;
        if (excahgerate > 0) {

            if (isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10))) {
                debugger;
                if (isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                    $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
            }

            $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)
            parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

        } else {
            $scope.mdaAccounting.bcAmountOpenBal = parseFloat(0).toFixed(2);
        }

    }

    $scope.getSupplierCurrency($scope.agent);

    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }

    /** LOADING OF DTL TABLES * */
    $scope.loadOtherCostTable = function() {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }
    
    $scope.loadOtherDebitTable = function() {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherdebitslist.push(table);
    }

    // $scope.loadOtherCostTable();

    $scope.loadRemittancePaidTable = function() {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    // $scope.loadRemittancePaidTable();

    $scope.loadRemittanceReceivedTable = function() {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    // $scope.loadRemittanceReceivedTable();

    $scope.loadAgentCollectionMade = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                $scope.mdaAccounting.monthOfYear = data.lAgentCollectionList[0].monthOfYear;

                
                angular.forEach(data.lAgentCollectionList, function(value, key) {

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });

                closingTcAmount = closingTcAmount - freightModeTotalTcAmount;
                closingBcAmount = closingBcAmount - freightModeTotalBcAmount;
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
                
                $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    }

    $scope.loadAgentCollectionMade();
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
    
    $scope.loadAgencyMonitoringFees = function() {
    
       if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'   
            && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
            && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
        
          $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
            
          console.log(data.lAgencyMonitoringFeeList);
          $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList; 
        
          angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {

            agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount;
            agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount;

          });
        
          $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
          $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
            
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
       }
    }
    
    $scope.loadAgencyMonitoringFees();

   // END

    $scope.loadOtherCreditTable = function() {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }

    // $scope.loadOtherCreditTable();

    $scope.addOtherCostRow = function(otherCost) {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    $scope.removeOtherCostRow = function(otherCost) {
        $scope.tableOtherCostrow = [];
        angular.forEach(otherCost, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCostrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCostList = $scope.tableOtherCostrow;

    };

    $scope.addRemittancePaidRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0,
             rpflag :'No'
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    $scope.removeRemittancePaidRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.addRemittanceReceivedRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0,
            rrflag:'No'
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    $scope.removeRemittanceReceivedRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.addOtherCreditsRow = function(otherCredits) {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }
    $scope.removeOtherCreditsRow = function(otherCredits) {
        $scope.tableOtherCreditsrow = [];
        angular.forEach(otherCredits, function(row, index) {
            var check = row.select;
            var check1 = row.otherCreditsDescrption;
            var daReject = check1.substring(0,3);
            
            if(daReject =='DC0'){
                check = "";
            }
            
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCreditsrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCreditlist = $scope.tableOtherCreditsrow;
        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    // BC to TC Amt on header
    $scope.otherBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
            if (rowData.otherTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherTCAmount = Math.floor((parseFloat(rowData.otherBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

    }

    // TC to BC Amt on header
    $scope.otherTCCalc = function(rowData) {
        if (rowData.otherTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherBCAmount = parseFloat($scope.checkIsNaN(rowData.otherBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherBCAmount = 0;
        }

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.otherExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherBCAmount = parseFloat(rowData.otherBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherBCAmount = parseFloat(0).toFixed(2);
            }
        }

    }

    // remittance paid
    // BC to TC Amt on header
    $scope.remitPaidBCCalc = function(rowData) {

        // rowData.exchangeRate =
        // (row.remitPaidTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitPaidBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
            if (rowData.remitPaidTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitPaidTCAmount = Math.floor((parseFloat(rowData.remitPaidBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitPaidTCCalc = function(rowData) {
        if (rowData.remitPaidTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitPaidBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitPaidBCAmount = parseFloat($scope.checkIsNaN(rowData.remitPaidBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitPaidBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitPaidExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitPaidTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitPaidBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitPaidBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitPaidBCAmount = parseFloat(rowData.remitPaidBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitPaidBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // remittance received
    // BC to TC Amt on header
    $scope.remitRecBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitReceivedTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitReceivedBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
            if (rowData.remitReceivedTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitReceivedTCAmount = Math.floor((parseFloat(rowData.remitReceivedBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitRecTCCalc = function(rowData) {
        debugger
        if (rowData.remitReceivedTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(rowData.remitReceivedBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitReceivedBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitRecExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitReceivedTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitReceivedBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitReceivedBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitReceivedBCAmount = parseFloat(rowData.remitReceivedBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitReceivedBCAmount = parseFloat(0).toFixed(2);
            }
        }
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // other credits
    // BC to TC Amt on header
    $scope.ocBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherCreditsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
            if (rowData.otherCreditsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherCreditsTCAmount = Math.floor((parseFloat(rowData.otherCreditsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.ocTCCalc = function(rowData) {
        if (rowData.otherCreditsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherCreditsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherCreditsBCAmount = 0;
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.ocExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherCreditsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherCreditsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherCreditsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherCreditsBCAmount = parseFloat(rowData.otherCreditsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherCreditsBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    $scope.getMonthlyDisbursementAgent = function() {
        $scope.mdaAccounting.supplierCode = $scope.agent;
        $scope.mdaAccounting.supplierName = $scope.agentName;
        $scope.mdaAccounting.monthOfYear = $scope.monthOfYear;
        $scope.mdaAccounting.companyCode = $scope.companyCode;
        $scope.mdaAccounting.companyName = $scope.companyName;
        $scope.mdaAccounting.month = $scope.month;
        
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

       $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;

            if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                debugger;    
                console.log(data);
                $scope.mdaAccounting.userAgent = data.userAgent;
                $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                console.log("second list on edit")
                console.log($scope.rowCollection);
                if (data.lMdaMonthlyList.length > 0) {
                    $scope.mdaAccounting.supplierCode = $scope.agent; // data.lMdaMonthlyList[0].supplierCode;
                    $scope.mdaAccounting.supplierName = $scope.agentName; // data.lMdaMonthlyList[0].supplierName;
                    $scope.mdaAccounting.monthOfYear = $scope.monthOfYear; // data.lMdaMonthlyList[0].monthOfYear;
                    $scope.mdaAccounting.companyCode = $scope.companyCode;
                    $scope.mdaAccounting.companyName = $scope.companyName;
                    $scope.mdaAccounting.month = $scope.month;
                    $scope.mdaAccounting.year = $scope.year;
                }
                $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                $scope.remittancesOpenBalbc = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBalbc;

                $scope.mdaAccounting.tcAmountOpenBal = $scope.remittancesOpenBal;
                $scope.mdaAccounting.bcAmountOpenBal = $scope.remittancesOpenBalbc;
                //$scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.mdaAccounting.tcAmountOpenBal / $scope.mdaAccounting.exchangeRate).toFixed(2)

                $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                $scope.exgGainLossTC = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmountTC;
                $scope.jvNo = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].jvNo;
                if($scope.submitStatus!='Submitted'){
                $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                $scope.mdaAccounting.jvNo = $scope.jvNo;
                }
                
                console.log("Opening Balance BC : "+$scope.mdaAccounting.bcAmountOpenBal);
                console.log("Opening Balance TC : "+$scope.mdaAccounting.tcAmountOpenBal);
                data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                $scope.mdaAccounting.postPonedList = data.postPonedList;

                closingTcAmount = 0.0;
                closingBcAmount = 0.0;
                angular.forEach(data.lMdaMonthlyList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.tcAmount
                    closingBcAmount = closingBcAmount + value.bcAmount

                    daTotalTcAmount = daTotalTcAmount + value.tcAmount
                    daTotalBcAmount = daTotalBcAmount + value.bcAmount
                });
                
                console.log("DA Total BC : "+daTotalBcAmount);
                console.log("DA Total TC : "+daTotalTcAmount);
                // //
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                    closingBcAmount = closingBcAmount + value.remitPaidBCAmount

                    remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                    remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                });

                console.log("RP Total BC : "+remittancePaidTotalBcAmount);
                console.log("RP Total TC : "+remittancePaidTotalTcAmount);
                
                angular.forEach($scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount;
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount;
                });

                console.log("Freigtht Total BC : "+freightModeTotalBcAmount);
                console.log("Freigtht Total TC : "+freightModeTotalTcAmount);
                
                angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                    closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                    closingBcAmount = closingBcAmount - value.remitReceivedBCAmount

                    remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                    remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount

                });

                console.log("RR Total BC : "+remittanceReciTotalBcAmount);
                console.log("RR Total TC : "+remittanceReciTotalTcAmount);
                
                // angular.forEach(data.lOtherCostList,function(value,key){
                //                    
                // closingTcAmount=closingTcAmount+value.otherTCAmount
                // closingBcAmount=closingBcAmount+value.otherBCAmount
                //                   
                // otherCostTotalTcAmount=otherCostTotalTcAmount+value.otherTCAmount
                // otherCostTotalBcAmount=otherCostTotalBcAmount+value.otherBCAmount
                //      
                // });

                angular.forEach(data.lOtherCreditlist, function(value, key) {

                    closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });

                console.log("Other Credit Total BC : "+otherCreditTotalBcAmount);
                console.log("Other Credit Total TC : "+otherCreditTotalTcAmount);
                
                
                angular.forEach($scope.mdaAccounting.lOtherCostList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherTCAmount;
                    closingBcAmount = closingBcAmount + value.otherBCAmount;

                    otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount;
                    otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount;

                });
                
                // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
                
                angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.agencyMonitoringTCAmount
                    closingBcAmount = closingBcAmount + value.agencyMonitoringBCAmount

                    agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.agencyMonitoringTCAmount;
                    agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.agencyMonitoringBCAmount;
                });

                console.log("Agency Monitoring Total BC : "+agencyMonitoringTotalBcAmount);
                console.log("Agency Monitoring Total TC : "+agencyMonitoringTotalTcAmount);
                
                // END
                
                closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                
                $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
                $scope.mdaAccounting.closingBcAmount = closingBcAmount + parseFloat($scope.mdaAccounting.bcAmountOpenBal)

                $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                //
                $scope.mdaAccounting.daTotalTcAmount = parseFloat(daTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.daTotalBcAmount = parseFloat(daTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
                
                // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
                
                $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
                
                // END
                
             //   $scope.reportVoucherPrint();
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      
        // if($scope.companyCode =='C0001'){
       //if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
           
        $http.get('app/mdaaccounting/getUnbudgetCostForAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;
            
            if (data.success == true && !utilsService.isUndefinedOrNull(data.unBudgetedCostList)) {

                $scope.mdaAccounting.lOtherCostList = data.unBudgetedCostList;

                angular.forEach(data.unBudgetedCostList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherTCAmount;
                    closingBcAmount = closingBcAmount + value.otherBCAmount;

                    otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount;
                    otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount;

                });
                
                console.log("Claim Total BC : "+otherCostTotalBcAmount);
                console.log("Claim Total TC : "+otherCostTotalTcAmount);
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);

            }
            
        })
        //}
        // }
        
    }

    };
    
    
    /*$scope.getSubmitNilMsa = function() {
        $scope.mdaAccounting.supplierCode = $scope.agent;
        $scope.mdaAccounting.supplierName = $scope.agentName;
        $scope.mdaAccounting.monthOfYear = $scope.monthOfYear;
        $scope.mdaAccounting.companyCode = $scope.companyCode;
        $scope.mdaAccounting.companyName = $scope.companyName;
        $scope.mdaAccounting.month = $scope.month;

       $http.get('app/mdaaccounting/getSubmitNilMsa?agent=' + $scope.agent + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;

            if (data.success == true && !utilsService.isUndefinedOrNull(data.nilMSaList)) {
                debugger;    
                console.log(data);
                $scope.mdaAccounting.userAgent = data.userAgent;
                $scope.rowCollection = $scope.rowCollection.concat(data.nilMSaList);
                console.log("second list on edit")
                console.log($scope.rowCollection);
                if (data.nilMSaList.length > 0) {}
                 
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      
        

    };*/
    
   /* $scope.reportVoucherPrint=function(){
         
          var url = 'app/mdaaccounting/print?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode;
          var wnd = window.open(url, 'Simatech', 'height=700,width=800,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
          wnd.print();
      };*/
    $scope.calculateTotalAmountForRemitPaid = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitPaidTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitPaidTCAmount;
            }

            if (isNaN(row.remitPaidBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitPaidBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForRemitReci = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitReceivedTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitReceivedTCAmount;
            }

            if (isNaN(row.remitReceivedBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitReceivedBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForOtherCredit = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.otherCreditsTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.otherCreditsTCAmount;
            }

            if (isNaN(row.otherCreditsBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.otherCreditsBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    // ////////////
    $scope.calculateTotalClosingTcBcAmount = function() {

        debugger

        var closingTcAmount = 0;
        var closingBcAmount = 0;
        
        angular.forEach($scope.mdaAccounting.postPonedList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount

        });

        angular.forEach($scope.mdaAccounting.lMdaMonthlyList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount

        });
        // //
        
        // ADDED BY SUNDAR AGENCY MONITORING CALCULATION
        
        angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

            if(value.totalAmount == "" || value.totalAmount == undefined || value.totalAmount == null || value.totalAmount == NaN){
                value.totalAmount = 0;
            }
            
            if(value.totalAmount == "" || value.totalAmount == undefined || value.totalAmount == null || value.totalAmount == NaN){
                value.totalAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.totalAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.totalAmount)

        });
        
        // END
        
        angular.forEach($scope.mdaAccounting.lRemittancePaidList, function(value, key) {

            if(value.remitPaidTCAmount == "" || value.remitPaidTCAmount == undefined || value.remitPaidTCAmount == null || value.remitPaidTCAmount == NaN){
                value.remitPaidTCAmount = 0;
            }
            
            if(value.remitPaidBCAmount == "" || value.remitPaidBCAmount == undefined || value.remitPaidBCAmount == null || value.remitPaidBCAmount == NaN){
                value.remitPaidBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.remitPaidTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.remitPaidBCAmount)

        });

        angular.forEach($scope.mdaAccounting.lRemittanceReceivedList, function(value, key) {

            if(value.remitReceivedTCAmount == "" || value.remitReceivedTCAmount == undefined || value.remitReceivedTCAmount == null || value.remitReceivedTCAmount == NaN){
                value.remitReceivedTCAmount = 0;
            }
            
            if(value.remitReceivedBCAmount == "" || value.remitReceivedBCAmount == undefined || value.remitReceivedBCAmount == null || value.remitReceivedBCAmount == NaN){
                value.remitReceivedBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - parseFloat(value.remitReceivedTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.remitReceivedBCAmount)

        });

        angular.forEach($scope.mdaAccounting.lOtherCreditlist, function(value, key) {
            
            if(value.otherCreditsTCAmount == "" || value.otherCreditsTCAmount == undefined || value.otherCreditsTCAmount == null || value.otherCreditsTCAmount == NaN){
                value.otherCreditsTCAmount = 0;
            }
            
            if(value.otherCreditsBCAmount == "" || value.otherCreditsBCAmount == undefined || value.otherCreditsBCAmount == null || value.otherCreditsBCAmount == NaN){
                value.otherCreditsBCAmount = 0;
            }

            closingTcAmount = closingTcAmount - parseFloat(value.otherCreditsTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.otherCreditsBCAmount)

        });

        angular.forEach($scope.mdaAccounting.lOtherCostList, function(value, key) {
            
            if(value.otherTCAmount == "" || value.otherTCAmount == undefined || value.otherTCAmount == null || value.otherTCAmount == NaN){
                value.otherTCAmount = 0;
            }
            
            if(value.otherBCAmount == "" || value.otherBCAmount == undefined || value.otherBCAmount == null || value.otherBCAmount == NaN){
                value.otherBCAmount = 0;
            }

            closingTcAmount = closingTcAmount + value.otherTCAmount
            closingBcAmount = closingBcAmount + value.otherBCAmount

        });

        angular.forEach($scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

            if(value.agentTCCollectionAmount == "" || value.agentTCCollectionAmount == undefined || value.agentTCCollectionAmount == null || value.agentTCCollectionAmount == NaN){
                value.agentTCCollectionAmount = 0;
            }
            
            if(value.agentBCCollectionAmount == "" || value.agentBCCollectionAmount == undefined || value.agentBCCollectionAmount == null || value.agentBCCollectionAmount == NaN){
                value.agentBCCollectionAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
            closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

        });
        
        $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
        $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal

        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }

    $scope.getMonthlyDisbursementAgent();
    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : $scope.agent
        });
    }
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING SPLITUP
    $scope.rowCollectionsplit1 = [];
    $scope.showSplitPopupForAgencyMonitoring = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/agencyMonitoringDialog',
            controller : $controller('agencyMonitoringFeeCtrl', {
                    $scope : $scope,
                    row : row,
                }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit1 = row.SplitupNew;
     }
    
    // END

    $scope.saveMda = function() {
		logger.clearNew();
        console.log($scope.mdaAccounting);
        $http.post('app/mdaaccounting/saveMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                    agentCode : $scope.agent
                });
                logger.logSuccess("MDA Save successfully");

                // $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:$scope.agent})

            } else {
                logger.logErrorNew("Unable to save. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.saveSubmitMda = function(mdaAccounting) {
		logger.clearNew();
        
        console.log($scope.mdaAccounting);
        
        var flag1 = false;
        var isInvalid = true;
        var isInvalidOtherCredits = true;
                
                // ADDED BY SUGAND TO CHECK ALL DA SUBMISSION CONDITION
                
                if(mdaAccounting.lMdaMonthlyList != null && mdaAccounting.lMdaMonthlyList != undefined && mdaAccounting.lMdaMonthlyList != ""){
                    for(var i = 0; i<mdaAccounting.lMdaMonthlyList.length; i++){
                        if(mdaAccounting.lMdaMonthlyList[i].status=='Draft' || mdaAccounting.lMdaMonthlyList[i].status=='Pending'){
                            flag1 = true;
                            break;
                        }
                   }
                }
                
//                if(mdaAccounting.postPonedList != null && mdaAccounting.postPonedList != undefined && mdaAccounting.postPonedList != ""){
//                    for(var i = 0; i<mdaAccounting.postPonedList.length; i++){
//                        if(mdaAccounting.postPonedList[i].status=='Draft' || mdaAccounting.postPonedList[i].status=='Pending'){
//                            flag1 = true;
//                            break;
//                        }
//                   }
//                }
                
                // ADDED BY SUGAND TO CHECK ALL REJECTED DA SUBMISSION CONDITION
                
                if(mdaAccounting.rejectedDAList != null && mdaAccounting.rejectedDAList != undefined && mdaAccounting.rejectedDAList != ""){
                    for(var i = 0; i<mdaAccounting.rejectedDAList.length; i++){
                        if(mdaAccounting.rejectedDAList[i].status=='Draft' || mdaAccounting.rejectedDAList[i].status=='Pending'){
                            flag1 = true;
                            break;
                        }
                   }
                }
                
                for(var j=0 ; j<$scope.mdaAccounting.lOtherdebitslist.length ; j++){
                    if($scope.mdaAccounting.lOtherdebitslist[j].file!=null && $scope.mdaAccounting.lOtherdebitslist[j].file!="" && $scope.mdaAccounting.lOtherdebitslist[j].file!=undefined){
                        isInvalid = false;
                    }else{
                        isInvalid = true;
                        break;
                    }
                }
                
                if($scope.mdaAccounting.lOtherdebitslist.length==0){
                    isInvalid = false;
                }
                
             // ADDED BY SUGAND
                for(var j=0 ; j<$scope.mdaAccounting.lOtherCreditlist.length ; j++){
                    if($scope.mdaAccounting.lOtherCreditlist[j].file!=null && $scope.mdaAccounting.lOtherCreditlist[j].file!="" && $scope.mdaAccounting.lOtherCreditlist[j].file!=undefined){
                        isInvalidOtherCredits = false;
                    }else{
                        isInvalidOtherCredits = true;
                        break;
                    }
                }
                
                
                
                if($scope.mdaAccounting.lOtherCreditlist.length==0){
                    isInvalidOtherCredits = false;
                }
                
                
                // END
      if(!isInvalidOtherCredits){  
      if(!isInvalid){
        if(flag1 == false){
        $http.post('app/mdaaccounting/saveSubmitMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                    agentCode : $scope.agent
                });
                logger.logSuccess("MDA Submitted successfully");

                // $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:$scope.agent})

            } else {
                logger.logErrorNew("Unable to save. Please try again");
            }
        }).error(function(data) {
            logger.logErrorNew("Error Please Try Again");
        }); 
       }else{
            logger.logErrorNew("Entries pending for Approval...");
       }
      }else{
         logger.logErrorNew("Attachment is mandatory for Other Debits");
      }
      }else{
          logger.logErrorNew("Attachment is mandatory for Other Credits");
       }
    }

});

app.controller('mdaCtrlAdd', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, sharedProperties, $state, $window, $controller, $stateParams, disbursementService) {

    $scope.toggleBlock = function(blockId) {
        $('#' + blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    debugger;
    $scope.agent = $stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;
    
    $scope.rowCollectionsplit=[];
    $scope.files=[];

    $scope.agentName = $stateParams.agentName;
    $scope.monthOfYear = $stateParams.monYear;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;
    var curYear = today.getFullYear();

    $scope.mdaAcc = {

        curYear : '',
        month : '',
        year : ''
    }

    // $scope.mnth = $scope.monthOfYear.split("-")
    // $scope.mdaAcc.month = $scope.mnth[0];
    $scope.mdaAcc.year = $scope.year;

    $scope.mdaAcc.curYear = curYear.toString();

    $scope.rowCollection = [];
    
    $scope.mdaAccountingEntirePostpone = {
            voyageNo : '',
            portCode : '',
            companyCode : '',
            month : 0,
            year : 0,
            supplierCode : ''
        }
    

    $scope.mdaAccounting = {
        supplierCode : '',
        supplierName : '',
        month : 0,
        year : 0,
        monthOfYear : '',
        companyCode : '',
        companyName : '',
        lMdaMonthlyList : [],
        lOtherCostList : [],
        lRemittancePaidList : [],
        lRemittanceReceivedList : [],
        lAgentsCollectionMade : [],
        lAgencyMonitoringFeeList : [],
        lOtherCreditlist : [],
        lOtherdebitslist : [],
        lRemittanceReceivedList : [],
        exchangeRate : 0.0,
        tcAmountOpenBal : '',
        bcAmountOpenBal : '',
        closingTcAmount : '',
        view : false,
        closingBcAmount : '',
        exgAmountTC:0.0,
        amfSubmitDate : ''

    }
	
	
	// ADDED DISABLE FLAG FOR END OF LOAD OF MDADETAILS
	
	$scope.btnDisabled = true;
	
	// --------------------------------------------------
	
    
    // ADDED BY SUGAND FOR DA POSTPONE CHANGES
    
    $scope.printDA = function(disbursementCode){
        var url = '#/transaction/accountpayables/disbursementaccountingt/view/'+disbursementCode+'/true/view';
       // var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        //wnd.print();
        window.open(url, 'Simatech', 'height=1000,width=900,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }
    
    
    $scope.printReceiptVoucherDiv = function(voucherNo) {
        var url = 'app/cashbankreceipt/printOverdue?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }
    
    
    $scope.editDA = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submit', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : 'add',
            type : 'D',
            isedit : false
        });

    };
    
    $scope.editDAPostponed = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submitPostponed', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : 'add',
            type : 'P',
            isedit : false
        });

    };
    
    $scope.editDAwithCode = function(obj) {
		logger.clearNew();

        if (obj.submit == 'Submitted') {

            logger.logErrorNew("Can't be Edited. Already submitted");
        } else {

            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.subedit', {
                disbursementAcctCode : obj.disbursementCode,
                type : 'D',
                isedit : true,
                mdastatus : 'add'
            });
        }

    };
    
// ADDED BY SUGAND - AGENCY MONITORING FEE EXPORT EXCEL
    
    $scope.exportAgencyMonitoring = function(row) {
        
        if(row.SplitupNew.length>0){
            row.SplitupNew[0].supplierName = $scope.mdaAccounting.supplierName;
            row.SplitupNew[0].monthOfYear = $scope.mdaAccounting.monthOfYear;
            row.SplitupNew[0].companyCode = $stateParams.companyCode;
        }
        
        $http.post("app/mdaexport/exportAMF",row.SplitupNew).success(function(response) {
            if (response.success) {
                debugger;
                $("#AMFExport").bind('click', function() {
                });
                $('#AMFExport').simulateClick('click');
                logger.logSuccess("Agency Monitoring Fee Exported successfully!");
            } else {
                logger.logSuccess("Failed to export AMF");
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    // END
    
    // ADDED BY SUGAND
    
   
    $scope.postponePopUp = function(obj) {
        
        $scope.mdaAccountingEntirePostpone.voyageNo = '';
        $scope.mdaAccountingEntirePostpone.portCode = '';
        $scope.mdaAccountingEntirePostpone.companyCode = '';
        $scope.mdaAccountingEntirePostpone.month = 0;
        $scope.mdaAccountingEntirePostpone.year = 0;
        $scope.mdaAccountingEntirePostpone.supplierCode = ''
        
        ngDialog.close();
      ngDialog.open({
          template : 'postPonePopup',
          scope : $scope
      });
      
     
      
      $scope.mdaAccountingEntirePostpone.voyageNo = obj.voyageNo;
      $scope.mdaAccountingEntirePostpone.portCode = obj.portCode;
      $scope.mdaAccountingEntirePostpone.month = $stateParams.month;
      $scope.mdaAccountingEntirePostpone.year = $stateParams.year;
      $scope.mdaAccountingEntirePostpone.companyCode = $stateParams.companyCode;
      $scope.mdaAccountingEntirePostpone.supplierCode = $scope.agent;
        
    }
    
    $scope.confirmEntirePostpone = function(){
       logger.clearNew();
        $http.post('app/mdaaccounting/entirePostpone', $scope.mdaAccountingEntirePostpone).success(function(result) {
            if (result.success) {
                ngDialog.close();
                logger.logSuccess("DA postponed to next month successfully");
                location.reload();
            } else {
                logger.logErrorNew("Unable to Postpone. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    // END
    
    // END
    
    
    
    $scope.viewClaim = function(agentCorrectionId) {
        var url = $state.href('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
        window.open(url,'_blank');
    };
    
    $scope.rowCollectionsplit=[];
    $scope.showSplitPopup = function(row) {
     
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/controlscreen/mdaaccounting/splitagentDialog',
            /*    controller : $controller('mdaCtrlAdd', {
                    $scope : $scope,
                }),*/
                className : 'ngdialog-theme-plain',
                showClose : true,
                closeByDocument : false,
                closeByEscape : true,
            });
        
            $scope.rowCollectionsplit= row.Splitup;
    }
    
    $scope.excel = function(){
        $http.post("app/mdaaccounting/Excel",$scope.rowCollectionsplit).success(function(response) {
            $('#export').append('<a id="ExcelExport" stype="display:none" href="filePath/Details.xlsx" download="Details.xlsx"></a>');
                $("#ExcelExport").bind('click', function() {
                });
                $('#ExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            
        }).error(function(result) {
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

    $scope.mdaAccounting.companyCode = $stateParams.companyCode;

    $scope.addMonthDisbursement= function(objMdaBean) {
        $state.go('app.finance.transaction.disbursementaccounting.mdaAgentMonth',{agentCode:objMdaBean.supplierCode , year :objMdaBean.year,companyCode :objMdaBean.companyCode });
    };
    
    var closingTcAmount = 0;
    var closingBcAmount = 0;

    var daTotalTcAmount = 0;
    var daTotalBcAmount = 0;
    
    var rdaTotalTcAmount = 0;
    var rdaTotalBcAmount = 0;
    
    var ppTotalTcAmount = 0;
    var ppTotalBcAmount = 0;

    var otherCostTotalTcAmount = 0;
    var otherCostTotalBcAmount = 0;

    var remittancePaidTotalTcAmount = 0;
    var remittancePaidTotalBcAmount = 0;

    var remittanceReciTotalTcAmount = 0;
    var remittanceReciTotalBcAmount = 0;

    var otherCreditTotalTcAmount = 0;
    var otherCreditTotalBcAmount = 0;
    
    var otherdebitsTotalTcAmount = 0;
    var otherdebitsTotalBcAmount = 0;

    var freightModeTotalTcAmount = 0;
    var freightModeTotalBcAmount = 0;
    
    var overduefreightModeTotalTcAmount = 0;
    var overduefreightModeTotalBcAmount = 0;
    
    var setOffTCAmount = 0;
    var setOffBCAmount = 0;
    
    var agencyMonitoringTotalTcAmount = 0;
    var agencyMonitoringTotalBcAmount = 0;

    // $scope.viewDisProvision = function(obj) {
    // console.log(obj);
    // disbursementService.setObject(obj);
    //        
    // $window.open('/#/controlscreen/provisionalAccountsAdd?portCode='+obj.portCode+'&monthOfYear='
    // +obj.monthOfYear
    // +'&supplierCode='+obj.supplierCode+'&supplierName='+obj.supplierName+'&vesselCode='+obj.vesselCode+'&vesselName='+obj.vesselName+'&voyageNo='+obj.voyageNo);
    //        
    // };

    var toMdaProAllo = true;

    $scope.viewDisProvision = function(obj) {

        $window.open('/MARSALINER/#/controlscreen/mdaProAllo?disbursementAcctCode=' + obj.disbursementCode + '&isedit=' + toMdaProAllo + '&monthYear=' + obj.monthOfYear);

        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

    };
    
   

    
    $scope.agent=$stateParams.agentCode;
    $scope.getMonthlyDisbursementListYear = function() {
        debugger
        $http.get('app/mdaaccounting/getSupplierYear?agent=' + $scope.agent + '&companyCode=' + $scope.companyCode).success(function(data) {

            $scope.rowCollection = data.lSupplierYearList;
            $scope.rowCollection.userAgent = data.userAgent;
            $scope.rowCollection.userId = data.userId;
            
            $scope.mdaAccounting.userId = data.userId;
            
            angular.forEach($scope.rowCollection, function(row, index) {
                row.year = row.year;
                row.status1 = 'Pending'
                   // row.status1 = 'Approved'       
              if (row.status == 'P') {

                    row.status1 = 'Pending'

                } else if (row.status == 'A') {

                    row.status1 = 'Approved'
                }

                /*else if (row.status == 'R') {

                    row.status1 = 'Rejected'
                } else if (row.status == 'PA') {

                    row.status1 = 'Partialy Approved'
                } else if (row.status == 'NA') {

                    row.status1 = 'Pending'
                }*/

            });

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.getMonthlyDisbursementListYear();
    
    
   
    
    $scope.getSupplierCurrency = function(agentCode) {
        debugger;
        $http.post('app/purchaseinvoice/getSupplierCur', agentCode).success(function(datas) {
            debugger;
            $scope.supplierCur = datas;
            $scope.currency = $scope.supplierCur[0].currency;
            $scope.exchangeRate = $scope.supplierCur[0].exchangeRate;
            $scope.fromCurrency = $scope.supplierCur[0].fromCurrency;
            $scope.toCurrency = $scope.supplierCur[0].toCurrency;

            $scope.mdaAccounting.exchangeRate = $scope.supplierCur[0].exchangeRate;

        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.mdaAccounting.exchangeRate != undefined && $scope.mdaAccounting.exchangeRate != 0 && $scope.mdaAccounting.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.mdaAccounting.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }

        $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount) + parseFloat(tcAmount)
        $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)

        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    $scope.calculateExchageRateHdr = function(excahgerate) {
        debugger;
        if (excahgerate > 0) {

            if (isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10))) {
                debugger;
                if (isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                    $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
            }

            $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)
            parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

        } else {
            $scope.mdaAccounting.bcAmountOpenBal = parseFloat(0).toFixed(2);
        }

    }

    // $scope.bcToTcHdrAmtCalculation= function(bcamount){
    // debugger;
    //       
    // if(bcamount!=undefined && bcamount!=0 && bcamount!=''){
    // if($scope.mdaAccounting.tcAmountOpenBal!=undefined &&
    // $scope.mdaAccounting.tcAmountOpenBal!=0 &&
    // $scope.mdaAccounting.tcAmountOpenBal!=""){
    // var tcAmt = Number(parseFloat($scope.mdaAccounting.tcAmountOpenBal)
    // /(parseFloat(bcamount)));
    // $scope.mdaAccounting.exchangeRate =
    // parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
    // }
    // else if($scope.mdaAccounting.exchangeRate!=undefined
    // && $scope.mdaAccounting.exchangeRate!=0 &&
    // $scope.mdaAccounting.exchangeRate!=""){
    // var tcAmt = Number((parseFloat(bcamount) *
    // $scope.mdaAccounting.exchangeRate));
    // $scope.mdaAccounting.tcAmountOpenBal =
    // parseFloat($scope.checkIsNaN(tcAmt)).toFixed(2);
    // }else{
    // $scope.mdaAccounting.exchangeRate=1;
    // var bcAmt =Number((parseFloat(bcamount) *
    // $scope.mdaAccounting.exchangeRate));
    // $scope.mdaAccounting.tcAmountOpenBal =
    // parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
    // }
    // }
    //        
    // //$scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount) +
    // parseFloat($scope.mdaAccounting.closingTcAmount)
    // $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) +
    // parseFloat(bcAmount)
    //        
    //        
    // parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
    // parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)
    //       
    //        
    // }

    $scope.getSupplierCurrency($scope.agent);

    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }

    /** LOADING OF DTL TABLES * */
    $scope.loadOtherCostTable = function() {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }
    
    $scope.loadOtherDebitTable = function() {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherdebitslist.push(table);
    }

    // $scope.loadOtherCostTable();

    $scope.loadRemittancePaidTable = function() {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    // $scope.loadRemittancePaidTable();

    $scope.loadRemittanceReceivedTable = function() {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }
    
    
    

    // $scope.loadRemittanceReceivedTable();

    if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
            && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
            && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
            && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){
        
        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                $scope.mdaAccounting.monthOfYear = data.lAgentCollectionList[0].monthOfYear;

                angular.forEach(data.lAgentCollectionList, function(value, key) {

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount;
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount;

                });

                closingTcAmount = closingTcAmount - freightModeTotalTcAmount;
                closingBcAmount = closingBcAmount - freightModeTotalBcAmount;
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);
                
                $scope.calculateTotalClosingTcBcAmount()
                
//                setTimeout(function () {
//                    $scope.loadOverDue();  
//                    
//                }, 5000);
                

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
}
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
    
    if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'
            && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
            && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
        
        $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
            
        console.log(data.lAgencyMonitoringFeeList);
        $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList; 
        
        angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {

            agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount;
            agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount;

        });
        
        closingTcAmount = closingTcAmount + agencyMonitoringTotalTcAmount;
        closingBcAmount = closingBcAmount + agencyMonitoringTotalBcAmount;
        
        $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
        $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
        
        $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
        $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
        
        //$scope.calculateTotalClosingTcBcAmount()
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    // END
    
    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
        
        $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                $scope.mdaAccounting.supplierName = data.lRemittancePaidList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                $scope.mdaAccounting.monthOfYear = data.lRemittancePaidList[0].monthOfYear;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                    rpAmountTc = rpAmountTc + value.remitPaidTCAmount;

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
                
                $scope.calculateTotalClosingTcBcAmount()

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
        
        $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
               // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                var odAmountBc = 0, odAmountTc = 0;
                angular.forEach(data.lOtherdebitslist, function(value, key) {

                    odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                    odAmountTc = odAmountTc + value.otherdebitsTCAmount;
                    
                    closingTcAmount = closingTcAmount + odAmountTc;
                    closingBcAmount = closingBcAmount + odAmountBc;
                    
                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                });

              
                $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
                $scope.calculateTotalClosingTcBcAmount();
                
                

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
            
        $http.get('app/mdaaccounting/getRemittanceReceivedList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittanceReceivedList)) {
                console.log("firts list on edit")
                console.log(data.lRemittanceReceivedList);
                $scope.mdaAccounting.lRemittanceReceivedList = data.lRemittanceReceivedList;
                $scope.mdaAccounting.supplierName = data.lRemittanceReceivedList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                $scope.mdaAccounting.monthOfYear = data.lRemittanceReceivedList[0].monthOfYear;
                

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitReceivedBCAmount;
                    rpAmountTc = rpAmountTc + value.remitReceivedTCAmount;

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
                
                $scope.calculateTotalClosingTcBcAmount()

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
/*    $scope.loadOtherCreditMade = function() {

        $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditlist)) {
                console.log("firts list on edit")
                console.log(data.lOtherCreditList);
                $scope.mdaAccounting.lOtherCreditList = data.lOtherCreditList;

                angular.forEach(data.lOtherCreditList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount + value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });

                $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
                $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal

                $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.loadOtherCreditMade();*/
    
    
    
    // ADDED BY SUGAND FOR OVERDUE FREIGHT COLLECTION MADE
    
    $scope.loadOverDue = function(){
        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
            
            $http.get('app/mdaaccounting/getOverDueFreightCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lOverDueFreightList)) {
                    console.log("firts list on edit")
                    console.log(data.lOverDueFreightList);
                    $scope.mdaAccounting.lOverDueFreightList = data.lOverDueFreightList;
                    $scope.mdaAccounting.supplierName = data.lOverDueFreightList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                    //$scope.mdaAccounting.monthOfYear = data.lOverDueFreightList[0].monthOfYear;
                    
                    
    //////
                    var overduefreightModeTotalTcAmount =0;  var overduefreightModeTotalBcAmount = 0;
                    angular.forEach(data.lOverDueFreightList, function(value, key) {

                        overduefreightModeTotalTcAmount = overduefreightModeTotalTcAmount + value.remitReceivedTCAmount;
                        overduefreightModeTotalBcAmount = overduefreightModeTotalBcAmount + value.remitReceivedBCAmount;

                    });

                    closingTcAmount = closingTcAmount - overduefreightModeTotalTcAmount;
                    closingBcAmount = closingBcAmount - overduefreightModeTotalBcAmount;
                    
                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                    $scope.mdaAccounting.overduefreightModeTotalTcAmount = parseFloat(overduefreightModeTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.overduefreightModeTotalBcAmount = parseFloat(overduefreightModeTotalBcAmount).toFixed(2);
                   
                    $scope.calculateTotalClosingTcBcAmount()
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
            
            
            }
    }
    
    $scope.loadOverDue();
    
    // END
    
    // LOAD SET OFF
    
    $scope.loadSetOff = function(){
        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
            
            $http.get('app/mdaaccounting/getSetOffList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lSetOffList)) {
                    console.log("firts list on edit")
                    console.log(data.lSetOffList);
                    $scope.mdaAccounting.lSetOffList = data.lSetOffList;
                    
                    
    //////
                    
                    angular.forEach(data.lSetOffList, function(value, key) {

                        setOffTCAmount = setOffTCAmount + value.setOffTCAmount;
                        setOffBCAmount = setOffBCAmount + value.setOffBCAmount;

                    });

                    closingTcAmount = closingTcAmount - setOffTCAmount;
                    closingBcAmount = closingBcAmount - setOffBCAmount;
                    
                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                    $scope.mdaAccounting.setOffTCAmount = parseFloat(setOffTCAmount).toFixed(2);
                    $scope.mdaAccounting.setOffBCAmount = parseFloat(setOffBCAmount).toFixed(2);
                   
                    //$scope.calculateTotalClosingTcBcAmount()
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
    }
    
    $scope.loadSetOff();
    
    // END
    
    
        $scope.loadOtherCredit = function() {

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                
            $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditList)) {
                    debugger;
                    console.log("edit");
                    console.log($scope.mdaAccounting);
                    console.log(data.lOtherCreditList);
                    $scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                    
                    angular.forEach($scope.mdaAccounting.lOtherCreditlist, function(value, key) {
                        
                        value.type='OCR'
                            
                            closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                            closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                            otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                            otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                    });
                    
                    $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
                    
                    console.log("Size of other credit=>"+data.lOtherCreditList.length);
                   // $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                    
                   /* for(var i = 0; i<data.lOtherCreditList.length; i++){
                        var table = {};
                        table = {
                            type : 'OCR',
                            otherCreditsDescrption : '',
                            exchangeRate : data.lOtherCreditList[i].exchangeRate,
                            otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                            otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount
                        }
                        $scope.mdaAccounting.lOtherCreditlist.push(table);
                    }*/
                    
                    $scope.calculateTotalClosingTcBcAmount()
                    
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
        }

        $scope.loadOtherCredit();
   
    

    $scope.loadOtherCreditTable = function() {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }

    // $scope.loadOtherCreditTable();

    $scope.addOtherCostRow = function(otherCost) {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    $scope.removeOtherCostRow = function(otherCost) {
        $scope.tableOtherCostrow = [];
        angular.forEach(otherCost, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCostrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCostList = $scope.tableOtherCostrow;

    };

    $scope.addRemittancePaidRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0,
             rpflag :'No'
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    $scope.removeRemittancePaidRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.addRemittanceReceivedRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0,
            rrflag:'No'
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    $scope.removeRemittanceReceivedRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    };
    
    // NEWLY ADDED

    $scope.addOtherCreditsRow = function(otherCredits) {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0,
            daReject : true,
            file : ''



        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }
    $scope.removeOtherCreditsRow = function(otherCredits) {
        $scope.tableOtherCreditsrow = [];
        angular.forEach(otherCredits, function(row, index) {
            var check = row.select;
            var check1 = row.otherCreditsDescrption;
            var daReject = check1.substring(0,3);
            
            if(daReject =='DC0'){
                check = "";
            }
            
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCreditsrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCreditlist = $scope.tableOtherCreditsrow;
        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    };
    
    $scope.addOtherdebitsRow = function(otherdebits) {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0,
            daReject : true,
            file : ''



        }
        $scope.mdaAccounting.lOtherdebitslist.push(table);
    }
    $scope.removeOtherdebitsRow = function(otherdebits) {
        $scope.tableOtherdebitsRow = [];
        angular.forEach(otherdebits, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherdebitsRow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherdebitslist = $scope.tableOtherdebitsRow;
        //$scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
       // $scope.calculateTotalClosingTcBcAmount();

    };
    
    

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    // BC to TC Amt on header
    $scope.otherBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
            if (rowData.otherTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherTCAmount = Math.floor((parseFloat(rowData.otherBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

    }

    // TC to BC Amt on header
    $scope.otherTCCalc = function(rowData) {
        if (rowData.otherTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherBCAmount = parseFloat($scope.checkIsNaN(rowData.otherBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherBCAmount = 0;
        }

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.otherExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherBCAmount = parseFloat(rowData.otherBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherBCAmount = parseFloat(0).toFixed(2);
            }
        }

    }

    // remittance paid
    // BC to TC Amt on header
    $scope.remitPaidBCCalc = function(rowData) {

        // rowData.exchangeRate =
        // (row.remitPaidTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitPaidBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "" && rowData.remitPaidTCAmount != 0) {
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
            if (rowData.remitPaidTCAmount == 0 && rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
     //           rowData.exchangeRate = 1;
                rowData.remitPaidTCAmount = Math.floor((parseFloat(rowData.remitPaidBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
            
            
        } else {
            // do nothing here...
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitPaidTCCalc = function(rowData) {
        if (rowData.remitPaidTCAmount != undefined) {

            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "" && rowData.remitPaidTCAmount!= 0) {
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitPaidBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
              //  rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitPaidBCAmount = parseFloat($scope.checkIsNaN(rowData.remitPaidBCAmount)).toFixed(2);
            }
        
            
            
        } else {
            rowData.remitPaidBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitPaidExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitPaidTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitPaidBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitPaidBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitPaidBCAmount = parseFloat(rowData.remitPaidBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitPaidBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // remittance received
    // BC to TC Amt on header
    $scope.remitRecBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitReceivedTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitReceivedBCAmount > 0) {
            
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "" && rowData.remitReceivedTCAmount != 0) {
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
            if (rowData.remitReceivedTCAmount == 0 && rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
 //               rowData.exchangeRate = 1;
                rowData.remitReceivedTCAmount = Math.floor((parseFloat(rowData.remitReceivedBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
            
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitRecTCCalc = function(rowData) {
        debugger
        if (rowData.remitReceivedTCAmount != undefined) {

            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "" && rowData.remitReceivedTCAmount!= 0) {
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(rowData.remitReceivedBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitReceivedBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitRecExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitReceivedTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitReceivedBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitReceivedBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitReceivedBCAmount = parseFloat(rowData.remitReceivedBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitReceivedBCAmount = parseFloat(0).toFixed(2);
            }
        }
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // other credits
    // BC to TC Amt on header
    $scope.ocBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherCreditsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
            if (rowData.otherCreditsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherCreditsTCAmount = Math.floor((parseFloat(rowData.otherCreditsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.ocTCCalc = function(rowData) {
        if (rowData.otherCreditsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherCreditsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherCreditsBCAmount = 0;
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }
    
    
    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.ocExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherCreditsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherCreditsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherCreditsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherCreditsBCAmount = parseFloat(rowData.otherCreditsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherCreditsBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }
    
    
 // other debits
    // BC to TC Amt on header
    $scope.odBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherdebitsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherdebitsTCAmount / parseFloat(rowData.otherdebitsBCAmount)).toFixed(3);
            }
            if (rowData.otherdebitsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherdebitsTCAmount = Math.floor((parseFloat(rowData.otherdebitsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherdebitsTCAmount / parseFloat(rowData.otherdebitsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.odTCCalc = function(rowData) {
        if (rowData.otherdebitsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherdebitsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherdebitsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherdebitsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherdebitsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherdebitsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherdebitsBCAmount = 0;
        }

        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.odExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherdebitsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherdebitsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsTCAmount, 10)) ? 0 : rowData.otherdebitsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsBCAmount, 10)) ? 0 : rowData.otherdebitsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherdebitsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherdebitsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherdebitsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsTCAmount, 10)) ? 0 : rowData.otherdebitsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherdebitsBCAmount = parseFloat(rowData.otherdebitsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherdebitsBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }


    $scope.getMonthlyDisbursementAgent = function() {
        $scope.mdaAccounting.supplierCode = $scope.agent;
        //$scope.mdaAccounting.supplierName = $scope.agentName;
        //$scope.mdaAccounting.monthOfYear = $scope.monthOfYear;
        $scope.mdaAccounting.companyCode = $scope.companyCode;
        $scope.mdaAccounting.companyName = $scope.companyName;
        $scope.mdaAccounting.month = $scope.month;
        $scope.mdaAccounting.year = $scope.year;

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;
            $scope.mdaAccounting.userAgent = data.userAgent;
            

            if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                debugger;
                console.log(data);
                $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                console.log("second list on edit")
                console.log($scope.rowCollection);
                if (data.lMdaMonthlyList.length > 0) {
                    $scope.mdaAccounting.supplierCode = $scope.agent; // data.lMdaMonthlyList[0].supplierCode;
                    if(data.lMdaMonthlyList[0].supplierName != null && data.lMdaMonthlyList[0].supplierName != ''){
                        $scope.mdaAccounting.supplierName = data.lMdaMonthlyList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                    }
                    if(data.lMdaMonthlyList[0].monthOfYear != null && data.lMdaMonthlyList[0].monthOfYear != ''){
                             $scope.mdaAccounting.monthOfYear = data.lMdaMonthlyList[0].monthOfYear; // data.lMdaMonthlyList[0].monthOfYear;
                         }
                    if(data.lMdaMonthlyList[0].month != null && data.lMdaMonthlyList[0].month != '')    {
                        $scope.mdaAccounting.month = $scope.month;

                         }
                    if(data.lMdaMonthlyList[0].year != null && data.lMdaMonthlyList[0].year != ''){
                        $scope.mdaAccounting.year =  $scope.year;

                         }
                    
                    $scope.mdaAccounting.companyCode = $scope.companyCode;
                    $scope.mdaAccounting.companyName = $scope.companyName;
                }
                $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                
                $scope.remittancesOpenBalbc = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBalbc;
                
                $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                
                $scope.exgGainLossTC = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmountTC;
                
                $scope.jvNo = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].jvNo;
                
                $scope.mdaAccounting.tcAmountOpenBal = $scope.remittancesOpenBal;
                //$scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.mdaAccounting.tcAmountOpenBal / $scope.mdaAccounting.exchangeRate).toFixed(2)
                $scope.mdaAccounting.bcAmountOpenBal = $scope.remittancesOpenBalbc;
                

                if($scope.submitStatus!='Submitted'){
                $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                $scope.mdaAccounting.jvNo = $scope.jvNo;
                }
                
                console.log("Opening Balance BC : "+$scope.mdaAccounting.bcAmountOpenBal);
                console.log("Opening Balance TC : "+$scope.mdaAccounting.tcAmountOpenBal);
                data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                $scope.mdaAccounting.postPonedList = data.postPonedList;
                $scope.mdaAccounting.rejectedDAList = data.rejectedDAList;

                closingTcAmount = 0.0;
                closingBcAmount = 0.0;
                
                // ADDED BY SUGAND 
                
                angular.forEach(data.rejectedDAList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.tcAmount;
                    closingBcAmount = closingBcAmount + value.bcAmount;

                    rdaTotalTcAmount = rdaTotalTcAmount + value.tcAmount;
                    rdaTotalBcAmount = rdaTotalBcAmount + value.bcAmount;
                });
                
                console.log("RDA Total BC : "+rdaTotalTcAmount);
                console.log("RDA Total TC : "+rdaTotalBcAmount);
                
                angular.forEach(data.postPonedList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.tcAmount;
                    closingBcAmount = closingBcAmount + value.bcAmount;

                    ppTotalTcAmount = ppTotalTcAmount + value.tcAmount;
                    ppTotalBcAmount = ppTotalBcAmount + value.bcAmount;
                });
                
                console.log("RDA Total BC : "+ppTotalTcAmount);
                console.log("RDA Total TC : "+ppTotalBcAmount);
                
                // END
                
                angular.forEach(data.lMdaMonthlyList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.tcAmount;
                    closingBcAmount = closingBcAmount + value.bcAmount;

                    daTotalTcAmount = daTotalTcAmount + value.tcAmount;
                    daTotalBcAmount = daTotalBcAmount + value.bcAmount;
                });
                
                console.log("DA Total BC : "+daTotalBcAmount);
                console.log("DA Total TC : "+daTotalTcAmount);
                
                // //
                angular.forEach($scope.mdaAccounting.lRemittancePaidList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.remitPaidTCAmount;
                    closingBcAmount = closingBcAmount + value.remitPaidBCAmount;

                    remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                    remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                });

                console.log("RP Total BC : "+remittancePaidTotalBcAmount);
                console.log("RP Total TC : "+remittancePaidTotalTcAmount);
                
                
                angular.forEach($scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount;
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount;
                    
                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount;
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount;

                });

                console.log("Freigtht Total BC : "+freightModeTotalBcAmount);
                console.log("Freigtht Total TC : "+freightModeTotalTcAmount);
                
                angular.forEach($scope.mdaAccounting.lRemittanceReceivedList, function(value, key) {

                    closingTcAmount = closingTcAmount - value.remitReceivedTCAmount;
                    closingBcAmount = closingBcAmount - value.remitReceivedBCAmount;

                    remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                    remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount

                });
                
                
                

                console.log("RR Total BC : "+remittanceReciTotalBcAmount);
                console.log("RR Total TC : "+remittanceReciTotalTcAmount);
                
                // angular.forEach(data.lOtherCostList,function(value,key){
                //                    
                // closingTcAmount=closingTcAmount+value.otherTCAmount
                // closingBcAmount=closingBcAmount+value.otherBCAmount
                //                   
                // otherCostTotalTcAmount=otherCostTotalTcAmount+value.otherTCAmount
                // otherCostTotalBcAmount=otherCostTotalBcAmount+value.otherBCAmount
                //      
                // });

                angular.forEach(data.lOtherCreditlist, function(value, key) {

                    closingTcAmount = closingTcAmount - value.otherCreditsTCAmount;
                    closingBcAmount = closingBcAmount - value.otherCreditsBCAmount;

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });

                console.log("Other Credit Total BC : "+otherCreditTotalBcAmount);
                console.log("Other Credit Total TC : "+otherCreditTotalTcAmount);
                
                angular.forEach($scope.mdaAccounting.lOtherdebitslist, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherdebitsTCAmount;
                    closingBcAmount = closingBcAmount + value.otherdebitsBCAmount;

                    otherdebitsTotalTcAmount = otherdebitsTotalTcAmount + value.otherdebitsTCAmount
                    otherdebitsTotalBcAmount = otherdebitsTotalBcAmount + value.otherdebitsBCAmount

                });

                console.log("Other debit Total BC : "+otherdebitsTotalBcAmount);
                console.log("Other debit Total TC : "+otherdebitsTotalTcAmount);
                

                angular.forEach($scope.mdaAccounting.lOtherCostList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherTCAmount;
                    closingBcAmount = closingBcAmount + value.otherBCAmount;

                    otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount;
                    otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount;

                });
                
                // ADDED BY SUGAND 
                setOffTCAmount=0; setOffBCAmount=0;
                angular.forEach($scope.mdaAccounting.lSetOffList, function(value, key) {
                    
                    closingTcAmount = closingTcAmount - value.setOffTCAmount;
                    closingBcAmount = closingBcAmount - value.setOffBCAmount;

                    setOffTCAmount = setOffTCAmount + value.setOffTCAmount;
                    setOffBCAmount = setOffBCAmount + value.setOffBCAmount;

                });
                
                // END
                
                // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
                agencyMonitoringTotalTcAmount=0; agencyMonitoringTotalBcAmount=0;
                angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.agencyMonitoringTCAmount;
                    closingBcAmount = closingBcAmount + value.agencyMonitoringBCAmount;
                    
                    agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.agencyMonitoringTCAmount;
                    agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.agencyMonitoringBCAmount;

                });

                console.log("Agency Monitoring Total BC : "+agencyMonitoringTotalBcAmount);
                console.log("Agency Monitoring Total TC : "+agencyMonitoringTotalTcAmount);
                
                // END
                
                
                closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal;
                closingBcAmount = closingBcAmount + parseFloat($scope.mdaAccounting.bcAmountOpenBal);
                
                closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;

                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                //
                $scope.mdaAccounting.daTotalTcAmount = parseFloat(daTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.daTotalBcAmount = parseFloat(daTotalBcAmount).toFixed(2);
                
                $scope.mdaAccounting.rdaTotalTcAmount = parseFloat(rdaTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.rdaTotalBcAmount = parseFloat(rdaTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);

                $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
                
                $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);
                
                $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);
                
                // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
                
                $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
                
                // END
                
                // ADDED BY SUGAND
                $scope.mdaAccounting.setOffTCAmount = parseFloat(setOffTCAmount).toFixed(2);
                $scope.mdaAccounting.setOffBCAmount = parseFloat(setOffBCAmount).toFixed(2);
                
                $scope.mdaAccounting.ppTotalTcAmount = parseFloat(ppTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.ppTotalBcAmount = parseFloat(ppTotalBcAmount).toFixed(2);
                // END


                $scope.calculateTotalClosingTcBcAmount();
				
				// END OF LOADING MDADETAILS
				$scope.btnDisabled = false;
                
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
			$scope.btnDisabled = false;
        });
        }

        // if($scope.companyCode =='C0001'){

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getUnbudgetCostForAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;
            
            if (data.success == true && !utilsService.isUndefinedOrNull(data.unBudgetedCostList)) {

                $scope.mdaAccounting.lOtherCostList = data.unBudgetedCostList;

                angular.forEach(data.unBudgetedCostList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherTCAmount
                    closingBcAmount = closingBcAmount + value.otherBCAmount

                    otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount
                    otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount

                });
                
                console.log("Claim Total BC : "+otherCostTotalBcAmount);
                console.log("Claim Total TC : "+otherCostTotalTcAmount);
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);

            }
            
        })
        }
        // }

    };
 
    
    $scope.getSubmitNilMsa = function() {
        /*$scope.mdaAccounting.supplierCode = $scope.agent;
        $scope.mdaAccounting.supplierName = $scope.agentName;
        $scope.mdaAccounting.monthOfYear = $scope.monthOfYear;
        $scope.mdaAccounting.companyCode = $scope.companyCode;
        $scope.mdaAccounting.companyName = $scope.companyName;
        $scope.mdaAccounting.month = $scope.month;*/
        

       $http.get('app/mdaaccounting/getSubmitNilMsa?agent=' + $scope.agent + '&companyCode=' + $scope.companyCode).success(function(data) {
            debugger;

            if (data.success == true && !utilsService.isUndefinedOrNull(data.nilMSaList)) {
                debugger;    
                console.log(data);
                
                    $scope.mdaAccounting.userAgent = data.userAgent;
                    $scope.rowCollection = $scope.rowCollection.concat(data.nilMSaList);
                    console.log("second list on edit")
                    console.log($scope.rowCollection);
                    if (data.nilMSaList.length > 0) {
                        $scope.mdaAccounting.supplierCode = $scope.agent;
                        $scope.mdaAccounting.supplierName = data.nilMSaList[0].supplierName;
                        $scope.mdaAccounting.monthOfYear = data.nilMSaList[0].monthOfYear;
                        $scope.mdaAccounting.companyName = data.nilMSaList[0].companyName;
                        $scope.mdaAccounting.tcAmountOpenBal = data.nilMSaList[0].closingTcAmount;
                        $scope.mdaAccounting.bcAmountOpenBal = data.nilMSaList[0].closingBcAmount;
                        $scope.mdaAccounting.closingTcAmount = data.nilMSaList[0].closingTcAmount;
                        $scope.mdaAccounting.closingBcAmount = data.nilMSaList[0].closingBcAmount;
                        $scope.mdaAccounting.month = data.nilMSaList[0].month;
                        $scope.mdaAccounting.year = data.nilMSaList[0].year;
                        $scope.mdaAccounting.nilMsa = 'Y';
                    }
                 
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      
    };
    
        $scope.getSubmitNilMsa();
    
   
    /* 
    $scope.loadOtherCredit = function() {

        $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lOtherCreditList);
                //$scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                
                //console.log("Size of other credit=>"+data.lOtherCreditList.length);
              //  $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                
                for(var i = 0; i<data.lOtherCreditList.length; i++){
                    var table = {};
                    table = {
                        type : 'OCR',
                        otherCreditsDescrption : data.lOtherCreditList[i].otherCreditsDescrption,
                        exchangeRate : data.lOtherCreditList[i].exchangeRate,
                        otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                        otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount
                    }
                    $scope.mdaAccounting.lOtherCreditlist.push(table);
                    
                }
                
            //    $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
             //   $scope.calculateTotalClosingTcBcAmount()
                
                angular.forEach(data.lOtherCreditList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount + value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });

                $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
                $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal

                $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
                
                //$scope.ocTCCalc($scope.mdaAccounting.lOtherCreditlist[i]);
/*                angular.forEach(data.lOtherCreditlist, function(value, key) {

                    closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });
                $scope.mdaAccounting.closingTcAmount = closingTcAmount
                $scope.mdaAccounting.closingBcAmount = closingBcAmount
                parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);/////
                
                
                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
*/
   // $scope.loadOtherCredit();

    $scope.calculateTotalAmountForRemitPaid = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitPaidTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitPaidTCAmount;
            }

            if (isNaN(row.remitPaidBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitPaidBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForRemitReci = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitReceivedTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitReceivedTCAmount;
            }

            if (isNaN(row.remitReceivedBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitReceivedBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForOtherdebit = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.otherdebitsTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.otherdebitsTCAmount;
            }

            if (isNaN(row.otherdebitsBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.otherdebitsBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };
    
    $scope.calculateTotalAmountForOtherCredit = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.otherCreditsTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.otherCreditsTCAmount;
            }

            if (isNaN(row.otherCreditsBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.otherCreditsBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    // ////////////
 //   if($scope.chkNilMsa==false){

    $scope.calculateTotalClosingTcBcAmount = function() {

        debugger

        var closingTcAmount = 0;
        var closingBcAmount = 0;
        
        
        
        
        // ADDED BY SUGAND - GFSTKT1611202253
        
        angular.forEach($scope.mdaAccounting.rejectedDAList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount

        });
        
        // END

        angular.forEach($scope.mdaAccounting.lMdaMonthlyList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount

        });
        
        // POSTPONED
        
        angular.forEach($scope.mdaAccounting.postPonedList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount

        });
        
        // END
        
        // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
        
        angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

            if(value.agencyMonitoringTCAmount == "" || value.agencyMonitoringTCAmount == undefined || value.agencyMonitoringTCAmount == null || value.agencyMonitoringTCAmount == NaN){
                value.agencyMonitoringTCAmount = 0;
            }
            
            if(value.agencyMonitoringBCAmount == "" || value.agencyMonitoringBCAmount == undefined || value.agencyMonitoringBCAmount == null || value.agencyMonitoringBCAmount == NaN){
                value.agencyMonitoringBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.agencyMonitoringTCAmount
            closingBcAmount = closingBcAmount + value.agencyMonitoringBCAmount

        });
        
        // END
        
        
        // //
        angular.forEach($scope.mdaAccounting.lRemittancePaidList, function(value, key) {

            if(value.remitPaidTCAmount == "" || value.remitPaidTCAmount == undefined || value.remitPaidTCAmount == null || value.remitPaidTCAmount == NaN){
                value.remitPaidTCAmount = 0;
            }
            
            if(value.remitPaidBCAmount == "" || value.remitPaidBCAmount == undefined || value.remitPaidBCAmount == null || value.remitPaidBCAmount == NaN){
                value.remitPaidBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.remitPaidTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.remitPaidBCAmount)

        });

       

        
        
        angular.forEach($scope.mdaAccounting.lOtherdebitslist, function(value, key) {

            if(value.otherdebitsTCAmount == "" || value.otherdebitsTCAmount == undefined || value.otherdebitsTCAmount == null || value.otherdebitsTCAmount == NaN){
                value.otherdebitsTCAmount = 0;
            }
            
            if(value.otherdebitsBCAmount == "" || value.otherdebitsBCAmount == undefined || value.otherdebitsBCAmount == null || value.otherdebitsBCAmount == NaN){
                value.otherdebitsBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.otherdebitsTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.otherdebitsBCAmount)

        });

        angular.forEach($scope.mdaAccounting.lOtherCostList, function(value, key) {
            
            if(value.otherTCAmount == "" || value.otherTCAmount == undefined || value.otherTCAmount == null || value.otherTCAmount == NaN){
                value.otherTCAmount = 0;
            }
            
            if(value.otherBCAmount == "" || value.otherBCAmount == undefined || value.otherBCAmount == null || value.otherBCAmount == NaN){
                value.otherBCAmount = 0;
            }

            closingTcAmount = closingTcAmount + value.otherTCAmount
            closingBcAmount = closingBcAmount + value.otherBCAmount

        });
        
        
        angular.forEach($scope.mdaAccounting.lRemittanceReceivedList, function(value, key) {

            if(value.remitReceivedTCAmount == "" || value.remitReceivedTCAmount == undefined || value.remitReceivedTCAmount == null || value.remitReceivedTCAmount == NaN){
                value.remitReceivedTCAmount = 0;
            }
            
            if(value.remitReceivedBCAmount == "" || value.remitReceivedBCAmount == undefined || value.remitReceivedBCAmount == null || value.remitReceivedBCAmount == NaN){
                value.remitReceivedBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - parseFloat(value.remitReceivedTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.remitReceivedBCAmount)

        });
        
        angular.forEach($scope.mdaAccounting.lOtherCreditlist, function(value, key) {

            if(value.otherCreditsTCAmount == "" || value.otherCreditsTCAmount == undefined || value.otherCreditsTCAmount == null || value.otherCreditsTCAmount == NaN){
                value.otherCreditsTCAmount = 0;
            }
            
            if(value.otherCreditsBCAmount == "" || value.otherCreditsBCAmount == undefined || value.otherCreditsBCAmount == null || value.otherCreditsBCAmount == NaN){
                value.otherCreditsBCAmount = 0;
            }
                
            closingTcAmount = closingTcAmount - parseFloat(value.otherCreditsTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.otherCreditsBCAmount)

        });

        angular.forEach($scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

            if(value.agentTCCollectionAmount == "" || value.agentTCCollectionAmount == undefined || value.agentTCCollectionAmount == null || value.agentTCCollectionAmount == NaN){
                value.agentTCCollectionAmount = 0;
            }
            
            if(value.agentBCCollectionAmount == "" || value.agentBCCollectionAmount == undefined || value.agentBCCollectionAmount == null || value.agentBCCollectionAmount == NaN){
                value.agentBCCollectionAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
            closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

        });
        
        
// ADDED BY SUGAND 
        
        angular.forEach($scope.mdaAccounting.lOverDueFreightList, function(value, key) {

            if(value.remitReceivedTCAmount == "" || value.remitReceivedTCAmount == undefined || value.remitReceivedTCAmount == null || value.remitReceivedTCAmount == NaN){
                value.remitReceivedTCAmount = 0;
            }
            
            if(value.remitReceivedBCAmount == "" || value.remitReceivedBCAmount == undefined || value.remitReceivedBCAmount == null || value.remitReceivedBCAmount == NaN){
                value.remitReceivedBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - parseFloat(value.remitReceivedTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.remitReceivedBCAmount)

        });
        
        angular.forEach($scope.mdaAccounting.lSetOffList, function(value, key) {

            if(value.setOffTCAmount == "" || value.setOffTCAmount == undefined || value.setOffTCAmount == null || value.setOffTCAmount == NaN){
                value.setOffTCAmount = 0;
            }
            
            if(value.setOffBCAmount == "" || value.setOffBCAmount == undefined || value.setOffBCAmount == null || value.setOffBCAmount == NaN){
                value.setOffBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - value.setOffTCAmount
            closingBcAmount = closingBcAmount - value.setOffBCAmount

        });
        
        // END
        
        $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
        $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal
        
        $scope.mdaAccounting.closingTcAmount = $scope.mdaAccounting.closingTcAmount - $scope.mdaAccounting.exgAmountTC
        $scope.mdaAccounting.closingBcAmount = $scope.mdaAccounting.closingBcAmount - $scope.mdaAccounting.exgAmount

        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }
    
//}
        $scope.getMonthlyDisbursementAgent();   
        
        
        
        
    
      
    
    
    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : $scope.agent
        });
    }
    
    $rootScope.uploadDocument = function(element,
                                        index) {
                                        
                                    console.log(element.files[0]);
                                    $scope.files.push(element.files[0]);
                                    $scope.mdaAccounting.lOtherCreditlist[index].file = element.files[0].name;
                                }
    
    // ADDED BY SUNDAR FOR DEBIT UPLOAD
    
    $rootScope.uploadDocumentForDebit = function(element,index) {
        
        console.log(element.files[0]);
        $scope.files.push(element.files[0]);
        $scope.mdaAccounting.lOtherdebitslist[index].file = element.files[0].name;
        
    }
    
    // END
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING SPLITUP
    $scope.rowCollectionsplit1 = [];
    $scope.showSplitPopupForAgencyMonitoring = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/agencyMonitoringDialog',
            controller : $controller('agencyMonitoringFeeCtrl', {
                    $scope : $scope,
                    row : row,
                }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit1 = row.SplitupNew;
     }
    
    // END

    $scope.saveMda = function() {
		logger.clearNew();
        console.log($scope.mdaAccounting);
        $http.post('app/mdaaccounting/saveMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
            $scope.uploadfiles();
            $scope.uploadfilesfordebit();
                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                    agentCode : $scope.agent
                });
                logger.logSuccess("MDA Save successfully");

                // $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:$scope.agent})

            } else {
                logger.logErrorNew("Unable to save. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    $scope.uploadfiles = function(){
    
var fileExtension;
                                        var frmData = new FormData();

                                        if ($scope.files != undefined
                                                && $scope.files!=null && $scope.files!='' && $scope.files.length>0) {
                                            
                                            
                                            for(var i=0;i<$scope.files.length;i++){
                                            if($scope.files[i]!=undefined){
                                            var imgfile =  $scope.files[i];

                                            fileExtension = imgfile.name;
                                            frmData
                                                    .append(
                                                            "file",
                                                            imgfile);
                                                            }
                                            }
                                        
                                            

                                            
                                            var fName = [];
                                            fName = fileExtension.toLowerCase()
                                                    .split(".");

                                            if (fName[fName.length - 1] == "jpg"
                                                    || fName[fName.length - 1] == "png"
                                                    || fName[fName.length - 1] == "jpeg"
                                                    || fName[fName.length - 1] == "exif"
                                                    || fName[fName.length - 1] == "tiff"
                                                    || fName[fName.length - 1] == "gif"
                                                    || fName[fName.length - 1] == "bmp"
                                                    || fName[fName.length - 1] == "ppm"
                                                    || fName[fName.length - 1] == "pgm"
                                                    || fName[fName.length - 1] == "pbm"
                                                    || fName[fName.length - 1] == "pdf"
                                                    || fName[fName.length - 1] == "xlsx"
                                                    || fName[fName.length - 1] == "Pdf") {

                                            } else {
                                                logger
                                                        .logError("Please Choose a Image or Valid Image");
                                            }


                                            

                                                debugger;
                                                $
                                                        .ajax({
                                                            type : "POST",
                                                            url : "app/mdaaccounting/uploadOtherCreditsFiles",
                                                            data : frmData,
                                                            contentType : false,
                                                            processData : false,
                                                            success : function(
                                                                    result) {
                                                                debugger;
                                                                console
                                                                        .log(result)
                                                                if (result.success) {
                                                                    
                    
                                                                } else {
                                                                    logger
                                                                            .logError("Fail to Upload");
                                                                }
                                                            }
                                                        });

                                        } else {
                                            /*logger
                                                    .logError("Please Upload files");*/
                                        }
    
    }
    
    // ADDED FOR DEBIT UPLOAD
    
    $scope.uploadfilesfordebit = function(){
        logger.clearNew();
        var fileExtension;
        var frmData = new FormData();
        if ($scope.files != undefined && $scope.files!=null && $scope.files!='' && $scope.files.length>0) {
              for(var i=0;i<$scope.files.length;i++){
                  if($scope.files[i]!=undefined){
                       var imgfile =  $scope.files[i];
                          fileExtension = imgfile.name;
                          frmData.append("file",imgfile);
                  }
              }
              var fName = [];
              fName = fileExtension.toLowerCase().split(".");
              if (fName[fName.length - 1] == "jpg" || fName[fName.length - 1] == "png" || fName[fName.length - 1] == "jpeg" || fName[fName.length - 1] == "exif"
                    || fName[fName.length - 1] == "tiff" || fName[fName.length - 1] == "gif" || fName[fName.length - 1] == "bmp" || fName[fName.length - 1] == "ppm"
                    || fName[fName.length - 1] == "pgm" || fName[fName.length - 1] == "pbm" || fName[fName.length - 1] == "pdf" || fName[fName.length - 1] == "Pdf" || fName[fName.length - 1] == "xlsx") {
              } else {
                 logger.logErrorNew("Please Choose a Image or Valid Image");
              }
              debugger;
              $.ajax({type : "POST",
                      url : "app/mdaaccounting/uploadOtherDebitsFiles",
                      data : frmData,
                      contentType : false,
                      processData : false,
                      success : function(result) {
                      debugger;
                      console.log(result);
                       if (result.success) {} 
                       else {
                        logger.logErrorNew("Fail to Upload");
                       }
                     }
                    });
         } else {}
     }
    
    // END
    
    $scope.saveSubmitMda = function(mdaAccounting) {
		logger.clearNew();
        console.log($scope.mdaAccounting);
        
        var flag1 = false;
        var isInvalid = true;
        var isInvalidOtherCredits = true;
                
                // ADDED BY SUGAND TO CHECK ALL DA SUBMISSION CONDITION
                
                if(mdaAccounting.lMdaMonthlyList != null && mdaAccounting.lMdaMonthlyList != undefined && mdaAccounting.lMdaMonthlyList != ""){
                    for(var i = 0; i<mdaAccounting.lMdaMonthlyList.length; i++){
                        if(mdaAccounting.lMdaMonthlyList[i].status=='Draft' || mdaAccounting.lMdaMonthlyList[i].status=='Pending'){
                            flag1 = true;
                            break;
                        }
                   }
                }
                
//                if(mdaAccounting.postPonedList != null && mdaAccounting.postPonedList != undefined && mdaAccounting.postPonedList != ""){
//                    for(var i = 0; i<mdaAccounting.postPonedList.length; i++){
//                        if(mdaAccounting.postPonedList[i].status=='Draft' || mdaAccounting.postPonedList[i].status=='Pending'){
//                            flag1 = true;
//                            break;
//                        }
//                   }
//                }
                
                // ADDED BY SUGAND TO CHECK ALL REJECTED DA SUBMISSION CONDITION
                
                if(mdaAccounting.rejectedDAList != null && mdaAccounting.rejectedDAList != undefined && mdaAccounting.rejectedDAList != ""){
                    for(var i = 0; i<mdaAccounting.rejectedDAList.length; i++){
                        if(mdaAccounting.rejectedDAList[i].status=='Draft' || mdaAccounting.rejectedDAList[i].status=='Pending'){
                            flag1 = true;
                            break;
                        }
                   }
                }
                
                for(var j=0 ; j<$scope.mdaAccounting.lOtherdebitslist.length ; j++){
                    if($scope.mdaAccounting.lOtherdebitslist[j].file!=null && $scope.mdaAccounting.lOtherdebitslist[j].file!="" && $scope.mdaAccounting.lOtherdebitslist[j].file!=undefined){
                        isInvalid = false;
                    }else{
                        isInvalid = true;
                        break;
                    }
                }
                
                if($scope.mdaAccounting.lOtherdebitslist.length==0){
                    isInvalid = false;
                }
                
             // ADDED BY SUGAND
                for(var j=0 ; j<$scope.mdaAccounting.lOtherCreditlist.length ; j++){
                    if($scope.mdaAccounting.lOtherCreditlist[j].file!=null && $scope.mdaAccounting.lOtherCreditlist[j].file!="" && $scope.mdaAccounting.lOtherCreditlist[j].file!=undefined){
                        isInvalidOtherCredits = false;
                    }else{
                        isInvalidOtherCredits = true;
                        break;
                    }
                }
                
                
                
                if($scope.mdaAccounting.lOtherCreditlist.length==0){
                    isInvalidOtherCredits = false;
                }
                
                
                // END
                
        if(!isInvalidOtherCredits){        
        if(!isInvalid){
            if(flag1 == false){
                $http.post('app/mdaaccounting/getApproveMda', $scope.mdaAccounting).success(function(result) {
                    if (result.success) {
                        $http.post('app/mdaaccounting/saveSubmitMda', $scope.mdaAccounting).success(function(result) {
                            if (result.success) {
                                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                                    agentCode : $scope.agent
                                });
                                logger.logSuccess("MDA Submitted successfully");

                                // $state.go('app.finance.controlscreen.provisionalAllocationMontly',{agent:$scope.agent})

                            } else {
                                logger.logErrorNew("Unable to save. Please try again");
                            }
                        }).error(function(data) {
                            logger.logErrorNew("Error Please Try Again");
                        });
                    } else {
                        logger.logErrorNew("Previous month MSA is not Approved.");
                    }
                }).error(function(data) {
                    logger.logErrorNew("Error Please Try Again");
                }); 
            }else{
                logger.logErrorNew("Entries pending for Approval...");
            }
        }else{
            logger.logErrorNew("Attachment is mandatory for Other Debits");
        }
        }else{
            logger.logErrorNew("Attachment is mandatory for Other Credits");
        }
    }
    
    // ADDED BY SUGAND
    
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    // END
    
    //ADDED BY GOKUL AGENCY MONITORING FEE SUBMIT 
    
    $scope.openDatePopupAMF = function(mdaAccounting){
        $scope.poplist=mdaAccounting; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'agencymonitoringsubmitpopup',
                controller : $controller('agencyMonitoringSubmitCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
    
    //END

});

app.controller('agencyMonitoringSubmitCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
		logger.clearNew();
        $scope.mdaAccounting.amfSubmitDate=$('#approvedDt').val();
        if( $scope.mdaAccounting.amfSubmitDate=='' ||  $scope.mdaAccounting.amfSubmitDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        }
        else{
            var res=$scope.mdaAccounting.amfSubmitDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.mdaAccounting.amfSubmitDate+ '&company=' +$scope.poplist.companyCode).success(function(datas) {
                  if(datas){
                       logger.logErrorNew("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  }else{
                                $scope.poplists = $scope.poplist,
                                $scope.poplists.amfSubmitDate = $scope.mdaAccounting.amfSubmitDate
                         
                        $scope.saveSubmitMda($scope.poplists);
                        ngDialog.close();
                 }
           });
            
        }
    }
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
    
});

app.controller('mdaCtrlView', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams, $timeout) 
        {
    $scope.toggleBlock = function(blockId) {
        $('#' + blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    debugger;
    $scope.agent = $stateParams.agentCode;
    $rootScope.agent =$stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;
    $scope.status = $stateParams.status;
    
    
    $scope.selectedindex = '';
    $scope.selectedTcAmount = 0;
    $scope.selectedBcAmount = 0;
    
    $scope.remittancesOpenBal = 0;
    
    
    
    $scope.voyageList = [];

    $scope.rowCollection = [];

    $scope.rowCollectionsplit=[];

    $scope.mdaAccounting = {
        supplierCode : '',
        supplierName : '',
        month : 0,
        year : 0,
        monthOfYear : '',
        companyCode : '',
        companyName : '',
        lMdaMonthlyList : [],
        lOtherCostList : [],
        lRemittancePaidList : [],
        lRemittanceReceivedList : [],
        lAgentsCollectionMade : [],
        lAgencyMonitoringFeeList : [],
        lOtherCreditlist : [],
        lOtherdebitslist : [],
        exchangeRate : '',
        tcAmountOpenBal : '',
        bcAmountOpenBal : '',
        submitstatus:'',
        status:'',
        InvoiceNo:'',
        purInvoiceNo:'',
        exgAmountTC:'',
        exgRate : 0,
        vendorCurrencyCode : '',
        otherCreditDetail : []
        

    }
    
    $scope.mdaAccountingEntirePostpone = {
            voyageNo : '',
            portCode : '',
            companyCode : '',
            supplierCode : '',
            month : 0,
            year : 0
        }
    
 // ADDED BY SUGAND
    
    
    $scope.postponePopUp = function(obj) {
        
        $scope.mdaAccountingEntirePostpone.voyageNo = '';
        $scope.mdaAccountingEntirePostpone.portCode = '';
        $scope.mdaAccountingEntirePostpone.companyCode = '';
        $scope.mdaAccountingEntirePostpone.month = 0;
        $scope.mdaAccountingEntirePostpone.year = 0;
        $scope.mdaAccountingEntirePostpone.supplierCode = ''
        
        ngDialog.close();
      ngDialog.open({
          template : 'postPonePopup',
          scope : $scope
      });
      
     
      
      $scope.mdaAccountingEntirePostpone.voyageNo = obj.voyageNo;
      $scope.mdaAccountingEntirePostpone.portCode = obj.portCode;
      $scope.mdaAccountingEntirePostpone.month = $stateParams.month;
      $scope.mdaAccountingEntirePostpone.year = $stateParams.year;
      $scope.mdaAccountingEntirePostpone.companyCode = $stateParams.companyCode;
      $scope.mdaAccountingEntirePostpone.supplierCode = $scope.agent;
        
    }
    
    $scope.confirmEntirePostpone = function(){
       logger.clearNew();
        $http.post('app/mdaaccounting/entirePostpone', $scope.mdaAccountingEntirePostpone).success(function(result) {
            if (result.success) {
                ngDialog.close();
                logger.logSuccess("DA postponed to next month successfully");
                location.reload();
            } else {
                logger.logErrorNew("Unable to Postpone. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    // END
    
    // START
//    if ($stateParams.agentCode == undefined || $stateParams.agentCode == null || $stateParams.agentCode == "") {
//
//        $stateParams.agentCode = $location.search().agentCode;
//        $rootScope.agent = $location.search().agentCode;
//    }
//    
//    if ($stateParams.month == undefined || $stateParams.month == null || $stateParams.month == "") {
//
//        $stateParams.month = $location.search().month;
//        $scope.month = $stateParams.month;
//
//    }
//    
//    if ($stateParams.year == undefined || $stateParams.year == null || $stateParams.year == "") {
//
//        $stateParams.year = $location.search().year;
//        $scope.year = $stateParams.year;
//
//    }
//    
//    if ($stateParams.companyCode == undefined || $stateParams.companyCode == null || $stateParams.companyCode == "") {
//
//        $stateParams.companyCode = $location.search().companyCode;
//        $scope.companyCode = $stateParams.companyCode;
//
//    }
//    
//    if ($stateParams.companyName == undefined || $stateParams.companyName == null || $stateParams.companyName == "") {
//
//        $stateParams.companyName = $location.search().companyName;
//        $scope.companyName = $stateParams.companyName;
//    }
//    
//    if ($stateParams.status == undefined || $stateParams.status == null || $stateParams.status == "") {
//
//        $stateParams.status = $location.search().status;
//        $scope.status = $stateParams.status;
//    }
//    
//    if ($stateParams.approveClaimId == undefined || $stateParams.approveClaimId == null || $stateParams.approveClaimId == "") {
//
//        $stateParams.approveClaimId = $location.search().approveClaimId
//    }
    
    // END
    
    // ADDED BY SUGAND
    
    $scope.printDA = function(disbursementCode){
        var url = '#/transaction/accountpayables/disbursementaccountingt/view/'+disbursementCode+'/true/view';
       // var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        //wnd.print();
        window.open(url, 'Simatech', 'height=1000,width=900,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }
    
    $scope.editDA = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submit', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : $stateParams.status,
            type : 'D',
            isedit : false
        });

        

    };
    
    $scope.editDAPostponed = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submitPostponed', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : 'add',
            type : 'P',
            isedit : false
        });

    };
    
    
    $scope.editDAwithCode = function(obj) {
		logger.clearNew();
        if (obj.submit == 'Submitted') {

            logger.logErrorNew("Can't be Edited. Already submitted");
        } else {

            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.subedit', {
                disbursementAcctCode : obj.disbursementCode,
                type : 'D',
                isedit : true,
                mdaedit : false
            });
        }

    };
    
    
    // END 
    
 // ADDED BY SUGAND - AGENCY MONITORING FEE EXPORT EXCEL
    
    $scope.exportAgencyMonitoring = function(row) {
        
        if(row.SplitupNew.length>0){
            row.SplitupNew[0].supplierName = $scope.mdaAccounting.supplierName;
            row.SplitupNew[0].monthOfYear = $scope.mdaAccounting.monthOfYear;
            row.SplitupNew[0].companyCode = $stateParams.companyCode;
        }
        
        $http.post("app/mdaexport/exportAMF",row.SplitupNew).success(function(response) {
            if (response.success) {
                debugger;
                $("#AMFExport").bind('click', function() {
                });
                $('#AMFExport').simulateClick('click');
                logger.logSuccess("Agency Monitoring Fee Exported successfully!");
            } else {
                logger.logSuccess("Failed to export AMF");
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    // END
    
    
    
    $scope.voyageamountrows = [];
    
    $scope.loadtables = function(){
        var voyageamount = {};
        voyageamount = {
                otherCreditsTCAmount : '',
                otherCreditsBCAmount : '',
                select : '',
                voyageNo : ''
                
        };
        
        $scope.voyageamountrows.push(voyageamount);
    };
    
    $scope.loadtables();
    
    $scope.addRow = function(voyageamountrows){
        var voyageamount = {};
        voyageamount = {
                otherCreditsTCAmount : '',
                otherCreditsBCAmount : '',
                select : '',
                voyageNo : ''
                
        };
        
        voyageamountrows.push(voyageamount);
    };
    
    $scope.removeRow = function(voyageamountrows) {
        $scope.tablerow = [];
        angular.forEach(voyageamountrows, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.voyageamountrows = $scope.tablerow;

    };
        
    $scope.viewGeneralInvoice = function(invoiceNo) {       
        $location.path('/invoice/generalinvoice/view/' + invoiceNo);
 }
    
    $scope.rejectOD = function(){
        ngDialog.close();
        $http.get('app/mdaaccounting/rejectOD?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode + '&invoiceNo=' +$scope.approveODId).success(function(data) {
            logger.logSuccess("Other debits rejected successfully!");
            $state.go($state.current, {}, {reload: true});
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
});
        
    }
    
    $scope.print =function(text){
        var invoiceNo =text;
      var url =  'app/disbursementinvoice/print?invoiceNo=' + invoiceNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
      wnd.print();   
      
    };
    $scope.creditNote =function(text){
        var creditCode =text;
      var url =  'app/purchaseCreditNote/print?creditCode=' + creditCode;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
      wnd.print();   
      
    };
    $scope.view1 =function(text){
        var disbursementNo= text;
        $window.open("/MARSALINER/#/controlscreen/voyageProvisonalAllocationView/" + disbursementNo);
      /*var wnd=  $location.path(window.open("/MARSALINER/#/controlscreen/voyageProvisonalAllocationView/" + disbursementNo));
        wnd.view1();*/
        //$http.get('app/disbursementinvoice/getViewData?disbursementNo=' + disbursementNo).success(function(data) {
   
    };
    $scope.view2 =function(piNo){
        var purchaseInvoiceNo= piNo;
        var invoiceNo='';
        $http.get('app/mdaaccounting/getMDADetails?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
          
            angular.forEach(data.lOtherCostList, function(value, key) {
        if(purchaseInvoiceNo==value.piNo){
             invoiceNo= value.piNo;
             
            }
           });
         
            if(invoiceNo!=''){
                $window.open("/MARSALINER/#/invoice/purchaseinvoice/purchaseinvoicePendingView/"
                        + purchaseInvoiceNo);
            }
            else{
                location.reload();
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        

    };

    $scope.print1 =function(piNo){
        var purInvNo =piNo;
      var url =  'app/purchaseinvoice/print?purInvNo=' + purInvNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
      wnd.print();   
      
    };
    
    $scope.printCreditNote = function(creditCode) {
        var url = 'app/purchaseCreditNote/print?creditCode=' + creditCode;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
   
     }
    
    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
        $scope.subAccountCodeList = datas;
        }).error(function(datas) {
    });  
    
    // ADDED BY SUGAND 
    $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
        $scope.currencyList = datas;
        }).error(function(datas) {
    });
    
    // END
    
    //watch
    $scope.view=false;
    $scope.$watch('mdaAccounting.description', function(newValue, oldValue) {
        debugger
        $scope.mdaAccounting.vendorCurrencyCode = '';
        $scope.mdaAccounting.subaccountHeadCode = '';
        $scope.mdaAccounting.exgRate = 0;
        if(newValue!=undefined){
            if(newValue == "20010001" || newValue == '10070002' || newValue == '10120001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008'){
                $scope.view=true;
                }
            else {
                $scope.view=false;
                $scope.mdaAccounting.vendorCurrencyCode = '';
                $scope.mdaAccounting.exgRate = 0;
            }
        }
        
    });
   
    
    // ADDED BY SUGAND
    
    $scope.currencyEnabled = false;
    $scope.$watch('mdaAccounting.subaccountHeadCode', function(newValue, oldValue) {
        $scope.mdaAccounting.vendorCurrencyCode = '';
        $scope.mdaAccounting.exgRate = 0;
        $scope.fromCurrency = 0;
        $scope.toCurrency = 0;
        if (newValue != '' && newValue != undefined) {
            if($scope.mdaAccounting.companyCode == 'C0028' && (newValue == 'VGFS0002' || newValue == 'VGLO0005')){
                $scope.currencyEnabled = true;
                if($scope.mdaAccounting.description == '20010001' || 
                        $scope.mdaAccounting.description=='10120001' ||
                        $scope.mdaAccounting.description=='20010002' ||
                        $scope.mdaAccounting.description=='10040004'){
                    $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                        if(data.success){
                            $scope.mdaAccounting.vendorCurrencyCode=data.currencyCode;
                            
                        }else{
                            $scope.mdaAccounting.vendorCurrencyCode = '';
                            $scope.mdaAccounting.exgRate = 0;
                            $scope.fromCurrency = 0;
                            $scope.toCurrency = 0;
                        }
                    }).error(function(data) {
                        $scope.mdaAccounting.vendorCurrencyCode = '';
                        $scope.mdaAccounting.exgRate = 0;
                        $scope.fromCurrency = 0;
                        $scope.toCurrency = 0;
                    });
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                }
            }else{
                $scope.currencyEnabled = false;
                if($scope.mdaAccounting.description == '20010001' || 
                        $scope.mdaAccounting.description=='10120001' ||
                        $scope.mdaAccounting.description=='20010002' ||
                        $scope.mdaAccounting.description=='10040004'){
                    $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                        if(data.success){
                            $scope.mdaAccounting.vendorCurrencyCode=data.currencyCode;
                            
                        }else{
                            $scope.mdaAccounting.vendorCurrencyCode = '';
                            $scope.mdaAccounting.exgRate = 0;
                            $scope.fromCurrency = 0;
                            $scope.toCurrency = 0;
                        }
                    }).error(function(data) {
                        $scope.mdaAccounting.vendorCurrencyCode = '';
                        $scope.mdaAccounting.exgRate = 0;
                        $scope.fromCurrency = 0;
                        $scope.toCurrency = 0;
                    });
                }else{
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isCurrencyBlocked=false;
                }
            }
        }else{
            
        }
    }); 
    
    
    $scope.$watch('mdaAccounting.vendorCurrencyCode', function(newValue, oldValue) {
        $scope.mdaAccounting.exgRate = 0;
        $scope.fromCurrency = 0;
        $scope.toCurrency = 0;
        if (newValue != '' && newValue != undefined) {
            debugger;
            // get exchange rate for currency
            /* $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode='+newValue).success(function(data) */
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+newValue).success(function(data){
                debugger;
                if(data.success){
                    
                    $scope.mdaAccounting.exgRate = data.exchangeRate;
                    $scope.fromCurrency=data.fromCurrency;
                    $scope.toCurrency=data.toCurrency;
                    
                }else{
                    $scope.mdaAccounting.exgRate = 0;
                    $scope.fromCurrency = 0;
                    $scope.toCurrency = 0;
                }                
            }).error(function(data) {
                $scope.mdaAccounting.exgRate = 0;
                $scope.fromCurrency = 0;
                $scope.toCurrency = 0;
            });
        }
    });
    
    
    
    $scope.amountCalculationexchange= function(exchagerate){
		logger.clearNew();
        if(exchagerate>0){
            if(parseFloat(exchagerate) < $scope.fromCurrency || parseFloat(exchagerate) > $scope.toCurrency){
                if(!$scope.edit){
                logger.logErrorNew(" Please Enter Exchange Rate Between "+$scope.fromCurrency+" and "+
                        $scope.toCurrency);      
                $scope.mdaAccounting.exgRate=0; 
                }
            }
        }else{
           
        }
    }
    
    
    // END
    
    
    $scope.mdaAccounting.submitstatus = $stateParams.submitStatus;
    $scope.submitStatus = $stateParams.submitStatus;
    $scope.companyCode = $stateParams.companyCode;
    
    $scope.rowCollectionsplit=[];
    $scope.showSplitPopup = function(row) {
        
               ngDialog.open({
                   scope : $scope,
                   template : 'views/finance/controlscreen/mdaaccounting/splitagentDialog',
               /*    controller : $controller('mdaCtrlView', {
                       $scope : $scope,
                   }),*/
                   className : 'ngdialog-theme-plain',
                   showClose : true,
                   closeByDocument : false,
                   closeByEscape : true,
               });
               
               
              
              $scope.rowCollectionsplit= row.Splitup;
              
              
             
       }
    
    
    
          $scope.excel = function(){
        $http.post("app/mdaaccounting/Excel",$scope.rowCollectionsplit).success(function(response) {
            $('#export').append('<a id="ExcelExport" stype="display:none" href="filePath/Details.xlsx" download="Details.xlsx"></a>');
                $("#ExcelExport").bind('click', function() {
                });
                $('#ExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            
        }).error(function(result) {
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

   
    
    $scope.loadAgentCollectionMade = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                 angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                   /* closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount*/

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    }
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
    
    $scope.loadAgencyMonitoringFees = function() {
    
       if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'
            && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
            && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
        
          $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
            
          console.log(data.lAgencyMonitoringFeeList);
          $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList; 
        
          angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

            agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount;
            agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount;

          });
        
          $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
          $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
            
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
       }
    }

   // END

   $scope.loadOtherDebitsNew = function() {
    
    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
        
        $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
               // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                var odAmountBc = 0, odAmountTc = 0;
                angular.forEach(data.lOtherdebitslist, function(value, key) {

                    odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                    odAmountTc = odAmountTc + value.otherdebitsTCAmount;

                });

                closingTcAmount = closingTcAmount + odAmountTc;
                closingBcAmount = closingBcAmount + odAmountBc;
                
                $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
               
                
                

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
   }
   
    
    $scope.loadAgentCollectionMadeNew = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){
        
        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                  angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });
                  
                  $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                  $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }
    }
    
    $scope.loadRemittancePaidNew = function() {

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                $scope.templist= data.lRemittancePaidList;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                    rpAmountTc = rpAmountTc + value.remitPaidTCAmount;
                    
                   

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
                /*$scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);*/

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }
    
// ADDED BY SUGAND - GFSTKT3009202235
    $scope.viewClaim = function(agentCorrectionId) {
        var url = $state.href('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
        window.open(url,'_blank');
       };
    
    
    
    
    $scope.loadOtherCredit = function() {

        if ($scope.agent!=null && $scope.agent!='' && $scope.agent!=undefined
                && $scope.month!=null && $scope.month!='' && $scope.month!=undefined
                && $scope.year!=null && $scope.year!='' && $scope.year!=undefined
                && $scope.companyCode!=null && $scope.companyCode!='' && $scope.companyCode!=undefined){
            
        $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
         
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lOtherCreditList);
              //  $scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                
                console.log("Size of other credit=>"+data.lOtherCreditList.length);
               // $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                
               /* for(var i = 0; i<data.lOtherCreditList.length; i++){
                    var table = {};
                    table = {
                        type : 'OCR',
                        otherCreditsDescrption : '',
                        exchangeRate : data.lOtherCreditList[i].exchangeRate,
                        otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                        otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount,
                        file : data.lOtherCreditList[i].file
                    }
                    $scope.mdaAccounting.lOtherCreditlist.push(table);
                }*/
                
                
                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }

    $scope.loadOtherCredit();
    
    
    var closingTcAmount = 0;
    var closingBcAmount = 0;

    var daTotalTcAmount = 0;
    var daTotalBcAmount = 0;
    
    var rdaTotalTcAmount = 0;
    var rdaTotalBcAmount = 0;
    
    var ppTotalTcAmount = 0;
    var ppTotalBcAmount = 0;

    var otherCostTotalTcAmount = 0;
    var otherCostTotalBcAmount = 0;

    var remittancePaidTotalTcAmount = 0;
    var remittancePaidTotalBcAmount = 0;

    var remittanceReciTotalTcAmount = 0;
    var remittanceReciTotalBcAmount = 0;

    var otherCreditTotalTcAmount = 0;
    var otherCreditTotalBcAmount = 0;
    
    var otherdebitsTotalTcAmount = 0;
    var otherdebitsTotalBcAmount = 0;
    

    var freightModeTotalTcAmount = 0;
    var freightModeTotalBcAmount = 0;
    
    var overduefreightModeTotalTcAmount = 0;
    var overduefreightModeTotalBcAmount = 0;
    
    var setOffTCAmount = 0;
    var setOffBCAmount = 0;
    
    var agencyMonitoringTotalTcAmount = 0;
    var agencyMonitoringTotalBcAmount = 0;
    
    var toMdaProAllo = true;

    $scope.viewDisProvision = function(obj) {

        $window.open('/MARSALINER/#/controlscreen/mdaProAllo?disbursementAcctCode=' 
                + obj.disbursementCode + '&isedit=' + toMdaProAllo + '&monthYear=' + obj.monthOfYear);

        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

    };
    $scope.saveCLosingBalance = function(closingtc,closingbc) {
        if(closingtc!= undefined && closingbc != undefined )
            {
            if(closingtc!= "NaN" && closingbc != "NaN" )
            {
        $http.post('app/mdaaccounting/updateClosingBalance', $scope.mdaAccounting).success(function(result) {
           if(result.success == true)
               {
               console.log($scope.mdaAccounting);
               }
            
        });

            }
            }
    }
    $scope.getMDADetails = function() {
        debugger

        $http.get('app/mdaaccounting/getMDADetails?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            $scope.mdaAccounting = data;
            console.log("view");
            
            console.log($scope.mdaAccounting)
            $scope.mdaAccounting.userAgent = data.userAgent;
            $scope.userCode=data.userID;
            $scope.exchangeRate = data.exchangeRate;
            var originalClosingBc =0 ,originalClosingTc =0;
            originalClosingBc = $scope.mdaAccounting.closingBcAmount;
            originalClosingTc = $scope.mdaAccounting.closingTcAmount
            
            

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
            $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                    debugger;
                    $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                    console.log("view data 2")
                    console.log($scope.rowCollection)
                    if (data.lMdaMonthlyList.length > 0) {
                        $scope.mdaAccounting.month =  $scope.month;
                        $scope.mdaAccounting.year = $scope.year;
                    }
                    $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                    $scope.remittancesOpenBalbc =data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBalbc;
            //        $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                    
             //       $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;

                    data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                    data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                    $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                    $scope.mdaAccounting.postPonedList = data.postPonedList;
                   // $scope.mdaAccounting.rejectedDAList = data.rejectedDAList;
                   
                    // $scope.mdaAccounting.lOtherCostList =data.lOtherCostList;

                    angular.forEach(data.lMdaMonthlyList, function(value, key) {

                        closingTcAmount = closingTcAmount + value.tcAmount
                        closingBcAmount = closingBcAmount + value.bcAmount

                        daTotalTcAmount = daTotalTcAmount + value.tcAmount
                        daTotalBcAmount = daTotalBcAmount + value.bcAmount

                    });
                    if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==5){
                        closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                        $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                        } else if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==6 && $scope.mdaAccounting.supplierCode == 'VMBK0002'){
                            closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                            /*$scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                            $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)*/
                            }    else{
                        
                            closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                            /*$scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                            $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)*/
                        }
                    
                    
                    if($scope.submitStatus == 'Submitted'){
                        $scope.mdaAccounting.closingTcAmount = originalClosingTc;
                        $scope.mdaAccounting.closingBcAmount = originalClosingBc;
                    }else{
                        
                        closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                        closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                        
                        $scope.mdaAccounting.closingTcAmount = originalClosingTc;
                        $scope.mdaAccounting.closingBcAmount = originalClosingBc;
                        /*$scope.mdaAccounting.closingBcAmount = closingBcAmount;
                        $scope.mdaAccounting.closingTcAmount = closingTcAmount;*/
                    }
                   

                    $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                    $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    //
                    $scope.mdaAccounting.daTotalTcAmount = parseFloat(daTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.daTotalBcAmount = parseFloat(daTotalBcAmount).toFixed(2);

                }
            //    $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);
                
                   
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }

            // //
            
            
            // ADDED BY SUGAND FOR POSTPONED LIST
            
            
//            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
//                
//                $http.get('app/mdaaccounting/getPostponedList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
//                    debugger;
//                    
//                    if (data.success == true && !utilsService.isUndefinedOrNull(data.postPonedList)) {
//                        
//                        $scope.mdaAccounting.postPonedList = data.postPonedList;
//                        
//                       
//                       
//                        angular.forEach(data.postPonedList, function(value, key) {
//
//                            closingTcAmount = closingTcAmount + value.tcAmount
//                            closingBcAmount = closingBcAmount + value.bcAmount
//
//                            ppTotalTcAmount = ppTotalTcAmount + value.tcAmount
//                            ppTotalBcAmount = ppTotalBcAmount + value.bcAmount
//
//                        });
//                        if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==5){
//                            closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
//                            closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
//
//                            $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
//                            $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
//                            } else if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==6 && $scope.mdaAccounting.supplierCode == 'VMBK0002'){
//                                closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
//                                closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
//
//                                
//                                }    else{
//                            
//                                closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
//                                closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)
//
//                               
//                            }
//                        
//                        
//                        if($scope.submitStatus == 'Submitted'){
//                            $scope.mdaAccounting.closingTcAmount = originalClosingTc;
//                            $scope.mdaAccounting.closingBcAmount = originalClosingBc;
//                        }else{
//                            
//                            closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
//                            closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
//                            
//                            $scope.mdaAccounting.closingTcAmount = originalClosingTc;
//                            $scope.mdaAccounting.closingBcAmount = originalClosingBc;
//                           
//                        }
//                       
//
//                        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
//                        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)
//
//                        //
//                        $scope.mdaAccounting.ppTotalTcAmount = parseFloat(ppTotalTcAmount).toFixed(2);
//                        $scope.mdaAccounting.ppTotalBcAmount = parseFloat(ppTotalBcAmount).toFixed(2);
//
//                    }
//                
//                    
//                       
//                }).error(function(data) {
//                    logger.logError("Error Please Try Again");
//                });
//                }
            
            
            // ADDED BY SUGAND - GFSTKT1611202253
            
            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
                $http.get('app/mdaaccounting/getRejectedDAList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    debugger;
                    
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.rejectedDAList)) {
                        debugger;
                        $scope.rowCollection = $scope.rowCollection.concat(data.rejectedDAList);
                        console.log("view data 2")
                        console.log($scope.rowCollection)
                        if (data.rejectedDAList.length > 0) {
                            $scope.mdaAccounting.month =  $scope.month;
                            $scope.mdaAccounting.year = $scope.year;
                        }
                        $scope.remittancesOpenBal = data.rejectedDAList[data.rejectedDAList.length - 1].remittancesOpenBal;
                        $scope.remittancesOpenBalbc =data.rejectedDAList[data.rejectedDAList.length - 1].remittancesOpenBalbc;
                        

                        //data.rejectedDAList[data.rejectedDAList.length - 1] = "";
                        //data.rejectedDAList.splice(data.rejectedDAList.length - 1, 1);
                        $scope.mdaAccounting.rejectedDAList = data.rejectedDAList;
                       
                       

                        angular.forEach(data.rejectedDAList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            rdaTotalTcAmount = rdaTotalTcAmount + value.tcAmount
                            rdaTotalBcAmount = rdaTotalBcAmount + value.bcAmount

                        });
                        if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==5){
                            closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                            $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                            $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                            } else if($scope.mdaAccounting.year == 2018 && $scope.mdaAccounting.month ==6 && $scope.mdaAccounting.supplierCode == 'VMBK0002'){
                                closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                                closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                               
                                }    else{
                            
                                closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                                closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                               
                            }
                        
                        
                        if($scope.submitStatus == 'Submitted'){
                            $scope.mdaAccounting.closingTcAmount = originalClosingTc;
                            $scope.mdaAccounting.closingBcAmount = originalClosingBc;
                        }else{
                            
                            //closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                            //closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                            
                            $scope.mdaAccounting.closingTcAmount = originalClosingTc;
                            $scope.mdaAccounting.closingBcAmount = originalClosingBc;
                            /*$scope.mdaAccounting.closingBcAmount = closingBcAmount;
                            $scope.mdaAccounting.closingTcAmount = closingTcAmount;*/
                        }
                       

                        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                        //
                        $scope.mdaAccounting.rdaTotalTcAmount = parseFloat(rdaTotalTcAmount).toFixed(2);
                        $scope.mdaAccounting.rdaTotalBcAmount = parseFloat(rdaTotalBcAmount).toFixed(2);

                    }
                //    $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);
                    
                       
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                }
            
            
            // END
            
            
            
            if($stateParams.approveClaimId!=null && $stateParams.approveClaimId!=undefined && $stateParams.approveClaimId!=""){



                $scope.approveClaimId = $stateParams.approveClaimId;
                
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
                
            
            }
            
            
            
            if($stateParams.weekNo!=null && $stateParams.weekNo!=undefined && $stateParams.weekNo!=""){



                $scope.weekNo = $stateParams.weekNo;
              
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
                
            
            }
            
            if($stateParams.weekNoForOtherCredits!=null && $stateParams.weekNoForOtherCredits!=undefined && $stateParams.weekNoForOtherCredits!=""){
                
                $scope.weekNo = $stateParams.weekNoForOtherCredits;
                
                $scope.selectedindex = '';
                $scope.loadtables();
                $scope.selectedTcAmount = 0;
                $scope.selectedBcAmount = 0;
                $scope.mdaAccounting.narration = '';
                $scope.getVoyage($scope.companyCode);
                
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
                
                $scope.selectedindex = $stateParams.selectedIndex;
                
            }
            
            // END
            
             
    
            
         /*   angular.forEach(data.lOtherdebitslist, function(value, key) {
                
                var odAmountBc = 0, odAmountTc = 0;

                odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                odAmountTc = odAmountTc + value.otherdebitsTCAmount;
                
                closingTcAmount = closingTcAmount + value.otherdebitsTCAmount;
                closingBcAmount = closingBcAmount + value.otherdebitsBCAmount;
                
                otherdebitsTotalTcAmount = otherdebitsTotalTcAmount+value.otherdebitsTCAmount;
                otherdebitsTotalBcAmount = otherdebitsTotalBcAmount+value.otherdebitsBCAmount;
                

            });
            
            $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);
            $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);*/
            

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                           
                           $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                              
                               if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                                   console.log("firts list on edit")
                                   console.log(data.lAgentCollectionList);
                                   $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
        /*                          // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                                   //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                                   var odAmountBc = 0, odAmountTc = 0;
                                   angular.forEach(data.lOtherdebitslist, function(value, key) {

                                       odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                                       odAmountTc = odAmountTc + value.otherdebitsTCAmount;
                                       
                                     

                                   });
                                   closingTcAmount = closingTcAmount + odAmountTc;
                                   closingBcAmount = closingBcAmount + odAmountBc;
                                   
                                   $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                                   $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);*/
                                  
                                   
                                   
                                   

                               }
                               
                           }).error(function(data) {
                               logger.logError("Error Please Try Again");
                           });
                       }
            
            
            
            if($scope.submitStatus=='Pending'){

              //  $scope.templist=$scope.loadRemittancePaidNew();
                if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
                $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                   
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                        console.log("firts list on edit")
                        console.log(data.lAgentCollectionList);
                        $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                        $scope.templist= data.lRemittancePaidList;

                        var rpAmountBc = 0, rpAmountTc = 0;
                        angular.forEach(data.lRemittancePaidList, function(value, key) {

                            rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                            rpAmountTc = rpAmountTc + value.remitPaidTCAmount;
                            
                            closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                            closingBcAmount = closingBcAmount + value.remitPaidBCAmount

                            remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                            remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                        });
                        
                        
                        $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
                        $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

                      

                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                }); 
                }
                
             }
            
            else{
            angular.forEach(data.lRemittancePaidList, function(value, key) {

                closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                closingBcAmount = closingBcAmount + value.remitPaidBCAmount

                remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

            });
            
            }

            angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                closingBcAmount = closingBcAmount - value.remitReceivedBCAmount

                remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount

            });

            angular.forEach(data.lOtherCreditlist, function(value, key) {

                closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

            });
            
            angular.forEach(data.lOtherdebitslist, function(value, key) {

                closingTcAmount = closingTcAmount + value.otherdebitsTCAmount;
                closingBcAmount = closingBcAmount + value.otherdebitsBCAmount;

                otherdebitsTotalTcAmount = otherdebitsTotalTcAmount + value.otherdebitsTCAmount
                otherdebitsTotalBcAmount = otherdebitsTotalBcAmount + value.otherdebitsBCAmount

            });

            angular.forEach(data.lOtherCostList, function(value, key) {

                debugger
                closingTcAmount = closingTcAmount + value.otherTCAmount
                closingBcAmount = closingBcAmount + value.otherBCAmount

                otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount
                otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount

            });
            
            // ADDED BY SUGAND
            setOffTCAmount =0; setOffBCAmount=0;
            angular.forEach(data.lSetOffList, function(value, key) {

                setOffTCAmount = setOffTCAmount + value.setOffTCAmount;
                setOffBCAmount = setOffBCAmount + value.setOffBCAmount;

            });
            
           

            closingTcAmount = closingTcAmount - setOffTCAmount;
            closingBcAmount = closingBcAmount - setOffBCAmount;
            
            
            // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
            ppTotalTcAmount = 0; ppTotalBcAmount = 0;
            angular.forEach(data.lPDAAccountingList, function(value, key) {

                closingTcAmount = closingTcAmount + value.tcAmount
                closingBcAmount = closingBcAmount + value.bcAmount

                ppTotalTcAmount = ppTotalTcAmount + value.tcAmount
                ppTotalBcAmount = ppTotalBcAmount + value.bcAmount

            });
            
            // END

           // ADDED BY SUGAND - PDA
            
            angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {
                debugger;
                closingTcAmount = closingTcAmount + value.agencyMonitoringTCAmount
                closingBcAmount = closingBcAmount + value.agencyMonitoringBCAmount
                
                agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.agencyMonitoringTCAmount
                agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.agencyMonitoringBCAmount

            });
            
            // END
            

            if($scope.submitStatus=='Pending'){
                
                if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                        && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                        && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                        && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){
                
                $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                        debugger;
                        console.log("edit");
                        console.log($scope.mdaAccounting);
                        console.log(data.lAgentCollectionList);
                        $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                        
                         angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                            closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                            closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                            freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                            freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                        });
                         
                         
                         $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                         $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);

                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
                }
                
             }
            
            else{

            angular.forEach(data.lAgentsCollectionMade, function(value, key) {

                closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                closingBcAmount = closingBcAmount - value.agentBCCollectionAmount
                

                freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

               /* freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount*/

            });
            
            }
            
            // ADDED BY SUGAND
            
 if($scope.submitStatus=='Pending'){
                
     // ADDED BY SUGAND FOR OVERDUE FREIGHT COLLECTION MADE
     
     if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
         
         $http.get('app/mdaaccounting/getOverDueFreightCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
             
             if (data.success == true && !utilsService.isUndefinedOrNull(data.lOverDueFreightList)) {
                 console.log("firts list on edit")
                 console.log(data.lOverDueFreightList);
                 $scope.mdaAccounting.lOverDueFreightList = data.lOverDueFreightList;
                 $scope.mdaAccounting.supplierName = data.lOverDueFreightList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                 $scope.mdaAccounting.monthOfYear = data.lOverDueFreightList[0].monthOfYear;
                 
                 
 //////
                 
//                 angular.forEach(data.lOverDueFreightList, function(value, key) {
//
//                     overduefreightModeTotalTcAmount = overduefreightModeTotalTcAmount + value.remitReceivedTCAmount;
//                     overduefreightModeTotalBcAmount = overduefreightModeTotalBcAmount + value.remitReceivedBCAmount;
//
//                 });
//
//                 closingTcAmount = closingTcAmount - overduefreightModeTotalTcAmount;
//                 closingBcAmount = closingBcAmount - overduefreightModeTotalBcAmount;
//                 
//                 $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
//                 $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
//
//                 $scope.mdaAccounting.overduefreightModeTotalTcAmount = parseFloat(overduefreightModeTotalTcAmount).toFixed(2);
//                 $scope.mdaAccounting.overduefreightModeTotalBcAmount = parseFloat(overduefreightModeTotalBcAmount).toFixed(2);
                 
                 
                 
                 
                 //
                 
                 angular.forEach( $scope.mdaAccounting.lOverDueFreightList, function(value, key) {

                     closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                     closingBcAmount = closingBcAmount - value.remitReceivedBCAmount

                     overduefreightModeTotalTcAmount = overduefreightModeTotalTcAmount + value.remitReceivedTCAmount
                     overduefreightModeTotalBcAmount = overduefreightModeTotalBcAmount + value.remitReceivedBCAmount

                 });
                  
                  
                  $scope.mdaAccounting.overduefreightModeTotalTcAmount = parseFloat(overduefreightModeTotalTcAmount).toFixed(2);
                  $scope.mdaAccounting.overduefreightModeTotalBcAmount = parseFloat(overduefreightModeTotalBcAmount).toFixed(2);
                

             }
             
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
         }
     
     // END
                
             }
            
            else{

            angular.forEach(data.lOverDueFreightList, function(value, key) {

                closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                closingBcAmount = closingBcAmount - value.remitReceivedBCAmount
                
                overduefreightModeTotalTcAmount = overduefreightModeTotalTcAmount + value.remitReceivedTCAmount;
                overduefreightModeTotalBcAmount = overduefreightModeTotalBcAmount + value.remitReceivedBCAmount;
                

               /* freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount*/

            });
            
            $scope.mdaAccounting.overduefreightModeTotalTcAmount = parseFloat(overduefreightModeTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.overduefreightModeTotalBcAmount = parseFloat(overduefreightModeTotalBcAmount).toFixed(2);
            
            }
 
 // END
            
           
            $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
            $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)
            
      //      $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);  
            
            $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
            
            $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);

            // ADDED BY SUGAND
            $scope.mdaAccounting.setOffTCAmount = parseFloat(setOffTCAmount).toFixed(2);
            $scope.mdaAccounting.setOffBCAmount = parseFloat(setOffBCAmount).toFixed(2);
            
            $scope.mdaAccounting.ppTotalTcAmount = parseFloat(ppTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.ppTotalBcAmount = parseFloat(ppTotalBcAmount).toFixed(2);
            // END
            
            // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
            
            $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
            
            // END
            
            if($scope.submitStatus!='Pending'){
                
                $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);
                
            $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);
            }


           
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
       
        
         
         
       
    };
    
    

    $scope.exportExcel = function() { //work
        
        $scope.mdaAccounting.submitstatus = $scope.submitStatus;
        
        $http.post('app/mdaaccounting/updateMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
                $http.get('app/mdaaccounting/exportExcel?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data) {
                        debugger;
                        $("#MDAExport").bind('click', function() {
                        });
                        $('#MDAExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else {
                        logger.logSuccess("Failed to export");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        
    };
	$scope.isExportingMsa = false;
    $scope.exportExcelnew = function() { //work
        
        $scope.mdaAccounting.submitstatus = $scope.submitStatus;
        $scope.isExportingMsa = true;
        
       /* $http.post('app/mdaaccounting/updateMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {*/
                $http.get('app/mdaaccounting/exportExcelNew?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data) {
                        debugger;
                        $("#MDAExport").bind('click', function() {
                        });
                        $('#MDAExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else {
                        logger.logSuccess("Failed to export");
                    }
                     $scope.isExportingMsa = false; 
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                     $scope.isExportingMsa = false; 
                });
            /*} 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/

        
    };
    
    // EXPORT UNALLOCATED ENTRIES LIST
      $scope.isExportingUnallocated = false;
      $scope.exportExcelnewForUnAllocated = function() { // work
      $scope.isExportingUnallocated = true;
          
          $http.post("app/mdaaccounting/ExcelExport",$scope.mdaAccounting).success(function(response) {
              console.log(response);
              if (response == true) {
                  debugger;
                  $("#UnAllocatedExport").bind('click', function() {
                  });
                  $('#UnAllocatedExport').simulateClick('click');
                  logger.logSuccess("Exported successfully!");
              }else{
                  logger.logError("Failed to Export!..");
              }
              $scope.isExportingUnallocated = false;
          }).error(function(data) {
              logger.logError("Error Please Try Again");
              $scope.isExportingUnallocated = false;
          });

     };
    
    // END
    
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

 
  //  $scope.saveCLosingBalance();
    $scope.getMDADetails();
    
  
    $scope.approveClaimId = 0;
    $scope.approveODId = 0;
   
    
    
    
    
 
    
    // MSA NEW CHANGE
    $scope.approveClaim = function(row) {
//        ngDialog.close();
//        ngDialog.open({
//            template : 'claimApproval',
//            scope : $scope
//        });

        $scope.approveClaimId = row.agentNewId;
        
//        $scope.getCurrentDate = function(){
//            var today = new Date();
//            var dd = today.getDate();
//            var mm = today.getMonth() + 1;
//
//            var yyyy = today.getFullYear();
//            if (dd < 10) { dd = '0' + dd }
//            if (mm < 10) { mm = '0' + mm }
//            var today = dd + '/' + mm + '/' + yyyy;
//            $scope.mdaAccounting.approveDate  = today;
//        }
//        $scope.getCurrentDate();
//            
//        
//        $timeout(function() {
//            $('#approveDate').datetimepicker({
//                format : 'DD/MM/YYYY',
//                pickTime : false
//            });
//        }, 500);
//        
//        $scope.accountList = [];
//        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
//            $scope.accountList = datas;
//        }).error(function(datas) {
//        });
        
       // $window.open('/MARSALINER/#/controlscreen/mdaOtherCostApprov?agentCode=' + $stateParams.agentCode + '&month=' + $stateParams.month + '&year=' + $stateParams.year + '&companyCode=' + $stateParams.companyCode + '&companyName='  + $stateParams.companyName + '&submitStatus=Submitted' + '&status=' + $stateParams.status +  '&approveClaimId=' + row.agentNewId   );        
     
//        $state.go('app.finance.transaction.disbursementaccounting.mdaOtherCostApprov', {
//            agentCode : $stateParams.agentCode,
//            month : $stateParams.month,
//            year : $stateParams.year,
//            companyCode : $stateParams.companyCode,
//            companyName : $stateParams.companyName,
//            submitStatus : 'Submitted',
//            status : $stateParams.status,
//            approveClaimId : row.agentNewId
//        });
        
        
        var urlNew = $state.href('app.finance.transaction.disbursementaccounting.mdaOtherCostApprov', {agentCode : $stateParams.agentCode,
            month : $stateParams.month,
            year : $stateParams.year,
            companyCode : $stateParams.companyCode,
            companyName : $stateParams.companyName,
            submitStatus : 'Submitted',
            status : $stateParams.status,
            approveClaimId : row.agentNewId});
        window.open(urlNew,'_blank');
        
    };
    
    
    
    
    // ADDED BY SUG
    $scope.GIApproval = function(row) {
        ngDialog.close();
        ngDialog.open({
            template : 'GIApproval',
            scope : $scope
        });

        $scope.approveODId = row.generalInvoiceNo;
        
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
    
    
    $scope.confirmODDialog  = function() {
		logger.clearNew();
        ngDialog.close();
       /* $scope.mdaAccounting.approveDate = $("#approvedDate").val();
        $scope.mdaAccounting.description = $("#description").val();*/
        console.log($scope.mdaAccounting.approveDate);
        console.log($scope.mdaAccounting.description);
        console.log($scope.approveClaimId);
        console.log($scope.mdaAccounting.subaccountHeadCode);
        $scope.mdaAccounting.generalInvoiceNo = $scope.approveODId;
                
        if ($scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.description != "") {
            $http.post('app/mdaaccounting/approveOD', $scope.mdaAccounting).success(function(datas) {
                if (datas.success) {
                    // $location.path('/controlscreen/mdalist');
                    logger.logSuccess("Other Debits Approved Successfully");
                    
                    $state.go($state.current, {}, {reload: true});
                    
                    /*$state.go('app.finance.transaction.disbursementaccounting.mda');
                    
                    $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
                        agentCode : $scope.mdaAccounting.supplierCode,
                        month : $scope.mdaAccounting.month,
                        year : $scope.mdaAccounting.year,
                        companyCode : $scope.mdaAccounting.companyCode,
                        companyName : 'MARSALINER-FDR'
                    });*/
                    
                } else {
                    logger.logErrorNew("Unable to approve");
                }
            }).error(function(datas) {
                logger.logErrorNew("Error Please Try Again");
            });
        } else
            logger.logErrorNew("Please choose Approve Date and enter Description");
    
    }
    
    
    
    //END
    
    $scope.confirmDialog  = function() {
		logger.clearNew();
        $scope.mdaAccounting.isCheckCost = true;
        ngDialog.close();
       /* $scope.mdaAccounting.approveDate = $("#approvedDate").val();
        $scope.mdaAccounting.description = $("#description").val();*/
        console.log($scope.mdaAccounting.approveDate);
        console.log($scope.mdaAccounting.description);
        console.log($scope.approveClaimId);
        console.log($scope.mdaAccounting.subaccountHeadCode);
        $scope.mdaAccounting.approveClaimId = $scope.approveClaimId;
                
        if ($scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.description != "") {
            if($scope.mdaAccounting.description == "20010001" || $scope.mdaAccounting.description == '10070002' || 
                    $scope.mdaAccounting.description == '10120001' || $scope.mdaAccounting.description == '10090017' || 
                    $scope.mdaAccounting.description == '10070004' || $scope.mdaAccounting.description == '10040007' || 
                    $scope.mdaAccounting.description == '10040008'){
                
                if($scope.mdaAccounting.subaccountHeadCode != null && $scope.mdaAccounting.subaccountHeadCode != '' && $scope.mdaAccounting.subaccountHeadCode != undefined){
                    $http.post('app/mdaaccounting/approveClaim', $scope.mdaAccounting).success(function(datas) {
                        if (datas.message != null && datas.message != '' && datas.success == false) {
                            
                            logger.logErrorNew(datas.message);
                            $scope.mdaAccounting.isCheckCost = false;
                         // $state.go($state.current, {}, {reload: true});
                            
                            /*
                             * $state.go('app.finance.transaction.disbursementaccounting.mda');
                             * 
                             * $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
                             * agentCode : $scope.mdaAccounting.supplierCode,
                             * month : $scope.mdaAccounting.month, year :
                             * $scope.mdaAccounting.year, companyCode :
                             * $scope.mdaAccounting.companyCode, companyName :
                             * 'MARSALINER-FDR' });
                             */
                            
                        } else {
                            logger.logSuccess("Claim Approved successfully");
                            $location.path('/controlscreen/mda');
                        }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                        $scope.mdaAccounting.isCheckCost = false;
                    });
                }else{
                    logger.logErrorNew("Please select the sub account code");
                }
            }else{
                $http.post('app/mdaaccounting/approveClaim', $scope.mdaAccounting).success(function(datas) {
                    if (datas.message != null && datas.message != '' && datas.success == false) {
                        
                        logger.logErrorNew(datas.message);
                        $scope.mdaAccounting.isCheckCost = false;
                     // $state.go($state.current, {}, {reload: true});
                        
                        /*
                         * $state.go('app.finance.transaction.disbursementaccounting.mda');
                         * 
                         * $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
                         * agentCode : $scope.mdaAccounting.supplierCode, month :
                         * $scope.mdaAccounting.month, year :
                         * $scope.mdaAccounting.year, companyCode :
                         * $scope.mdaAccounting.companyCode, companyName :
                         * 'MARSALINER-FDR' });
                         */
                        
                    } else {
                        logger.logSuccess("Claim Approved successfully");
                        $location.path('/controlscreen/mda');
                    }
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                    $scope.mdaAccounting.isCheckCost = false;
                }); 
            }
         } else
            logger.logErrorNew("Please choose Approve Date and enter Description");
            $scope.mdaAccounting.isCheckCost = false;
    
    }
    
    
    //voyage dropdown
    
    
    
    $scope.getVoyage = function(company) {
        $http.get('app/disbursementaccounting/getVoyageCmpy?company='+company).success(function(data) {
            console.log("voyage");
            console.log(data);
            $scope.voyageList = data;
        }).error(function(data) {
        });

    };
    
    $scope.getVoyage($scope.companyCode);
    
    // ADDED BY SUNDAR FOR OTHER CREDITS APPROVAL POP-UP
    
//    if($scope.agent==='VAMI0001' || $scope.agent==='VALB0001'){
//        $scope.approveOCR = function(row,index) {
//            $scope.weekNoForOtherCredits = row.otherCreditsDescrption;
//            var urlNew = $state.href('app.finance.transaction.disbursementaccounting.mdaOtherCreditsNewApprov', {agentCode : $stateParams.agentCode,
//                month : $stateParams.month,
//                year : $stateParams.year,
//                companyCode : $stateParams.companyCode,
//                companyName : $stateParams.companyName,
//                submitStatus : 'Submitted',
//                status : $stateParams.status,
//                selectedIndex : index,
//                weekNoForOtherCredits : row.otherCreditsDescrption});
//            window.open(urlNew,'_blank');
//        };
//    }else{
        $scope.approveOCR = function(row,index) {
            $scope.weekNoForOtherCredits = row.otherCreditsDescrption;
            var urlNew = $state.href('app.finance.transaction.disbursementaccounting.mdaOtherCreditsApprov', {agentCode : $stateParams.agentCode,
                month : $stateParams.month,
                year : $stateParams.year,
                companyCode : $stateParams.companyCode,
                companyName : $stateParams.companyName,
                submitStatus : 'Submitted',
                status : $stateParams.status,
                selectedIndex : index,
                weekNoForOtherCredits : row.otherCreditsDescrption,
                tcAmount : row.otherCreditsTCAmount,
                bcAmount : row.otherCreditsBCAmount,
                exchangeRate : row.exchangeRate});
            window.open(urlNew,'_blank');
        };
   // }
    
    // END
    
    
    // ADDED BY SUGAND FOR MULTI SELECT VOYAGE IN OTHER CREDITS
//    if($scope.agent==='VAMI0001' || $scope.agent==='VALB0001'){
//    //if($scope.agent==='VLOG0001'){
//       // MSA NEW CHANGE
//        $scope.approveOCR = function(row,index) {
//            $scope.voyageamountrows = [];
//            $scope.selectedindex = '';
//            $scope.loadtables();
//            $scope.selectedTcAmount = 0;
//            $scope.selectedBcAmount = 0;
//            $scope.mdaAccounting.narration = '';
//            $scope.getVoyage($scope.companyCode);
//            ngDialog.close();
//            ngDialog.open({
//                template : 'ocrApprovalNew',
//                scope : $scope
//            });
//            
//            
//    // ADDED BY SUGAND MULTI-VOYAGE
//            
////            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
////                $("#voyageNo").multiselect({
////                    maxHeight: 200,
////                    includeSelectAllOption: true,
////                    selectAllText: 'Select All',
////                    enableFiltering: true,
////                    enableCaseInsensitiveFiltering: true,
////                    filterPlaceholder: 'Search',
////                    onChange: function(element, checked) {
////                      
////                       var ct=""; 
//    //
////                       if($scope.voyageList.length>0){
////                           console.log($scope.mdaAccounting.voyageNo);
////                           $scope.mdaAccounting.voyageNo1='';
////                          angular.forEach($scope.mdaAccounting.voyageNo, function (item, key) {
////                              
////                              console.log("pol")
////                              console.log(item);
////                              if(ct==""){
////                                  ct = item.id;
////                              }else{
////                                  ct +=","+ item.id;
////                              }       
////                              $scope.mdaAccounting.voyageNo1 = ct;
////                              console.log(" voyageNo selected")
////                               console.log( $scope.mdaAccounting.voyageNo)                                                                                                           
////                          });
////                          
////                          
////                          
////                          
////                          
////                         
////                          
////                       }
////                    
////                       else{
////                           $scope.voyageList = [];
////                           $scope.voyageList = 'Select';
////                       }
////                    }
////                });
////                $("#voyageNo").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
////            }, 6, false);   
//            
//           
//            
//           
//            
//            
//            // END
//
//            $scope.weekNo = row.otherCreditsDescrption;
//            
//            $scope.getCurrentDate = function(){
//                var today = new Date();
//                var dd = today.getDate();
//                var mm = today.getMonth() + 1;
//
//                var yyyy = today.getFullYear();
//                if (dd < 10) { dd = '0' + dd }
//                if (mm < 10) { mm = '0' + mm }
//                var today = dd + '/' + mm + '/' + yyyy;
//                $scope.mdaAccounting.approveDate  = today;
//            }
//            $scope.getCurrentDate();
//                
//            
//            $timeout(function() {
//                $('#approveDate').datetimepicker({
//                    format : 'DD/MM/YYYY',
//                    pickTime : false
//                });
//            }, 500);
//            
//         
//            
//            $scope.accountList = [];
//            $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
//                $scope.accountList = datas;
//            }).error(function(datas) {
//            });
//            
//            
//            $scope.selectedindex = index;
//            
//        };
//    }else{
//        
//     // NEW MSA CHANGE
//        $scope.getVoyage($scope.companyCode);
//        $scope.approveOCR = function(row,index) {
//            $scope.voyageamountrows = [];
//            $scope.selectedindex = '';
//            $scope.loadtables();
//            $scope.selectedTcAmount = 0;
//            $scope.selectedBcAmount = 0;
//            
//            ngDialog.close();
//            ngDialog.open({
//                template : 'ocrApproval',
//                scope : $scope
//            });
//            
//            
//    
//
//            $scope.weekNo = row.otherCreditsDescrption;
//            
//            $scope.getCurrentDate = function(){
//                var today = new Date();
//                var dd = today.getDate();
//                var mm = today.getMonth() + 1;
//
//                var yyyy = today.getFullYear();
//                if (dd < 10) { dd = '0' + dd }
//                if (mm < 10) { mm = '0' + mm }
//                var today = dd + '/' + mm + '/' + yyyy;
//                $scope.mdaAccounting.approveDate  = today;
//            }
//            $scope.getCurrentDate();
//                
//            
//            $timeout(function() {
//                $('#approveDate').datetimepicker({
//                    format : 'DD/MM/YYYY',
//                    pickTime : false
//                });
//            }, 500);
//            
//         
//            
//            $scope.accountList = [];
//            $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
//                $scope.accountList = datas;
//            }).error(function(datas) {
//            });
//            
//            $scope.selectedindex = index;
//            
//        };
//    }
    
    // OCR Approval popup
    
    
    
    $scope.confirmDialogOCRNew  = function() {
		logger.clearNew();
        ngDialog.close();
        console.log($scope.mdaAccounting.approveDate);
        console.log($scope.mdaAccounting.description);
        console.log($scope.mdaAccounting.subaccountHeadCode);
        $scope.mdaAccounting.weekNo = $scope.weekNo;
       // $scope.mdaAccounting.voyageNo = $scope.mdaAccounting.voyageNo1;
        $scope.mdaAccounting.otherCreditVoyageList  = $scope.voyageamountrows;
        var flag = '';
        $scope.isError = false;
                
        if ( $scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.approveDate != undefined && $scope.mdaAccounting.approveDate != null ) {
            
            if ( $scope.mdaAccounting.description != "" && $scope.mdaAccounting.description != undefined && $scope.mdaAccounting.description != null ) {
            
            $scope.tempOtherCreditList = $scope.mdaAccounting.lOtherCreditlist[$scope.selectedindex];
            
            for(var i = 0; i < $scope.voyageamountrows.length ; i++ ){
                $scope.selectedTcAmount = (parseFloat($scope.selectedTcAmount) + parseFloat($scope.voyageamountrows[i].otherCreditsTCAmount)).toFixed(2);
                $scope.selectedBcAmount = (parseFloat($scope.selectedBcAmount) + parseFloat($scope.voyageamountrows[i].otherCreditsBCAmount)).toFixed(2);
            }
            
            if(parseInt($scope.tempOtherCreditList.otherCreditsTCAmount)===parseInt($scope.selectedTcAmount) && parseInt($scope.tempOtherCreditList.otherCreditsBCAmount)===parseInt($scope.selectedBcAmount)){
                $scope.isError = false;
            }else{
                $scope.isError = true;
            }
            
            if(!$scope.isError){
                $http.post('app/mdaaccounting/voyageOPR', $scope.mdaAccounting).success(function(datas) {
                    if (datas.success) {
                        
                        // if($scope.mdaAccounting.voyageNo != '' &&
                        // $scope.mdaAccounting.voyageNo != null){
                            
                            
                            $http.post('app/mdaaccounting/approveOCRNew', $scope.mdaAccounting).success(function(datas) {
                                if (datas.message != null && datas.message != '' && datas.success == false) {

                                    logger.logErrorNew(datas.message);
                                    
                                } else {
                                    logger.logSuccess("Other Credit of "+$scope.weekNo+" Approved successfully");
                                    // $state.go($state.current, {}, {reload:
                                    // true});
                                    $location.path('/controlscreen/mda');
                                }
                            }).error(function(datas) {
                                logger.logError("Error Please Try Again");
                            });
                            
                            
                        // } else {
                            // logger.logError("Approval voyage is mandatory for
                            // operation related Account Heads");
                        // }
                        
                    }else{
                        
                        $http.post('app/mdaaccounting/approveOCRNew', $scope.mdaAccounting).success(function(datas) {
                            if (datas.message != null && datas.message != '' && datas.success == false) {

                                logger.logErrorNew(datas.message);
                                
                            } else {
                                logger.logSuccess("Other Credit of "+$scope.weekNo+" Approved successfully");
                                // $state.go($state.current, {}, {reload:
                                // true});
                                $location.path('/controlscreen/mda');
                            }
                        }).error(function(datas) {
                            logger.logError("Error Please Try Again");
                        });
                    
                    }
                 
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
                
            }else{
                logger.logErrorNew("TC and BC amount should match with the selected other credit list");
            }
            
            
            
            
            
            
            
            } else {
                logger.logErrorNew("Please Select the Account Head");
            } 
                
            } else{
                logger.logErrorNew("Please Select the Approval Date"); 
            }
    
    }
    
    
    $scope.confirmDialogOCR  = function() {
		logger.clearNew();
        ngDialog.close();
        console.log($scope.mdaAccounting.approveDate);
        console.log($scope.mdaAccounting.description);
        console.log($scope.mdaAccounting.subaccountHeadCode);
        $scope.mdaAccounting.weekNo = $scope.weekNo;
        var flag = '';
                
        if ( $scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.approveDate != undefined && $scope.mdaAccounting.approveDate != null ) {
            
            if ( $scope.mdaAccounting.description != "" && $scope.mdaAccounting.description != undefined && $scope.mdaAccounting.description != null ) {
            
            $http.post('app/mdaaccounting/voyageOPR', $scope.mdaAccounting).success(function(datas) {
                if (datas.success) {
                    
                    if($scope.mdaAccounting.voyageNo != '' && $scope.mdaAccounting.voyageNo != null){
                        
                        
                        $http.post('app/mdaaccounting/approveOCR', $scope.mdaAccounting).success(function(datas) {
                            if (datas.message != null && datas.message != '' && datas.success == false) {

                                logger.logErrorNew(datas.message);
                                
                            } else {
                                logger.logSuccess("Other Credit of "+$scope.weekNo+" Approved successfully");
                                // $state.go($state.current, {}, {reload:
                                // true});
                                $location.path('/controlscreen/mda');
                            }
                        }).error(function(datas) {
                            logger.logError("Error Please Try Again");
                        });
                        
                        
                    } else {
                        logger.logErrorNew("Approval voyage is mandatory for operation related Account Heads");
                    }
                    
                }else{
                    
                    $http.post('app/mdaaccounting/approveOCR', $scope.mdaAccounting).success(function(datas) {
                        if (datas.message != null && datas.message != '' && datas.success == false) {

                            logger.logErrorNew(datas.message);
                          
                        } else {
                            logger.logSuccess("Other Credit of "+$scope.weekNo+" Approved successfully");
                            // $state.go($state.current, {}, {reload: true});
                            $location.path('/controlscreen/mda');
                        }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                
                }
             
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
            
            
        } else {
            logger.logErrorNew("Please Select the Account Head");
        } 
            
        } else{
            logger.logErrorNew("Please Select the Approval Date"); 
        }
            
    }
    
    //Freight Collection Approval Popup
    
    // MSA NEW CHANGE
//    $scope.approveAC = function(row) {
//        ngDialog.close();
//        ngDialog.open({
//            template : 'approvalAC',
//            scope : $scope
//        });
//
//        $scope.weekNo = row.agentCollectionDescrption;
//        
//        $scope.getCurrentDate = function(){
//            var today = new Date();
//            var dd = today.getDate();
//            var mm = today.getMonth() + 1;
//
//            var yyyy = today.getFullYear();
//            if (dd < 10) { dd = '0' + dd }
//            if (mm < 10) { mm = '0' + mm }
//            var today = dd + '/' + mm + '/' + yyyy;
//            $scope.mdaAccounting.approveDate  = today;
//        }
//        $scope.getCurrentDate();
//            
//        
//        $timeout(function() {
//            $('#approveDate').datetimepicker({
//                format : 'DD/MM/YYYY',
//                pickTime : false
//            });
//        }, 500);
//        
//        $scope.accountList = [];
//        $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
//            $scope.accountList = datas;
//        }).error(function(datas) {
//        });
//        
//    };
    
    
    // ADDED BY SUNDAR FOR FCM
    
    $scope.approveAC = function(row) {
        $scope.weekNo = row.agentCollectionDescrption;
        var urlNew = $state.href('app.finance.transaction.disbursementaccounting.mdaFreightCollectionApprov', {agentCode : $stateParams.agentCode,
            month : $stateParams.month,
            year : $stateParams.year,
            companyCode : $stateParams.companyCode,
            companyName : $stateParams.companyName,
            submitStatus : 'Submitted',
            status : $stateParams.status,
            weekNo : row.agentCollectionDescrption});
        window.open(urlNew,'_blank');
    };
    
    
    // END
    
    $scope.confirmDialogAC  = function() {
		logger.clearNew();
        $scope.mdaAccounting.isCheck = true;
        ngDialog.close();
        console.log($scope.mdaAccounting.approveDate);
        console.log($scope.weekNo);
        
        $scope.mdaAccounting.weekNo = $scope.weekNo;
                
        if ($scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.description != "") {
            $http.post('app/mdaaccounting/approveAC', $scope.mdaAccounting).success(function(datas) {
                if (datas.message != null && datas.message != '' && datas.success == false) {

                    logger.logErrorNew(datas.message);
                    $scope.mdaAccounting.isCheck = false;
                    
                   /*$state.go('app.finance.transaction.disbursementaccounting.mdaView', {
                        agentCode : $scope.mdaAccounting.supplierCode,
                        month : $scope.mdaAccounting.month,
                        year : $scope.mdaAccounting.year,
                        companyCode : $scope.mdaAccounting.companyCode,
                        companyName : 'MARSALINER-FDR'
                    });*/
                    
                } else {
                    logger.logSuccess("Freight Collection of "+$scope.weekNo+" Approved successfully");
                    $state.go($state.current, {}, {reload: true});
                    $state.go('app.finance.transaction.disbursementaccounting.mda');
                }
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
                $scope.mdaAccounting.isCheck = false;
            });
        } else
            logger.logErrorNew("Please select Approve Date");
            $scope.mdaAccounting.isCheck = false;
    
    }
    
    
    $scope.closeDialog = function() {
        ngDialog.close();
    };

    $scope.approveMDA = function(mdaAccounting) {
        logger.clearNew();
        var flag1 = false;
        var flag2 = false;
        var flag3 = false;
        var flag4 = false;
        var flag5 = false;
        var flag6 = false;
        
      /*  if(mdaAccounting.lMdaMonthlyList != null && mdaAccounting.lMdaMonthlyList != undefined && mdaAccounting.lMdaMonthlyList != ""){
            for(var i = 0; i<mdaAccounting.lMdaMonthlyList.length; i++){
                if(mdaAccounting.lMdaMonthlyList[i].status=='Draft' || mdaAccounting.lMdaMonthlyList[i].status=='Pending'){
                    flag1 = true;
                    break;
                }
           }
        }*/
        
       /* if(mdaAccounting.lOtherCostList != null && mdaAccounting.lOtherCostList != undefined && mdaAccounting.lOtherCostList != ""){
            for(var i = 0; i<mdaAccounting.lOtherCostList.length; i++){
                if(mdaAccounting.lOtherCostList[i].claimStatus=='Draft' || mdaAccounting.lOtherCostList[i].claimStatus=='Pending'){
                    flag2 = true; 
                    break;
                }
               }
        }*/
        
       /* for(var i = 0; i<mdaAccounting.lRemittancePaidList.length; i++){
            if(mdaAccounting.lRemittancePaidList[i].status=='Draft' || mdaAccounting.lRemittancePaidList[i].status=='Pending'){
                flag3 = true;
                break;
            }
           }*/
      /*  if(mdaAccounting.lAgentsCollectionMade != null && mdaAccounting.lAgentsCollectionMade != undefined && mdaAccounting.lAgentsCollectionMade != ""){
            for(var i = 0; i<mdaAccounting.lAgentsCollectionMade.length; i++){
                if(mdaAccounting.lAgentsCollectionMade[i].acStatus=='Draft' || mdaAccounting.lAgentsCollectionMade[i].acStatus=='Pending'){
                    flag4 = true;
                    break;
                }
               }
        }*/
        
        /*for(var i = 0; i<mdaAccounting.lRemittanceReceivedList.length; i++){
            if(mdaAccounting.lRemittanceReceivedList[i].status=='Draft' || mdaAccounting.lRemittanceReceivedList[i].status=='Pending'){
                flag5 = true;
                break;
            }
           }*/
      /*  if(mdaAccounting.lOtherCreditlist != null && mdaAccounting.lOtherCreditlist != undefined && mdaAccounting.lOtherCreditlist != ""){
        for(var i = 0; i<mdaAccounting.lOtherCreditlist.length; i++){
            if(mdaAccounting.lOtherCreditlist[i].ocrStatus=='Draft' || mdaAccounting.lOtherCreditlist[i].ocrStatus=='Pending'){
                flag6 = true;
                break;
            }
           }
        }*/
        
        if(flag1 == false && flag2 == false && flag3 == false && flag4 == false && flag5 == false && flag6 == false){
          
            $http.post('app/mdaaccounting/approve', $scope.mdaAccounting).success(function(datas) {
                if (datas.success) {
                    logger.logSuccess("Approved successfully");
                    // $location.path('/controlscreen/mdalist');
                    $state.go($state.current, {}, {reload: true});
                    $state.go('app.finance.transaction.disbursementaccounting.mda')
                } else {
                    logger.logErrorNew("Unable to approve");
                }
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
            
        }else{
            logger.logErrorNew("Entries pending for Approval...");  
        }
        
    }
    
    
 $scope.isApprovingMda = false; 
 $scope.approveMDAForBinu = function(mdaAccounting) {
$scope.isApprovingMda = true;
        logger.clearNew();
        var flag1 = false;
        var flag2 = false;
        var flag3 = false;
        var flag4 = false;
        var flag5 = false;
        var flag6 = false;
        
        
        if(flag1 == false && flag2 == false && flag3 == false && flag4 == false && flag5 == false && flag6 == false){
          
            $http.post('app/mdaaccounting/approve', $scope.mdaAccounting).success(function(datas) {
                if (datas.success) {
                    logger.logSuccess("Approved successfully");
                    $state.go($state.current, {}, {reload: true});
                    $state.go('app.finance.transaction.disbursementaccounting.mda')
                } else {
                    logger.logErrorNew("Unable to approve");
                }
                $scope.isApprovingMda = false;
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
                $scope.isApprovingMda = false;
            });
            
        }else{
            logger.logErrorNew("Entries pending for Approval..."); 
            $scope.isApprovingMda = false; 
        }
        
    }
    
    
    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : $scope.agent
        });
    }
    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }
    
 // ADDED BY SUGAND
    
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    // END
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING SPLITUP
    $scope.rowCollectionsplit1 = [];
    $scope.showSplitPopupForAgencyMonitoring = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/agencyMonitoringDialog',
            controller : $controller('agencyMonitoringFeeCtrl', {
                    $scope : $scope,
                    row : row,
                }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit1 = row.SplitupNew;
     }
    
    // END
   
    
 //Added by Gokul for approve agencymonitorinfee 
    
    $scope.approvePopupForAgencyMonitoring = function(row) {
            ngDialog.open({
                scope : $scope,
                template : 'views/finance/controlscreen/mdaaccounting/agencyMonitoringFeePopup',
                controller : $controller('agencyMonitoringFeeCtrl', {
                    $scope : $scope,
                    row : row,
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
   };
   
});

app.controller('agencyMonitoringFeeCtrl', function($scope,row,$rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams,disbursementService,$filter)
        {
            
            $scope.bcAmount = row.agencyMonitoringBCAmount;
            $scope.tcAmount = row.agencyMonitoringTCAmount;
            $scope.description = row.agencyMonitoringDescription;
            $scope.supplier = $scope.agent;
            $scope.company = $scope.companyCode;

            
            $scope.monitoringFee = {
                 
                    supplier : $scope.supplier,
                    bcAmount: $scope.bcAmount,
                    tcAmount: $scope.tcAmount,
                    company: $scope.company,
                    description:$scope.description,
                    monDate:'',
                    
            }
            
            $scope.monitoringFee.amfSplitup = row.SplitupNew;
            
            var today = new Date();
            var dd = today.getDate();
            var mm = today.getMonth() + 1; // January is 0!

            var yyyy = today.getFullYear();
            if (dd < 10) {
                dd = '0' + dd
            }
            if (mm < 10) {
                mm = '0' + mm
            }
            var today = dd + '/' + mm + '/' + yyyy;
            
            $scope.approveMonFee = function() {
				logger.clearNew();
                if( $scope.monitoringFee.monDate != undefined && $scope.monitoringFee.monDate != null && $scope.monitoringFee.monDate != ""){
                   
                    var res=$scope.monitoringFee.monDate.split("/");
                    var year = (new Date).getFullYear();
                    
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.monitoringFee.monDate+ '&company=' +$scope.monitoringFee.company).success(function(datas) {
                        if (datas || res[2] > year) {
                            if (datas) {
                                logger.logErrorNew("Account closed for year" + '\n' + res[2]);
                                $scope.monitoringFee.monDate = today;
                            } else {
                                logger.logErrorNew("System will not allow to post future year of entry" + '\n' + $scope.monitoringFee.monDate + ". Please select current year's date.");
                                $scope.monitoringFee.monDate = today;
                            }
                        }else{
                           
                           $http.post('app/disbursementinvoice/approveMonitoringFee',$scope.monitoringFee).success(function(result) {
                               if (result.success == true) {
                           
                                 logger.logSuccess("Approved successfully!");
                                 
                                 ngDialog.close();
                                 location.reload('app.finance.transaction.disbursementaccounting.mdaView');
                                  
                               } else if (result.success == false && result.message != ""){
                            	   
                            	   logger.logErrorNew("The below voyage's estimation amounts is already available in the estimates. Kindly approve the estimates first !.." + result.message);
                            	   
                               } else{
                                   logger.logErrorNew("Not Approved");
                               }
                               
                           });
                           
                       }
                    });  
                } else{
                    
                    logger.logErrorNew("Please select Date");
                }

            };
            
            
	$scope.cancelPopup1 = function() {
		ngDialog.close();
	}


	$scope.isagent = function() {
		//alert(0);
		$scope.isAgent1 = false;
		$http.post('app/disbursementaccounting/isAgent').success(function(data) {

			$scope.isAgent1 = data;

		}).error(function(data) {
			$scope.isAgent1 = false;
		});
	}
	$scope.isagent();
	
	// 1. Assign SplitupNew list to local variable
    $scope.rowCollectionsplit1 = row.SplitupNew || [];

    // 2. Initialize checkboxes
    $scope.pendingStatus = false;
    $scope.approveStatus = false;
    $scope.selectAllPending = false;

    // 3. Initialize list variables
    $scope.allList = angular.copy($scope.rowCollectionsplit1);
    $scope.displayedCollection3 = angular.copy($scope.allList);

    // 4. Filter logic
	$scope.filterList = function(pending, approved) {

		if ((pending && approved) || (!pending && !approved)) {
			$scope.displayedCollection3 = angular.copy($scope.allList);
		} else if (pending) {
			$scope.displayedCollection3 = $filter('filter')($scope.allList, { eststatus: 'Pending' });
		} else if (approved) {
			$scope.displayedCollection3 = $filter('filter')($scope.allList, { eststatus: 'Approved' });
		}
	};
	
	$scope.toggleAllPending = function(allPending) {
		angular.forEach($scope.displayedCollection3, function(row) {
			if (row.eststatus === 'Pending') {
				row.select = allPending;
			}
		});
	};
	
	 $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
     
     $scope.estimatesAmf = {
		jvDate: null,
		approveList: []
	};
	
	$scope.isCheckOpt = false;
	
	$scope.approveSelectedEstimate = function() {
		$scope.isCheckOpt = true;
		$scope.selectedList = $filter("filter")($scope.displayedCollection3, function(item) {
			return item.select === true;
		});

		if ($scope.selectedList.length === 0) {
			$scope.isCheckOpt = false;
			logger.logErrorNew("Please select at least one record to approve.");
			return;
		}
		
		
		var today = new Date();
		var dd = String(today.getDate()).padStart(2, '0');
		var mm = String(today.getMonth() + 1).padStart(2, '0'); // Months are 0-based
		var yyyy = today.getFullYear();

		$scope.estimatesAmf.jvDate = dd + '/' + mm + '/' + yyyy;
		
		$scope.estimatesAmf.approveList = [];
		
		for(let bean of $scope.selectedList) {
			$scope.estimatesAmf.approveList.push({
				voyage: bean.voyage,
				port: bean.port,
				portSeq: bean.portSeq,
				totalTues: bean.totalTues
			});	
		}
		
		$http.post('app/mdaaccounting/approveAMF', $scope.estimatesAmf).success(function(resp) {
			
			if(resp.success) {
				logger.logSuccess("Entries approved successfully:\n" + resp.message);
				ngDialog.close();
				$state.reload();
				$scope.isCheckOpt = false;
			}
			
		}).error(function(err) {
			logger.logErrorNew("Error while approving Entries");
			$scope.isCheckOpt = false;
			ngDialog.close();
		});

	};

});

app.controller('mdaCtrlEdit', function($scope,$rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams,disbursementService)
        {
    $scope.toggleBlock = function(blockId) {
        $('#' + blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    $scope.agent = $stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;
    $scope.submitStatus = $stateParams.submitStatus
    $scope.remittancesOpenBal = 0;
    $scope.files=[];

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;
    var curYear = today.getFullYear();

    $scope.mdaAcc = {
        year : '',
        month : '',
        openingBcBal : ''
    }

    $scope.mdaAcc.month = $scope.month;
    $scope.mdaAcc.year = $scope.year;
    $scope.mdaAcc.curYear = curYear.toString();

    $scope.rowCollection = [];
    
    $scope.mdaAccountingEntirePostpone = {
            voyageNo : '',
            portCode : '',
            companyCode : '',
            month : 0,
            year : 0,
            supplierCode : ''
        }

    $scope.mdaAccounting = {
        supplierCode : '',
        supplierName : '',
        month : 0,
        year : 0,
        monthOfYear : '',
        companyCode : '',
        companyName : '',
        lMdaMonthlyList : [],
        lOtherCostList : [],
        lOtherdebitslist :[],
        lRemittancePaidList : [],
        lRemittanceReceivedList : [],
        lAgentsCollectionMade : [],
        lAgencyMonitoringFeeList : [],
        lOtherCreditlist : [],
        lOtherdebitslist : [],
        exchangeRate : 0.0,
        tcAmountOpenBal : '',
        bcAmountOpenBal : '',
        closingTcAmount : '',
        closingBcAmount : '',
        submitstatus:'',
        exgAmountTC:0.0,
        amfSubmitDate:''

    }

    $scope.mdaAccounting.companyCode = $stateParams.companyCode;

    var closingTcAmount = 0;
    var closingBcAmount = 0;

    var daTotalTcAmount = 0;
    var daTotalBcAmount = 0;
    
    var ppTotalTcAmount = 0;
    var ppTotalBcAmount = 0;
    
    var rdaTotalTcAmount = 0;
    var rdaTotalBcAmount = 0;

    var otherCostTotalTcAmount = 0;
    var otherCostTotalBcAmount = 0;

    var remittancePaidTotalTcAmount = 0;
    var remittancePaidTotalBcAmount = 0;

    var remittanceReciTotalTcAmount = 0;
    var remittanceReciTotalBcAmount = 0;

    var otherCreditTotalTcAmount = 0;
    var otherCreditTotalBcAmount = 0;
    
    var otherdebitsTotalTcAmount = 0;
    var otherdebitsTotalBcAmount = 0;

    var freightModeTotalTcAmount = 0;
    var freightModeTotalBcAmount = 0;
    
    var overduefreightModeTotalTcAmount = 0;
    var overduefreightModeTotalBcAmount = 0;
    
    var setOffTCAmount = 0;
    var setOffBCAmount = 0;
    
    var agencyMonitoringTotalTcAmount = 0;
    var agencyMonitoringTotalBcAmount = 0;
	
	// ADDED DISABLE FLAG FOR END OF LOAD OF MDADETAILS
		
	$scope.btnDisabled = true;
		
	// --------------------------------------------------
    
// ADDED BY SUGAND FOR DA POSTPONE CHANGES
    
    
    $scope.printReceiptVoucherDiv = function(voucherNo) {
        var url = 'app/cashbankreceipt/printOverdue?voucherNo=' + voucherNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }
    
    $scope.printDA = function(disbursementCode){
        var url = '#/transaction/accountpayables/disbursementaccountingt/view/'+disbursementCode+'/true/view';
       // var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        //wnd.print();
        window.open(url, 'Simatech', 'height=1000,width=900,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    }
    
    
    $scope.editDA = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submit', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : obj.status,
            type : 'D',
            isedit : false
        });

    };
    
    $scope.editDAPostponed = function(obj) {

        $state.go('app.finance.transaction.accountpayables.disbursementaccounting.submitPostponed', {
            supplierCode : $scope.agent,
            companyCode : $stateParams.companyCode,
            month : $stateParams.month,
            year : $stateParams.year,
            vesselCode : obj.vesselCode,
            voyage : obj.voyageNo,
            port : obj.portCode,
            status : 'add',
            type : 'P',
            isedit : false
        });

    };
    
    $scope.editDAwithCode = function(obj) {
		logger.clearNew();

        if (obj.submit == 'Submitted') {

            logger.logErrorNew("Can't be Edited. Already submitted");
        } else {

            $state.go('app.finance.transaction.accountpayables.disbursementaccounting.subedit', {
                disbursementAcctCode : obj.disbursementCode,
                type : 'D',
                isedit : true,
                mdastatus : 'Pending'
            });
        }

    };
    
    $scope.confirmEntirePostpone = function(){
        logger.clearNew();
        $http.post('app/mdaaccounting/entirePostpone', $scope.mdaAccountingEntirePostpone).success(function(result) {
            if (result.success) {
                ngDialog.close();
                logger.logSuccess("DA postponed to next month successfully");
                location.reload();
                
            } else {
                logger.logErrorNew("Unable to Postpone. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    
    // END
    
    // END
    
    $scope.print =function(text){
        var invoiceNo =text;
      var url =  'app/disbursementinvoice/print?invoiceNo=' + invoiceNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
      wnd.print();   
      
    };

    // $scope.viewDisProvision = function(obj) {
    // console.log(obj);
    // disbursementService.setObject(obj);
    //        
    // $window.open('/#/controlscreen/provisionalAccountsAdd?portCode='+obj.portCode+'&monthOfYear='
    // +obj.monthOfYear
    // +'&supplierCode='+obj.supplierCode+'&supplierName='+obj.supplierName+'&vesselCode='+obj.vesselCode+'&vesselName='+obj.vesselName+'&voyageNo='+obj.voyageNo);
    //        
    // };
    
    // ADDED BY SUGAND - AGENCY MONITORING FEE EXPORT EXCEL
    
    $scope.exportAgencyMonitoring = function(row) {
        
        if(row.SplitupNew.length>0){
            row.SplitupNew[0].supplierName = $scope.mdaAccounting.supplierName;
            row.SplitupNew[0].monthOfYear = $scope.mdaAccounting.monthOfYear;
            row.SplitupNew[0].companyCode = $stateParams.companyCode;
        }
        
        $http.post("app/mdaexport/exportAMF",row.SplitupNew).success(function(response) {
            if (response.success) {
                debugger;
                $("#AMFExport").bind('click', function() {
                });
                $('#AMFExport').simulateClick('click');
                logger.logSuccess("Agency Monitoring Fee Exported successfully!");
            } else {
                logger.logSuccess("Failed to export AMF");
            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    // END

    $scope.rowCollectionsplit=[];
    $scope.showSplitPopup = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/splitagentDialog',
//            controller : $controller('mdaCtrlEdit', {
//                $scope : $scope,
//            }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit= row.Splitup;
        
}
    
    $scope.excel = function(){
        $http.post("app/mdaaccounting/Excel",$scope.rowCollectionsplit).success(function(response) {
            $('#export').append('<a id="ExcelExport" stype="display:none" href="filePath/Details.xlsx" download="Details.xlsx"></a>');
                $("#ExcelExport").bind('click', function() {
                });
                $('#ExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            
        }).error(function(result) {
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
        
     // ADDED BY SUGAND
        
        
        $scope.postponePopUp = function(obj) {
            
            $scope.mdaAccountingEntirePostpone.voyageNo = '';
            $scope.mdaAccountingEntirePostpone.portCode = '';
            $scope.mdaAccountingEntirePostpone.companyCode = '';
            $scope.mdaAccountingEntirePostpone.month = 0;
            $scope.mdaAccountingEntirePostpone.year = 0;
            $scope.mdaAccountingEntirePostpone.supplierCode = ''
            
            ngDialog.close();
          ngDialog.open({
              template : 'postPonePopup',
              scope : $scope
          });
          
         
          
          $scope.mdaAccountingEntirePostpone.voyageNo = obj.voyageNo;
          $scope.mdaAccountingEntirePostpone.portCode = obj.portCode;
          $scope.mdaAccountingEntirePostpone.month = $stateParams.month;
          $scope.mdaAccountingEntirePostpone.year = $stateParams.year;
          $scope.mdaAccountingEntirePostpone.companyCode = $stateParams.companyCode;
          $scope.mdaAccountingEntirePostpone.supplierCode = $scope.agent;
            
        }
        
        $scope.confirmEntirePostpone = function(){
           logger.clearNew();
            $http.post('app/mdaaccounting/entirePostpone', $scope.mdaAccountingEntirePostpone).success(function(result) {
                if (result.success) {
                    ngDialog.close();
                    logger.logSuccess("DA postponed to next month successfully");
                    location.reload();
                } else {
                    logger.logErrorNew("Unable to Postpone. Please try again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
        }
        
        // END
    
    $scope.viewClaim = function(agentCorrectionId) {
        var url = $state.href('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
        window.open(url,'_blank');
    };
    
    $scope.showInvoicePopup = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/splitagentInvoiceDialog',
            controller : $controller('mdaCtrlEdit', {
                $scope : $scope,
            }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit= row.Splitup1;
}
    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mdaEdit');
    }

    var toMdaProAllo = true;

    $scope.viewDisProvision = function(obj) {

        $window.open('/MARSALINER/#/controlscreen/mdaProAllo?disbursementAcctCode=' + obj.disbursementCode + '&isedit=' + toMdaProAllo + '&monthYear=' + obj.monthOfYear);

        // $state.go('app.finance.transaction.accountpayables.disbursementaccounting.edit',{disbursementAcctCode:obj.disbursementCode,isedit:true});

    };

    $scope.getSupplierCurrency = function(agentCode) {
        debugger;
        $http.post('app/purchaseinvoice/getSupplierCur', agentCode).success(function(datas) {
            debugger;
            $scope.supplierCur = datas;
            $scope.currency = $scope.supplierCur[0].currency;
            $scope.exchangeRate = $scope.supplierCur[0].exchangeRate;
            $scope.fromCurrency = $scope.supplierCur[0].fromCurrency;
            $scope.toCurrency = $scope.supplierCur[0].toCurrency;

        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.getSupplierCurrency($scope.agent);

    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.mdaAccounting.exchangeRate != undefined && $scope.mdaAccounting.exchangeRate != 0 && $scope.mdaAccounting.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.mdaAccounting.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.mdaAccounting.exchangeRate));
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            }
        }

//        $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount) + parseFloat(tcAmount)
//        $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)
//
//        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
//        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    $scope.calculateExchageRateHdr = function(excahgerate) {
        debugger;
        if (excahgerate > 0) {

            if (isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10))) {
                debugger;
                if (isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                    $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.bcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.bcAmountOpenBal) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.mdaAccounting.tcAmountOpenBal = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.mdaAccounting.tcAmountOpenBal, 10)) ? 0 : $scope.mdaAccounting.tcAmountOpenBal) / parseFloat(excahgerate)) * 100) / 100;
                $scope.mdaAccounting.bcAmountOpenBal = parseFloat(bcAmt).toFixed(2);
            }

        } else {
            $scope.mdaAccounting.bcAmountOpenBal = parseFloat(0).toFixed(2);
        }

      //  $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount) + parseFloat($scope.mdaAccounting.bcAmountOpenBal)
        parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

    }

    
    $scope.saveCLosingBalance = function(closingtc,closingbc) {
        if(closingtc!= undefined && closingbc != undefined )
            {
            if(closingtc!= "NaN" && closingbc != "NaN" )
            {
        $http.post('app/mdaaccounting/updateClosingBalance', $scope.mdaAccounting).success(function(result) {
           if(result.success == true)
               {
               console.log($scope.mdaAccounting);
               }
            
        });

            }
            }
    }
    /*
     * $scope.getMDADetails = function() {
     * 
     * $http.get('app/mdaaccounting/getMDADetails?agent='+$scope.agent+'&month='+$scope.month+'&year='+$scope.year+'&companyCode='+$scope.companyCode).success(function(data) {
     * $scope.mdaAccounting =data; console.log("view");
     * console.log($scope.mdaAccounting);
     * 
     * }).error(function(data) { logger.logError("Error Please Try Again"); }); };
     */

    // ////////////
    $scope.calculateTotalClosingTcBcAmount = function() {

        debugger

        var closingTcAmount = 0;
        var closingBcAmount = 0;
        
        var rdaTotal=0,daTotal=0,rpTotal=0,rrTotal=0,ocTotal=0,fcTotal=0,ocrTotal=0,odTotal=0,ofcmTotal=0,setOffTotal=0,amTotal=0,ppTotal=0;
        
        // ADDED BY SUGAND - GFSTKT1611202253
        
        angular.forEach($scope.mdaAccounting.rejectedDAList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount
            
            rdaTotal = rdaTotal+ value.bcAmount;

        });
        console.log("RDA Total  ::"+rdaTotal);
        
        // END

        angular.forEach($scope.mdaAccounting.lMdaMonthlyList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount
            
            daTotal = daTotal+ value.bcAmount;

        });
        console.log("DA Total  ::"+daTotal);
        
        
        angular.forEach($scope.mdaAccounting.postPonedList, function(value, key) {

            if(value.tcAmount == "" || value.tcAmount == undefined || value.tcAmount == null || value.tcAmount == NaN){
                value.tcAmount = 0;
            }
            
            if(value.bcAmount == "" || value.bcAmount == undefined || value.bcAmount == null || value.bcAmount == NaN){
                value.bcAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.tcAmount
            closingBcAmount = closingBcAmount + value.bcAmount
            
            ppTotal = ppTotal+ value.bcAmount;

        });
        
        // //
        angular.forEach($scope.mdaAccounting.lRemittancePaidList, function(value, key) {
            
            if(value.remitPaidTCAmount == "" || value.remitPaidTCAmount == undefined || value.remitPaidTCAmount == null || value.remitPaidTCAmount == NaN){
                value.remitPaidTCAmount = 0;
            }
            
            if(value.remitPaidBCAmount == "" || value.remitPaidBCAmount == undefined || value.remitPaidBCAmount == null || value.remitPaidBCAmount == NaN){
                value.remitPaidBCAmount = 0;
            }

            closingTcAmount = closingTcAmount + parseFloat(value.remitPaidTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.remitPaidBCAmount)
            
            rpTotal = rpTotal+ parseFloat(value.remitPaidBCAmount);

        });
        console.log("RP Total  ::"+rpTotal);
        
        // ADDED BY SUNDAR FOR AGENCY MONITORING CALCULATION
        
        angular.forEach($scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {
        	
        	value.agencyMonitoringTCAmount = value.totalAmount;
        	value.agencyMonitoringBCAmount = value.totalAmount;

            if(value.agencyMonitoringTCAmount == "" || value.agencyMonitoringTCAmount == undefined || value.agencyMonitoringTCAmount == null || value.agencyMonitoringTCAmount == NaN){
                value.agencyMonitoringTCAmount = 0;
            }
            
            if(value.agencyMonitoringBCAmount == "" || value.agencyMonitoringBCAmount == undefined || value.agencyMonitoringBCAmount == null || value.agencyMonitoringBCAmount == NaN){
                value.agencyMonitoringBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.agencyMonitoringTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.agencyMonitoringBCAmount)
            
            amTotal = amTotal + parseFloat(value.agencyMonitoringBCAmount);

        });

        console.log("AM Total  ::"+amTotal);
        
        // END

        angular.forEach($scope.mdaAccounting.lRemittanceReceivedList, function(value, key) {
            
            if(value.remitReceivedTCAmount == "" || value.remitReceivedTCAmount == undefined || value.remitReceivedTCAmount == null || value.remitReceivedTCAmount == NaN){
                value.remitReceivedTCAmount = 0;
            }
            
            if(value.remitReceivedBCAmount == "" || value.remitReceivedBCAmount == undefined || value.remitReceivedBCAmount == null || value.remitReceivedBCAmount == NaN){
                value.remitReceivedBCAmount = 0;
            }

            closingTcAmount = closingTcAmount - parseFloat(value.remitReceivedTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.remitReceivedBCAmount)
            
            rrTotal = rrTotal+ parseFloat(value.remitReceivedBCAmount);

        });
        console.log("RR Total  ::"+rrTotal);

        angular.forEach($scope.mdaAccounting.lOtherCreditlist, function(value, key) {

            if(value.otherCreditsTCAmount == "" || value.otherCreditsTCAmount == undefined || value.otherCreditsTCAmount == null || value.otherCreditsTCAmount == NaN){
                value.otherCreditsTCAmount = 0;
            }
            
            if(value.otherCreditsBCAmount == "" || value.otherCreditsBCAmount == undefined || value.otherCreditsBCAmount == null || value.otherCreditsBCAmount == NaN){
                value.otherCreditsBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount - parseFloat(value.otherCreditsTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.otherCreditsBCAmount)
            
            ocrTotal = ocrTotal+ parseFloat(value.otherCreditsBCAmount);

        });
        
        console.log("OCR Total  ::"+ocrTotal);
        

        angular.forEach($scope.mdaAccounting.lOtherdebitslist, function(value, key) {

            if(value.otherdebitsTCAmount == "" || value.otherdebitsTCAmount == undefined || value.otherdebitsTCAmount == null || value.otherdebitsTCAmount == NaN){
                value.otherCreditsTCAmount = 0;
            }
            
            if(value.otherdebitsBCAmount == "" || value.otherdebitsBCAmount == undefined || value.otherdebitsBCAmount == null || value.otherdebitsBCAmount == NaN){
                value.otherdebitsBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + parseFloat(value.otherdebitsTCAmount)
            closingBcAmount = closingBcAmount + parseFloat(value.otherdebitsBCAmount)
            
            odTotal = odTotal+ parseFloat(value.otherdebitsBCAmount);

        });
        
        console.log("OD Total  ::"+odTotal);

        angular.forEach($scope.mdaAccounting.lOtherCostList, function(value, key) {

            if(value.otherTCAmount == "" || value.otherTCAmount == undefined || value.otherTCAmount == null || value.otherTCAmount == NaN){
                value.otherTCAmount = 0;
            }
            
            if(value.otherBCAmount == "" || value.otherBCAmount == undefined || value.otherBCAmount == null || value.otherBCAmount == NaN){
                value.otherBCAmount = 0;
            }
            
            closingTcAmount = closingTcAmount + value.otherTCAmount
            closingBcAmount = closingBcAmount + value.otherBCAmount
            
            ocTotal = ocTotal+ parseFloat(value.otherBCAmount);

        });
        
        console.log("OC Total  ::"+ocTotal);

        angular.forEach($scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

            if(value.agentTCCollectionAmount == "" || value.agentTCCollectionAmount == undefined || value.agentTCCollectionAmount == null || value.agentTCCollectionAmount == NaN){
                value.agentTCCollectionAmount = 0;
            }
            
            if(value.agentBCCollectionAmount == "" || value.agentBCCollectionAmount == undefined || value.agentBCCollectionAmount == null || value.agentBCCollectionAmount == NaN){
                value.agentBCCollectionAmount = 0;
            }
            
            
            closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
            closingBcAmount = closingBcAmount - value.agentBCCollectionAmount
            
            fcTotal = fcTotal+ parseFloat(value.agentBCCollectionAmount);

        });
        console.log("Freight Total  ::"+fcTotal);
        
        
angular.forEach($scope.mdaAccounting.lOverDueFreightList, function(value, key) {
            
            if(value.remitReceivedTCAmount == "" || value.remitReceivedTCAmount == undefined || value.remitReceivedTCAmount == null || value.remitReceivedTCAmount == NaN){
                value.remitReceivedTCAmount = 0;
            }
            
            if(value.remitReceivedBCAmount == "" || value.remitReceivedBCAmount == undefined || value.remitReceivedBCAmount == null || value.remitReceivedBCAmount == NaN){
                value.remitReceivedBCAmount = 0;
            }

            closingTcAmount = closingTcAmount - parseFloat(value.remitReceivedTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.remitReceivedBCAmount)
            
            ofcmTotal = ofcmTotal + parseFloat(value.remitReceivedBCAmount);

        });
        console.log("RR Total  ::"+rrTotal);
        
        angular.forEach($scope.mdaAccounting.lSetOffList, function(value, key) {
            
            if(value.setOffTCAmount == "" || value.setOffTCAmount == undefined || value.setOffTCAmount == null || value.setOffTCAmount == NaN){
                value.setOffTCAmount = 0;
            }
            
            if(value.setOffBCAmount == "" || value.setOffBCAmount == undefined || value.setOffBCAmount == null || value.setOffBCAmount == NaN){
                value.setOffBCAmount = 0;
            }

            closingTcAmount = closingTcAmount - parseFloat(value.setOffTCAmount)
            closingBcAmount = closingBcAmount - parseFloat(value.setOffBCAmount)
            
            setOffTotal = setOffTotal + parseFloat(value.setOffBCAmount);

        });
        console.log("SET OFF Total  ::"+setOffTotal);

        $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
        $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal
        
        $scope.mdaAccounting.closingTcAmount = $scope.mdaAccounting.closingTcAmount - $scope.mdaAccounting.exgAmountTC
        $scope.mdaAccounting.closingBcAmount = $scope.mdaAccounting.closingBcAmount - $scope.mdaAccounting.exgAmount

        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)
            
        console.log("closingTcAmount  ::"+$scope.mdaAccounting.closingTcAmount);
        console.log("closingBcAmount  ::"+$scope.mdaAccounting.closingBcAmount);
        
       // $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);
        
        console.log("SaveclosingBcAmount  ::"+$scope.mdaAccounting.closingBcAmount,$scope.mdaAccounting.closingTcAmount);

    }
    
    var preMSAClosingBC = 0,preMSAClosingTC = 0;
    $scope.getMDADetailsForOpening = function() {
        
       var month =  $scope.month;
       var year = $scope.year;
       
       if(year == 2018){
           
           if (month - 5 == 0) {
               month = month;
               year = year;
           } else if( month - 1 == 0){
               month = 12;
               year = year - 1;
           } else {
               month = month - 1;
               year = year;
           }
           
       }else{
           
           if( month - 1 == 0){
               month = 12;
               year = year - 1;
           } else {
               month = month - 1;
               year = year;
           }
       }
       
       
       
        

        $http.get('app/mdaaccounting/getMDADetails?agent=' + $scope.agent + '&month=' + month + '&year=' + year + '&companyCode=' + $scope.companyCode).success(function(data) {
            $scope.mdaAccounting = data;
            console.log("edit data 1")
            console.log($scope.mdaAccounting)
            $scope.mdaAccounting.userAgent = data.userAgent;
            $scope.mdaAccounting.userId = data.userID;

            $scope.mdaAcc.openingBcBal = $scope.mdaAccounting.bcAmountOpenBal;

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
            $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + month + '&year=' +  year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                    debugger;
                    $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                    console.log("edit data 2")
                    console.log($scope.rowCollection)
                    if (data.lMdaMonthlyList.length > 0) {
                        $scope.mdaAccounting.month = $scope.month;
                        $scope.mdaAccounting.year = $scope.year;

                        angular.forEach(data.lMdaMonthlyList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            daTotalTcAmount = daTotalTcAmount + value.tcAmount
                            daTotalBcAmount = daTotalBcAmount + value.bcAmount

                        });

                    }
                    $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                    $scope.remittancesOpenBalbc =data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBalbc;
                    
                    $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                    $scope.exgGainLossTC = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmountTC;
                    $scope.jvNo = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].jvNo;
                    
                    if($scope.submitStatus!='Submitted'){
                    $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                    $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                    $scope.mdaAccounting.jvNo = $scope.jvNo;
                    }

                    data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                    data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                    $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                   // $scope.mdaAccounting.postPonedList = data.postPonedList;
                    
                    if($scope.mdaAccounting.month ==5 &&  $scope.mdaAccounting.year == 2018){
                        closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                        $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                        
                        $scope.mdaAccounting.closingBcAmount =0;
                        $scope.mdaAccounting.closingTcAmount =0;
                    }else{
                        closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                        $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                        $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)
                        
                        $scope.mdaAccounting.closingBcAmount =0;
                        $scope.mdaAccounting.closingTcAmount =0;
                    }

                    closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                    closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                    $scope.mdaAccounting.closingTcAmount = closingTcAmount
                    $scope.mdaAccounting.closingBcAmount = closingBcAmount

                    $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                    $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)


                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }

            
            // ADDED BY SUGAND FOR POSTPONED LIST  
            
            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
                $http.get('app/mdaaccounting/getPostponedList?agent=' + $scope.agent + '&month=' + month + '&year=' +  year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    debugger;
                    
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.postPonedList)) {
                        
                        if (data.postPonedList.length > 0) {
                            //$scope.mdaAccounting.month = $scope.month;
                            //$scope.mdaAccounting.year = $scope.year;

                            angular.forEach(data.postPonedList, function(value, key) {

                                closingTcAmount = closingTcAmount + value.tcAmount
                                closingBcAmount = closingBcAmount + value.bcAmount

                                ppTotalTcAmount = ppTotalTcAmount + value.tcAmount
                                ppTotalBcAmount = ppTotalBcAmount + value.bcAmount

                            });

                        }
                        //$scope.remittancesOpenBal = data.lMdaMonthlyList[data.postPonedList.length - 1].remittancesOpenBal;
                        //$scope.remittancesOpenBalbc =data.lMdaMonthlyList[data.postPonedList.length - 1].remittancesOpenBalbc;
                        
                       
                        $scope.mdaAccounting.postPonedList = data.postPonedList;
                        
                        

                        closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                        closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                        $scope.mdaAccounting.closingTcAmount = closingTcAmount
                        $scope.mdaAccounting.closingBcAmount = closingBcAmount

                        $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                        $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)


                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                }
            
            //

            preMSAClosingTC = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2);
            preMSAClosingBC = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2);


        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.getMDADetails = function() {
	logger.clearNew();
debugger
        $http.get('app/mdaaccounting/getMDADetails?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            $scope.mdaAccounting = data;
            console.log("edit data 1")
            console.log($scope.mdaAccounting)
            $scope.mdaAccounting.userAgent = data.userAgent;
            $scope.mdaAccounting.userId = data.userID;
            
            console.log("Prem "+$scope.year);

          //  $scope.getMDADetailsForOpening(); 
            
          //  $scope.mdaAccounting.bcAmountOpenBal = preMSAClosingBC;
                
          //  $scope.mdaAccounting.tcAmountOpenBal = preMSAClosingTC;
            
            $scope.mdaAcc.openingBcBal = $scope.mdaAccounting.bcAmountOpenBal;

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                
            $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                    debugger;
                    $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                    console.log("edit data 2")
                    console.log($scope.rowCollection)
                    if (data.lMdaMonthlyList.length > 0) {
                        
                        if((data.lMdaMonthlyList[0].month != 0) && (data.lMdaMonthlyList[0].year !=0)){
                            $scope.mdaAccounting.month = $scope.month;
                            $scope.mdaAccounting.year =  $scope.year;   
                        }else{
                            $scope.mdaAccounting.month = $scope.month;
                            $scope.mdaAccounting.year = $scope.year;
                        }
                        

                        angular.forEach(data.lMdaMonthlyList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            daTotalTcAmount = daTotalTcAmount + value.tcAmount
                            daTotalBcAmount = daTotalBcAmount + value.bcAmount

                        });
                        
                        ppTotalTcAmount = 0; ppTotalBcAmount = 0;
                        angular.forEach(data.postPonedList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            ppTotalTcAmount = ppTotalTcAmount + value.tcAmount
                            ppTotalBcAmount = ppTotalBcAmount + value.bcAmount

                        });
                        
                        // $scope.mdaAccounting.closingTcAmount =
                        // closingTcAmount +
                        // $scope.mdaAccounting.tcAmountOpenBal
                        // $scope.mdaAccounting.closingBcAmount =
                        // closingBcAmount +
                        // $scope.mdaAccounting.bcAmountOpenBal
                        //                                  
                        // parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                        // $scope.mdaAccounting.closingBcAmount=
                        // parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    }
                    $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                    $scope.remittancesOpenBalbc =data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBalbc;
                    
                    $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                    $scope.exgGainLossTC = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmountTC;
                    $scope.jvNo = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].jvNo;
                    
                    
                    if($scope.submitStatus!='Submitted'){
                        $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                        $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                        $scope.mdaAccounting.jvNo = $scope.jvNo;
                    }
                    
                    
                    

                    data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                    data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                    $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                    //$scope.mdaAccounting.postPonedList = data.postPonedList;
                    // $scope.mdaAccounting.lOtherCostList =data.lOtherCostList;

                    // //
                    
                    if($scope.mdaAccounting.month ==5 && $scope.mdaAccounting.year == 2018){
                        closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                       // $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                      //  $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                        }else{
                            closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                          //  $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                           // $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)
                        }

                    closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                    closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                    $scope.mdaAccounting.closingTcAmount = closingTcAmount
                    $scope.mdaAccounting.closingBcAmount = closingBcAmount

                    $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                    $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    $scope.mdaAccounting.daTotalTcAmount = parseFloat(daTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.daTotalBcAmount = parseFloat(daTotalBcAmount).toFixed(2);
                    
                    $scope.mdaAccounting.ppTotalTcAmount = parseFloat(ppTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.ppTotalBcAmount = parseFloat(ppTotalBcAmount).toFixed(2);
                    
                    $scope.calculateTotalClosingTcBcAmount();

                }
               
         $http.get('app/mdaaccounting/getMatchTcBc?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
             if(data.success == true){
                 if(data.lMdaList[0].tcAmount==$scope.remittancesOpenBal){
                     $scope.remittancesOpenBal
                 }else{
                     $scope.remittancesOpenBal=0;
                     logger.logErrorNew("Closing Balance Not Matched"); 
                 }
                 
                 if(data.lMdaList[0].bcAmount==$scope.remittancesOpenBalbc){
                     $scope.remittancesOpenBalbc
                 }else{
                     $scope.remittancesOpenBalbc=0;
                     logger.logErrorNew("Closing Balance Not Matched"); 
                 }
             }
         })
                
			$scope.btnDisabled = false;
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
				$scope.btnDisabled = false;
            });
            
           
            
            
            // ADDED BY SUGAND 
            

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                
            $http.get('app/mdaaccounting/getPostponedList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.postPonedList)) {
                    debugger;
                   
                   
                    if (data.postPonedList.length > 0) {
                        
                     

                        angular.forEach(data.postPonedList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            ppTotalTcAmount = ppTotalTcAmount + value.tcAmount
                            ppTotalBcAmount = ppTotalBcAmount + value.bcAmount

                        });
                        // $scope.mdaAccounting.closingTcAmount =
                        // closingTcAmount +
                        // $scope.mdaAccounting.tcAmountOpenBal
                        // $scope.mdaAccounting.closingBcAmount =
                        // closingBcAmount +
                        // $scope.mdaAccounting.bcAmountOpenBal
                        //                                  
                        // parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                        // $scope.mdaAccounting.closingBcAmount=
                        // parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    }
                    $scope.remittancesOpenBal = data.postPonedList[data.postPonedList.length - 1].remittancesOpenBal;
                    $scope.remittancesOpenBalbc =data.postPonedList[data.postPonedList.length - 1].remittancesOpenBalbc;
                    
                    $scope.exgGainLoss = data.postPonedList[data.postPonedList.length - 1].exgAmount;
                    $scope.exgGainLossTC = data.postPonedList[data.postPonedList.length - 1].exgAmountTC;
                    
                    
                    if($scope.submitStatus!='Submitted'){
                        $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                        $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                    }
                    
                    
                    

                
                    $scope.mdaAccounting.postPonedList = data.postPonedList;
                    //$scope.mdaAccounting.postPonedList = data.postPonedList;
                    // $scope.mdaAccounting.lOtherCostList =data.lOtherCostList;

                    // //
                    
                    if($scope.mdaAccounting.month ==5 && $scope.mdaAccounting.year == 2018){
                        closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                       // $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                      //  $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                        }else{
                            closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                          //  $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                           // $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)
                        }

                    closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                    closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                    $scope.mdaAccounting.closingTcAmount = closingTcAmount
                    $scope.mdaAccounting.closingBcAmount = closingBcAmount

                    $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                    $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    $scope.mdaAccounting.ppTotalTcAmount = parseFloat(ppTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.ppTotalBcAmount = parseFloat(ppTotalBcAmount).toFixed(2);
                    
                    $scope.calculateTotalClosingTcBcAmount();

                }
               
//         $http.get('app/mdaaccounting/getMatchTcBc?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
//             if(data.success == true){
//                 if(data.lMdaList[0].tcAmount==$scope.remittancesOpenBal){
//                     $scope.remittancesOpenBal
//                 }else{
//                     $scope.remittancesOpenBal=0;
//                     logger.logError("Closing Balance Not Matched"); 
//                 }
//                 
//                 if(data.lMdaList[0].bcAmount==$scope.remittancesOpenBalbc){
//                     $scope.remittancesOpenBalbc
//                 }else{
//                     $scope.remittancesOpenBalbc=0;
//                     logger.logError("Closing Balance Not Matched"); 
//                 }
//             }
//         })
                

                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
            
            // END
            
            
             
// ADDED BY SUGAND - GFSTKT1611202253
            

            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                
            $http.get('app/mdaaccounting/getRejectedDAList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.rejectedDAList)) {
                    debugger;
                   
                   
                    if (data.rejectedDAList.length > 0) {
                        
                     

                        angular.forEach(data.rejectedDAList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.tcAmount
                            closingBcAmount = closingBcAmount + value.bcAmount

                            rdaTotalTcAmount = rdaTotalTcAmount + value.tcAmount
                            rdaTotalBcAmount = rdaTotalBcAmount + value.bcAmount

                        });
                       

                    }
                    $scope.remittancesOpenBal = data.rejectedDAList[data.rejectedDAList.length - 1].remittancesOpenBal;
                    $scope.remittancesOpenBalbc =data.rejectedDAList[data.rejectedDAList.length - 1].remittancesOpenBalbc;
                    
                    $scope.exgGainLoss = data.rejectedDAList[data.rejectedDAList.length - 1].exgAmount;
                    $scope.exgGainLossTC = data.rejectedDAList[data.rejectedDAList.length - 1].exgAmountTC;
                    
                    
                    if($scope.submitStatus!='Submitted'){
                        $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                        $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                    }
                    
                    
                    

                
                    $scope.mdaAccounting.rejectedDAList = data.rejectedDAList;
                    

                    // //
                    
                    if($scope.mdaAccounting.month ==5 && $scope.mdaAccounting.year == 2018){
                        closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                        closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)

                       // $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.mdaAccounting.tcAmountOpenBal)
                      //  $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.mdaAccounting.bcAmountOpenBal)
                        }else{
                            closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                            closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)

                          //  $scope.mdaAccounting.closingTcAmount = closingTcAmount + ($scope.remittancesOpenBal)
                           // $scope.mdaAccounting.closingBcAmount = closingBcAmount + ($scope.remittancesOpenBalbc)
                        }

                    //closingBcAmount = closingBcAmount - $scope.mdaAccounting.exgAmount;
                    //closingTcAmount = closingTcAmount - $scope.mdaAccounting.exgAmountTC;
                    $scope.mdaAccounting.closingTcAmount = closingTcAmount
                    $scope.mdaAccounting.closingBcAmount = closingBcAmount

                    $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                    $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                    $scope.mdaAccounting.rdaTotalTcAmount = parseFloat(rdaTotalTcAmount).toFixed(2);
                    $scope.mdaAccounting.rdaTotalBcAmount = parseFloat(rdaTotalBcAmount).toFixed(2);
                    
                    $scope.calculateTotalClosingTcBcAmount();

                }
               
//         $http.get('app/mdaaccounting/getMatchTcBc?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
//             if(data.success == true){
//                 if(data.lMdaList[0].tcAmount==$scope.remittancesOpenBal){
//                     $scope.remittancesOpenBal
//                 }else{
//                     $scope.remittancesOpenBal=0;
//                     logger.logError("Closing Balance Not Matched"); 
//                 }
//                 
//                 if(data.lMdaList[0].bcAmount==$scope.remittancesOpenBalbc){
//                     $scope.remittancesOpenBalbc
//                 }else{
//                     $scope.remittancesOpenBalbc=0;
//                     logger.logError("Closing Balance Not Matched"); 
//                 }
//             }
//         })
                

                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
            
            // END
            
            
            
    //        $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);
            
            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
                $http.get('app/mdaaccounting/getUnbudgetCostForAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    debugger;
                    
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.unBudgetedCostList)) {

                      //  $scope.mdaAccounting.lOtherCostList.push(data.unBudgetedCostList);

                        angular.forEach(data.unBudgetedCostList, function(value, key) {
                            
                            $scope.mdaAccounting.lOtherCostList.push(value);
                            console.log('test1');
                            closingTcAmount = closingTcAmount + value.otherTCAmount
                            closingBcAmount = closingBcAmount + value.otherBCAmount

                            otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount
                            otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount

                        });
                       /* $scope.mdaAccounting.closingTcAmount = closingTcAmount
                        $scope.mdaAccounting.closingBcAmount = closingBcAmount*/
                        parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                        parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                        $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                        $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);

                    }
                    
                })
                }
                
         

                if($scope.submitStatus!='Pending'){
                    
                    angular.forEach(data.lRemittancePaidList, function(value, key) {

                        closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                        closingBcAmount = closingBcAmount + value.remitPaidBCAmount

                        remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                        remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                    });   
                    
                    remittanceReciTotalTcAmount=0; remittanceReciTotalBcAmount=0;
            angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                closingBcAmount = closingBcAmount - value.remitReceivedBCAmount

                remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount

            });
            
           
                }else{
                    
                    
                 /*   angular.forEach(data.lRemittancePaidList, function(value, key) {

                        closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                        closingBcAmount = closingBcAmount + value.remitPaidBCAmount

                        remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                        remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                    });*/
                    
                  //  $scope.templist= $scope.loadRemittancePaidNew();
                    
                    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                        
                        $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                           
                            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                                console.log("firts list on edit")
                                console.log(data.lAgentCollectionList);
                                $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
                               // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                                //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                                var odAmountBc = 0, odAmountTc = 0;
                                angular.forEach(data.lOtherdebitslist, function(value, key) {

                                    odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                                    odAmountTc = odAmountTc + value.otherdebitsTCAmount;
                                    
                                    closingTcAmount = closingTcAmount + odAmountTc;
                                    closingBcAmount = closingBcAmount + odAmountBc;
                                    
                                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                                });

                              
                                $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
                                $scope.calculateTotalClosingTcBcAmount();
                                
                                

                            }
                            
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                    }
                    
                    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                    
                    $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                        
                        if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                            console.log("firts list on edit")
                            console.log(data.lAgentCollectionList);
                            $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                            $scope.templist= data.lRemittancePaidList;

                            var rpAmountBc = 0, rpAmountTc = 0;
                            angular.forEach(data.lRemittancePaidList, function(value, key) {

                                rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                                rpAmountTc = rpAmountTc + value.remitPaidTCAmount;
                                
                               /* closingTcAmount = closingTcAmount + value.remitPaidTCAmount
                                closingBcAmount = closingBcAmount + value.remitPaidBCAmount*/

                                remittancePaidTotalTcAmount = remittancePaidTotalTcAmount + value.remitPaidTCAmount
                                remittancePaidTotalBcAmount = remittancePaidTotalBcAmount + value.remitPaidBCAmount

                            });
                            
                            $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
                            $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

                          

                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    }
                    
           // COMMENTED BY SUGAND RR
                    
                    if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                    
                    $http.get('app/mdaaccounting/getRemittanceReceivedList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                        
                        if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittanceReceivedList)) {
                            console.log("firts list on edit")
                            console.log(data.lRemittanceReceivedList);
                            $scope.mdaAccounting.lRemittanceReceivedList = data.lRemittanceReceivedList;

                            var rpAmountBc = 0, rpAmountTc = 0;
                            remittanceReciTotalTcAmount = 0; remittanceReciTotalBcAmount = 0; 
                            angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                                rpAmountBc = rpAmountBc - value.remitReceivedBCAmount;
                                rpAmountTc = rpAmountTc - value.remitReceivedTCAmount;

                                
                                remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                                remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount
                            });

                          
                            
                            
                            $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
                            $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);
                            
                          

                        }
                        
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    }
                    
                    remittanceReciTotalTcAmount = 0; remittanceReciTotalBcAmount = 0;
                    angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                        closingTcAmount = closingTcAmount - value.remitReceivedTCAmount
                        closingBcAmount = closingBcAmount - value.remitReceivedBCAmount

                        remittanceReciTotalTcAmount = remittanceReciTotalTcAmount + value.remitReceivedTCAmount
                        remittanceReciTotalBcAmount = remittanceReciTotalBcAmount + value.remitReceivedBCAmount

                    }); 
                    
                    // ADDED BY SUGAND FOR OVERDUE FREIGHT COLLECTION MADE
                    
                    $scope.loadOverDue = function(){
                        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                            
                            $http.get('app/mdaaccounting/getOverDueFreightCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                                
                                if (data.success == true && !utilsService.isUndefinedOrNull(data.lOverDueFreightList)) {
                                    console.log("firts list on edit")
                                    console.log(data.lOverDueFreightList);
                                    $scope.mdaAccounting.lOverDueFreightList = data.lOverDueFreightList;
                                    $scope.mdaAccounting.supplierName = data.lOverDueFreightList[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                                    $scope.mdaAccounting.monthOfYear = data.lOverDueFreightList[0].monthOfYear;
                                    
                                    
                    //////
                                    
                                    
                                    
                                    angular.forEach(data.lOverDueFreightList, function(value, key) {
                                        
                                        closingTcAmount = closingTcAmount - value.remitReceivedTCAmount;
                                        closingBcAmount = closingBcAmount - value.remitReceivedBCAmount;

                                        overduefreightModeTotalTcAmount = overduefreightModeTotalTcAmount + value.remitReceivedTCAmount;
                                        overduefreightModeTotalBcAmount = overduefreightModeTotalBcAmount + value.remitReceivedBCAmount;

                                    });

                                   
                                    
                                    //$scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                                   // $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                                    $scope.mdaAccounting.overduefreightModeTotalTcAmount = parseFloat(overduefreightModeTotalTcAmount).toFixed(2);
                                    $scope.mdaAccounting.overduefreightModeTotalBcAmount = parseFloat(overduefreightModeTotalBcAmount).toFixed(2);
                                   

                                }
                                
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                            }
                        
                        
                        
                    }
                    
                    $scope.loadSetOff = function(){
                        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
                            
                            $http.get('app/mdaaccounting/getSetOffList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                                
                                if (data.success == true && !utilsService.isUndefinedOrNull(data.lSetOffList)) {
                                    console.log("firts list on edit")
                                    console.log(data.lSetOffList);
                                    $scope.mdaAccounting.lSetOffList = data.lSetOffList;
                                    
                                    
                    //////
                                    
                                    angular.forEach(data.lSetOffList, function(value, key) {

                                        setOffTCAmount = setOffTCAmount + value.setOffTCAmount;
                                        setOffBCAmount = setOffBCAmount + value.setOffBCAmount;

                                    });

                                    closingTcAmount = closingTcAmount - setOffTCAmount;
                                    closingBcAmount = closingBcAmount - setOffBCAmount;
                                    
                                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                                    $scope.mdaAccounting.setOffTCAmount = parseFloat(setOffTCAmount).toFixed(2);
                                    $scope.mdaAccounting.setOffBCAmount = parseFloat(setOffBCAmount).toFixed(2);
                                   
                                    $scope.calculateTotalClosingTcBcAmount()
                                }
                                
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                            }
                    }
                    
                    
                    
                    // END
                    
                    
                }

            if($scope.submitStatus=='Pending'){
                
                if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                        && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                        && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                        && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){
                
                $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                        debugger;
                        console.log("edit");
                        console.log($scope.mdaAccounting);
                        console.log(data.lAgentCollectionList);
                        $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                        
                         angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                            closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                            closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                            freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                            freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                        });
                         
                         
                         $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                         $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);

                         setTimeout(function () {
                             $scope.loadOverDue();  
                             $scope.loadSetOff();
                         }, 7000);
                         
                    }else{
                        setTimeout(function () {
                            $scope.loadOverDue();  
                            $scope.loadSetOff();
                        }, 7000);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
               
                }
                
            }
            
            
            // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
            
            if($scope.submitStatus=='Pending'){
                
                if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'
                        && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                        && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
                
                $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
                    if (!utilsService.isUndefinedOrNull(data.lAgencyMonitoringFeeList)) {
                        debugger;
                        console.log("edit");
                        console.log($scope.mdaAccounting);
                        console.log(data.lAgencyMonitoringFeeList);
                        $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList;
                        
                         angular.forEach( $scope.mdaAccounting.lAgencyMonitoringFeeList, function(value, key) {

                            closingTcAmount = closingTcAmount + value.totalAmount
                            closingBcAmount = closingBcAmount + value.totalAmount

                            agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount
                            agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount

                        });
                         
                         
                         $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
                         $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);

                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
               
                }
                
           }else{
            
            angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {

                closingTcAmount = closingTcAmount + value.agencyMonitoringTCAmount
                closingBcAmount = closingBcAmount + value.agencyMonitoringBCAmount
                
                agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.agencyMonitoringTCAmount
                agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.agencyMonitoringBCAmount

            });
            
           }
            
            // END
            
             // END 
                
                
               
                if ($scope.agent!=null && $scope.agent!='' && $scope.agent!=undefined
                        && $scope.month!=null && $scope.month!='' && $scope.month!=undefined
                        && $scope.year!=null && $scope.year!='' && $scope.year!=undefined
                        && $scope.companyCode!=null && $scope.companyCode!='' && $scope.companyCode!=undefined){
                $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data.success == true ) {
                        debugger;
                        console.log("Prem other credit");
                        console.log($scope.mdaAccounting);
                        console.log(data.lOtherCreditList);
       //                 $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList)
                        console.log('Prem ' + $scope.mdaAccounting.lOtherCreditlist);
                   //     $scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                        
                        /*var ocrAmountBc = 0, ocrAmountTc = 0;
                        angular.forEach(data.lOtherCreditList, function(value, key) {

                            ocrAmountBc = ocrAmountBc - value.otherCreditsBCAmount;
                            ocrAmountTc = ocrAmountTc - value.otherCreditsTCAmount;

                        });

                        closingTcAmount = closingTcAmount + ocrAmountTc;
                        closingBcAmount = closingBcAmount + ocrAmountBc;*/
                        
                        //console.log("Size of other credit=>"+data.lOtherCreditList.length);
                      //  $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                        
                        for(var i = 0; i<data.lOtherCreditList.length; i++){
                            var table = {};
                            table = {
                                type : 'OCR',
                                otherCreditsDescrption : data.lOtherCreditList[i].otherCreditsDescrption,
                                exchangeRate : data.lOtherCreditList[i].exchangeRate,
                                otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                                otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount,
                                file : data.lOtherCreditList[i].file
                            }
                            $scope.mdaAccounting.lOtherCreditlist.push(table);
                        }
                        
                        angular.forEach( $scope.mdaAccounting.lOtherCreditlist, function(value, key) {

                            closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                            closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                            otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                            otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                        });
                         
                        
                         $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                         $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2); 
                        
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                }
                
             }
            
            else{

            angular.forEach(data.lAgentsCollectionMade, function(value, key) {

                closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                closingBcAmount = closingBcAmount - value.agentBCCollectionAmount
                

                freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                /*freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount*/

            });
            
            
            angular.forEach(data.lOtherCreditlist, function(value, key) {

                closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

            });
            
            }
            
            
            angular.forEach(data.lOtherdebitslist, function(value, key) {

                closingTcAmount = closingTcAmount + value.otherdebitsTCAmount;
                closingBcAmount = closingBcAmount + value.otherdebitsBCAmount;

                otherdebitsTotalTcAmount = otherdebitsTotalTcAmount + value.otherdebitsTCAmount
                otherdebitsTotalBcAmount = otherdebitsTotalBcAmount + value.otherdebitsBCAmount

            });
            
            

            /*angular.forEach(data.lOtherCreditlist, function(value, key) {

                closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

            });*/

            angular.forEach(data.lOtherCostList, function(value, key) {

                closingTcAmount = closingTcAmount + value.otherTCAmount
                closingBcAmount = closingBcAmount + value.otherBCAmount

                otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount
                otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount

            });

           // $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
           // $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)
            $scope.calculateTotalClosingTcBcAmount();
    //        $scope.saveCLosingBalance($scope.mdaAccounting.closingTcAmount,$scope.mdaAccounting.closingBcAmount);
            //

            $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);
            
            $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(remittancePaidTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(remittancePaidTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(remittanceReciTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(remittanceReciTotalBcAmount).toFixed(2);

            $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
            $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
            
            if($scope.submitStatus!='Pending'){
                $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);
                
                $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(otherdebitsTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(otherdebitsTotalBcAmount).toFixed(2);

                
                /*$scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);*/
                }

            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.exportExcel = function() { //work
       
        $scope.mdaAccounting.submitstatus = $scope.submitStatus;

      /*  $http.post('app/mdaaccounting/updateMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {*/
                $http.get('app/mdaaccounting/exportExcel?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                    if (data) {
                        debugger;
                        $("#MDAExport").bind('click', function() {
                        });
                        $('#MDAExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else {
                        logger.logSuccess("Failed to export");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
           /* } 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/

        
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

    $scope.getMDADetails();

    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : $scope.agent
        });
    }
    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }
    
    $rootScope.uploadDocument = function(element,
                                        index) {
                                        
                                    console.log(element.files[0]);
                                    $scope.files.push(element.files[0]);
                                    $scope.mdaAccounting.lOtherCreditlist[index].file = element.files[0].name;
                                }
    
    // ADDED BY SUNDAR FOR DEBIT ROW UPLOAD
    
    $rootScope.uploadDocumentForDebit = function(element,index) {
            
        console.log(element.files[0]);
        $scope.files.push(element.files[0]);
        $scope.mdaAccounting.lOtherdebitslist[index].file = element.files[0].name;
        
    }
    
    // END
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING SPLITUP
    $scope.rowCollectionsplit1 = [];
    $scope.showSplitPopupForAgencyMonitoring = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/agencyMonitoringDialog',
            controller : $controller('agencyMonitoringFeeCtrl', {
                    $scope : $scope,
                    row : row,
                }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit1 = row.SplitupNew;
     }
    
    // END
	$scope.isUpdatingMda = false; 
    $scope.updateMda = function() {
	logger.clearNew();
	$scope.isUpdatingMda = true; 
        console.log($scope.mdaAccounting);
        $http.post('app/mdaaccounting/updateMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
            $scope.uploadfiles();
            $scope.uploadfilesfordebit();
                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                    agentCode : $scope.agent
                });
                logger.logSuccess("MDA Updated successfully");
            } else {
                logger.logErrorNew("Unable to save. Please try again");
            }
            $scope.isUpdatingMda = false; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.isUpdatingMda = false; 
        });
    }
    
    
    $scope.uploadfiles = function(){
    var fileExtension;

                                        var frmData = new FormData();

                                        if ($scope.files != undefined
                                                && $scope.files!=null && $scope.files!='' && $scope.files.length>0) {
                                            
                                            
                                            for(var i=0;i<$scope.files.length;i++){
                                            if($scope.files[i]!=undefined){
                                            var imgfile =  $scope.files[i];

                                            fileExtension = imgfile.name;
                                            
                                            frmData
                                                    .append(
                                                            "file",
                                                            imgfile);
                                            }
                                            
                                            }

                                            
                                            var fName = [];
                                            fName = fileExtension.toLowerCase()
                                                    .split(".");

                                            if (fName[fName.length - 1] == "jpg"
                                                    || fName[fName.length - 1] == "png"
                                                    || fName[fName.length - 1] == "jpeg"
                                                    || fName[fName.length - 1] == "exif"
                                                    || fName[fName.length - 1] == "tiff"
                                                    || fName[fName.length - 1] == "gif"
                                                    || fName[fName.length - 1] == "bmp"
                                                    || fName[fName.length - 1] == "ppm"
                                                    || fName[fName.length - 1] == "pgm"
                                                    || fName[fName.length - 1] == "pbm"
                                                    || fName[fName.length - 1] == "pdf"
                                                    || fName[fName.length - 1] == "xlsx"
                                                    || fName[fName.length - 1] == "Pdf") {

                                            } else {
                                                logger
                                                        .logError("Please Choose a Image or Valid Image");
                                            }


                                            

                                                debugger;
                                                $
                                                        .ajax({
                                                            type : "POST",
                                                            url : "app/mdaaccounting/uploadOtherCreditsFiles",
                                                            data : frmData,
                                                            contentType : false,
                                                            processData : false,
                                                            success : function(
                                                                    result) {
                                                                debugger;
                                                                console
                                                                        .log(result)
                                                                if (result.success) {
                                                                    
                    
                                                                } else {
                                                                    logger
                                                                            .logError("Fail to Upload");
                                                                }
                                                            }
                                                        });

                                        } else {
                                            /*logger
                                                    .logError("Please Upload files");*/
                                        }
    
    }
    
    // ADDED BY SUNDAR FOR UPLOAD DEBIT FILES
    
    $scope.uploadfilesfordebit = function(){
		logger.clearNew();
        var fileExtension;
        var frmData = new FormData();
        if ($scope.files != undefined && $scope.files!=null && $scope.files!='' && $scope.files.length>0) {
            for(var i=0;i<$scope.files.length;i++){
               if($scope.files[i]!=undefined){
                  var imgfile =  $scope.files[i];
                    fileExtension = imgfile.name;
                    frmData.append("file",imgfile);
               }
            }
            var fName = [];
            fName = fileExtension.toLowerCase().split(".");
            if (fName[fName.length - 1] == "jpg" || fName[fName.length - 1] == "png" || fName[fName.length - 1] == "jpeg" || fName[fName.length - 1] == "exif"
                 || fName[fName.length - 1] == "tiff" || fName[fName.length - 1] == "gif" || fName[fName.length - 1] == "bmp" || fName[fName.length - 1] == "ppm"
                 || fName[fName.length - 1] == "pgm" || fName[fName.length - 1] == "pbm" || fName[fName.length - 1] == "pdf" || fName[fName.length - 1] == "Pdf" || fName[fName.length - 1] == "xlsx") {
           } else {
             logger.logErrorNew("Please Choose a Image or Valid Image");
           }
           debugger;
           $.ajax({type : "POST",
                   url : "app/mdaaccounting/uploadOtherDebitsFiles",
                   data : frmData,
                   contentType : false,
                   processData : false,
                   success : function(result) {
                         debugger;
                         console.log(result)
                         if (result.success) {} 
                         else {
                          logger.logErrorNew("Fail to Upload");
                         }
                   }
           });
          } else {}
        
     }
    
    // END
	$scope.isSubmittingMda = false;
    $scope.updateSubmitMda = function(mdaAccounting) {
	$scope.isSubmittingMda = true;
        logger.clearNew();
        var flag1 = false;
var isInvalid = true;
var isInvalidOtherCredits = true;
        
        // ADDED BY SUGAND TO CHECK ALL DA SUBMISSION CONDITION
        
        if(mdaAccounting.lMdaMonthlyList != null && mdaAccounting.lMdaMonthlyList != undefined && mdaAccounting.lMdaMonthlyList != ""){
            for(var i = 0; i<mdaAccounting.lMdaMonthlyList.length; i++){
                if(mdaAccounting.lMdaMonthlyList[i].status=='Draft' || mdaAccounting.lMdaMonthlyList[i].status=='Pending'){
                    flag1 = true;
                    break;
                }
           }
        }
        
//        if(mdaAccounting.postPonedList != null && mdaAccounting.postPonedList != undefined && mdaAccounting.postPonedList != ""){
//            for(var i = 0; i<mdaAccounting.postPonedList.length; i++){
//                if(mdaAccounting.postPonedList[i].status=='Draft' || mdaAccounting.postPonedList[i].status=='Pending'){
//                    flag1 = true;
//                    break;
//                }
//           }
//        }
        
        // ADDED BY SUGAND TO CHECK ALL REJECTED DA SUBMISSION CONDITION
        
        if(mdaAccounting.rejectedDAList != null && mdaAccounting.rejectedDAList != undefined && mdaAccounting.rejectedDAList != ""){
            for(var i = 0; i<mdaAccounting.rejectedDAList.length; i++){
                if(mdaAccounting.rejectedDAList[i].status=='Draft' || mdaAccounting.rejectedDAList[i].status=='Pending'){
                    flag1 = true;
                    break;
                }
           }
        }
        
        for(var j=0 ; j<$scope.mdaAccounting.lOtherdebitslist.length ; j++){
            if($scope.mdaAccounting.lOtherdebitslist[j].file!=null && $scope.mdaAccounting.lOtherdebitslist[j].file!="" && $scope.mdaAccounting.lOtherdebitslist[j].file!=undefined){
                isInvalid = false;
            }else{
                isInvalid = true;
                break;
            }
        }
        
        if($scope.mdaAccounting.lOtherdebitslist.length==0){
            isInvalid = false;
        }
        
        // ADDED BY SUGAND
        for(var j=0 ; j<$scope.mdaAccounting.lOtherCreditlist.length ; j++){
            if($scope.mdaAccounting.lOtherCreditlist[j].file!=null && $scope.mdaAccounting.lOtherCreditlist[j].file!="" && $scope.mdaAccounting.lOtherCreditlist[j].file!=undefined){
                isInvalidOtherCredits = false;
            }else{
                isInvalidOtherCredits = true;
                break;
            }
        }
        
        
        
        if($scope.mdaAccounting.lOtherCreditlist.length==0){
            isInvalidOtherCredits = false;
        }
        
        
        // END
        if(!isInvalidOtherCredits){
        if(!isInvalid){
            if(flag1 == false){
                $http.post('app/mdaaccounting/getApproveMda', $scope.mdaAccounting).success(function(result) {
                    if (result.success) {
                    $http.post('app/mdaaccounting/updateSubmitMda', $scope.mdaAccounting).success(function(result) {
                        if (result.success) {
                        $scope.uploadfiles();
                        $scope.uploadfilesfordebit();
                            $state.go('app.finance.transaction.disbursementaccounting.mda', {
                                agentCode : $scope.agent
                            });
                            logger.logSuccess("MDA Submitted successfully");
                        } else {
                            logger.logErrorNew("Unable to save. Please try again");
                        }
                        $scope.isSubmittingMda = false;
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                        $scope.isSubmittingMda = false;
                    });} else {
                        logger.logErrorNew("Previous month MSA is not Approved.");
                        $scope.isSubmittingMda = false;
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                    $scope.isSubmittingMda = false;
                });
            }else{
                logger.logErrorNew("Entries pending for Approval...");
                $scope.isSubmittingMda = false;
            }
        }else{
            logger.logErrorNew("Attachment is mandatory for Other Debits");
            $scope.isSubmittingMda = false;
        }
        
    }else{
        logger.logErrorNew("Attachment is mandatory for Other Credits");
        $scope.isSubmittingMda = false;
    }
        
        
        
        
    }

    /** LOADING OF DTL TABLES * */
    $scope.loadOtherCostTable = function() {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    
    $scope.loadOtherDebitTable = function() {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0,
            file : ''
        }
      
        $scope.mdaAccounting.lOtherdebitslist.push(table);
       
    }
    
    $scope.loadOtherDebitTable();

    // $scope.loadOtherCostTable();

    $scope.loadRemittancePaidTable = function() {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    // $scope.loadRemittancePaidTable();

    $scope.loadRemittanceReceivedTable = function() {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    // $scope.loadRemittanceReceivedTable();

    $scope.loadAgentCollectionMade = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                /*    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount*/

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    }

  //  $scope.loadAgentCollectionMade();
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
    
    $scope.loadAgencyMonitoringFees = function() {
    
       if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'   
            && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
            && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
        
          $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
            
          console.log(data.lAgencyMonitoringFeeList);
          $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList; 
        
          angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {

            agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount;
            agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount;

          });
        
          $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
          $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
            
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
       }
    }
    
    // END
    
    $scope.loadAgentCollectionMadeNew = function() {

        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){
        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                 angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });
                 
                 
                 $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                 $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    }
    
    $scope.loadOtherDebitsNew = function() {
if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
        
        $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
               // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                var odAmountBc = 0, odAmountTc = 0;
                angular.forEach(data.lOtherdebitslist, function(value, key) {

                    odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                    odAmountTc = odAmountTc + value.otherdebitsTCAmount;
                    
                    closingTcAmount = closingTcAmount + odAmountTc;
                    closingBcAmount = closingBcAmount + odAmountBc;
                    
                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

                });

              
                
                

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
}
    
    $scope.loadRemittancePaidNew = function() {

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                $scope.templist= data.lRemittancePaidList;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                    rpAmountTc = rpAmountTc + value.remitPaidTCAmount;
                    
                   

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
                //$scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                //$scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
      }
    }
    
    /*working
    $scope.loadOtherCredit = function() {

        $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lOtherCreditList);
                //$scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                
                //console.log("Size of other credit=>"+data.lOtherCreditList.length);
              //  $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                
                for(var i = 0; i<data.lOtherCreditList.length; i++){
                    var table = {};
                    table = {
                        type : 'OCR',
                        otherCreditsDescrption : data.lOtherCreditList[i].otherCreditsDescrption,
                        exchangeRate : data.lOtherCreditList[i].exchangeRate,
                        otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                        otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount
                    }
                    $scope.mdaAccounting.lOtherCreditlist.push(table);
                    
                }
                
            //    $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
             //   $scope.calculateTotalClosingTcBcAmount()
                
                angular.forEach(data.lOtherCreditList, function(value, key) {

                    closingTcAmount = closingTcAmount + value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount + value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });

                $scope.mdaAccounting.closingTcAmount = closingTcAmount + $scope.mdaAccounting.tcAmountOpenBal
                $scope.mdaAccounting.closingBcAmount = closingBcAmount + $scope.mdaAccounting.bcAmountOpenBal

                $scope.mdaAccounting.closingTcAmount = parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                $scope.mdaAccounting.closingBcAmount = parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(otherCreditTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(otherCreditTotalBcAmount).toFixed(2);
                
                //$scope.ocTCCalc($scope.mdaAccounting.lOtherCreditlist[i]);
                angular.forEach(data.lOtherCreditlist, function(value, key) {

                    closingTcAmount = closingTcAmount - value.otherCreditsTCAmount
                    closingBcAmount = closingBcAmount - value.otherCreditsBCAmount

                    otherCreditTotalTcAmount = otherCreditTotalTcAmount + value.otherCreditsTCAmount
                    otherCreditTotalBcAmount = otherCreditTotalBcAmount + value.otherCreditsBCAmount

                });
                $scope.mdaAccounting.closingTcAmount = closingTcAmount
                $scope.mdaAccounting.closingBcAmount = closingBcAmount
                parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);
                
                
                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.loadOtherCredit();
    
    */
    
    
    
    
/*    $scope.loadOtherCredit = function() {

        $http.get('app/mdaaccounting/getOtherCreditlist?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherCreditList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lOtherCreditList);
                //$scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditList;
                
                //console.log("Size of other credit=>"+data.lOtherCreditList.length);
              //  $scope.mdaAccounting.lOtherCreditlist.push(data.lOtherCreditList);
                
                for(var i = 0; i<data.lOtherCreditList.length; i++){
                    var table = {};
                    table = {
                        type : 'OCR',
                        otherCreditsDescrption : data.lOtherCreditList[i].otherCreditsDescrption,
                        exchangeRate : data.lOtherCreditList[i].exchangeRate,
                        otherCreditsTCAmount : data.lOtherCreditList[i].otherCreditsTCAmount,
                        otherCreditsBCAmount : data.lOtherCreditList[i].otherCreditsBCAmount
                    }
                    $scope.mdaAccounting.lOtherCreditlist.push(table);
                }
                
                
                
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.loadOtherCredit();*/
    
    
    //Added Unbudget Claim while edit the un submitted MSA - Ubir
    
    console.log("Submit Status ::::::::::::: "+$scope.submitStatus)
    
    if($scope.submitStatus =="Pending"){
       /* $http.get('app/mdaaccounting/getUnbudgetCostForAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode ).success(function(data) {
            debugger;

            if (data.success == true && !utilsService.isUndefinedOrNull(data.unBudgetedCostList)) {

              //  $scope.mdaAccounting.lOtherCostList.push(data.unBudgetedCostList);

                angular.forEach(data.unBudgetedCostList, function(value, key) {
                    console.log('test2');
                    $scope.mdaAccounting.lOtherCostList.push(value);

                    closingTcAmount = closingTcAmount + value.otherTCAmount
                    closingBcAmount = closingBcAmount + value.otherBCAmount

                    otherCostTotalTcAmount = otherCostTotalTcAmount + value.otherTCAmount
                    otherCostTotalBcAmount = otherCostTotalBcAmount + value.otherBCAmount

                });
               // $scope.mdaAccounting.closingTcAmount = closingTcAmount
                //$scope.mdaAccounting.closingBcAmount = closingBcAmount
                parseFloat($scope.mdaAccounting.closingTcAmount).toFixed(2)
                parseFloat($scope.mdaAccounting.closingBcAmount).toFixed(2)

                $scope.mdaAccounting.otherCostTotalTcAmount = parseFloat(otherCostTotalTcAmount).toFixed(2);
                $scope.mdaAccounting.otherCostTotalBcAmount = parseFloat(otherCostTotalBcAmount).toFixed(2);

            }
        })*/
        
        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
            $http.get('app/mdaaccounting/getOtherDebitsList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
               
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lOtherdebitslist)) {
                    console.log("firts list on edit")
                    console.log(data.lAgentCollectionList);
                    $scope.mdaAccounting.lOtherdebitslist = data.lOtherdebitslist;
                   // $scope.mdaAccounting.supplierName =  data.lOtherdebitslist[0].supplierName; // data.lMdaMonthlyList[0].supplierName;
                    //$scope.mdaAccounting.monthOfYear =  data.lOtherdebitslist[0].monthOfYear;

                    var odAmountBc = 0, odAmountTc = 0;
                    angular.forEach(data.lOtherdebitslist, function(value, key) {

                        odAmountBc = odAmountBc + value.otherdebitsBCAmount;
                        odAmountTc = odAmountTc + value.otherdebitsTCAmount;

                    });

                    closingTcAmount = closingTcAmount + odAmountTc;
                    closingBcAmount = closingBcAmount + odAmountBc;
                    
                    $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                    $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);
                    
                    

                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        
        
        
        

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                    rpAmountTc = rpAmountTc + value.remitPaidTCAmount;

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
                //$scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
               // $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
        
        
        
        
       
        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
            
        $http.get('app/mdaaccounting/getRemittanceReceivedList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittanceReceivedList)) {
                console.log("firts list on edit")
                console.log(data.lRemittanceReceivedList);
                $scope.mdaAccounting.lRemittanceReceivedList = data.lRemittanceReceivedList;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittanceReceivedList, function(value, key) {

                    rpAmountBc = rpAmountBc - value.remitReceivedBCAmount;
                    rpAmountTc = rpAmountTc - value.remitReceivedTCAmount;

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
               // $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
              //  $scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

            }
        
        }) .error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
        
        

        
        $scope.calculateTotalClosingTcBcAmount()

    }
   
    

    $scope.loadOtherCreditTable = function() {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0,
            file : ''
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }

    // $scope.loadOtherCreditTable();

    $scope.addOtherCostRow = function(otherCost) {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    $scope.removeOtherCostRow = function(otherCost) {
        $scope.tableOtherCostrow = [];
        angular.forEach(otherCost, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCostrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCostList = $scope.tableOtherCostrow;

    };

    $scope.addRemittancePaidRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0,
             rpflag :'No'
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    $scope.removeRemittancePaidRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.addRemittanceReceivedRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0,
            rrflag:'No'
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    $scope.removeRemittanceReceivedRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittanceReceivedList = $scope.tableRemittancePaidrow;
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    };

    $scope.addOtherCreditsRow = function(otherCredits) {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0,
            file : ''
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }
    $scope.removeOtherCreditsRow = function(otherCredits) {
        $scope.tableOtherCreditsrow = [];
        angular.forEach(otherCredits, function(row, index) {
            var check = row.select;
            var check1 = row.otherCreditsDescrption;
            var daReject = check1.substring(0,3);
            
            if(daReject =='DC0'){
                check = "";
            }
            
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCreditsrow.push(row);
            }
        });
        
        
        $scope.mdaAccounting.lOtherCreditlist = $scope.tableOtherCreditsrow;
        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    };
    
    $scope.addOtherdebitsRow = function(otherdebits) {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0,
            daReject : true,
            file : ''

        }
        $scope.mdaAccounting.lOtherdebitslist.push(table);
    }
    $scope.removeOtherdebitsRow = function(otherdebits) {
        $scope.tableOtherdebitsRow = [];
        angular.forEach(otherdebits, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherdebitsRow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherdebitslist = $scope.tableOtherdebitsRow;
        

    };

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    // BC to TC Amt on header
    $scope.otherBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
            if (rowData.otherTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherTCAmount = Math.floor((parseFloat(rowData.otherBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

    }

    // TC to BC Amt on header
    $scope.otherTCCalc = function(rowData) {
        if (rowData.otherTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherBCAmount = parseFloat($scope.checkIsNaN(rowData.otherBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherBCAmount = 0;
        }

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.otherExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherBCAmount = parseFloat(rowData.otherBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherBCAmount = parseFloat(0).toFixed(2);
            }
        }

    }

    // remittance paid
    // BC to TC Amt on header
    $scope.remitPaidBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitPaidTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitPaidBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
            if (rowData.remitPaidTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitPaidTCAmount = Math.floor((parseFloat(rowData.remitPaidBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitPaidTCCalc = function(rowData) {
        if (rowData.remitPaidTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitPaidBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitPaidBCAmount = parseFloat($scope.checkIsNaN(rowData.remitPaidBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitPaidBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitPaidExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitPaidTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitPaidBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitPaidBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitPaidBCAmount = parseFloat(rowData.remitPaidBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitPaidBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForRemitPaid($scope.mdaAccounting.lRemittancePaidList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // remittance received
    // BC to TC Amt on header
    $scope.remitRecBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitReceivedTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitReceivedBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
            if (rowData.remitReceivedTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitReceivedTCAmount = Math.floor((parseFloat(rowData.remitReceivedBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.remitRecTCCalc = function(rowData) {
        if (rowData.remitReceivedTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(rowData.remitReceivedBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitReceivedBCAmount = 0;
        }

        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitRecExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitReceivedTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitReceivedBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitReceivedBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitReceivedBCAmount = parseFloat(rowData.remitReceivedBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitReceivedBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForRemitReci($scope.mdaAccounting.lRemittanceReceivedList)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // other credits
    // BC to TC Amt on header
    $scope.ocBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherCreditsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
            if (rowData.otherCreditsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherCreditsTCAmount = Math.floor((parseFloat(rowData.otherCreditsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.ocTCCalc = function(rowData) {
        if (rowData.otherCreditsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherCreditsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherCreditsBCAmount = 0;
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.ocExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherCreditsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherCreditsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherCreditsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherCreditsBCAmount = parseFloat(rowData.otherCreditsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherCreditsBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForOtherCredit($scope.mdaAccounting.lOtherCreditlist)
        $scope.calculateTotalClosingTcBcAmount()

    }
    
    // other debits
    // BC to TC Amt on header
    $scope.odBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherdebitsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherdebitsTCAmount / parseFloat(rowData.otherdebitsBCAmount)).toFixed(3);
            }
            if (rowData.otherdebitsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherdebitsTCAmount = Math.floor((parseFloat(rowData.otherdebitsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherdebitsTCAmount / parseFloat(rowData.otherdebitsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    // TC to BC Amt on header
    $scope.odTCCalc = function(rowData) {
        if (rowData.otherdebitsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherdebitsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherdebitsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherdebitsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherdebitsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherdebitsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherdebitsBCAmount = 0;
        }

        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.odExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherdebitsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherdebitsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsTCAmount, 10)) ? 0 : rowData.otherdebitsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsBCAmount, 10)) ? 0 : rowData.otherdebitsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherdebitsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherdebitsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherdebitsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherdebitsTCAmount, 10)) ? 0 : rowData.otherdebitsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherdebitsBCAmount = parseFloat(rowData.otherdebitsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherdebitsBCAmount = parseFloat(0).toFixed(2);
            }
        }

        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount()

    }

    $scope.calculateTotalAmountForRemitPaid = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitPaidTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitPaidTCAmount;
            }

            if (isNaN(row.remitPaidBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitPaidBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        closingTcAmount = closingTcAmount + totalClosingTcAmount;
        closingBcAmount = closingBcAmount + totalClosingBcAmount;

        // $scope.mdaAccounting.closingTcAmount = closingTcAmount;
        // $scope.mdaAccounting.closingBcAmount = closingBcAmount;

        $scope.mdaAccounting.remittancePaidTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittancePaidTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForRemitReci = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.remitReceivedTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.remitReceivedTCAmount;
            }

            if (isNaN(row.remitReceivedBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.remitReceivedBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        closingTcAmount = closingTcAmount + totalClosingTcAmount;
        closingBcAmount = closingBcAmount + totalClosingBcAmount;

        // $scope.mdaAccounting.closingTcAmount = closingTcAmount;
        // $scope.mdaAccounting.closingBcAmount = closingBcAmount;

        $scope.mdaAccounting.remittanceReciTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.remittanceReciTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };

    $scope.calculateTotalAmountForOtherCredit = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.otherCreditsTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.otherCreditsTCAmount;
            }

            if (isNaN(row.otherCreditsBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.otherCreditsBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        closingTcAmount = closingTcAmount + totalClosingTcAmount;
        closingBcAmount = closingBcAmount + totalClosingBcAmount;

        // $scope.mdaAccounting.closingTcAmount = closingTcAmount;
        // $scope.mdaAccounting.closingBcAmount = closingBcAmount;

        $scope.mdaAccounting.otherCreditTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.otherCreditTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };
    
    $scope.calculateTotalAmountForOtherdebit = function(detailsList) {
        // alert("calc");

        var totalBCAmount = 0.0, totalTCAmount = 0.0;
        var totalClosingBcAmount = 0.0, totalClosingTcAmount = 0.0;

        angular.forEach(detailsList, function(row, index) {

            var bcAmount = 0, tcAmount = 0

            if (isNaN(row.otherdebitsTCAmount)) {
                tcAmount = 0;
            } else {
                tcAmount = row.otherdebitsTCAmount;
            }

            if (isNaN(row.otherdebitsBCAmount)) {
                bcAmount = 0;
            } else {
                bcAmount = row.otherdebitsBCAmount;
            }

            totalClosingTcAmount = totalClosingTcAmount + parseFloat(tcAmount)
            totalClosingBcAmount = totalClosingBcAmount + parseFloat(bcAmount)

            totalBCAmount = totalBCAmount + parseFloat(tcAmount)
            totalTCAmount = totalTCAmount + parseFloat(bcAmount)

        });

        $scope.mdaAccounting.otherdebitsTotalTcAmount = parseFloat(totalBCAmount).toFixed(2);
        $scope.mdaAccounting.otherdebitsTotalBcAmount = parseFloat(totalTCAmount).toFixed(2);

    };    

 // ADDED BY SUGAND
    
    $scope.printPurchaseInvoice= function(puchaseInvoiceNo){
        var url = 'app/purchaseinvoice/print?purInvNo=' + puchaseInvoiceNo;
        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }
    
    // END
    
   //ADDED BY GOKUL AGENCY MONITORING FEE UPDATE SUBMIT 
    
    $scope.openDatePopupAMF = function(mdaAccounting){
        $scope.poplist=mdaAccounting; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'agencymonitoringsubmitpopup',
                controller : $controller('agencyMonitoringUpdateCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }
    
    //END

});

app.controller('agencyMonitoringUpdateCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout) {
    
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
		logger.clearNew();
        $scope.mdaAccounting.amfSubmitDate=$('#approvedDt').val();
        if( $scope.mdaAccounting.amfSubmitDate=='' ||  $scope.mdaAccounting.amfSubmitDate==null){
            logger.logErrorNew("Please select date.");
//          $('#approvebutton').attr('disabled', false);
        }
        else{
            var res=$scope.mdaAccounting.amfSubmitDate.split("/");
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+$scope.mdaAccounting.amfSubmitDate+ '&company=' +$scope.poplist.companyCode).success(function(datas) {
                  if(datas){
                       logger.logErrorNew("Account closed for year"+'\n'+res[2]);
//                     $scope.agencyTariff.jvCreatedDate= today;
                  }else{
                                $scope.poplists = $scope.poplist,
                                $scope.poplists.amfSubmitDate = $scope.mdaAccounting.amfSubmitDate
                         
                        $scope.updateSubmitMda($scope.poplists);
                        ngDialog.close();
                 }
           });
            
        }
    }
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
    
});

app.controller('mdaApproveCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $window, $controller, $stateParams, $timeout) {

    $scope.toggleBlock = function(blockId) {
        $('#' + blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);
    $scope.agent = $stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;
    $scope.submitStatus = $stateParams.submitStatus;
    $scope.remittancesOpenBal = 0;

    $scope.rowCollection = [];

    $scope.mdaAccounting = {
        supplierCode : '',
        supplierName : '',
        month : 0,
        year : 0,
        status:'',
        monthOfYear : '',
        companyCode : '',
        accountHeadCode:'',
        companyName : '',
        lMdaMonthlyList : [],
        lOtherCostList : [],
        lRemittancePaidList : [],
        lRemittanceReceivedList : [],
        lAgentsCollectionMade : [],
        lAgencyMonitoringFeeList : [],
        lOtherCreditlist : [],
        exgAmountTC:''
    }
    
    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
        $scope.subAccountCodeList = datas;
        }).error(function(datas) {
    });  
    
  //watch2
    $scope.view=false;
    
    $scope.$watch('mdaAccounting.lOtherCreditlist[trIndex].accountHeadCode', function(newValue, oldValue) {
        if(newValue == "20010001"){
            $scope.view=true;
            
            }
    });
   
    
    $scope.rowCollectionsplit=[];
    $scope.showSplitPopup = function(row) {
        
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/controlscreen/mdaaccounting/splitagentDialog',
//            controller : $controller('mdaApproveCtrl', {
//                $scope : $scope,
//            }),
            className : 'ngdialog-theme-plain',
            showClose : true,
            closeByDocument : false,
            closeByEscape : true,
        });
    
        $scope.rowCollectionsplit= row.Splitup;
}
    
    $scope.excel = function(){
        $http.post("app/mdaaccounting/Excel",$scope.rowCollectionsplit).success(function(response) {
            $('#export').append('<a id="ExcelExport" stype="display:none" href="filePath/Details.xlsx" download="Details.xlsx"></a>');
                $("#ExcelExport").bind('click', function() {
                });
                $('#ExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            
        }).error(function(result) {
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

    /*
     * $scope.getMDADetails = function() {
     * 
     * $http.get('app/mdaaccounting/getMDADetails?agent='+$scope.agent+'&month='+$scope.month+'&year='+$scope.year+'&companyCode='+$scope.companyCode).success(function(data) {
     * $scope.mdaAccounting =data; console.log("view");
     * console.log($scope.mdaAccounting);
     * 
     * }).error(function(data) { logger.logError("Error Please Try Again"); }); };
     */

    $scope.getMDADetails = function() {

        $http.get('app/mdaaccounting/getMDADetails?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            $scope.mdaAccounting = data;
            console.log("edit data 1")
            console.log($scope.mdaAccounting)
            $scope.mdaAccounting.userId = data.userID;
            
            if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined) {
                
            $http.get('app/mdaaccounting/getMonthlyDisbursementAgent?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
                debugger;
                
                if (data.success == true && !utilsService.isUndefinedOrNull(data.lMdaMonthlyList)) {
                    debugger;
                    $scope.rowCollection = $scope.rowCollection.concat(data.lMdaMonthlyList);
                    console.log("edit data 2")
                    console.log($scope.rowCollection)
                    if (data.lMdaMonthlyList.length > 0) {
                        $scope.mdaAccounting.month = $scope.month;
                        $scope.mdaAccounting.year =  $scope.year;
                    }
                    $scope.remittancesOpenBal = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].remittancesOpenBal;
                    
                    $scope.exgGainLoss = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmount;
                    $scope.exgGainLossTC = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].exgAmountTC;
                    $scope.jvNo = data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1].jvNo;
                    
                    
                    if($scope.submitStatus!='Submitted'){
                    $scope.mdaAccounting.exgAmount = $scope.exgGainLoss;
                    $scope.mdaAccounting.exgAmountTC = $scope.exgGainLossTC;
                    $scope.mdaAccounting.jvNo = $scope.jvNo;
                    }
                    data.lMdaMonthlyList[data.lMdaMonthlyList.length - 1] = "";
                    data.lMdaMonthlyList.splice(data.lMdaMonthlyList.length - 1, 1);
                    $scope.mdaAccounting.lMdaMonthlyList = data.lMdaMonthlyList;
                    $scope.mdaAccounting.postPonedList = data.postPonedList;
                }
            
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.viewClaim = function(agentCorrectionId) {
        var url = $state.href('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
        window.open(url,'_blank');
    };

    $scope.exportExcel = function() {

        $http.get('app/mdaaccounting/exportExcel?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data) {
                debugger;
                $("#MDAExport").bind('click', function() {
                });
                $('#MDAExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logSuccess("Failed to export");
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

    $scope.getMDADetails();

    $scope.back = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda', {
            agentCode : $scope.agent
        });
    }
    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }

    $scope.getSupplierCurrency = function(agentCode) {
        debugger;
        $http.post('app/purchaseinvoice/getSupplierCur', agentCode).success(function(datas) {
            debugger;
            $scope.supplierCur = datas;
            $scope.currency = $scope.supplierCur[0].currency;
            $scope.exchangeRate = $scope.supplierCur[0].exchangeRate;
            $scope.fromCurrency = $scope.supplierCur[0].fromCurrency;
            $scope.toCurrency = $scope.supplierCur[0].toCurrency;

        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.getSupplierCurrency($scope.agent);

    /** LOADING OF DTL TABLES * */
    $scope.loadOtherCostTable = function() {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    // $scope.loadOtherCostTable();

    $scope.loadRemittancePaidTable = function() {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    // $scope.loadRemittancePaidTable();

    $scope.loadRemittanceReceivedTable = function() {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    // $scope.loadRemittanceReceivedTable();

    $scope.loadAgentCollectionMade = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                 angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    /*closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount*/

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }
    }

    $scope.loadAgentCollectionMade();
    
    // ADDED BY SUNDAR FOR AGENCY MONITORING FEE
    
    $scope.loadAgencyMonitoringFees = function() {
   
      if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null && $scope.agent == 'VGLO0004'
           && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
           && $scope.year!=undefined && $scope.year!='' && $scope.year!=null){
       
         $http.get('app/mdaaccounting/getAgencyMonitoringList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year).success(function(data) {
           
         console.log(data.lAgencyMonitoringFeeList);
         $scope.mdaAccounting.lAgencyMonitoringFeeList = data.lAgencyMonitoringFeeList; 
       
         angular.forEach(data.lAgencyMonitoringFeeList, function(value, key) {

           agencyMonitoringTotalTcAmount = agencyMonitoringTotalTcAmount + value.totalAmount;
           agencyMonitoringTotalBcAmount = agencyMonitoringTotalBcAmount + value.totalAmount;

         });
       
         $scope.mdaAccounting.agencyMonitoringTotalTcAmount = parseFloat(agencyMonitoringTotalTcAmount).toFixed(2);
         $scope.mdaAccounting.agencyMonitoringTotalBcAmount = parseFloat(agencyMonitoringTotalBcAmount).toFixed(2);
           
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
      }
    }
   
    $scope.loadAgencyMonitoringFees();

  // END
    
    
    
    
    $scope.loadAgentCollectionMadeNew = function() {
        
        if($scope.agent!=undefined && $scope.agent!='' && $scope.agent!=null
                && $scope.month!=undefined && $scope.month!='' && $scope.month!=null
                && $scope.year!=undefined && $scope.year!='' && $scope.year!=null
                && $scope.companyCode!=undefined && $scope.companyCode!='' && $scope.companyCode!=null){

        $http.get('app/mdaaccounting/getAgentCollectionList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lAgentCollectionList)) {
                debugger;
                console.log("edit");
                console.log($scope.mdaAccounting);
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lAgentsCollectionMade = data.lAgentCollectionList;
                
                 angular.forEach( $scope.mdaAccounting.lAgentsCollectionMade, function(value, key) {

                    closingTcAmount = closingTcAmount - value.agentTCCollectionAmount
                    closingBcAmount = closingBcAmount - value.agentBCCollectionAmount

                    freightModeTotalTcAmount = freightModeTotalTcAmount + value.agentTCCollectionAmount
                    freightModeTotalBcAmount = freightModeTotalBcAmount + value.agentBCCollectionAmount

                });
                 
                 $scope.mdaAccounting.freightModeTotalTcAmount = parseFloat(freightModeTotalTcAmount).toFixed(2);
                 $scope.mdaAccounting.freightModeTotalBcAmount = parseFloat(freightModeTotalBcAmount).toFixed(2);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }
    }
    
    $scope.loadRemittancePaidNew = function() {

        if($scope.month!=null && $scope.year!=null && $scope.companyCode!=null && $scope.month!=undefined && $scope.year!=undefined && $scope.companyCode!=undefined){
            
        $http.get('app/mdaaccounting/getRemittancePaidList?agent=' + $scope.agent + '&month=' + $scope.month + '&year=' + $scope.year + '&companyCode=' + $scope.companyCode).success(function(data) {
           
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lRemittancePaidList)) {
                
                console.log("firts list on edit")
                console.log(data.lAgentCollectionList);
                $scope.mdaAccounting.lRemittancePaidList = data.lRemittancePaidList;
                $scope.templist= data.lRemittancePaidList;

                var rpAmountBc = 0, rpAmountTc = 0;
                angular.forEach(data.lRemittancePaidList, function(value, key) {

                    rpAmountBc = rpAmountBc + value.remitPaidBCAmount;
                    rpAmountTc = rpAmountTc + value.remitPaidTCAmount;

                });

                closingTcAmount = closingTcAmount + rpAmountTc;
                closingBcAmount = closingBcAmount + rpAmountBc;
                
               // $scope.mdaAccounting.closingTcAmount = parseFloat(closingTcAmount).toFixed(2);
                //$scope.mdaAccounting.closingBcAmount = parseFloat(closingBcAmount).toFixed(2);

            }
            
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }

    $scope.loadOtherCreditTable = function() {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }

    // $scope.loadOtherCreditTable();

    $scope.addOtherCostRow = function(otherCost) {
        var table = {};
        table = {
            type : 'OC',
            otherdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherTCAmount : 0.0,
            otherBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCostList.push(table);
    }

    $scope.removeOtherCostRow = function(otherCost) {
        $scope.tableOtherCostrow = [];
        angular.forEach(otherCost, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCostrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCostList = $scope.tableOtherCostrow;

    };

    $scope.addRemittancePaidRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RP',
            remitPaiddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitPaidTCAmount : 0.0,
            remitPaidBCAmount : 0.0,
             rpflag :'No'
        }
        $scope.mdaAccounting.lRemittancePaidList.push(table);
    }

    $scope.removeRemittancePaidRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;

    };

    $scope.addRemittanceReceivedRow = function(remittancePaid) {
        var table = {};
        table = {
            type : 'RR',
            remitReceiveddescription : '',
            exchangeRate : $scope.exchangeRate,
            remitReceivedTCAmount : 0.0,
            remitReceivedBCAmount : 0.0,
            rrflag:'No'
        }
        $scope.mdaAccounting.lRemittanceReceivedList.push(table);
    }

    $scope.removeRemittancePaidRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.mdaAccounting.lRemittancePaidList = $scope.tableRemittancePaidrow;

    };

    $scope.addOtherCreditsRow = function(otherCredits) {
        var table = {};
        table = {
            type : 'OCR',
            otherCreditsDescrption : '',
            exchangeRate : $scope.exchangeRate,
            otherCreditsTCAmount : 0.0,
            otherCreditsBCAmount : 0.0
        }
        $scope.mdaAccounting.lOtherCreditlist.push(table);
    }
    $scope.removeOtherCreditsRow = function(otherCredits) {
        $scope.tableOtherCreditsrow = [];
        angular.forEach(otherCredits, function(row, index) {
            var check = row.select;
            var check1 = row.otherCreditsDescrption;
            var daReject = check1.substring(0,3);
            
            if(daReject =='DC0'){
                check = "";
            }
            
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCreditsrow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherCreditlist = $scope.tableOtherCreditsrow;

    };
    
   /* $scope.addOtherdebitsRow = function(otherdebits) {
        var table = {};
        table = {
            type : 'OD',
            otherdebitsdescription : '',
            exchangeRate : $scope.exchangeRate,
            otherdebitsTCAmount : 0.0,
            otherdebitsBCAmount : 0.0,
            daReject : true,
            file : ''



        }
        $scope.mdaAccounting.lOtherdebitslist.push(table);
    }
    $scope.removeOtherdebitsRow = function(otherdebits) {
        $scope.tableOtherdebitsRow = [];
        angular.forEach(otherdebits, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherdebitsRow.push(row);
            }
        });
        $scope.mdaAccounting.lOtherdebitslist = $scope.tableOtherdebitsRow;
        $scope.calculateTotalAmountForOtherdebit($scope.mdaAccounting.lOtherdebitslist)
        $scope.calculateTotalClosingTcBcAmount();

    };*/
    

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    // BC to TC Amt on header
    $scope.otherBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
            if (rowData.otherTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherTCAmount = Math.floor((parseFloat(rowData.otherBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherTCAmount / parseFloat(rowData.otherBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
    }

    // TC to BC Amt on header
    $scope.otherTCCalc = function(rowData) {
        if (rowData.otherTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherBCAmount = parseFloat($scope.checkIsNaN(rowData.otherBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherBCAmount = 0;
        }
    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.otherExRateCalc = function(rowData) {
	logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherBCAmount, 10)) ? 0 : rowData.otherBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherTCAmount, 10)) ? 0 : rowData.otherTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherBCAmount = parseFloat(rowData.otherBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherBCAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    // remittance paid
    // BC to TC Amt on header
    $scope.remitPaidBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitPaidTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitPaidBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
            if (rowData.remitPaidTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitPaidTCAmount = Math.floor((parseFloat(rowData.remitPaidBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitPaidTCAmount / parseFloat(rowData.remitPaidBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
    }

    // TC to BC Amt on header
    $scope.remitPaidTCCalc = function(rowData) {
        if (rowData.remitPaidTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitPaidBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitPaidTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitPaidBCAmount = parseFloat($scope.checkIsNaN(rowData.remitPaidBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitPaidBCAmount = 0;
        }
    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitPaidExRateCalc = function(rowData) {
	logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitPaidTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitPaidBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitPaidBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidBCAmount, 10)) ? 0 : rowData.remitPaidBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitPaidTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitPaidTCAmount, 10)) ? 0 : rowData.remitPaidTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitPaidBCAmount = parseFloat(rowData.remitPaidBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitPaidBCAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    // remittance received
    // BC to TC Amt on header
    $scope.remitRecBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.remitReceivedTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.remitReceivedBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
            if (rowData.remitReceivedTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.remitReceivedTCAmount = Math.floor((parseFloat(rowData.remitReceivedBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.remitReceivedTCAmount / parseFloat(rowData.remitReceivedBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
    }

    // TC to BC Amt on header
    $scope.remitRecTCCalc = function(rowData) {
        if (rowData.remitReceivedTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.remitReceivedTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.remitReceivedBCAmount = parseFloat($scope.checkIsNaN(rowData.remitReceivedBCAmount)).toFixed(2);
            }
        } else {
            rowData.remitReceivedBCAmount = 0;
        }
    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.remitRecExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.remitReceivedTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.remitReceivedBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.remitReceivedBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedBCAmount, 10)) ? 0 : rowData.remitReceivedBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.remitReceivedTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.remitReceivedTCAmount, 10)) ? 0 : rowData.remitReceivedTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.remitReceivedBCAmount = parseFloat(rowData.remitReceivedBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.remitReceivedBCAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    // other credits
    // BC to TC Amt on header
    $scope.ocBCCalc = function(rowData) {
        // rowData.exchangeRate =
        // (row.otherCreditsTCAmount/((isNaN(parseFloat(localAmount,
        // 10))?0:localAmount))).toFixed(3);
        if (rowData.otherCreditsBCAmount > 0) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
            if (rowData.otherCreditsTCAmount == 0) {
                rowData.exchangeRate = 1;
                rowData.otherCreditsTCAmount = Math.floor((parseFloat(rowData.otherCreditsBCAmount) * rowData.exchangeRate) * 100) / 100;
            } else {
                rowData.exchangeRate = 1.0;
                rowData.exchangeRate = (rowData.otherCreditsTCAmount / parseFloat(rowData.otherCreditsBCAmount)).toFixed(3);
            }
        } else {
            // do nothing here...
        }
    }

    // TC to BC Amt on header
    $scope.ocTCCalc = function(rowData) {
        if (rowData.otherCreditsTCAmount != undefined) {
            if (rowData.exchangeRate != 0 && rowData.exchangeRate != "") {
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100) / 100;
                rowData.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                rowData.exchangeRate = 1.0;
                var bcAmt = Math.floor((parseFloat(rowData.otherCreditsTCAmount) / rowData.exchangeRate) * 100 / 100);
                row.otherCreditsBCAmount = parseFloat($scope.checkIsNaN(rowData.otherCreditsBCAmount)).toFixed(2);
            }
        } else {
            rowData.otherCreditsBCAmount = 0;
        }
    }

    /**
     * Calculate bc and tc amount with Exchange Rate
     */
    $scope.ocExRateCalc = function(rowData) {
		logger.clearNew();
        debugger;
        if (rowData.exchangeRate > 0) {
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                if (isNaN(parseFloat(rowData.otherCreditsTCAmount, 10))) {
                    if (isNaN(parseFloat(rowData.otherCreditsBCAmount, 10))) {
                        var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;

                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                        rowData.otherCreditsBCAmount = parseFloat(bcAmt).toFixed(2);
                    } else {
                        var tcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsBCAmount, 10)) ? 0 : rowData.otherCreditsBCAmount) * parseFloat(rowData.exchangeRate)) * 100) / 100;
                        rowData.otherCreditsTCAmount = parseFloat(tcAmt).toFixed(2);
                    }
                } else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(rowData.otherCreditsTCAmount, 10)) ? 0 : rowData.otherCreditsTCAmount) / parseFloat(rowData.exchangeRate)) * 100) / 100;
                    rowData.otherCreditsBCAmount = parseFloat(rowData.otherCreditsBCAmount).toFixed(2);
                }
            }
        } else {
            rowData.exchangeRate = 0;
            if (parseFloat(rowData.exchangeRate) < $scope.fromCurrency || parseFloat(rowData.exchangeRate) > $scope.toCurrency) {
                logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.fromCurrency + " and " + $scope.toCurrency);
                rowData.exchangeRate = 0;
            } else {
                rowData.otherCreditsBCAmount = parseFloat(0).toFixed(2);
            }
        }
    }

    $scope.accountHeadCode = '';
    $scope.shtDetails = '';
    $scope.accountList = [];
    $http.get('app/purchaseinvoice/getAccountList').success(function(datas) {
        $scope.accountList = datas;
    }).error(function(datas) {
    });

    $scope.agent = $stateParams.agentCode;
    $scope.month = $stateParams.month;
    $scope.year = $stateParams.year;
    $scope.companyCode = $stateParams.companyCode;
    $scope.companyName = $stateParams.companyName;

    $scope.rowCollection = [];

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.checkValidation = function(mdaAccounting) {

        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
       /* angular.forEach(mdaAccounting.lOtherCostList, function(row, index) {
            row.shtDetails = row.otherdescription;
            if ($scope.checkundefined(row.accountHeadCode)) {
                msg = msg + "<li>OTHER COST ITEM: Row :" + (index + 1) + "# Account :Field is required.</li>";
            }
        });*/
        angular.forEach(mdaAccounting.lOtherCreditlist, function(row, index) {
            row.shtDetails = row.otherCreditsDescrption
            if ($scope.checkundefined(row.accountHeadCode)) {
                msg = msg + "<li>OTHER CREDITS: Row :" + (index + 1) + "# Account :Field is required.</li>";
            }
        });
        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }
    }

    $scope.updateMda = function() {
		logger.clearNew();
        console.log($scope.mdaAccounting);
        $http.post('app/mdaaccounting/updateMda', $scope.mdaAccounting).success(function(result) {
            if (result.success) {
                $state.go('app.finance.transaction.disbursementaccounting.mda', {
                    agentCode : $scope.agent
                });
                logger.logSuccess("MDA Updated successfully");
            } else {
                logger.logErrorNew("Unable to save. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.closeDialog = function() {
        ngDialog.close();
    };

    $scope.confirmDialog = function(obj) {
		logger.clearNew();
        ngDialog.close();
        console.log(obj);
        $scope.mdaAccounting.approveDate = $("#approvedDate").val();
        $scope.mdaAccounting.description = $("#description").val();
        if ($scope.mdaAccounting.approveDate != "" && $scope.mdaAccounting.description != "") {
            $http.post('app/mdaaccounting/approve', $scope.mdaAccounting).success(function(datas) {
                if (datas.success) {
                    logger.logSuccess("Approved successfully");
                    // $location.path('/controlscreen/mdalist');
                    $state.go($state.current, {}, {reload: true});
                    $state.go('app.finance.transaction.disbursementaccounting.mda')
                } else {
                    logger.logErrorNew("Unable to approve");
                }
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
        } else
            logger.logErrorNew("Please choose Approve Date and enter Description");
        // if(){
        //             
        // }
    }

    /*$scope.approve = function(mdaAccounting) {
        
        mdaAccounting.submitstatus = $scope.submitStatus;
        var alertmsg = $scope.checkValidation(mdaAccounting);
        console.log(mdaAccounting);

        if ($scope.checkundefined(alertmsg)) {

            console.log(mdaAccounting);
            $http.post('app/mdaaccounting/updateMda', mdaAccounting).success(function(result) {
                if (result.success) {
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
                    var today = dd + '/' + mm + '/' + yyyy;

                    $timeout(function() {
                        $('#mdaApprovedDate').datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false
                        });
                    }, 500);
                    $scope.mdaAccounting.approveDate = today;
                    ngDialog.close();
                    ngDialog.open({
                        template : 'approveMDA',
                        scope : $scope
                    });

                } else {

                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        } else {
            logger.logError(alertmsg);
        }

    }*/

    
  $scope.approve = function(mdaAccounting) {
        logger.clearNew();
        mdaAccounting.submitstatus = $scope.submitStatus;
        var alertmsg = $scope.checkValidation(mdaAccounting);
        console.log(mdaAccounting);

        if ($scope.checkundefined(alertmsg)) {

            console.log(mdaAccounting);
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
            var today = dd + '/' + mm + '/' + yyyy;

            $timeout(function() {
                $('#mdaApprovedDate').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                });
            }, 500);
            $scope.mdaAccounting.approveDate = today;
            ngDialog.close();
            ngDialog.open({
                template : 'approveMDA',
                scope : $scope
            });


        } else {
            logger.logErrorNew(alertmsg);
        }
    }
  
});

app.controller('tableCtrl', function($scope,$http, $filter,logger){
 $scope.view=false;
    
    $scope.$watch('mdaAccounting.lOtherCreditlist[trIndex].accountHeadCode', function(newValue, oldValue) {
        if(newValue == "20010001"){
            $scope.view=true;
            
            }
    });
   
});

//Added by Gokul
app.controller('otherCreditsCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,
        sharedProperties, $state, $window, $controller, $stateParams, $timeout) {
    
    $scope.mdaAccounting = {
            supplierCode : '',
            supplierName : '',
            month : 0,
            year : 0,
            monthOfYear : '',
            companyCode : '',
            companyName : '',
            lMdaMonthlyList : [],
            lOtherCostList : [],
            lRemittancePaidList : [],
            lRemittanceReceivedList : [],
            lAgentsCollectionMade : [],
            lAgencyMonitoringFeeList : [],
            lOtherCreditlist : [],
            lOtherdebitslist : [],
            exchangeRate : '',
            tcAmountOpenBal : '',
            bcAmountOpenBal : '',
            submitstatus:'',
            status:'',
            InvoiceNo:'',
            purInvoiceNo:'',
            exgAmountTC:'',
            exgRate : 0,
            vendorCurrencyCode : '',
            otherCreditDetail : [],
            weekNo:''
        }
    
    $scope.mdaAccounting.supplierCode = $stateParams.agentCode;
    $scope.mdaAccounting.month = $stateParams.month;
    $scope.mdaAccounting.year = $stateParams.year;
    $scope.mdaAccounting.companyCode = $stateParams.companyCode;
    $scope.mdaAccounting.weekNo = $stateParams.weekNoForOtherCredits;
    
    $scope.voyageList=[];
    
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
    $http.get('app/purchaseinvoice/getAccountListMda').success(function(datas) {
        $scope.accountList = datas;
    }).error(function(datas) {
    });
    
    $scope.getMDADetails = function() {
        debugger

        $http.get('app/mdaaccounting/getMDADetails?agent=' + $stateParams.agentCode + '&month=' + $stateParams.month + '&year=' + $stateParams.year + '&companyCode=' + $stateParams.companyCode).success(function(data) {
            $scope.mdaAccounting.lOtherCreditlist = data.lOtherCreditlist;
            
        });

    }
    
    $scope.getMDADetails();
    
    $scope.loadCrTable = function() {
        var crtable = {};

        crtable = {
            select : '',
            slNo:1,
            crdtlAccountHead : '',
            subAcctCode : '',
            narration : '',
            bcamount : '',
            tcamount : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode :'',
            portCode :'',
            portSequence :'',
            departmentCode :'',
            agentCode :'',
            countryCode :'',
            customerCode:'',
            supplierCode:'',
            designationCode:'',
            costCenter :'',
            companyCode:'',
            approvedSign:'',
            quantityGO:'',
            quantityFO:'',
            isVoyage :false,
            isVessel :false,
            isService:false,
            isEmployee:false,
            isPort:false,
            isDepartment:false,
            isAgent:false,
            isLocation:false,
            isCustomer:false,
            isSupplier:false,
            isDesignation:false,
            isCostCenter:false,
            isCompany:false,
            isQuantityGO:false,
            isQuantityFO:false,
            isPortSequence:false,
            attributeList :[],
            exchangeRate:'',
            accountHeadCode:'',
            voyageNo:'',
            subAcctDisable : true,
            vendorCurrencyCode:'',
            subaccountHeadCode:'',
            tcAmount:'',
            bcAmount:''
                
        };
        crtable.narration = $stateParams.weekNoForOtherCredits;
        crtable.exchangeRate = $stateParams.exchangeRate;

        $scope.mdaAccounting.otherCreditDetail.push(crtable);

    }
    
  //add Row - detail table
    $scope.addCredRow = function(tables) {
      var len = tables.length;
      var table = {
          select : '',
          slNo:1,
          crdtlAccountHead : '',
          subAcctCode : '',
          narration : '',
          bcamount : '',
          tcamount : '',
          voyageCode : '',
          vesselCode : '',
          sectorCode : '',
          employeeCode :'',
          portCode :'',
          portSequence :'',
          departmentCode :'',
          agentCode :'',
          countryCode :'',
          customerCode:'',
          supplierCode:'',
          designationCode:'',
          costCenter :'',
          companyCode:'',
          quantityGO:'',
          quantityFO:'',
          isVoyage :false,
          isVessel :false,
          isService:false,
          isEmployee:false,
          isPort:false,
          isDepartment:false,
          isAgent:false,
          isLocation:false,
          isCustomer:false,
          isSupplier:false,
          isDesignation:false,
          isCostCenter:false,
          isCompany:false,
          isQuantityGO:false,
          isQuantityFO:false,
          isPortSequence:false,
          attributeList :[],
          exchangeRate:'',
          accountHeadCode:'',
          voyageNo: '',
          subAcctDisable : true,
          vendorCurrencyCode:'',
          subaccountHeadCode:'',
          tcAmount:'',
          bcAmount:''
      };
      table.narration = $stateParams.weekNoForOtherCredits;
      table.exchangeRate = $stateParams.exchangeRate;
      table.slNo = len+1;
      tables.push(table);
    };
    $scope.loadCrTable();

    //remove Row - detail table
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        angular.forEach($scope.tablerow,function(row,index){              
           row.slNo=index+1;             
        });
        $scope.mdaAccounting.otherCreditDetail = $scope.tablerow;
        $scope.totalAmountCalculation();
    };
    
  //tc to bc amt on detail
    $scope.amountCalculationTCTable= function(tcAmount,index,row){
        if(row.exchangeRate!=0 && row.exchangeRate!=""){
            var bcAmt = Number((parseFloat(tcAmount) / row.exchangeRate));
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
        }
        else{
            row.exchangeRate=1.0;
            var bcAmt  = Number((parseFloat(tcAmount) / row.exchangeRate));
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
        }
    }
    
    $scope.amountCalculationBCTable= function(bcAmount,index,row){
        if(bcAmount!=undefined && bcAmount!=0 && bcAmount!=''){
            if(row.tcAmount!=undefined && row.tcAmount!=0 && row.tcAmount!=""){
                var tcAmount = Number((parseFloat(row.tcAmount)/parseFloat(bcAmount)));
                row.exchangeRate = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
            }
            else if(row.exchangeRate!=undefined && row.exchangeRate!=0 && row.exchangeRate!=""){
                var tcAmount = Number((parseFloat(bcAmount) * row.exchangeRate));
                row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
            }else{
                $scope.creditnoteAcctData.exchangeRate=1;
                var bcAmount = Number((parseFloat(bcAmount) * row.exchangeRate));
                row.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
                $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
            }
        }
  }
    
    $scope.checkIsNaN = function(value){
        if(isNaN(value))
            value = 0
            
        return value;
    }
    
    $scope.amountCalculationexchange= function(exchagerate,index,row){
		logger.clearNew();
        if(exchagerate>0){
            if(parseFloat(exchagerate) < row.fromCurrency || parseFloat(exchagerate) > row.toCurrency){
                logger.logErrorNew("Row "+row.siNo+" : Please Enter Exchange Rate Between "+row.fromCurrency+" and "+
                        row.toCurrency);      
                row.exchangeRate=0;
            }else{
                if(isNaN(parseFloat(row.tcAmount, 10))){
                    if(isNaN(parseFloat(row.bcAmount, 10))){
                        var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate))*100)/100;
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate))*100)/100;
                        
                        row.bcAmount = parseFloat(bcAmt).toFixed(2);
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }else{
                        var tcAmt =  Math.floor(((isNaN(parseFloat(row.bcAmount, 10))?0:row.bcAmount) * parseFloat(exchagerate))*100)/100;
                        row.tcAmount = parseFloat(tcAmt).toFixed(2);
                    }
                }else {
                    var bcAmt = Math.floor(((isNaN(parseFloat(row.tcAmount, 10))?0:row.tcAmount) / parseFloat(exchagerate))*100)/100;
                    row.bcAmount = parseFloat(bcAmt).toFixed(2);
                }
             
                $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
            }
            
        }else{
            row.bcAmount = 0;
            $scope.calculateTotalAmount($scope.mdaAccounting.otherCreditDetail);
        }
    }
    
    $scope.calculateTotalAmount = function(credittables){
        var totalBCAmount=0.0,totalTCAmount=0.0;
        angular.forEach(credittables, function(row, index) {
            totalBCAmount = totalBCAmount+parseFloat(row.bcAmount);
            totalTCAmount = totalTCAmount+parseFloat(row.tcAmount);
        });
        $scope.totalTCAmount = totalTCAmount.toFixed(2);
        $scope.totalBCAmount = totalBCAmount.toFixed(2);
    };
    
    $scope.totalAmountCalculation = function(){
        var crDtlRowDatas = $scope.mdaAccounting.otherCreditDetail;
        var bcAmt=0,tcAmt=0;
        angular.forEach(crDtlRowDatas, function (item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].bcamount);
            tcAmt += parseFloat(crDtlRowDatas[key].tcamount);
            $scope.mdaAccounting.totalBCAmount=bcAmt.toFixed(2);
            $scope.mdaAccounting.totalTCAmount=tcAmt.toFixed(2);
           
         });

    }
   
    $scope.confirmDialogOCR  = function() {
		logger.clearNew();
        var count = 0;
        for(var i = 0; i<$scope.mdaAccounting.otherCreditDetail.length; i++){
         if($scope.mdaAccounting.otherCreditDetail[i].accountHeadCode){
             if($scope.mdaAccounting.otherCreditDetail[i].voyageNo){
                    count++;
          }else{
              logger.logErrorNew(+i+1+"-Please select Voyage");
          } 
         }else{
             logger.logErrorNew(+i+1+"-Please select Account Name"); 
         }  
       }  
    if ((Math.floor($stateParams.bcAmount) == Math.floor($scope.totalBCAmount))) {
        if(count == $scope.mdaAccounting.otherCreditDetail.length){
            $http.post('app/mdaaccounting/approveOtherCredit', $scope.mdaAccounting).success(function(datas) {
                if (datas.message != null && datas.message != '' && datas.success == false) {
        
                    logger.logErrorNew(datas.message);
                  
                } else {
                    logger.logSuccess("Other Credit of "+$scope.mdaAccounting.weekNo+" Approved successfully");
                    // $state.go($state.current, {}, {reload: true});
                    $location.path('/controlscreen/mda');
                }
            }).error(function(datas) {
                logger.logError("Error Please Try Again");
            });
        }
        
        }else{
        
        logger.logErrorNew("BC Amount Should Be Same");
     } 
    }
    
    //Added By Gokul
    $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
        $scope.subAccountCodeList = datas;
        }).error(function(datas) {
    });  
    
    $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
        $scope.currencyList = datas;
        }).error(function(datas) {
    });
    $scope.cancel = function() {
        $state.go('app.finance.transaction.disbursementaccounting.mda');
    }
});

app.controller('othercredittableCtrl', function($scope,$http, $filter,logger,$timeout,$stateParams){
    
    $scope.$watch('$stateParams.companyCode', function(newValue, oldValue) {
        $http.get('app/commonUtility/voyageListByCompany?company='+newValue).success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
        });
    });
    
  //watch
    $scope.$watch('mdaAccounting.otherCreditDetail[trIndex].accountHeadCode', function(newValue, oldValue) {
        debugger
        $scope.mdaAccounting.vendorCurrencyCode = '';
        $scope.mdaAccounting.subaccountHeadCode = '';
        $scope.mdaAccounting.exgRate = 0;
        if(newValue!=undefined){
            if(newValue == "20010001" || newValue == '10070002' || newValue == '10120001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008'){
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].subAcctDisable = false;
                }
            else {
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].subAcctDisable = true;
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].subaccountHeadCode = '';
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].vendorCurrencyCode = '';
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].exchangeRate = $stateParams.exchangeRate;
            }
        }
        
    });
    
    $scope.$watch('mdaAccounting.otherCreditDetail[trIndex].subaccountHeadCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if($scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode == '20010001' || $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='10090017'||
                    $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='10120001' || $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='10070004' ||
                    $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='10070002' ||$scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='20010004' ||
                    $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='20010002' ||$scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='20050015' ||
                    $scope.mdaAccounting.otherCreditDetail[$scope.$index].accountHeadCode=='10040004'){
                $http.get('app/commonUtility/getSupplierCurrency?supplierCode='+newValue).success(function(data) {
                    if(data.success){
                        
                            $scope.mdaAccounting.otherCreditDetail[$scope.$index].vendorCurrencyCode=data.currencyCode;
                        if(data.isAgent =='Y' && $scope.mdaAccounting.otherCreditDetail[$scope.$index].companyCode =='C0001')
                            $scope.mdaAccounting.otherCreditDetail[$scope.$index].isCurrencyBlocked=true;
                        else
                            $scope.mdaAccounting.otherCreditDetail[$scope.$index].vendorCurrencyCode=data.currencyCode;
                            $scope.mdaAccounting.otherCreditDetail[$scope.$index].isCurrencyBlocked=false;
                    }else{
                        $scope.mdaAccounting.otherCreditDetail[$scope.$index].isCurrencyBlocked=false;
                    }
                }).error(function(data) {
                });
            }else{
                $scope.mdaAccounting.otherCreditDetail[$scope.$index].isCurrencyBlocked=false;
            }
        }else{
            
        }
    });
    
    $scope.$watch('mdaAccounting.otherCreditDetail[trIndex].vendorCurrencyCode', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                // get exchange rate for currency
                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                    if (data.success) {
                        $scope.mdaAccounting.otherCreditDetail[$scope.$index].fromCurrency = data.fromCurrency;
                        $scope.mdaAccounting.otherCreditDetail[$scope.$index].toCurrency = data.toCurrency;
                        $scope.mdaAccounting.otherCreditDetail[$scope.$index].exchangeRate = data.exchangeRate;
                        $scope.amountCalculationexchange(data.exchangeRate, [ $scope.$index ], $scope.mdaAccounting.otherCreditDetail[$scope.$index]);
                    } else {
                        $scope.mdaAccounting.otherCreditDetail[$scope.$index].exchangeRate = $stateParams.exchangeRate;
                    }
                }).error(function(data) {
                });
            }
    });
    
});    

