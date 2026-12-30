'use strict';
app.controller('loadingSummaryAdminDraftctrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, LoadingSummaryErrorService) {

    var stateParams = $stateParams;
    var methodname = $stateParams.method;
    $scope.sailindateNtExist = false;
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.globalLoadingSummary = $stateParams;
    $scope.loadingSummaryAdmin = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : ''
    }
    $scope.loadingSummaryAdminValidate = {
        isAdminUnlock : false,
        isAdminUnlockApprove : false,

    }
    $('#validSailingDate').datetimepicker({
        format : 'DD/MM/YYYY'
    })

    var loadingSummaryDetails = {};
    var globalRowCollection = [];
    $scope.loadingSummaryViewAddData = [];
    $scope.loadingSummaryAdmin.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryAdmin.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryAdmin.pol = $scope.globalLoadingSummary.pol;
    $scope.loadingSummaryAdmin.mloName = $scope.globalLoadingSummary.mloName;

    /**
     * Admin Unlock Details
     */

    $scope.getViewAdminUnlockLoadingSummary = function(loadingSummary) {

        var addModifyloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName':loadingSummary.mloName,

        }
        $http.post('app/loadingSummary/viewAdminUnlockLoadingSummary', addModifyloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                $scope.loadingSummaryAdmin.sailingDate = result.sailingDate;
                $scope.loadingSummaryAdmin.countDays = result.countDays;
                $scope.sailindateNtExist = false;
                if (result.addLoadingSummary.length > 0) {
                    $scope.loadingSummaryViewAddData = result.addLoadingSummary;
                    $scope.globalCheck = true;
                    viewAdminUnlockhandson();
                    $scope.loadingSummaryAdminValidate.isAdminUnlock = true;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }

            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    /**
     * Admin unlock Approve
     */

    $scope.newLoadingSummaryValues = [];
    $scope.getViewAdminUnlockApproveLoadingSummary = function(loadingSummary) {

        var addModifyloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName
        }
        $http.post('app/loadingSummary/viewAdminUnlockApproveLoadingSummary', addModifyloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                $scope.loadingSummaryAdmin.sailingDate = result.sailingDate;
                $scope.loadingSummaryAdmin.countDays = result.countDays;
                if (result.addLoadingSummary.length > 0) {
                    $scope.newLoadingSummaryValues = result.addLoadingSummary;
                    $scope.loadingSummaryViewAdminUnlockApproveData = result.addLoadingSummary;
                    $scope.globalCheck = true;
                    viewAdminUnlockApprovehandson();
                    $scope.loadingSummaryAdminValidate.isAdminUnlockApprove = true;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    /**
     * Values Insert into Draft
     */
    $scope.loadDraftModifyLoadingSummary = function(loadingSummaryAdd, id) {
        var cnfrm1 = true;
        var cnfrm2 = true;
        var message1 = "", message2 = "";
        var count = 0, k = 0;
        var oneDay = 24 * 60 * 60 * 1000;
        var currentDate = new Date();
        var sailingDate = loadingSummaryAdd.sailingDate.substring(0, 10);

        var date = sailingDate.split("/");
        sailingDate = new Date(date[2], date[1] - 1, date[0]);
        var diffBtwndates = Math.round(Math.abs((currentDate.getTime() - sailingDate.getTime()) / (oneDay)));

        angular.forEach(loadingSummaryDetails, function(value, key) {
            if (value.defaultcheckBoxId == true) {
                count = count + 1;
            }
        });
        var cnt = 0, cnt1 = 0;
        if (count > 0) {
            for ( var i = 0; i < count; i++) {
                if (loadingSummaryDetails[i].defaultcheckBoxId) {
                    var oog20 = loadingSummaryDetails[i].oog20;
                    var oog40 = loadingSummaryDetails[i].oog40;
                    var slotLoss = Number(loadingSummaryDetails[i].oog_SLOT_LOSS);
                    var totaloogs = oog20 + oog40;
                    var mlo = loadingSummaryDetails[i].mloName;
                    if (totaloogs > 0 && slotLoss == 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        cnt++;
                        if (message1 == "") {
                            message1 = "Slot loss should be greater than zero for " + mlo;

                        } else {
                            message1 = message1 + "," + mlo;

                        }

                    }
                    if (totaloogs == 0 && slotLoss > 0) {
                        var mlo = loadingSummaryDetails[i].mloName;
                        if (loadingSummaryDetails[i].special != 'DAMAGED UNIT' && loadingSummaryDetails[i].special !='REEFER+OOG') {
                        cnt1++;
                        if (message2 == "") {
                            message2 = "No slot loss should be there when there is no OOG loaded for " + mlo;
                        } else {
                            message2 = message2 + "," + mlo;
                        }
                        }
                    }
                }
            }

            if (cnt > 0) {
                var cnfrm1 = confirm(message1 + ". Do you want to proceed with this loadings ? ");
            }
            if (cnt1 > 0) {
                var cnfrm2 = confirm(message2 + ". Do you want to proceed with this loadings ? ");
            }
            if (Number(diffBtwndates) > 3) {
                var cnfrm = confirm("Sailing Date is lesser than " + diffBtwndates + " days from today. Do you want to proceed with this loadings ? ")
            } else {
                var cnfrm = confirm("Do you want to Add the loadings ? Before going to add Please check the Sailing date")
            }

            if (cnfrm && cnfrm1 && cnfrm2) {
                if (!moment(loadingSummaryAdd.sailingDate, 'DD/MM/YYYY HH:mm', true).isValid()) {
                    logger.logError("Sailing Date format should be DD/MM/YYYY hh:mm");
                }else{
                if (id === 'adminUnlock') {
                    // Administrator Draft Modify
                    var jsonData = {
                        'vessel' : loadingSummaryAdd.vessel,
                        'voyage' : loadingSummaryAdd.voyage,
                        'pol' : loadingSummaryAdd.pol,
                        'rotationNo' : loadingSummaryAdd.rotationNo,
                        'sailingDate' : loadingSummaryAdd.sailingDate,
                        'listLoadingSummary' : loadingSummaryDetails
                    }
                    $http.post('app/loadingSummary/draftModifyLoadingSummary', jsonData).success(function(data) {
                        if (data.success) {
                            logger.logSuccess("Admin Unlocked Successfully!");
                            $state.go('app.operations.loading.loadingsummary');
                        } else {
                            logger.logError(data.errors[0]);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });

                } else if (id === 'adminUnlockApprove') {
                    // Administrator Confirm Modify
                    var jsonData = {
                        'vessel' : loadingSummaryAdd.vessel,
                        'voyage' : loadingSummaryAdd.voyage,
                        'pol' : loadingSummaryAdd.pol,
                        'rotationNo' : loadingSummaryAdd.rotationNo,
                        'sailingDate' : loadingSummaryAdd.sailingDate,
                        'listLoadingSummary' : loadingSummaryDetails
                    }

                    $http.post('app/loadingSummary/adminConfirmModifyLoadingSummary', jsonData).success(function(data) {
                        if (data.success) {
                            logger.logSuccess("Admin Modified Successfully!");
                            $state.go('app.operations.loading.loadingsummary');
                        } else if (!data.success) {
                            logger.logError(data.errors[0]);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                }
                }
            }
        } else {
            logger.logError("Please select record to Update");
        }

    }

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        $state.go("app.operations.loading.loadingsummary");
        ngDialog.close();

    }

    if (methodname === "AdminUnlock") {
        var viewAddLoadingSummaryHandson;
        $scope.getViewAdminUnlockLoadingSummary($scope.globalLoadingSummary);
        $('#validAdminUnlock').show();
        $('#validAdminUnlockApprove').hide();
    }

    if (methodname === "AdminUnlockApprove") {
        var viewAddLoadingSummaryHandson;
        $scope.getViewAdminUnlockApproveLoadingSummary($scope.globalLoadingSummary);
        $('#validAdminUnlock').hide();
        $('#validAdminUnlockApprove').show();
    }

    function viewAdminUnlockhandson() {
        $scope.speedExp = /^[0-9]{1,10}$/;
        $scope.decimalExp = /^[0-9 \.]{1,10}$/;
        var loadDaata = loadDaata = $scope.loadingSummaryViewAddData;
        var container = document.getElementById('loadingSummaryAdminUnlockHandson'), save = $('save');
        viewAddLoadingSummaryHandson = new Handsontable(container, {
            data : loadDaata,
            fixedColumnsLeft : 5,
            manualColumnFreeze : false,
            contextMenu : false,
            nativeScrollbars : true,
            rowHeights : 25,
            formulas : true,
            autoWrapRow: true,
            //colWidths : [ 30, 150, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 55, 90, 90, 100, 100 ],
            colHeaders : [ '', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL','BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : true
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dh40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'im20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'im40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                validator : $scope.decimalExp,
                format : '0.00',
                allowInvalid : false
            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'remarks',
                type : 'text'

            }, {
                data : 'woNumber',
                type : 'text',
            }, {
                data : 'invoiceTo',
                readOnly : true
            }, {
                data : 'imCharge',
                readOnly : true
            }, {
                data : 'shipment',
                type : 'autocomplete',
                strict : false,
                allowInvalid : false,
                source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO", "CY/TK", "TK/CY" ].sort()
            }, {
                data : 'special',
                type : 'autocomplete',
                strict : false,
                allowInvalid : false,
                source : [ "One-Off Rate",  "SPECIAL RATE", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
                "BREAKBULK","VESSEL SKIPPING","OVERWEIGHT UNITS","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS",
                "MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           		"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           		"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()

            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            } ],
            afterChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else if (source === 'edit') {
                    var rownum = change[0][0];
                    var rowObj = loadDaata[rownum];
                    var a = 0;
                    var tw = 0, fw = 0;
                    var M20 = rowObj.m20;
                    var M40 = rowObj.m40;
                    var M45 = rowObj.m45;
                    var D20 = rowObj.d20;
                    var D40 = rowObj.d40;
                    var D45 = rowObj.d45;
                    var R20 = rowObj.r20;
                    var R40 = rowObj.r40;
                    var OOG20 = rowObj.oog20;
                    var OOG40 = rowObj.oog40;
                    var RI20 = rowObj.rI20;
                    var RI40 = rowObj.rI40;
                    var FLEXI20 = rowObj.flexi20;
                    var FLEXI40 = rowObj.flexi40;
                    var imco20 = rowObj.im20;
                    var imco40 = rowObj.im40;
                    var oogSlotLoss = rowObj.oogslotLoss;
                    a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(oogSlotLoss)) ? 0 : parseInt(oogSlotLoss)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 2 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 38, a, 'convert');
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 36, tw, 'convert');
                    fw = 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 1 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 37, fw, 'convert');
                    if (change[0][1] == 'mH40') {
                        var MH40 = rowObj.mH40;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mH40', 0);
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }
                    }
                    if (change[0][1] == 'dh40') {
                        var DH40 = rowObj.dh40;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rH40') {
                        var RH40 = rowObj.rH40;
                        if (RH40 > R40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'rH40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'dI20') {

                        var DI20 = rowObj.dI20;
                        if (DI20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'dI40') {

                        var DI40 = rowObj.dI40;
                        var tD4045 = D40 + D45;
                        if (DI40 > tD4045) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI40', 0);
                            logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }

                    if (change[0][1] == 'dI45') {

                        var DI45 = rowObj.dI45;
                        var tD4545 = D45;
                        if (DI45 > tD4545) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI45', 0);
                            logger.logError("DI45 value should be less than or equal to the D45!");
                        }
                    }

                    if (change[0][1] == 'mI20') {

                        var MI20 = rowObj.mI20;
                        if (MI20 > M20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI20', 0);
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }
                    if (change[0][1] == 'mI40') {

                        var MI40 = rowObj.mI40;
                        if (MI40 > M40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI40', 0);
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'odo20') {

                        var ODO20 = rowObj.odo20;
                        if (ODO20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo20', 0);
                            logger.logError("ODO20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'odo40') {

                        var ODO40 = rowObj.odo40;
                        if (ODO40 > D40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo40', 0);
                            logger.logError("ODO40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'oogi20') {

                        var OOGI20 = rowObj.oogi20;
                        if (OOGI20 > OOG20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                            logger.logError("OOGI20 value should be less than or equal to OOG20!");
                        }
                    }

                    if (change[0][1] == 'oogi40') {

                        var OOGI40 = rowObj.oogi40;
                        if (OOGI40 > OOG40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                            logger.logError("OOGI40 value should be less than or equal to OOG40!");
                        }
                    }

                }
            }

        });

        loadingSummaryDetails = viewAddLoadingSummaryHandson.getData();
    }

    function viewAdminUnlockApprovehandson() {
        $scope.speedExp = /^[0-9]{1,10}$/;
        $scope.decimalExp = /^[0-9 \.]{1,10}$/;
        var loadDaata = $scope.loadingSummaryViewAdminUnlockApproveData;
        var container = document.getElementById('loadingSummaryAdminUnlockApproveHandson'), save = $('save');
        viewAddLoadingSummaryHandson = new Handsontable(container, {
            data : loadDaata,
            fixedColumnsLeft : 5,
            manualColumnFreeze : false,
            contextMenu : false,
            nativeScrollbars : true,
            formulas : true,
            rowHeights : 25,
            autoWrapRow: true,
            //colWidths : [ 30, 150, 70, 70, 70, 70, 70, 70, 70, 40, 40, 40, 40, 40, 40, 40, 40, 50, 50, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 60, 60, 60, 60, 100, 90, 90, 55, 75, 250, 55, 90, 90, 100, 100 ],
            colHeaders : [ '', 'LOADING', 'Cust', 'STACK', 'POL', 'POD', 'FPOD', 'SLOT', 'SUB SLOT', 'M20', 'M40', 'M45', 'D20', 'D40', 'D45', 'R20', 'R40', 'OOG20', '00G40', 'RI20', 'RI40', 'MH40', 'DH40', 'RH40', 'DI20', 'DI40', 'DI45', 'MI20', 'MI40', 'ODO20', 'ODO40', 'OOGI20', 'OOGI40', 'FLEXI-20', 'FLEXI-40', 'IM51-20', 'IM51-40', 'TOTAL 20(s)', 'TOTAL 40(s)', 'TOTAL TEUS', 'WEIGHT', 'SLOT LOSS', 'REMARKS', 'WO', 'INVOICE', 'IM CHARGE', 'SHIPMENT', 'SPECIAL','BILLING TERMS' ],
            columns : [ {
                data : 'defaultcheckBoxId',
                type : 'checkbox',
            }, {
                data : 'loadingId',
                readOnly : true
            }, {
                data : 'mloName',
                readOnly : true
            }, {
                data : 'stack',
                type : 'text',
                readOnly : true
            }, {
                data : 'pol',
                type : 'text',
                readOnly : true
            }, {
                data : 'pod',
                type : 'text',
                readOnly : true
            }, {
                data : 'fpod',
                type : 'text',
                readOnly : true
            }, {
                data : 'slotName',
                type : 'text',
                readOnly : true
            }, {
                data : 'subSlot',
                type : 'text',
                readOnly : true
            }, {
                data : 'm20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'm45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'd45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'r40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oog40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dh40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'rH40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'dI45',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'mI40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'odo40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'oogi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'flexi40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'im20',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'im40',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false

            }, {
                data : 'total20',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'total40',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'totalTues',
                type : 'numeric',
                readOnly : true

            }, {
                data : 'weight',
                type : 'numeric',
                validator : $scope.decimalExp,
                format : '0.00',
                allowInvalid : false
            }, {
                data : 'oogslotLoss',
                type : 'numeric',
                validator : $scope.speedExp,
                allowInvalid : false
            }, {
                data : 'remarks',
                type : 'text'
            }, {
                data : 'woNumber',
                type : 'text',
             }, {
                data : 'invoiceTo',
                readOnly : true
            }, {
                data : 'imCharge',
                readOnly : true
            }, {
                data : 'shipment',
                type : 'autocomplete',
                strict : false,
                allowInvalid : false,
                source : [ "FIFO", "CY/FO", "FI/CY", "FI/HK", "HK/FO", "HK/CY", "CY/HK", "CY/CY", "FI/TK", "TK/FO", "CY/TK", "TK/CY" ].sort()
            }, {
                data : 'special',
                type : 'autocomplete',
                strict : false,
                allowInvalid : false,
                source : [ "One-Off Rate",  "SPECIAL RATE", "Diff Ex.Vsls", "Multi Agent", "Correction Adv.","OT/FR IG", "Accomodation", "Nil Slot Loss", "Direct", "Stack Usage", "Indirect", "ROB", "PRMOC","T/S","LOCAL","MUNTAJAT CARGO / Q TERMINAL",
                "BREAKBULK","VESSEL SKIPPING","OVERWEIGHT UNITS","LPG TANKS","HELIUM TANKS","CAR","FLEXI GENERAL","ANIMAL FEED","MESSAID CARGO","RFDRY","T/S HAZ","JV TBL","IMCO+OOG","IMCO+IG","T/S REEFER","DAMAGED UNIT","OOG SPECIAL","GWADAR","WET BLUE SHIPMENTS",
                "MIXED IMCO","REEFER+OOG","TANK SURCHARGE","PALLET WIDE","QATALUM CARGO","REEFER SPECIAL RATE","T/S ON CUSTOMER ACCOUNT AND T/S CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL CARGO","T/S ON CUSTOMER ACCOUNT AND T/S HAZ CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL HAZ CARGO",
           		"T/S ON CUSTOMER ACCOUNT AND T/S REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND LOCAL REEFER CARGO","T/S ON CUSTOMER ACCOUNT AND T/S FLEXI GENERAL","T/S ON CUSTOMER ACCOUNT AND FLEXI GENERAL","ENTRY AND EXIT SURCHARGE","BITUTAINER","BOROUGE","T/S REEFER AND IMCO",
           		"AGENCY COMM FOR T/S","BUNDLE","LUMPSUM","IKEA BIZ"].sort()
            },{
                data : 'billingTerms',
                type : 'text',
                readOnly : true
            } ],
            afterChange : function(change, source) {
                if (source === 'loadData') {
                    return;
                } else if (source === 'edit') {
                    var rownum = change[0][0];
                    var rowObj = loadDaata[rownum];
                    var a = 0;
                    var tw = 0, fw = 0;
                    var M20 = rowObj.m20;
                    var M40 = rowObj.m40;
                    var M45 = rowObj.m45;
                    var D20 = rowObj.d20;
                    var D40 = rowObj.d40;
                    var D45 = rowObj.d45;
                    var R20 = rowObj.r20;
                    var R40 = rowObj.r40;
                    var OOG20 = rowObj.oog20;
                    var OOG40 = rowObj.oog40;
                    var RI20 = rowObj.rI20;
                    var RI40 = rowObj.rI40;
                    var FLEXI20 = rowObj.flexi20;
                    var FLEXI40 = rowObj.flexi40;
                    var imco20 = rowObj.im20;
                    var imco40 = rowObj.im40;
                    var oogSlotLoss = rowObj.oogslotLoss;
                    a = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 2 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 2 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 2 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 2 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 2 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 2 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 2 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(oogSlotLoss)) ? 0 : parseInt(oogSlotLoss)) + 2 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 2 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 39, a, 'convert');
                    tw = 1 * (isNaN(parseInt(M20)) ? 0 : parseInt(M20)) + 1 * (isNaN(parseInt(D20)) ? 0 : parseInt(D20)) + 1 * (isNaN(parseInt(R20)) ? 0 : parseInt(R20)) + 1 * (isNaN(parseInt(OOG20)) ? 0 : parseInt(OOG20)) + 1 * (isNaN(parseInt(RI20)) ? 0 : parseInt(RI20)) + 1 * (isNaN(parseInt(FLEXI20)) ? 0 : parseInt(FLEXI20)) + 1 * (isNaN(parseInt(imco20)) ? 0 : parseInt(imco20));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 37, tw, 'convert');
                    fw = 1 * (isNaN(parseInt(M40)) ? 0 : parseInt(M40)) + 1 * (isNaN(parseInt(M45)) ? 0 : parseInt(M45)) + 1 * (isNaN(parseInt(D40)) ? 0 : parseInt(D40)) + 1 * (isNaN(parseInt(D45)) ? 0 : parseInt(D45)) + 1 * (isNaN(parseInt(R40)) ? 0 : parseInt(R40)) + 1 * (isNaN(parseInt(OOG40)) ? 0 : parseInt(OOG40)) + 1 * (isNaN(parseInt(RI40)) ? 0 : parseInt(RI40)) + 1 * (isNaN(parseInt(FLEXI40)) ? 0 : parseInt(FLEXI40)) + 1 * (isNaN(parseInt(imco40)) ? 0 : parseInt(imco40));
                    viewAddLoadingSummaryHandson.setDataAtCell(rownum, 38, fw, 'convert');
                    if (change[0][1] == 'mH40') {
                        var MH40 = rowObj.mH40;
                        var tmi40 = M40 + M45;
                        if (MH40 > tmi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mH40', 0);
                            logger.logError("MH40 value should be less than or equal to the sum of M40 and M45!");
                        }
                    }
                    if (change[0][1] == 'dh40') {
                        var DH40 = rowObj.dh40;
                        var tDi40 = D40 + D45;
                        if (DH40 > tDi40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dh40', 0);
                            logger.logError("DH40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }
                    if (change[0][1] == 'rH40') {
                        var RH40 = rowObj.rH40;
                        if (RH40 > R40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'rH40', 0);
                            logger.logError("RH40 value should be less than or equal to R4O!");
                        }
                    }
                    if (change[0][1] == 'dI20') {

                        var DI20 = rowObj.dI20;
                        if (DI20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI20', 0);
                            logger.logError("DI20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'dI40') {
                        var DI40 = rowObj.dI40;
                        var tD4045 = D40 + D45;
                        if (DI40 > tD4045) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI40', 0);
                            logger.logError("DI40 value should be less than or equal to the sum of D40 and D45!");
                        }
                    }

                    if (change[0][1] == 'dI45') {
                        var DI45 = rowObj.dI45;
                        var tD4545 = D45;
                        if (DI45 > tD4545) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'dI45', 0);
                            logger.logError("DI45 value should be less than or equal to the D45!");
                        }
                    }

                    if (change[0][1] == 'mI20') {

                        var MI20 = rowObj.mI20;
                        if (MI20 > M20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI20', 0);
                            logger.logError("MI20 value should be less than or equal to M20!");
                        }
                    }

                    if (change[0][1] == 'mI40') {

                        var MI40 = rowObj.mI40;
                        if (MI40 > M40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'mI40', 0);
                            logger.logError("MI40 value should be less than or equal to M40!");
                        }
                    }

                    if (change[0][1] == 'odo20') {

                        var ODO20 = rowObj.odo20;
                        if (ODO20 > D20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo20', 0);
                            logger.logError("ODO20 value should be less than or equal to D20!");
                        }
                    }

                    if (change[0][1] == 'odo40') {

                        var ODO40 = rowObj.odo40;
                        if (ODO40 > D40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'odo40', 0);
                            logger.logError("ODO40 value should be less than or equal to D40!");
                        }
                    }

                    if (change[0][1] == 'oogi20') {

                        var OOGI20 = rowObj.oogi20;
                        if (OOGI20 > OOG20) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi20', 0);
                            logger.logError("OOGI20 value should be less than or equal to OOG20!");
                        }
                    }

                    if (change[0][1] == 'oogi40') {

                        var OOGI40 = rowObj.oogi40;
                        if (OOGI40 > OOG40) {
                            viewAddLoadingSummaryHandson.setDataAtRowProp(rownum, 'oogi40', 0);
                            logger.logError("OOGI40 value should be less than or equal to OOG40!");
                        }
                    }

                }
            }

        });

        loadingSummaryDetails = viewAddLoadingSummaryHandson.getData();
    }

    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }

    $scope.viewAdminUnlockOldDraft = function(loadingSummaryAdd) {
        $scope.rowCollection = [];

        var url = 'app/loadingSummary/viewAdminUnlockOldDraftLoadingSummary?voyage=' + loadingSummaryAdd.voyage + '&vessel=' + loadingSummaryAdd.vessel + '&pol=' + loadingSummaryAdd.pol+'&mloName='+loadingSummaryAdd.mloName;
        $http.post(url).success(function(data) {
            if (data) {
                if (data.addLoadingSummary.length > 0) {
                    $scope.rowCollection = data.addLoadingSummary;
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }

                if ($scope.rowCollection.length > 0) {
                    ngDialog.open({
                        template : 'openBtn',
                        scope : $scope,
                        filter : $filter,
                        className : 'ngdialog-theme-plain',
                        showClose : false,
                        closeByDocument : false,
                        closeByEscape : true,
                    });
                } else {
                    logger.log("No Old records To View!");
                }
            } else {
                logger.log("No Old records To View!");
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.closeOldRecordsDialog = function() {
        ngDialog.close();
    };

    $scope.colorHtml = function(index, value) {
        if (index % 2 != 0) {
            if (value[index].m20 != value[index - 1].m20)
                return "draftTable";
        }

    };

    $scope.globalCheckBox1 = function(checkBoxValue) {
        if ((methodname === "AdminUnlock") || (methodname === "AdminUnlockApprove")) {
            var obj = viewAddLoadingSummaryHandson;
        }
        if (!checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
            obj.loadData(loadingSummaryDetails);
        } else if (checkBoxValue) {
            angular.forEach(loadingSummaryDetails, function(value, index) {
                loadingSummaryDetails[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
            obj.loadData(loadingSummaryDetails);
        }
    };

    $scope.printloadingsummary = function(loadingSummary, slotRows, slotSubtotal) {
        var url = 'app/loadingSummary/printApproveLoading/' + $scope.globalLoadingSummary.voyage + '/' + $scope.globalLoadingSummary.pol + '/' + $scope.globalLoadingSummary.pod + '/' + $scope.globalLoadingSummary.slot + '/' + $scope.globalLoadingSummary.stack + '/1';
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

});
app.controller('loadingSummaryCorrectionctrl', function($scope, $timeout,$stateParams, $filter, $rootScope, $http, $location, logger, utilsService,$controller, $state, sharedProperties, $window, ngDialog, LoadingSummaryErrorService) {

    var stateParams = $stateParams;
    var methodname = $stateParams.method;
    $scope.correctionReqButton = false;
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.globalLoadingSummary = $stateParams;
    $scope.loadingSummaryCorrection = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        ind :0
    }

    var loadingSummaryDetails = {};
    var globalRowCollection = [];
    $scope.loadingSummaryViewAddData = [];
    $scope.loadingSummaryCorrection.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryCorrection.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryCorrection.pol = $scope.globalLoadingSummary.pol;
    $scope.loadingSummaryCorrection.mloName = $scope.globalLoadingSummary.mloName;
    $scope.loadingSummaryAdminValidate = {
        isCorrectionAdvice : false,
        isCorrectionApprove : false,

    }
    
    $scope.hansonpayer = [];
    
//    $http.get('booking/request/getPayer').success(function(datas) {
//        $scope.hansonpayer = datas;
//        
//        if ($scope.rowCollectionAdvice && $scope.rowCollectionAdvice.length > 0) {
//            angular.forEach($scope.rowCollectionAdvice, function(row) {
//                row.payerList = $scope.hansonpayer;
//            });
//        }
//        if ($scope.rowCollectionApprove && $scope.rowCollectionApprove.length > 0) {
//            angular.forEach($scope.rowCollectionApprove, function(row) {
//                row.payerList = $scope.hansonpayer;
//            });
//        }
//    }).error(function(err) {
//        console.error("Error fetching payers: ", err);
//    });
    
    $http.get('app/commonUtility/getPayerList').success(function(datas) {
        $scope.hansonpayer = datas;
        
        if ($scope.rowCollectionAdvice && $scope.rowCollectionAdvice.length > 0) {
            angular.forEach($scope.rowCollectionAdvice, function(row) {
                row.payerList = $scope.hansonpayer;
            });
        }
        if ($scope.rowCollectionApprove && $scope.rowCollectionApprove.length > 0) {
            angular.forEach($scope.rowCollectionApprove, function(row) {
                row.payerList = $scope.hansonpayer;
            });
        }
    }).error(function(err) {
        console.error("Error fetching payer list : ", err);
    });
 
 
//    $scope.cleardata=function(id){
//        $timeout(function() {
//            $("#"+id).multiselect('deselectAll', false);
//            $("#"+id).multiselect('updateButtonText');
//            $("#"+id).multiselect('rebuild');
//        
//        }, 2, false);
//    }
//    $scope.generateSel=function(id){
//        $("#"+id).multiselect({
//            maxHeight: 200,   
//            includeSelectAllOption: true,
//            disableIfEmpty: true,
//            enableCaseInsensitiveFiltering: true,
//            onDropdownHide: function (event) {
//                
//            }
//          });
//    }
    $scope.getViewCorrectionAdvice = function(loadingSummary) {

        var addloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'methodName' : 'CorrectionAdvice',
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
        }
        $http.post('app/loadingSummary/correctionAdviceLoad', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
               if (result.alLoadingSummaryCorrectionBeansBean.length > 0) {
                   console.log('resuilt data for correc.-' );
                   console.log(result.alLoadingSummaryCorrectionBeansBean);
                    $scope.loadingSummaryCorrection.sailingDate = result.sailingDate;
                    $scope.vesselName=result.vesselName;
                    $scope.loadingSummaryAdminValidate.isCorrectionAdvice = true;
                    $scope.globalCheck = false;
                    globalRowCollection = result.alLoadingSummaryCorrectionBeansBean;
                    
                    angular.forEach(globalRowCollection, function(row) {
                        row.payerList = $scope.hansonpayer;
                    });
                    
                    $scope.rowCollectionAdvice = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.companyCode=result.companyCode;
                    
//                    $timeout(function() {
//                     angular.forEach($scope.rowCollectionAdvice, function(row, index) {
//                            $scope.generateSel("stack_id"+index);
//                            $scope.cleardata("stack_id"+index);
//                        });
//                       
//                    }, 1000);
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                    $scope.openErrorDialog($scope.errorValue);
                }
               if($scope.loadingSummaryCorrection.pol.indexOf('JEA')==-1 && $scope.companyCode=='C0001'){
                   for(var i =0;i<$scope.rowCollectionAdvice.length>0;i++){
                       $scope.rowCollectionAdvice[i].department='DP002';
                     //  $scope.rowCollectionAdvice[i].isDisabled=true;
                   } 
               }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.getViewCorrectionApprove = function(loadingSummary) {
        var addloadingSummaryData = {
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
            'methodName' : 'CorrectionApprove',
        }
        $http.post('app/loadingSummary/correctionApproveLoad', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                if (result.alLoadingSummaryCorrectionBeansBean.length > 0) {
                    $scope.loadingSummaryAdminValidate.isCorrectionApprove = true;
                    $scope.globalCheck = false;
                    // Tag every row with its action-type capability based on (status, correctionInv).
                    // Button gating now derives entirely from per-row capabilities + the current
                    // selection; the legacy whole-result partialApprove/finalApprpve flags are
                    // no longer used to enable/disable the buttons.
                    angular.forEach(result.alLoadingSummaryCorrectionBeansBean, function(row) {
                        $scope.tagRowCapability(row);
                        row.payerList = $scope.hansonpayer;
                    });
                    globalRowCollection = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.rowCollectionApprove = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.recomputeApprovalButtons();
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('RecordsEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    /**
     * Per-row action-type capability for the approval grid.
     *   status='W' + has invoice  -> Approve (Partial / L1)
     *   status='W' + no invoice   -> Final Approve (single-level pre-invoicing)
     *   status='PA'               -> Final Approve (L2)
     */
    $scope.tagRowCapability = function(row) {
        var hasInv = (row.correctionInv && row.correctionInv !== '') ||
                     (row.phcInvoiceNo && row.phcInvoiceNo !== '');
        if (row.status === 'PA') {
            row.canApprove = false;
            row.canFinalApprove = true;
        } else if (row.status === 'W' && hasInv) {
            row.canApprove = true;
            row.canFinalApprove = false;
        } else if (row.status === 'W' && !hasInv) {
            row.canApprove = false;
            row.canFinalApprove = true;
        } else {
            row.canApprove = false;
            row.canFinalApprove = false;
        }
    };

    /**
     * Recompute form-level button enable state from currently-selected rows.
     * Approve enabled iff every selected row has canApprove. Final Approve
     * enabled iff every selected row has canFinalApprove. Mixed selection /
     * none selected -> both disabled. Auto-deselect-on-conflict in
     * globalCheckBox1 prevents mixed selections in the first place.
     */
    $scope.recomputeApprovalButtons = function() {
        var rows = $scope.rowCollectionApprove || [];
        var selected = [];
        for (var i = 0; i < rows.length; i++) {
            if (rows[i].defaultcheckBoxId) { selected.push(rows[i]); }
        }
        if (selected.length === 0) {
            $scope.isPApprove = false;
            $scope.isFApprove = false;
            return;
        }
        var allCanP = true, allCanF = true;
        for (var j = 0; j < selected.length; j++) {
            if (!selected[j].canApprove) { allCanP = false; }
            if (!selected[j].canFinalApprove) { allCanF = false; }
        }
        $scope.isPApprove = allCanP;
        $scope.isFApprove = allCanF;
    };

    if (methodname === "correctionAdvice") {
        $scope.getViewCorrectionAdvice($scope.globalLoadingSummary);

    }

    if (methodname === "cA") {
        $scope.getViewCorrectionApprove($scope.globalLoadingSummary);

    }
    $scope.loadcorrectionAdvice = function(loadingSummaryCorrection) {
        var correctionList=[];
        correctionList=$filter('filter')(globalRowCollection,{
            defaultcheckBoxId:true,
        },true);
        $scope.isPApprove=false;
        if (correctionList.length > 0) {
			if ($scope.files.length > 0) {
//            var jsonData = {
//                'vessel' : loadingSummaryCorrection.vessel,
//                'voyage' : loadingSummaryCorrection.voyage,
//                'pol' : loadingSummaryCorrection.pol,
//                'rotationNo' : loadingSummaryCorrection.rotationNo,
//                'sailingDate' : loadingSummaryCorrection.sailingDate,
//                'listLoadingSummaryCorrectionBean' : correctionList,
//                'companyCode':$scope.companyCode
//            }
				
				var cleanCorrectionList = angular.copy(correctionList);
                angular.forEach(cleanCorrectionList, function(row) {
                    delete row.payerList; 
                    if (row.subCorrectionReqList && row.subCorrectionReqList.length > 0) {
                        angular.forEach(row.subCorrectionReqList, function(subRow) {
                            delete subRow.payerList;
                        });
                    }
                });

                var jsonData = {
                    'vessel' : loadingSummaryCorrection.vessel,
                    'voyage' : loadingSummaryCorrection.voyage,
                    'pol' : loadingSummaryCorrection.pol,
                    'rotationNo' : loadingSummaryCorrection.rotationNo,
                    'sailingDate' : loadingSummaryCorrection.sailingDate,
                    'listLoadingSummaryCorrectionBean' : cleanCorrectionList, // passing sanitized list
                    'companyCode':$scope.companyCode
                }
            if($scope.correctionReqButton ==false){
                $scope.correctionReqButton =true;
                $http.post('app/loadingSummary/insertcorrectionAdvice', jsonData).success(function(data) {
                $scope.isPApprove=true;
					if (data.success) {
						var cId = '';
						if ($scope.files.length > 0) {
								angular.forEach($scope.files, function(files, index) {
									if (index % 2 === 0) {
										var ind = parseInt(index)+1;
										
										for(var i=0;i<data.correctionIds.length;i++){

											var split = data.correctionIds[i].split('-');
											
											if (split[0] == $scope.files[ind]) {
												cId = split[1];
												break;
											}	
											
										}
										
									var frmData = new FormData();
									frmData.append("file", files);
									frmData.append("crId", cId);
									$.ajax({
										type: "POST",
										url: "app/loadingSummary/saveuploadfile",
										data: frmData,
										contentType: false,
										processData: false,
										success: function(result) {
										}
									});
									}
								});

						}

                    logger.logSuccess("Correction Requested Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError(data.errors[0]);
                    $scope.correctionReqButton =false;
                }
            }).error(function(data) {
                $scope.isPApprove=true;
                console.log("data" + data);
            });
            }else{
                logger.logError("Request already in progress.Please wait!");
            }
        } else {
            $scope.isPApprove=true;
				logger.logError("Please attach a file For Requesting the Correction");

			}
		} else {
			$scope.isPApprove = true;
            logger.logError("Please select record to Request For Correction");

        }
    }

    $scope.loadcorrectionApprove = function(loadingSummaryCorrection) {
        // Disable both buttons in-flight to prevent double-submit; on completion
        // (success or error) recompute from the per-row capabilities + selection.
        $scope.isFApprove=false;
        $scope.isPApprove=false;
        var count = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true
        }, true);

        if (count.length > 0) {
//            var jsonData = {
//                'voyage' : loadingSummaryCorrection.voyage,
//                'listLoadingSummaryCorrectionBean' : count
//            }
        	
        	var cleanCount = angular.copy(count);
            angular.forEach(cleanCount, function(row) {
                delete row.payerList;
                if (row.subCorrectionReqList && row.subCorrectionReqList.length > 0) {
                    angular.forEach(row.subCorrectionReqList, function(subRow) {
                        delete subRow.payerList;
                    });
                }
            });

            var jsonData = {
                'voyage' : loadingSummaryCorrection.voyage,
                'listLoadingSummaryCorrectionBean' : cleanCount
            }
       	
            $http.post('app/loadingSummary/updatecorrectionAdvice', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Correction Approved Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    $scope.recomputeApprovalButtons();
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                $scope.recomputeApprovalButtons();
                console.log("data" + data);
            });
        } else {
            $scope.recomputeApprovalButtons();
            logger.logError("Please select record to Correction Approve");
        }
    }

    $scope.loadPreCorrectionApprove = function(loadingSummaryCorrection) {
        var count = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true
        }, true);
        $scope.isPApprove=false;
        $scope.isFApprove=false;
        if (count.length > 0) {
//            var jsonData = {
//                'voyage' : loadingSummaryCorrection.voyage,
//                'listLoadingSummaryCorrectionBean' : count
//            }
        	var cleanCount = angular.copy(count);
            angular.forEach(cleanCount, function(row) {
                delete row.payerList;
                if (row.subCorrectionReqList && row.subCorrectionReqList.length > 0) {
                    angular.forEach(row.subCorrectionReqList, function(subRow) {
                        delete subRow.payerList;
                    });
                }
            });

            var jsonData = {
                'voyage' : loadingSummaryCorrection.voyage,
                'listLoadingSummaryCorrectionBean' : cleanCount
            }
        	
            $http.post('app/loadingSummary/updateprecorrection', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Correction Approved Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    $scope.recomputeApprovalButtons();
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                $scope.recomputeApprovalButtons();
                console.log("data" + data);
            });
        } else {
            $scope.recomputeApprovalButtons();
            logger.logError("Please select record to Correction Approve");

        }
    }
    
    $scope.deletecorrectionApprove = function() {
        var delCorrectionList =[];
        delCorrectionList = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true,
            reference :'C'
        },true);
        if (delCorrectionList.length > 0) {
            var jsonData = {
                'listLoadingSummaryCorrectionBean' : delCorrectionList
            }
            $http.post('app/loadingSummary/rejectcorrectionAdvice', jsonData).success(function(data) {
                if (data) {
                    logger.logSuccess("Rejected Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError("Data Not Rejected.Contact Administrator");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else {
            logger.logError("Please select record to Reject");

        }
    }

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        $state.go("app.operations.loading.loadingsummary");
        ngDialog.close();
    }

    $scope.globalCheckBox = function(checkBoxValue) {
        if (!checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
        } else if (checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
        }
        // Refresh approval-screen button state on select-all toggle (no-op in
        // controllers where recomputeApprovalButtons isn't defined).
        if ($scope.recomputeApprovalButtons) { $scope.recomputeApprovalButtons(); }
    };

    $scope.globalCheckBox1 = function(checkBoxValue, id, correctionid,correctionDtlId) {
        if (id == 0) {
            if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionAdvice, function(value, index) {
                    if(value.loadingId === correctionid ){
                        $scope.rowCollectionAdvice[index].defaultcheckBoxId = false;
                        $scope.globalCheck = false;
                    }
                });
            } else if (checkBoxValue) {
                angular.forEach($scope.rowCollectionAdvice, function(value, index) {
                    if(value.loadingId === correctionid ){
                        $scope.rowCollectionAdvice[index].defaultcheckBoxId = true;
                        $scope.globalCheck = true;
                    }
                });
            }
        } else if (id == 1) {
            if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                         $scope.globalCheck = false;
                    }

                });
            } else if (checkBoxValue) {
                // Auto-deselect-on-conflict: when the row being selected has a
                // different action-type (Approve vs Final Approve) than rows
                // already ticked, clear the prior selection first so the user
                // operates on a homogeneous batch. Required by the new approval
                // flow. (No-op in controllers where rows aren't tagged with
                // canApprove/canFinalApprove, preserving legacy behaviour.)
                var clickedType = null;
                angular.forEach($scope.rowCollectionApprove, function(value) {
                    if (clickedType === null && value.correctionId === correctionid) {
                        if (value.canApprove) { clickedType = 'PARTIAL'; }
                        else if (value.canFinalApprove) { clickedType = 'FINAL'; }
                    }
                });
                if (clickedType !== null) {
                    angular.forEach($scope.rowCollectionApprove, function(value, index) {
                        if (value.correctionId !== correctionid && value.defaultcheckBoxId) {
                            var existingType = value.canApprove ? 'PARTIAL'
                                              : (value.canFinalApprove ? 'FINAL' : null);
                            if (existingType !== clickedType) {
                                $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                            }
                        }
                    });
                }
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = true;
                         $scope.globalCheck = true;
                    }

                });
            }
            // Refresh button enable/disable for the new selection set (no-op
            // when this controller doesn't define recomputeApprovalButtons).
            if ($scope.recomputeApprovalButtons) { $scope.recomputeApprovalButtons(); }
            /*if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid && (value.correctionReqDtlId === correctionDtlId || value.correctionReqDtlId === "0")) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                         $scope.globalCheck = false;
                    }

                });
            } else if (checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid && (value.correctionReqDtlId === correctionDtlId  || value.correctionReqDtlId === "0")) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = true;
                         $scope.globalCheck = true;
                    }

                });
            }*/
        }

    };

    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    
    
    $scope.tempObj = {
            defaultcheckBoxId:true,loadingId : '',mlo:'',pol:'',pod:'',
            fpod:'',slotId:'',subSlotId:'',stack:'',m20:0,m40:0,m45:0,   
            d20:0, d40:0,d45:0,r20:0,r40:0,oog20:0,oog40:0,rI20:0,rI40:0, 
            flexi20:0,flexi40:0,im20:0,im40:0,oogslotLoss:0,weight:0,mH40:0, 
            dh40:0, rH40:0,dI20:0,dI40:0,dI45:0,mI20:0,mI40:0,odo20:0,odo40:0, 
            oogi20:0, oogi40:0,woNumber:'',special:'Correction Adv.',billingTerms:'',
            shipment:'',correctionremarks:'',mloList : [],polList : [],podList : [],fpodList : [],slotList : [],
            subSlotList :[],stackList :[],specialList :[],billingTermsList :[],shipmentList:[],correctionReason:''
    }
    
    $scope.loadSubList=function(rowIndex){
        $scope.tempCorrectionObj=angular.copy($scope.tempObj);
        var rowObj=angular.copy($scope.rowCollectionAdvice[rowIndex]);
        $scope.tempCorrectionObj.loadingId=rowObj.loadingId;
        $scope.tempCorrectionObj.pol=rowObj.pol;
        $scope.tempCorrectionObj.pod=rowObj.pod;
        $scope.tempCorrectionObj.fpod=rowObj.fpod;
        $scope.tempCorrectionObj.slotId=rowObj.slotId;
        $scope.tempCorrectionObj.subSlotId=rowObj.subSlotId;
        $scope.tempCorrectionObj.mloList=rowObj.mloList;
        $scope.tempCorrectionObj.polList=rowObj.polList;
        $scope.tempCorrectionObj.podList=rowObj.podList;
        $scope.tempCorrectionObj.fpodList=rowObj.fpodList;
        $scope.tempCorrectionObj.slotList=rowObj.slotList;
        $scope.tempCorrectionObj.subSlotList=rowObj.subSlotList;
        $scope.tempCorrectionObj.stackList=rowObj.stackList;
        $scope.tempCorrectionObj.billingTermsList=rowObj.billingTermsList;
        $scope.tempCorrectionObj.shipmentList=rowObj.shipmentList;
        $scope.tempCorrectionObj.specialList =rowObj.specialList;
        $scope.tempCorrectionObj.payerList = rowObj.payerList && rowObj.payerList.length > 0 ? rowObj.payerList : $scope.hansonpayer;
        $scope.rowCollectionAdvice[rowIndex].subCorrectionReqList.push($scope.tempCorrectionObj);
    };
    $scope.deleteSubList=function(rowIndex,subrowIndex){
        $scope.rowCollectionAdvice[rowIndex].subCorrectionReqList.splice(subrowIndex,1);
    };
    
    // Department dropdown for the request grid: limited to the four heads
    // (Trade / Pricing / Finance / Operations) per the new approval flow.
    $scope.departmentList=[
      {
            id : 'DP015',
            text :'Trade'
    },{
            id : 'DP013',
            text :'Pricing'
    },{
            id : 'DP011',
            text :'Finance'
    },{
            id : 'DP002',
            text :'Operation'
    }
    ];

    // Department dropdown shown to the L1 (Finance) approver on the approval grid
    // so they can capture/change the L2 dept at partial-approve time. Same four
    // values as the request-side list.
    $scope.approvalDepartmentList = $scope.departmentList;

    $scope.deptLabel = function(code) {
        if (!code) { return '-'; }
        for (var i = 0; i < $scope.departmentList.length; i++) {
            if ($scope.departmentList[i].id === code) {
                return $scope.departmentList[i].text;
            }
        }
        return code;
    };

    $scope.isInvoicePresent = function(obj) {
        if ((obj.correctionInv && obj.correctionInv !== '') ||
            (obj.phcInvoiceNo && obj.phcInvoiceNo !== '')) {

            obj.department = 'DP011';
            return true;
        }
        return false;
    };
    
    
    $scope.files = [];		
	$scope.fileUpload = function(index) {
		
		$scope.loadingSummaryCorrection.ind = index;
		
            ngDialog.open({
                scope : $scope,
                template : 'file_upload',
                controller : $controller('mloWiseListDetails', {
                    $stateParams :$stateParams,
                    $scope : $scope, $rootScope :$rootScope, $http:$http, $location:$location,
                    logger:logger, utilsService:utilsService, $state:$state, $window:$window
                }),
                showClose : true,
                closeByDocument : false,
                closeByEscape : true
            });
             
    }    
    
});
app.controller('mloWiseListDetails', function($scope, $http, $filter, logger,mloPayerList,$compile,ngDialog,$injector,sharedProperties,toaster, $rootScope,$controller,$window) {
    /*$scope.$watch('rowCollectionAdvice[tIndex].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue !==oldValue ) {
            mloPayerList.payerList(newValue).then(function(result) {
                $scope.rowCollectionAdvice[$scope.$index].payerList=result.data;
            });
        };
    });*/
	
	
	// NOTE: the request-grid 'B' rows already arrive with a correct
	// {id: payer_code, text: payer_short_name} payerList set server-side by
	// getMloPayerList (LoadingSummaryDAOimpl). The old $scope.init() here used
	// to overwrite it with a shortname-only global list, which caused
	// invoice_to to be saved as the payer shortname. That overwrite is removed.
	// The $watch below only re-fetches (via the corrected mloPayerList
	// endpoint) when the user actually changes the MLO on a row.
	$scope.$watch('rowCollectionAdvice[tIndex].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue !== oldValue) {
            var pol, pod, loadingId;
            pol = $scope.rowCollectionAdvice[$scope.$index].pol;
            pod = $scope.rowCollectionAdvice[$scope.$index].pod;
            loadingId = $scope.rowCollectionAdvice[$scope.$index].loadingId;
            mloPayerList.payerListNew(newValue, pol, pod, loadingId).then(function(result) {
                $scope.rowCollectionAdvice[$scope.$index].payerList = result.data;
            });
        };
    });
	
	
