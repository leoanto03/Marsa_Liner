
app.factory('QuotationRetriever', function($http, $q, $timeout) {
    var QuotationRetriever = new Object();

    QuotationRetriever.getQuotation = function(i) {
        var quotationdata = $q.defer();
        var quotation;
        $http.post('app/Quotation/getQuotation', i).success(function(data) {
            quotation = data.lQuotationBean;
            var list = [];
            angular.forEach(data.lQuotationBean, function(bean, idx) {
                list.push(bean.quotationNo);
            });
            $timeout(function() {
                quotationdata.resolve(list);
            }, 1000);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        return quotationdata.promise
    }

    return QuotationRetriever;
});

app.controller('QuotationCopyCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {

    $scope.copyQuot = function(index, row) {
        var idx = index - 1;

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    $scope.clearData = function(obj) {

        if (obj == 'MLO') {
            $scope.quotation.mloCode = '';
            $('#mlo_id .selectivityId').click();
        } else if (obj == 'VESSEL') {
            $scope.quotation.vessel = '';
            $('#vessel_id .selectivityId').click();
        } else if (obj == 'QUOTTYPE') {
            $scope.quotation.quotationType = '';
            $('#quotationType_id .selectivityId').click();
        } else if (obj == 'VOYAGE') {
            $scope.quotation.voyage = '';
            $('#voyage_id .selectivityId').click();
        }else if (obj == 'ContainerType') {
            $scope.quotation.containerType = '';
            $('#containerType_id .selectivityId').click();
        }else if (obj == 'containerTypeBilling') {
            $scope.quotation.containerTypeBilling = '';
            $('#containerType_id_Billing .selectivityId').click();
        }else if (obj == 'CURRENCY') {
            $scope.quotation.currencyCode = '';
            $('#currency_id .selectivityId').click();
        }

    }

    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
            $("#handsonprevdiv" + index).css("display", "none");

        }
    }

    
    
    $scope.termsofshipmentList = [];
    $scope.quotationTypeList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.containerTypeList=[];
	$scope.containerTypeBillingList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);

        data = {};
        data = [{id:"OOG",text:"OOG"},{id:"BREAKBULK",text:"BREAKBULK"},{id:"CASHEW",text:"CASHEW"},{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"MUNTAJAT CARGO",text:"MUNTAJAT CARGO"},{id:"HELIUM TANKS",text:"HELIUM TANKS"},{id:"LPG TANKS",text:"LPG TANKS"},{id:"T/S",text:"T/S"},{id:"CAR",text:"CAR"},{id:"FLEXI GENERAL",text:"FLEXI GENERAL"},{id:"ANIMAL FEED",text:"ANIMAL FEED"},{id:"MESSAID CARGO",text:"MESSAID CARGO"},{id:"T/S HAZ",text:"T/S HAZ"},{id:"T/S REEFER",text:"T/S REEFER"},{id:"OOG SPECIAL",text:"OOG SPECIAL"},{id:"GWADAR",text:"GWADAR"}
        ,{id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"},{id:"PALLET WIDE",text:"PALLET WIDE"},{id:"QATALUM CARGO",text:"QATALUM CARGO"},{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"},{id:"BITUTAINER",text:"BITUTAINER"},{id:"BOROUGE",text:"BOROUGE"},{id:"T/S REEFER AND IMCO",text:"T/S REEFER AND IMCO"},
        {id:"LUMPSUM",text:"LUMPSUM"},{id:"IKEA BIZ",text:"IKEA BIZ"}];
        $scope.containerTypeList=data;

        data = {};
        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"JV TBL",text:"JV TBL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"}];
        $scope.containerTypeBillingList=data;
       
    }
    
    $scope.currencyList=[];
     var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
        
    $scope.currencyList.push(currList);
    
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);

    }

    $scope.quotation = {
        vessel : '',
        quotationType : '',
        rateRequestNo :'',
        voyage : '',
        mloCode : '',
        currencyCode:'',
        mlo : '',
        allinrate : false,
        verify:false,
        charges : [],
        isprivate : false,
        pcsInvoice : false,
        files : [],
        tendershare : 0,
        checktendershare:0,
        containerType:'',
        teus:0,
        projvolume:0
    }
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.quotation.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.quotation.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

    }
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.quotation.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.quotation.files = $scope.tempfilename;

    }
    $scope.disabled = false;
    $scope.subslotPayer = [];
    $scope.editdata = function() {
        $scope.mloMaster = [];

        $scope.getQuotationType();
        $scope.getTermsOfShipment();

        $scope.id = $stateParams.quotationNo;
        $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
            $scope.subslotPayer = datas;
            }).error(function(datas) {
        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            console.log(datas);
            $scope.slotList = datas;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);
                    $http.get('app/Quotation/getSlot').success(function(datas) {
                        $scope.slotList = datas.lQuotationBean;
                    
                    $http.get('app/Quotation/getPayementCenter').success(function(datas) {
                        $scope.paymentcenter = datas.lQuotationBean;

                        $http.get('app/commonUtility/getSector').success(function(datas) {
                            $scope.sectorList = datas.commonUtilityBean;
                            $http.post('app/Quotation/saveAsQuotDetails', $scope.id).success(function(datas) {
                                $scope.quotations = datas.lQuotationBean[0];
                                $scope.quotation = {
                                    vessel : '',
                                    quotationType : '',
                                    rateRequestNo :'',
                                    voyage : '',
                                    mloCode : '',
                                    currencyCode:'',
                                    payerList : [],
                                    allinrate : false,
                                    verify:false,
                                    isprivate : false,
                                    pcsInvoice : false,
                                    files : [],
                                    tendershare : 0,
                                    checktendershare:0,
                                    containerType:'',
                                    teus:0,
                                    projvolume:0,
                                    charges : [ {
                                        chargesDetails : [ {
                                            termsofshipment : 'FIFO',
                                            portList : [],
                                            payerList : [],
                                            payment : '',
                                            service : '',
                                            pol : '',
                                            pod : '',
                                            payer : '',
                                            subValidfroms : '',
                                            subValidTos : '',
                                            slotloss : 0.0,
                                            phcpayer : '',
                                            thcjeapayer : '',
                                            thcuqrpayer : '',
                                            mtmonitoring:'',
                                            thcqahmdpayer:'',
                                            ipapayer:'',
                                            qty1 : 0,
                                            qty2 : 0,
                                            qty3 : 0,
                                            rate1 : 0,
                                            rate2 : 0,
                                            rate3 : 0,
                                            trans : false
                                        } ]
                                    } ]
                                }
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
                                $scope.quotation.dataOfIssues = today;
                                $scope.quotation.mloName = $scope.quotations.mloName;
                                // $scope.quotation.dataOfIssues =
                                // $scope.today();//$scope.quotations.dataOfIssue;
                                $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
                                $scope.quotation.quotationType = $scope.quotations.quotationType;
                                $scope.quotation.mloCode = $scope.quotations.mloCode;
                                $scope.quotation.currencyCode = $scope.quotations.currencyCode;
                                $scope.quotation.vessel = $scope.quotations.vessel;
                                $scope.quotation.payerList = $scope.quotations.payerList;
                                $scope.quotation.allinrate = $scope.quotations.allinrate;
                                $scope.quotation.verify = $scope.quotations.verify;
                                $scope.quotation.isprivate = $scope.quotations.isprivate;
                                $scope.quotation.pcsInvoice = $scope.quotations.pcsInvoice;
                               // $scope.quotation.prmoc = $scope.quotations.prmoc;
                                $scope.quotation.tendershare = $scope.quotations.tendershare;
                                $scope.quotation.checktendershare = $scope.quotations.tendershare; 
                                $scope.quotation.containerType = $scope.quotations.containerType;
                                $scope.quotation.containerTypeBilling = $scope.quotations.containerTypeBilling;
								$scope.quotation.teus = $scope.quotations.teus;
								$scope.quotation.projVolume = $scope.quotations.projVolume;
                                $scope.quotation.subslot = $scope.quotations.subslot;
                                $scope.quotation.woNo = $scope.quotations.woNo;
                                $scope.quotation.charges = [ {
                                    chargesDetails : []
                                } ];
                                if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
                                    $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
                                        $scope.voyageList = datas;
                                        $scope.voyage = $scope.quotations.voyage;
                                        var obj = $filter('filter')($scope.voyageList, {
                                            id : $scope.quotations.voyage
                                        });
                                        $scope.quotation.voyage = $scope.quotations.voyage;
                                    }).error(function(data) {

                                    });
                                }
                                angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                    var table = {
                                        select : '',
                                        service : chargesDetail.sectorCode,
                                        pol : chargesDetail.pol,
                                        pod : chargesDetail.pod,
                                        payer : chargesDetail.payerCode,
                                        subValidfroms : chargesDetail.validFrom,
                                        subValidTos : chargesDetail.validTill,
                                        handson : chargesDetail.handson,
                                        remarks : chargesDetail.remarks,
                                        payment : chargesDetail.payment,
                                        termsofshipment : chargesDetail.termsofshipment,
                                        portList : chargesDetail.portList,
                                        payerList : chargesDetail.payerList,
                                        slotloss : chargesDetail.slotloss,
                                        phcpayer : chargesDetail.phcpayer,
                                        thcjeapayer : chargesDetail.thcjeapayer,
                                        thcuqrpayer : chargesDetail.thcuqrpayer,
                                        mtmonitoring:chargesDetail.mtmonitoring,
                                        thcqahmdpayer: chargesDetail.thcqahmdpayer,
                                        ipapayer:chargesDetail.ipapayer,
                                        qty1 : chargesDetail.qty1,
                                        qty2 : chargesDetail.qty2,
                                        qty3 : chargesDetail.qty3,
                                        rate1 : chargesDetail.rate1,
                                        rate2 : chargesDetail.rate2,
                                        rate3 : chargesDetail.rate3,
                                        trans : chargesDetail.trans,
                                        pricingremarks: chargesDetail.pricingremarks
                                    }
                                    console.log(chargesDetail.payerList);
                                    var size = [];
                                    $scope.quotation.charges[0].chargesDetails.push(table);

                                });
                                $http.get('app/Quotation/handsonData').success(function(datas) {
                                    if (datas.success == true) {
                                        var data = datas.ldata;
                                        $scope.surcharge = data[0].surchargeDefault;
                                        $scope.surchargesData = data[0].surchargeDefault;
                                        $scope.defaultdata = angular.copy($scope.surchargesData);
                                        $scope.container = data[0].container;
                                        $scope.getSurchargeNOTDefault = data[0].surcharge;
                                        angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                            $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
                                            $scope.quotation.voyage = $scope.quotations.voyage;
                                            // hideActivePapers(index,
                                            // 'handson', $scope.surchargesData,
                                            // $scope.container);
                                            hideActivePapers(index, 'handson', chargesDetail.handson, $scope.container);
                                            $('#subValidToDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate : "01/01/2015"
                                            })
                                            $("#subValidToDate" + index).on("dp.change", function(e) {
                                                var from = $("#subValidfrom" + index).val();
                                                var date = from.split("/");
                                                from = new Date(date[2], date[1] - 1, date[0]);
                                                var to = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid To greater then  Valid From");
                                                    $("#subValidTo" + index).val('');
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidTos = '';
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidTo = '';
                                                }

                                            });
                                            $('#subValidfromDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate : "01/01/2015"
                                            })
                                            $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                var to = $("#subValidTo" + index).val();
                                                var date = to.split("/");
                                                to = new Date(date[2], date[1] - 1, date[0]);

                                                var from = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid From less then  Valid To");
                                                    $("#subValidfrom" + index).val('');
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidfroms = '';
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidfrom = '';

                                                }

                                            });
                                        });

                                    }
                                }).error(function(data) {

                                });

                            }).error(function(data) {

                            });
                        }).error(function(data) {

                        });

                    }).error(function(data) {

                    });
                    }).error(function(data) {

                    });
                }).error(function(data) {

                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }
    $scope.mloList = [];
    
	$scope.monthList = [{ "id": "1", "text": "JANUARY" }, { "id": "2", "text": "FEBRUARY" }, { "id": "3", "text": "MARCH" },
	{ "id": "4", "text": "APRIL" }, { "id": "5", "text": "MAY" }, { "id": "6", "text": "JUNE" },
	{ "id": "7", "text": "JULY" }, { "id": "8", "text": "AUGUST" }, { "id": "9", "text": "SEPTEMBER" },
	{ "id": "10", "text": "OCTOBER" }, { "id": "11", "text": "NOVEMBER" }, { "id": "12", "text": "DECEMBER" }];
	
	
	$scope.getLastFiveyears = function() {
		debugger;
		var fiveYearList = [];
		var nxtYear = 0;
		for (var i = 0; i <= 4; i++) {
			debugger;
			var fiveYrObj = {};

			fiveYrObj.id = "" + (new Date().getFullYear() - nxtYear);
			fiveYrObj.text = "" + (new Date().getFullYear() - nxtYear);
			nxtYear++;

			fiveYearList.push(fiveYrObj);
		}
		$scope.yearList = fiveYearList;
	}
	$scope.getLastFiveyears();
    
    $scope.$watch('quotation.mloCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.mloList.length > 0) {
                var obj = $filter('filter')($scope.mloList, {
                    id : newValue
                });
                $scope.quotation.paymentTerms = obj[0].paymentTerms;
            }
            $scope.payerPorts = {
                mloCode : newValue,
                pol : '',
                pod : ''
            }
            $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                $scope.quotation.payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {

                $scope.payerPorts = {
                    mloCode : newValue,
                    pol : row.pol,
                    pod : row.pod,
                    quotationNo : $scope.id
                }
                handpervQuot(index, $scope.payerPorts);
            });

        } else {
            if ($scope.quotation.charges.length == 1) {
                angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                    $scope.quotation.charges[0].chargesDetails[index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[index].payer = '';
                });
            }

        }

    });

    $scope.submitupdate = function(transQuotForm) {
        var alertmsg = $scope.checkValidation();

        if ($scope.checkundefined(alertmsg)) {
            $scope.update(transQuotForm);
        } else {
            logger.logError(alertmsg);
        }
        /*
         * if (new validationService().checkFormValidity($scope.quotationForm)) {
         * $scope.update(transQuotForm); } else { toaster.pop('error', "Please
         * fill the required fields",
         * logger.getErrorHtmlNew($scope.quotationForm.$validationSummary),
         * 5500, 'trustedHtml'); }
         */
    };
    $scope.update = function() {
        var quotation = $scope.quotation;
        var s1 = "";

        var mlo = $scope.quotation.mloCode;
        $scope.validated = true;

        var invalid = false;
        var msg = '';

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
                        invalid = true;
                    }
                }
            });

        });
        if (invalid) {
            logger.logError(msg);
            return false;
        }

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');

        });

        $scope.quotation.mlo = '';

        $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
        console.log(quotation);
        $scope.quotation.quotationNo = $scope.id
        if ($scope.companydetails.text != 'C0001') {
            $http.post('app/Quotation/checkDuplicatQuot', $scope.quotation).success(function(data) {
                $('#quotationsave').attr('disabled', false);
                if (data.success == true) {
                    

                    $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                        if (data.success == true) {
                            $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                            if (data.success == true) {
                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/Quotation/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                            }
                                        });
                                    });

                                }
                                logger.logSuccess("Data Updated Successfully");
                                $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                            } else {
                                logger.logError(data.message);
                            }

                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });} else {
                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                plain : true,
                                scope : $scope
                            }).then(function(value) { $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                                if (data.success == true) {
                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/Quotation/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Data Updated Successfully");
                                    $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                } else {
                                    logger.logError(data.message);
                                }

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                            });
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                   
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            

            

            $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                if (data.success == true) {
                    $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                    if (data.success == true) {
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                $.ajax({
                                    type : "POST",
                                    url : "app/Quotation/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                    }
                                });
                            });

                        }
                        logger.logSuccess("Data Updated Successfully");
                        $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                    } else {
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });} else {
                    ngDialog.openConfirm({
                        template :

                        ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                        '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                        plain : true,
                        scope : $scope
                    }).then(function(value) { $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                        if (data.success == true) {
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                        }
                                    });
                                });

                            }
                            logger.logSuccess("Data Updated Successfully");
                            $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    });
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           
        
           /* $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                if (data.success == true) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    logger.logSuccess("Data Updated Successfully");
                    $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });*/
        }
    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.quotationNo;

        $scope.editdata();
        $scope.edit = true;

    }
    $scope.functiondata();
    $scope.addRow = function(tables) {

        var chargedata = {
            termsofshipment : 'FIFO',
            portList : [],
            payerList : [],
            payment : '',
            service : '',
            pol : '',
            pod : '',
            payer : '',
            subValidfroms : '',
            subValidTos : '',
            slotloss : 0.0,
            phcpayer : '',
            thcjeapayer : '',
            thcuqrpayer : '',
            thcqahmdpayer:'',
            mtmonitoring:'',
            ipapayer:'',
            qty1 : 0,
            qty2 : 0,
            qty3 : 0,
            rate1 : 0,
            rate2 : 0,
            rate3 : 0,
            trans : false,
            pricingremarks:''
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[ln].portList = datas.lQuotationBean;
                }).error(function(data) {

                });

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('');

                        $scope.quotation.charges[0].chargesDetails[ln].subValidTos = '';
                        $scope.quotation.charges[0].chargesDetails[ln].subValidTo = '';
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('');
                        $scope.quotation.charges[0].chargesDetails[ln].subValidfroms = '';
                        $scope.quotation.charges[0].chargesDetails[ln].subValidfrom = '';

                    }

                });
            }
        }).error(function(data) {

        });

    }

    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.checkBooleanundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '' || value == false) {
            invalid = true;
        }
        return invalid;

    }
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $scope.companydetails = {};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });

    $scope.checkPayerLink = false;
    $scope.checkValidation = function() {

        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
        if ($scope.checkundefined($scope.quotation.mloCode)) {
            msg = msg + "<li>CUSTOMER :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.quotation.currencyCode)) {
            msg = msg + "<li>CURRENCY :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.quotation.quotationType)) {
            msg = msg + "<li>QUOTATION TYPE :Field is required.</li>";
        }

        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)) {
            msg = msg + "<li>VESSEL :Field is required.</li>";
        }
        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)) {
            msg = msg + "<li>VOYAGE :Field is required.</li>";
        }
        if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.teus) || $scope.quotation.teus==0)) {
            msg = msg + "<li>TEUS :Field is required.</li>";
        }
        if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.projVolume) || $scope.quotation.projVolume==0)) {
            msg = msg + "<li>Projected Volume :Field is required.</li>";
        }
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {
            chargesDetail.subValidfroms = $("#subValidfrom" + index).val();
            chargesDetail.subValidTos = $("#subValidTo" + index).val();
            if ($scope.checkundefined(chargesDetail.termsofshipment)) {
                msg = msg + "<li>Row :" + (index + 1) + "# TERMS OF SHIPMENT :Field is required.</li>";
            }
            if ($scope.checkBooleanundefined(chargesDetail.disabled) && $scope.checkundefined(chargesDetail.service)) {
                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
            }

            if ($scope.checkundefined(chargesDetail.pol)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.pod)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }
