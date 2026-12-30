'use strict';
app.factory('INVOICEGENERATE', function($http, $q, logger) {
    var INVOICEGENERATE = new Object();
    INVOICEGENERATE.getSectorList = function(i) {
        var sectorData = $q.defer();
        var sectorList;
        $http.post('invoiceGenerate/listService').success(function(data) {
            sectorList = data.lInvoiceGenarateService;
            sectorData.resolve(sectorList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return sectorData.promise
    }

    INVOICEGENERATE.getVesselList = function(j) {
        var vesselData = $q.defer();
        var vesselList;
        $http.post('invoiceGenerate/listVessel').success(function(data) {
            vesselList = data.lInvoiceGenarateVessel;
            vesselData.resolve(vesselList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return vesselData.promise
    }

    INVOICEGENERATE.getVoyageDefaultList = function(k) {
        var voyageData = $q.defer();
        var voyageList;
        $http.post('invoiceGenerate/listDefaultVoyage').success(function(data) {
            voyageList = data.lInvoiceGenarateDefaultVoyage;
            voyageData.resolve(voyageList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise

    }
    INVOICEGENERATE.getVoyageList = function(invoiceGenerateData) {
        var voyageData = $q.defer();
        var voyageList;
        $http.get('app/commonUtility/voyageList?vesselCode='+invoiceGenerateData.vesselCode).success(function(data) {
            voyageList = data;
            voyageData.resolve(voyageList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return voyageData.promise
    }

    INVOICEGENERATE.getpolList = function(invoiceGenerateData) {
        var polData = $q.defer();
        var polList;
        $http.post('invoiceGenerate/listPolPod?voyageId=' + invoiceGenerateData.voyageId).success(function(data) {
            polList = data.lInvoiceGenaratePol;
            
            polData.resolve({
                polList: polList,
                agent: data.agent
            });

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return polData.promise
    }

    INVOICEGENERATE.getpodList = function(invoiceGenerateData) {
        var podData = $q.defer();
        var podList;
        $http.post('invoiceGenerate/listPolPod?voyageId=' + invoiceGenerateData.voyageId).success(function(data) {
            podList = data.lInvoiceGenaratePod;
            podData.resolve(podList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return podData.promise
    }

    INVOICEGENERATE.getslotList = function(invoiceGenerateData) {
        var slotData = $q.defer();
        var slotList;
        $http.post('invoiceGenerate/listPolPod?voyageId=' + invoiceGenerateData.voyageId).success(function(data) {
            slotList = data.lInvoiceGenarateSlot;
            console.log("DI");
            console.log(data.lInvoiceGenarateSlot);
            slotData.resolve(slotList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return slotData.promise
    }

    INVOICEGENERATE.getcustomerList = function(invoiceGenerateData) {
        var customerData = $q.defer();
        var customerList;
        $http.post('invoiceGenerate/listPolPod?voyageId=' + invoiceGenerateData.voyageId).success(function(data) {
            console.log("LI");
            console.log(data.lInvoiceGenarateCustomer);
            customerList = data.lInvoiceGenarateCustomer;
            customerData.resolve(customerList);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        return customerData.promise
    }

    return INVOICEGENERATE;
});

app.controller('invoiceGenerateController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties, INVOICEGENERATE) {
    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

    if (window.localStorage.getItem('ivgenerate') == $scope.currentURL) {
        alert('window ' + $scope.currentURL + ' is already opened');

        setTimeout(window.close(), 1000);

    } else {
        window.localStorage.setItem('ivgenerate', $scope.currentURL);
    }
    $(window).unload(function() {
        localStorage.removeItem('ivgenerate');
    });


    $scope.invoiceGenerateData = {
        sectorCode : '',
        sectorName : '',
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        pol : '',
        pod : '',
        slot : '',
        customer : '',
    };
    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.slotList = [];
    $scope.customerList = [];
    $scope.activity;
    $scope.company;
    $scope.service;

    $scope.selectedSlotList = {
        vesselCode : '',
        voyageCode : '',
        pol : '',
        polSeqNumber : '',
        pod : ''

    };

    $scope.tempList = INVOICEGENERATE.getSectorList();

    $scope.tempList.then(function(data) {
        $scope.sectorList = data;
    });

    $scope.tempList1 = INVOICEGENERATE.getVesselList();

    $scope.tempList1.then(function(data) {
        $scope.vesselList = data;
    });

    $scope.tempList2 = INVOICEGENERATE.getVoyageDefaultList();

    $scope.tempList2.then(function(data) {
        $scope.voyageList = data;
    });

    $scope.$watch('invoiceGenerateData.vesselCode', function(newValue, oldValue) {

        $scope.invoiceGenerateData.voyageId = ''
        $scope.invoiceGenerateData.pol = ''
        $scope.invoiceGenerateData.pod = ''
        $scope.invoiceGenerateData.slot = ''
        $scope.invoiceGenerateData.customer = ''

        $scope.voyageList = [];
        $scope.polList = [];
        $scope.podList = [];
        $scope.slotList = [];
        $scope.customerList = [];

        if (newValue != '') {
            $scope.getVoyageList();
        }
    });

    $scope.getVoyageList = function() {
        $scope.tempList = INVOICEGENERATE.getVoyageList($scope.invoiceGenerateData);
        $scope.tempList.then(function(data) {
            $scope.voyageList = data;
        });

    };
$scope.agent=false;

$scope.agentcheck = function(){
	$http.post('invoiceGenerate/agentcheck' ).success(function(data) {
    $scope.agent=data;

}).error(function(data) {
    logger.logError("Error Please Try Again");
}); 
	}

$scope.agentcheck();

    $scope.$watch('invoiceGenerateData.voyageId', function(newValue, oldValue) {

        $scope.invoiceGenerateData.pol = ''
        $scope.invoiceGenerateData.pod = ''
        $scope.invoiceGenerateData.slot = ''
        $scope.invoiceGenerateData.customer = ''

        $scope.polList = [];
        $scope.podList = [];
        $scope.slotList = [];
        $scope.customerList = [];

        if (newValue != '') {
            // $scope.getOnchangeVesselList();
            $scope.getpolList();
            $scope.getpodList();
            $scope.getslotList();
            $scope.getcustomerList();
            $scope.getActivityList($scope.invoiceGenerateData.voyageId);

        }
    });

    $scope.getpolList = function() {
        $scope.tempList = INVOICEGENERATE.getpolList($scope.invoiceGenerateData);
        $scope.tempList.then(function(data) {
            $scope.polList = data.polList;
            $scope.agent=data.agent;
            if (!$scope.polList || $scope.polList.length === 0) {
                logger.logError("The POL is Not Declared");
                return;
            }
        });
    };

    $scope.getpodList = function() {
        $scope.tempList = INVOICEGENERATE.getpodList($scope.invoiceGenerateData);
        $scope.tempList.then(function(data) {
            $scope.podList = data;
        });

    };

    $scope.getslotList = function() {
        $scope.tempList = INVOICEGENERATE.getslotList($scope.invoiceGenerateData);
        $scope.tempList.then(function(data) {
            $scope.slotList = data;
        });

    };

    $scope.getcustomerList = function() {
        $scope.tempList = INVOICEGENERATE.getcustomerList($scope.invoiceGenerateData);
        $scope.tempList.then(function(data) {
            console.log(data);
            $scope.customerList = data;
        });

    };

    // //////////////view function//////////////////////////////
    $scope.view = function(data) {
        // sharedProperties.setObject(data);
        // $state.go('app.finance.invoice.invoiceView');
        if ($scope.invoiceGenerateData.voyageId == '') {
            logger.logError("Please select voyage");
        } 
        else if($scope.agent && $scope.invoiceGenerateData.pol == '' ){
        	logger.logError(" Agent Login POL is Manditory Please select POL");
        }
        else {
            $location.url('/invoice/invoiceView?vesselCode=' + $scope.invoiceGenerateData.vesselCode + '&voyageId=' + $scope.invoiceGenerateData.voyageId + '&pol=' + $scope.invoiceGenerateData.pol + '&slot=' + $scope.invoiceGenerateData.slot + '&pod=' + $scope.invoiceGenerateData.pod);
        }
    }

    $scope.Bulkview = function(data) {
        if ($scope.invoiceGenerateData.voyageId == '') {
            logger.logError("Please select voyage");
        } else {
            var url = 'invoiceGenerate/bulkView';
            var viewData = $scope.invoiceGenerateData;
            $http.post(url, viewData).success(function(data) {
                if (data) {
                    $location.url('/invoice/invoiceBulkView?vesselCode=' + $scope.invoiceGenerateData.vesselCode + '&voyageId=' + $scope.invoiceGenerateData.voyageId);
                }
            }).error(function(data) {
                logger.logError("Please Try Again");
            });
        }
    }

    // ///////////Reset function////////////////

    $scope.reset = function() {
        $state.reload();
    }

    $scope.getActivityList = function(data) {

        var url1 = 'invoiceGenerate/activityList?voyageId=' + data;

        $http.post(url1).success(function(data) {
            console.log(data);
            // if (data.success == true &&
            // !utilsService.isUndefinedOrNull(data.lBunkerRequest))
            // {
            $scope.activity = data.activity;
            $scope.company = data.companyName;
            $scope.service = data.service;
            // $scope.FetchingValues1(sharedProperties.getObject());
            // }

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

});

// invoiceView.js

'use strict';
app.controller('invoiceViewController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog, $controller) {

    $scope.displayCollection = [];
    $scope.rowCollection = [];
    $scope.showEmptyLabel = false;
    $scope.selection = [];
    $scope.getCountryList1 = [];
    $scope.countryList = [];
    $scope.checklist = [];
    $scope.color = false;
    $scope.BTLsubslotBLList =[];
    $scope.BTLsubslotGOAtoCMBBLList = [];
    $scope.BTLsubslotCMBtoGOABLList = [];
    $scope.invoiceGenerateData = {

        submitVesselName : '',
        submitVoyageId : '',
        companyCode : '',
        taxStatus : '',
        submitMlo : '',
        submitSlot : '',
        submitShortMlo : '',
        submitPayer : '',
        submitShortPayer : '',
        submitPol : '',
        submitPod : '',
        submitBlno : '',
        submithidBlno : '',
        quotationNo : '',
        sailingDate : '',
        currency : '',
        exRate : '',
        submitTranshipment : '',
        qutoRemarks : '',
        flsRemarks : '',
        allInRate : false,
    

    };

    $scope.getinvoiceGenerateData = {
        vesselCode : '',
        voyageId : '',
        pol : '',
        pod : '',
        slot : '',
        customer : '',
        company_code : '',

    };

    $scope.getinvoiceGenerateData.vesselCode = $location.search().vesselCode;
    $scope.getinvoiceGenerateData.voyageId = $location.search().voyageId;
    $scope.getinvoiceGenerateData.pol = $location.search().pol;
    $scope.getinvoiceGenerateData.pod = $location.search().pod;
    $scope.getinvoiceGenerateData.slot = $location.search().slot;

    $scope.sendList = [];
    
   
    $scope.getList = function() {
        
      
        $scope.rowCollection = [];
        $scope.countryList = [];
        var url = 'invoiceGenerate/view';
        var viewData = $scope.getinvoiceGenerateData;
        $http.post(url, viewData).success(function(data) {
            console.log(viewData);
            console.log(data.lInvoiceGenarateShowList);
            $scope.rowCollection = $scope.rowCollection.concat(data.lInvoiceGenarateShowList);
            $scope.countryList = $scope.countryList.concat(data.lCountryCodeForInvoice);
            $scope.message = data.messages;
            if ($scope.message != "null" && $scope.message != "") {
                var msg = $scope.message + "";
                logger.logError(msg);
            }
            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
            $scope.showingAlert($scope.rowCollection);
            var BTLsubslotGOAPorts = ['INMRM','INGOA'];
            var BTLsubslotCMBPorts = ['SAGT','JCT','CICT'];
//            for (var j = 0; j < $scope.rowCollection; j++) {
//                ///for filtering goa to cmb loading and vice versa
//                if (data[j].submitSubSlot == 'BTL' && data[j].service=='IWCS' && BTLsubslotGOAPorts.indexOf(data[j].submitPol) > -1 && BTLsubslotCMBPorts.indexOf(data[j].submitPod) > -1) {
//                    $scope.BTLsubslotGOAtoCMBBLList.push(data[j].submitBlno);
//                }else if(data[j].submitSubSlot == 'BTL' && data[j].service=='IWCS' && BTLsubslotCMBPorts.indexOf(data[j].submitPol) > -1 && BTLsubslotGOAPorts.indexOf(data[j].submitPod) > -1){
//                    $scope.BTLsubslotCMBtoGOABLList.push(data[j].submitBlno);
//                }
//            }
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        debugger;
       
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });


    $scope.generateInvoice = function(data) {
        for ( var i = 0; i < data.length; i++) {
            if (data[i].checkalt1) {
                var invoiceGenerateData = {};
                console.log("LPO==" + data[i].lpo)
                invoiceGenerateData.submitVesselName = $scope.getinvoiceGenerateData.vesselCode;
                invoiceGenerateData.submitVoyageId = $scope.getinvoiceGenerateData.voyageId;
                invoiceGenerateData.companyCode = data[i].companyCode;
                invoiceGenerateData.taxStatus = data[i].taxStatus;
                invoiceGenerateData.submitShortMlo = data[i].submitShortMlo;
                invoiceGenerateData.submitMlo = data[i].submitMlo;
                invoiceGenerateData.submitPayer = data[i].submitPayer;
                invoiceGenerateData.submitShortPayer = data[i].submitShortPayer;
                invoiceGenerateData.submitPol = data[i].submitPol;
                invoiceGenerateData.submitPod = data[i].submitPod;
                invoiceGenerateData.submitSlot = data[i].submitSlot;
                invoiceGenerateData.submitShortSlot = data[i].submitShortSlot;
                invoiceGenerateData.submitBlno = data[i].submitBlno;
                invoiceGenerateData.submithidBlno = data[i].submitHidBlno;
                invoiceGenerateData.quotationNo = data[i].submitQuotationNo;
                invoiceGenerateData.sailingDate = data[i].submitSailingDate;
                invoiceGenerateData.currency = data[i].submitCurrency;
                invoiceGenerateData.exRate = data[i].submitex_rate;
                invoiceGenerateData.quoteCurrency = data[i].quoteCurrency;
                invoiceGenerateData.quoteCurrencyExRate = data[i].quoteCurrencyExRate;
                invoiceGenerateData.submitTranshipment = data[i].submitTranshipment;
                invoiceGenerateData.qutoRemarks = data[i].submitQuotRemarks;
                invoiceGenerateData.flsRemarks = data[i].submitFLSRemarks;
                invoiceGenerateData.submitDisableMode = data[i].submitDisableMode;
                invoiceGenerateData.submitSubSlot = data[i].submitSubSlot;
                invoiceGenerateData.submitLpo = '';
                invoiceGenerateData.allInRate = data[i].allInRate || false;
                $scope.sendList.push(invoiceGenerateData);
                
                
            }
        }
        for( var i = 0; i < $scope.sendList.length; i++){
            
        }
        if ($scope.sendList.length > 0) {
            $http.post('invoiceGenerate/List', $scope.sendList).success(function(data) {
                if (data) {
                    // $state.go('app.finance.invoice.invoiceList');
                    $location.url('/invoice/invoiceList?vesselCode=' + $scope.getinvoiceGenerateData.vesselCode + '&voyageId=' + $scope.getinvoiceGenerateData.voyageId);
                }
            }).error(function(data) {
                logger.logError("Please select to generate invoice");
            })
        } else {
            logger.logError("Please select to generate invoice");
        }
    };
    
    $scope.onSubmitPrintPreview = function(data) {
        $scope.sendList=[];
        for ( var i = 0; i < data.length; i++) {
            if (data[i].checkalt1) {
                var invoiceGenerateData = {};
                console.log("LPO==" + data[i].lpo)
                invoiceGenerateData.submitVesselName = $scope.getinvoiceGenerateData.vesselCode;
                invoiceGenerateData.submitVoyageId = $scope.getinvoiceGenerateData.voyageId;
                invoiceGenerateData.companyCode = data[i].companyCode;
                invoiceGenerateData.taxStatus = data[i].taxStatus;
                invoiceGenerateData.submitShortMlo = data[i].submitShortMlo;
                invoiceGenerateData.submitMlo = data[i].submitMlo;
                invoiceGenerateData.submitPayer = data[i].submitPayer;
                invoiceGenerateData.submitShortPayer = data[i].submitShortPayer;
                invoiceGenerateData.submitPol = data[i].submitPol;
                invoiceGenerateData.submitPod = data[i].submitPod;
                invoiceGenerateData.submitSlot = data[i].submitSlot;
                invoiceGenerateData.submitShortSlot = data[i].submitShortSlot;
                invoiceGenerateData.submitBlno = data[i].submitBlno;
                invoiceGenerateData.submithidBlno = data[i].submitHidBlno;
                invoiceGenerateData.quotationNo = data[i].submitQuotationNo;
                invoiceGenerateData.sailingDate = data[i].submitSailingDate;
                invoiceGenerateData.currency = data[i].submitCurrency;
                invoiceGenerateData.exRate = data[i].submitex_rate;
                invoiceGenerateData.submitTranshipment = data[i].submitTranshipment;
                invoiceGenerateData.qutoRemarks = data[i].submitQuotRemarks;
                invoiceGenerateData.flsRemarks = data[i].submitFLSRemarks;
                invoiceGenerateData.submitDisableMode = data[i].submitDisableMode;
                invoiceGenerateData.submitSubSlot = data[i].submitSubSlot;
                invoiceGenerateData.submitLpo = '';
                invoiceGenerateData.allInRate = data[i].allInRate || false;
                $scope.sendList.push(invoiceGenerateData);
            }
        }
        for( var i = 0; i < $scope.sendList.length; i++){
            
        }
        if($scope.sendList.length !=0){
        if ($scope.sendList.length <= 1) {
            $http.post('invoiceGenerate/ListPrintPreview', $scope.sendList).success(function(result) {
                if (result) {
                    var selection='both';
                    console.log(result.invoiceNumber);
                    var printinvoicevalue=result.invoiceNumber;
                    var url = 'app/invoice/printPreview?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
                    var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                    wnd.print();
                }
            }).error(function(result) {
                logger.logError("Error in proforma invoice");
            })
        } else {
            logger.logError("Please select one invoice to preview");
        }
        }else {
            logger.logError("Please select to print proforma invoice");
        }
    };

    $scope.gotoInvoiceSummary = function(objectItem) {

        /*
         * $scope.sendList.push(objectItem);
         * $scope.sendList.push($scope.getinvoiceGenerateData);
         * 
         * sharedProperties.setObject($scope.sendList);
         * $state.go('app.finance.invoice.invoiceSummary');
         */

        $location.url('/invoice/invoiceSummary?vesselCode=' + $scope.getinvoiceGenerateData.vesselCode + '&voyageId=' + $scope.getinvoiceGenerateData.voyageId + '&summryPol=' + objectItem.submitPol + '&summryPod=' + objectItem.submitPod + '&summryBlno=' + objectItem.submitBlno + '&summryQuotationNo=' + objectItem.submitQuotationNo + '&summryex_rate=' + objectItem.submitex_rate + '&summaryCurrency=' + objectItem.submitCurrency + '&submitShortMlo=' + objectItem.submitShortMlo + '&submitShortPayer=' + objectItem.submitShortPayer + '&submitFLSRemarks=' + objectItem.submitFLSRemarks);

    }

    $scope.showingAlert = function(data) {

        var flag = [];
        var flag1 = 0, flag2 = 0, flag3 = 0, flag4 = 0;
        var billNos = "Nil";
        var billSlotVariance = "Nil";
        var billRefer = "Nil";
        var len = data.length;
        for ( var i = 0; i < len; i++) {

            var mode = data[i].submitDisableMode;
            if (mode == "Yes") {
                flag[i] = "ofalert";

            } else if (mode == "RED") {
                flag[i] = "slotalert";

                if (billSlotVariance == "Nil") {
                    billSlotVariance = data[i].submitHidBlno;

                } else {

                    billSlotVariance += ", " + data[i].submitHidBlno;

                }
            }

            else if (mode == "IMCO") {
                flag[i] = "imcoalert";
                $scope.color = true;
                if (billNos == "Nil") {
                    billNos = data[i].submitHidBlno;

                } else {

                    billNos += ", " + data[i].submitHidBlno;

                }

            }

            else if (mode == "REFER") {
                flag[i] = "referalert";
                $scope.color = true;
                if (billRefer == "Nil") {
                    billRefer = data[i].submitHidBlno;

                } else {

                    billRefer += ", " + data[i].submitHidBlno;

                }

            }
        }

        for ( var j = 0; j < flag.length; j++) {
            if (flag[j] == "ofalert") {
                flag1++;
            } else if (flag[j] == "slotalert") {
                flag2++;
            } else if (flag[j] == "referalert") {
                flag4++;
            }

        }
        if (flag1 > 0) {
            logger.logError("Please check if Ocean freight is available in quotation for the Records which are disabled ");

        }
        if (flag2 > 0) {
            var a = billSlotVariance + "";
            var text = "FLS Slot Variance exist for this BL No " + a;
            logger.logError(text);

        }

        if (flag3 > 0) {
            var a = billNos + "";
            var text = "IMCO Surcharge is not defined in Quotation for these BLs " + a;
            logger.logError(text);

        }

        if (flag4 > 0) {
            var a = billRefer + "";
            var text = "Please check if Refer Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

    }

    $scope.makeBTLFalse = function(lst,indx){
        for(var i=0;i<lst.length;i++){
            if( lst[i].submitSubSlot=='BTL' && lst[i].submitPod==lst[indx].submitPod &&   lst[i].submitPol==lst[indx].submitPol && lst[i].submitShortPayer==lst[indx].submitShortPayer && lst[i].submitBlno!=lst[indx].submitBlno && lst[i].submitQuotationNo==lst[indx].submitQuotationNo){
                lst[i].checkalt1=false;
            }
        }
    }
    
    $scope.checkAlert = function(list,index) {
        var sailDate = list[index].submitSailingDate;
        $scope.subSlt = 'BTL';
        if(moment(sailDate, "DD/MM/YYYY")>moment("23/12/2017", "DD/MM/YYYY") && (list[index].submitSubSlot=='BOX')){
            $scope.subSlt = 'BOX';
        }
        if(list[index].submitSubSlot=='XPF'){
            $scope.subSlt = 'XPF';
        }
        if(list[index].submitSubSlot=='TWF'){
            $scope.subSlt = 'TWF';
        }
        if(list[index].submitSubSlot=='FPL'){
            $scope.subSlt = 'FPL';
        }
        var BTLselectValue = list[index].checkalt1;
        var BTLsubslotPorts = ['INMRM','INGOA','SAGT','JCT','CICT'];
        var BTLsubslotCMBPorts = ['SAGT','JCT','CICT'];
        var jebelPorts = ['AEJE1','AEJE2','AEJE3','AEJE4'];
        var UMQSARPorts = ['IQSG','IQSP','UQR','IQUQC','IQSK','IQSS','ICT','IQBGT'];
        if($scope.subSlt!='XPF' && $scope.subSlt!='FPL'){
        if(list[index].service=='IWCS' && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='BTL' ||$scope.subSlt=='BOX' ) && BTLsubslotPorts.indexOf(list[index].submitPod)>-1 &&   BTLsubslotPorts.indexOf(list[index].submitPol)>-1){
            ///////FOR BTL/BOX SUBSLOT IWCS sector for CMB to GOA and vice versa///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && list[j].service=='IWCS' && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true && list[i].service=='IWCS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotPorts.indexOf(list[i].submitPod)>-1 &&   BTLsubslotPorts.indexOf(list[i].submitPol)>-1){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && list[i].service=='IWCS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotPorts.indexOf(list[i].submitPod)>-1 &&   BTLsubslotPorts.indexOf(list[i].submitPol)>-1){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if( (list[index].service=='IWCS' || list[index].service=='CCG SERVICE' ) && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='BTL' ||$scope.subSlt=='BOX' )  && BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INCOK' ){
            ///////FOR BTL/BOX SUBSLOT IWCS sector or CCG SERVICE for COCHIN TO CMB ///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && (list[j].service=='CCG SERVICE' || list[j].service=='IWCS') && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
                if(list[i].checkalt1==true && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS')&& list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS') && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&    list[i].submitPol=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if( list[index].service=='WIS' && list[index].submitSubSlot==$scope.subSlt && $scope.subSlt=='BOX' && BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INCOK' ){
            ///////FOR BTL/BOX SUBSLOT IWCS sector or CCG SERVICE for COCHIN TO CMB ///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && list[j].service=='WIS' && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
                if(list[i].checkalt1==true && list[i].service=='WIS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && list[i].service=='WIS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&    list[i].submitPol=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if(list[index].service=='WIS' && list[index].submitSubSlot==$scope.subSlt && $scope.subSlt=='BOX'  && BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INCOK' ){
            ///////FOR BTL/BOX SUBSLOT CCG SERVICE OR IWCS sector for CMB TO COCHIN///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && (list[j].service=='WIS' || list[j].service=='IWCS') && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true && list[i].service=='WIS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && list[i].service=='WIS' && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if( (list[index].service=='CCG SERVICE' || list[index].service=='IWCS') && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='BTL' ||$scope.subSlt=='BOX' ) && BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INCOK' ){
            ///////FOR BTL/BOX SUBSLOT CCG SERVICE OR IWCS sector for CMB TO COCHIN///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && (list[j].service=='CCG SERVICE' || list[j].service=='IWCS') && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS') && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS')  && list[i].submitSubSlot==$scope.subSlt && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INCOK'){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if(list[index].service=='CCG SERVICE' && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='BTL' ||$scope.subSlt=='BOX' ||$scope.subSlt=='TWF') && ((BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INKRI') ||(BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INKRI')) ){
      ///////FOR BOX,BTL,TWF SUBSLOT CCG SERVICE sector for INKRI TO CMB and VV///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && list[j].service=='CCG SERVICE' && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true && list[i].service=='CCG SERVICE' && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI')) ){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && list[i].service=='CCG SERVICE' && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI'))){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
    }
        else if((list[index].service=='CCG SERVICE' ||list[index].service=='IWCS') && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='BTL' || $scope.subSlt=='BOX' ) && ((BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INIXE') ||(BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INIXE')) ){
            ///////FOR BTL SUBSLOT IWCS sector for INIXE TO CMB and VV///////////
                  for(var j=0;j<list.length;j++){
                      if( list[j].submitSubSlot==$scope.subSlt && (list[j].service=='CCG SERVICE' || list[j].service=='IWCS') && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                          list[j].checkalt1=false;
                      }
                  }
                  list[index].checkalt1=true;
                  
                  for(var i=0;i<list.length;i++){
                  //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
                  if(list[i].checkalt1==true && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS') && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INIXE') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INIXE')) ){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=BTLselectValue;
                          }
                      }
                  }
                  if(list[i].checkalt1==false && (list[i].service=='CCG SERVICE' || list[i].service=='IWCS') && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INIXE') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INIXE'))){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=false;
                          }
                      }
                  }
              }
          }
    }else if($scope.subSlt=='XPF' && $scope.subSlt!='FPL'){
        if(list[index].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INVTZ') || (BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INVTZ')) ){
            ///////FOR XPF SUBSLOT  for INVTZ TO CMB and VICEVERSA///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true &&  list[i].submitSubSlot==$scope.subSlt && ( (BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 && list[i].submitPol=='INVTZ') || (list[i].submitPod=='INVTZ' && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1)) ) {
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false &&  list[i].submitSubSlot==$scope.subSlt && ( (BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 && list[i].submitPol=='INVTZ') || (list[i].submitPod=='INVTZ' && BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1)) ){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
        }
        else if(list[index].service=='CCG SERVICE' && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='XPF') && ((BTLsubslotCMBPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INKRI') ||(BTLsubslotCMBPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INKRI')) ){
            ///////FORXPF SUBSLOT CCG SERVICE sector for INKRI TO CMB and VV///////////
                  for(var j=0;j<list.length;j++){
                      if( list[j].submitSubSlot==$scope.subSlt && list[j].service=='CCG SERVICE' && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                          list[j].checkalt1=false;
                      }
                  }
                  list[index].checkalt1=true;
                  
                  for(var i=0;i<list.length;i++){
                  //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
                  if(list[i].checkalt1==true && list[i].service=='CCG SERVICE' && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI')) ){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=BTLselectValue;
                          }
                      }
                  }
                  if(list[i].checkalt1==false && list[i].service=='CCG SERVICE' && list[i].submitSubSlot==$scope.subSlt && ((BTLsubslotCMBPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (BTLsubslotCMBPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI'))){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=false;
                          }
                      }
                  }
              }
          }
        else if( (list[index].service=='CCG SERVICE' || list[index].service=='PIX2' ) && list[index].submitSubSlot==$scope.subSlt && ($scope.subSlt=='XPF') && ((jebelPorts.indexOf(list[index].submitPod)>-1 &&   list[index].submitPol=='INKRI') ||(jebelPorts.indexOf(list[index].submitPol)>-1 &&   list[index].submitPod=='INKRI')) ){
            ///////FORXPF SUBSLOT CCG SERVICE sector for INKRI TO JAL and VV///////////
                  for(var j=0;j<list.length;j++){
                      if( list[j].submitSubSlot==$scope.subSlt && ( list[j].service=='CCG SERVICE' || list[j].service=='PIX2' ) && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                          list[j].checkalt1=false;
                      }
                  }
                  list[index].checkalt1=true;
                  
                  for(var i=0;i<list.length;i++){
                  //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
                  if(list[i].checkalt1==true && ( list[i].service=='CCG SERVICE' || list[i].service=='PIX2' ) && list[i].submitSubSlot==$scope.subSlt && ((jebelPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (jebelPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI')) ){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=BTLselectValue;
                          }
                      }
                  }
                  if(list[i].checkalt1==false && ( list[i].service=='CCG SERVICE' || list[i].service=='PIX2' ) && list[i].submitSubSlot==$scope.subSlt && ((jebelPorts.indexOf(list[i].submitPod)>-1 &&   list[i].submitPol=='INKRI') || (jebelPorts.indexOf(list[i].submitPol)>-1 &&   list[i].submitPod=='INKRI'))){
                      for(var j=0;j<list.length;j++){
                          if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                              list[j].checkalt1=false;
                          }
                      }
                  }
              }
          }
        else{
      ///////FOR XPF SUBSLOT UAE_UMQ sector for UMQ TO JABEL PORTS and VICEVERSA///////////
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && (  list[j].service=='BMS' || list[j].service=='JJS') && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true && (  list[i].service=='BMS' || list[i].service=='JJS')  && list[i].submitSubSlot==$scope.subSlt && ( (UMQSARPorts.indexOf(list[i].submitPod)>-1 && jebelPorts.indexOf(list[i].submitPol)>-1) || (jebelPorts.indexOf(list[i].submitPod)>-1 && UMQSARPorts.indexOf(list[i].submitPol)>-1)) ) {
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false && (  list[i].service=='BMS' || list[i].service=='JJS')  && list[i].submitSubSlot==$scope.subSlt && ( (UMQSARPorts.indexOf(list[i].submitPod)>-1 && jebelPorts.indexOf(list[i].submitPol)>-1) || (jebelPorts.indexOf(list[i].submitPod)>-1 && UMQSARPorts.indexOf(list[i].submitPol)>-1)) ){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
        }
        
    }else if($scope.subSlt=='FPL'){

        if(list[index].submitSubSlot==$scope.subSlt ){
            for(var j=0;j<list.length;j++){
                if( list[j].submitSubSlot==$scope.subSlt && list[index].submitPod==list[j].submitPod &&   list[index].submitPol==list[j].submitPol){
                    list[j].checkalt1=false;
                }
            }
            list[index].checkalt1=true;
            
            for(var i=0;i<list.length;i++){
            //////for selection of BL with same quotation selected by user with same quotation no,pol,pod,BTL subslot,payer with diff BL
            if(list[i].checkalt1==true &&  list[i].submitSubSlot==$scope.subSlt && (list[index].submitPod==list[i].submitPod &&   list[index].submitPol==list[i].submitPol) ) {
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=BTLselectValue;
                    }
                }
            }
            if(list[i].checkalt1==false &&  list[i].submitSubSlot==$scope.subSlt && (list[index].submitPod==list[i].submitPod &&   list[index].submitPol==list[i].submitPol)  ){
                for(var j=0;j<list.length;j++){
                    if( list[j].submitSubSlot==$scope.subSlt && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitBlno!=list[j].submitBlno && list[i].submitQuotationNo==list[j].submitQuotationNo){
                        list[j].checkalt1=false;
                    }
                }
            }
        }
        }
    
    }
        
        var BTLRetValue=false;
        for(var i=0;i<list.length;i++){
            if(list[i].checkalt1==true){
                BTLRetValue=  $scope.checkAlert1(list[i]);
                if(BTLRetValue==false){
                    for(var j=0;j<list.length;j++){
                        if( list[i].submitSubSlot==$scope.subSlt && ((list[i].service=='IWCS' && list[j].service=='IWCS')||(list[i].service=='CCG SERVICE' && list[j].service=='CCG SERVICE')) && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitQuotationNo==list[j].submitQuotationNo){
                            list[j].checkalt1=false;
                        }
                        if( list[i].submitSubSlot==$scope.subSlt && ((list[i].service=='UAE-UMQ' && list[j].service=='UAE-UMQ') || (list[i].service=='BMS' && list[j].service=='BMS') || (list[i].service=='JJS' && list[j].service=='JJS')) && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitQuotationNo==list[j].submitQuotationNo){
                            list[j].checkalt1=false;
                        }else if( list[i].submitSubSlot==$scope.subSlt=='XPF'  && list[i].submitPod==list[j].submitPod &&   list[i].submitPol==list[j].submitPol && list[i].submitShortPayer==list[j].submitShortPayer && list[i].submitQuotationNo==list[j].submitQuotationNo){
                            list[j].checkalt1=false;
                        }
                    }
//                    $scope.makeBTLFalse(list,i);
                }
            }
        }
    }

    $scope.checkAlert1 = function(rowData){
        // rowData.special rowData.quotType
        var BTLsubslotPorts = ['INMRM','INGOA','SAGT','JCT','CICT'];
        var BTLsubslotCmbPorts = ['SAGT','JCT','CICT'];
        var jebelPorts = ['AEJE1','AEJE2','AEJE3','AEJE4'];
        var UMQSARPorts = ['IQSG','IQSP','UQR','IQUQC','IQSK','IQSS','IQSJ','IQBGT','IQIST'];
        var key = rowData.$$hashKey;
        var firstbl = rowData.submitHidBlno;
        var firstWo = rowData.submitWoNo;
        var customerHap = rowData.submitShortMlo;

        var data = $scope.displayCollection;
        var len = $scope.displayCollection.length;

        for ( var j = 0; j < len; j++) {
            var key1 = data[j].$$hashKey;
            if (key1 != key) {
                var secondWo = data[j].submitWoNo;
                if (firstWo != "" && rowData.submitPol.indexOf('JEA')>-1 && firstWo == secondWo && customerHap == "HAP" && data[j].submitShortMlo=='HAP') {
                    data[j].checkalt1 = false;
                }
            }
        }

        for ( var j = 0; j < len; j++) {
            var key1 = data[j].$$hashKey;
            if (key1 != key) {
                var secondbl = data[j].submitHidBlno;
                if (firstbl == secondbl) {
                    data[j].checkalt1 = false;
                }
            }
        }

        if(rowData.submitSubSlot==$scope.subSlt && rowData.service=='IWCS' && BTLsubslotPorts.indexOf(rowData.submitPod)>-1 &&   BTLsubslotPorts.indexOf(rowData.submitPol)>-1){
            var count=0;
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true &&data[j].submitSubSlot==$scope.subSlt && BTLsubslotPorts.indexOf(data[j].submitPod)>-1 &&   BTLsubslotPorts.indexOf(data[j].submitPol)>-1 && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & GOA,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        
        if(rowData.submitSubSlot==$scope.subSlt && rowData.service=='CCG SERVICE' && rowData.submitPod=='INCOK' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPol)>-1){
            var count=0;
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true &&data[j].submitSubSlot==$scope.subSlt && data[j].submitPod=='INCOK' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPol)>-1 && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & Cochin,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        
        if(rowData.submitSubSlot==$scope.subSlt && rowData.service=='IWCS' && rowData.submitPol=='INCOK' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPod)>-1){
            var count=0;
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true &&data[j].submitSubSlot==$scope.subSlt && data[j].submitPol=='INCOK' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPod)>-1 && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & Cochin,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }

        if(rowData.submitSubSlot==$scope.subSlt && (rowData.service=='UAE-UMQ' || rowData.service=='BMS' || rowData.service=='JJS') && ((jebelPorts.indexOf(rowData.submitPol)>-1 && UMQSARPorts.indexOf(rowData.submitPod)>-1) || ((UMQSARPorts.indexOf(rowData.submitPol)>-1 && jebelPorts.indexOf(rowData.submitPod)>-1))) ){
            var count=0;
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true &&data[j].submitSubSlot==$scope.subSlt && ( (jebelPorts.indexOf(data[j].submitPol)>-1 &&   UMQSARPorts.indexOf(data[j].submitPod)>-1) || (UMQSARPorts.indexOf(data[j].submitPol)>-1 &&   jebelPorts.indexOf(data[j].submitPod)>-1) ) && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        
        if(rowData.submitSubSlot==$scope.subSlt && rowData.service=='CCG SERVICE' && ((rowData.submitPol=='INKRI' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPod)>-1) || (rowData.submitPod=='INKRI' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPol)>-1))){
            var count=0;
            ////////CCG service for BTL,BOX subslot POL- INKRI to POD-columbo ports
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true && data[j].submitSubSlot==$scope.subSlt && ((data[j].submitPol=='INKRI' && BTLsubslotCmbPorts.indexOf(data[j].submitPod)>-1) ||(data[j].submitPod=='INKRI' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPol)>-1) ) && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & KPCT,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        
        if(rowData.submitSubSlot==$scope.subSlt=='XPF' &&( (rowData.submitPol=='INVTZ' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPod)>-1) || (rowData.submitPod=='INVTZ' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPol)>-1)) ){
            var count=0;
            ////////CCG service for BTL subslot POL- INKRI to POD-columbo ports
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true && data[j].submitSubSlot==$scope.subSlt && ( (data[j].submitPod=='INVTZ' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPol)>-1) || (data[j].submitPol=='INVTZ' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPod)>-1) ) && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & INVTZ,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        
        if((rowData.submitSubSlot=='BTL' || rowData.submitSubSlot=='BOX') && (rowData.service=='IWCS' || rowData.service=='CCG SERVICE') &&( (rowData.submitPol=='INIXE' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPod)>-1) || (rowData.submitPod=='INIXE' &&   BTLsubslotCmbPorts.indexOf(rowData.submitPol)>-1)) ){
            var count=0;
            ////////IWCS for BTL,BOX subslot POL- INIXE to POD-columbo ports and VV
            for( var j = 0; j < len; j++){
//                var key1 = data[j].$$hashKey;
//                if (key1 != key) {
                    if(data[j].checkalt1==true && data[j].submitSubSlot==$scope.subSlt && ( (data[j].submitPod=='INIXE' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPol)>-1) || (data[j].submitPol=='INIXE' &&   BTLsubslotCmbPorts.indexOf(data[j].submitPod)>-1) ) && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
//                }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot & INIXE,CMB ports with same payer cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        if(rowData.submitSubSlot==$scope.subSlt=='FPL' ){
            var count=0;
            ////////FPL subslot 
            for( var j = 0; j < len; j++){
                    if(data[j].checkalt1==true && data[j].submitSubSlot==$scope.subSlt &&  (data[j].submitPod==rowData.submitPod ) && (data[j].submitPol==rowData.submitPol )  && data[j].submitShortPayer==rowData.submitShortPayer && rowData.submitBlno==data[j].submitBlno && rowData.submitQuotationNo==data[j].submitQuotationNo){
                        count++;
                    }
            }
            if(count>1){
                logger.logError("Loadings with "+$scope.subSlt+" subslot with same details cannot be selected more than one!");
                rowData.checkalt1 = false;
            }
        }
        var exrate = rowData.submitex_rate;
        if (exrate == "" || exrate == null) {
            logger.logError("No Exchange Rate defined for this Sailing Date!");
            rowData.checkalt1 = false;
        }

        var customer = rowData.submitShortMlo;
        var payer = rowData.submitShortPayer;
        var quotNo = rowData.submitQuotationNo;
        var quotType = rowData.quotType;
        var quotVoyage = rowData.quotVoyage;
        var billingTerms = rowData.submitBillingTerms;
        var special = rowData.special;
        var quotShip = rowData.quotShip;
        var bookShip = rowData.bookShip;
        var trans = rowData.submitTranshipment;
        var flsRemark = rowData.submitFLSRemarks;
        var subSlot = rowData.submitSubSlot;
        var payerEmail = rowData.payerEmail;
        var hub = rowData.company;
        var slotAvail = rowData.slotAvail;

        var flsVoyage = $scope.getinvoiceGenerateData.voyageId;
        var flsPot = rowData.flsPot;
        var flsPod = rowData.flsPod;
        var flsFpod = rowData.submitPod;

        var quotPot = rowData.quotPot;
        var bboLoading = rowData.bboLoading;

        var pattVoyage = new RegExp(flsVoyage);
        var resultVoyage = pattVoyage.test(quotVoyage.toUpperCase());
        
        var quotPrmoc = rowData.quotPrmoc;
        var tsJalAct = rowData.tsJalAct;
        var stackType = rowData.stackType;

        console.log("FlsVoyage = " + flsVoyage + " QuotVoyage = " + quotVoyage + " resultVoyage = " + resultVoyage + " quotType = " + quotType);

//        if (payerEmail == "N") {
//
//            logger.logError("Payer " + payer + " not having email ids to send mail, Please update the same!");
//            rowData.checkalt1 = false;
//
//        }
        if(rowData.blSector != rowData.service){
            if(rowData.submitQuotationNo.indexOf("QT")==-1){
                logger.logError("FLS and Quotation services does not match!");
                rowData.checkalt1 = false;   
            }else{
                            
            }
        }
        if (quotType.toUpperCase() == "PROVISIONAL") {

            logger.logError("Can't select Provisional Quotation for invoicing!");
            rowData.checkalt1 = false;

        }
        
        if(special == "PRMOC" ){
            if(quotPrmoc != "Y" && subSlot!="IWS" && rowData.submitShortMlo!='PERMA'){
                if(rowData.checkImco==false){
                    rowData.checkalt1 = false;
                    logger.logError("Please select PRMOC Quotation for this BL!");
                }
            }
        }else if (quotPrmoc == "Y"){
            if((special != "PRMOC" )){
                rowData.checkalt1 = false;
                logger.logError("PRMOC Quotation cannot be selected for this BL!");
            }
        }

        /*if(special == "MUNTAJAT CARGO / Q TERMINAL" ){
            if (rowData.submitQuotContainerType.toUpperCase() != "MUNTAJAT CARGO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type MUNTAJAT CARGO / Q TERMINAL!");
            }
        }*/
        
        if(special!=null && (special.toUpperCase()=='MUNTAJAT CARGO / Q TERMINAL' || billingTerms.toUpperCase() == "MUNTAJAT".toUpperCase())) {
            if (special!=null && rowData.submitQuotContainerType.toUpperCase() != "MUNTAJAT CARGO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type MUNTAJAT CARGO / Q TERMINAL!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='MUNTAJAT CARGO' ){
            if (special!=null && (special.toUpperCase() != "MUNTAJAT CARGO / Q TERMINAL" && billingTerms.toUpperCase() != "MUNTAJAT" )){
                rowData.checkalt1 = false;
                logger.logError("MUNTAJAT CARGO / Q TERMINAL Quotation can be invoiced only for MUNTAJAT CARGO / Q TERMINAL Loadings!");
            } 
        }
        
        if (billingTerms.toUpperCase() == "One-Off Rate".toUpperCase() || special.toUpperCase() == "One-Off Rate".toUpperCase()) {

            if (quotType.toUpperCase() == "ONEOFF" && resultVoyage) {

            } else if (quotType.toUpperCase() == "ONEOFF" && !resultVoyage) {

                if (quotVoyage == "") {
                    quotVoyage = 'EMPTY';
                }

                rowData.checkalt1 = false;
                logger.logError("FLS voyage : " + flsVoyage + " and One-Off Quotation voyage: " + quotVoyage + ". So can't select this Quotation! ");

            } else {

                rowData.checkalt1 = false;
                logger.logError("Please select One-Off Quotation!");
            }

        }

        if(special=='BREAKBULK' && rowData.company=='C0001'){
            if (rowData.submitQuotContainerType.toUpperCase() != "BREAKBULK" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type BREAKBULK!");
            } 
        }

        if(special=='LUMPSUM'){
            if (rowData.submitQuotContainerType.toUpperCase() != "LUMPSUM" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type LUMPSUM!");
            } 
        }
        
        ///////////start of Flexi type special check///////////////
//        if(special=='FLEXI GENERAL'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI GENERAL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI GENERAL!");
//            } 
//        }
//        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI GENERAL' ){
//            if (special.toUpperCase() != "FLEXI GENERAL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI GENERAL Quotation can be invoiced only for FLEXI GENERAL Loadings!");
//            } 
//        }
        
//        if(special=='FLEXI BASE OIL'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI BASE OIL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI BASE OIL!");
//            } 
//        }
//        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI BASE OIL' ){
//            if (special.toUpperCase() != "FLEXI BASE OIL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI BASE OIL Quotation can be invoiced only for FLEXI BASE OIL Loadings!");
//            } 
//        }
//        
//        if(special=='FLEXI FURNACE OIL'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI FURNACE OIL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI FURNACE OIL!");
//            } 
//        }
//        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI FURNACE OIL' ){
//            if (special.toUpperCase() != "FLEXI FURNACE OIL" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI FURNACE OIL Quotation can be invoiced only for FLEXI FURNACE OIL Loadings!");
//            } 
//        }
//        
//        if(special=='FLEXI AROMATIC WHITE SPIRIT'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI AROMATIC WHITE SPIRIT" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI AROMATIC WHITE SPIRIT!");
//            } 
//        }
//        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI AROMATIC WHITE SPIRIT' ){
//            if (special.toUpperCase() != "FLEXI AROMATIC WHITE SPIRIT" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI AROMATIC WHITE SPIRIT Quotation can be invoiced only for FLEXI AROMATIC WHITE SPIRIT Loadings!");
//            } 
//        }
//        
//        if(special=='FLEXI LINEAR ALKYL BENZENE'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI LINEAR ALKYL BENZENE" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI LINEAR ALKYL BENZENE!");
//            } 
//        }
//        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI LINEAR ALKYL BENZENE' ){
//            if (special.toUpperCase() != "FLEXI LINEAR ALKYL BENZENE" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI LINEAR ALKYL BENZENE Quotation can be invoiced only for FLEXI LINEAR ALKYL BENZENE Loadings!");
//            } 
//        }
//        
//        if(special=='FLEXI BITUMEN'){
//            if (rowData.submitQuotContainerType.toUpperCase() != "FLEXI BITUMEN" ) {
//                rowData.checkalt1 = false;
//                logger.logError("Please select the Quotation with Type FLEXI BITUMEN!");
//            } 
//        }
        
//        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='FLEXI BITUMEN' ){
//            if (special.toUpperCase() != "FLEXI BITUMEN" ) {
//                rowData.checkalt1 = false;
//                logger.logError("FLEXI BITUMEN Quotation can be invoiced only for FLEXI BITUMEN Loadings!");
//            } 
//        }
        ///////////end of Flexi type special check///////////////                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   
        
        if(special=='MESSAID CARGO'){
            if (rowData.submitQuotContainerType.toUpperCase() != "MESSAID CARGO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type MESSAID CARGO!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='MESSAID CARGO' ){
            if (special.toUpperCase() != "MESSAID CARGO" ) {
                rowData.checkalt1 = false;
                logger.logError("MESSAID CARGO Quotation can be invoiced only for MESSAID CARGO Loadings!");
            } 
        }
        
        if(special=='MIXED IMCO'){
            if (rowData.submitQuotContainerType.toUpperCase() != "MIXED IMCO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type MIXED IMCO!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='MIXED IMCO' ){
            if (special.toUpperCase() != "MIXED IMCO" ) {
                rowData.checkalt1 = false;
                logger.logError("MIXED IMCO Quotation can be invoiced only for MIXED IMCO Loadings!");
            } 
        }
        
        if(special=='LPG TANKS'){
            if (rowData.submitQuotContainerType.toUpperCase() != "LPG TANKS" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type LPG TANKS!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='LPG TANKS' ){
            if (special.toUpperCase() != "LPG TANKS" ) {
                rowData.checkalt1 = false;
                logger.logError("LPG TANKS Quotation can be invoiced only for LPG TANKS Loadings!");
            } 
        }
        if(special=='T/S HAZ'){
            if (rowData.submitQuotContainerType.toUpperCase() != "T/S HAZ" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type T/S HAZ!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='T/S HAZ' ){
            if (special.toUpperCase() != "T/S HAZ" ) {
                rowData.checkalt1 = false;
                logger.logError("T/S HAZ Quotation can be invoiced only for T/S HAZ Loadings!");
            } 
        }
        
        if(special=='REEFER BAF'){
            if (rowData.submitQuotContainerType.toUpperCase() != "REEFER BAF" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type REEFER BAF!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='REEFER BAF' ){
            if (special.toUpperCase() != "REEFER BAF" ) {
                rowData.checkalt1 = false;
                logger.logError("REEFER BAF Quotation can be invoiced only for REEFER BAF Loadings!");
            } 
        }
        if(special=='T/S REEFER'){
            if (rowData.submitQuotContainerType.toUpperCase() != "T/S REEFER" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type T/S REEFER!");
            } 
        }
        if(special=='OOG SPECIAL'){
            if (rowData.submitQuotContainerType.toUpperCase() != "OOG SPECIAL" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type OOG SPECIAL!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='T/S REEFER' ){
            if (special.toUpperCase() != "T/S REEFER" ) {
                rowData.checkalt1 = false;
                logger.logError("T/S REEFER Quotation can be invoiced only for T/S REEFER Loadings!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='OOG SPECIAL' ){
            if (special.toUpperCase() != "OOG SPECIAL" ) {
                rowData.checkalt1 = false;
                logger.logError("OOG SPECIAL Quotation can be invoiced only for OOG SPECIAL Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='GWADAR' || billingTerms.toUpperCase() == 'GWADAR')){
            if (rowData.submitQuotContainerType.toUpperCase() != "GWADAR" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type GWADAR!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='GWADAR' ){
            if (special.toUpperCase() != "GWADAR" && billingTerms.toUpperCase() != 'GWADAR') {
                rowData.checkalt1 = false;
                logger.logError("GWADAR Quotation can be invoiced only for GWADAR Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='JV TBL' || billingTerms.toUpperCase() == 'JV TBL')){
            if (rowData.submitQuotContainerTypeBilling.toUpperCase() != "JV TBL" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type JV TBL!");
            } 
        }
        
        if(rowData.submitQuotContainerTypeBilling!=null && rowData.submitQuotContainerTypeBilling.toUpperCase()=='JV TBL' ){
            if (special.toUpperCase() != "JV TBL" && billingTerms.toUpperCase() != 'JV TBL') {
                rowData.checkalt1 = false;
                logger.logError("JV TBL Quotation can be invoiced only for JV TBL Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='PALLET WIDE' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "PALLET WIDE" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type PALLET WIDE!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='PALLET WIDE' ){
            if (special.toUpperCase() != "PALLET WIDE") {
                rowData.checkalt1 = false;
                logger.logError("PALLET WIDE Quotation can be invoiced only for PALLET WIDE Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='BITUTAINER' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "BITUTAINER" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type BITUTAINER!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='BITUTAINER' ){
            if (special.toUpperCase() != "BITUTAINER") {
                rowData.checkalt1 = false;
                logger.logError("BITUTAINER Quotation can be invoiced only for BITUTAINER Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='BOROUGE' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "BOROUGE" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type BOROUGE!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='BOROUGE' ){
            if (special.toUpperCase() != "BOROUGE") {
                rowData.checkalt1 = false;
                logger.logError("BOROUGE Quotation can be invoiced only for BOROUGE Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='IKEA BIZ' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "IKEA BIZ" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type IKEA BIZ!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='IKEA BIZ' ){
            if (special.toUpperCase() != "IKEA BIZ") {
                rowData.checkalt1 = false;
                logger.logError("IKEA BIZ Quotation can be invoiced only for IKEA BIZ Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='T/S REEFER AND IMCO' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "T/S REEFER AND IMCO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type T/S REEFER AND IMCO!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='T/S REEFER AND IMCO' ){
            if (special.toUpperCase() != "T/S REEFER AND IMCO") {
                rowData.checkalt1 = false;
                logger.logError("T/S REEFER AND IMCO Quotation can be invoiced only for T/S REEFER AND IMCO Loadings!");
            } 
        }
        
        if(special!=null && special.toUpperCase()=='QATALUM CARGO' ){
            if (rowData.submitQuotContainerType.toUpperCase() != "QATALUM CARGO" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type QATALUM CARGO!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='QATALUM CARGO' ){
            if (special.toUpperCase() != "QATALUM CARGO") {
                rowData.checkalt1 = false;
                logger.logError("QATALUM CARGO Quotation can be invoiced only for QATALUM CARGO Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='WET BLUE SHIPMENTS' || billingTerms.toUpperCase() == 'WET BLUE SHIPMENTS')){
            if (rowData.submitQuotContainerType.toUpperCase() != "WET BLUE SHIPMENTS" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type WET BLUE SHIPMENTS!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='WET BLUE SHIPMENTS' ){
            if (special.toUpperCase() != "WET BLUE SHIPMENTS" && billingTerms.toUpperCase() != 'WET BLUE SHIPMENTS') {
                rowData.checkalt1 = false;
                logger.logError("WET BLUE SHIPMENTS Quotation can be invoiced only for WET BLUE SHIPMENTS Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='REEFER+OOG' || billingTerms.toUpperCase() == 'REEFER+OOG')){
            if (rowData.submitQuotContainerType.toUpperCase() != "REEFER+OOG" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type REEFER+OOG!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='REEFER+OOG' ){
            if (special.toUpperCase() != "REEFER+OOG" && billingTerms.toUpperCase() != 'REEFER+OOG') {
                rowData.checkalt1 = false;
                logger.logError("REEFER+OOG Quotation can be invoiced only for REEFER+OOG Loadings!");
            } 
        }
        
         if(special!=null && (special.toUpperCase()=='REEFER SPECIAL RATE' || billingTerms.toUpperCase() == 'REEFER SPECIAL RATE')){
            if (rowData.submitQuotContainerType.toUpperCase() != "REEFER SPECIAL RATE" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type REEFER SPECIAL RATE!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='REEFER SPECIAL RATE' ){
            if (special.toUpperCase() != "REEFER SPECIAL RATE" && billingTerms.toUpperCase() != 'REEFER SPECIAL RATE') {
                rowData.checkalt1 = false;
                logger.logError("REEFER SPECIAL RATE Quotation can be invoiced only for REEFER SPECIAL RATE Loadings!");
            } 
        }
        
         if(billingTerms!=null && (billingTerms.toUpperCase() == 'T/S ON CUSTOMER ACCOUNT')){
            if (rowData.submitQuotContainerType.toUpperCase() != "T/S ON CUSTOMER ACCOUNT" && tsJalAct==false ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type T/S ON CUSTOMER ACCOUNT!");
            } 
        }
        
        if( (rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='T/S ON CUSTOMER ACCOUNT') || tsJalAct==true){
            if (billingTerms.toUpperCase() != 'T/S ON CUSTOMER ACCOUNT') {
                rowData.checkalt1 = false;
                logger.logError("T/S ON CUSTOMER ACCOUNT Quotation can be invoiced only for T/S ON CUSTOMER ACCOUNT!");
            } 
        }
        
        if(special=='HELIUM TANKS'){
            if (rowData.submitQuotContainerType.toUpperCase() != "HELIUM TANKS" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type HELIUM TANKS!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='HELIUM TANKS' ){
            if (special.toUpperCase() != "HELIUM TANKS" ) {
                rowData.checkalt1 = false;
                logger.logError("HELIUM TANKS Quotation can be invoiced only for HELIUM TANKS Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='T/S' || billingTerms.toUpperCase() == 'T/S')){
            if (rowData.submitQuotContainerType.toUpperCase() != "T/S" && rowData.submitQuotContainerTypeBilling.toUpperCase() != "T/S") {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type T/S!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='T/S' ){
            if (special.toUpperCase() != "T/S" && billingTerms.toUpperCase() != 'T/S') {
                rowData.checkalt1 = false;
                logger.logError("T/S Quotation can be invoiced only Loadings with special as T/S!");
            } 
        }
        
        if(special=='CAR'){
            if (rowData.submitQuotContainerType.toUpperCase() != "CAR" ) {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type CAR!");
            } 
        }
        
        if(rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType.toUpperCase()=='CAR' ){
            if (special.toUpperCase() != "CAR" ) {
                rowData.checkalt1 = false;
                logger.logError("CAR Quotation can be invoiced only for CAR Loadings!");
            } 
        }
        
        if(special!=null && (special.toUpperCase()=='SPECIAL RATE' || billingTerms.toUpperCase() == 'SPECIAL RATE') ){
            if (rowData.submitQuotContainerType.toUpperCase() != "SPECIAL RATE" && rowData.submitQuotContainerTypeBilling.toUpperCase() != "SPECIAL RATE") {
                rowData.checkalt1 = false;
                logger.logError("Please select the Quotation with Type SPECIAL RATE!");
            } 
        }
        
        if(((rowData.submitQuotContainerType!=null && rowData.submitQuotContainerType!='') || (rowData.submitQuotContainerTypeBilling!=null && rowData.submitQuotContainerTypeBilling!='')) && 
			(rowData.submitQuotContainerType.toUpperCase()=='SPECIAL RATE' || rowData.submitQuotContainerTypeBilling.toUpperCase() == "SPECIAL RATE") ) {
            if (special.toUpperCase() != "SPECIAL RATE" && billingTerms.toUpperCase() != 'SPECIAL RATE') {
                rowData.checkalt1 = false;
                logger.logError("SPECIAL RATE Quotation can be invoiced only for SPECIAL RATE Loadings!");
            } 
        }
        
        if(special=='CASHEW' && rowData.submitQuotContainerType.toUpperCase() != "CASHEW"){
            rowData.checkalt1 = false;
            logger.logError("Please select the Quotation with Type CASHEW!");
        }
        
  //      if((rowData.submitShortMlo== 'HAP' || rowData.submitShortMlo== 'HMM' || rowData.submitShortMlo== 'OOCL' || rowData.submitShortMlo== 'GSLINE' || rowData.submitShortMlo== 'STOLT') &&   (rowData.submitSubSlot=='MARSALINER' || rowData.submitSubSlot=='BA1000') && subSlot == "MARSALINER"){
        if((rowData.submitShortMlo== 'OOCL' || rowData.submitShortMlo== 'GSLINE' || rowData.submitShortMlo== 'STOLT') &&   (rowData.submitSubSlot=='MARSALINER' || rowData.submitSubSlot=='BA1000') && subSlot == "MARSALINER"){
       
            if(rowData.submitWoNo==null){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for HMM/HAP/OOCL/GSLINE/STOLT customers!");
            }
            if(rowData.submitWoNo!=null && (rowData.submitWoNo=='' || rowData.submitWoNo.replace(" ", "")=='' || rowData.submitWoNo.toLowerCase().indexOf('tba')>-1 || rowData.submitWoNo=='1') ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for HMM/HAP/OOCL/GSLINE/STOLT customers!");
            }
//            if(rowData.submitWoNo!=null && (rowData.submitWoNo!='' && rowData.submitWoNo.replace(" ", "")!='' && rowData.submitWoNo.toLowerCase().indexOf('tba')<0 && rowData.submitWoNo!='1')
//            	&& (rowData.blSector=='SPM'|| rowData.blSector=='STS') && rowData.submitWoNo != rowData.submitQuotWoNo ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number not matches with quotation!");
//            }
        }
        
        if(  ( (rowData.submitShortMlo== 'NYK' ) && subSlot == "MARSALINER") && 
                ( (  jebelPorts.indexOf(rowData.submitPol)==-1 && (rowData.service=='IGI' || rowData.service=='NDX'  || rowData.service=='ASX' || rowData.service=='CCG SERVICE') ) || 
                 (rowData.service=='IWCS') || (  (rowData.submitPol !='OMSOH'|| rowData.submitPol !='QAHMD') && (rowData.service=='IGI' || rowData.service=='NDX'|| rowData.service=='ASX' ) ) ) ){
         //////for NYK ,ONE customers WO check based on sectors and port pairs
            if(rowData.submitWoNo==null){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for NYK//ONE customers!");
            }
            if(rowData.submitWoNo!=null && (rowData.submitWoNo=='' || rowData.submitWoNo.replace(" ", "")=='' || rowData.submitWoNo.toLowerCase().indexOf('tba')>-1 || rowData.submitWoNo=='1') ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for NYK/ONE customers!");
            }
        }
        
//        if(rowData.submitShortMlo=='ONE' && subSlot == "MARSALINER" && ( (jebelPorts.indexOf(rowData.submitPol)>-1 && (rowData.submitPod=='KWSAA' || rowData.submitPod=='KWSWK')) || (jebelPorts.indexOf(rowData.submitPod)>-1 && (rowData.submitPol=='KWSAA' || rowData.submitPol=='KWSWK'))  ) ){
//            /////for one customer WO check for AEJE1 to KWSWK & vv , JEA to KWSAA & vv
//            if( (rowData.submitWoNo==null) || (rowData.submitWoNo!=null && (rowData.submitWoNo=='' || rowData.submitWoNo.replace(" ", "")=='' || rowData.submitWoNo.toLowerCase().indexOf('tba')>-1 || rowData.submitWoNo=='1') ) ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for NYK/ONE customers!");
//            }
//        }
        
//        if(rowData.submitShortMlo=='ONE' && subSlot == "MARSALINER" ){
//            /////for one customer all made mandatory//////////////
//            if( (rowData.submitWoNo==null) || (rowData.submitWoNo!=null && (rowData.submitWoNo=='' || rowData.submitWoNo.replace(" ", "")=='' || rowData.submitWoNo.toLowerCase().indexOf('tba')>-1 || rowData.submitWoNo=='1') ) ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for ONE customer!");
//            }
//        }

        if( rowData.service=='UAE-UMQ' &&   (rowData.submitShortMlo== 'ADM') && subSlot == "MARSALINER" ){
            if(rowData.submitWoNo==null){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for ADM customers!");
            }
            if(rowData.submitWoNo!=null && (rowData.submitWoNo=='' || rowData.submitWoNo.replace(" ", "")=='' || rowData.submitWoNo.toLowerCase().indexOf('tba')>-1 || rowData.submitWoNo=='1') ){
//                rowData.checkalt1 = false;
//                logger.logError("WO number should not be TBA or empty for ADM customers!");
            }
        }
        
        if (bookShip == "CY/FO" || bookShip == "CYFO") {

            if ((quotShip == "CY/FO" || quotShip == "CYFO") && (quotNo.charAt(1) == "T" || quotNo.charAt(2) == "T")) {

            } else {

                if ((quotShip == "CY/FO" || quotShip == "CYFO") && (quotNo.charAt(1) == "O" || quotNo.charAt(2) == "O") && hub == "C0003" && flsPod == flsFpod) {

                }else if(rowData.blSector=='GALEX' || rowData.blSector=='CSC'){
                    /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
                } else if (special != "Direct" && ((customer != "CARA" || customer != "IACC" ) &&  subSlot !="FPL" && special != "Stack Usage")) {

                    if (hub == "C0003") {
                        logger.logError("Please select CYFO Quotation for this BL no!");
                        rowData.checkalt1 = false;
                    } else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                	} else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                	} else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/CY') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='CY/CY') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                	} else if((rowData.submitPol=='THLCH' && rowData.bookShip=='HK/CY') || (rowData.submitPod=='THLCH' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for Thailand (THLCH) ports with certain shipment terms
                	} else if((rowData.submitPol=='QAHMD' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='QAHMD' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for QAHMD ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNSHA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNSHA' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNSHA ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNNGB' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNNGB' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNNGB ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNTSN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNTSN' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNTSN ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNDCB' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNDCB' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNNGB ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNSHK' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNSHK' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNNGB ports with ceratin shipment terms
                    } else if((rowData.submitPol=='PSA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='PSA' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for PSA ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNTAO' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNTAO' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNTAO ports with ceratin shipment terms
                    } else if((rowData.submitPol=='CNXMN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNXMN' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNXMN ports with certain shipment terms
                    } else if((rowData.submitPol=='CNNSA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNNSA' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNNSA ports with certain shipment terms
                    } else if((rowData.submitPol=='VNSGN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNSGN' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNSGN ports with certain shipment terms
                    } else if((rowData.submitPol=='VNCMT' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNCMT' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNSGN ports with certain shipment terms
                    } else if((rowData.submitPol=='VNITC' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNITC' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNITC ports with certain shipment terms
                    } else if((rowData.submitPol=='VNSGN' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='VNSGN' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for VNSGN ports with certain shipment terms
                    } else if((rowData.submitPol=='VNITC' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='VNITC' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for VNITC ports with ceratin shipment terms
                    } else if( ( rowData.submitPol== 'MYPKL' || rowData.submitPol== 'MYPKG' || rowData.submitPod=='MYPKL' || rowData.submitPod=='MYPKG') && rowData.bookShip=='FI/CY' ){
                        /////to allow direct quotation only for PSA ports with certain shipment terms
                    } else if((rowData.blSector=='AGI' && rowData.bookShip=='FI/HK' &&(rowData.submitPol=='QAHMD' || rowData.submitPod=='QAHMD'))){
                    /////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
                    } else if((customer=='LNL' && (rowData.bookShip=='CYFO' || rowData.bookShip=='CY/FO' || rowData.bookShip=='FICY' || rowData.bookShip=='FI/CY') && (UMQSARPorts.indexOf(rowData.submitPol)>-1 || rowData.submitPol=='ICT' || rowData.submitPod=='ICT' || UMQSARPorts.indexOf(rowData.submitPod)>-1) )){
                        /////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
                    } else if ( ( ((rowData.submitPol== 'CNTAG' || rowData.submitPol== 'CNSHK' || rowData.submitPol== 'CNHUA' || rowData.submitPol== 'CNTSN' || rowData.submitPol== 'CNNGB' || rowData.submitPol== 'CNXMN' || rowData.submitPol== 'CNDCB' || rowData.submitPol== 'CNTAO' || rowData.submitPol== 'CNSHA' || rowData.submitPol== 'CNNSA') && (rowData.submitPod=='DEHAM' || rowData.submitPod=='NLRTM')) || ((rowData.submitPod== 'CNTAG' || rowData.submitPod== 'CNSHK' || rowData.submitPod== 'CNHUA' || rowData.submitPod== 'CNTSN' || rowData.submitPod== 'CNNGB' || rowData.submitPod== 'CNXMN' || rowData.submitPod== 'CNDCB' || rowData.submitPod== 'CNTAO' || rowData.submitPod== 'CNSHA' || rowData.submitPod== 'CNNSA') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM')) ) && (rowData.bookShip=='FI/FO' || rowData.bookShip=='FIFO' || rowData.bookShip=='FI/CY' || rowData.bookShip=='FICY' || rowData.bookShip=='CY/FO' || rowData.bookShip=='CYFO' || rowData.bookShip=='CY/CY' || rowData.bookShip=='CYCY')){
                        /////to pick direct quotation for china to germany & vice versa////////////////////
                    } else if ( ( ((rowData.submitPol== 'AEJE1' || rowData.submitPol== 'AEJE2' || rowData.submitPol== 'AEJE3' || rowData.submitPol== 'AEJE4' || rowData.submitPol== 'JEA ANCH') && (rowData.flsPod=='DEHAM' || rowData.flsPod=='NLRTM' || rowData.flsPod=='SOBBO')) || ((rowData.flsPod== 'AEJE1' || rowData.flsPod== 'AEJE2' || rowData.flsPod== 'AEJE3' || rowData.flsPod== 'AEJE4' || rowData.flsPod== 'JEA ANCH') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM' || rowData.submitPol=='SOBBO')) ) && (rowData.bookShip=='FI/FO' || rowData.bookShip=='FIFO' || rowData.bookShip=='FI/CY' || rowData.bookShip=='FICY' || rowData.bookShip=='CY/FO' || rowData.bookShip=='CYFO' || rowData.bookShip=='CY/CY' || rowData.bookShip=='CYCY')){
                        /////to pick direct quotation for AEJEA to germany & vice versa////////////////////
                    } else if ( ( ((rowData.submitPol== 'KRPUS') && (rowData.submitPod=='DEHAM' || rowData.submitPod=='NLRTM')) || ((rowData.submitPod== 'KRPUS') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM')) ) && (rowData.bookShip=='CYTK' || rowData.bookShip=='CY/TK')){
                        /////to pick direct quotation for china to germany & vice versa////////////////////
                    } else {
                        logger.logError("Please select CYFO T/S Quotation for this BL no!");
                        rowData.checkalt1 = false;
                    }

                   
                }
            }

        }

        var patt = /bundl/g;
        var result = patt.test(flsRemark.toLowerCase());

        if (payer == "-") {
            logger.logError("Payer not mentioned for this Quotation!");
            rowData.checkalt1 = false;
        }

        if (trans == "Yes") {

            if (quotNo.charAt(1) == "O" || quotNo.charAt(2) == "O") {

                if (special == "Direct" || ((customer == "CARA" || customer == "IACC" || subSlot == "FPL") && special == "Stack Usage")) {

                }else if(rowData.blSector=='GALEX' || rowData.blSector=='CSC'){
                    /////to allow direct quotation only for QAHMD ports with certain shipment terms
                } else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                } else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                } else if((rowData.submitPol=='IDJKT' && rowData.bookShip=='CY/CY') || (rowData.submitPod=='IDJKT' && rowData.bookShip=='CY/CY') ){
                        /////to allow direct quotation only for Indonesia (IDJKT) ports with certain shipment terms
                } else if((rowData.submitPol=='THLCH' && rowData.bookShip=='HK/CY') || (rowData.submitPod=='THLCH' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for Thailand (THLCH) ports with certain shipment terms
                } else if((rowData.submitPol=='QAHMD' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='QAHMD' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for QAHMD ports with certain shipment terms
                } else if((rowData.submitPol=='CNSHA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNSHA' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for CNSHA ports with certain shipment terms
                } else if((rowData.submitPol=='CNNGB' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNNGB' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for CNNGB ports with certain shipment terms
                } else if((rowData.submitPol=='CNTSN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNTSN' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for CNTSN ports with certain shipment terms
                } else if((rowData.submitPol=='CNDCB' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNDCB' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for CNNGB ports with certain shipment terms
                } else if((rowData.submitPol=='CNSHK' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNSHK' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for CNNGB ports with certain shipment terms
                } else if((rowData.submitPol=='PSA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='PSA' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for PSA ports with certain shipment terms
                } else if((rowData.submitPol=='CNTAO' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNTAO' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for PSA ports with certain shipment terms 
                } else if((rowData.submitPol=='CNXMN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNXMN' && rowData.bookShip=='FI/CY') ){
                    /////to allow direct quotation only for PSA ports with certain shipment terms 
                } else if((rowData.submitPol=='CNNSA' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='CNNSA' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for CNNSA ports with certain shipment terms
                } else if((rowData.submitPol=='VNSGN' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNSGN' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNSGN ports with ceratin shipment terms
                } else if((rowData.submitPol=='VNCMT' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNCMT' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNSGN ports with ceratin shipment terms
                } else if((rowData.submitPol=='VNITC' && rowData.bookShip=='CY/FO') || (rowData.submitPod=='VNITC' && rowData.bookShip=='FI/CY') ){
                        /////to allow direct quotation only for VNITC ports with certain shipment terms
                } else if((rowData.submitPol=='VNSGN' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='VNSGN' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for VNSGN ports with certain shipment terms
                }else if((rowData.submitPol=='VNITC' && rowData.bookShip=='CY/HK') || (rowData.submitPod=='VNITC' && rowData.bookShip=='CY/HK') ){
                        /////to allow direct quotation only for VNITC ports with certain shipment terms
                } else if( ( rowData.submitPol== 'MYPKL' || rowData.submitPol== 'MYPKG' || rowData.submitPod=='MYPKL' || rowData.submitPod=='MYPKG') && rowData.bookShip=='FI/CY' ){
                    /////to allow direct quotation only for PSA ports with certain shipment terms
                } else if((rowData.blSector=='AGI' && rowData.bookShip=='FI/HK' &&(rowData.submitPol=='QAHMD' || rowData.submitPod=='QAHMD'))){
                /////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
                } else if((customer=='LNL' &&  (rowData.bookShip=='CYFO' || rowData.bookShip=='CY/FO' || rowData.bookShip=='FICY' || rowData.bookShip=='FI/CY') && (UMQSARPorts.indexOf(rowData.submitPol)>-1 || rowData.submitPol=='ICT' || rowData.submitPod=='ICT' || UMQSARPorts.indexOf(rowData.submitPod)>-1) )){
                /////to allow direct quotation only for QAHMD ports with shipment as FI/HK and service as AGI
                } else if(rowData.submitSubSlot=='FPL'){
                    /////to pick direct quotation for FPL subslot////////////////////
                } else if ( ( ((rowData.submitPol== 'CNTAG' || rowData.submitPol== 'CNSHK' || rowData.submitPol== 'CNHUA' || rowData.submitPol== 'CNTSN' || rowData.submitPol== 'CNNGB' || rowData.submitPol== 'CNXMN' || rowData.submitPol== 'CNDCB' || rowData.submitPol== 'CNTAO' || rowData.submitPol== 'CNSHA' || rowData.submitPol== 'CNNSA') && (rowData.submitPod=='DEHAM' || rowData.submitPod=='NLRTM')) || ((rowData.submitPod== 'CNTAG' || rowData.submitPod== 'CNSHK' || rowData.submitPod== 'CNHUA' || rowData.submitPod== 'CNTSN' || rowData.submitPod== 'CNNGB' || rowData.submitPod== 'CNXMN' || rowData.submitPod== 'CNDCB' || rowData.submitPod== 'CNTAO' || rowData.submitPod== 'CNSHA' || rowData.submitPod== 'CNNSA') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM')) ) && (rowData.bookShip=='FI/FO' || rowData.bookShip=='FIFO' || rowData.bookShip=='FI/CY' || rowData.bookShip=='FICY' || rowData.bookShip=='CY/FO' || rowData.bookShip=='CYFO' || rowData.bookShip=='CY/CY' || rowData.bookShip=='CYCY')){
                    /////to pick direct quotation for china to germany & vice versa////////////////////
                } else if ( ( ((rowData.submitPol== 'AEJE1' || rowData.submitPol== 'AEJE2' || rowData.submitPol== 'AEJE3' || rowData.submitPol== 'AEJE4' || rowData.submitPol== 'JEA ANCH') && (rowData.flsPod=='DEHAM' || rowData.flsPod=='NLRTM' || rowData.flsPod=='SOBBO')) || ((rowData.flsPod== 'AEJE1' || rowData.flsPod== 'AEJE2' || rowData.flsPod== 'AEJE3' || rowData.flsPod== 'AEJE4' || rowData.flsPod== 'JEA ANCH') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM' || rowData.submitPol=='SOBBO')) ) && (rowData.bookShip=='FI/FO' || rowData.bookShip=='FIFO' || rowData.bookShip=='FI/CY' || rowData.bookShip=='FICY' || rowData.bookShip=='CY/FO' || rowData.bookShip=='CYFO' || rowData.bookShip=='CY/CY' || rowData.bookShip=='CYCY')){
                        /////to pick direct quotation for AEJEA to germany & vice versa////////////////////
                } else if ( ( ((rowData.submitPol== 'KRPUS') && (rowData.submitPod=='DEHAM' || rowData.submitPod=='NLRTM')) || ((rowData.submitPod== 'KRPUS') && (rowData.submitPol=='DEHAM' || rowData.submitPol=='NLRTM')) ) && (rowData.bookShip=='CYTK' || rowData.bookShip=='CY/TK')){
                    /////to pick direct quotation for china to germany & vice versa////////////////////
                } else if((rowData.submitPol== 'CNTAG' || rowData.submitPol== 'CNSHK' || rowData.submitPol== 'CNHUA' || rowData.submitPol== 'CNTSN' || rowData.submitPol== 'CNNGB' || rowData.submitPol== 'CNXMN' || rowData.submitPol== 'CNDCB' || rowData.submitPol== 'CNTAO' || rowData.submitPol== 'CNSHA' || rowData.submitPol== 'CNNSA') && (rowData.submitPod== 'PSA') && (rowData.bookShip=='CY/CY')){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND T/S CARGO' || billingTerms.toUpperCase() == 'T/S ON CUSTOMER ACCOUNT AND T/S CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND T/S CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else if( special!=null && (special.toUpperCase()=='T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL') && rowData.submitQuotContainerType.toUpperCase() == "T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"){
                        /////to allow direct quotation only for Indonesia (CNSHA) ports with certain shipment terms
                } else {
                    if ((hub == "C0003" || rowData.submitPol=='PSA')&& flsPod == flsFpod) {

                    } else {
                        logger.logError("Please select Transhipment Quotation for this BL!");
                        rowData.checkalt1 = false;
                    }
                }
            } else if (flsPot != quotPot) {

                if (quotPot == "" && (quotShip == "CY/FO" || quotShip == "FI/CY" || quotShip == "HK/CY" || quotShip == "CY/HK" || quotShip == "TK/FO" || quotShip == "CY/TK" || quotShip == "CY/CY")) {

                    if (flsPod != flsFpod) {

                        if (quotPot == "") {
                            quotPot = 'Empty';
                        }

                        logger.logError("FLS Pot is " + flsPot + " and Quotation Pot is " + quotPot + ". So please check the quotation whether it is valid or not!");
                        rowData.checkalt1 = false;

                    }

                } else {

                    if (quotPot == "") {
                        quotPot = 'Empty';
                    }

                    logger.logError("FLS Pot is " + flsPot + " and Quotation Pot is " + quotPot + ". So please check the quotation whether it is valid or not!");
                    rowData.checkalt1 = false;

                }

            }

        } else {

            /*
             * if (quotNo.charAt(1) == "T" && bookShip != "CY/FO" && bookShip !=
             * "CYFO" && bookShip != "FICY" && bookShip != "FI/CY" && subSlot !=
             * "IWS") { logger.logError("Please select Direct Quotation for this
             * BL!"); rowData.checkalt1 = false; }
             */
            /*
             * if (quotNo.charAt(1) == "T" && bookShip != "CY/FO" && bookShip !=
             * "CYFO" && subSlot != "IWS" && bookShip != "FICY" && bookShip !=
             * "FI/CY" && (customer != 'CMA' && rowData.submitPol != 'AEJE1' &&
             * rowData.submitPod != 'SOBBO')) { logger.logError("Please select
             * Direct Quotation for this BL!"); rowData.checkalt1 = false; }
             */

            if ((quotNo.charAt(1) == "T" || quotNo.charAt(2) == "T") && billingTerms != "VESSEL SKIPPING" && special != "VESSEL SKIPPING" && bookShip != "CY/FO" && bookShip != "CYFO" && subSlot != "IWS" && bookShip != "FICY" && bookShip != "FI/CY") {
                if (customer != 'CMA') {
                    logger.logError("Please select Direct Quotation for this BL!");
                    rowData.checkalt1 = false;
                } else {
                    if ((rowData.submitPol == 'AEJE1' || rowData.submitPol == 'AEJE2' || rowData.submitPol == 'AEJE3' || rowData.submitPol == 'AEJE4' || rowData.submitPol == 'AEKLF') && rowData.submitPod == 'SOBBO') {

                    } else {
                        logger.logError("Please select Direct Quotation for this BL!");
                        rowData.checkalt1 = false;
                    }
                }

            }

        }

        if (rowData.checkalt1) {

            if (bookShip == quotShip || (bookShip == "" && quotShip == "FIFO")) {

            } else {

                if (bookShip == "CY/FO" || bookShip == "CYFO") {

                    if ((customer == "CARA" || customer == "IACC" || subSlot == "FPL") && special == "Stack Usage") {

                    } else {

                        if (bookShip == "") {
                            bookShip = 'Empty';
                        }

                        logger.logError("FLS shipment: " + bookShip + " and Quot shipment: " + quotShip + ". So Shipment terms mismatches!");
                        rowData.checkalt1 = false;
                    }

                } else {
                    if (bookShip == "") {
                        bookShip = 'Empty';
                    }
                    rowData.checkalt1 = false;
                    logger.logError("FLS shipment: " + bookShip + " and Quot shipment: " + quotShip + ". So Shipment terms mismatches!");
                }
            }

        }
        if (bboLoading != null && bboLoading == 'N') {
            rowData.checkalt1 = false;
            logger.logError('BBO invoice cannot be generated as voyage is not yet completed.')
        }

        var flag = '';
        var billOf = "Nil";
        var billNos = "Nil";
        var billImco51 = "Nil";
        var billImcoFlexi = "Nil";
        var billSlotVariance = "Nil";

        var billRefer = "Nil";
        var billReferImco = "Nil";

        var billOOG = "Nil";
        var billOOGSIN = "Nil";
        var billOOGTHC = "Nil";

        var billUMQTHC = "Nil";
        var billUMQIPA = "Nil";
        var billUMQPHC = "Nil";
        var billIMCOTHC = "Nil";
        var MTCHARGE = "Nil";
        var billHMDTHC = "Nil"

        var billOdo = "Nil";
        var billOTFR = "Nil";
        var billRICECARGO = "Nil";
        var billHALFHEIGHT="Nil";
        var OVERWEIGHTOOGSURCHARGE='Nil';
        var CNSHATHC='Nil';
        var CNNGBTHC='Nil';
        var mode = rowData.submitDisableMode;

        if (mode == "Yes") {
            flag = "ofalert";
            rowData.checkalt1 = false;
            if (billOf == "Nil") {
                billOf = rowData.submitHidBlno;

            }
        } else if(mode=="BREAKBULK"){
            flag = "BREAKBULK";
            rowData.checkalt1 = false;
            
        } else if(mode=="LUMPSUM"){
            flag = "LUMPSUM";
            rowData.checkalt1 = false;
            
        } else if(mode=="HAPSAILINGDATEMISMATCH"){
            flag = "HAPSAILINGDATEMISMATCH";
            rowData.checkalt1 = false;
            
        }else if (mode == "RED") {
            flag = "slotalert";
            if (result) {

                if (slotAvail == "N") {
                    rowData.checkalt1 = false;
                }

            } else {
                rowData.checkalt1 = false;
            }

            if (billSlotVariance == "Nil") {
                billSlotVariance = rowData.submitHidBlno;

            } else {

                billSlotVariance += ", " + rowData.submitHidBlno;

            }
        } else if (mode == "IMCO") {
            flag = "imcoalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billNos == "Nil") {
                billNos = rowData.submitHidBlno;

            } else {

                billNos += ", " + rowData.submitHidBlno;

            }

        } 
//        else if (mode == "ODO") {
//            flag = "odoalert";
//            rowData.checkalt1 = false;
//            // $scope.color=true;
//            if (billOdo == "Nil") {
//                billOdo = rowData.submitHidBlno;
//
//            } else {
//
//                billOdo += ", " + rowData.submitHidBlno;
//
//            }
//
//        } 
        else if (mode == "OTFR" && special == "OT/FR IG") {
            flag = "otfralert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billOTFR == "Nil") {
                billOTFR = rowData.submitHidBlno;

            } else {

                billOTFR += ", " + rowData.submitHidBlno;

            }

        } else if (mode == "IMCO51" && hub != "C0003") {
            flag = "imco51alert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billImco51 == "Nil") {
                billImco51 = rowData.submitHidBlno;

            } else {

                billImco51 += ", " + rowData.submitHidBlno;

            }

        } else if (mode == "IMCOFLX") {
            flag = "imcoFlexialert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billImcoFlexi == "Nil") {
                billImcoFlexi = rowData.submitHidBlno;

            } else {

                billImcoFlexi += ", " + rowData.submitHidBlno;

            }

        } else if (mode == "REFER") {
            flag = "referalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billRefer == "Nil") {
                billRefer = rowData.submitHidBlno;

            } else {

                billRefer += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "REFERIMCO") {
            flag = "referimcoalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billReferImco == "Nil") {
                billReferImco = rowData.submitHidBlno;

            } else {

                billReferImco += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "OOG") {
            flag = "OOGalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billOOG == "Nil") {
                billOOG = rowData.submitHidBlno;

            } else {

                billOOG += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "OOGSIN") {
            flag = "OOGSINalert";
            if(rowData.submitShortMlo!='HMM'){
                rowData.checkalt1 = false;
            }
            // $scope.color=true;
            if (billOOGSIN == "Nil") {
                billOOGSIN = rowData.submitHidBlno;

            } else {

                billOOGSIN += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "OOGTHC") {
            flag = "OOGTHCalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billOOGTHC == "Nil") {
                billOOGTHC = rowData.submitHidBlno;

            } else {

                billOOGTHC += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "UMQTHC") {
            flag = "UMQTHCalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billUMQTHC == "Nil") {
                billUMQTHC = rowData.submitHidBlno;

            } else {

                billUMQTHC += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "UMQIPA") {
            flag = "UMQIPAalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billUMQIPA == "Nil") {
                billUMQIPA = rowData.submitHidBlno;

            } else {

                billUMQIPA += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "UMQPHC") {
            flag = "UMQPHCalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billUMQPHC == "Nil") {
                billUMQPHC = rowData.submitHidBlno;

            } else {

                billUMQPHC += ", " + rowData.submitHidBlno;

            }

        }

        else if (mode == "HMDTHC") {
            flag = "HMDTHCalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billHMDTHC == "Nil") {
                billHMDTHC = rowData.submitHidBlno;

            } else {

                billHMDTHC += ", " + rowData.submitHidBlno;

            }

        }
        else if (mode == "IMCOTHC") {
            flag = "IMCOTHCalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billIMCOTHC == "Nil") {
                billIMCOTHC = rowData.submitHidBlno;

            } else {

                billIMCOTHC += ", " + rowData.submitHidBlno;

            }

        }else if (mode == "RICECARGO" && $scope.getinvoiceGenerateData.vesselCode!='GENE') {
            flag = "RICECARGOalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billRICECARGO == "Nil") {
                billRICECARGO = rowData.submitHidBlno;

            } else {

                billRICECARGO += ", " + rowData.submitHidBlno;

            }

        } 
        else if (mode == "HALFHEIGHT") {
            flag = "HALFHEIGHTalert";
            rowData.checkalt1 = false;
            // $scope.color=true;
            if (billHALFHEIGHT == "Nil") {
                billHALFHEIGHT = rowData.submitHidBlno;

            } else {

                billHALFHEIGHT += ", " + rowData.submitHidBlno;

            }

        } else if(mode == "MTCHARGE"){
            flag = "MTCHARGE";
            rowData.checkalt1 = false;
            if(MTCHARGE == 'Nil'){
                MTCHARGE = rowData.submitHidBlno;
            }else{
                MTCHARGE += ", " + rowData.submitHidBlno;
            }
        } else if(mode == "MTTHCCHARGE"){
            flag = "MTTHCCHARGE";
            rowData.checkalt1 = false;
        } else if(mode == "OVERWEIGHTOOGSURCHARGE"){
            flag = "OVERWEIGHTOOGSURCHARGE";
            rowData.checkalt1 = false;
            if(OVERWEIGHTOOGSURCHARGE == 'Nil'){
                OVERWEIGHTOOGSURCHARGE = rowData.submitHidBlno;
            }else{
                OVERWEIGHTOOGSURCHARGE += ", " + rowData.submitHidBlno;
            }
        } else if(mode == "CNSHATHC"){
            flag = "CNSHATHC";
            rowData.checkalt1 = false;
            if(CNSHATHC == 'Nil'){
                CNSHATHC = rowData.submitHidBlno;
            }else{
                CNSHATHC += ", " + rowData.submitHidBlno;
            }
        } else if(mode == "CNNGBTHC"){
            flag = "CNNGBTHC";
            rowData.checkalt1 = false;
            if(CNNGBTHC == 'Nil'){
                CNNGBTHC = rowData.submitHidBlno;
            }else{
                CNNGBTHC += ", " + rowData.submitHidBlno;
            }
        } else if(mode == "CNTAOTHC"){
            flag = "CNTAOTHC";
            rowData.checkalt1 = false;
        } else if(mode == "CNTAOTHC"){
            flag = "CNTAOTHC";
            rowData.checkalt1 = false;
        } else if( mode == "MESAIEEDTHC"){
            flag = "MESAIEEDTHC";
            rowData.checkalt1 = false;
        } else if( mode == "vietnamSPITCThcCheck"){
            flag = "vietnamSPITCThcCheck";
            rowData.checkalt1 = false;
        } else if( mode == "PORTSUDANTHC"){
            flag = "PORTSUDANTHC";
            rowData.checkalt1 = false;
        } else if( mode == "TANKSURCHARGE"){
            flag = "TANKSURCHARGE";
            rowData.checkalt1 = false;
        } else if( mode == "ENTRYEXITSURCHARGE"){
            flag = "ENTRYEXITSURCHARGE";
            rowData.checkalt1 = false;
        } else if( mode == "MIXEDIMCO"){
            flag = "MIXEDIMCO";
            rowData.checkalt1 = false;
        } else if( mode == "IMCOIGThC"){
            flag = "IMCOIGThC";
            rowData.checkalt1 = false;
        } else if(mode=="HMMGROUPCHECK"){
            flag = "HMMGROUPCHECK";
            rowData.checkalt1 = false;
        } else if(mode=="HAPGROUPCHECK"){
            flag = "HAPGROUPCHECK";
            rowData.checkalt1 = false;
        } else if(mode=="GSLINECHECK"){
            flag = "GSLINECHECK";
            rowData.checkalt1 = false;
        }else if(mode=="ONEOFFGROUPCHECK"){
			flag = "ONEOFFGROUPCHECK";
            rowData.checkalt1 = false;
		}else if(mode=="FLEXIGENERAL"){
            flag = "FLEXIGENERAL";
            rowData.checkalt1 = false;
        } else if(mode=="FLEXIALKYLBENZENE"){
            flag = "FLEXIALKYLBENZENE";
            rowData.checkalt1 = false;
        } else if(mode=="FLEXIFURNACEOIL"){
            flag = "FLEXIFURNACEOIL";
            rowData.checkalt1 = false;
        } else if(mode=="FLEXIBITUMEN"){
            flag = "FLEXIBITUMEN";
            rowData.checkalt1 = false;
        } else if(mode=="FLEXIBASEOIL"){
            flag = "FLEXIBASEOIL";
            rowData.checkalt1 = false;
        } else if(mode=="FLEXIWHITESPIRIT"){
            flag = "FLEXIWHITESPIRIT";
            rowData.checkalt1 = false;
        } else if(mode=="TSCUSTACJAL"){
            flag = "TSCUSTACJAL";
            rowData.checkalt1 = false;
        } else if(mode=="OOGTYPE"){
            flag = "OOGTYPE";
            rowData.checkalt1 = false;
        } else if(mode=="ANIMALFEED"){
            flag = "ANIMALFEED";
            rowData.checkalt1 = false;
        } else if(mode=="Diff Ex.Vsls"){
            flag = "Diff Ex.Vsls";
            rowData.checkalt1 = false;
        } else if(mode=="EXCHGRATE"){
            flag = "EXCHGRATE";
            rowData.checkalt1 = false;
        }
        
        console.log($scope.getinvoiceGenerateData.vesselCode);
        if (flag == 'ofalert') {
            var a = billOf + "";
            logger.logError("Please check if Ocean freight is available in quotation for the this BL No " + a);
            rowData.checkalt1 = false;
        }
        if (flag == 'slotalert') {
            var a = billSlotVariance + "";
            var text = "FLS Slot Variance exist for this BL No " + a;
            logger.logError(text);
            rowData.checkalt1 = false;
        }
        if (mode == 'ONEOFFSPECIAL') {
            var text = "Please select One-Off Rate quotation for this BL No " + a;
            logger.logError(text);
            rowData.checkalt1 = false;
        }
        if (flag == 'imcoalert') {
            var a = billNos + "";
            var text = "IMCO Surcharge is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'odoalert') {
            var a = billOdo + "";
            var text = "ODO Surcharge is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'otfralert') {
            var a = billOTFR + "";
            var text = "THC FOR OT/FR IN-GAUGE Surcharge is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'imco51alert') {
            var a = billImco51 + "";
            var text = "IMCO 5.1 Surcharge is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'imcoFlexialert') {
            var a = billImcoFlexi + "";
            var text = "Flexi Surcharge is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'referalert') {
            var a = billRefer + "";
            var text = "Please check if Refer Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'referimcoalert') {
            var a = billReferImco + "";
            var text = "Please check if Refer Imco Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'OOGalert') {
            var a = billOOG + "";
            var text = "Please check if OOG Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'OOGSINalert' && rowData.submitShortMlo!='HMM') {
            var a = billOOGSIN + "";
            var text = "Lumpsum rate is not defined in Quotation for this BL No " + a;
            logger.logError(text);

        }

        if (flag == 'OOGTHCalert') {
            var a = billOOGTHC + "";
            var text = "Please check if OOG THC Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'UMQPHCalert') {
            var a = billUMQPHC + "";
            var text = "Please check if UMQ PHC Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'UMQTHCalert') {
            var a = billUMQTHC + "";
            var text = "Please check if THC AT UMMQASR Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'UMQIPAalert') {
            var a = billUMQIPA + "";
            var text = "Please check if IPA ADDITIONAL STEVEDORING CHARGES Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }

        if (flag == 'HMDTHCalert') {
            var a = billHMDTHC + "";
            var text = "Please check if THC AT QAHMD Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }
        
        if (flag == 'IMCOTHCalert') {
            var a = billUMQTHC + "";
            var text = "Please check if IMCO THC Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        }  if (flag == 'RICECARGOalert') {
            var a = billRICECARGO + "";
            var text = "Please check if OVERWEIGHT Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        } if (flag == 'HALFHEIGHTalert') {
            var a = billHALFHEIGHT + "";
            var text = "Please check if HALF HEIGHT Surcharge is available in quotation for the Records which are disabled  " + a;
            logger.logError(text);

        } if(flag == 'HAPSAILINGDATEMISMATCH'){
            logger.logError('Please check the sailing date between the matching loadings with WO No!');
        } if(flag == 'BREAKBULK'){
            logger.logError('Please check LUMPSUM rate available in quotation for BREAKBULK loadings!');
        } if(flag == 'LUMPSUM'){
            logger.logError('Please check LUMPSUM rate available in quotation for LUMPSUM loadings!');
        } if(flag == 'MTCHARGE'){
            logger.logError("Please check if MT Container Monitoring Fee are available in quotation for the Records which are disabled  " + MTCHARGE);
        } if(flag == 'MTTHCCHARGE'){
			logger.logError("Please check if MT THC Charge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
		}if(flag == 'OVERWEIGHTOOGSURCHARGE'){
            logger.logError("Please check if OOG Surcharge is available in quotation for the Records which are disabled  " + OVERWEIGHTOOGSURCHARGE);
        } if(flag == 'CNSHATHC'){
            logger.logError("Please check if THC AT SHANGHAI Surcharge is available in quotation for the Records which are disabled  " + CNSHATHC);
        } if(flag == 'CNNGBTHC'){
            logger.logError("Please check if THC AT NINGBO Surcharge is available in quotation for the Records which are disabled  " + CNNGBTHC);
        } if(flag == 'CNTAOTHC'){
            logger.logError("Please check if THC AT QINGDAO Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'MESAIEEDTHC'){
            logger.logError("Please check if THC AT MESAIEED Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'vietnamSPITCThcCheck'){
            logger.logError("Please check if THC AT SP-ITC is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'PORTSUDANTHC'){
            logger.logError("Please check if THC AT PORT SUDAN Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'IMCOOOGThC'){
            logger.logError("Please check if IMCO+OOG Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'TANKSURCHARGE'){
            logger.logError("Please check if TANK SURCHARGE Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'ENTRYEXITSURCHARGE'){
            logger.logError("Please check if ENTRY AND EXIT Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'MIXEDIMCO'){
            logger.logError("Please check if MIXED IMCO Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'IMCOIGThC'){
            logger.logError("Please check if IMCO+IG Surcharge is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(flag == 'HMMGROUPCHECK'){
            logger.logError("Please check if Quote has port pair for BL having same WO number!  " + rowData.submitWoNo);
        } if(flag == 'HAPGROUPCHECK'){
            logger.logError("Please check if Quote has port pair for BL having same WO number!  " + rowData.submitWoNo);
        } if(flag == 'GSLINECHECK'){
            logger.logError("Please check if Quote has port pair for BL having same WO number!  " + rowData.submitWoNo);
        }if(flag == 'ONEOFFGROUPCHECK'){
            logger.logError("Please check if Quote has port pair for BL having One-Off!  " + rowData.submitWoNo);
        } if(mode=="FLEXIGENERAL"){
            logger.logError("Please check if FLEXI GENERAL Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="FLEXIALKYLBENZENE"){
            logger.logError("Please check if FLEXIALKYL BENZENE Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="FLEXIFURNACEOIL"){
            logger.logError("Please check if FLEXI FURNACE OIL Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="FLEXIBITUMEN"){
            logger.logError("Please check if FLEXI BITUMEN Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="FLEXIBASEOIL"){
            logger.logError("Please check if FLEXI BASE OIL Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="FLEXIWHITESPIRIT"){
            logger.logError("Please check if FLEXI WHITE SPIRIT Surcharge is available in quotation for the Records which are disabled  " + rowData.submitWoNo);
        } if(mode=="TSCUSTACJAL"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
        } if(mode=='OOGTYPE'){
            logger.logError("OOG Type quote not allowed for the Records which are disabled " + rowData.submitHidBlno);            
        } if(mode=='ANIMALFEED'){
            logger.logError("ANIMALFEED not allowed for the Records which are disabled " + rowData.submitHidBlno);            
        } if(mode=='Diff Ex.Vsls'){
            logger.logError("Diff Ex.Vsls not allowed for the Records which are disabled " + rowData.submitHidBlno);            
        } if(mode=='EXCHGRATE'){
            logger.logError("No Exchange Rate defined for this Sailing Date! " + rowData.submitHidBlno);            
        } if(mode=="BITUTAINER"){
            logger.logError("Please check if BITUTAINER is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="BOROUGE"){
            logger.logError("Please check if BOROUGE is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="IKEA BIZ"){
            logger.logError("Please check if IKEA BIZ is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S REEFER AND IMCO"){
            logger.logError("Please check if T/S REEFER AND IMCO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND T/S CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND T/S CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        } if(mode=="T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"){
            logger.logError("Please check if T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL is available in quotation for the Records which are disabled  " + rowData.submitHidBlno);
            rowData.checkalt1 = false;
        }
        return rowData.checkalt1;
    }
    
    $scope.showInvoiceSummary = function(rowData) {
        ngDialog.open({
            scope : $scope,
            template : 'views/finance/invoice/invoiceSummaryDialog',
            controller : $controller('invoiceSummaryController', {
                $scope : $scope,
                rowData : rowData
            // selectedRowId : 1
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false

        });
    }

    $scope.cancel = function() {
        $location.path("/invoice/invoiceGenerate");

    };

});

// invoiceSummary.js

'use strict';
app.controller('invoiceSummaryController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties, $stateParams, rowData, ngDialog) {

    $scope.rowCollectionSummary = [];

    $scope.invoiceSummaryResultData = {

        summryPol : '',
        summryPod : '',
        summryQuotationNo : '',
        summryex_rate : '',
        summaryValidTill : '',
        summaryCurrency : '',
        summryBlno : '',
        summryQuotationRemarks : ''

    };

    $scope.vesselCode = $location.search().vesselCode;
    $scope.voyageId = $location.search().voyageId;
    $scope.submitShortMlo = rowData.submitShortMlo;
    $scope.submitShortPayer = rowData.submitShortPayer;
    $scope.submitFLSRemarks = rowData.submitFLSRemarks;
    $scope.invoiceSummaryResultData.summryPol = rowData.submitPol;
    $scope.invoiceSummaryResultData.summryPod = rowData.submitPod;
    $scope.invoiceSummaryResultData.summryBlno = rowData.submitBlno;
    $scope.invoiceSummaryResultData.summryQuotationNo = rowData.submitQuotationNo;
    $scope.invoiceSummaryResultData.summryex_rate = rowData.submitex_rate;
    $scope.invoiceSummaryResultData.summaryCurrency = rowData.submitCurrency;
    $scope.invoiceSummaryResultData.summryQuotationRemarks = rowData.submitQuotRemarks;

    var url = 'invoiceGenerate/summary';
    var invoiceSummaryDataNew = $scope.invoiceSummaryResultData;
    $scope.getSummaryList = function() {
        $http.post(url, invoiceSummaryDataNew).success(function(data) {
            $scope.invoiceSummaryResultData.summaryValidTill = data.summaryValidTill;
            $scope.rowCollectionSummary = $scope.rowCollectionSummary.concat(data.searchContainerValueList);
        }).error(function(data) {
            logger.logError("Please Try Again");
        });
    };

    $scope.getSummaryList();

    $scope.cancelng = function() {
        console.log("Cnacel");
        ngDialog.close();
    }

})

// invoiceList.js

// invoiceList.js
'use strict';
app.controller('invoiceListController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog) {

    $scope.displayCollection = [];
    $scope.rowCollection = [];
    $scope.showEmptyLabel = false;
    $scope.selection = [];
    $scope.listdata = [];
    $scope.listOfOptions = [ 'Both', 'USD', 'Local' ];
    $scope.invoiceGenerateData = {
        invoiceNo : '',
        MLO : '',
        Payer : '',
        POL : '',
        POD : '',
        Slot : '',
        BlNo : '',
        QuotNo : '',
        SailDate : '',
        Transhpmnt : '',
        Remarks : '',
        Actions : '',
        vesselCode : '',
        voyageId : '',
    };

    $scope.getList = function() {

        var url1 = 'invoiceGenerate/showList';

        $http({
            method : 'post',
            url : url1,

        }).success(function(data) {
            console.log(data);
            // if (data.success == true &&
            // !utilsService.isUndefinedOrNull(data.lBunkerRequest))
            // {

            $scope.rowCollection = $scope.rowCollection.concat(data.invoceList);
            console.log($scope.rowCollection);
            console.log(data.invoceList[0]);
            // $scope.FetchingValues1(sharedProperties.getObject());
            // }

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    // $scope.FetchingValues1 = function(data) {
    $scope.invoiceGenerateData.vesselCode = $location.search().vesselCode;
    $scope.invoiceGenerateData.voyageId = $location.search().voyageId;

    // }

    /*
     * $scope.print=function(data){ for(var i=0;i<data.length;i++) {
     * if(data[i].checkalt) { var
     * url='invoiceGenerate/print?invoiceno='data[i].invoiceNumber; var wnd =
     * window.open(url, 'Simatech',
     * 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
     * wnd.print(); } } }
     */

    /*
     * $scope.clickInvoiceFunction = function(printinvoicevalue) { var
     * printSelect= $( "#printselect option:selected" ).text();
     * $scope.printInvoice(printinvoicevalue,printSelect); }
     */

    /*
     * $scope.printInvoice = function(textValue,printSelect) { if
     * (utilsService.isUndefinedOrNull(textValue)) { logger.logError("Please
     * Enter Invoice Number"); } else {
     * 
     * var url = 'app/invoice/print?invoiceno=' + textValue; var wnd =
     * window.open(url, 'Simatech',
     * 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
     * wnd.print(); } };
     */

    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        $scope.printInvoice(printinvoicevalue, selection, index);
    }

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    };

    $scope.bulkSelect = function(data) {

        var flag = false;
        var len = data.length;
        for ( var i = 0; i < len; i++) {
            var rowData = data[i];

            if (typeof rowData[0].checkalt1 == "undefined") {
                rowData[0]["checkalt1"] = false;
            }
            console.log("ko = " + rowData[0].checkalt1);
            if (rowData[0].checkalt1 == false) {
                rowData[0].checkalt1 = true;
            } else {
                rowData[0].checkalt1 = false;
            }

        }

    }

    $scope.bulkMail = function(data) {
        var flag = false;
        var len = data.length;
        var k = 0;
        for ( var i = 0; i < len; i++) {
            var rowData = data[i];
            var check = rowData[0].checkalt1;
            if (check) {
                k++;
                var invoiceno = rowData[0].invoiceNumber;
                console.log(rowData[0].printList);
                $http.get('invoiceGenerate/sendMail?invoiceno=' + invoiceno + '&selectedDropDown=' + rowData[0].printList).success(function(data) {
                    if (data.success == false) {
                        // logger.logError("Mail Not Sent");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });

            }

        }
        if (k == 0) {
            logger.logError("Please select Checkbox!");
        } else {
            logger.logSuccess("Mail Sent Successfully!");
        }

        ngDialog.close();

    }

    $scope.cancel = function() {
        $location.path("/invoice/invoiceGenerate");

    };

});

'use strict';
app.controller('invoiceBulkViewController', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties, ngDialog) {
    $scope.displayCollection = [];
    $scope.rowCollection = [];
    $scope.showEmptyLabel = false;
    $scope.selection = [];
    $scope.listdata = [];
    $scope.listOfOptions = [ 'Both', 'USD', 'Local' ];
    $scope.invoiceGenerateData = {
        invoiceNo : '',
        MLO : '',
        Payer : '',
        POL : '',
        POD : '',
        Slot : '',
        BlNo : '',
        QuotNo : '',
        SailDate : '',
        Transhpmnt : '',
        Remarks : '',
        Actions : '',
        vesselCode : '',
        voyageId : '',
    };

    $scope.getList = function() {

        var url1 = 'invoiceGenerate/showBulkList';

        $http({
            method : 'post',
            url : url1,

        }).success(function(data) {
            console.log(data);

            $scope.rowCollection = $scope.rowCollection.concat(data.invoceList);
            console.log($scope.rowCollection);
            console.log(data.invoceList[0]);

            $scope.showEmptyLabel = $scope.rowCollection.length == 0 ? true : false;
            console.log($scope.showEmptyLabel);
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.invoiceGenerateData.vesselCode = $location.search().vesselCode;
    $scope.invoiceGenerateData.voyageId = $location.search().voyageId;

    $scope.clickInvoiceFunction = function(printinvoicevalue, selection, index) {
        $scope.printInvoice(printinvoicevalue, selection, index);
    }

    $scope.printInvoice = function(printinvoicevalue, selection, index) {
        var url = 'app/invoice/print?invoiceno=' + printinvoicevalue + '&selectedDropDown=' + selection;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    };

    $scope.bulkSelect = function(data) {

        var flag = false;
        var len = data.length;
        for ( var i = 0; i < len; i++) {
            var rowData = data[i];

            if (typeof rowData[0].checkalt1 == "undefined") {
                rowData[0]["checkalt1"] = false;
            }
            console.log("ko = " + rowData[0].checkalt1);
            if (rowData[0].checkalt1 == false) {
                rowData[0].checkalt1 = true;
            } else {
                rowData[0].checkalt1 = false;
            }

        }

    }

    $scope.bulkMail = function(data) {
        var flag = false;
        var len = data.length;
        var k = 0;
        for ( var i = 0; i < len; i++) {
            var rowData = data[i];
            var check = rowData[0].checkalt1;
            if (check) {
                k++;
                var invoiceno = rowData[0].invoiceNumber;
                console.log(rowData[0].printList);
                $http.get('invoiceGenerate/sendMail?invoiceno=' + invoiceno + '&selectedDropDown=' + rowData[0].printList).success(function(data) {
                    if (data.success == false) {
                        // logger.logError("Mail Not Sent");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });

            }

        }
        if (k == 0) {
            logger.logError("Please select Checkbox!");
        } else {
            logger.logSuccess("Mail Sent Successfully!");
        }

        ngDialog.close();

    }

    $scope.cancel = function() {
        $location.path("/invoice/invoiceGenerate");

    };

});
