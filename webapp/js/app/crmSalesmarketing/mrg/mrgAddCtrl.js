'use strict';
app.controller('mrgAddCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,utilsService,$window) {


    $scope.checkpattern = function() {

        return true;

    }
    
    $scope.$watchCollection(function() {
        // This function returns an array of the values you want to watch.
        // $watchCollection will track if any value in this array changes.
        return [
            $scope.row.pol,
            $scope.row.pod,
            $scope.row.subValidfroms, // Corresponds to ng-model="row.subValidfroms"
            $scope.row.subValidTos    // Corresponds to ng-model="row.subValidTos"
        ];
    }, function(newValues, oldValues) {
        // This function runs every time one of the values in the array changes.

        // A check to ensure a real change occurred (not just the initial setup).
        if (newValues !== oldValues) {
            console.log('One of the fields (Pol, Pod, Valid From/To) has changed.');
            console.log('New values:', newValues);
            var rowIndex = $scope.trIndex; 
            console.log('Row values:', rowIndex);
            // **Put your logic here**
            // e.g., trigger validation, recalculate costs, or update other fields.
            // Example: Accessing individual new values
            var newPol = newValues[0];
            var newPod = newValues[1];
            var newValidFrom = newValues[2];
            var newValidTo = newValues[3];
//         if (newPol && newPod && newValidFrom && newValidTo )  {
             $scope.doubleshowTable1($scope.trIndex, $scope.row);

        
            
         
        }
    });
    
   
    
    
    $scope.doubleshowTable1 = function(index, row) {

        var n = $("#handsondiv" + index).css("display");

        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $("#handsonprevdiv" + index).css("display", "block");

            $scope.addindex = index;
        } 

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
//        if ($scope.checkundefined($scope.quotation.mloCode)) {
//            msg = msg + "<li>CUSTOMER :Field is required.</li>";
//        }
//        if ($scope.checkundefined($scope.quotation.quotationType)) {
//            msg = msg + "<li>QUOTATION TYPE :Field is required.</li>";
//        }

//        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)) {
//            msg = msg + "<li>VESSEL :Field is required.</li>";
//        }
//        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)) {
//            msg = msg + "<li>VOYAGE :Field is required.</li>";
//        } if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.teus) || $scope.quotation.teus==0)) {
//            msg = msg + "<li>TEUS :Field is required.</li>";
//        }

        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {
            chargesDetail.subValidfroms = $("#subValidfrom" + index).val();
            chargesDetail.subValidTos = $("#subValidTo" + index).val();
//            if ($scope.checkundefined(chargesDetail.termsofshipment)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# TERMS OF SHIPMENT :Field is required.</li>";
//            }
//            if ($scope.checkBooleanundefined(chargesDetail.disabled) && $scope.checkundefined(chargesDetail.service)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
//            }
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

//            if ($scope.checkundefined(polva) || polva.length <= 0) {
//                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
//            }
//            if ($scope.checkundefined(podva) || podva.length <= 0) {
//                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
//            }
//
//            if (isNaN(chargesDetail.qty1)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# QTY-1 :Must be a positive integer .</li>";
//            }
//            if (isNaN(chargesDetail.qty2)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# QTY-2 :Must be a positive integer .</li>";
//            }
//            if (isNaN(chargesDetail.qty3)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# QTY-3 :Must be a positive integer .</li>";
//            }
//
//            if (isNaN(chargesDetail.rate1)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# RATE-1 :Must be a positive integer .</li>";
//            }
//            if (isNaN(chargesDetail.rate2) && !angular.isNumber(chargesDetail.rate2)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# RATE-2 :Must be a positive integer .</li>";
//            }
//            if (isNaN(chargesDetail.rate3)) {
//                msg = msg + "<li>Row :" + (index + 1) + "# RATE-3 :Must be a positive integer .</li>";
//            }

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
			if (!$scope.checkPayerLink) {
//                msg = msg + "<li>Row :" + (chargeIndex + 1) + "# Payer not available.</li>";
			}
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
        ,{id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"},{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},
        {id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"},{id:"BITUTAINER",text:"BITUTAINER"},{id:"BOROUGE",text:"BOROUGE"},{id:"T/S REEFER AND IMCO",text:"T/S REEFER AND IMCO"},
        {id:"LUMPSUM",text:"LUMPSUM"},{id:"IKEA BIZ",text:"IKEA BIZ"}];
        $scope.containerTypeList=data; 
        data = {};
        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"}];
        $scope.containerTypeBillingList=data;
        
    }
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
        voyage : '',
        mloCode : '',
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
        teus:0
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
        $http.get('app/qTariff/getSlot').success(function(datas) {
            console.log(datas);
            $scope.slotList = datas.lQuotationBean;
        $http.get('app/qTariff/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/qTariff/getMloMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;

                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);

                    $http.get('app/qTariff/getPayementCenter').success(function(datas) {
                        $scope.paymentcenter = datas.lQuotationBean;

                        $http.get('app/commonUtility/getSector').success(function(datas) {
                            $scope.sectorList = datas.commonUtilityBean;
                            $http.post('app/qTariff/editMRGDetails', $scope.id).success(function(datas) {
                                $scope.quotations = datas.lQuotationBean[0];
                                $scope.quotation = {
                                    vessel : '',
                                    quotationType : '',
                                    voyage : '',
                                    mloCode : '',
                                    payerList : [],
                                    allinrate : false,
                                    verify:false,
                                    tendershare : 0,
                                    checktendershare:0,
                                    containerType:'',
                                    containerTypeBilling:'',
                                    subslot : '',
                                    teus:0,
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
                                $scope.quotation.containerType = $scope.quotations.containerType;
                                $scope.quotation.containerTypeBilling = $scope.quotations.containerTypeBilling;
                                $scope.quotation.subslot = $scope.quotations.subslot;
                                $scope.quotation.teus = $scope.quotations.teus;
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
                                $http.get('app/qTariff/handsonData').success(function(datas) {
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

            $http.post('app/qTariff/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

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
    
    $scope.portList = [];
    
    $http.get('app/qTariff/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;

    }).error(function(data) {

    });

    $scope.dropdownValue = function() {
        $scope.edit = false;

        $scope.quotation = {
            vessel : '',
            quotationType : '',
            voyage : '',
            mloCode : '',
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

        $scope.getQuotationType();
        $scope.getTermsOfShipment();
        $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
            $scope.subslotPayer = datas;
            }).error(function(datas) {
        });
        $http.get('app/qTariff/getPayer').success(function(datas) {
            $scope.payerList = datas;
        }).error(function(data) {

        });
        $http.get('app/qTariff/getSlot').success(function(datas) {
            $scope.slotList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/qTariff/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/qTariff/getPayementCenter').success(function(datas) {
            $scope.paymentcenter = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(data) {

        });
        $http.get('app/qTariff/handsonData').success(function(datas) {
            if (datas.success == true) {

                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/qTariff/getPort').success(function(datas) {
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
            $scope.files.push($scope.excelfile);
            $scope.quotation.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                quotation : ''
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
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Tariff";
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
                    msg = "Please add QADOH THC charges"
                }
                if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                    bbovalid = true;
                    msg = "Please add SOBBO THC charges"
                }
                if (row.pol == 'UQR' || row.pod == 'UQR') {
                    uqrvalid = true;
                    msg = "Please add UQR THC charges"
                }
                if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                    dohvalid = true;
                    msg = "Please add QAHMD THC charges"
                }
                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
                    mesvalid = true;
                    msg = "Please add QAMES THC charges"
                }
                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
                    sudvalid = true;
                    msg = "Please add QAMES THC charges"
                }
                
                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                    dohvalid = true;
                    msg = "Please add CNSHA THC  charges"
                }
                
                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                    dohvalid = true;
                    msg = "Please add CNNGB THC charges"
                }
                
                
                if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                    dohvalid = true;
                    msg = "Please add CNTAO THC  charges"
                }
                
                if (row.pol == 'IQSS' || row.pod == 'IQSS'  || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                    uqrvalid = true;
                    msg = "Please add  THC charges"
                }
                if (row.pol == 'IQSK' || row.pod == 'IQSK') {
                    uqrvalid = true;
                    msg = "Please add IQSK THC charges"
                }
                
                if (row.pol == 'ICT' || row.pod == 'ICT') {
                    uqrvalid = true;
                    msg = "Please add ICT THC charges"
                }
                
                if (row.pol == 'IQSG' || row.pod == 'IQSG') {
                    uqrvalid = true;
                    msg = "Please add IQSG THC charges"
                }
                if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
                    uqrvalid = true;
                    msg = "Please add IQUQC THC charges"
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
                
                if(!dohvalid){
                    
                    angular.forEach(gtJSON, function(handson, handId) {
                        if (handson.Type == 'OF' && (handson.M20 == undefined || handson.M20 == null || handson.M20 == 0) 
                                && (handson.M40 == undefined || handson.M40 == null || handson.M40 == 0) 
                                && (handson.M45 == undefined || handson.M45 == null || handson.M45 == 0) 
                                && (handson.D20 == undefined || handson.D20 == null || handson.D20 == 0) 
                                && (handson.D40 == undefined || handson.D40 == null || handson.D40 == 0) 
                                && (handson.D45 == undefined || handson.D45 == null || handson.D45 == 0)
                                 ) {
                            
                            if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM')&& (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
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
                logger.logError("Error Please Try Again");
            } else {
                $scope.quotation.mlo = '';
                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
                console.log(quotation);
                $scope.quotation.quotationNo = $scope.id
                if ($scope.companydetails.text != 'C0001') {
                    $http.post('app/qTariff/checkDuplicatMRG', $scope.quotation).success(function(data) {
                        $('#quotationsave').attr('disabled', false);
                        if (data.success == true) {
                                if (data.success == true) {
                                    $http.post('app/qTariff/updateMRG', $scope.quotation).success(function(data) {
                                        if (data.success == true) {
                                            if ($scope.files.length > 0) {

                                                angular.forEach($scope.files, function(files, index) {
                                                    var frmData = new FormData();
                                                    frmData.append("file", files);
                                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                                    $.ajax({
                                                        type : "POST",
                                                        url : "app/qTariff/saveuploadfile",
                                                        data : frmData,
                                                        contentType : false,
                                                        processData : false,
                                                        success : function(result) {
                                                        }
                                                    });
                                                });

                                            }
                                            logger.logSuccess("Data Updated Successfully");
                                            $location.path('/master/inventory/mrgView');
                                        } else {
                                            logger.logError(data.message);
                                        }

                                    }).error(function(data) {
                                        logger.logError("Error Please Try Again");
                                    });
                                } else {
                                    logger.logError("Error Please Try Again");
                                }
                        
                            
                           
                        } else {
                            logger.logError(data.message);
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
               	 $http.post('app/qTariff/CheckMrg', $scope.quotation).success(function(data) {
                     
            		 if (data.success == true) 
            		 {

                            $http.post('app/qTariff/updateMRG', $scope.quotation).success(function(data) {
                                if (data.success == true) {
                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/qTariff/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Data Updated Successfully");
                                    $location.path('/master/inventory/mrgView');
                                } else {
                                    logger.logError(data.message);
                                }

                            }).error(function(data) {
                                logger.logError("Error Please Try Again");
                            });
            		 } else 
           		  {
                         logger.logError(data.message);
                     }
           	  }).error(function(data) {
                     logger.logError("Error Please Try Again");
                 });
                
                    
                   
                
                   /* $http.post('app/qTariff/updateQuotation', $scope.quotation).success(function(data) {

                        if (data.success == true) {
                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", $scope.id);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/qTariff/saveuploadfile",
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
    	$scope.tables = tables;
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
        $http.get('app/qTariff/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                $http.get('app/qTariff/getPort').success(function(datas) {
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
    
//    $scope.$watchCollection(function () {
//        return [
//            $scope.row.pol,
//            $scope.row.pod
//        ];
//    }, function (newValues, oldValues) {
//
//        if (!newValues) return;
//
//        var pol = newValues[0];
//        var pod = newValues[1];
//
//        // Do nothing if fields are empty
//        if (!pol || !pod) return;
//
//        // Check duplicate against all other rows
//        angular.forEach($scope.tables, function (item) {
//
//            // Skip same row
//            if (item === $scope.row) return;
//
//            // Duplicate check only on POL + POD
//            if (item.pol === pol && item.pod === pod) {
//
//                logger.error("Duplicate POL + POD – resetting values");
//
//                // RESET ONLY THE CURRENT ROW
//                $scope.row.pol = "";
//                $scope.row.pod = "";
//
//                // OPTIONAL: show error flag (your project style)
//                $scope.row.duplicateError = true;
//            }
//        });
//    });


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
     
        if ($scope.checkundefined(alertmsg)) {
            $scope.save(transQuotForm);

        } else {
            logger.logError(alertmsg);
           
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
        $location.path("/master/inventory/mrgView");

    };
    $rootScope.uploadQuotaionFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }

    $scope.save = function() {
        var quotation = $scope.quotation;
        var s1 = "";
        var dohvalid = false, uqrvalid = false, bbovalid = false,mtmortingfee=false,phcvalid=false;
        $scope.validated = true;
        var invalid = false;
        var msg = "";
        console.log($scope.files);

        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Tariff";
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
                msg = "Please add QADOH THC  charges"
            }
            if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
                bbovalid = true;
                msg = "Please add SOBBO THC charges"
            }
            if (row.pol == 'UQR' || row.pod == 'UQR') {
                uqrvalid = true;
                msg = "Please add UQR THC charges"
            }
            
            if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
                dohvalid = true;
                msg = "Please add QAHMD THC charges"
            }
            
            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
                dohvalid = true;
                msg = "Please add CNSHA THC charges"
            }
            
            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
                dohvalid = true;
                msg = "Please add CNNGB THC charges"
            }            
            
            if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
                dohvalid = true;
                msg = "Please add THC  charges"
            }     
            if (row.pol == 'IQSS' || row.pod == 'IQSS' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                uqrvalid = true;
                msg = "Please add  THC charges"
            }
            if (row.pol == 'IQSK' || row.pod == 'IQSK') {
                uqrvalid = true;
                msg = "Please add IQSK THC charges"
            }
            
            if (row.pol == 'ICT' || row.pod == 'ICT') {
                uqrvalid = true;
                msg = "Please add ICT THC charges"
            }
            
            if (row.pol == 'IQSG' || row.pod == 'IQSG') {
                uqrvalid = true;
                msg = "Please add IQSG THC charges"
            }
            if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
                uqrvalid = true;
                msg = "Please add IQUQC THC charges"
            }
            if (row.pol == 'IQSP' || row.pod == 'IQSP') {
                uqrvalid = true;
                msg = "Please add IQSP THC charges"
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
                ||  row.pol == 'ICT' || row.pod == 'ICT' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
                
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
        if (dohvalid || uqrvalid || bbovalid || mtmortingfee || phcvalid) {
            logger.logError(msg)
            $('#quotationsave').attr('disabled', false);
        } else {

            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            if ($scope.companydetails.text != 'C0001') {
                $http.post('app/qTariff/checkDuplicatMRG', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {

                                $http.post('app/qTariff/saveMrg', $scope.quotation).success(function(data) {

                                if (data.success == true) {

                                    if ($scope.files.length > 0) {

                                        angular.forEach($scope.files, function(files, index) {
                                            var frmData = new FormData();
                                            frmData.append("file", files);
                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                            $.ajax({
                                                type : "POST",
                                                url : "app/qTariff/saveuploadfile",
                                                data : frmData,
                                                contentType : false,
                                                processData : false,
                                                success : function(result) {
                                                }
                                            });
                                        });

                                    }
                                    logger.logSuccess("Data Saved Successfully");
                                    $location.path('/master/inventory/mrgView');
                                } else {
                                    logger.logError(data.message);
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
                

            	 $http.post('app/qTariff/CheckMrg', $scope.quotation).success(function(data) {
                
            		 if (data.success == true) 
            		 {
                    
                        $http.post('app/qTariff/saveMrg', $scope.quotation).success(function(data) {

                        if (data.success == true) {

                            if ($scope.files.length > 0) {

                                angular.forEach($scope.files, function(files, index) {
                                    var frmData = new FormData();
                                    frmData.append("file", files);
                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                    $.ajax({
                                        type : "POST",
                                        url : "app/qTariff/saveuploadfile",
                                        data : frmData,
                                        contentType : false,
                                        processData : false,
                                        success : function(result) {
                                        }
                                    });
                                });

                            }
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/master/inventory/mrgView');
                        } else {
                            logger.logError(data.message);
                        }

                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
            		  } else 
            		  {
                          logger.logError(data.message);
                      }
            	  }).error(function(data) {
                      logger.logError("Error Please Try Again");
                  });
               
            
                
            
               /* $http.post('app/qTariff/saveQuotation', $scope.quotation).success(function(data) {
                    $('#quotationsave').attr('disabled', false);
                    if (data.success == true) {
                        if ($scope.files.length > 0) {

                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
                                $.ajax({
                                    type : "POST",
                                    url : "app/qTariff/saveuploadfile",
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
        $http.post('app/qTariff/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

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

app.controller('mrgViewCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector,utilsService,$window) {

//   	$scope.Viewmrg =  function(){
//    location.reload();
	var grantTotal = 0;
	$scope.shipmentTermlist = [
	     {id: '1', text: 'Collect'},
	    {id: '2', text: 'Prepaid'},
	    {id: '3', text: 'Third Party Collect'},
	    {id: '4', text: 'Others'}
	  ];


	$scope.mrg={
		
       floperson1:'',
       reviewdateflo1:'',
       floperson2:'',
       reviewdateflo:'',
       mrgNo:'',
       agentreviewdate:'',
       agentperson2:'',
       agentperson2:'',
       agentperson2:'',

	}

	
	
	

	$scope.reviewflo = function(mrg) {
		  $http.post('app/mrg/reviewflo', $scope.mrg).success(function(datas) {
		 

	          if (datas) {
	              logger.logSuccess("Reviewed successfully!");
	              $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
	          } else {
	              logger.logError("Error in update!");
	          }
	      }).error(function(data) {
	          console.log("data" + data);
	      });
	};
	
	


	$scope.reviewagent = function(mrg) {
		  $http.post('app/mrg/review', $scope.mrg).success(function(result) {
	        if (result) {
	            logger.logSuccess("Reviewed successfully!");
	            $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
	        } else {
	            logger.logError("Error in update!");
	        }
	    }).error(function(data) {
	        console.log("data" + data);
	    });
	};
     
		$http.post('app/Quotation/handsonData').success(function(datas) {
				  $scope.shipmentList=datas.getshipmentlist;
				  $scope.portList=datas.getportlist;
				  $scope.currencyList=datas.getcurrencylist	;
				  $scope.conTypeList=datas.getcontypelist;
				   $scope.chargeTypeList=datas.getchargetypelistRRR;
					$scope.potList=datas.getportlist;
				  $scope.portListTransHub=datas.getPotTransHub;
				  $scope.podList = datas.getpodportlist;
				  $scope.polList=datas.getpolportlist;
			}).error(function(datas) {

			});

		$http.get('app/commonUtility/getshipConsigneeList').success(function(data1) {
			$scope.customerDropList = data1;

		});
	$scope.cancelDraft=function(){
		
		$state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
	}
   		$scope.quoteNo1=$location.search().mrgNumber;
   		
   	   	if($scope.quoteNo1 != '' && $scope.quoteNo1!=undefined){
   	   		

   	   		$scope.edit=true;
   	   		$http.post('app/mrg/view',$scope.quoteNo1).success(function(datas) {
   	   			$scope.copy=true;
   	   			
   	   			$scope.mrg = datas.mrgBean;
   	 		$scope.mrg.freight1 = $scope.mrg.freight;
//   	   			angular.forEach($scope.shipmentTermlist, function(row,index){
//   	   				if(row.id == $scope.mrg.freight){
//   	   					$scope.mrg.freight = row.text;
//   	   				}
//   	   			});
   	   			$scope.mrg.mrgDtl=datas.lmrgBean;
   			$scope.mrg.mrgDtlorigin =datas.lmrgBeanorigin;
   			$scope.mrg.mrgDtldestination = datas.lmrgBeandestination;
   			
   			$scope.mrgDtlTemp = $scope.mrg.mrgDtl;
   			$scope.mrgDtlTemporigin = $scope.mrg.mrgDtlorigin;
   			$scope.mrgDtlTempdest = $scope.mrg.mrgDtldestination;
   	   			$scope.mrg.mrgFreeDaysDtl=datas.mrgFreeDaysDtl;
   	   		$scope.lmrgBeanUserLog = [];
		   			$scope.lmrgBeanUserLog = datas.lmrgBeanUserLog;
   	              	 $scope.containerTypeList = datas.conTypeList;
   	              $scope.containerType = 'D20';
   	              

   	   			var hdrpol = $scope.mrg.pol.split("-");
   	   		var	pol = hdrpol[0];
   	   			var hdrpod = $scope.mrg.pod.split("-");
   	   		var	pod = hdrpod[0];
   	              
   	           $scope.searchView(pol , pod,$scope.mrg.pol,$scope.mrg.pod, $scope.containerType,false);

   	            
   	   			/*/ .................. end ...........................
*/   	   			
   	   		}).error(function(datas) {

   	   		});
   	    		
//   	   	}
   	   	
   	}
   	   	
   	   	
   	   	
   	   	
   		$scope.quickLinkMethd=function(mrg,qulkVal){
   			if(qulkVal == 'Customer Master'){
//   				/customer/Edit?custCode=CU0021
				$location.url('customer/View?custCode='+mrg.customer1); 

   			}
   			if(qulkVal == 'Cost Matrix'){

	   		 $location.url($stateParams.tenantid+"/operation/costmatrix/list"); 
//	   		 $state.go('app.operation.localchargescost.add',{tenantid:$stateParams.tenantid});
			}
   			if(qulkVal == 'Sailing schedule'){
//				/customer/Edit?custCode=CU0021
			$location.url('voyage/thirdPartyVoyage/thirdPartyVoyageList'); 

			}
   			if(qulkVal == 'Rate request'){
//				/customer/Edit?custCode=CU0021
   		

   				$scope.ratequotation={
   						service:'',
   						aol:'',
   						origin:'',
   						customer:'',
   						salesPerson:'',
   						vendor : '', 
   						attention : '',
   						ratequotationDate : '',
   						branch : '',
   						aod : '',
   						destination : '',
   						shipper : '',
   						salesType : '',
   						carrier : '',
   						termConditions : '',
   						mode : '1',
   						currencyName : 'USD',
   						term : '',
   						commodity : '',
   						consignee : '',
   						nominatedBy : '',
   						validityDate : '',
   						remarks : '',
   						vessel :'',
   						dimensionName:'',
   						rejectRemarks :'',
   						approveRemarks:'',
   						allowOtherPort : false,
   						soc : false,
   						checkDate:'',
   						files : '',
   						files1 : '',
   						files2 : '',
   						pot:'',
   						servicetype:'',
   						freightRemarks:'',
   						bltype:'',
   						cargoDesc:'',
   						filePath:'',
   						filePath1:'',
   						issueDate:'',
   						freightRequested:'',
   						calssval:'',
   						humiditySetting:'',
   						ventsetting:'',
   						temp:'',	
   						ApproveFlagMRG:false,
   						detentionratequotationType:'SC0009',
   						ratequotationDtl:[{id:0,chargeHeads:'',unit:'',currency:'',qty:'',rate:'',localCurrency:'',paymentMethod : '',transactionType : '',buySell : '',note : '',freeDays:0,volume:'',approvedRate:0}],
   						ratequotationDtlCopy:[{id:0,chargeHeads:'',unit:'',currency:'',qty:'',rate:'',localCurrency:'',paymentMethod : '',transactionType : '',buySell : '',note : '',freeDays:0}],
   						ratequotationFreeDaysDtl : [{id:0,conType:'',polFreeDays:'',podFreeDays:'',polFreeDaysdemurrage:'',podFreeDaysdemurrage:'',polFreeDaysApproved:'',podFreeDaysApproved:'',polFreeDaysDMApproved:'',podFreeDaysDMApproved:''}]
   						/*ratequotationFreeDaysDtl : []*/
   				}

   				
   				
   				$scope.ratequotation.customer = mrg.customer1;
   				$scope.ratequotation.quotationDate = mrg.mrgDate;
   				$scope.ratequotation.validTill = mrg.validTill;
   				$scope.ratequotation.pod = mrg.pod1;
   				$scope.ratequotation.pol = mrg.pol1;
   				$scope.ratequotation.pot = mrg.pot1;
   				$scope.ratequotation.cargoType = mrg.cargoType1;
   				$scope.ratequotation.currencyName = mrg.currencyCode;
   				$scope.ratequotation.freight = mrg.freight1;
   				$scope.ratequotation.origin = mrg.origin1;
   				$scope.ratequotation.destination1 = mrg.destinationName;
   				$scope.ratequotation.cargoDesc = mrg.cargoDesc;
   				
   				
   		        angular.forEach(mrg.mrgDtl, function(row, index) {
   		        	if(index > 0){
//   		        		$scope.quotation.quotationDtl.push($scope.quotation.quotationDtl[0]);
   						var ratequotedtl = {id:0,chargeHeads:'',unit:'',currency:'',qty:'',rate:'',localCurrency:'',paymentMethod : '',transactionType : '',buySell : '',note : '',freeDays:0,volume:'',approvedRate:0};
   						$scope.ratequotation.ratequotationDtl.push(ratequotedtl);
   		        	}
   		        	$scope.ratequotation.ratequotationDtl[index].chargeType=row.chargeType1;
   		        	$scope.ratequotation.ratequotationDtl[index].conType=row.conType;
   		        	$scope.ratequotation.ratequotationDtl[index].hazardous=row.hazardous;
   		        	$scope.ratequotation.ratequotationDtl[index].oog=row.oog;
   		        	$scope.ratequotation.ratequotationDtl[index].tariff=row.tariff;
   		        	$scope.ratequotation.ratequotationDtl[index].localCurrency=row.localCurrency;
   		        	$scope.ratequotation.ratequotationDtl[index].quotedRate=row.quotedRate;

   		        });
   		 angular.forEach(mrg.mrgFreeDaysDtl, function(row1, index1) {
   			  	if(index1 > 0){
   		    		$scope.ratequotation.ratequotationFreeDaysDtl.push($scope.ratequotation.ratequotationFreeDaysDtl);
   		    	}
   			 $scope.ratequotation.ratequotationFreeDaysDtl[index1].conType=row1.conType;
   		 	$scope.ratequotation.ratequotationFreeDaysDtl[index1].polFreeDays=row1.polFreeDays;
   		 	$scope.ratequotation.ratequotationFreeDaysDtl[index1].polFreeDaysdemurrage=row1.polFreeDaysdemurrage;
   		 	$scope.ratequotation.ratequotationFreeDaysDtl[index1].podFreeDays=row1.podFreeDays;
   		 	$scope.ratequotation.ratequotationFreeDaysDtl[index1].podFreeDaysdemurrage=row1.podFreeDaysdemurrage;
   		        });
   		 
   		 $rootScope.ratequotationfromMRG = $scope.ratequotation;
//   		 $location.url($stateParams.tenantid+"/master/inventory/ratequotation/Add"); 
//   		 $state.go('app.commercial.ratequotation.add',{tenantid:$stateParams.tenantid});
   		 $state.go('app.crm.ratequotation.list',{tenantid:$stateParams.tenantid});

			}
   			

 			if(qulkVal == 'Feeder Matrix'){
//				/customer/Edit?custCode=CU0021
			$location.url('operation/FeederRates/list'); 

			}
 			if(qulkVal == 'SRG'){
//				/customer/Edit?custCode=CU0021
			$location.url('search/StandardRoutingGuide/list'); 

			}
   		}
   		$
   		$scope.searchView = function(pol , pod,hdrpol,hdrpod, conType,haz,rfr,oog){
   			
   			var hdrpolNew = hdrpol.split("-");
   			hdrpol = hdrpolNew[0];
   			var hdrpodNew = hdrpod.split("-");
   			hdrpod = hdrpodNew[0];
   			if(conType == undefined){
					conType = '';
				}
				if(haz == undefined){
					haz = false;
				}
				if(rfr == undefined){
					rfr = false;
				}
				if(oog == undefined){
					oog = false;
				}
   			if(hdrpol == pol && hdrpod == hdrpod){
   				
   			  			
   			
//   			$scope.mrgDtlTemp = $scope.mrg.mrgDtl;
//   			$scope.mrgDtlTemporigin = $scope.mrg.mrgDtlorigin;
//   			$scope.mrgDtlTempdest = $scope.mrg.mrgDtldestination;
   				if(conType == undefined){
   					conType = '';
   				}
   				if(haz == undefined){
   					haz = false;
   				}
   				if(rfr == undefined){
   					rfr = false;
   				}
   				if(oog == undefined){
   					oog = false;
   				}
   				if(conType == 'R40H'){
   					rfr = true;
   					$scope.reefer = true;
   				}
   				$scope.bean = {
   						conType:conType,
   						haz:haz,
   						rfr:rfr,
   						oog:oog,
   						mrgNo:$location.search().mrgNumber
   				}
   				$http.post('app/mrg/searchList',	$scope.bean).success(function(datas) {
   					$scope.mrg.mrgDtl = [];
   		   			$scope.mrg.mrgDtlorigin = [];
   		   			$scope.mrg.mrgDtldestination = [];
   		   		$scope.mrg.mrgDtl = datas.lmrgBean;
   	   			$scope.mrg.mrgDtlorigin =datas.lmrgBeanorigin;
   	   			$scope.mrg.mrgDtldestination =datas.lmrgBeandestination;
   	   		var total = 0;
			var freight = 0;
			var origin = 0;
			var dest = 0;
   	   		angular.forEach($scope.mrg.mrgDtl, function(row1,index1){
   	   		freight = freight + row1.quotedRate;
   	   		})
   	   		angular.forEach($scope.mrg.mrgDtlorigin, function(row2,index2){
   	   		origin = origin + row2.quotedRate;
   	   		})
   	   		angular.forEach($scope.mrg.mrgDtldestination, function(row3,index3){
   	   		dest = dest + row3.quotedRate;
   	   		})
   	   		
   	   		
   			$scope.mrgtotal =  Number(freight + origin + dest ).toFixed(2); 
   			$scope.mrgFreighttotal =  Number(freight ).toFixed(2);
   			$scope.mrgOrigintotal =  Number(origin).toFixed(2); 
   			$scope.mrgDesttotal =  Number(dest ).toFixed(2); 
   			$scope.mrgtotal = 	$scope.mrgFreighttotal + 	Number($scope.mrgOrigintotal,0) + 	$scope.mrgDesttotal; 
//
   				});
   				
   				
   				

   			
   			
   			}else{
			$http.get('app/mrg/getMRGno?pol='+pol+'&pod='+ pod).success(function(datas) {
				$scope.mrhnewNo = datas.mrgNewNo;
				if($scope.mrhnewNo != "" && $scope.mrhnewNo != null){
//				$state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
		        $location.url('marketing/mrg/view?mrgNumber='+$scope.mrhnewNo);

		   	   		$scope.edit=true;
		   	   		$http.post('app/mrg/view',$scope.mrhnewNo).success(function(datas) {
		   	   			$scope.copy=true;
		   	   			
		   	   			$scope.mrg = datas.mrgBean;
		   	 		$scope.mrg.freight1 = $scope.mrg.freight;
//		   	   			angular.forEach($scope.shipmentTermlist, function(row,index){
//		   	   				if(row.id == $scope.mrg.freight){
//		   	   					$scope.mrg.freight = row.text;
//		   	   				}
//		   	   			});
		   	 		
		   	   			$scope.mrg.mrgDtl=datas.lmrgBean;
		   			$scope.mrg.mrgDtlorigin =datas.lmrgBeanorigin;
		   			$scope.mrg.mrgDtldestination = datas.lmrgBeandestination;
		   			
		   			$scope.mrgDtlTemp = $scope.mrg.mrgDtl;
		   			$scope.mrgDtlTemporigin = $scope.mrg.mrgDtlorigin;
		   			$scope.mrgDtlTempdest = $scope.mrg.mrgDtldestination;
		   	   			$scope.mrg.mrgFreeDaysDtl=datas.mrgFreeDaysDtl;
		   	   			
		   	              	 $scope.containerTypeList = datas.conTypeList;
		   	              	 $scope.lmrgBeanUserLog =[];
		   	              	 $scope.lmrgBeanUserLog = datas.lmrgBeanUserLog;
		 		   			
		   	              $scope.containerType = 'D20';
		   	              

		   	   			var hdrpol = $scope.mrg.pol.split("-");
		   	   		var	pol = hdrpol[0];
		   	   			var hdrpod = $scope.mrg.pod.split("-");
		   	   		var	pod = hdrpod[0];
		   	              
		   	           $scope.searchView(pol , pod,$scope.mrg.pol,$scope.mrg.pod, $scope.containerType,false);

		   	            
		   	   			/*/ .................. end ...........................
		*/   	   			
		   	   		}).error(function(datas) {

		   	   		});
		   	    		
			}else{
				 logger.logError(" MRG not available for this port pair! ");
			}
			});
   		}
   		}
   		
   		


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
//   	        if ($scope.checkundefined($scope.quotation.mloCode)) {
//   	            msg = msg + "<li>CUSTOMER :Field is required.</li>";
//   	        }
//   	        if ($scope.checkundefined($scope.quotation.quotationType)) {
//   	            msg = msg + "<li>QUOTATION TYPE :Field is required.</li>";
//   	        }

//   	        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.vessel)) {
//   	            msg = msg + "<li>VESSEL :Field is required.</li>";
//   	        }
//   	        if (!$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && $scope.checkundefined($scope.quotation.voyage)) {
//   	            msg = msg + "<li>VOYAGE :Field is required.</li>";
//   	        } if ($scope.companydetails.text == 'C0001' && !$scope.checkundefined($scope.quotation.quotationType) && $scope.quotation.quotationType == 'ONEOFF' && ($scope.checkundefined($scope.quotation.teus) || $scope.quotation.teus==0)) {
//   	            msg = msg + "<li>TEUS :Field is required.</li>";
//   	        }

   	        angular.forEach($scope.quotation.charges[0].chargesDetails, function(chargesDetail, index) {
   	            chargesDetail.subValidfroms = $("#subValidfrom" + index).val();
   	            chargesDetail.subValidTos = $("#subValidTo" + index).val();
//   	            if ($scope.checkundefined(chargesDetail.termsofshipment)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# TERMS OF SHIPMENT :Field is required.</li>";
//   	            }
//   	            if ($scope.checkBooleanundefined(chargesDetail.disabled) && $scope.checkundefined(chargesDetail.service)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
//   	            }
//   	            if ( $scope.companydetails.text != 'C0001' && $scope.checkundefined(chargesDetail.service)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# SERVICE :Field is required.</li>";
//   	            }

   	            if ($scope.checkundefined(chargesDetail.pol)) {
   	                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
   	            }
   	            if ($scope.checkundefined(chargesDetail.pod)) {
   	                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
   	            }
//   	            if ($scope.checkundefined(chargesDetail.payer)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# PAYER :Field is required.</li>";
//   	            }
//   	             else{
//   	                
//   	                 var payercheck = $filter('filter')($scope.subslotPayer, {
//   	                     payer : chargesDetail.payer,companycode:$scope.companydetails.text
//   	                 }, true);
//   	                 if(!$scope.checkundefined(payercheck) && payercheck.length>0 && $scope.checkundefined($scope.quotation.subslot)){
//   	                     msg = msg + "<li>SUBSLOT : Please select subslot.</li>";
//   	                 }else if(!$scope.checkundefined(payercheck) && payercheck.length>0 && !$scope.checkundefined($scope.quotation.subslot)
//   	                          && $scope.quotation.subslot!='BA1000'){
//   	                     var subslotcheck =   $filter('filter')(payercheck, {
//   	                         subslot : $scope.quotation.subslot,companycode:$scope.companydetails.text
//   	                     }, true);                   
//   	                     if($scope.checkundefined(subslotcheck)|| subslotcheck.length==0){
//   	                     msg = msg + "<li>SUBSLOT : Please select subslot as "+ payercheck[0].subslotname+" for payer "+payercheck[0].payername+"   </li>";
//   	                     }
//   	                 }
//   	                
//   	            }
   	            
   	            
   	            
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
   	            
//   	            if (chargesDetail.termsofshipment =='FIFO' && chargesDetail.pol=='PSA' && $scope.companydetails.text != 'C0001' && $scope.checkundefined(chargesDetail.phcpayer)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# PHC PAYER :Field is required.</li>";
//   	            }  
   	            var polva = $filter('filter')(chargesDetail.portList, {
   	                id : chargesDetail.pol
   	            }, true);

   	            var podva = $filter('filter')(chargesDetail.portList, {
   	                id : chargesDetail.pod
   	            }, true);

//   	            if ($scope.checkundefined(polva) || polva.length <= 0) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
//   	            }
//   	            if ($scope.checkundefined(podva) || podva.length <= 0) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
//   	            }
   	//
//   	            if (isNaN(chargesDetail.qty1)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# QTY-1 :Must be a positive integer .</li>";
//   	            }
//   	            if (isNaN(chargesDetail.qty2)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# QTY-2 :Must be a positive integer .</li>";
//   	            }
//   	            if (isNaN(chargesDetail.qty3)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# QTY-3 :Must be a positive integer .</li>";
//   	            }
   	//
//   	            if (isNaN(chargesDetail.rate1)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# RATE-1 :Must be a positive integer .</li>";
//   	            }
//   	            if (isNaN(chargesDetail.rate2) && !angular.isNumber(chargesDetail.rate2)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# RATE-2 :Must be a positive integer .</li>";
//   	            }
//   	            if (isNaN(chargesDetail.rate3)) {
//   	                msg = msg + "<li>Row :" + (index + 1) + "# RATE-3 :Must be a positive integer .</li>";
//   	            }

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
   				if (!$scope.checkPayerLink) {
//   	                msg = msg + "<li>Row :" + (chargeIndex + 1) + "# Payer not available.</li>";
   				}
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
   	        ,{id:"WET BLUE SHIPMENTS",text:"WET BLUE SHIPMENTS"},{id:"MIXED IMCO",text:"MIXED IMCO"},{id:"REEFER+OOG",text:"REEFER+OOG"},{id:"REEFER SPECIAL RATE",text:"REEFER SPECIAL RATE"},{id:"T/S ON CUSTOMER ACCOUNT",text:"T/S ON CUSTOMER ACCOUNT"},
   	        {id:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO"},
   	        {id:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO"},{id:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO",text:"T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO"},
   	        {id:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL"},{id:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL",text:"T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"},{id:"BITUTAINER",text:"BITUTAINER"},{id:"BOROUGE",text:"BOROUGE"},{id:"T/S REEFER AND IMCO",text:"T/S REEFER AND IMCO"},
   	        {id:"LUMPSUM",text:"LUMPSUM"},{id:"IKEA BIZ",text:"IKEA BIZ"}];
   	        $scope.containerTypeList=data; 
   	        data = {};
   	        data = [{id:"SPECIAL RATE",text:"SPECIAL RATE"},{id:"Diff Ex.Vsls",text:"Diff Ex.Vsls"}];
   	        $scope.containerTypeBillingList=data;
   	        
   	    }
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
   	        voyage : '',
   	        mloCode : '',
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
   	        teus:0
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
   	        $http.get('app/qTariff/getSlot').success(function(datas) {
   	            console.log(datas);
   	            $scope.slotList = datas.lQuotationBean;
   	        $http.get('app/qTariff/getPayer').success(function(datas) {
   	            $scope.payerList = datas;

   	            $http.get('app/qTariff/getMloMaster').success(function(datas) {
   	                $scope.mloList = datas.lQuotationBean;

   	                $http.get('app/TransQuot/getVessel').success(function(datas) {
   	                    $scope.vesselList = datas;
   	                    $scope.defaultvesselList = angular.copy($scope.vesselList);

   	                    $http.get('app/qTariff/getPayementCenter').success(function(datas) {
   	                        $scope.paymentcenter = datas.lQuotationBean;

   	                        $http.get('app/commonUtility/getSector').success(function(datas) {
   	                            $scope.sectorList = datas.commonUtilityBean;
   	                            $http.post('app/qTariff/editQuotationDetails', $scope.id).success(function(datas) {
   	                                $scope.quotations = datas.lQuotationBean[0];
   	                                $scope.quotation = {
   	                                    vessel : '',
   	                                    quotationType : '',
   	                                    voyage : '',
   	                                    mloCode : '',
   	                                    payerList : [],
   	                                    allinrate : false,
   	                                    verify:false,
   	                                    tendershare : 0,
   	                                    checktendershare:0,
   	                                    containerType:'',
   	                                    containerTypeBilling:'',
   	                                    subslot : '',
   	                                    teus:0,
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
   	                                $scope.quotation.containerType = $scope.quotations.containerType;
   	                                $scope.quotation.containerTypeBilling = $scope.quotations.containerTypeBilling;
   	                                $scope.quotation.subslot = $scope.quotations.subslot;
   	                                $scope.quotation.teus = $scope.quotations.teus;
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
   	                                $http.get('app/qTariff/handsonData').success(function(datas) {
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

   	            $http.post('app/qTariff/getPayerFromPort', $scope.payerPorts).success(function(payerPortsdata) {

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
   	            voyage : '',
   	            mloCode : '',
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

   	        $scope.getQuotationType();
   	        $scope.getTermsOfShipment();
   	        $http.get('app/commonUtility/getSubslotPayer').success(function(datas) {
   	            $scope.subslotPayer = datas;
   	            }).error(function(datas) {
   	        });
   	        $http.get('app/qTariff/getPayer').success(function(datas) {
   	            $scope.payerList = datas;
   	        }).error(function(data) {

   	        });
   	        $http.get('app/qTariff/getSlot').success(function(datas) {
   	            $scope.slotList = datas.lQuotationBean;
   	        }).error(function(data) {

   	        });

   	        $http.get('app/qTariff/getMloMaster').success(function(datas) {
   	            $scope.mloList = datas.lQuotationBean;
   	        }).error(function(data) {

   	        });

   	        $http.get('app/commonUtility/getSector').success(function(datas) {
   	            $scope.sectorList = datas.commonUtilityBean;
   	        }).error(function(data) {

   	        });
   	        $http.get('app/qTariff/getPayementCenter').success(function(datas) {
   	            $scope.paymentcenter = datas.lQuotationBean;
   	        }).error(function(data) {

   	        });

   	        $http.get('app/TransQuot/getVessel').success(function(datas) {
   	            $scope.vesselList = datas;
   	        }).error(function(data) {

   	        });
   	        $http.get('app/qTariff/handsonData').success(function(datas) {
   	            if (datas.success == true) {

   	                var data = datas.ldata;
   	                $scope.surcharge = data[0].surchargeDefault;
   	                $scope.surchargesData = data[0].surchargeDefault;
   	                $scope.defaultdata = angular.copy($scope.surchargesData);
   	                $scope.container = data[0].container;
   	                $scope.getSurchargeNOTDefault = data[0].surcharge;

   	                $http.get('app/qTariff/getPort').success(function(datas) {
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
   	            $scope.files.push($scope.excelfile);
   	            $scope.quotation.files.push({
   	                filename : $scope.excelfile.name,
   	                filepath : '',
   	                quotation : ''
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
   	                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Tariff";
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
   	                    msg = "Please add QADOH THC charges"
   	                }
   	                if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
   	                    bbovalid = true;
   	                    msg = "Please add SOBBO THC charges"
   	                }
   	                if (row.pol == 'UQR' || row.pod == 'UQR') {
   	                    uqrvalid = true;
   	                    msg = "Please add UQR THC charges"
   	                }
   	                if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
   	                    dohvalid = true;
   	                    msg = "Please add QAHMD THC charges"
   	                }
   	                if (row.pol == 'QAMES' || row.pod == 'QAMES') {
   	                    mesvalid = true;
   	                    msg = "Please add QAMES THC charges"
   	                }
   	                if (row.pol == 'SDPZU' || row.pod == 'SDPZU') {
   	                    sudvalid = true;
   	                    msg = "Please add QAMES THC charges"
   	                }
   	                
   	                if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
   	                    dohvalid = true;
   	                    msg = "Please add CNSHA THC  charges"
   	                }
   	                
   	                if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
   	                    dohvalid = true;
   	                    msg = "Please add CNNGB THC charges"
   	                }
   	                
   	                
   	                if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
   	                    dohvalid = true;
   	                    msg = "Please add CNTAO THC  charges"
   	                }
   	                
   	                if (row.pol == 'IQSS' || row.pod == 'IQSS'  || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
   	                    uqrvalid = true;
   	                    msg = "Please add  THC charges"
   	                }
   	                if (row.pol == 'IQSK' || row.pod == 'IQSK') {
   	                    uqrvalid = true;
   	                    msg = "Please add IQSK THC charges"
   	                }
   	                
   	                if (row.pol == 'ICT' || row.pod == 'ICT') {
   	                    uqrvalid = true;
   	                    msg = "Please add ICT THC charges"
   	                }
   	                
   	                if (row.pol == 'IQSG' || row.pod == 'IQSG') {
   	                    uqrvalid = true;
   	                    msg = "Please add IQSG THC charges"
   	                }
   	                if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
   	                    uqrvalid = true;
   	                    msg = "Please add IQUQC THC charges"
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
   	                
   	                if(!dohvalid){
   	                    
   	                    angular.forEach(gtJSON, function(handson, handId) {
   	                        if (handson.Type == 'OF' && (handson.M20 == undefined || handson.M20 == null || handson.M20 == 0) 
   	                                && (handson.M40 == undefined || handson.M40 == null || handson.M40 == 0) 
   	                                && (handson.M45 == undefined || handson.M45 == null || handson.M45 == 0) 
   	                                && (handson.D20 == undefined || handson.D20 == null || handson.D20 == 0) 
   	                                && (handson.D40 == undefined || handson.D40 == null || handson.D40 == 0) 
   	                                && (handson.D45 == undefined || handson.D45 == null || handson.D45 == 0)
   	                                 ) {
   	                            
   	                            if(($scope.quotation.containerType=='BREAKBULK' || $scope.quotation.containerType=='LUMPSUM')&& (handson.nilvalues == undefined || handson.nilvalues == null || handson.nilvalues == "" || handson.nilvalues == 'null')){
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
   	                logger.logError("Error Please Try Again");
   	            } else {
   	                $scope.quotation.mlo = '';
   	                $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
   	                console.log(quotation);
   	                $scope.quotation.quotationNo = $scope.id
   	                if ($scope.companydetails.text != 'C0001') {
   	                    $http.post('app/qTariff/checkDuplicatMRG', $scope.quotation).success(function(data) {
   	                        $('#quotationsave').attr('disabled', false);
   	                        if (data.success == true) {
   	                                if (data.success == true) {
   	                                    $http.post('app/qTariff/updateQuotation', $scope.quotation).success(function(data) {
   	                                        if (data.success == true) {
   	                                            if ($scope.files.length > 0) {

   	                                                angular.forEach($scope.files, function(files, index) {
   	                                                    var frmData = new FormData();
   	                                                    frmData.append("file", files);
   	                                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
   	                                                    $.ajax({
   	                                                        type : "POST",
   	                                                        url : "app/qTariff/saveuploadfile",
   	                                                        data : frmData,
   	                                                        contentType : false,
   	                                                        processData : false,
   	                                                        success : function(result) {
   	                                                        }
   	                                                    });
   	                                                });

   	                                            }
   	                                            logger.logSuccess("Data Updated Successfully");
   	                                            $location.path('/strtariff/view/' + data.lQuotationBean[0].quotationNo);
   	                                        } else {
   	                                            logger.logError(data.message);
   	                                        }

   	                                    }).error(function(data) {
   	                                        logger.logError("Error Please Try Again");
   	                                    });
   	                                } else {
   	                                    logger.logError("Error Please Try Again");
   	                                }
   	                        
   	                            
   	                           
   	                        } else {
   	                            logger.logError(data.message);
   	                        }
   	                    }).error(function(data) {
   	                        logger.logError("Error Please Try Again");
   	                    });
   	                } else {

   	                            $http.post('app/qTariff/updateQuotation', $scope.quotation).success(function(data) {
   	                                if (data.success == true) {
   	                                    if ($scope.files.length > 0) {

   	                                        angular.forEach($scope.files, function(files, index) {
   	                                            var frmData = new FormData();
   	                                            frmData.append("file", files);
   	                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
   	                                            $.ajax({
   	                                                type : "POST",
   	                                                url : "app/qTariff/saveuploadfile",
   	                                                data : frmData,
   	                                                contentType : false,
   	                                                processData : false,
   	                                                success : function(result) {
   	                                                }
   	                                            });
   	                                        });

   	                                    }
   	                                    logger.logSuccess("Data Updated Successfully");
   	                                    $location.path('/strtariff/view/' + data.lQuotationBean[0].quotationNo);
   	                                } else {
   	                                    logger.logError(data.message);
   	                                }

   	                            }).error(function(data) {
   	                                logger.logError("Error Please Try Again");
   	                            });
   	                
   	                    
   	                   
   	                
   	               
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
   	        $http.get('app/qTariff/handsonData').success(function(datas) {
   	            if (datas.success == true) {
   	                var data = datas.ldata;
   	                $scope.surcharge = data[0].surchargeDefault;
   	                $scope.surchargesData = data[0].surchargeDefault;
   	                $scope.defaultdata = angular.copy($scope.surchargesData);
   	                $scope.container = data[0].container;
   	                $scope.getSurchargeNOTDefault = data[0].surcharge;

   	                $http.get('app/qTariff/getPort').success(function(datas) {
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
   	        $location.path("/strtariff/list");

   	    };
   	    $rootScope.uploadQuotaionFile = function(element) {
   	        $scope.excelfile = element.files[0];
   	        console.log($scope.excelfile);
   	    }

   	    $scope.save = function() {
   	        var quotation = $scope.quotation;
   	        var s1 = "";
   	        var dohvalid = false, uqrvalid = false, bbovalid = false,mtmortingfee=false,phcvalid=false;
   	        $scope.validated = true;
   	        var invalid = false;
   	        var msg = "";
   	        console.log($scope.files);

   	        angular.forEach(quotation.charges[0].chargesDetails, function(row, index) {

   	            angular.forEach(quotation.charges[0].chargesDetails, function(subrow, subindex) {

   	                if (subindex != index) {
   	                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.payer == row.payer && subrow.service == row.service) {
   	                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same Tariff";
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
   	                msg = "Please add QADOH THC  charges"
   	            }
   	            if (row.pol == 'SOBBO' || row.pod == 'SOBBO') {
   	                bbovalid = true;
   	                msg = "Please add SOBBO THC charges"
   	            }
   	            if (row.pol == 'UQR' || row.pod == 'UQR') {
   	                uqrvalid = true;
   	                msg = "Please add UQR THC charges"
   	            }
   	            
   	            if (row.pol == 'QAHMD' || row.pod == 'QAHMD') {
   	                dohvalid = true;
   	                msg = "Please add QAHMD THC charges"
   	            }
   	            
   	            if (row.pol == 'CNSHA' || row.pod == 'CNSHA') {
   	                dohvalid = true;
   	                msg = "Please add CNSHA THC charges"
   	            }
   	            
   	            if (row.pol == 'CNNGB' || row.pod == 'CNNGB') {
   	                dohvalid = true;
   	                msg = "Please add CNNGB THC charges"
   	            }            
   	            
   	            if (row.pol == 'CNTAO' || row.pod == 'CNTAO') {
   	                dohvalid = true;
   	                msg = "Please add THC  charges"
   	            }     
   	            if (row.pol == 'IQSS' || row.pod == 'IQSS' || row.pol == 'IQSJ' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
   	                uqrvalid = true;
   	                msg = "Please add  THC charges"
   	            }
   	            if (row.pol == 'IQSK' || row.pod == 'IQSK') {
   	                uqrvalid = true;
   	                msg = "Please add IQSK THC charges"
   	            }
   	            
   	            if (row.pol == 'ICT' || row.pod == 'ICT') {
   	                uqrvalid = true;
   	                msg = "Please add ICT THC charges"
   	            }
   	            
   	            if (row.pol == 'IQSG' || row.pod == 'IQSG') {
   	                uqrvalid = true;
   	                msg = "Please add IQSG THC charges"
   	            }
   	            if (row.pol == 'IQUQC' || row.pod == 'IQUQC') {
   	                uqrvalid = true;
   	                msg = "Please add IQUQC THC charges"
   	            }
   	            if (row.pol == 'IQSP' || row.pod == 'IQSP') {
   	                uqrvalid = true;
   	                msg = "Please add IQSP THC charges"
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
   	                ||  row.pol == 'ICT' || row.pod == 'ICT' || row.pod == 'IQSJ' || row.pol =='IQIST' || row.pod == 'IQIST') {
   	                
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
   	        if (dohvalid || uqrvalid || bbovalid || mtmortingfee || phcvalid) {
   	            logger.logError(msg)
   	            $('#quotationsave').attr('disabled', false);
   	        } else {

   	            $scope.quotation.dataOfIssue = $filter('date')($scope.quotation.dataOfIssues, 'dd/MM/yyyy');
   	            console.log(quotation);
   	            if ($scope.companydetails.text != 'C0001') {
   	                $http.post('app/qTariff/checkDuplicatMRG', $scope.quotation).success(function(data) {
   	                    $('#quotationsave').attr('disabled', false);
   	                    if (data.success == true) {

   	                                $http.post('app/qTariff/saveMrg', $scope.quotation).success(function(data) {

   	                                if (data.success == true) {

   	                                    if ($scope.files.length > 0) {

   	                                        angular.forEach($scope.files, function(files, index) {
   	                                            var frmData = new FormData();
   	                                            frmData.append("file", files);
   	                                            frmData.append("quotation", data.lQuotationBean[0].quotationNo);
   	                                            $.ajax({
   	                                                type : "POST",
   	                                                url : "app/qTariff/saveuploadfile",
   	                                                data : frmData,
   	                                                contentType : false,
   	                                                processData : false,
   	                                                success : function(result) {
   	                                                }
   	                                            });
   	                                        });

   	                                    }
   	                                    logger.logSuccess("Data Saved Successfully");
   	                                    $location.path('/strtariff/view/' + data.lQuotationBean[0].quotationNo);
   	                                } else {
   	                                    logger.logError(data.message);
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
   	                


   	                

   	                    $('#quotationsave').attr('disabled', false);
   	                        $http.post('app/qTariff/saveMrg', $scope.quotation).success(function(data) {

   	                        if (data.success == true) {

   	                            if ($scope.files.length > 0) {

   	                                angular.forEach($scope.files, function(files, index) {
   	                                    var frmData = new FormData();
   	                                    frmData.append("file", files);
   	                                    frmData.append("quotation", data.lQuotationBean[0].quotationNo);
   	                                    $.ajax({
   	                                        type : "POST",
   	                                        url : "app/qTariff/saveuploadfile",
   	                                        data : frmData,
   	                                        contentType : false,
   	                                        processData : false,
   	                                        success : function(result) {
   	                                        }
   	                                    });
   	                                });

   	                            }
   	                            logger.logSuccess("Data Saved Successfully");
   	                            $location.path('/strtariff/view/' + data.lQuotationBean[0].quotationNo);
   	                        } else {
   	                            logger.logError(data.message);
   	                        }

   	                    }).error(function(data) {
   	                        logger.logError("Error Please Try Again");
   	                    });
   	               
   	            
   	                
   	            
   	               /* $http.post('app/qTariff/saveQuotation', $scope.quotation).success(function(data) {
   	                    $('#quotationsave').attr('disabled', false);
   	                    if (data.success == true) {
   	                        if ($scope.files.length > 0) {

   	                            angular.forEach($scope.files, function(files, index) {
   	                                var frmData = new FormData();
   	                                frmData.append("file", files);
   	                                frmData.append("quotation", data.lQuotationBean[0].quotationNo);
   	                                $.ajax({
   	                                    type : "POST",
   	                                    url : "app/qTariff/saveuploadfile",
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
   	        $http.post('app/qTariff/getPerviousQuotation', payerPorts).success(function(payerPortsdata) {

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
app.controller('mrgtableCtrl', function($scope, $http, $filter, logger,$stateParams,ngDialog) {
	
	$scope.$watchCollection('[mrg.mrgDtl[trIndex].chargeType,mrg.mrgDtl[trIndex].conType,mrg.mrgDtl[trIndex].hazardous]',function(newValue, oldValue) {
	 var k=0;
		if($scope.mrg.mrgDtl[$scope.trIndex].chargeType != null && 
			 $scope.mrg.mrgDtl[$scope.trIndex].conType != null && $scope.mrg.mrgDtl[$scope.trIndex].hazardous != null){
		 
		 for(var i=0; i < $scope.mrg.mrgDtl.length; i++){
				if(i != $scope.trIndex){
					if($scope.mrg.mrgDtl[i].conType != null && 
							$scope.mrg.mrgDtl[i].conType != "" &&
							$scope.mrg.mrgDtl[i].conType != undefined  &&
							$scope.mrg.mrgDtl[i].chargeType != null && 
							$scope.mrg.mrgDtl[i].chargeType != "" &&
							$scope.mrg.mrgDtl[i].chargeType	 != undefined	&& 
							$scope.mrg.mrgDtl[i].hazardous != "" &&
							$scope.mrg.mrgDtl[i].hazardous	 != undefined){
						
						if($scope.mrg.mrgDtl[i].conType ==  $scope.mrg.mrgDtl[$scope.trIndex].conType  
								&& $scope.mrg.mrgDtl[i].chargeType ==  $scope.mrg.mrgDtl[$scope.trIndex].chargeType  
								&& $scope.mrg.mrgDtl[i].hazardous ==  $scope.mrg.mrgDtl[$scope.trIndex].hazardous ){
							$scope.mrg.mrgDtl[$scope.trIndex].conType='';
							 $scope.mrg.mrgDtl[$scope.trIndex].chargeType='';
							k++;
						}
						
					}
					
				}
			 
			}
	 }
		
		if(k > 0){
			 logger.logError("Same container type and charge type not allowed to select!");
		}
	});
	
	
	$scope.$watch('mrg.mrgDtl[trIndex].select', function(newValue, oldValue) {
		if(newValue==false){
		$scope.mrg.checkAll=false;
		}
		else{


		}

		});
	
	$scope.$watch('mrg.mrgFreeDaysDtl[trIndex1].conType', function(newValue, oldValue) {
		var count=0;
		if(newValue != "" && newValue != null && newValue != undefined ){ 
			
			for(var i = 0;i < $scope.mrg.mrgFreeDaysDtl.length;i++){
				if(i != $scope.trIndex1){
                if(newValue == $scope.mrg.mrgFreeDaysDtl[i].conType){
                	count++;	
                	$scope.mrg.mrgFreeDaysDtl[$scope.trIndex1].conType='';
                }					
					
				}
				
			}
			
			
		}
		if(count > 0){
			  logger.logError("Same container type not allowed to select!");
		}
	 

		});
	
	
	$scope.$watchCollection('[mrg.pol,mrg.pol,mrg.mrgDtl[trIndex].chargeType,mrg.mrgDtl[trIndex].conType,mrg.mrgDtl[trIndex].hazardous,mrg.mrgDtl[trIndex].oog]',function(newValue, oldValue) {
	if (newValue[0] != '' && newValue[0] != undefined && newValue[1] != '' && newValue[1] != undefined && newValue[2] != '' && newValue[2] != undefined && newValue[3] != '' && newValue[3] != undefined
			) {
		  
		console.log(newValue[0]);
		console.log(newValue[1]);
		console.log(newValue[2]);
		console.log(newValue[3]);
		console.log(newValue[4]);
		console.log(newValue[5]);
		
		 
		$http.post('app/mrg/getChargeList?pol=' +newValue[0]+ '&pod=' +newValue[1] +'&chargeType=' +newValue[2]+'&conType=' +newValue[3]+'&hazardous=' +newValue[4]+'&oog=' +newValue[5]).success(function(data) {
			
			if(data.length > 0){
				
				
				
				
				
				$scope.bean=data[0];			
				$scope.mrg.mrgDtl[$scope.$parent.$index].mrg = $scope.bean.mrg;
				console.log($scope.mrg.mrgDtl[$scope.$parent.$index].mrg);
				$scope.checkFreedays();
			}else{
				$scope.mrg.mrgDtl[$scope.$parent.$index].mrg = 0;
			}
			
		});
		/*
		
		if($scope.edit == false){
		
		$http.post('app/mrg/getChargeList?pol=' +newValue[0]+ '&pod=' +newValue[1]).success(function(data) {
		  	
			$scope.test=data;
			console.log($scope.test);
			$scope.mrg.mrgDtl = [];
		

			//freight charges
			for(var i=0;i<$scope.test.length;i++){			
				
						
						$scope.max = Math.max.apply(Math, $scope.mrg.mrgDtl.map(function(item) {
							return item.id;
						}));
				
				$scope.max = $scope.max + 1;
				var chargedata = {
					id : $scope.max,
					chargeHeads : '',
					unit : '',
					currency : '',
					qty : '',
					rate : '',
					currencyList : angular.copy($scope.currencylist),
					paymentMethod : '',
					transactionType : '',
					buySell : '',
					note : ''
				};
		
				$scope.mrg.mrgDtl.push(chargedata);
				$scope.mrg.mrgDtl[i].chargeType = $scope.test[i].chargeCode;
				var len = $scope.mrg.mrgDtl.length - 1;
				$timeout(function() {
					hideActivePapers($scope.max + "0", []);
				}, 1000);
				
				
				
				
			}
		});
		
	}
	*/}
	
});


//	$scope.$watch('mrg.mrgDtl[trIndex].chargeType', function(newValue, oldValue) {
//		if($scope.edit==false){
//			if(newValue != null && newValue != undefined && newValue != ""){
//			$http.get('app/mrg/getfreightType?chargeType='+newValue+'&pol='+ $scope.mrg.pol).success(function(datas) {
//				  $scope.mrg.mrgDtl[$scope.$index].localCurrency = datas.localCurrency;
//			
//  
//		
//		}).error(function(data) {
//
//		});
//			}
//		}
//	});

	$scope.$watch('mrg.mrgDtl[trIndex].conType', function(newValue, oldValue) {
		if(newValue!="" && newValue!=undefined){
//			$scope.mrg.mrgFreeDaysDtl=[];
//			$scope.mrg.mrgDtl = $scope.mrg.mrgDtlorigin;
			$scope.containerList = [];
			angular.forEach($scope.mrg.mrgDtldestination, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
				angular.forEach($scope.mrg.mrgDtlorigin, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
				angular.forEach($scope.mrg.mrgDtl, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
			$scope.result = $scope.containerList.filter(function (a) {

				var key = a.conType ;
				if (!this[key]) {
				this[key] = true;
				return true;
				}
				}, Object.create(null));
			
			if($scope.edit==false){
				$scope.mrg.mrgFreeDaysDtl=[];
				
				for(var j=0;j<$scope.result.length;j++){
					if($scope.result[j].conType !=''){
					
						var chargedata = {
				 				conType : $scope.result[j].conType,
				 				polFreeDays : '',
				 				podFreeDays : ''
						};

						$scope.mrg.mrgFreeDaysDtl.push(chargedata);
					}

					
		}
			}else{
				for(var j=0;j<$scope.freedays.length;j++){
//								if($scope.result.conType[j]!= '' || $scope.result[j].conType!= undefined){
									
									var chargedata = {
							 				conType : $scope.freedays[j].conType,
							 				polFreeDays : $scope.freedays[j].polFreeDays,
							 				podFreeDays : $scope.freedays[j].podFreeDays,
									};

//									$scope.mrg.mrgFreeDaysDtl.push(chargedata);
//								}

								
					}
			}
					
				
				
	 
		}
		
		});
	$scope.$watch('mrg.mrgDtlorigin[trIndex].conType', function(newValue, oldValue) {
		if(newValue!="" && newValue!=undefined){
//			$scope.mrg.mrgFreeDaysDtl=[];
//			$scope.mrg.mrgDtl = $scope.mrg.mrgDtlorigin;
			$scope.containerList = [];
			
			angular.forEach($scope.mrg.mrgDtlorigin, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
			angular.forEach($scope.mrg.mrgDtldestination, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
			angular.forEach($scope.mrg.mrgDtl, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
			
			$scope.result = $scope.containerList.filter(function (a) {

				var key = a.conType ;
				if (!this[key]) {
				this[key] = true;
				return true;
				}
				}, Object.create(null));
			
			if($scope.edit==false){
				$scope.mrg.mrgFreeDaysDtl=[];
				
				for(var j=0;j<$scope.result.length;j++){
					if($scope.result[j].conType !=''){
					
						var chargedata = {
				 				conType : $scope.result[j].conType,
				 				polFreeDays : '',
				 				podFreeDays : ''
						};

						$scope.mrg.mrgFreeDaysDtl.push(chargedata);
					}

					
		}
			}else{
				for(var j=0;j<$scope.freedays.length;j++){
//								if($scope.result.conType[j]!= '' || $scope.result[j].conType!= undefined){
									
									var chargedata = {
							 				conType : $scope.freedays[j].conType,
							 				polFreeDays : $scope.freedays[j].polFreeDays,
							 				podFreeDays : $scope.freedays[j].podFreeDays,
									};

//									$scope.mrg.mrgFreeDaysDtl.push(chargedata);
//								}

								
					}
			}
					
				
				
	 
		}
		
		});

	$scope.$watch('mrg.mrgDtldestination[trIndex].conType', function(newValue, oldValue) {
		if(newValue!="" && newValue!=undefined){
			$scope.containerList = [];
			angular.forEach($scope.mrg.mrgDtldestination, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
				angular.forEach($scope.mrg.mrgDtlorigin, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
				angular.forEach($scope.mrg.mrgDtl, function(row,index){
				if(row.conType != null && row.conType != "" && row.conType != undefined)
				$scope.containerList.push(row);
			})
			
			
			$scope.result = $scope.containerList.filter(function (a) {

				var key = a.conType ;
				if (!this[key]) {
				this[key] = true;
				return true;
				}
				}, Object.create(null));
			
			if($scope.edit==false){
				$scope.mrg.mrgFreeDaysDtl=[];
				
				for(var j=0;j<$scope.result.length;j++){
					if($scope.result[j].conType !=''){
					
						var chargedata = {
				 				conType : $scope.result[j].conType,
				 				polFreeDays : '',
				 				podFreeDays : ''
						};

						$scope.mrg.mrgFreeDaysDtl.push(chargedata);
					}

					
		}
			}else{
				for(var j=0;j<$scope.freedays.length;j++){
//								if($scope.result.conType[j]!= '' || $scope.result[j].conType!= undefined){
									
									var chargedata = {
							 				conType : $scope.freedays[j].conType,
							 				polFreeDays : $scope.freedays[j].polFreeDays,
							 				podFreeDays : $scope.freedays[j].podFreeDays,
									};

//									$scope.mrg.mrgFreeDaysDtl.push(chargedata);
//								}

								
					}
			}
					
				
				
	 
		}
		
		});
	
	/* $scope.$watch('mrg.mrgDtl[trIndex].transactionType', function(newValue, oldValue) {
		 var id = newValue;
			$http.get('app/seamrg/getServicePartnerListid?id='+ id).success(function(datas) {
				console.log(datas);				
				 $scope.serviceParnrDropList=datas.serviceParnrList;
			  
			}).error(function(data) {

			});
	  });*/
	

//	$scope.mrgrate = function(index, Row,quotation) {
//		
//		var mlo = quotation.customer;
//		var pod = quotation.pod;
//		var pol = quotation.pol;
//		var containerType = Row.conType;
//		
//		 $http.get('app/quotation/getmrgRate?mlo=' +mlo +
//				 '&pod=' + pod +"&pol=" + pol + "&containerType=" + containerType).success(function(data1) {
//					 $scope.mrgRate =data1.quotedRatemrg;
//					   
//					 if(Row.quotedRate > $scope.mrgRate){
//						 $scope.mrg.mrgDtl[index].quotedRate = "";
//						 ngDialog.open({
//		                        template : 'mrgRate',
//		                        scope : $scope
//		                    });	
//					 }	 
//					 
//					 
//		 });
//	}
	
	$scope.closeFileDialog = function(){
		ngDialog.close();
	}
});



app.controller('mrgAlertCtrl', function($scope, $http, $filter, logger,$stateParams,ngDialog) { 
	
	$scope.confirm = function(){
		$http.post('app/mrg/savemrgDtl',$scope.mrg).success(function(datas) {
		
		  if(datas.success==true){	
			  ngDialog.close();    
			  logger.logSuccess("Saved Successfully!!!");
			  $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
		        

		}else{
			  logger.logError(datas.message);
			  ngDialog.close();    
		  }
		}).error(function(data) {
			logger.logError("Please try again");
		});
 
}
	
	$scope.no = function(){
		

		$http.post('app/mrg/saveNewmrg',$scope.mrg).success(function(datas) {
			
			  if(datas.success==true){	
				  ngDialog.close();    
				  logger.logSuccess("Saved Successfully!!!");
				  $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
			        

			}else{
				  logger.logError(datas.message);
			  }
			}).error(function(data) {
				logger.logError("Please try again");
			});
    
	}
});	




app.controller('mrgRejectCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    ;
     
        
        $scope.mrgNew.mrgNo= $scope.mrgNew.mrgNo;  
        $scope.mrgNew.rejectRemarks= '';
 
        $scope.cancel = function() {
            ngDialog.close();    
        };
        
        $scope.rejectQuote = function(mrgNew){

        $http.post('app/mrg/reject',mrgNew).success(function(datas) {
			if(datas.success){
				 ngDialog.close();    
		    logger.logSuccess("Rejected Successfully");
		    ngDialog.close();  
		    //$state.go('app.salesmarketing.mrgApproval.list',{tenantid:$stateParams.tenantid});
		    $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
			}else{
				logger.logError(datas.message);
			}
		}).error(function(datas) {

		});
        }
      
});
app.controller('mrgApprovalCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    ;
     
        
        $scope.mrgNew.mrgNo= $scope.mrgNew.mrgNo;  
        $scope.mrgNew.approveRemarks= '';
 
        $scope.cancel = function() {
            ngDialog.close();    
        };
        
        $scope.approveQuote = function(mrgNew){

        	//approve
  	
        		$http.post('app/mrg/approve',mrgNew).success(function(datas) {
        			if(datas.success){
        		    logger.logSuccess("Approved Successfully!!!");
        		    ngDialog.close();  
        		    //$state.go('app.salesmarketing.mrgApproval.list',{tenantid:$stateParams.tenantid});
        		    $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
        			}else{
        				logger.logError(datas.message);
        			}
        			 
        		
        	
        	}).error(function(datas) {

        	});
        	
        	
        }
});


app.controller('mrgCounterOfferCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,ngDialog) {
    ;
     
        
        $scope.mrgNew.mrgNo= $scope.mrgNew.mrgNo;  
        $scope.mrgNew.approveRemarks= '';
 
        $scope.cancel = function() {
            ngDialog.close();    
        };
        
        $scope.approveQuote = function(mrgNew){

        	//approve
  	
        		$http.post('app/mrg/counterOffer',mrgNew).success(function(datas) {
        			if(datas.success){
        		    logger.logSuccess("Approved Successfully!!!");
        		    ngDialog.close();  
        		    //$state.go('app.salesmarketing.mrgApproval.list',{tenantid:$stateParams.tenantid});
        		    $state.go('app.commercial.mrg.list',{tenantid:$stateParams.tenantid});
        			}else{
        				logger.logError(datas.message);
        			}
        			 
        		
        	
        	}).error(function(datas) {

        	});
        	
        	
        }
      
});