//            if ($scope.checkundefined(chargesDetail.payer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PAYER :Field is required.</li>";
//            } else{
//                
//                var payercheck = $filter('filter')($scope.subslotPayer, {
//                    payer : chargesDetail.payer,companycode:$scope.companydetails.text
//                }, true);
//                
//                if(!$scope.checkundefined(payercheck) && payercheck.length>0 && $scope.checkundefined($scope.quotation.subslot)){
//                    msg = msg + "<li>SUBSLOT : Please select subslot.</li>";
//                }else if(!$scope.checkundefined(payercheck) && payercheck.length>0 && !$scope.checkundefined($scope.quotation.subslot)
//                         && $scope.quotation.subslot!='BA1000'){
//                    var subslotcheck =   $filter('filter')(payercheck, {
//                        subslot : $scope.quotation.subslot,companycode:$scope.companydetails.text
//                    }, true);                   
//                    if($scope.checkundefined(subslotcheck)|| subslotcheck.length==0){
//                    msg = msg + "<li>SUBSLOT : Please select subslot as "+ payercheck[0].subslotname+" for payer "+payercheck[0].payername+"   </li>";
//                    }
//                }
//                
//            }
            if ($scope.checkundefined(chargesDetail.subValidfroms)) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM :Field is required.</li>";
            } else if ($scope.quotationForm["subValidfrom" + index].$invalid) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if ($scope.checkundefined(chargesDetail.subValidTos)) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID TILL :Field is required.</li>";
            } else if ($scope.quotationForm["subValidTo" + index].$invalid) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID TILL Must be a valid date format (dd/mm/yyyy).</li>";
            }
            
//            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' && $scope.checkundefined(chargesDetail.phcpayer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//            }
            
            var polva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pol
            }, true);

            var podva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pod
            }, true);

            if ($scope.checkundefined(polva) || polva.length <= 0) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(podva) || podva.length <= 0) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }

            if (isNaN(chargesDetail.qty1)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-1 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.qty2)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-2 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.qty3)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-3 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.rate1)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-1 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.rate2) && !angular.isNumber(chargesDetail.rate2)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-2 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.rate3)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-3 :Must be a positive integer .</li>";
            }

        });

                        
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetailList, chargeIndex) {
                        $scope.checkPayerLink = false;
                angular.forEach($scope.quotation.payerList, function(payerList, payerIndex) {
                    if (chargesDetailList.payer != null && chargesDetailList.payer != '' && chargesDetailList.payer != undefined) {
                        if (payerList.id == chargesDetailList.payer) {
                        $scope.checkPayerLink = true;
                        }
                    }   
                });
//            if (!$scope.checkPayerLink) {
//                msg = msg + "<li>Row :" + (chargeIndex + 1) + "# Payer not available.</li>";
//            }
        });

        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }

    }
    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.voyageList = datas;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });

    $scope.submit = function(transQuotForm) {

        /*
         * if (new validationService().checkFormValidity($scope.quotationForm)) {
         * $scope.save(transQuotForm); } else { toaster.pop('error', "Please
         * fill the required fields",
         * logger.getErrorHtmlNew($scope.quotationForm.$validationSummary),
         * 5500, 'trustedHtml'); }
         */
        var alertmsg = $scope.checkValidation();
        $('#quotationsave').attr('disabled', true);
        if ($scope.checkundefined(alertmsg)) {

            $scope.save(transQuotForm);
        } else {
            $('#quotationsave').attr('disabled', false);
            logger.logError(alertmsg);
        }
    };
    $scope.cancel = function() {
        $location.path("/quotation/list");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid = false, uqrvalid = false, bbovalid = false,mtmortingfee=false,phcvalid=false,mesvalid=false,sudvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
                        invalid = true;
                    }
                }
            });

        });
        if (invalid) {
            $('#quotationsave').attr('disabled', false);
            logger.logError(msg);
            return false;
        }
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory = '';

      
            if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                bbovalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'UQR' || row.pod == 'UQR') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                mesvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                sudvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
           
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add THC charges"
            }            
            
            
            if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                dohvalid = true;
                msg = "Please add THC charges"
            } 
            if (row.pol == 'IQSS' || row.pod == 'IQSS'  || row.pod == 'IQSJ' || row.pol == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQSK' || row.pod == 'IQSK') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'ICT' || row.pod == 'ICT') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'IQSG' || row.pod == 'IQSG') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQSP' || row.pod == 'IQSP') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
            if (row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                || row.pol == 'IQSP' || row.pod == 'IQSP'|| row.pol =='IQIST' || row.pod == 'IQIST'){
                
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){
                        phcvalid = true;
                        msg = "Please add PHC charges"
              }
                    
            }
            
          
            
            //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION

            if (row.pol == 'CNNGB' || row.pod == 'CNNGB' ||  row.pol == 'CNTAO' || row.pod == 'CNTAO'  ||  row.pol == 'CNSHA' || row.pod == 'CNSHA' ||  row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO'
               ||  row.pol == 'QAHMD' || row.pod == 'QAHMD' || row.pol == 'IQSS'  || row.pol == 'IQSJ' || row.pod == 'IQSS' || row.pol == 'IQSK' || row.pod == 'IQSK'    
               ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP'  
               ||  row.pol == 'ICT' || row.pod == 'ICT'  || row.pod == 'IQSJ'|| row.pol =='IQIST' || row.pod == 'IQIST' || row.pol =='QAMES' || row.pod == 'QAMES' || row.pol =='SDPZU' || row.pod == 'SDPZU') {

                if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT DOHA') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT DOHA' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }

                    });
                }

                if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'BERBERRA THC') {
                            bbovalid = false;
                        }

                        if (json.Type != null && json.Type.trim() == 'BERBERRA THC' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            bbovalid = true;
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }

                    });
                }
                var OFm20=0;OFm40=0;OFm45=0;
                if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS'   || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pod == 'IQSJ' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                    ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                        ||  row.pol == 'ICT' || row.pod == 'ICT' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST' ) {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if(json.Type != null && json.Type.trim() == 'OF'){
                            OFm20= json.M20;
                            OFm40= json.M40;
                            OFm45= json.M45;
                        }
                        if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR') {
                            uqrvalid = false;
                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            uqrvalid = true;
                            msg = "Please add charges for  THC AT UMMQASR Surcharge";
                        }

                    });
                }
                //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                
                if ((row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                    || row.pol == 'IQSP' || row.pod == 'IQSP' || row.pol =='IQIST' || row.pod == 'IQIST')){

                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR') {
                            phcvalid = false;
                        }
                       
                        if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            phcvalid = true;
                            msg = "Please add charges for  PHC AT UMMQASR Surcharge";
                        }

                    });
                
                }
                
                if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS'   || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pod == 'IQSJ' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                    ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                        ||  row.pol == 'ICT' || row.pod == 'ICT' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST') {
                    if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){                    
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "MT CONTAINER MONITORING FEE"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){
                         mtmortingfee=true;
                         msg="Please add MT CONTAINER MONITORING FEE charges";
                     }
                     
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE') {
                            mtmortingfee = false;
                        }

                        if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mtmortingfee = true;
                            msg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                        }

                    });
                    
                    }
                }
                 //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT QAHMD') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT QAHMD' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for  THC AT QAHMD Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT SHANGHAI Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT NINGBO Surcharge";
                        }

                    });
                }                
                
                if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT QINGDAO   Surcharge";
                        }

                    });
                }                

                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED') {
                            mesvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mesvalid = true;
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }

                    });
                }

                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN') {
                            sudvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            sudvalid = true;
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }

                    });
                }

            }
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
 if(!dohvalid){
                
                angular.forEach(gtJSON, function(handson, handId) {
                    if (handson.Type == 'OF' && (handson.M20 == undefined || handson.M20 == null || handson.M20 == 0) 
                            && (handson.M40 == undefined || handson.M40 == null || handson.M40 == 0) 
                            && (handson.M45 == undefined || handson.M45 == null || handson.M45 == 0) 
                            && (handson.D20 == undefined || handson.D20 == null || handson.D20 == 0) 
                            && (handson.D40 == undefined || handson.D40 == null || handson.D40 == 0) 
                            && (handson.D45 == undefined || handson.D45 == null || handson.D45 == 0)
                             ) {
                        
                        if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                            dohvalid = true;
                            msg = "Please add OF charges";
                        }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add OF charges";
                        }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                            dohvalid = true;
                            msg = " NIL value not allow for OF charge";
                        }
                    }else if(handson.Type == 'OF' && $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }

                })
                
                }
        });
        if (bbovalid || uqrvalid || dohvalid || mtmortingfee || phcvalid || mesvalid || sudvalid) {
            $('#quotationsave').attr('disabled', false);
            logger.logError(msg)

        } else {

            var frmData = new FormData();
            frmData.append("file", $scope.excelfile);
            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            $scope.quotation.oldQuotationNo = $stateParams.quotationNo;
            if ($scope.companydetails.text != 'C0001') {
                $http.post('app/Quotation/checkDuplicatQuot', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                            if (data.success == true) {
                                $scope.savedata(quotation);
                            } else {
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                    plain : true,
                                    scope : $scope
                                }).then(function(value) {
                                    $scope.savedata(quotation);
                                });
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                    } else {

                        logger.logError(data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {

                $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        $scope.savedata(quotation);
                    } else {
                        ngDialog.openConfirm({
                            template :

                            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                            plain : true,
                            scope : $scope
                        }).then(function(value) {
                            $scope.savedata(quotation);
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            
                
               
            }

        }

    }
    
    $scope.savedata=function(quotation){
        $http.post('app/Quotation/saveQuotation', quotation).success(function(data) {

            if (data.success == true) {

                if ($scope.files.length > 0) {

                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                        $.ajax({
                            type : "POST",
                            url : "app/Quotation/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                            }
                        });
                    });

                }
                logger.logSuccess("Data Saved Successfully");
                $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
            } else {
                logger.logError(data.message);
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    function handpervQuot(index, payerPorts) {
        $http.post('app/Quotation/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true
                }, {
                    "data" : "M20",
                    readOnly : true
                }, {
                    "data" : "M40",
                    readOnly : true
                }, {
                    "data" : "M45",
                    readOnly : true
                }, {
                    "data" : "D20",
                    readOnly : true
                }, {
                    "data" : "D40",
                    readOnly : true
                }, {
                    "data" : "D45",
                    readOnly : true
                } ],
            });

        }).error(function(data) {

        });
    }
    function hideActivePapers(index, handsontable, data, container) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50, 100 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : [ "NIL" ],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true, 

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {

                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            }

        });

    }
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }

});
app.controller('QuotationAddSeleCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {

    $scope.checkpattern = function() {

        return true;

    }

    $scope.copyQuot = function(index, row) {
        var idx = index - 1;

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }

    $scope.clearData = function(obj) {

        if (obj == 'MLO') {
            $scope.quotation.mloCode = '';
            $('#mlo_id .selectivityId').click();
        } else if (obj == 'VESSEL') {
            $scope.quotation.vessel = '';
            $('#vessel_id .selectivityId').click();
        } else if (obj == 'QUOTTYPE') {
            $scope.quotation.quotationType = '';
            $('#quotationType_id .selectivityId').click();
        } else if (obj == 'VOYAGE') {
            $scope.quotation.voyage = '';
            $('#voyage_id .selectivityId').click();
        }else if (obj == 'ContainerType') {
            $scope.quotation.containerType = '';
            $('#containerType_id .selectivityId').click();
        }else if (obj == 'containerTypeBilling') {
            $scope.quotation.containerTypeBilling = '';
            $('#containerType_id_Billing .selectivityId').click();
        }else if (obj == 'SLOTTYPE') {
            $scope.quotation.subslot = '';
            $('#subslot_id .selectivityId').click();
        }else if (obj == 'CURRENCY') {
            $scope.quotation.currencyCode = '';
            $('#currency_id .selectivityId').click();
        }

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.checkNumberundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' ) {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.checkBooleanundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value==false) {
            invalid = true;
        }
        return invalid;

    }
    
 
    $scope.companydetails = {};
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });

	$scope.checkPayerLink = false;
    $scope.checkValidation = function() {

        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
        if ($scope.checkundefined($scope.quotation.mloCode)) {
            msg = msg + "<li>CUSTOMER :Field is required.</li>";
        }
         if ($scope.checkundefined($scope.quotation.currencyCode)) {
            msg = msg + "<li>CURRECNY :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.quotation.quotationType)) {
            msg = msg + "<li>QUOTATION TYPE :Field is required.</li>";
        }

        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)) {
            msg = msg + "<li>VESSEL :Field is required.</li>";
        }
        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)) {
            msg = msg + "<li>VOYAGE :Field is required.</li>";
        } if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.teus) || $scope.quotation.teus==0)) {
            msg = msg + "<li>TEUS :Field is required.</li>";
        } if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.projVolume) || $scope.quotation.projVolume==0)) {
            msg = msg + "<li>Projected Volume :Field is required.</li>";
        }

        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {
            chargesDetail.subValidfroms = $("#subValidfrom" + index).val();
            chargesDetail.subValidTos = $("#subValidTo" + index).val();
            if ($scope.checkundefined(chargesDetail.termsofshipment)) {
                msg = msg + "<li>Row :" + (index + 1) + "# TERMS OF SHIPMENT :Field is required.</li>";
            }
            if ($scope.checkBooleanundefined(chargesDetail.disabled) && $scope.checkundefined(chargesDetail.service)) {
                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
            }
//            if ( $scope.companydetails.text != 'C0001' && $scope.checkundefined(chargesDetail.service)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
//            }

            if ($scope.checkundefined(chargesDetail.pol)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.pod)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }
//            if ($scope.checkundefined(chargesDetail.payer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PAYER :Field is required.</li>";
//            }
//             else{
//                
//                 var payercheck = $filter('filter')($scope.subslotPayer, {
//                     payer : chargesDetail.payer,companycode:$scope.companydetails.text
//                 }, true);
//                 if(!$scope.checkundefined(payercheck) && payercheck.length>0 && $scope.checkundefined($scope.quotation.subslot)){
//                     msg = msg + "<li>SUBSLOT : Please select subslot.</li>";
//                 }else if(!$scope.checkundefined(payercheck) && payercheck.length>0 && !$scope.checkundefined($scope.quotation.subslot)
//                          && $scope.quotation.subslot!='BA1000'){
//                     var subslotcheck =   $filter('filter')(payercheck, {
//                         subslot : $scope.quotation.subslot,companycode:$scope.companydetails.text
//                     }, true);                   
//                     if($scope.checkundefined(subslotcheck)|| subslotcheck.length==0){
//                     msg = msg + "<li>SUBSLOT : Please select subslot as "+ payercheck[0].subslotname+" for payer "+payercheck[0].payername+"   </li>";
//                     }
//                 }
//                
//            }
            
            
            
            if ($scope.checkundefined(chargesDetail.subValidfroms)) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM :Field is required.</li>";
            } else if ($scope.quotationForm["subValidfrom" + index].$invalid) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM Must be a valid date format (dd/mm/yyyy).</li>";
            }
            if ($scope.checkundefined(chargesDetail.subValidTos)) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID TILL :Field is required.</li>";
            } else if ($scope.quotationForm["subValidTo" + index].$invalid) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID TILL Must be a valid date format (dd/mm/yyyy).</li>";
            }
            