//	$scope.$watch('rowCollectionAdvice[tIndex].pod', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined && newValue !==oldValue ) {
//			var mlo, pol, loadingId;
//            mlo = $scope.rowCollectionAdvice[$scope.$index].mlo;
//            pol = $scope.rowCollectionAdvice[$scope.$index].pol;
//            loadingId = $scope.rowCollectionAdvice[$scope.$index].loadingId;
//            mloPayerList.payerListNew(mlo, pol, newValue, loadingId).then(function(result) {
//                $scope.rowCollectionAdvice[$scope.$index].payerList=result.data;
//            });
//                /*$http.get('app/loadingSummary/mloPayerList?mlo='+newValue).success(function(datas) {
//                    $scope.rowCollectionAdvice[$scope.$index].payerList=datas;
//                    }).error(function(datas) {
//                });*/
//        };
//    });
    
    $scope.addStackCorrReq = function(subIndex,data){
        $scope.callDialog($scope, data,subIndex, $http, ngDialog, logger, $injector, sharedProperties,
                toaster, $rootScope);
//        $('#refB'+subIndex).empty();
//        $('#refB'+subIndex).append($compile('<ui-select multiple ng-model="objLoadingSummary.stack"  ng-property="objLoadingSummary.stack"   search-enabled="searchEnabled"  '+
//                                                                      ' id="stack{{tIndex}}" friendly-name="Stack"   validation="required" theme="select2" name="stack" '+
//                                                                    '  style="width: 300px;"> <ui-select-match  </ui-select-match> <ui-select-choices '+
//                                                                     ' repeat="r.id as r in objLoadingSummary.stackList| filter: $select.search">{{r.id}}  </ui-select-choices> </ui-select>"')($scope));
////        $scope.$apply(); 
    }
    
    $scope.callDialog = function($scope, data,subIndex, $http, ngDialog, logger, $injector, sharedProperties, toaster, $rootScope) {
        ngDialog.open({
            scope : $scope,
            template : 'views/operations/loading/stackSelect',
            controller : $controller('stackSelectCtrl', {
                $scope : $scope,
                data : data,
                subIndex : subIndex,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            className : 'ngdialog-theme-plain',
            showClose : false,
            closeByDocument : false,
            closeByEscape : false,
            preCloseCallback : $scope.getList
        });
    };
    
//    $scope.$watch('rowCollectionAdvice[tIndex].pol', function(newValue, oldValue) {
//        console.log($scope.tIndex);
//        if (newValue != '' && newValue != undefined && newValue !==oldValue && newValue.indexOf('JEA')>=0) {
//            $scope.rowCollectionAdvice[$scope.tIndex-1].department='DP002';
//            $scope.rowCollectionAdvice[$scope.tIndex-1].isDisabled=true;
//        }else{
//            $scope.rowCollectionAdvice[$scope.tIndex-1].isDisabled=false;
//        }
//    });
    
    $scope.$watch('rowCollectionAdvice[tIndex].department', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var loadingId=$scope.rowCollectionAdvice[$scope.$index].loadingId;
            angular.forEach($scope.rowCollectionAdvice, function(value, index) {
                if(value.loadingId === loadingId ){
                    $scope.rowCollectionAdvice[index].department = newValue;
                }
            });
            
        };
    });
    
	$scope.closeDialog = function() {
		$scope.deletefiles($scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].loadingId);
		$scope.excelfile = [];
		ngDialog.close();
	};

	$scope.addDialog = function() {
		ngDialog.close();
	}

     $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }

    $scope.adduploadfiles = function() {
        var obj = []
        
		var blob = $scope.excelfile.slice(0, $scope.excelfile.size, '');
		var newFileName = $scope.excelfile.name.replace(/[#\(\)]/g, "").replace(/\s/g, "");
		$scope.excelfile = new File([blob], newFileName, { type: '' });

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            
            if ($scope.checkundefined($scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist)) {
                $scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist  = [];
            }
            if (!$scope.checkundefined($scope.excelfile)){
                $scope.files.push($scope.excelfile);
                $scope.files.push($scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].loadingId);
                $scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist.push({
                    filename : $scope.excelfile.name,
                    filepath : '',
                   loadingId : $scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].loadingId 
                });
            }

        }

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.deletefiles = function(loadingId) {
        $scope.tempfiles = [];
        
        
		angular.forEach($scope.files, function(row, index) {
			if (loadingId != row) {
				$scope.tempfiles.push(row);
			} else {
				var fileS = $scope.tempfiles.length;
				$scope.tempfiles.splice(fileS - 1,1);
			}

		});
		
        $scope.files = $scope.tempfiles;
       $scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist = [];

    }
  
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        $scope.tempfilename1 = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row.name) {
				$scope.tempfiles.push(row);
			} else {
				$scope.files.splice(index + 1,1);
			}

		});

        angular.forEach($scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        angular.forEach($scope.excelfile, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename1.push(row);
            }

        });
        
        $scope.files = $scope.tempfiles;
        $scope.excelfile = $scope.tempfilename1;
       $scope.rowCollectionAdvice[$scope.loadingSummaryCorrection.ind].filelist = $scope.tempfilename;

    }
    
    
});
app.controller('mloWiseApproListDetails', function($scope, $http, $filter, logger,mloPayerList,$window) {
    /*$scope.$watch('rowCollectionApprove[trIndex].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue !==oldValue ) {
            mloPayerList.payerList(newValue).then(function(result) {
                $scope.rowCollectionApprove[$scope.$index].payerList=result.data;
            });
        };
    });*/
	$scope.$watch('rowCollectionApprove[tIndex].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue !==oldValue ) {
			var pol, pod, loadingId;
            pol = $scope.rowCollectionApprove[$scope.$index].pol;
            pod = $scope.rowCollectionApprove[$scope.$index].pod;
            loadingId = $scope.rowCollectionApprove[$scope.$index].loadingId;
            mloPayerList.payerListNew(newValue, pol, pod, loadingId).then(function(result) {
                $scope.rowCollectionApprove[$scope.$index].payerList=result.data;
            });
                /*$http.get('app/loadingSummary/mloPayerList?mlo='+newValue).success(function(datas) {
                    $scope.rowCollectionAdvice[$scope.$index].payerList=datas;
                    }).error(function(datas) {
                });*/
        };
    });
	$scope.$watch('rowCollectionApprove[tIndex].pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue !==oldValue ) {
			var mlo, pol, loadingId;
            mlo = $scope.rowCollectionApprove[$scope.$index].mlo;
            pol = $scope.rowCollectionApprove[$scope.$index].pol;
            loadingId = $scope.rowCollectionApprove[$scope.$index].loadingId;
            mloPayerList.payerListNew(mlo, pol, newValue, loadingId).then(function(result) {
                $scope.rowCollectionApprove[$scope.$index].payerList=result.data;
            });
                /*$http.get('app/loadingSummary/mloPayerList?mlo='+newValue).success(function(datas) {
                    $scope.rowCollectionAdvice[$scope.$index].payerList=datas;
                    }).error(function(datas) {
                });*/
        };
    });
    
    
   /* $scope.downloadNewFile = function(id) {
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
    }*/
    
	/*$scope.downloadNewFile = function(id, path, filepath, filename) {
		$window.open(path + "/" + filepath + "/" + filename, 'MARSALINER', 'height=700,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
	}*/
      $scope.downloadNewFile = function(id,path,filepath,filename) {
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
    
    
});
app.controller('mloWiseSubListDetails', function($scope, $http, $filter, logger,mloPayerList) {
    var paretIndex=$scope.$parent.$parent.$parent.$parent.tIndex;
    var childIndex=$scope.$parent.$parent.trIndex;
    /*$scope.$watch('rowCollectionAdvice['+paretIndex+'].subCorrectionReqList['+childIndex+'].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue != oldValue ) {
            mloPayerList.payerList(newValue).then(function(result) {
                $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].payerList=result.data;
            });
        };
    });*/
    $scope.$watch('rowCollectionAdvice['+paretIndex+'].subCorrectionReqList['+childIndex+'].mlo', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue != oldValue ) {
			var pol, pod, loadingId;
            pol = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].pol;
            pod = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].pod;
            loadingId = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].loadingId;
            mloPayerList.payerListNew(newValue, pol, pod, loadingId).then(function(result) {
                $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].payerList=result.data;
            });
                /*$http.get('app/loadingSummary/mloPayerList?mlo='+newValue).success(function(datas) {
                    $scope.rowCollectionAdvice[$scope.$index].payerList=datas;
                    }).error(function(datas) {
                });*/
        };
    });
    $scope.$watch('rowCollectionAdvice['+paretIndex+'].subCorrectionReqList['+childIndex+'].pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined && newValue != oldValue ) {
			var mlo, pol, loadingId;
            mlo = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].mlo;
            pol = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].pol;
            loadingId = $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].loadingId;
            mloPayerList.payerListNew(mlo, pol, newValue, loadingId).then(function(result) {
                $scope.rowCollectionAdvice[paretIndex].subCorrectionReqList[childIndex].payerList=result.data;
            });
                /*$http.get('app/loadingSummary/mloPayerList?mlo='+newValue).success(function(datas) {
                    $scope.rowCollectionAdvice[$scope.$index].payerList=datas;
                    }).error(function(datas) {
                });*/
        };
    });
});
app.factory('mloPayerList', function($http, $q) {
    return {
        payerList : function(mloCode) {
            var url = 'app/loadingSummary/mloPayerList?mlo=' + mloCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        payerListNew : function(mloCode, pol, pod, loadingId) {
            // Use the loading-summary payer endpoint. It returns proper
            // {id: payer_code, text: payer_short_name} objects - the same
            // source the approval grid uses server-side via getMloPayerList.
            // The legacy /booking/request/getPayer endpoint returned
            // shortname-only strings, which caused invoice_to to be saved as
            // the shortname instead of the payer code.
            var url = 'app/loadingSummary/mloPayerList?mlo=' + (mloCode || '')
                    + '&pol=' + (pol || '')
                    + '&pod=' + (pod || '')
                    + '&loadingId=' + (loadingId || '');
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }
});
app.controller('stackSelectCtrl', function($scope, data,subIndex,$http, ngDialog, logger,  $injector,
        sharedProperties, toaster, $rootScope,validationService,$timeout) {
//    setTimeout(function(){
//        alert(data.stackList.length);
        $scope.stackList = data.stackList;
//        $timeout(function() {
//            $('#stack').multiselect('deselectAll', false);
//            $('#stack').multiselect('updateButtonText');
//            $("#stack").multiselect('rebuild');
//        }, 500, false);
//    },5000);
    
    console.log($scope.stackList);
    $scope.pop={
            stack : []       
    }
    if(data.stack!=null && data.stack!=undefined && data.stack!=''){
        $scope.pop.stack=data.stack.split(',');    
    }
    
    $scope.cancelPop = function() {
        ngDialog.close();
    };
    
    $scope.updatePop = function(){
        console.log($scope.pop.stack);
        console.log($scope.pop.stack.toString());
        data.stack=$scope.pop.stack.toString();
        $scope.cancelPop();
    }
    
    
});  





app.controller('loadingSummaryCorrectiondisputectrl', function($scope, $timeout,$stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, LoadingSummaryErrorService) {

    var stateParams = $stateParams;
    var methodname = $stateParams.method;
    $scope.correctionReqButton = false;
    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.globalLoadingSummary = $stateParams;
    $scope.loadingSummaryCorrection = {
        vessel : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : ''
    }

    var loadingSummaryDetails = {};
    var globalRowCollection = [];
    $scope.loadingSummaryViewAddData = [];
    $scope.loadingSummaryCorrection.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryCorrection.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryCorrection.pol = $scope.globalLoadingSummary.pol;
    $scope.loadingSummaryAdminValidate = {
        isCorrectionAdvice : false,
        isCorrectionApprove : false,

    }
//    $scope.cleardata=function(id){
//        $timeout(function() {
//            $("#"+id).multiselect('deselectAll', false);
//            $("#"+id).multiselect('updateButtonText');
//            $("#"+id).multiselect('rebuild');
//        
//        }, 2, false);
//    }
//    $scope.generateSel=function(id){
//        $("#"+id).multiselect({
//            maxHeight: 200,   
//            includeSelectAllOption: true,
//            disableIfEmpty: true,
//            enableCaseInsensitiveFiltering: true,
//            onDropdownHide: function (event) {
//                
//            }
//          });
//    }
    $scope.getViewCorrectionAdvice = function(loadingSummary) {

        var addloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'methodName' : 'CorrectionAdvice',
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'invoice':loadingSummary.invoiceno
        }
        $http.post('app/loadingSummary/correctionAdviceLoad1', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
               if (result.alLoadingSummaryCorrectionBeansBean.length > 0) {
                   console.log('resuilt data for correc.-' );
                   console.log(result.alLoadingSummaryCorrectionBeansBean);
                    $scope.loadingSummaryCorrection.sailingDate = result.sailingDate;
                    $scope.vesselName=result.vesselName;
                    $scope.loadingSummaryAdminValidate.isCorrectionAdvice = true;
                    $scope.globalCheck = false;
                    globalRowCollection = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.rowCollectionAdvice = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.companyCode=result.companyCode;
                    
//                    $timeout(function() {
//                     angular.forEach($scope.rowCollectionAdvice, function(row, index) {
//                            $scope.generateSel("stack_id"+index);
//                            $scope.cleardata("stack_id"+index);
//                        });
//                       
//                    }, 1000);
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('listEmpty1');
                    $scope.openErrorDialog($scope.errorValue);
                }
               if($scope.loadingSummaryCorrection.pol.indexOf('JEA')==-1 && $scope.companyCode=='C0001'){
                   for(var i =0;i<$scope.rowCollectionAdvice.length>0;i++){
                       $scope.rowCollectionAdvice[i].department='DP002';
                     //  $scope.rowCollectionAdvice[i].isDisabled=true;
                   } 
               }
            } else if (angular.isDefined($scope.errorCode)) {
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.getViewCorrectionApprove = function(loadingSummary) {
        var addloadingSummaryData = {
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'slot' : loadingSummary.slot,
            'stack' : loadingSummary.stack,
            'mloName' : loadingSummary.mloName,
            
            'methodName' : 'CorrectionApprove',
        }
        $http.post('app/loadingSummary/correctionApproveLoad', addloadingSummaryData).success(function(result) {
            $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
            if (result.success) {
                if (result.alLoadingSummaryCorrectionBeansBean.length > 0) {
                    $scope.loadingSummaryAdminValidate.isCorrectionApprove = true;
                    $scope.globalCheck = false;
                    globalRowCollection = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.rowCollectionApprove = result.alLoadingSummaryCorrectionBeansBean;
                    $scope.isPApprove=result.partialApprove;
                    $scope.isFApprove=result.finalApprpve;
                    $scope.isTmpPApprove=angular.copy(result.partialApprove);
                    $scope.isTmpFApprove=angular.copy(result.finalApprpve);
                } else {
                    $scope.errorValue = LoadingSummaryErrorService.errorName('RecordsEmpty');
                    $scope.openErrorDialog($scope.errorValue);
                }
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    if (methodname === "correctionAdvice") {
        $scope.getViewCorrectionAdvice($scope.globalLoadingSummary);

    }

    if (methodname === "cA") {
        $scope.getViewCorrectionApprove($scope.globalLoadingSummary);

    }
    $scope.loadcorrectionAdvice = function(loadingSummaryCorrection) {
        var correctionList=[];
        correctionList=$filter('filter')(globalRowCollection,{
            defaultcheckBoxId:true,
        },true);
        $scope.isPApprove=false;
        if (correctionList.length > 0) {
            var jsonData = {
                'vessel' : loadingSummaryCorrection.vessel,
                'voyage' : loadingSummaryCorrection.voyage,
                'pol' : loadingSummaryCorrection.pol,
                'rotationNo' : loadingSummaryCorrection.rotationNo,
                'sailingDate' : loadingSummaryCorrection.sailingDate,
                'listLoadingSummaryCorrectionBean' : correctionList,
                'companyCode':$scope.companyCode
            }
            if($scope.correctionReqButton ==false){
                $scope.correctionReqButton =true;
                $http.post('app/loadingSummary/insertcorrectionAdvice', jsonData).success(function(data) {
                $scope.isPApprove=true;
                if (data.success) {
                    logger.logSuccess("Correction Requested Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError(data.errors[0]);
                    $scope.correctionReqButton =false;
                }
            }).error(function(data) {
                $scope.isPApprove=true;
                console.log("data" + data);
            });
            }else{
                logger.logError("Request already in progress.Please wait!");
            }
        } else {
            $scope.isPApprove=true;
            logger.logError("Please select record to Request For Correction");

        }
    }

    $scope.loadcorrectionApprove = function(loadingSummaryCorrection) {
        var count = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true
        }, true);
        $scope.isFApprove=false;
        $scope.isPApprove=false;
        if (count.length > 0) {
            var jsonData = {
                'voyage' : loadingSummaryCorrection.voyage,
                'listLoadingSummaryCorrectionBean' : count
            }
            $http.post('app/loadingSummary/updatecorrectionAdvice', jsonData).success(function(data) {
                $scope.isFApprove=true;
                $scope.isPApprove=$scope.isTmpPApprove;
                if (data.success) {
                    logger.logSuccess("Correction Approved Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    $scope.isFApprove=true;
                    $scope.isPApprove=$scope.isTmpPApprove;
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                $scope.isFApprove=true;
                $scope.isPApprove=$scope.isTmpPApprove;
                console.log("data" + data);
            });
        } else {
            $scope.isFApprove=true;
            $scope.isPApprove=$scope.isTmpPApprove;
            logger.logError("Please select record to Correction Approve");
        }
    }
    
    $scope.loadPreCorrectionApprove = function(loadingSummaryCorrection) {
        var count = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true
        }, true);
        $scope.isPApprove=false;
        $scope.isFApprove=false;
        if (count.length > 0) {
            var jsonData = {
                'voyage' : loadingSummaryCorrection.voyage,
                'listLoadingSummaryCorrectionBean' : count
            }
            $http.post('app/loadingSummary/updateprecorrection', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Correction Approved Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    $scope.isPApprove=true;
                    $scope.isFApprove=$scope.isTmpFApprove;
                    logger.logError(data.errors[0]);
                }
            }).error(function(data) {
                $scope.isPApprove=true;
                $scope.isFApprove=$scope.isTmpFApprove;
                console.log("data" + data);
            });
        } else {
            $scope.isPApprove=true;
            $scope.isFApprove=$scope.isTmpFApprove;
            logger.logError("Please select record to Correction Approve");

        }
    }
    
    $scope.deletecorrectionApprove = function() {
        var delCorrectionList =[];
        delCorrectionList = $filter('filter')($scope.rowCollectionApprove, {
            defaultcheckBoxId : true,
            reference :'C'
        },true);
        if (delCorrectionList.length > 0) {
            var jsonData = {
                'listLoadingSummaryCorrectionBean' : delCorrectionList
            }
            $http.post('app/loadingSummary/rejectcorrectionAdvice', jsonData).success(function(data) {
                if (data) {
                    logger.logSuccess("Rejected Successfully!");
                    $state.go('app.operations.loading.loadingsummary');
                } else {
                    logger.logError("Data Not Rejected.Contact Administrator");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        } else {
            logger.logError("Please select record to Reject");

        }
    }

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        $state.go("app.operations.loading.loadingsummary");
        ngDialog.close();
    }

    $scope.globalCheckBox = function(checkBoxValue) {
        if (!checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = false;
                $scope.globalCheck = false;
            });
        } else if (checkBoxValue) {
            angular.forEach(globalRowCollection, function(value, index) {
                globalRowCollection[index].defaultcheckBoxId = true;
                $scope.globalCheck = true;
            });
        }
        // Refresh approval-screen button state on select-all toggle (no-op in
        // controllers where recomputeApprovalButtons isn't defined).
        if ($scope.recomputeApprovalButtons) { $scope.recomputeApprovalButtons(); }
    };

    $scope.globalCheckBox1 = function(checkBoxValue, id, correctionid,correctionDtlId) {
        if (id == 0) {
            if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionAdvice, function(value, index) {
                    if(value.loadingId === correctionid ){
                        $scope.rowCollectionAdvice[index].defaultcheckBoxId = false;
                        $scope.globalCheck = false;
                    }
                });
            } else if (checkBoxValue) {
                angular.forEach($scope.rowCollectionAdvice, function(value, index) {
                    if(value.loadingId === correctionid ){
                        $scope.rowCollectionAdvice[index].defaultcheckBoxId = true;
                        $scope.globalCheck = true;
                    }
                });
            }
        } else if (id == 1) {
            if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                         $scope.globalCheck = false;
                    }

                });
            } else if (checkBoxValue) {
                // Auto-deselect-on-conflict: when the row being selected has a
                // different action-type (Approve vs Final Approve) than rows
                // already ticked, clear the prior selection first so the user
                // operates on a homogeneous batch. Required by the new approval
                // flow. (No-op in controllers where rows aren't tagged with
                // canApprove/canFinalApprove, preserving legacy behaviour.)
                var clickedType = null;
                angular.forEach($scope.rowCollectionApprove, function(value) {
                    if (clickedType === null && value.correctionId === correctionid) {
                        if (value.canApprove) { clickedType = 'PARTIAL'; }
                        else if (value.canFinalApprove) { clickedType = 'FINAL'; }
                    }
                });
                if (clickedType !== null) {
                    angular.forEach($scope.rowCollectionApprove, function(value, index) {
                        if (value.correctionId !== correctionid && value.defaultcheckBoxId) {
                            var existingType = value.canApprove ? 'PARTIAL'
                                              : (value.canFinalApprove ? 'FINAL' : null);
                            if (existingType !== clickedType) {
                                $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                            }
                        }
                    });
                }
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = true;
                         $scope.globalCheck = true;
                    }

                });
            }
            // Refresh button enable/disable for the new selection set (no-op
            // when this controller doesn't define recomputeApprovalButtons).
            if ($scope.recomputeApprovalButtons) { $scope.recomputeApprovalButtons(); }
            /*if (!checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid && (value.correctionReqDtlId === correctionDtlId || value.correctionReqDtlId === "0")) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = false;
                         $scope.globalCheck = false;
                    }

                });
            } else if (checkBoxValue) {
                angular.forEach($scope.rowCollectionApprove, function(value, index) {
                    if (value.correctionId === correctionid && (value.correctionReqDtlId === correctionDtlId  || value.correctionReqDtlId === "0")) {
                        $scope.rowCollectionApprove[index].defaultcheckBoxId = true;
                         $scope.globalCheck = true;
                    }

                });
            }*/
        }

    };

    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    
    
    $scope.tempObj = {
            defaultcheckBoxId:true,loadingId : '',mlo:'',pol:'',pod:'',
            fpod:'',slotId:'',subSlotId:'',stack:'',m20:0,m40:0,m45:0,   
            d20:0, d40:0,d45:0,r20:0,r40:0,oog20:0,oog40:0,rI20:0,rI40:0, 
            flexi20:0,flexi40:0,im20:0,im40:0,oogslotLoss:0,weight:0,mH40:0, 
            dh40:0, rH40:0,dI20:0,dI40:0,dI45:0,mI20:0,mI40:0,odo20:0,odo40:0, 
            oogi20:0, oogi40:0,woNumber:'',special:'Correction Adv.',billingTerms:'',
            shipment:'',correctionremarks:'',mloList : [],polList : [],podList : [],fpodList : [],slotList : [],
            subSlotList :[],stackList :[],specialList :[],billingTermsList :[],shipmentList:[],correctionReason:''
    }
    
    $scope.loadSubList=function(rowIndex){
        $scope.tempCorrectionObj=angular.copy($scope.tempObj);
        var rowObj=angular.copy($scope.rowCollectionAdvice[rowIndex]);
        $scope.tempCorrectionObj.loadingId=rowObj.loadingId;
        $scope.tempCorrectionObj.pol=rowObj.pol;
        $scope.tempCorrectionObj.pod=rowObj.pod;
        $scope.tempCorrectionObj.fpod=rowObj.fpod;
        $scope.tempCorrectionObj.slotId=rowObj.slotId;
        $scope.tempCorrectionObj.subSlotId=rowObj.subSlotId;
        $scope.tempCorrectionObj.mloList=rowObj.mloList;
        $scope.tempCorrectionObj.polList=rowObj.polList;
        $scope.tempCorrectionObj.podList=rowObj.podList;
        $scope.tempCorrectionObj.fpodList=rowObj.fpodList;
        $scope.tempCorrectionObj.slotList=rowObj.slotList;
        $scope.tempCorrectionObj.subSlotList=rowObj.subSlotList;
        $scope.tempCorrectionObj.stackList=rowObj.stackList;
        $scope.tempCorrectionObj.billingTermsList=rowObj.billingTermsList;
        $scope.tempCorrectionObj.shipmentList=rowObj.shipmentList;
        $scope.tempCorrectionObj.specialList =rowObj.specialList;
        $scope.tempCorrectionObj.payerList =rowObj.payerList;
        $scope.rowCollectionAdvice[rowIndex].subCorrectionReqList.push($scope.tempCorrectionObj);
    };
    $scope.deleteSubList=function(rowIndex,subrowIndex){
        $scope.rowCollectionAdvice[rowIndex].subCorrectionReqList.splice(subrowIndex,1);
    };
    
    $scope.departmentList=[
      {
            id : 'DP003',
            text :'Customer Service'
    },{
            id : 'DP002',
            text :'Operation'
    },{
        id : 'DP013',
        text :'Pricing'
    },{
        id : 'DP015',
        text :'Trade'
    },{
        id : 'DP011',
        text :'Finance'
    }];
    
});