'use strict';
app.controller('loadingSummaryviewctrl', function($scope, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $timeout, $compile, LoadingSummaryErrorService, ngDialog) {

    $scope.globalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : '',
        mloName:'',
    };
    $scope.globalLoadingSummary = $stateParams;
    $scope.slotDetails = false;
    $scope.loadingSummaryView = {
        vessel : '',
        vesselName : '',
        voyage : '',
        pol : '',
        rotationNo : '',
        sailingDate : '',
        pod : '',
        loadingId : '',
        fileName : '',
        email : ''

    };
    $scope.isCollapsed = true;
    $scope.loadingSummaryView.vessel = $scope.globalLoadingSummary.vessel;
    $scope.loadingSummaryView.voyage = $scope.globalLoadingSummary.voyage;
    $scope.loadingSummaryView.pol = $scope.globalLoadingSummary.pol;
    $scope.loadingSummaryView.loadingId = $scope.globalLoadingSummary.loadingId;
    $scope.loadingSummaryView.mloName = $scope.globalLoadingSummary.mloName;
    $scope.slotList = [];

    $scope.Sectorvoyage = function(voyageNo) {
        if (voyageNo != null) {
            $http.post('booking/summary/service', voyageNo).success(function(data) {
                $scope.sectorId = data[0].sectorId;
            }).error(function(data) {
            });
        }

    };
    $scope.Sectorvoyage($scope.globalLoadingSummary.voyage);

	 $scope.selectall = true;
    $scope.selectAll = function(value) {
        for ( var index in $scope.messageHeaderList) {
            console.log($scope.messageHeaderList[index])
            var colum = $scope.messageHeaderList[index];
            if (colum.isDefault == false) {
                if (value == true) {
                    colum.visible = true;
                } else {
                    colum.visible = false;
                }
            }
        }

    }
    
//    $scope.getViewLoadingSummary = function(loadingSummary) {
//
//        var addloadingSummaryData = {
//            'vessel' : loadingSummary.vessel,
//            'voyage' : loadingSummary.voyage,
//            'pol' : loadingSummary.pol,
//            'pod' : loadingSummary.pod,
//            'slot' : loadingSummary.slot,
//            'stack' : loadingSummary.stack,
//            'loadingId' : loadingSummary.loadingId,
//            'mloName' : loadingSummary.mloName,
//        }
//        $scope.messageHeaderList = [];
//        $http.post('app/loadingSummary/viewLoadingSummary', addloadingSummaryData).success(function(result) {
//            if (result.success) {
//                $scope.loadingSummaryView.sailingDate = result.sailingDate;
//                $scope.loadingSummaryView.vessel = result.vessel;
//                $scope.loadingSummaryView.vesselName = result.vesselName;
//                $scope.loadingSummaryView.pol = result.pol;
//                $scope.loadingSummaryView.voyage = result.voyage;
//                $scope.messageHeaderList = result.headerList;
//                $scope.slotList = result.slotList;
//                $scope.masterLoadingSummaryList = result.addLoadingSummary;
//                $scope.createDynamicTableLoadingSummary(result.addLoadingSummary);
//                $scope.loadingSummarySlotTable(result.slotLoadingSummary, result.slotList, result.slotPortLoadingSummary);
//                //$scope.getAllocationTues(result.vessel, $scope.sectorId);
//                $scope.utilizedTues(addloadingSummaryData);
//                $('#finalview').show();
//                $('#printView').hide();
//            } else {
//                $scope.errorValue = LoadingSummaryErrorService.errorName("RecordsEmpty");
//                $scope.openErrorDialog($scope.errorValue);
//            }
//        }).error(function(data) {
//            console.log("data" + data);
//        });
//
//    };
    
    
    $scope.getViewLoadingSummary = function(loadingSummary) {

        $scope.actionFlag = $stateParams.flag; 

        var url = 'app/loadingSummary/viewLoadingSummary';
        var addloadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'pod' : loadingSummary.pod,
            'loadingId' : loadingSummary.loadingId,
            'mloName' : loadingSummary.mloName
        };

        if ($scope.actionFlag === 'H') {
            url = 'btl/Reports/getSpecificLoadingDetails';
        }

        $scope.messageHeaderList = [];
        
        $http.post(url, addloadingSummaryData).success(function(result) {
            if (result.success) {
                $scope.loadingSummaryView.sailingDate = result.sailingDate;
                $scope.loadingSummaryView.vessel = result.vessel;
                $scope.loadingSummaryView.vesselName = result.vesselName;
                $scope.loadingSummaryView.pol = result.pol;
                $scope.loadingSummaryView.voyage = result.voyage;
                
                $scope.messageHeaderList = result.headerList;
                $scope.slotList = result.slotList;
                $scope.masterLoadingSummaryList = result.addLoadingSummary;

                $scope.createDynamicTableLoadingSummary(result.addLoadingSummary);
                
                $scope.loadingSummarySlotTable(result.slotLoadingSummary, result.slotList, result.slotPortLoadingSummary);
                
                $scope.utilizedTues(addloadingSummaryData);

                $('#finalview').show();
                $('#printView').hide();
            } else {
                $scope.errorValue = LoadingSummaryErrorService.errorName("RecordsEmpty");
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("Error fetching loading summary: ", data);
        });
    };

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.operations.loading.loadingsummary");
    }

    $scope.getViewLoadingSummary($scope.globalLoadingSummary);

    $scope.cleartotalLoadingSummary = {
        id : 0,
        m20 : 0,
        m40 : 0,
        m45 : 0,
        d20 : 0,
        d40 : 0,
        d45 : 0,
        r20 : 0,
        r40 : 0,
        oog20 : 0,
        oog40 : 0,
        rI20 : 0,
        rI40 : 0,
        total20 : 0,
        total40 : 0,
        totalTues : 0,
        weight : 0,
        mH40 : 0,
        dh40 : 0,
        rH40 : 0,
        dI20 : 0,
        dI40 : 0,
        dI45 : 0,
        mI20 : 0,
        mI40 : 0,
        odo20 : 0,
        odo40 : 0,
        oogi20 : 0,
        oogi40 : 0,
        flexi20 : 0,
        flexi40 : 0,
        oogslotLoss : 0,
        im20 : 0,
        im40 : 0,
        totalEmpty : 0,
        totalRefer : 0,
        totaloogSlot : 0,
        totalEmptyMoves : 0,
        totalLadenMoves : 0,
        totalMoves : 0,
        stack : '',
        special : '',
        remarks : '',
        fpod : '',
        exvoyage : '',
        billingTerms:'',
        invoiceTo:'',
        bookDetailId:''
    };
    $scope.totalLoadingSummary = {
        id : 0,
        m20 : 0,
        m40 : 0,
        m45 : 0,
        d20 : 0,
        d40 : 0,
        d45 : 0,
        r20 : 0,
        r40 : 0,
        oog20 : 0,
        oog40 : 0,
        rI20 : 0,
        rI40 : 0,
        total20 : 0,
        total40 : 0,
        totalTues : 0,
        weight : 0,
        mH40 : 0,
        dh40 : 0,
        rH40 : 0,
        dI20 : 0,
        dI40 : 0,
        dI45 : 0,
        mI20 : 0,
        mI40 : 0,
        odo20 : 0,
        odo40 : 0,
        oogi20 : 0,
        oogi40 : 0,
        flexi20 : 0,
        flexi40 : 0,
        oogslotLoss : 0,
        im20 : 0,
        im40 : 0,
        totalEmpty : 0,
        totalRefer : 0,
        totaloogSlot : 0,
        totalEmptyMoves : 0,
        totalLadenMoves : 0,
        totalMoves : 0,
        stack : '',
        special : '',
        remarks : '',
        fpod : '',
        exvoyage : '',
        billingTerms:'',
        invoiceTo:''
    };
    $scope.grandtotalLoadingSummary = {
        id : 0,
        m20 : 0,
        m40 : 0,
        m45 : 0,
        d20 : 0,
        d40 : 0,
        d45 : 0,
        r20 : 0,
        r40 : 0,
        oog20 : 0,
        oog40 : 0,
        rI20 : 0,
        rI40 : 0,
        total20 : 0,
        total40 : 0,
        totalTues : 0,
        weight : 0,
        mH40 : 0,
        dh40 : 0,
        rH40 : 0,
        dI20 : 0,
        dI40 : 0,
        dI45 : 0,
        mI20 : 0,
        mI40 : 0,
        odo20 : 0,
        odo40 : 0,
        oogi20 : 0,
        oogi40 : 0,
        flexi : 0,
        flexi20 : 0,
        flexi40 : 0,
        oogslotLoss : 0,
        im20 : 0,
        im40 : 0,
        totalEmpty : 0,
        totalRefer : 0,
        totaloogSlot : 0,
        totalEmptyMoves : 0,
        totalLadenMoves : 0,
        totalMoves : 0,
        stack : '',
        special : '',
        remarks : '',
        fpod : '',
        exvoyage : '',
        billingTerms:'',
        invoiceTo:''
    };
    var shtml = "";
    $scope.createDynamicTableLoadingSummary = function(loadingSummaryListValues) {
        $scope.totalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.grandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for ( var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            var flsFlag = (listValue.approvedBy !== "") ? 'ls_flag_Color' : '';
            if (i == 0) {
                shtml += "<tr class=" + flsFlag + ">"
                for ( var index = 0; index < $scope.messageHeaderList.length; index++) {
                    if ((index >= 6 && index <= 38) || index >= 42) {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;' >" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)}  class='normal' >" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            }

            else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod) {
                        shtml += "<tr class=" + flsFlag + ">"
                        for ( var index = 0; index < $scope.messageHeaderList.length; index++) {
                            if ((index >= 6 && index <= 38) || index >= 42) {
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;' >" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='normal' >" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr class='table_customColors normal' style='color: red;'>" + "<td  colspan=5 >  Total For " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for ( var index = 5; index < $scope.messageHeaderList.length; index++) {

                            if ($scope.messageHeaderList[index].id === "weight") {
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.totalLoadingSummary.weight.toFixed(2) + " </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.totalLoadingSummary[$scope.messageHeaderList[index].id] + " </td>"
                            }
                            /*
                             * shtml += "
                             * <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)}  class='text-right' style='text-align: right;'>" +
                             * $scope.totalLoadingSummary[$scope.messageHeaderList[index].id] + "
                             * </td>"
                             */
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);

                        shtml += "<tr class=" + flsFlag + ">"
                        for ( var index = 0; index < $scope.messageHeaderList.length; index++) {
                            if ((index >= 6 && index <= 38) || index >= 42) {
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;' >" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                            } else {
                                debugger
                                shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='normal'>" + listValue[$scope.messageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";

                    }
                }

            }
            if (i === loadingSummaryListValues.length - 1) {
                shtml += "<tr class='table_customColors normal' style='color: red;'><td  colspan=5 >  Total For " + loadingSummaryListValues[i].pod + "</td>"
                for ( var index = 5; index < $scope.messageHeaderList.length; index++) {
                    if ($scope.messageHeaderList[index].id === "weight") {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.totalLoadingSummary.weight.toFixed(2) + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.totalLoadingSummary[$scope.messageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor normal' style='color: blue;'><td colspan=5 > Grand Total  </td>"
                for ( var index = 5; index < $scope.messageHeaderList.length; index++) {
                    if ($scope.messageHeaderList[index].id === "weight") {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.grandtotalLoadingSummary.weight.toFixed(2) + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!messageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.grandtotalLoadingSummary[$scope.messageHeaderList[index].id] + " </td>"
                    }

                }
                shtml += "</tr>";

            }
        }

        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };

    $scope.totalLoadingSummaryFunction = function(LoadingSummary) {

        $scope.totalLoadingSummary.stack = '';
        $scope.totalLoadingSummary.remarks = ''
        $scope.totalLoadingSummary.fpod = ''
        $scope.totalLoadingSummary.special = '';
        $scope.totalLoadingSummary.exvoyage = '';
        $scope.totalLoadingSummary.m20 += LoadingSummary.m20
        $scope.totalLoadingSummary.m40 += LoadingSummary.m40
        $scope.totalLoadingSummary.m45 += LoadingSummary.m45
        $scope.totalLoadingSummary.d20 += LoadingSummary.d20
        $scope.totalLoadingSummary.d40 += LoadingSummary.d40
        $scope.totalLoadingSummary.d45 += LoadingSummary.d45
        $scope.totalLoadingSummary.r20 += LoadingSummary.r20
        $scope.totalLoadingSummary.r40 += LoadingSummary.r40
        $scope.totalLoadingSummary.oog20 += LoadingSummary.oog20
        $scope.totalLoadingSummary.oog40 += LoadingSummary.oog40
        $scope.totalLoadingSummary.rI20 += LoadingSummary.rI20
        $scope.totalLoadingSummary.rI40 += LoadingSummary.rI40
        $scope.totalLoadingSummary.total20 += LoadingSummary.total20
        $scope.totalLoadingSummary.total40 += LoadingSummary.total40
        $scope.totalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.totalLoadingSummary.weight += LoadingSummary.weight;
        $scope.totalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.totalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.totalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.totalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.totalLoadingSummary.dI40 += LoadingSummary.dI40

        $scope.totalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.totalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.totalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.totalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.totalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.totalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.totalLoadingSummary.oogi40 += LoadingSummary.oogi40

        $scope.totalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.totalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.totalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.totalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.totalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.totalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.totalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.totalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.totalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.totalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.totalLoadingSummary.totalMoves += LoadingSummary.totalMoves
        $scope.totalLoadingSummary.id = 1;
        
        $scope.totalLoadingSummary.invoiceTo = '';

    };

    $scope.grandtotalLoadingSummaryFunction = function(LoadingSummary) {
        $scope.grandtotalLoadingSummary.stack = '';
        $scope.grandtotalLoadingSummary.remarks = ''
        $scope.grandtotalLoadingSummary.fpod = ''
        $scope.grandtotalLoadingSummary.special = '';
        $scope.grandtotalLoadingSummary.exvoyage = '';
        $scope.grandtotalLoadingSummary.m20 += LoadingSummary.m20
        $scope.grandtotalLoadingSummary.m40 += LoadingSummary.m40
        $scope.grandtotalLoadingSummary.m45 += LoadingSummary.m45
        $scope.grandtotalLoadingSummary.d20 += LoadingSummary.d20
        $scope.grandtotalLoadingSummary.d40 += LoadingSummary.d40
        $scope.grandtotalLoadingSummary.d45 += LoadingSummary.d45
        $scope.grandtotalLoadingSummary.r20 += LoadingSummary.r20
        $scope.grandtotalLoadingSummary.r40 += LoadingSummary.r40
        $scope.grandtotalLoadingSummary.oog20 += LoadingSummary.oog20
        $scope.grandtotalLoadingSummary.oog40 += LoadingSummary.oog40
        $scope.grandtotalLoadingSummary.rI20 += LoadingSummary.rI20
        $scope.grandtotalLoadingSummary.rI40 += LoadingSummary.rI40
        $scope.grandtotalLoadingSummary.total20 += LoadingSummary.total20
        $scope.grandtotalLoadingSummary.total40 += LoadingSummary.total40
        $scope.grandtotalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.grandtotalLoadingSummary.weight += LoadingSummary.weight;
        $scope.grandtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.grandtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.grandtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.grandtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.grandtotalLoadingSummary.dI40 += LoadingSummary.dI40

        $scope.grandtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.grandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.grandtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.grandtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.grandtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.grandtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.grandtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

        $scope.grandtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.grandtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.grandtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.grandtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.grandtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.grandtotalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.grandtotalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.grandtotalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.grandtotalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.grandtotalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.grandtotalLoadingSummary.totalMoves += LoadingSummary.totalMoves
        $scope.grandtotalLoadingSummary.id = 1;
        $scope.totalLoadingSummary.invoiceTo = '';

    };

    $scope.rows = [];

    $scope.testObject = {
        pol : '',
        pod : '',
        slotName : '',
        slotList : [],
        finaltotal20 : 0,
        finaltotal40 : 0,
        finaltotaltues : 0,
        finaltotalweight : 0
    }
    $scope.cleartestObject = {
        pol : '',
        pod : '',
        slotName : '',
        slotList : [],
        finaltotal20 : 0,
        finaltotal40 : 0,
        finaltotaltues : 0,
        finaltotalweight : 0
    }
    $scope.loadingSummarySlotTable = function(loadingSummaryslotList, slotList, portlist) {

        var pushObj = createObject(loadingSummaryslotList[0]);
        $scope.globalPushObj = pushObj;
        for ( var portIndex = 0; portIndex < portlist.length; portIndex++) {
            for ( var i = 0; i < loadingSummaryslotList.length; i++) {
                if (portlist[portIndex].pod === loadingSummaryslotList[i].pod) {
                    var obj = $filter('filter')(loadingSummaryslotList, {
                        pol : loadingSummaryslotList[i].pol,
                        pod : loadingSummaryslotList[i].pod
                    });

                    if (obj.length > 1) {

                        $scope.testObject.pol = portlist[portIndex].pol;
                        $scope.testObject.pod = portlist[portIndex].pod;
                        var checkdata = [];
                        for ( var m = 0; m < slotList.length; m++) {
                            var text = "";
                            checkdata.push(text);
                        }
                        for ( var dup = 0; dup < obj.length; dup++) {
                            for ( var m = 0; m < slotList.length; m++) {
                                if (slotList[m].slotName === obj[dup].slotName) {
                                    checkdata[m] = obj[dup];

                                }
                            }
                        }
                        // var pushObj = createObject(checkdata[2]);

                        for ( var m = 0; m < slotList.length; m++) {
                            $scope.testObject.slotName = slotList[m].slotName;
                            if (checkdata[m])
                                $scope.testObject.slotList.push(checkdata[m]);
                            else
                                $scope.testObject.slotList.push($scope.globalPushObj);

                        }
                        $scope.testObject.finaltotal20 = portlist[portIndex].finaltotal20;
                        $scope.testObject.finaltotal40 = portlist[portIndex].finaltota40;
                        $scope.testObject.finaltotaltues = portlist[portIndex].finaltotaltues;
                        $scope.testObject.finaltotalweight = portlist[portIndex].finaltotalweight;
                        $scope.rows.push($scope.testObject);
                        $scope.testObject = angular.copy($scope.cleartestObject);
                        if (obj.length == 1) {
                            i++;
                        } else if (obj.length > 1) {
                            i = i + obj.length;
                        }

                    } else {
                        // var pushObj ;
                        $scope.testObject.pol = portlist[portIndex].pol;
                        $scope.testObject.pod = portlist[portIndex].pod;
                        for ( var m = 0; m < slotList.length; m++) {
                            if (slotList[m].slotName === loadingSummaryslotList[i].slotName) {
                                $scope.testObject.slotName = slotList[m].slotName;
                                $scope.testObject.slotList.push(loadingSummaryslotList[i]);
                            } else {
                                $scope.testObject.slotList.push($scope.globalPushObj);
                            }
                        }
                        $scope.testObject.finaltotal20 = portlist[portIndex].finaltotal20;
                        $scope.testObject.finaltotal40 = portlist[portIndex].finaltota40;
                        $scope.testObject.finaltotaltues = portlist[portIndex].finaltotaltues;
                        $scope.testObject.finaltotalweight = portlist[portIndex].finaltotalweight;
                        $scope.rows.push($scope.testObject);
                        $scope.testObject = angular.copy($scope.cleartestObject);

                    }
                }
            }

        }
        $scope.totalCalculation($scope.rows, portlist);

    }

    function createObject(obj) {
        var newObj = {};
        var keys = Object.keys(obj);
        for ( var i = 0; i < keys.length; i++) {
            keys[i] = keys[i].replace(/"/g, "");
            newObj[keys[i]] = 0;
        }
        return newObj;
    }

    $scope.subTotalRow = {
        pol : '',
        subTotalRowValues : [],
        finalt20 : '',
        finalt40 : '',
        finaltot : '',
        finalweight : '',
    }
    $scope.totalCalculation = function(rowObject, portlist) {
        var newArray = [];
        var ObjArray = [];
        var finalt20 = 0;
        var final40 = 0;
        var finalt = 0;
        var finalw = 0;
        var pol = "";
        for ( var i = 0; i < rowObject.length; i++) {
            newArray = $scope.getCombineObjectmethod(rowObject[i].slotList);
        }
        for ( var indx = 0; indx < portlist.length; indx++) {
            if (portlist[indx].pol != 0 && ObjArray.indexOf(portlist[indx]) == -1) {
                pol = portlist[indx].pol;
                finalt20 += portlist[indx].finaltotal20;
                final40 += portlist[indx].finaltota40;
                finalt += portlist[indx].finaltotaltues;
                finalw += portlist[indx].finaltotalweight;
            }
        }
        $scope.subTotalRow.pol = pol
        $scope.subTotalRow.finalt20 = finalt20
        $scope.subTotalRow.finalt40 = final40
        $scope.subTotalRow.finaltot = finalt
        $scope.subTotalRow.finalweight = finalw.toFixed(2);
        $scope.subTotalRow.subTotalRowValues.push(newArray);
        console.log($scope.subTotalRow)
        $scope.slotDetails = true;

    }
    $scope.cancelloadingsummary = function() {
        $state.go("app.operations.loading.loadingsummary");
    }
    var combineArray = [];
    $scope.getCombineObjectmethod = function(rowObject) {
        console.log(rowObject);
        for ( var i = 0; i < rowObject.length; i++) {
            var obj = {};
            angular.copy(rowObject[i], obj);
            if (obj.slotName != 0 && combineArray.indexOf(obj) == -1) {
                var index = -1;
                if (combineArray.length > 0) {
                    index = getIndexOfSameArrayObjectValue(combineArray, obj);
                }

                if (index > -1) {
                    combineArray[index].total20 = combineArray[index].total20 + obj.total20;
                    combineArray[index].tota40 = combineArray[index].tota40 + obj.tota40;
                    combineArray[index].totaltues = combineArray[index].totaltues + obj.totaltues;
                    var totWei = Number(combineArray[index].totalweight) + Number(obj.totalweight);
                    combineArray[index].totalweight = totWei.toFixed(2);
                } else {
                    var slotIndex = 0;
                    var foundItem = $filter('filter')($scope.slotList, {
                        slotName : obj.slotName
                    }, true)[0];
                    var index = $scope.slotList.indexOf(foundItem);

                    combineArray[index] = obj;
                }
            }
        }
        return combineArray;
    }

    function getIndexOfSameArrayObjectValue(newArray, data) {
        for ( var i = 0; i < newArray.length; i++) {

            if (newArray[i] != undefined) {
                if (newArray[i].slotName === data.slotName) {
                    return i;
                }
            }
        }

    }

    $scope.printloadingsummary = function(loadingSummary, slotRows, slotSubtotal) {
        var divContents = $("#LoadingSummaryDetails").html();
        var divContents1 = $("#LoadingSummaryDetailsforSlot").html();
        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.write('<html><head><style media="print">@page {size: landscape}</style><style>.width_5 {width: 5%; }.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}</style>');
        printWindow.document.write('</head><body><table align=center border=0 cellPadding=0 cellSpacing=0 width="90%"><tr><td><br><br><img border="0" src="/MARSALINER/img/marsalogo.png"> <br> <br><table width=100% border=0 cellspacing=0 cellpadding=0 align=center><tr><td>');
        printWindow.document.write('<table height="50px" border="1" cellpadding="0" cellspacing="0" width=100% ><tbody><tr > <td colspan="30" bgcolor=#ffd06e style="text-align: center;"><span class="bold"><font size="3">LOADING SUMMARY REPORT</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">' + loadingSummary.vessel + '</td><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">' + loadingSummary.voyage + '</td><td colspan="2" class="bold">Pol</td><td colspan="2" class="normal">' + loadingSummary.pol + '</td></tr><tr><td colspan="2" class="bold">Sailing Date</td><td colspan="2" class="normal">' + loadingSummary.sailingDate + '</td> </tr></tbody></table>');
        printWindow.document.write('</br>');
        printWindow.document.write('<table border="0" cellpadding="0" cellspacing="0" width=100% ><tbody><tr><td>');
        printWindow.document.write(divContents);
        printWindow.document.write('</td></tr></tbody></table>');
        printWindow.document.write('</br></br></br>');
        printWindow.document.write(divContents1);

        printWindow.document.write('</body><center> <span class="normal"><font face="arial"> P.O.Box: 23743, Bank Street, Dubai - UnitedArab Emirates<br>Tel.: 3976222 Fax : 3976600 Telex: 46332 SIMA EM e-mail: support@paragondynamics.in</font><span></center></html>');
        printWindow.document.close();
        printWindow.print();
    }

    $scope.Exportloadingsummary = function(loadingSummary, slotRows, slotSubtotal) {
        var exportLoadingSummaryData = {
            'vessel' : loadingSummary.vessel,
            'vesselName' : loadingSummary.vesselName,
            'voyage' : loadingSummary.voyage,
            'pol' : loadingSummary.pol,
            'slot' : $scope.globalLoadingSummary.slot,
            'stack' : $scope.globalLoadingSummary.stack,
            'slotIterateBeanExport' : slotRows,
            'slotSubTotalExport' : slotSubtotal,
            'loadingId' : loadingSummary.loadingId
        }

        $http.post('app/loadingSummary/excelexport', exportLoadingSummaryData).success(function(result) {
            if (result.success) {
                console.log(result.code)
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/' + result.code + '.xlsx" download="LoadingSummary.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');
            } else {
                logger.logError("Error Please Try Again");

            }
        }).error(function(result) {

        });

    }

    // Send Email
    $scope.emailFormat = /^[\W]*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4}[\W]*,{1}[\W]*)*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4})[\W]*$/;
    $scope.sendEmail = function(loadingSummary, slotRows, slotSubtotal) {
        var fileName = "";
        if (!utilsService.isUndefinedOrNull(loadingSummary.email)) {
            if (loadingSummary.fileName !== "") {
                fileName = loadingSummary.fileName;
            } else {
                fileName = loadingSummary.voyage;
            }
            var exportLoadingSummaryData = {
                'vessel' : loadingSummary.vessel,
                'voyage' : loadingSummary.voyage,
                'vesselName' : loadingSummary.vesselName,
                'pol' : loadingSummary.pol,
                'email' : loadingSummary.email,
                'fileName' : fileName,
                'slot' : $scope.globalLoadingSummary.slot,
                'stack' : $scope.globalLoadingSummary.stack,
                'slotIterateBeanExport' : slotRows,
                'slotSubTotalExport' : slotSubtotal,
                'loadingId' : loadingSummary.loadingId
            }
            $http.post('app/loadingSummary/sendMail', exportLoadingSummaryData).success(function(result) {
                if (result.success) {
                    $scope.loadingSummaryView.email = "";
                    $scope.loadingSummaryView.fileName = "";
                    logger.logSuccess("Mail Sent SuccessFully");
                } else {
                    logger.logError("Error Please Try Again");

                }

            }).error(function(result) {

            });
        } else {
            $scope.errObj = {
                'Email' : "Please Enter  Email"
            };
            logger.logError('Please correct the errors' + logger.getErrorHtml($scope.errObj));
        }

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

    $scope.selectedVisibility = [];
    $scope.getSelectedColumn = function(index) {
        debugger;
        var value = $scope.messageHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }

    };

    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.messageHeaderList.indexOf(obj);

        if (index != undefined) {
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice(index, 0, obj);
        }

        else if (index = "undefined") {
            $scope.messageHeaderList.splice(otherIndex, 1);
            $scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
        }
        $scope.createDynamicTableLoadingSummary($scope.masterLoadingSummaryList);

    };
    $scope.visiablefun = function(title) {

        var data = $filter('filter')($scope.messageHeaderList, {
            id : "" + title

        });
        var sdsds = false;
        var index = $scope.messageHeaderList.indexOf(data[0]);
        if ($scope.messageHeaderList[index] != undefined)
            sdsds = $scope.messageHeaderList[index]['visible'];

        return sdsds;
    }

    // get allocated tues
    $scope.getAllocationTues = function(vesselId, sectorId) {
        var dataObject = {
            vesselId : vesselId,
            sectorId : sectorId
        };

        $http.get('booking/request/vesselcapacity?vessel=' + vesselId + '&sector=' + sectorId).success(function(datas) {
            $scope.vesselcapacity = datas;
            $scope.totalallocation = $scope.vesselcapacity;

            $http.post('booking/summary/getAllocationTeus', dataObject).success(function(data) {
                if (data.allocationList != null)
                    $scope.allocationList = data.allocationList;
                $scope.iterate();
            }).error(function(datas) {
            });
        }).error(function(data) {
        });
    }

    $scope.iterate = function() {

        angular.forEach($scope.allocationList, function(value, key) {
            console.log("value")
            console.log(value)
            var aSlot = value.slotName;
            $scope.allocationList[key].utilizedTues = 0;
            $scope.allocationList.ssfUtil = '';
            $scope.allocationList[key].utilizedWeight = 0;
            $scope.allocationList[key].slotutilpercentage = 0;
            $scope.allocationList[key].slotweightpercentage = 0;

            angular.forEach($scope.utilizedList, function(uvalue, ukey) {
                var uSlot = uvalue.slotName;
                var uTeus = Number(uvalue.utilizedTues);
                var uWeight = Number(uvalue.utilizedWeight);
                if (aSlot == uSlot) {

                    $scope.allocationList[key].utilizedTues += uTeus;
                    var weight = Number($scope.allocationList[key].utilizedWeight) + Number(uWeight);
                    $scope.allocationList[key].utilizedWeight = weight.toFixed(2);
                    console.log("util total for each slot");
                    console.log(uSlot);
                    console.log($scope.allocationList[key].utilizedTues);

                    // total percentage
                    var totalPercentage = (value.utilizedTues / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotutilpercentage = 0;
                    }

                    // weight percentage
                    var totalweightPercentage = (value.utilizedWeight / value.slotallocweight) * 100;
                    var newnumber = totalweightPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {

                        $scope.allocationList[key].slotweightpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotweightpercentage = 0;
                    }
                    //
                } else {

                }

            });
            // angular.forEach($scope.utilizedList, function(value, key) {

            // });
        });

    }

    $scope.utilizedTues = function(finalloadingsummary) {
        $http.post('app/finalloadingsummary/getUtilizedTeus', finalloadingsummary).success(function(data) {
            if (data.utilizedList != null)
                $scope.utilizedList = data.utilizedList;
                $scope.getAllocationTues($scope.globalLoadingSummary.vessel, $scope.sectorId);
            console.log("utilized list");
            console.log($scope.utilizedList);
        }).error(function(data) {
        });

    }

});