//            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' && $scope.checkundefined(chargesDetail.phcpayer)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//            }  
            var polva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pol
            }, true);

            var podva = $filter('filter')(chargesDetail.portList, {
                id : chargesDetail.pod
            }, true);

            if ($scope.checkundefined(polva) || polva.length <= 0) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(podva) || podva.length <= 0) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }

            if (isNaN(chargesDetail.qty1)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-1 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.qty2)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-2 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.qty3)) {
                msg = msg + "<li>Row :" + (index + 1) + "# QTY-3 :Must be a positive integer .</li>";
            }

            if (isNaN(chargesDetail.rate1)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-1 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.rate2) && !angular.isNumber(chargesDetail.rate2)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-2 :Must be a positive integer .</li>";
            }
            if (isNaN(chargesDetail.rate3)) {
                msg = msg + "<li>Row :" + (index + 1) + "# RATE-3 :Must be a positive integer .</li>";
            }

        });
                        
        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetailList, chargeIndex) {
                        $scope.checkPayerLink = false;
                angular.forEach($scope.quotation.payerList, function(payerList, payerIndex) {
                    if (chargesDetailList.payer != null && chargesDetailList.payer != '' && chargesDetailList.payer != undefined) {
                        if (payerList.id == chargesDetailList.payer) {
                        $scope.checkPayerLink = true;
                        }
                    }   
                });
//            if (!$scope.checkPayerLink) {
//                msg = msg + "<li>Row :" + (chargeIndex + 1) + "# Payer not available.</li>";
//            }
        });
		
        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }

    }
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
            $("#handsonprevdiv" + index).css("display", "none");

        }

    }
    /*
     * $scope.display_limit = 50;
     * 
     * $scope.increaseLimit = function () { if ($scope.display_limit <
     * $scope.mloList.length) { $scope.display_limit += 50; } };
     */
    $scope.termsofshipmentList = [];
    $scope.quotationTypeList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.containerTypeList=[];
    $scope.containerTypeBillingList=[];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);        
        data = {};
        data = [{id:"OOG",text:"OOG"},{id:"BREAKBULK",text:"BREAKBULK"},{id:"CASHEW",text:"CASHEW"},{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"MUNTAJAT CARGO",text:"MUNTAJAT CARGO"},{id:"HELIUM TANKS",text:"HELIUM TANKS"},{id:"LPG TANKS",text:"LPG TANKS"},{id:"T/S",text:"T/S"},{id:"CAR",text:"CAR"},{id:"FLEXI GENERAL",text:"FLEXI GENERAL"},{id:"ANIMAL FEED",text:"ANIMAL FEED"},{id:"MESSAID CARGO",text:"MESSAID CARGO"},{id:"T/S HAZ",text:"T/S HAZ"},{id:"T/S REEFER",text:"T/S REEFER"},{id:"OOG SPECIAL",text:"OOG SPECIAL"},{id:"GWADAR",text:"GWADAR"}
        ,{id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"},{id:"PALLET WIDE",text:"PALLET WIDE"},{id:"QATALUM CARGO",text:"QATALUM CARGO"},{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"},{id:"BITUTAINER",text:"BITUTAINER"},{id:"BOROUGE",text:"BOROUGE"},{id:"T/S REEFER AND IMCO",text:"T/S REEFER AND IMCO"},
        {id:"LUMPSUM",text:"LUMPSUM"},{id:"IKEA BIZ",text:"IKEA BIZ"}];
        $scope.containerTypeList=data; 
        data = {};
        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"JV TBL",text:"JV TBL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"}];
        $scope.containerTypeBillingList=data;
        
    }
    
    $scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
    $scope.currencyList.push(currList);
    
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);
    }

    $scope.quotation = {
        vessel : '',
        quotationType : '',
        rateRequestNo :'',
        voyage : '',
        mloCode : '',
        currencyCode:'USD',
        mlo : '',
        allinrate : false,
        verify:false,
        payerList : [],
        charges : [],
        isprivate : false,
        pcsInvoice : false,
        tendershare : 0,
        checktendershare:0,
        containerType:'',
        containerTypeBilling:'',
        teus:0,
        projVolume:0,
    }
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
    $scope.disabled = false;
    $scope.subslotPayer =[];
    $scope.editdata = function() {
        $scope.mloMaster = [];

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
            $scope.subslotPayer = datas;
            }).error(function(datas) {
        });
        $scope.id = $stateParams.quotationNo;
        $http.get('app/Quotation/getSlot').success(function(datas) {
            console.log(datas);
            $scope.slotList = datas.lQuotationBean;
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);

                    $http.get('app/Quotation/getPayementCenter').success(function(datas) {
                        $scope.paymentcenter = datas.lQuotationBean;
                        
                        $http.get('app/commonUtility/getSector').success(function(datas) {
                            $scope.sectorList = datas.commonUtilityBean;
                            $http.post('app/Quotation/editQuotationDetails', $scope.id).success(function(datas) {
                                $scope.quotations = datas.lQuotationBean[0];
                                $scope.quotation = {
                                    vessel : '',
                                    quotationType : '',
                                    rateRequestNo :'',
                                    voyage : '',
                                    mloCode : '',
                                    currencyCodeCode:'',
                                    payerList : [],
                                    allinrate : false,
                                    verify:false,
                                    tendershare : 0,
                                    checktendershare:0,
                                    containerType:'',
                                    containerTypeBilling:'',
                                    subslot : '',
                                    teus:0,
                                    projVolume:0,
                                    charges : [ {
                                        chargesDetails : [ {
                                            termsofshipment : 'FIFO',
                                            portList : [],
                                            payerList : [],
                                            payment : '',
                                            service : '',
                                            pol : '',
                                            pod : '',
                                            payer : '',
                                            subValidfroms : '',
                                            subValidTos : '',
                                            slotloss : 0.0,
                                            phcpayer : '',
                                            thcjeapayer : '',
                                            thcuqrpayer : '',
                                            mtmonitoring:'',
                                            thcqahmdpayer:'',
                                            ipapayer:'',
                                            qty1 : 0,
                                            qty2 : 0,
                                            qty3 : 0,
                                            rate1 : 0,
                                            rate2 : 0,
                                            rate3 : 0,
                                            trans : false,
                                            pricingremarks:''
                                        } ]
                                    } ]
                                }

                                $scope.quotation.mloName = $scope.quotations.mloName;
                                $scope.quotation.dataOfIssues = $scope.quotations.dataOfIssue;
                                $scope.quotation.paymentTerms = $scope.quotations.paymentTerms;
                                $scope.quotation.quotationType = $scope.quotations.quotationType;
                                $scope.quotation.mloCode = $scope.quotations.mloCode;
                                $scope.quotation.currencyCode = $scope.quotations.currencyCode;
                                $scope.quotation.vessel = $scope.quotations.vessel;
                                $scope.quotation.payerList = $scope.quotations.payerList;
                                $scope.quotation.allinrate = $scope.quotations.allinrate;
                                $scope.quotation.verify = $scope.quotations.verify; 
                                $scope.quotation.approveby = $scope.quotations.approveby;
                                $scope.quotation.isprivate = $scope.quotations.isprivate;
                                $scope.quotation.pcsInvoice = $scope.quotations.pcsInvoice;
                                //$scope.quotation.prmoc = $scope.quotations.prmoc;
                                $scope.quotation.tendershare = $scope.quotations.tendershare;
                                $scope.quotation.checktendershare = $scope.quotations.tendershare;
                                $scope.quotation.files = $scope.quotations.files;
                                $scope.quotation.customerapprovedate = $scope.quotations.customerapprovedate;
                                $scope.quotation.containerType = $scope.quotations.containerType;
                                $scope.quotation.containerTypeBilling = $scope.quotations.containerTypeBilling;
                                $scope.quotation.subslot = $scope.quotations.subslot;
                                $scope.quotation.teus = $scope.quotations.teus;
                                $scope.quotation.projVolume = $scope.quotations.projVolume;
                                $scope.quotation.woNo = $scope.quotations.woNo;
                                if ($scope.quotation.approveby != '' && $scope.quotation.approveby != null && $scope.quotation.approveby != undefined && $scope.quotation.approveby != 'null') {
                                    $scope.disabled = true;
                                }

                                $scope.quotation.charges = [ {
                                    chargesDetails : []
                                } ];
                                if ($scope.quotations.vessel != null && $scope.quotations.vessel != undefined && $scope.quotations.vessel != '') {
                                    $http.get('app/commonUtility/voyageList?vesselCode='+$scope.quotations.vessel).success(function(datas) {
                                        $scope.voyageList = datas;
                                        $scope.voyage = $scope.quotations.voyage;
                                        var obj = $filter('filter')($scope.voyageList, {
                                            id : $scope.quotations.voyage
                                        });
                                        $scope.quotation.voyage = $scope.quotations.voyage;
                                    }).error(function(data) {

                                    });
                                }
                                angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                    var table = {
                                        select : '',
                                        service : chargesDetail.sectorCode,
                                        pol : chargesDetail.pol,
                                        pod : chargesDetail.pod,
                                        payer : chargesDetail.payerCode,
                                        subValidfroms : chargesDetail.validFrom,
                                        subValidTos : chargesDetail.validTill,
                                        handson : chargesDetail.handson,
                                        remarks : chargesDetail.remarks,
                                        payment : chargesDetail.payment,
                                        termsofshipment : chargesDetail.termsofshipment,
                                        portList : chargesDetail.portList,
                                        payerList : chargesDetail.payerList,
                                        slotloss : chargesDetail.slotloss,
                                        disabled : false,
                                        updatedhistory : chargesDetail.updatedhistory,
                                        phcpayer : chargesDetail.phcpayer,
                                        invoiceDt : chargesDetail.invoiceDt,
                                        thcjeapayer : chargesDetail.thcjeapayer,
                                        thcuqrpayer : chargesDetail.thcuqrpayer,
                                        mtmonitoring:chargesDetail.mtmonitoring,
                                        thcqahmdpayer:chargesDetail.thcqahmdpayer,
                                        ipapayer:chargesDetail.ipapayer,
                                        qty1 : chargesDetail.qty1,
                                        qty2 : chargesDetail.qty2,
                                        qty3 : chargesDetail.qty3,
                                        rate1 : chargesDetail.rate1,
                                        rate2 : chargesDetail.rate2,
                                        rate3 : chargesDetail.rate3,
                                        trans : chargesDetail.trans,
                                        pricingremarks:chargesDetail.pricingremarks
                                    }
                                    
                                    if (chargesDetail.approveby != '' && chargesDetail.approveby != null && chargesDetail.approveby != undefined && chargesDetail.approveby != 'null') {
                                        table.disabled = true;
                                    }
                                    console.log(chargesDetail.payerList);
                                    var size = [];
                                    $scope.quotation.charges[0].chargesDetails.push(table);

                                });
                                $http.get('app/Quotation/handsonData').success(function(datas) {
                                    if (datas.success == true) {
                                        var data = datas.ldata;
                                        $scope.surcharge = data[0].surchargeDefault;
                                        $scope.surchargesData = data[0].surchargeDefault;
                                        $scope.defaultdata = angular.copy($scope.surchargesData);
                                        $scope.container = data[0].container;
                                        $scope.getSurchargeNOTDefault = data[0].surcharge;
                                        angular.forEach($scope.quotations.charges[0].chargesDetails, function(chargesDetail, index) {

                                            $scope.quotation.charges[0].chargesDetails[index].payer = $scope.quotations.charges[0].chargesDetails[index].payerCode;
                                            $scope.quotation.voyage = $scope.quotations.voyage;
                                            // hideActivePapers(index,
                                            // 'handson', $scope.surchargesData,
                                            // $scope.container);
                                            hideActivePapers(index, 'handson', chargesDetail.handson, $scope.container, chargesDetail.approveby);
                                            $('#subValidToDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate : "01/01/2015"
                                            })
                                            $("#subValidToDate" + index).on("dp.change", function(e) {
                                                var from = $("#subValidfrom" + index).val();
                                                var date = from.split("/");
                                                from = new Date(date[2], date[1] - 1, date[0]);
                                                var to = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid To greater then  Valid From");
                                                    $("#subValidTo" + index).val('');
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidTos = '';
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidTo = '';

                                                }

                                            });
                                            $('#subValidfromDate' + index).datetimepicker({
                                                format : 'DD/MM/YYYY',
                                                pickTime : false,
                                                minDate : "01/01/2015"
                                            })
                                            $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                var to = $("#subValidTo" + index).val();
                                                var date = to.split("/");
                                                to = new Date(date[2], date[1] - 1, date[0]);

                                                var from = e.date._d;
                                                if (to < from) {
                                                    logger.logError("Please Select Valid From less then  Valid To");
                                                    $("#subValidfrom" + index).val('');
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidfroms = '';
                                                    $scope.quotation.charges[0].chargesDetails[index].subValidfrom = '';
                                                }

                                            });
                                        });

                                    }
                                }).error(function(data) {

                                });

                            }).error(function(data) {

                            });
                        }).error(function(data) {

                        });

                    }).error(function(data) {

                    });
                }).error(function(data) {

                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }
    $scope.mloList = [];
    $scope.$watch('quotation.mloCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if ($scope.mloList.length > 0) {
                var obj = $filter('filter')($scope.mloList, {
                    id : newValue
                });
                $scope.quotation.paymentTerms = obj[0].paymentTerms;
            }
            $scope.payerPorts = {
                mloCode : newValue,
                pol : '',
                pod : ''
            }

            $http.post('app/Quotation/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

                $scope.quotation.payerList = payerPortsdata.lQuotationBean;

            }).error(function(data) {

            });
            angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                $scope.payerPorts = {
                    mloCode : newValue,
                    pol : row.pol,
                    pod : row.pod,
                    quotationNo : $scope.id
                }
                handpervQuot(index, $scope.payerPorts);
            });

        } else {
            if ($scope.quotation.charges.length == 1) {
                angular.forEach($scope.quotation.charges[0].chargesDetails, function(row, index) {
                    $scope.quotation.charges[0].chargesDetails[index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[index].payer = '';
                });
            }

        }

    });

    $scope.dropdownValue = function() {
        $scope.edit = false;

        $scope.quotation = {
            vessel : '',
            quotationType : '',
            rateRequestNo :'',
            voyage : '',
            mloCode : '',
            currencyCode:'',
            subslot : '',
            payerList : [],
            isprivate : false,
            pcsInvoice : false,
            allinrate : false,
            verify:false,
            files : [],
            tendershare : 0,
            checktendershare:0,
            containerType:'',
            teus:0,
            projvolume:0,
            charges : [ {
                chargesDetails : [ {
                    termsofshipment : 'FIFO',
                    portList : [],
                    payerList : [],
                    payment : '',
                    service : '',
                    pol : '',
                    pod : '',
                    payer : '',
                    subValidfroms : '',
                    subValidTos : '',
                    slotloss : 0.0,
                    phcpayer : '',
                    thcjeapayer : '',
                    thcuqrpayer : '',
                    mtmonitoring:'',
                    thcqahmdpayer:'',
                    ipapayer:'',
                    qty1 : 0,
                    qty2 : 0,
                    qty3 : 0,
                    rate1 : 0,
                    rate2 : 0,
                    rate3 : 0,
                    trans : false
                } ]
            } ]
        }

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
        $scope.quotation.dataOfIssues = today;
        $scope.quotation.currencyCode = 'USD';

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
            $scope.subslotPayer = datas;
            }).error(function(datas) {
        });
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.slotList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });
        
		//$http.get('app/invoice/lpo/getCurrencyList').success(function(datas) {
			//$scope.currencyList = datas;
		//}).error(function(datas) {
		//});

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayementCenter').success(function(datas) {
            $scope.paymentcenter = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {

                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[0].portList = datas.lQuotationBean;

                }).error(function(data) {

                });

                hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container, '');
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('');

                        $scope.quotation.charges[0].chargesDetails[0].subValidTos = '';
                        $scope.quotation.charges[0].chargesDetails[0].subValidTo = '';
                    }

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('');
                        $scope.quotation.charges[0].chargesDetails[0].subValidfroms = '';
                        $scope.quotation.charges[0].chargesDetails[0].subValidfrom = '';

                    }

                });

            }
        }).error(function(data) {

        });

    }
    $scope.submitupdate = function(transQuotForm) {
        var alertmsg = $scope.checkValidation();

        if ($scope.checkundefined(alertmsg)) {
            $scope.update(transQuotForm);
        } else {
            logger.logError(alertmsg);
        }
        /*
         * if (new validationService().checkFormValidity($scope.quotationForm)) {
         * $scope.update(transQuotForm); } else { toaster.pop('error', "Please
         * fill the required fields",
         * logger.getErrorHtmlNew($scope.quotationForm.$validationSummary),
         * 5500, 'trustedHtml'); }
         */
    };
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];
    $scope.quotation.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.quotation.files, {
                filename : $scope.excelfile.name
            }, true);
        }
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
			});

		}

	}
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.quotation.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.quotation.files = $scope.tempfilename;

    }
    $scope.update = function() {
        var quotation = $scope.quotation;
        var s1 = "";

        var mlo = $scope.quotation.mloCode;
        $scope.validated = true;
        var invalid = false;
        var msg = '';

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {
                if (subindex != index) {
                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
                        invalid = true;
                    }
                }
            });

        });
        if (invalid) {
            logger.logError(msg);
            return false;
        }
        var dohvalid = false, uqrvalid = false, bbovalid = false,mtmortingfee=false,phcvalid=false,mesvalid=false,sudvalid=false;
        var invoicecheck = false;
        var invoiceDt = "";
        var polinvoice = "";
        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            if (row.invoiceDt != null && row.invoiceDt != undefined && row.invoiceDt != '') {
                var fromDate = row.invoiceDt;
                var toDate = row.subValidTos;
                var from = fromDate.split("/");
                var to = toDate.split("/");
                toDate = new Date(to[2], to[1] - 1, to[0]);
                fromDate = new Date(from[2], from[1] - 1, from[0]);
                if (toDate < fromDate) {
                    invoicecheck = true;
                    invoiceDt = row.invoiceDt;
                    polinvoice = row.pol + "-" + row.pod;
                }
            }
          
            row.updatedhistory = row.updatedhistory;
            if (!row.disabled) {

                if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                    bbovalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'UQR' || row.pod == 'UQR') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    mesvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    sudvalid = true;
                    msg = "Please add THC charges"
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
                
                
                if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                    dohvalid = true;
                    msg = "Please add THC charges"
                }
                
                if (row.pol == 'IQSS' || row.pod == 'IQSS'  || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'IQSK' || row.pod == 'IQSK') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                
                if (row.pol == 'ICT' || row.pod == 'ICT') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                
                if (row.pol == 'IQSG' || row.pod == 'IQSG') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                if (row.pol == 'IQSP' || row.pod == 'IQSP') {
                    uqrvalid = true;
                    msg = "Please add THC charges"
                }
                //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                if (row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                    || row.pol == 'IQSP' || row.pod == 'IQSP' || row.pol =='IQIST' || row.pod == 'IQIST'){
                    var mtfee = $filter('filter')(gtJSON, {
                        Type : "PHC AT UMMQASR"
                    },true); 
                     if($scope.checkundefined(mtfee) && mtfee.length==0){
                            phcvalid = true;
                            msg = "Please add PHC charges"
                  }
                }
                
                 
                //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION

                if (row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'CNTAO' || row.pod == 'CNTAO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO'
                   ||  row.pol == 'QAHMD' || row.pod == 'QAHMD' || row.pol == 'IQSS'  || row.pol == 'IQSJ' || row.pod == 'IQSS' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                   ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                   ||  row.pol == 'ICT' || row.pod == 'ICT'  || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST' || row.pol =='QAMES' || row.pod == 'QAMES' || row.pol =='SDPZU' || row.pod == 'SDPZU') {
                    if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT DOHA') {
                                dohvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT DOHA' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add charges for  THC AT DOHA Surcharge";
                            }

                        });
                    }

                    if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'BERBERRA THC') {
                                bbovalid = false;
                            }

                            if (json.Type != null && json.Type.trim() == 'BERBERRA THC' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                bbovalid = true;
                                msg = "Please add charges for  BERBERRA THC Surcharge";
                            }

                        });
                    }
                    var OFm20=0;OFm40=0;OFm45=0;
                    if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS' || row.pol == 'IQSJ' || row.pod == 'IQSS' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                        ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                            ||  row.pol == 'ICT' || row.pod == 'ICT' || row.pod == 'IQSJ' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR') {
                                uqrvalid = false;
                            }
                            if(json.Type != null && json.Type.trim() == 'OF'){
                                OFm20= json.M20;
                                OFm40= json.M40;
                                OFm45= json.M45;
                            }
                            if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                uqrvalid = true;
                                msg = "Please add charges for  THC AT UMMQASR Surcharge";
                            }

                        });
                    }

                    //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                                 
                                  if ((row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                                      || row.pol == 'IQSP' || row.pod == 'IQSP' || row.pol =='IQIST' || row.pod == 'IQIST')){

                                      angular.forEach(gtJSON, function(json, jsindex) {
                                          if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR') {
                                              phcvalid = false;
                                          }
                                        
                                          if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                              phcvalid = true;
                                              msg = "Please add charges for  PHC AT UMMQASR Surcharge";
                                          }

                                      });
                                  
                                  }
                                  
                                  if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS'   || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pod == 'IQSJ' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                                      ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                                          ||  row.pol == 'ICT' || row.pod == 'ICT' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST') {
                                      if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){                    
                                      var mtfee = $filter('filter')(gtJSON, {
                                          Type : "MT CONTAINER MONITORING FEE"
                                      },true); 
                                       if($scope.checkundefined(mtfee) && mtfee.length==0){
                                           mtmortingfee=true;
                                           msg="Please add MT CONTAINER MONITORING FEE charges";
                                       }
                                       
                                      angular.forEach(gtJSON, function(json, jsindex) {
                                          if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE') {
                                              mtmortingfee = false;
                                          }

                                          if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                              mtmortingfee = true;
                                              msg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                                          }

                                      });
                                      
                                      }
                                  }
                                   //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                    if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT QAHMD') {
                                dohvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT QAHMD' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add charges for  THC AT QAHMD Surcharge";
                            }

                        });
                    }
                    
                    if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                                dohvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add charges for THC AT SHANGHAI Surcharge";
                            }

                        });
                    }
                    
                    if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                                dohvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add charges for THC AT NINGBO Surcharge";
                            }

                        });
                    }    
                    
                    if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO') {
                                dohvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add charges for THC AT QINGDAO  Surcharge";
                            }

                        });
                    }   

                    if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED') {
                                mesvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                mesvalid = true;
                                msg = "Please add charges for  THC AT MESAIEED Surcharge";
                            }

                        });
                    }

                    if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                        angular.forEach(gtJSON, function(json, jsindex) {
                            if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN') {
                                sudvalid = false;

                            }

                            if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                sudvalid = true;
                                msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                            }

                        });
                    }

                }
				if ($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type == '' || row.handson[0].Type == null) {
					dohvalid = true;
					msg = "Please add charges or add NIL charges";
				}
                
                if(!dohvalid){
                    
                    angular.forEach(gtJSON, function(handson, handId) {
                        if (handson.Type == 'OF' && (handson.M20 == undefined || handson.M20 == null || handson.M20 == 0) 
                                && (handson.M40 == undefined || handson.M40 == null || handson.M40 == 0) 
                                && (handson.M45 == undefined || handson.M45 == null || handson.M45 == 0) 
                                && (handson.D20 == undefined || handson.D20 == null || handson.D20 == 0) 
                                && (handson.D40 == undefined || handson.D40 == null || handson.D40 == 0) 
                                && (handson.D45 == undefined || handson.D45 == null || handson.D45 == 0)
                                 ) {
                            
                            if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                                dohvalid = true;
                                msg = "Please add OF charges";
                            }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                                dohvalid = true;
                                msg = "Please add OF charges";
                            }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                                dohvalid = true;
                                msg = " NIL value not allow for OF charge";
                            }
                        }else if(handson.Type == 'OF' &&  $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                            dohvalid = true;
                            msg = " NIL value not allow for OF charge";
                        }

                    })
                    
                    }
            }
        });
        if (bbovalid || uqrvalid || dohvalid || mtmortingfee || phcvalid || mesvalid || sudvalid) {
            logger.logError(msg);
        } else {
            if (invoicecheck) {
                ngDialog.openConfirm({
                    template :

                    ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + '  Invoice already generated with valid date (' + invoiceDt + ') for port pair ' + polinvoice + '.Do you like to make this quotation as invalid? ' + '    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                    plain : true,
                    scope : $scope
                }).then(function(value) {
                    $scope.quotation.mlo = '';

                    $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                    console.log(quotation);
                    $scope.quotation.quotationNo = $scope.id
                    $http.post('app/Quotation/deleteQuotation', $scope.quotation.quotationNo).success(function(data) {

                        if (data == true) {
                            logger.logSuccess("Invalid Quotation Successfully");
                            $location.path("/quotation/list")
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                }, function(reject) {
                    console.log(reject);

                });
            } else {
                $scope.quotation.mlo = '';
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $scope.quotation.quotationNo = $scope.id
                if ($scope.companydetails.text != 'C0001') {
                    $http.post('app/Quotation/checkDuplicatQuot', $scope.quotation).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
                        if (data.success == true) {
                            $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                                if (data.success == true) {
                                    $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {
                                        if (data.success == true) {
                                            if ($scope.files.length > 0) {

                                                angular.forEach($scope.files, function(files, index) {
                                                    var frmData = new FormData();
                                                    frmData.append("file", files);
                                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                                    $.ajax({
                                                        type : "POST",
                                                        url : "app/Quotation/saveuploadfile",
                                                        data : frmData,
                                                        contentType : false,
                                                        processData : false,
                                                        success : function(result) {
                                                        }
                                                    });
                                                });

                                            }
                                            logger.logSuccess("Data Updated Successfully");
                                            $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                        } else {
                                            logger.logError(data.message);
                                        }

                                    }).error(function(data) {
                                        logger.logError("Error Please Try Again");
                                    });
                                } else {
                                    ngDialog.openConfirm({
                                        template :

                                        ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                        '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                        plain : true,
                                        scope : $scope
                                    }).then(function(value) {
                                        $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                                            if (data.success == true) {
                                                if ($scope.files.length > 0) {

                                                    angular.forEach($scope.files, function(files, index) {
                                                        var frmData = new FormData();
                                                        frmData.append("file", files);
                                                        frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                                        $.ajax({
                                                            type : "POST",
                                                            url : "app/Quotation/saveuploadfile",
                                                            data : frmData,
                                                            contentType : false,
                                                            processData : false,
                                                            success : function(result) {
                                                            }
                                                        });
                                                    });

                                                }
                                                logger.logSuccess("Data Updated Successfully");
                                                $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                            } else {
                                                logger.logError(data.message);
                                            }

                                        }).error(function(data) {
                                            logger.logError("Error Please Try Again");
                                        });
                                    });
                                }
                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                        
                            
                           
                        } else {
                            logger.logError(data.message);
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {

                    $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                        if (data.success == true) {
                            $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {
                                if (data.success == true) {
                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/Quotation/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Data Updated Successfully");
                                    $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                } else {
                                    logger.logError(data.message);
                                }

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
                        } else {
                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?   </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                plain : true,
                                scope : $scope
                            }).then(function(value) {
                                $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                                    if (data.success == true) {
                                        if ($scope.files.length > 0) {

                                            angular.forEach($scope.files, function(files, index) {
                                                var frmData = new FormData();
                                                frmData.append("file", files);
                                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                                $.ajax({
                                                    type : "POST",
                                                    url : "app/Quotation/saveuploadfile",
                                                    data : frmData,
                                                    contentType : false,
                                                    processData : false,
                                                    success : function(result) {
                                                    }
                                                });
                                            });

                                        }
                                        logger.logSuccess("Data Updated Successfully");
                                        $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                    } else {
                                        logger.logError(data.message);
                                    }

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });
                            });
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                
                    
                   
                
                   /* $http.post('app/Quotation/updateQuotation', $scope.quotation).success(function(data) {

                        if (data.success == true) {
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", $scope.id);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                        }
                                    });
                                });

                            }
                            logger.logSuccess("Data Updated Successfully");
                            $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });*/
                }
            }

        }

    }
    $scope.functiondata = function() {
        $scope.id = $stateParams.quotationNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editdata();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdownValue();
        }
    }
    $scope.functiondata();
    $scope.addRow = function(tables) {

        var chargedata = {
            termsofshipment : 'FIFO',
            portList : [],
            payerList : [],
            payment : '',
            service : '',
            pol : '',
            pod : '',
            payer : '',
            subValidfroms : '',
            subValidTos : '',
            slotloss : 0.0,
            phcpayer : '',
            thcjeapayer : '',
            thcuqrpayer : '',
            thcqahmdpayer:'',
            mtmonitoring:'',
            ipapayer:'',
            qty1 : 0,
            qty2 : 0,
            qty3 : 0,
            rate1 : 0,
            rate2 : 0,
            rate3 : 0,
            trans : false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;
        $http.get('app/Quotation/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/Quotation/getPort').success(function(datas) {
                    $scope.quotation.charges[0].chargesDetails[ln].portList = datas.lQuotationBean;
                }).error(function(data) {

                });

                hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container, '');
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('');
                        $scope.quotation.charges[0].chargesDetails[ln].subValidTos = '';
                        $scope.quotation.charges[0].chargesDetails[ln].subValidTo = '';
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false,
                    minDate : "01/01/2015"
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('');
                        $scope.quotation.charges[0].chargesDetails[ln].subValidfroms = '';
                        $scope.quotation.charges[0].chargesDetails[ln].subValidfrom = '';

                    }

                });
            }
        }).error(function(data) {

        });

    }

    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.voyageList = datas;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });

    $scope.submit = function(transQuotForm) {
        var alertmsg = $scope.checkValidation();
        $('#quotationsave').attr('disabled', true);
        if ($scope.checkundefined(alertmsg)) {
            $scope.save(transQuotForm);

        } else {
            logger.logError(alertmsg);
            $('#quotationsave').attr('disabled', false);
        }
        /*
         * if (new validationService().checkFormValidity($scope.quotationForm)) {
         * $scope.save(transQuotForm); } else { toaster.pop('error', "Please
         * fill the required fields",
         * logger.getErrorHtmlNew($scope.quotationForm.$validationSummary),
         * 5500, 'trustedHtml'); }
         */
    };
    $scope.cancel = function() {
        $location.path("/quotation/list");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid = false, uqrvalid = false, bbovalid = false,mtmortingfee=false,phcvalid=false,mesvalid=false,sudvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
        console.log($scope.files);

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Quotation";
                        invalid = true;
                    }
                }
            });

        });
        if (invalid) {
            $('#quotationsave').attr('disabled', false);
            logger.logError(msg);
            return false;
        }

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {
            var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
            var gtJSON = JSON.parse(gtdata);
            row.handson = gtJSON;
            row.subValidfroms = $('#subValidfrom' + index).val();
            row.subValidTos = $('#subValidTo' + index).val();
            row.subValidTo = $filter('date')(row.subValidTos, 'dd/MM/yyyy');
            row.subValidfrom = $filter('date')(row.subValidfroms, 'dd/MM/yyyy');
            row.updatedhistory = '';

          
            if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                bbovalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'UQR' || row.pod == 'UQR') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                mesvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                sudvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add THC charges"
            }            
            
            if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                dohvalid = true;
                msg = "Please add THC charges"
            }     
            if (row.pol == 'IQSS' || row.pod == 'IQSS' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQSK' || row.pod == 'IQSK') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'ICT' || row.pod == 'ICT') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            
            if (row.pol == 'IQSG' || row.pod == 'IQSG') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            if (row.pol == 'IQSP' || row.pod == 'IQSP') {
                uqrvalid = true;
                msg = "Please add THC charges"
            }
            //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION
            if (row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                || row.pol == 'IQSP' || row.pod == 'IQSP' || row.pol =='IQIST' || row.pod == 'IQIST'){
                var mtfee = $filter('filter')(gtJSON, {
                    Type : "PHC AT UMMQASR"
                },true); 
                 if($scope.checkundefined(mtfee) && mtfee.length==0){
                        phcvalid = true;
                        msg = "Please add PHC charges"
              }
            }
            
         
            
            //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB' || row.pol == 'CNTAO' || row.pod == 'CNTAO' || row.pol == 'CNSHA' || row.pod == 'CNSHA' || row.pol == 'QADOH' || row.pod == 'QADOH' || row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'SOBBO' || row.pod == 'SOBBO'
                ||  row.pol == 'QAHMD' || row.pod == 'QAHMD' || row.pol == 'IQSS' || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                ||  row.pol == 'ICT' || row.pod == 'ICT' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST' || row.pol =='QAMES' || row.pod == 'QAMES' || row.pol =='SDPZU' || row.pod == 'SDPZU') {
                
                if (row.pol == 'QADOH' || row.pod == 'QADOH') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT DOHA') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT DOHA' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for  THC AT DOHA Surcharge";
                        }

                    });
                }

                if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'BERBERRA THC') {
                            bbovalid = false;
                        }

                        if (json.Type != null && json.Type.trim() == 'BERBERRA THC' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            bbovalid = true;
                            msg = "Please add charges for  BERBERRA THC Surcharge";
                        }

                    });
                }

                var OFm20=0;OFm40=0;OFm45=0;
                if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS' || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                  ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                      ||  row.pol == 'ICT' || row.pod == 'ICT' || row.pod == 'IQSJ' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST' ) {
                  angular.forEach(gtJSON, function(json, jsindex) {
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR') {
                          uqrvalid = false;
                      }
                      if(json.Type != null && json.Type.trim() == 'OF'){
                          OFm20= json.M20;
                          OFm40= json.M40;
                          OFm45= json.M45;
                      }
                      if (json.Type != null && json.Type.trim() == 'THC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                          uqrvalid = true;
                          msg = "Please add charges for  THC AT UMMQASR Surcharge";
                      }

                  });
              }
                

                //Start THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                            
                              if ((row.pol == 'IQSK' || row.pod == 'IQSK' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol == 'IQSS' || row.pod == 'IQSS'
                                  || row.pol == 'IQSP' || row.pod == 'IQSP' || row.pol =='IQIST' || row.pod == 'IQIST')){

                                  angular.forEach(gtJSON, function(json, jsindex) {
                                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR') {
                                          phcvalid = false;
                                      }
                                     
                                      if (json.Type != null && json.Type.trim() == 'PHC AT UMMQASR' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                          phcvalid = true;
                                          msg = "Please add charges for  PHC AT UMMQASR Surcharge";
                                      }

                                  });
                              
                              }
                              
                              if (row.pol == 'UQR' || row.pod == 'UQR' || row.pol == 'IQSS'   || row.pol == 'IQSJ'  || row.pod == 'IQSS' || row.pod == 'IQSJ' || row.pol == 'IQSK' || row.pod == 'IQSK'    
                                  ||  row.pol == 'IQSG' || row.pod == 'IQSG' || row.pol == 'IQUQC' || row.pod == 'IQUQC' || row.pol == 'IQSP' || row.pod == 'IQSP' 
                                      ||  row.pol == 'ICT' || row.pod == 'ICT' ||  row.pol == 'IQBGT' || row.pod == 'IQBGT' || row.pol =='IQIST' || row.pod == 'IQIST') {
                                  if(OFm20!=0 || OFm40!=0 ||  OFm45!=0){                    
                                  var mtfee = $filter('filter')(gtJSON, {
                                      Type : "MT CONTAINER MONITORING FEE"
                                  },true); 
                                   if($scope.checkundefined(mtfee) && mtfee.length==0){
                                       mtmortingfee=true;
                                       msg="Please add MT CONTAINER MONITORING FEE charges";
                                   }
                                   
                                  angular.forEach(gtJSON, function(json, jsindex) {
                                      if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE') {
                                          mtmortingfee = false;
                                      }

                                      if (json.Type != null && json.Type.trim() == 'MT CONTAINER MONITORING FEE' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0  && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                                          mtmortingfee = true;
                                          msg = "Please add charges for  MT CONTAINER MONITORING FEE Surcharge";
                                      }

                                  });
                                  
                                  }
                              }
                               //End THC AT UMQ AND HAMAD MANDATORY IN QUOTATION AND T/S QUOTATION  changes
                
                if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT QAHMD') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT QAHMD' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for  THC AT QAHMD Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT SHANGHAI' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT SHANGHAI Surcharge";
                        }

                    });
                }        
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT NINGBO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT NINGBO Surcharge";
                        }

                    });
                }                 
                if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO') {
                            dohvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT QINGDAO' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add charges for THC AT QINGDAO Surcharge";
                        }

                    });
                }                 
                
                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED') {
                            mesvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT MESAIEED' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            mesvalid = true;
                            msg = "Please add charges for  THC AT MESAIEED Surcharge";
                        }

                    });
                }
                
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    angular.forEach(gtJSON, function(json, jsindex) {
                        if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN') {
                            sudvalid = false;

                        }

                        if (json.Type != null && json.Type.trim() == 'THC AT PORT SUDAN' && json.M20 == 0.0 && json.M40 == 0.0 && json.M45 == 0.0 && json.D20 == 0.0 && json.D40 == 0.0 && json.D45 == 0.0 && (json.nilvalues == undefined || json.nilvalues == null || json.nilvalues == "" || json.nilvalues == 'null')) {
                            sudvalid = true;
                            msg = "Please add charges for  THC AT PORT SUDAN Surcharge";
                        }

                    });
                }

            }
            if($scope.checkundefined(row.handson.length) || row.handson.length == 0 || row.handson[0].Type ==''||row.handson[0].Type ==null) {
				dohvalid = true;
				msg = "Please add charges or add NIL charges";
			}
            
 if(!dohvalid){
                
                angular.forEach(gtJSON, function(handson, handId) {
                    if (handson.Type == 'OF' && (handson.M20 == undefined || handson.M20 == null || handson.M20 == 0) 
                            && (handson.M40 == undefined || handson.M40 == null || handson.M40 == 0) 
                            && (handson.M45 == undefined || handson.M45 == null || handson.M45 == 0) 
                            && (handson.D20 == undefined || handson.D20 == null || handson.D20 == 0) 
                            && (handson.D40 == undefined || handson.D40 == null || handson.D40 == 0) 
                            && (handson.D45 == undefined || handson.D45 == null || handson.D45 == 0)
                             ) {
                        
                        if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM') && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
                            dohvalid = true;
                            msg = "Please add OF charges";
                        }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')) {
                            dohvalid = true;
                            msg = "Please add OF charges";
                        }else if($scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                            dohvalid = true;
                            msg = " NIL value not allow for OF charge";
                        }
                    }else if(handson.Type == 'OF' && $scope.quotation.containerType!='BREAKBULK' && $scope.quotation.containerType!='LUMPSUM' && handson.nilvalues == "NIL") {
                        dohvalid = true;
                        msg = " NIL value not allow for OF charge";
                    }

                })
                
                }
        });
        if (dohvalid || uqrvalid || bbovalid || mtmortingfee || phcvalid || mesvalid || sudvalid) {
            logger.logError(msg)
            $('#quotationsave').attr('disabled', false);
        } else {

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            if ($scope.companydetails.text != 'C0001') {
                $http.post('app/Quotation/checkDuplicatQuot', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {

                        

                        $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                            if (data.success == true) {$http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {

                                if (data.success == true) {

                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/Quotation/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Data Saved Successfully");
                                    $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                } else {
                                    logger.logError(data.message);
                                }

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });} else {
                                ngDialog.openConfirm({
                                    template :

                                    ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                                    '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                                    plain : true,
                                    scope : $scope
                                }).then(function(value) {$http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {

                                    if (data.success == true) {

                                        if ($scope.files.length > 0) {

                                            angular.forEach($scope.files, function(files, index) {
                                                var frmData = new FormData();
                                                frmData.append("file", files);
                                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                                $.ajax({
                                                    type : "POST",
                                                    url : "app/Quotation/saveuploadfile",
                                                    data : frmData,
                                                    contentType : false,
                                                    processData : false,
                                                    success : function(result) {
                                                    }
                                                });
                                            });

                                        }
                                        logger.logSuccess("Data Saved Successfully");
                                        $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                                    } else {
                                        logger.logError(data.message);
                                    }

                                }).error(function(data) {
                                    logger.logError("Error Please Try Again");
                                });});
                            }
                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });
                       
                    
                        
                    } else {
                        logger.logError(data.message);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                


                

                $http.post('app/customerRateRequest/checkPayerQuot', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {$http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {

                        if (data.success == true) {

                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/Quotation/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                        }
                                    });
                                });

                            }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });} else {
                        ngDialog.openConfirm({
                            template :

                            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' + data.message + ' Do you want to create the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

                            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
                            plain : true,
                            scope : $scope
                        }).then(function(value) {$http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {

                            if (data.success == true) {

                                if ($scope.files.length > 0) {

                                    angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                        $.ajax({
                                            type : "POST",
                                            url : "app/Quotation/saveuploadfile",
                                            data : frmData,
                                            contentType : false,
                                            processData : false,
                                            success : function(result) {
                                            }
                                        });
                                    });

                                }
                                logger.logSuccess("Data Saved Successfully");
                                $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                            } else {
                                logger.logError(data.message);
                            }

                        }).error(function(data) {
                            logger.logError("Error Please Try Again");
                        });});
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
               
            
                
            
               /* $http.post('app/Quotation/saveQuotation', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                $.ajax({
                                    type : "POST",
                                    url : "app/Quotation/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                    }
                                });
                            });

                        }

                        logger.logSuccess("Data Saved Successfully");
                        $location.path('/quotation/view/' + data.lQuotationBean[0].quotationNo);
                    } else {
                        logger.logError(data.message);
                    }

                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });*/
            }
        }

    }

    function handpervQuot(index, payerPorts) {
        $http.post('app/Quotation/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

            var $container = $("#handsonPrev" + index);
            var type = "";
            if (payerPortsdata.ldata.length > 0) {
                type = payerPortsdata.ldata[0].QUOT
            }
            $container.handsontable({
                data : payerPortsdata.ldata,
                colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
                columns : [ {

                    "data" : "Type",
                    readOnly : true

                }, {
                    "data" : "M20",
                    readOnly : true

                }, {
                    "data" : "M40",
                    readOnly : true

                }, {
                    "data" : "M45",
                    readOnly : true

                }, {
                    "data" : "D20",
                    readOnly : true

                }, {
                    "data" : "D40",
                    readOnly : true

                }, {
                    "data" : "D45",
                    readOnly : true

                } ],
                cells : function(r, c, prop) {
                    var cellProperties = {};
                    cellProperties.readOnly = true;
                    return cellProperties;
                }
            });

        }).error(function(data) {

        });
    }
    function hideActivePapers(index, handsontable, data, container, approved) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 200, 50, 50, 50, 50, 50, 50, 100 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : [ "NIL" ],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : false,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type' && changes.length == 1) {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

                    }

                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if (approved != '' && approved != null && approved != undefined && approved != 'null') {
                    cellProperties.readOnly = true;
                    cellProperties.contextMenu = false; 
                }
                return cellProperties;
            }

        });

    }
    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

app.controller('quotationtableCtrl', function($scope, $http, $filter, logger) {
    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].service', function(newValue, oldValue) {
        $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = [];
        if (newValue != '' && newValue != undefined) {
            
            $http.post('app/Quotation/getServicePort', newValue).success(function(data) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = data;
                if ($scope.edit) {
                    var obj = $filter('filter')($scope.quotation.charges[0].chargesDetails[$scope.$index].portList, {
                        id : $scope.quotation.charges[0].chargesDetails[$scope.$index].pol
                    }, true);
                    if (obj == undefined || obj.length <= 0) {
                        $scope.quotation.charges[0].chargesDetails[$scope.$index].portList.push({
                            "id" : $scope.quotation.charges[0].chargesDetails[$scope.$index].pol,
                            "text" : $scope.quotation.charges[0].chargesDetails[$scope.$index].pol
                        })
                    }

                    var obj1 = $filter('filter')($scope.quotation.charges[0].chargesDetails[$scope.$index].portList, {
                        id : $scope.quotation.charges[0].chargesDetails[$scope.$index].pod
                    }, true);
                    if (obj1 == undefined || obj1.length <= 0) {
                        $scope.quotation.charges[0].chargesDetails[$scope.$index].portList.push({
                            "id" : $scope.quotation.charges[0].chargesDetails[$scope.$index].pod,
                            "text" : $scope.quotation.charges[0].chargesDetails[$scope.$index].pod
                        })
                    }
                }
            }).error(function(data) {

            });

        } else {
            $http.get('app/Quotation/getPort').success(function(datas) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].portList = datas.lQuotationBean;
            }).error(function(data) {

            });
        }

    });

    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (!$scope.edit) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
                $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : newValue,
                    pod : ''
                }
            } else {
                $scope.payerPorts = {
                    mloCode : $scope.quotation.mloCode,
                    pol : newValue,
                    pod : ''
                }
            }
            var pod = $scope.quotation.charges[0].chargesDetails[$scope.$index].pod;
            if (pod != null && pod != '' && pod != undefined && pod != '') {
                if (pod == newValue) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pol = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }

                if (!$scope.edit) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : newValue,
                        pod : pod
                    }
                } else {
                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : newValue,
                        pod : pod
                    }
                }

                $http.post('app/Quotation/getPerviousQuotation', $scope.payerPorts).success(function(payerPortsdata) {
                    var $container = $("#handsonPrev" + $scope.$index);
                    var type = "";
                    if (payerPortsdata.ldata.length > 0) {
                        type = payerPortsdata.ldata[0].QUOT
                    }
                    $container.handsontable({
                        data : payerPortsdata.ldata,
                        colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],

                        columns : [ {

                            "data" : "Type",
                            readOnly : true

                        }, {
                            "data" : "M20",
                            readOnly : true
                        }, {
                            "data" : "M40",
                            readOnly : true
                        }, {
                            "data" : "M45",
                            readOnly : true
                        }, {
                            "data" : "D20",
                            readOnly : true
                        }, {
                            "data" : "D40",
                            readOnly : true
                        }, {
                            "data" : "D45",
                            readOnly : true
                        } ],
                        cells : function(r, c, prop) {
                            var cellProperties = {};
                            cellProperties.readOnly = true;
                            return cellProperties;
                        }
                    });

                }).error(function(data) {

                });

            }

            /*
             * $http.post('app/Quotation/getPayerFromPort',
             * $scope.payerPorts).success(function(payerPortsdata) {
             * 
             * $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList =
             * payerPortsdata.lQuotationBean;
             * 
             * }).error(function(data) {
             * 
             * });
             */

        } else {

        }

    });
    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].payer', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            /*
             * var obj =
             * $filter('filter')($scope.quotation.charges[0].chargesDetails[$scope.$index].payerList, {
             * id : newValue });
             */
            var obj = $filter('filter')($scope.quotation.payerList, {
                id : newValue
            });
            if (obj.length > 0) {
                $scope.quotation.charges[0].chargesDetails[$scope.$index].payment = obj[0].payment;
            }

        } else {

        }

    });

    $scope.$watch('quotation.charges[0].chargesDetails[trIndex].pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pol = $scope.quotation.charges[0].chargesDetails[$scope.$index].pol;
            if (pol != null && pol != '' && pol != undefined && pol != '') {
                if (pol == newValue) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].pod = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }

                if (!$scope.edit) {
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList = [];
                    $scope.quotation.charges[0].chargesDetails[$scope.$index].payer = '';
                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : pol,
                        pod : newValue
                    }
                } else {

                    $scope.payerPorts = {
                        mloCode : $scope.quotation.mloCode,
                        pol : pol,
                        pod : newValue
                    }

                }

                /*
                 * $http.post('app/Quotation/getPayerFromPort',
                 * $scope.payerPorts).success(function(payerPortsdata) {
                 * 
                 * $scope.quotation.charges[0].chargesDetails[$scope.$index].payerList =
                 * payerPortsdata.lQuotationBean;
                 * 
                 * }).error(function(data) {
                 * 
                 * });
                 */
                $http.post('app/Quotation/getPerviousQuotation', $scope.payerPorts).success(function(payerPortsdata) {

                    var $container = $("#handsonPrev" + $scope.$index);
                    var type = "";
                    if (payerPortsdata.ldata.length > 0) {
                        type = payerPortsdata.ldata[0].QUOT
                    }

                    $container.handsontable({
                        data : payerPortsdata.ldata,
                        colHeaders : [ type + " CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],

                        columns : [ {

                            "data" : "Type",
                            readOnly : true

                        }, {
                            "data" : "M20",
                            readOnly : true
                        }, {
                            "data" : "M40",
                            readOnly : true
                        }, {
                            "data" : "M45",
                            readOnly : true
                        }, {
                            "data" : "D20",
                            readOnly : true
                        }, {
                            "data" : "D40",
                            readOnly : true
                        }, {
                            "data" : "D45",
                            readOnly : true
                        } ],
                        cells : function(r, c, prop) {
                            var cellProperties = {};
                            cellProperties.readOnly = true;
                            return cellProperties;
                        }
                    });

                }).error(function(data) {

                });
            }

        } else {

        }

    });

});
app.controller('QuotationListCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal,$controller,$stateParams,$state, $location, $filter, utilsService, $timeout, $window, $localStorage, QuotationService) {

	
    $scope.custCategoryList = [];
    $scope.quotation = [];
    $scope.dataLoopCount = 0;
    $scope.check = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.mlomaster = [];
    $scope.portiso = [];
    $scope.quotation = {
        quotationNo : '',
        rateRequestNo: '',
        mloshtname : '',
        validFrom : '',
        pod : '',
        pol : '',
        mlo : '',
        validTo : '',
        payerList : [],
        payerCode : '',
        holdRls:'',
        qpp_id:'',
        isactive : true,
        poliso : '',
        podiso : '',
        sectorcompany:'',
        verify:'',
        validCreated :'',
        termsofshipment:'',
        mloCategory:'',
        validFromMonth: '',
		validToMonth: '',
		fromYear:'',
		toYear:'',
        custCategory:'',
        quotationType:'',
        projVolume:'',
        voyage:'',
        vessel:'',
        teus:''
    };
    $scope.voyageList = [];
    $scope.pol='';
    $scope.pod='';
    $scope.poliso='';
    $scope.podiso='';
    $scope.mloshtname='';
    $scope.sector='';
    $scope.generateSel=function(id){
        $("#"+id).multiselect({
            maxHeight: 200,   
            includeSelectAllOption: true,
            disableIfEmpty: true,
            enableCaseInsensitiveFiltering: true,
            onDropdownHide: function (event) {
                
            }
          });
    }
    
	$scope.monthList = [{ "id": "1", "text": "JANUARY" }, { "id": "2", "text": "FEBRUARY" }, { "id": "3", "text": "MARCH" },
	{ "id": "4", "text": "APRIL" }, { "id": "5", "text": "MAY" }, { "id": "6", "text": "JUNE" },
	{ "id": "7", "text": "JULY" }, { "id": "8", "text": "AUGUST" }, { "id": "9", "text": "SEPTEMBER" },
	{ "id": "10", "text": "OCTOBER" }, { "id": "11", "text": "NOVEMBER" }, { "id": "12", "text": "DECEMBER" }];
	
	$scope.getLastFiveyears = function() {
		debugger;
		var fiveYearList = [];
		var nxtYear = 0;
		for (var i = 0; i <= 6; i++) {
			debugger;
			var fiveYrObj = {};

			fiveYrObj.id = "" + (new Date().getFullYear() - nxtYear);
			fiveYrObj.text = "" + (new Date().getFullYear() - nxtYear);
			nxtYear++;

			fiveYearList.push(fiveYrObj);
		}
		$scope.yearList = fiveYearList;
	}
	$scope.getLastFiveyears();
	
    $scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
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
    $scope.downloadFile = function() {
        $("#tbPdfExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbPdfExport').simulateClick('click');
    }

    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
    }
    $scope.downloadbulkFileNew = function() {
        $("#tbbulkExportNewCRR").bind('click', function() {
            // alert('clicked');

        });
        $('#tbbulkExportNewCRR').simulateClick('click');
    }

    $scope.openFileModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationfileupload',
                scope : $scope
            });
        }

    }
    $scope.voyageList = [];
    $scope.$watch('quotation.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                // $scope.voyageList=[];
                $scope.voyageList = datas;
                // $scope.quotation.voyage='';
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }

    });
    
    $scope.rateRequestList = [];

 $http.get('app/Quotation/getRateRequests').success(function(datas) {
     $scope.rateRequestList = datas;
 }).error(function(data) {
     logger.logError("Failed to fetch Rate Requests");
 });
 
    
    $scope.vesselList = [];
    $http.get('app/TransQuot/getVessel').success(function(datas) {
        $scope.vesselList = datas;
    }).error(function(data) {

    });

    $scope.quotationTypeList = [];
    $scope.getQuotationType = function() {
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONEOFF";
        data["text"] = "OneOff";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
       
    }
    
    $scope.getQuotationType();

    $scope.openBulkFileModal = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationbulkfileupload',
                scope : $scope
            });
        }

    }
    $scope.openBulkFileModalNew = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationbulkfileuploadNew',
                scope : $scope
            });
        }

    }
    $scope.openBulkAttachement=function(quotation){
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if(obj!=undefined && obj!=null && obj.length!=0){
            $scope.bulkquotation=obj;
            $scope.quotationfileattach=quotation;
            var isOpenModal = true;

            if (isOpenModal) {
                ngDialog.close();
                ngDialog.open({
                    template : 'bulkquotationFileattched',
                    scope : $scope
                });
            }
        }else{
            logger.logError("Please select quotation to attachfiles");
        }
       

    
    }
    
    $scope.selectAll = false;

    $scope.multiSelect = function(displayedCollection) {
        angular.forEach(displayedCollection, function(item) {
            item.select = $scope.selectAll;
        });
    };

    $scope.updateSelectAll = function(displayedCollection) {
        var allSelected = true;

        angular.forEach(displayedCollection, function(item) {
            if (!item.select) {
                allSelected = false;
            }
        });

        $scope.selectAll = allSelected;
    };


    
    $rootScope.uploadbulkAttachedFileUpload = function() {
        ngDialog.close();        
        for(var i=0;i<$scope.bulkquotation.length;i++){       
        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);
        frmData.append("quotation", $scope.bulkquotation[i].quotationNo);
        if($scope.bulkquotation[i].quotationNo==$scope.bulkquotation[$scope.bulkquotation.length-1].quotationNo){
            $.ajax({
                type : "POST",
                url : "app/Quotation/saveuploadfile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                                  
                    logger.logSuccess("File attached successfully");
                    
                }
            });
        }else{
            $.ajax({
                type : "POST",
                url : "app/Quotation/saveuploadfile",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                  
                }
            });
        }
      
        
        }
    }
    $scope.editfileUpload=function(quotation){
        $scope.quotationfileattach=quotation;
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'quotationFileattched',
                scope : $scope
            });
        }

    
    }
    
    $scope.mailData = {
    	    quotationNo: "",
    	    emailList: ""
    	};

    	/* Open Popup */
    	$scope.openMailPopup = function(quotationNo) {

    	    $scope.mailData.quotationNo = quotationNo;
    	    $scope.mailData.emailList = "";

    	    // Open Bootstrap Modal
    	    $("#mailModal").modal("show");
    	};
    	$scope.confirmSendMail = function() {

    	    if (!$scope.mailData.emailList || $scope.mailData.emailList.trim() == "") {
    	        logger.logError("Please enter at least one email ID");
    	        return;
    	    }

    	    // Prepare Request Object
    	    var requestData = {
    	        quotationNo: $scope.mailData.quotationNo,
    	        emails: $scope.mailData.emailList
    	    };

    	    $http.post("app/Quotation/sendMail", requestData)
    	        .success(function(datas) {

    	            if (datas.success == true) {
    	                logger.logSuccess("Mail sent Successfully");

    	                // Close Modal
    	                $("#mailModal").modal("hide");

    	            } else {
    	                logger.logError("Unable to send mail");
    	            }
    	        })
    	        .error(function() {
    	            logger.logError("Unable to send mail");
    	        });
    	};

    
    $scope.sendMail = function(QuotationNo) {

        if (QuotationNo.indexOf('QT') == -1) {
            $http.post('app/Quotation/sendMail', QuotationNo).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Mail sent Successfully");
                } else {
                    logger.logError("Unable to sent mail");
                }
            }).error(function(data) {
                logger.logError("Unable to sent mail");
            });
        } else {

            $http.post('app/TransQuotSel/sendMail', QuotationNo).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess("Mail sent Successfully");
                } else {
                    logger.logError("Unable to sent mail");
                }
            }).error(function(data) {
                logger.logError("Unable to sent mail");
            });

        }

    }

    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadQuotaionFileUpload = function() {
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
                    url : "app/Quotation/uploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();

                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }

    $rootScope.uploadbulkQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadAttachQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $rootScope.uploadAttachedFileUpload = function() {
        ngDialog.close();        

        var frmData = new FormData();
        frmData.append("file", $scope.excelfile);
        frmData.append("quotation", $scope.quotationfileattach);
        $.ajax({
            type : "POST",
            url : "app/Quotation/saveuploadfile",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                logger.logSuccess("File attached successfully");
            }
        });
    
    }
    
    $rootScope.uploadBulkQuotaionFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {

                        });
                        $('#tbResultExport').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }

    $rootScope.uploadBulkQuotaionFileUploadNew = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i].toUpperCase() == "XLS" || fName[i].toUpperCase() == "XLSX") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/Quotation/bulkuploadfileNewCRR",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExportNew").bind('click', function() {

                        });
                        $('#tbResultExportNew').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validCreatedDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
      $scope.generateSel('pol_id');
    $scope.generateSel('pod_id');
    $scope.generateSel('poliso_id');
    $scope.generateSel('podiso_id');
    $scope.generateSel('sector_id');
    $scope.generateSel('mloshortname_id');
    /*
     * $('#validFrom').datetimepicker({ format : 'DD/MM/YYYY', pickTime : false,
     * minDate: "01/01/2015" }); $('#validTo').datetimepicker({ format :
     * 'DD/MM/YYYY', pickTime : false, minDate: "01/01/2015" });
     */

    $('#quotationNo').selectivity({
        ajax : {
            url : 'app/Quotation/getQuotation',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        quotation : term,
                        page : 1 + Math.floor(offset / 30)
                    };
                } else {

                }

            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lQuotationBean,
                    more : (offset + data.lQuotationBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
            }
        }
    });

    $('#quotationNo').on('selectivity-selected', function(obj) {
        $scope.quotation.quotationNo = obj.id;
    });
    $('#quotationNo').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.quotation.quotationNo = '';
        }
    });

    $scope.getQuotaion = function(value) {

        $http.post('app/Quotation/selectQuoation', value).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
	$scope.holdbutton = function(quotation,qpp_id, index) {
		
		 if (Array.isArray($scope.quotation.poliso)) {
		        $scope.quotation.poliso = ""; 
		    }
		    if (Array.isArray($scope.quotation.podiso)) {
		        $scope.quotation.podiso = "";
		    }
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls='H';
		$scope.index = index;
		
		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
						scope: $scope,
						template: 'popupctrl',
						controller: $controller('popupctrcheckctrl', {
							$stateParams: $stateParams,
							$scope: $scope,
							$timeout: $timeout,
							$rootScope: $rootScope,
							$http: $http,
							$location: $location,
							logger: logger,
							utilsService: utilsService,
							$state: $state,
							$window: $window
						}),
						showClose: false,
						closeByDocument: $scope.rowCollection[index].holdrelease= false,
						closeByEscape: false,
						preCloseCallback: $scope.rowCollection[index].holdrelease= false
					});
		}

	}
	
	$scope.relsbutton = function(quotation,qpp_id, index) {
		
		 if (Array.isArray($scope.quotation.poliso)) {
		        $scope.quotation.poliso = ""; 
		    }
		    if (Array.isArray($scope.quotation.podiso)) {
		        $scope.quotation.podiso = "";
		    }
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls='R';
		$scope.index = index;
		
		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
						scope: $scope,
						template: 'releasectrl',
						controller: $controller('popupctrcheckctrl', {
							$stateParams: $stateParams,
							$scope: $scope,
							$timeout: $timeout,
							$rootScope: $rootScope,
							$http: $http,
							$location: $location,
							logger: logger,
							utilsService: utilsService,
							$state: $state,
							$window: $window
						}),
						showClose: false,
						closeByDocument: $scope.rowCollection[index].holdrelease= true,
						closeByEscape: false,
						preCloseCallback: $scope.rowCollection[index].holdrelease= true
					});
		}

	}
    
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/Quotation/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lQuotationBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);

        }
    };

    $scope.getDropdownvalue = function() {

        $scope.mloList = [];
        $scope.payerList = [];
        $scope.port = [];
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {
        });
        
        $scope.custCategoryList=[{id:'CAT_A',text:'CAT A'},{id:'CAT_B_NVOCC',text:'CAT B NVOCC'},{id:'CAT_B_MLO',text:'CAT B MLO'},{id:'CAT_C_SPL',text:'CAT C SPL'},
            {id:'CAT_C',text:'CAT C'}];

  

        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
            $scope.cleardata('mloshortname_id');
            $http.get('app/TransQuotSel/getPort').success(function(datas) {
                $scope.port = datas;
                $scope.cleardata('pol_id');
                $scope.cleardata('pod_id');
                $scope.cleardata('poliso_id');
                $scope.cleardata('podiso_id');
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $scope.cleardata('sector_id');
       
           
            var obj = QuotationService.getObject();

            if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                    || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '') || (angular.isDefined(obj.pod) && obj.pod != '')
                    || (angular.isDefined(obj.poliso) && obj.poliso != '') || (angular.isDefined(obj.podiso) && obj.podiso != '') 
                    || (angular.isDefined(obj.validTo) && obj.validTo != '') || (angular.isDefined(obj.payerCode) && obj.payerCode != '')) {
                $timeout(function() {
                    $scope.setData(obj);
                }, 2, false);
                }
           
        }).error(function(data) {

        });
     
       
        }).error(function(data) {

        });
    
          
        }).error(function(data) {

        });
    }
    $scope.clearData = function(obj, name) {
        $scope.quotation[name] = '';
        $('#' + obj).find('input').focus();

    }

    $scope.resetData = function() {
        $scope.quotation = {
            quotationNo : '',
            rateRequestNo: '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verify:'',
            validCreated : '',
            termsofshipment:'',
            sector:'',
			validFromMonth: '',
			validToMonth: '',
			fromYear:'',
		    toYear:'',
            custCategory:'',
            quotationType:'',
            projVolume:'',
            voyage:'',
            vessel:'',
            teus:''
        };
        $scope.cleardata('pol_id');
        $scope.cleardata('pod_id');
        $scope.cleardata('poliso_id');
        $scope.cleardata('podiso_id');
        $scope.cleardata('sector_id');
        $scope.cleardata('mloshortname_id');
        $scope.pol='';
        $scope.pod='';
        $scope.mloshtname='';
        $scope.sector='';
        $scope.getTranslationList();
        QuotationService.setObject($scope.quotation);
    }
    
    $scope.companyList=[];
    $scope.verifyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
        
          data = {};
        data["id"] = "Y";
        data["text"] = "YES";
        $scope.verifyList.push(data);
        data = {};
        data["id"] = "N";
        data["text"] = "NO";
        $scope.verifyList.push(data);

    }
    $scope.getCompanyData();
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/CY";
        data["text"] = "TK/CY";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);

        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);

    }
    $scope.getTermsOfShipment();
    $scope.checkundefined=function(value){
        var invalid=false;
        if(value==undefined || value=='undefined' || value==null || value=='null' || value=='' ){
            invalid=true;
        }
        return invalid;
        
    }
  $scope.excelexport=function(quotation){
        
     
        

        console.log(quotation);
        $scope.searchObject = {
            quotationNo : '',
            rateRequestNo: '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verifyflag:'',
            termsofshipment:'',
            validCreated:'',
            sector:'',
			validFromMonth: '',
			validToMonth: '',
			fromYear:'',
		    toYear:'',
            custCategory:'',
            quotationType:'',
            projVolume:'',
            voyage:'',
            vessel:'',
            teus:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.custCategory != '' && quotation.custCategory != null)
            $scope.searchObject.custCategory = quotation.custCategory;

       

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
            $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
            $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        	$scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
        	$scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
            $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
            $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

	  // Month-based filter (overrides full date filters)
	  if (quotation.validFromMonth && quotation.validFromMonth !== '') {
		  $scope.searchObject.validFromMonth = quotation.validFromMonth;
		  $scope.searchObject.validFrom = ''; // override date filter
	  }

	  if (quotation.validToMonth && quotation.validToMonth !== '') {
		  $scope.searchObject.validToMonth = quotation.validToMonth;
		  $scope.searchObject.validTo = ''; // override date filter
	  }

	  // Else use date-based filters if month not set
	  if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
		  quotation.validFrom && quotation.validFrom !== '') {
		  quotation.validFrom = $('#validFrom').val();
		  $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
	  }

	  if ((!quotation.validToMonth || quotation.validToMonth === '') &&
		  quotation.validTo && quotation.validTo !== '') {
		  quotation.validTo = $('#validTo').val();
		  $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
	  }
	  
	  if (quotation.fromYear && quotation.fromYear !== '') {
		  $scope.searchObject.fromYear = quotation.fromYear;
	  }
	  
	  if (quotation.toYear && quotation.toYear !== '') {
		  $scope.searchObject.toYear = quotation.toYear;
	  }

        /*if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso*/
            
            
            
            
            if (quotation.verify != '' && quotation.verify != null)
                $scope.searchObject.verifyflag = quotation.verify

            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany;
            
            if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                    $scope.searchObject.termsofshipment = quotation.termsofshipment;
                    
                    if (quotation.validCreated != '' && quotation.validCreated != null)
                        $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                    
                   
                
                
                var d = new Date();
                var n = d.getMinutes();
                var s = d.getSeconds();
                var mon=Number(d.getMonth())+1;
                var day=d.getDate();
                var yr=d.getFullYear();
                var ms=d.getMilliseconds();
                
               
                
          $scope.filename="Quotation"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
                
          $scope.searchObject.filename="Quotation"+day+""+mon+""+yr+""+n+""+s+""+ms;
        $scope.searchObject.isactive = $scope.quotation.isactive;
        QuotationService.setObject($scope.searchObject);
        
        $http.post('app/Quotation/excelexport', $scope.searchObject).success(function(data) {
            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
                    var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                
                   $('#exportXl').append(file);
                   $("#tbExcelExport").bind('click', function() {
                   });
                   $('#tbExcelExport').simulateClick('click');
           
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    
        
    }
  
  
  
  $scope.excelexportTHC=function(quotation){
      
      
      

      console.log(quotation);
      $scope.searchObject = {
          quotationNo : '',
          rateRequestNo: '',
          mloshtname : '',
          validFrom : '',
          pod : '',
          pol : '',
          mlo : '',
          validTo : '',
          payerCode : '',
          isactive : true,
          poliso : '',
          podiso : '',
          sectorcompany:'',
          verifyflag:'',
          termsofshipment:'',
          validCreated:'',
          sector:'',
          validFromMonth: '',
		  validToMonth: '',
          custCategory:'',
          quotationType:'',
          projVolume:'',
          voyage:'',
          vessel:'',
          teus:''
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
          $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
	  // Month-based filter (overrides full date filters)
	  if (quotation.validFromMonth && quotation.validFromMonth !== '') {
		  $scope.searchObject.validFromMonth = quotation.validFromMonth;
		  $scope.searchObject.validFrom = ''; // override date filter
	  }

	  if (quotation.validToMonth && quotation.validToMonth !== '') {
		  $scope.searchObject.validToMonth = quotation.validToMonth;
		  $scope.searchObject.validTo = ''; // override date filter
	  }

	  // Else use date-based filters if month not set
	  if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
		  quotation.validFrom && quotation.validFrom !== '') {
		  quotation.validFrom = $('#validFrom').val();
		  $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
	  }

	  if ((!quotation.validToMonth || quotation.validToMonth === '') &&
		  quotation.validTo && quotation.validTo !== '') {
		  quotation.validTo = $('#validTo').val();
		  $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
	  }

	  if (quotation.fromYear && quotation.fromYear !== '') {
		  $scope.searchObject.fromYear = quotation.fromYear;
	  }

	  if (quotation.toYear && quotation.toYear !== '') {
		  $scope.searchObject.toYear = quotation.toYear;
	  }

      /*if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso*/
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var hr = d.getHours();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
             
              
        $scope.filename="Quotation_THC_"+day+"_"+mon+"_"+yr+"_"+hr+"_"+n+"_"+s+"_"+ms+".xlsx";
              
        $scope.searchObject.filename="Quotation_THC_"+day+"_"+mon+"_"+yr+"_"+hr+"_"+n+"_"+s+"_"+ms;
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/Quotation/excelexportTHC', $scope.searchObject).success(function(data) {
          $('#exportXl').remove();
          $('.excel').append('<div id="exportXl"></div>');
                  var file='<a id="tbExcelExport" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
              
                 $('#exportXl').append(file);
                 $("#tbExcelExport").bind('click', function() {
                 });
                 $('#tbExcelExport').simulateClick('click');
         
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
  
      
  }

  
  //excel export format to Upload in CRR
  
  $scope.excelexportCRR=function(quotation){

      console.log(quotation);
      $scope.searchObject = {
          quotationNo : '',
          rateRequestNo: '',
          mloshtname : '',
          validFrom : '',
          pod : '',
          pol : '',
          mlo : '',
          validTo : '',
          payerCode : '',
          isactive : true,
          poliso : '',
          podiso : '',
          sectorcompany:'',
          verifyflag:'',
          termsofshipment:'',
          validCreated:'',
          sector:'',
          validFromMonth: '',
		  validToMonth: '',
          custCategory:'',
          quotationType:'',
          projVolume:'',
          voyage:'',
          vessel:'',
          teus:''
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
          $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
	  // Month-based filter (overrides full date filters)
	  if (quotation.validFromMonth && quotation.validFromMonth !== '') {
		  $scope.searchObject.validFromMonth = quotation.validFromMonth;
		  $scope.searchObject.validFrom = ''; // override date filter
	  }

	  if (quotation.validToMonth && quotation.validToMonth !== '') {
		  $scope.searchObject.validToMonth = quotation.validToMonth;
		  $scope.searchObject.validTo = ''; // override date filter
	  }

	  // Else use date-based filters if month not set
	  if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
		  quotation.validFrom && quotation.validFrom !== '') {
		  quotation.validFrom = $('#validFrom').val();
		  $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
	  }

	  if ((!quotation.validToMonth || quotation.validToMonth === '') &&
		  quotation.validTo && quotation.validTo !== '') {
		  quotation.validTo = $('#validTo').val();
		  $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
	  }
	  
	  if (quotation.fromYear && quotation.fromYear !== '') {
		  $scope.searchObject.fromYear = quotation.fromYear;
	  }

	  if (quotation.toYear && quotation.toYear !== '') {
		  $scope.searchObject.toYear = quotation.toYear;
	  }

      /*if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso*/
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
             
              
        $scope.filename="QuotationForCRRupload"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
              
        $scope.searchObject.filename="QuotationForCRRupload"+day+""+mon+""+yr+""+n+""+s+""+ms;
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/Quotation/excelexportCRR', $scope.searchObject).success(function(data) {
          $('#exportXl1').remove();
          $('.excel').append('<div id="exportXl1"></div>');
                  var file='<a id="tbExcelExport1" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
              
                 $('#exportXl1').append(file);
                 $("#tbExcelExport1").bind('click', function() {
                 });
                 $('#tbExcelExport1').simulateClick('click');
         
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
  
      
  }
  
  $scope.saveExcel = function(objHdr,row,exportt) {
      
      $scope.searchObject = {
              quotationNo : '',
              rateRequestNo: '',
              mloshtname : '',
              validFrom : '',
              pod : '',
              pol : '',
              mlo : '',
              validTo : '',
              payerCode : '',
              isactive : true,
              poliso : '',
              podiso : '',
              sectorcompany:'',
              verifyflag:'',
              termsofshipment:'',
              validCreated:'',
              sector:'',
              custCategory:'',
              select : '',
              quotationType:'',
              itsexport : false
      };
      
      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;
      
      if (quotation.quotationType != '' && quotation.quotationType != null)
          $scope.searchObject.quotationType = quotation.quotationType;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
          $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      

	  // Month-based filter (overrides full date filters)
	  if (quotation.validFromMonth && quotation.validFromMonth !== '') {
		  $scope.searchObject.validFromMonth = quotation.validFromMonth;
		  $scope.searchObject.validFrom = ''; // override date filter
	  }

	  if (quotation.validToMonth && quotation.validToMonth !== '') {
		  $scope.searchObject.validToMonth = quotation.validToMonth;
		  $scope.searchObject.validTo = ''; // override date filter
	  }

	  // Else use date-based filters if month not set
	  if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
		  quotation.validFrom && quotation.validFrom !== '') {
		  quotation.validFrom = $('#validFrom').val();
		  $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
	  }

	  if ((!quotation.validToMonth || quotation.validToMonth === '') &&
		  quotation.validTo && quotation.validTo !== '') {
		  quotation.validTo = $('#validTo').val();
		  $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
	  }
	  
	  if (quotation.fromYear && quotation.fromYear !== '') {
		  $scope.searchObject.fromYear = quotation.fromYear;
	  }

	  if (quotation.toYear && quotation.toYear !== '') {
		  $scope.searchObject.toYear = quotation.toYear;
	  }
	  
      /*if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso*/
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
      
      var quotationBean = $filter('filter')($scope.rowCollection, { select:  true });
      
      $scope.searchObject.quotation = quotationBean;
      $scope.rows = row;
      var i;
      var j = 0;
      var jsonString = [];
      var len = $scope.rows.length;
      
      for (i = 0; i < len; i++) {
          if ($scope.rows[i].select) {
              var quotNo = $scope.rows[i].quotationNo;
              
              
              jsonString.push({
                  "quotationNo" : quotNo
                  
              });
              
              j = j + 1;
              
            }
      }
      var quot = "";
      for ( var q = 0;jsonString.length>q;q++){
          if(quot == ""){
              quot = jsonString[q].quotationNo;
          }else{
              quot += ","+jsonString[q].quotationNo;
          }
      }
      quotation.quotationNo = quot;
      $scope.searchObject.quotationNo = quotation.quotationNo;
      
      if (j <= len && j != 0) {
            
              
            $scope.searchObject.isactive = $scope.quotation.isactive;
            QuotationService.setObject($scope.searchObject);
            
            if(exportt === 'E')
            	{
            	$scope.searchObject.itsexport=true;
            	$scope.filename="Selected Quotations.xlsx";
                $scope.searchObject.filename="Selected Quotations.xlsx";
            	}
            else
            	{
            	$scope.searchObject.itsexport=false;
            	$scope.filename="ValidQuotations.xlsx";
                $scope.searchObject.filename="ValidQuotations.xlsx";
            	}
            
              $http.post('app/Quotation/saveExcel',  $scope.searchObject).success(function(data) {
               $('#exportXl1').remove();
                  $('.excel').append('<div id="exportXl1"></div>');
                          var file='<a id="tbExcelExport1" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                      
                         $('#exportXl1').append(file);
                         $("#tbExcelExport1").bind('click', function() {
                         });
                         $('#tbExcelExport1').simulateClick('click');
              
              }).error(function(data) {
                  logger.logError("Error Please Try Again");
              });
          
      }else{
          logger.logError("Error while selecting Quotations");
      }
      
  }
  
  $scope.excelexportAll=function(quotation){

      console.log(quotation);
      $scope.searchObject = {
          quotationNo : '',
          rateRequestNo: '',
          mloshtname : '',
          validFrom : '',
          pod : '',
          pol : '',
          mlo : '',
          validTo : '',
          payerCode : '',
          isactive : true,
          poliso : '',
          podiso : '',
          sectorcompany:'',
          verifyflag:'',
          termsofshipment:'',
          validCreated:'',
          sector:'',
          custCategory:'',
          quotationType:''
      };

      quotation.validFrom = $('#validFrom').val();
      quotation.validTo = $('#validTo').val();
      quotation.validCreated = $('#validCreated').val();
      if (quotation.payerCode != '' && quotation.payerCode != null)
          $scope.searchObject.payerCode = quotation.payerCode;
      
      if (quotation.custCategory != '' && quotation.custCategory != null)
          $scope.searchObject.custCategory = quotation.custCategory;

     

      if ($("#quotationNo .selectivity-single-select-input").val() == '') {
          $scope.searchObject.quotationNo = '';
      } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
          $scope.searchObject.quotationNo = quotation.quotationNo;
     
      
          $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
          $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
          $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
          $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
          $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
          $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");


      if (quotation.validTo != '' && quotation.validTo != null)
          $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

      if (quotation.validFrom != '' && quotation.validFrom != null)
          $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
      
	  // Month-based filter (overrides full date filters)
	  if (quotation.validFromMonth && quotation.validFromMonth !== '') {
		  $scope.searchObject.validFromMonth = quotation.validFromMonth;
		  $scope.searchObject.validFrom = ''; // override date filter
	  }

	  if (quotation.validToMonth && quotation.validToMonth !== '') {
		  $scope.searchObject.validToMonth = quotation.validToMonth;
		  $scope.searchObject.validTo = ''; // override date filter
	  }

	  // Else use date-based filters if month not set
	  if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
		  quotation.validFrom && quotation.validFrom !== '') {
		  quotation.validFrom = $('#validFrom').val();
		  $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
	  }

	  if ((!quotation.validToMonth || quotation.validToMonth === '') &&
		  quotation.validTo && quotation.validTo !== '') {
		  quotation.validTo = $('#validTo').val();
		  $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
	  }
	  
	  if (quotation.fromYear && quotation.fromYear !== '') {
		  $scope.searchObject.fromYear = quotation.fromYear;
	  }

	  if (quotation.toYear && quotation.toYear !== '') {
		  $scope.searchObject.toYear = quotation.toYear;
	  }

      /*if (quotation.poliso != '' && quotation.poliso != null)
          $scope.searchObject.poliso = quotation.poliso
      if (quotation.podiso != '' && quotation.podiso != null)
          $scope.searchObject.podiso = quotation.podiso*/
          
          
          
          if (quotation.verify != '' && quotation.verify != null)
              $scope.searchObject.verifyflag = quotation.verify

          if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
              $scope.searchObject.sectorcompany = quotation.sectorcompany;
          
          if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                  $scope.searchObject.termsofshipment = quotation.termsofshipment;
                  
                  if (quotation.validCreated != '' && quotation.validCreated != null)
                      $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
                  
                 
              
              
              var d = new Date();
              var n = d.getMinutes();
              var s = d.getSeconds();
              var mon=Number(d.getMonth())+1;
              var day=d.getDate();
              var yr=d.getFullYear();
              var ms=d.getMilliseconds();
              
             
              
        $scope.filename="QuoteAllCharges.xlsx";
              
        $scope.searchObject.filename="QuoteAllCharges.xlsx";
      $scope.searchObject.isactive = $scope.quotation.isactive;
      QuotationService.setObject($scope.searchObject);
      
      $http.post('app/Quotation/excelexportAll', $scope.searchObject).success(function(data) {
          $('#exportXl1').remove();
          $('.excel').append('<div id="exportXl1"></div>');
                  var file='<a id="tbExcelExport1" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
              
                 $('#exportXl1').append(file);
                 $("#tbExcelExport1").bind('click', function() {
                 });
                 $('#tbExcelExport1').simulateClick('click');
         
      }).error(function(data) {
          logger.logError("Error Please Try Again");
      });
  
      
  }
  
  $scope.$watch("quotation.quotationType", function (newVal, oldVal) {

	    if (newVal !== "ONEOFF") {
	        $scope.quotation.vessel = ''; // reset vessel
	        $scope.quotation.voyage = '';
	    }

	});
              

    $scope.search = function(quotation) {
        console.log(quotation);
        $scope.searchObject = {
            quotationNo : '',
            rateRequestNo: '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verifyflag:'',
            validCreated : '',
            termsofshipment:'',
            sector:'',
			validFromMonth: '',
			validToMonth: '',
            custCategory:'',
            quotationType:'', 
            projVolume:'',
            voyage:'',
            vessel:'',
            teus:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        $scope.rowCollection = [];
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.custCategory != '' && quotation.custCategory != null)
            $scope.searchObject.custCategory = quotation.custCategory;

        

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
        $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
        $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
        $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");

        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
        if (quotation.validCreated != '' && quotation.validCreated != null)
            $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
            
		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}
		
		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}

       /* if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso*/
            if (quotation.verify != '' && quotation.verify != null)
                $scope.searchObject.verifyflag = quotation.verify

            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany
          
                if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                    $scope.searchObject.termsofshipment = quotation.termsofshipment
                
                  
        $scope.searchObject.isactive = $scope.quotation.isactive;
            $scope.searchObject.quotationType = $scope.quotation.quotationType;
            $scope.searchObject.voyage = $scope.quotation.voyage;
            $scope.searchObject.vessel = $scope.quotation.vessel;
            $scope.searchObject.rateRequestNo = $scope.quotation.rateRequestNo;

        QuotationService.setObject($scope.searchObject);
        console.log($scope.searchObject);
        $scope.rowCollection = [];
        $http.post('app/Quotation/searchQuoation', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }
    
    
    $scope.validSearch = function(quotation) {
        console.log(quotation);
        $scope.searchObject = {
            quotationNo : '',
            rateRequestNo: '',
            mloshtname : '',
            validFrom : '',
            pod : '',
            pol : '',
            mlo : '',
            validTo : '',
            payerCode : '',
            isactive : true,
            poliso : '',
            podiso : '',
            sectorcompany:'',
            verifyflag:'',
            validCreated : '',
            termsofshipment:'',
            sector:'',
            validFromMonth: '',
			validToMonth: '',
            custCategory:''
        };

        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        quotation.validCreated = $('#validCreated').val();
        $scope.rowCollection = [];
        if (quotation.payerCode != '' && quotation.payerCode != null)
            $scope.searchObject.payerCode = quotation.payerCode;
        
        if (quotation.custCategory != '' && quotation.custCategory != null)
            $scope.searchObject.custCategory = quotation.custCategory;

        

        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.searchObject.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null)
            $scope.searchObject.quotationNo = quotation.quotationNo;
       
        
        $scope.searchObject.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.searchObject.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
        $scope.searchObject.poliso =$scope.checkundefined($scope.quotation.poliso)?'':$scope.quotation.poliso.join("','");
        $scope.searchObject.podiso =$scope.checkundefined($scope.quotation.podiso)?'':$scope.quotation.podiso.join("','");
        $scope.searchObject.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.searchObject.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");

        if (quotation.validTo != '' && quotation.validTo != null)
            $scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

        if (quotation.validFrom != '' && quotation.validFrom != null)
            $scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
        
        if (quotation.validCreated != '' && quotation.validCreated != null)
            $scope.searchObject.validCreated = $filter('date')(quotation.validCreated, 'dd/MM/yyyy');
            
		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}
		
		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}

        /*if (quotation.poliso != '' && quotation.poliso != null)
            $scope.searchObject.poliso = quotation.poliso
            
        if (quotation.podiso != '' && quotation.podiso != null)
            $scope.searchObject.podiso = quotation.podiso*/
            
            if (quotation.verify != '' && quotation.verify != null)
                $scope.searchObject.verifyflag = quotation.verify

            if (quotation.sectorcompany != '' && quotation.sectorcompany != null)
                $scope.searchObject.sectorcompany = quotation.sectorcompany
          
                if (quotation.termsofshipment != '' && quotation.termsofshipment != null)
                    $scope.searchObject.termsofshipment = quotation.termsofshipment
                
                  
        $scope.searchObject.isactive = $scope.quotation.isactive;
        QuotationService.setObject($scope.searchObject);
        console.log($scope.searchObject);
        $scope.rowCollection = [];
        $http.post('app/Quotation/validSearchQuoation', $scope.searchObject).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/Quotation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushTranslationListUtil(data);
            } else {

                $scope.showEmptyLabel = true;

                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        console.log($scope.quotation);
    };
    $http.post('app/dashboard/getUserObj').success(function(comdatas){
        $scope.companyCode=comdatas.companyCode;
        $scope.userID=comdatas.userId;
    }).error(function(datas){
        logger.logError("Error");
    });
    $scope.getDropdownvalue();

    $scope.deleteconfirm = function() {

        ngDialog.close();
        var myURL = '';

        if ($scope.quotationNo.indexOf('QT') == -1) {
            myURL = 'app/Quotation/deleteQuotation?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        } else {
            myURL = 'app/TransQuotSel/deleteQuotation?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        }
        $http({
            url : myURL,
            data : $scope.quotationNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data == true) {
                var tableData = $scope.rowCollection;
                $scope.result = [];

                angular.forEach($scope.rowCollection, function(row, idx) {
                    if (row.quotationNo == $scope.quotationNo && row.qpp_id == $scope.qppId) {
                        $scope.rowCollection.splice(idx, 1);// $scope.result.push(row);
                    }

                });
                // $scope.rowCollection = $scope.result;
                logger.logSuccess("Invalid Quotation Successfully");
            } else {
                logger.logError("Error in Delete Quotation!");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete Quotation!");
        });
    }
    /** ********Add,Edit and Delete******** */
    $scope.quotationNo = '';
    $scope.deleteRow = function(quotationNo, qpp_id, index) {
        $scope.quotationNo = quotationNo;
        $scope.qppId = qpp_id;
        ngDialog.open({
            template : 'quotationinvaild',
            scope : $scope
        });
    };
    $scope.verifiedRow =function(){
        logger.logError('Quotation already verified');
    }
    
    $scope.verifyRow = function(flag,quotationNo,objTranslationItem) {
        $scope.quotationNo = quotationNo;
        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the Quotation?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) { 
            $http.post('app/Quotation/verifyflag?quotationNo='+quotationNo+'&flag='+flag).success(function(data) {
                objTranslationItem.verifyflag=flag
          logger.logSuccess("flag Updated Successfully");

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        });
 
         
        
    };
    
    $scope.addMode = false;
    $scope.addData = function() {
         $location.path("/quotation/add");
    };
    $scope.view = function(quotationNo) {
         if (quotationNo.indexOf('QT') == -1) {
            $location.path("/quotation/view/" + quotationNo);
        } else {
            $location.path("/transhQuotList/view/" + quotationNo);
        }

    }

    $scope.editRowBtn = function(quotationNo) {
         if (quotationNo.indexOf('QT') == -1) {
            $location.path("/quotation/edit/" + quotationNo);
        } else {
            $location.path("/transhQuotList/edit/" + quotationNo);
        }

    }

    $scope.copyRow = function(quotationNo) {
         if (quotationNo.indexOf('QT') == -1) {
            $location.path("/quotation/copy/" + quotationNo);
        } else {
            $location.path("/transhQuotList/copy/" + quotationNo);
        }

    }
    
   // ------------ Added ------------
   $scope.copyAsCustRateRequest = function(quotationNo) {
	   if (quotationNo.indexOf('QT') == -1) {
		   $location.path("/customerRateRequest/copy/" + quotationNo);
	   } else {
		   $location.path("/tscustRateRequest/copy/" + quotationNo);
	   }
   } 
   // --------------------------------
    
    $scope.bulkModification = function(quotationNo) {
         $location.path("/quotation/bulkmodify");
    }
    $scope.setData = function(obj) {
        if (angular.isDefined(obj)) {
            $('#validFrom').val(obj.validFrom);
            $('#validTo').val(obj.validTo);
            $scope.quotation.validFrom = obj.validFrom;
            $scope.quotation.validTo = obj.validTo;
            $scope.quotation.mloshtname = obj.mloshtname;
            $scope.quotation.sector = obj.sector; 
            $scope.quotation.pol = obj.pol;
            $scope.quotation.pod = obj.pod;       
            $scope.quotation.poliso = obj.poliso;
            $scope.quotation.podiso = obj.podiso;  
            $scope.quotation.rateRequestNo = obj.rateRequestNo;
            $('#pol_id').multiselect('select',$scope.checkundefined(obj.pol)?'':obj.pol.split("','").map(function(e) {return 'string:' + e}));
            $('#pod_id').multiselect('select',$scope.checkundefined(obj.pod)?'':obj.pod.split("','").map(function(e) {return 'string:' + e}));
            $('#poliso_id').multiselect('select',$scope.checkundefined(obj.poliso)?'':obj.poliso.split("','").map(function(e) {return 'string:' + e}));
            $('#podiso_id').multiselect('select',$scope.checkundefined(obj.podiso)?'':obj.podiso.split("','").map(function(e) {return 'string:' + e}));
            $('#sector_id').multiselect('select',$scope.checkundefined(obj.sector)?'':obj.sector.split("','").map(function(e) {return 'string:' + e}));
            $('#mloshortname_id').multiselect('select',$scope.checkundefined(obj.mloshtname)?'':obj.mloshtname.split("','").map(function(e) {return 'string:' + e}));            
            $scope.pol = $scope.checkundefined(obj.pol)?[]:obj.pol.split("','");
            $scope.pod =$scope.checkundefined(obj.pod)?[]:obj.pod.split("','");            
            $scope.quotation.poliso = $scope.checkundefined(obj.poliso)?[]:obj.poliso.split("','");
            $scope.quotation.podiso =$scope.checkundefined(obj.podiso)?[]:obj.podiso.split("','");
            $scope.sector =$scope.checkundefined(obj.sector)?[]:obj.sector.split("','");
            $scope.mloshtname =$scope.checkundefined(obj.mloshtname)?[]:obj.mloshtname.split("','");
            $scope.quotation.payerCode = obj.payerCode;
            $scope.quotation.isactive = obj.isactive;
            $("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
            $scope.quotation.quotationNo = obj.quotationNo;
            $scope.quotation.isactive = obj.isactive;
            $scope.quotation.sectorcompany= obj.sectorcompany;
            $scope.quotation.verify = obj.verify;
            $scope.quotation.termsofshipment = obj.termsofshipment;
        }
    }
    $rootScope.$on('$stateChangeStart', function(event, toState, toParams, fromState, fromParams) {

        if (toState.url.indexOf("quotation") != -1 || fromState.url.indexOf("quotation") != -1) {
            if (angular.isDefined($('#validFrom').val())) {
                $scope.quotation.validFrom = $('#validFrom').val();
            }
            if (angular.isDefined($('#validTo').val())) {
                $scope.quotation.validTo = $('#validTo').val();
            }

        } else {
            $scope.quotation = {
                quotationNo : '',
                rateRequestNo :'',
                mloshtname : '',
                validFrom : '',
                pod : '',
                pol : '',
                mlo : '',
                validTo : '',
                payerCode : '',
                isactive : true,
                sectorcompany:'',
                verify:'',
                termsofshipment:''

            };
            QuotationService.setObject($scope.quotation);
        }
    })
    $scope.quotation = {
        quotationNo : '',
        rateRequestNo :'',
        mloshtname : '',
        validFrom : '',
        pod : '',
        pol : '',
        validTo : '',
        payerCode : '',
        isactive : true,
        sectorcompany:'',
        verify:'',
        termsofshipment:''

    };

    $scope.getData = function() {

        var obj = QuotationService.getObject();

        if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '')
                || (angular.isDefined(obj.mloshtname) && obj.mloshtname != '') 
                || (angular.isDefined(obj.validFrom) && obj.validFrom != '') || 
                (angular.isDefined(obj.pol) && obj.pol != '') || (angular.isDefined(obj.pod) && obj.pod != '') || 
                (angular.isDefined(obj.validTo) && obj.validTo != '') || (angular.isDefined(obj.payerCode) && obj.payerCode != '')
               || (angular.isDefined(obj.poliso) && obj.poliso != '') || (angular.isDefined(obj.podiso) && obj.podiso != '')) {

            $scope.setData(obj);
            $scope.search($scope.quotation);
        } else {
            $scope.getTranslationList();
            QuotationService.setObject($scope.quotation);
        }

    };
    $scope.getData();

    $scope.bulkprint = function(quotation) {

        var mlo = '';
        if ($scope.quotation.mloshtname != undefined && $scope.quotation.mloshtname != '') {

            var obj = $filter('filter')($scope.defaultdata, {
                id : $scope.quotation.mloshtname
            }, true);

            if (obj != undefined && obj.length > 0) {
                mlo = obj[0].mloShortName
            }
        }
        $scope.quotation.pol =$scope.checkundefined($scope.pol)?'':$scope.pol.join("','");
        $scope.quotation.pod =$scope.checkundefined($scope.pod)?'':$scope.pod.join("','");
		$scope.quotation.poliso = $scope.checkundefined($scope.poliso)?[]:$scope.poliso.split("','");
        $scope.quotation.podiso =$scope.checkundefined($scope.podiso)?[]:$scope.podiso.split("','");
        $scope.quotation.mloshtname =$scope.checkundefined($scope.mloshtname)?'':$scope.mloshtname.join("','");
        $scope.quotation.sector =$scope.checkundefined($scope.sector)?'':$scope.sector.join("','");
        $scope.quotation.validFrom = $('#validFrom').val();
        $scope.quotation.validTo = $('#validTo').val();
        if ($("#quotationNo .selectivity-single-select-input").val() == '') {
            $scope.quotation.quotationNo = '';
        } else if (quotation.quotationNo != '' && quotation.quotationNo != null) {
            $scope.quotation.quotationNo = quotation.quotationNo;
        }

        var url = 'app/Quotation/bulkprint?quotationNo=' + $scope.quotation.quotationNo + '&mloshtname=' + mlo + '&validFrom=' + $scope.quotation.validFrom + '&pod=' + $scope.quotation.pod + '&pol=' + $scope.quotation.pol + '&mlo=' + $scope.quotation.mlo + '&validTo=' + $scope.quotation.validTo + '&payerCode=' + $scope.quotation.payerCode + '&isactive=' + $scope.quotation.isactive;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }
    
	
	$scope.quotationHistoryList = [];
	$scope.historyQuotationNo = '';

	$scope.openHistoryPopup = function(quotationNo) {
	    $scope.historyQuotationNo = quotationNo;
	    $http.post('app/Quotation/getQuotationHistory', quotationNo).success(function(datas) {
	        if (datas.success == true) {
	            $scope.quotationHistoryList = datas.historyList;
	            ngDialog.open({
	                template: 'quotationHistoryModal',
	                scope: $scope,
	                className: 'ngdialog-theme-default'
	            });
	        } else {
	            logger.logError(datas.message || "Failed to load history logs.");
	        }
	    }).error(function(data) {
	        logger.logError("Please try again.");
	    });
	};
	
        

});
app.controller('QuotationBulkModifyCtrl', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {
    $scope.port = [];
    $scope.mloMasterList = [];
    $scope.payerList = [];
    $scope.sectorList = [];

    $scope.quotation = {
        mloshtname : '',
        rateRequestNo :'',
        sector : '',
        pol : '',
        pod : '',
        payerCode : '',
        validTo : '',
        poliso : '',
        podiso : '',
        sectorcompany:'',
        quotationType:'',
        comments: ''
    }
    $scope.companyList=[];
    $scope.getCompanyData = function() {
        var data = {};
        data["id"] = "C0001";
        data["text"] = "Dubai";
        $scope.companyList.push(data);
        data = {};
        data["id"] = "C0003";
        data["text"] = "Singapore";
        $scope.companyList.push(data);
        
        

    }
    $scope.quotationTypeList=[];
    var data = {};
    data["id"] = "TENDER";
    data["text"] = "Tender";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "CONTRACT";
    data["text"] = "Contract";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "ONGOING";
    data["text"] = "OnGoing";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "ONEOFF";
    data["text"] = "OneOff";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "DEADFREIGHT";
    data["text"] = "DeadFreight";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "SLOTSWAP";
    data["text"] = "SlotSwap";
    $scope.quotationTypeList.push(data);
    data = {};
    data["id"] = "PROVISIONAL";
    data["text"] = "Provisional";
    $scope.quotationTypeList.push(data);  
   
   $scope.currencyList=[];
    var currList = {};
        currList["id"] = "USD";
        currList["text"] = "USD";
    $scope.currencyList.push(currList);
        currList = {};
        currList["id"] = "EUR";
        currList["text"] = "EUR";
        
    $scope.currencyList.push(currList);
    
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
    $scope.userId = datas.userId;
    }).error(function(datas) {
    });
  

    $scope.getCompanyData();
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#poliso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#podiso").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.portList = [];
    $scope.portiso = [];
    $scope.dropdown = function() {
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portiso = datas;
            $timeout(function() {
                $('#poliso').multiselect('deselectAll', false);
                $('#poliso').multiselect('updateButtonText');
                $("#poliso").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#podiso').multiselect('deselectAll', false);
                $('#podiso').multiselect('updateButtonText');
                $("#podiso").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.portList.push(value.id);
            });

            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');

            }, 2, false);

        }).error(function(data) {

        });
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
            $scope.mloMasterList = datas.lQuotationBean;

        }).error(function(data) {

        });
        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

        }).error(function(data) {

        });
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
    }

    $scope.dropdown();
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
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false,
        minDate : "01/01/2015"
    });
    $('#validtilldate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false    
    }) ;
    $('#validtill').val(today);
    $scope.validtill=today;
    $("#validtilldate").on("dp.change", function(e) {       
        
        var to =e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        if(e.date._i.d+1<10 && e.date._i.M+1<10){
            to ="0"+e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.M+1<10){
            to =e.date._i.d+"/0"+(e.date._i.M+1)+"/"+e.date._i.y;
        }else if(e.date._i.d+1<10){
            to ="0"+e.date._i.d+"/"+(e.date._i.M+1)+"/"+e.date._i.y;
        }
        $scope.validtill=to;
          angular.forEach($scope.rowCollection, function(bean, idx) {      
              $('#subValidTo' + idx).val(to)
            bean.endDate = $scope.validtill;        
           
        });
       

    });
    
    $scope.selectAll=function(selectall){
            
            angular.forEach($scope.rowCollection, function(row, index) {
             
                if(row.jv){
                    row.select=selectall;
                }       
                
            });
    }
    $scope.hdrremarks='';
    $scope.changedtheremarks=function(hdrremarks){
        if(hdrremarks!=undefined && hdrremarks!=null && hdrremarks!=''){
            angular.forEach($scope.rowCollection, function(row, index) {             
                row.remarks=hdrremarks; 
                });            
        }      
    }
 
    $scope.selectone=function(obj){
        var obj1 = $filter('filter')($scope.rowCollection, {
             select :  true
         },true);
     
         
        if(obj!=undefined && obj1.length==$scope.rowCollection.length ){
            $scope.selectall=true;
        }else{
            $scope.selectall=false;
        }
 }
    $scope.type = '';
    $scope.pol = [];
    $scope.pod = [];
    $scope.cancel = function() {
        $location.path("/quotation/list");

    };
    $scope.rowCollection = [];
    $scope.createnewQuote = function(value) {

        $scope.quotation.validTo = $('#validTo').val();
        $scope.type = value;
        $scope.quotation.typeupdate = value;
        $scope.quotation.pol = '';
        $scope.quotation.pod = '';
        $scope.quotation.poliso = '';
        $scope.quotation.podiso = '';
        if ($scope.pol != undefined && $scope.pol != '' && $scope.pol.length > 0) {
            $scope.quotation.pol = $scope.pol.join("','");
        }

        if ($scope.pod != undefined && $scope.pod != '' && $scope.pod.length > 0) {
            $scope.quotation.pod = $scope.pod.join("','");
        }

        if ($scope.poliso != undefined && $scope.poliso != '' && $scope.poliso.length > 0) {
            $scope.quotation.poliso = $scope.poliso.join("','");
        }

        if ($scope.podiso != undefined && $scope.podiso != '' && $scope.podiso.length > 0) {
            $scope.quotation.podiso = $scope.podiso.join("','");
        }

        $http.post('app/Quotation/selectQuoation', $scope.quotation).success(function(datas) {
            $scope.rowCollection = datas.lQuotationBean;
            $timeout(function() {
                angular.forEach($scope.rowCollection, function(bean, idx) {
                    if (bean.invoiceDt != undefined && bean.invoiceDt != '' && bean.invoiceDt != null) {
                        $('#subValidToDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,
                            minDate : bean.invoiceDt
                        });
                        $('#subValidfromDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,
                            minDate : bean.invoiceDt
                        });
                        // $('#subValidfrom'+idx).prop( "disabled", true );
                        // $('#subValidTo'+idx).prop( "disabled", true );
                    } else {
                        $('#subValidToDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,

                        });
                        $('#subValidfromDate' + idx).datetimepicker({
                            format : 'DD/MM/YYYY',
                            pickTime : false,

                        });
                    }

                });

            }, 1000);

        }).error(function(data) {

        });
    }
    
    
    //Invaildation
    
    $scope.deleteRow = function(quotationNo, qpp_id, index) {
        $scope.quotationNo = quotationNo;
        $scope.qppId = qpp_id;
        ngDialog.open({
            template : 'quotationinvaild',
            scope : $scope
        });
    };
    
    $scope.deleteconfirm = function() {

        ngDialog.close();
        var myURL = '';

        if ($scope.quotationNo.indexOf('QT') == -1) {
            myURL = 'app/Quotation/deleteQuotation?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        } else {
            myURL = 'app/TransQuotSel/deleteQuotation?quotationNo=' + $scope.quotationNo + '&qppid=' + $scope.qppId;
        }
        $http({
            url : myURL,
            data : $scope.quotationNo,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data == true) {
                var tableData = $scope.rowCollection;
                $scope.result = [];

                angular.forEach($scope.rowCollection, function(row, idx) {
                    if (row.quotationNo == $scope.quotationNo && row.qpp_id == $scope.qppId) {
                        $scope.rowCollection.splice(idx, 1);// $scope.result.push(row);
                    }

                });
                // $scope.rowCollection = $scope.result;
                logger.logSuccess("Invalid Quotation Successfully");
            } else {
                logger.logError("Error in Delete Quotation!");
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete Quotation!");
        });
    }
    
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    
    ////////////////
    
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });
    $scope.saveNewQuot = function() {

        angular.forEach($scope.rowCollection, function(bean, idx) {

            bean.startDate = $('#subValidfrom' + idx).val();
            bean.endDate = $('#subValidTo' + idx).val();

        });
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });

        if (obj.length > 0 && $scope.type == 'createnewQuote') {
            $scope.obj = {
                "lQuotationBean" : obj
            };
            $http.post('app/Quotation/createnewQuote', $scope.obj).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess(datas.message);
                    $scope.rowCollection = [];
                } else {
                    logger.logError(datas.message);
                }
            }).error(function(data) {

            });

        } else if (obj.length > 0 && $scope.type == 'extendquote') {

            $scope.obj = {
                "lQuotationBean" : obj
            };
            var invoicecheck = false;
            var validtildate=false;
            var quotation="";
            var invoiceDt = "";
            var polinvoice = "";
            var quotationNo = "";
            angular.forEach($scope.rowCollection, function(row, idx) {
                if (row.select == true) {

                    if (row.invoiceDt != null && row.invoiceDt != undefined && row.invoiceDt != '') {
                        var fromDate = row.invoiceDt;
                        var toDate = row.endDate;
                        var from = fromDate.split("/");
                        var to = toDate.split("/");
                        toDate = new Date(to[2], to[1] - 1, to[0]);
                        fromDate = new Date(from[2], from[1] - 1, from[0]);
                        if (toDate < fromDate) {
                            invoicecheck = true;
                            invoiceDt = row.invoiceDt;
                            polinvoice = row.pol + "-" + row.pod;
                            quotationNo = row.quotationNo;
                        }
                    }
                     
                    var fromDate = row.validFrom;
                    var toDate = row.endDate;
                    var from = fromDate.split("/");
                    var to = toDate.split("/");
                    toDate = new Date(to[2], to[1] - 1, to[0]);
                    fromDate = new Date(from[2], from[1] - 1, from[0]);
                    if (toDate < fromDate) {
                        validtildate = true; 
                        quotation=row.quotationNo;
                    }
                    

                }
            });
            if (invoicecheck) {
                logger.logError('  Invoice already generated with quotation  ' + quotationNo + ' valid date (' + invoiceDt + ') for port pair ' + polinvoice + '.Please select the Valid till greater then or equal to   ' + invoiceDt + "date");
            }else if (validtildate) {
                logger.logError(" Valid Till Date is less than the Valid From date");
            } else {
                $scope.obj.comments=$scope.quotation.comments;
                $http.post('app/Quotation/extendQuote', $scope.obj).success(function(datas) {
                    if (datas.success == true) {
                        
                        
                        if($scope.companydetails.id!='C0001'){
                            $scope.quotation.comments ='';
                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">ALERT</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +datas.message+ '  <div class="modal-footer">' +

                                '    <button class="btn btn-danger" ng-click="closebulkThisDialog()">Close</button>' + '  </div>',                  
                                plain : true,
                                scope : $scope
                            })
                            
                        }else{
                            $scope.rowCollection = [];
                            logger.logSuccess(datas.message);
                        }
                       
                    } else {
                       
                        if($scope.companydetails.id!='C0001'){
                            ngDialog.openConfirm({
                                template :

                                ' <div class="modal-header">ALERT</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12"> ' +datas.message+ '  <div class="modal-footer">' +

                                '    <button class="btn btn-danger" ng-click="closebulkThisDialog()">Close</button>' + '  </div>',                  
                                plain : true,
                                scope : $scope
                            })
                            
                        }else{
                            logger.logError(datas.message);
                        }
                    }
                }).error(function(data) {

                });
                
                

            }

        } else if (obj.length > 0 && $scope.type == 'updateQuote') {

            $scope.obj = {
                "lQuotationBean" : obj
            };
            $http.post('app/Quotation/updatepayerQuote', $scope.obj).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess(datas.message);
                } else {
                    logger.logError(datas.message);
                }
            }).error(function(data) {

            });

        } else {
            logger.logError("Please select atleast one quotation");
        }

    }
    $rootScope.closebulkThisDialog = function() {
        $scope.rowCollection = [];
        ngDialog.close();
    };
    
   
        
        
});
app.controller('QuotationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    var quotation = $stateParams.quotationNo;
    $scope.id = $stateParams.quotationNo;
    $scope.lQuotationobj = [];

    
    $http.post('app/Quotation/getQuotationDetails', quotation).success(function(data) {
        console.log(data);
        $scope.lQuotationobj = data.lQuotationBean;

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.companydetails = {};
    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });
    
    $http.post('app/dashboard/getUserObj').success(function(datas){
        if(datas.departmentName == 'PRICING'){
            $scope.companydetails.companycode = 'PRICING';
        }
    })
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
    $scope.print = function() {
        var url = 'app/Quotation/print?quotationNo=' + quotation;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
    $scope.generatePurchasequot = function() {
        $location.path("/purchaseQuote/quottopur/" + quotation);

    };

    $scope.cancel = function() {
        $location.path("/quotation/list");

    };

    $scope.saveAs = function() {
        $location.path("/quotation/copy/" + quotation);
    }
    
    $scope.saveAsRR = function() {
	   if (quotation.indexOf('QT') == -1) {
		   $location.path("/customerRateRequest/copy/" + quotation);
	   } else {
		   $location.path("/tscustRateRequest/copy/" + quotation);
	   }
   }

});
app.controller('popupctrcheckctrl', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
	$scope.popupctrcheck = function() {
		
		$http.post('app/Quotation/popupcontrolctrl', $scope.quotation).success(function(result) {
			if (result.success) {
				logger.logSuccess(result.message);
				if ($scope.quotation.holdRls == 'H') {
					$scope.rowCollection[$scope.index].holdrelease = true;
				} else if ($scope.quotation.holdRls == 'R') {
					$scope.rowCollection[$scope.index].holdrelease = false;
				}
				ngDialog.close();
			} else {
				logger.logError("Unable to Save");
				ngDialog.close();
			}
			
		}).error(function(result) {
			logger.logError("Unable to Save");
			ngDialog.close();
		})

	}

});

