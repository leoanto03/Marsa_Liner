app.controller('terminalDepartureReportSubmitCtrl', function($scope, $compile, $window, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, LoadingSummaryErrorService) {

    var obj = $rootScope.messageHeadrList;
    if (obj !== undefined) {
        localStorage.setItem('listObj', JSON.stringify(obj));
        var list = $rootScope.messageHeadrList;
    } else {
        var retrievedObject = localStorage.getItem('listObj');
        console.log(JSON.parse(retrievedObject));
        var list = JSON.parse(retrievedObject);

    }

    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.isCollapsed = true;
    $scope.flsmessageHeaderList = [];
    $scope.globalfinalLoadingSummary = $stateParams;
    $('#LoadingSummaryDetailsforSlot').hide();
    $('#LoadingSummaryDetailsforSlotWithoutPOl').hide();

    $scope.finalloadingSummaryView = {
        vessel : '',
        voyage : '',
        service : '',
        activity : '',
        vesseloperator : '',
        companyLocation : '',
        pol : '',
        pod : '',
        fileName : '',
        email : ''

    }
    $('#FinalLoadingSummaryConatiner').hide();
    $scope.finalloadingSummaryView.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryView.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryView.pol = $scope.globalfinalLoadingSummary.pol;

    $scope.getLoadingSummaryDetails = function(finalloadingSummaryvalues) {
            var finalloadingSummaryData = {
                'vessel' : finalloadingSummaryvalues.vessel,
                'voyage' : finalloadingSummaryvalues.voyage,
                'pol' : finalloadingSummaryvalues.pol,
                'pod' : finalloadingSummaryvalues.pod,
                'methodName' : 'flsSubmit'
            }

            $http.post('app/terminaldeparture/viewSubmitReport', finalloadingSummaryData).success(function(result) {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                if (result.success) {
                    $scope.slotList = result.slotHeaderList;
                    $scope.finalloadingSummaryView.voyage = result.objflsBean.voyage
                    $scope.finalloadingSummaryView.service = result.objflsBean.service
                    $scope.finalloadingSummaryView.activity = result.objflsBean.service
                    $scope.finalloadingSummaryView.vesseloperator = result.objflsBean.vesselOperator
                    $scope.finalloadingSummaryView.companyLocation = result.objflsBean.companyLocation
                    $scope.flsmessageHeaderList = list;
                    $scope.globalLoadingSummaryDetails = result.getLoadingSummaryDetailsWthCont;
                    $scope.listForViewLoadingSummaryDetails(result.getLoadingSummaryDetailsWthCont);
                    $scope.listForSlotWiseTable(result.slotTotalLoadingSummary, result.slotHeaderList, result.slotPortWiseLoadingSummary);

                    $('#LoadingSummaryDetailsforSlot').show();
                    $('#LoadingSummaryDetailsforSlotWithoutPOl').hide();
                    $scope.tdrHeader = result.tdrHeader;
                    $scope.bunkerQtyList = result.tdrHeader.bunkerQtyList;
                } else {

                    $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                    $scope.openErrorDialog($scope.errorValue);
                }
            }).error(function(data) {
                console.log("data" + data);
            });

        }



    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);

    $scope.openErrorDialog = function(errorValue) {
//        debugger;
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.operations.vesselreport.terminaldeparturereport");
    }

    /**
     * Table For List Loading Summary Details
     */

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
        mI20 : 0,
        mI40 : 0,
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
        slotStatusFlag : '',
        exvoyage : '',
        billingTerms:'',
        oogi20 : 0,
        oogi40 :0
    };
    $scope.obJtotalLoadingSummary = {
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
        mI20 : 0,
        mI40 : 0,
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
        slotStatusFlag : '',
        exvoyage : '',
        oogi20 : 0,
        oogi40 : 0
    };
    $scope.obJgrandtotalLoadingSummary = {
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
        mI20 : 0,
        mI40 : 0,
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
        slotStatusFlag : '',
        exvoyage : '',
        oogi20 : 0,
        oogi40 : 0
    };

    /***
     * Loading Details WIth Pol
     */

    var shtml = "";
    $scope.listForViewLoadingSummaryDetails = function(loadingSummaryListValues) {
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for (var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            if (i == 0) {
                shtml += "<tr>"
                for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                    if ((index >= 7 && index <= 36) || index >= 38) {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);

            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod) {
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 7 && index <= 36) || index >= 38) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            } else if (index == 0 || index == 1) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} >  </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal'>" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr class='table_customColors normal' style='color: red;'>" + "  <td colspan=7 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {
                            if ($scope.flsmessageHeaderList[index].id === "weight") {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary.weight.toFixed(2) + " </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 7 && index <= 36) || index >= 38) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"

                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {
                shtml += "<tr class='table_customColors normal' style='color: red;'>" + "  <td data-ng-class={hide:(!flsmessageHeaderList[0].visible)} colspan=7 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp To &nbsp;&nbsp" + loadingSummaryListValues[i].pod + "</td>"
                for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {
                    if ($scope.flsmessageHeaderList[index].id === "weight") {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary.weight.toFixed(2) + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }

                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor normal' style='color: blue;'>" + "<td colspan=7 > Grand Total  </td>"
                for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {

                    if ($scope.flsmessageHeaderList[index].id === "weight") {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary.weight.toFixed(2) + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
            }
        }
        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };

    

    $scope.totalLoadingSummaryFunction = function(LoadingSummary) {
        $scope.obJtotalLoadingSummary.m20 += LoadingSummary.m20
        $scope.obJtotalLoadingSummary.m40 += LoadingSummary.m40
        $scope.obJtotalLoadingSummary.m45 += LoadingSummary.m45
        $scope.obJtotalLoadingSummary.d20 += LoadingSummary.d20
        $scope.obJtotalLoadingSummary.d40 += LoadingSummary.d40
        $scope.obJtotalLoadingSummary.d45 += LoadingSummary.d45
        $scope.obJtotalLoadingSummary.r20 += LoadingSummary.r20
        $scope.obJtotalLoadingSummary.r40 += LoadingSummary.r40
        $scope.obJtotalLoadingSummary.oog20 += LoadingSummary.oog20
        $scope.obJtotalLoadingSummary.oog40 += LoadingSummary.oog40
        $scope.obJtotalLoadingSummary.rI20 += LoadingSummary.rI20
        $scope.obJtotalLoadingSummary.rI40 += LoadingSummary.rI40
        $scope.obJtotalLoadingSummary.total20 += LoadingSummary.total20
        $scope.obJtotalLoadingSummary.total40 += LoadingSummary.total40
        $scope.obJtotalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.obJtotalLoadingSummary.weight += LoadingSummary.weight
        $scope.obJtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJtotalLoadingSummary.dI40 += LoadingSummary.dI40
        $scope.obJtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJtotalLoadingSummary.mI40 += LoadingSummary.mI40
        $scope.obJtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJtotalLoadingSummary.oogi20 += LoadingSummary.oogi20;
        $scope.obJtotalLoadingSummary.oogi40 += LoadingSummary.oogi40;
        $scope.obJtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.obJtotalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.obJtotalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.obJtotalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.obJtotalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.obJtotalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.obJtotalLoadingSummary.totalMoves += LoadingSummary.totalMoves
        $scope.obJtotalLoadingSummary.slotStatusFlag = '';

        $scope.obJtotalLoadingSummary.id = 1
    };

    $scope.grandtotalLoadingSummaryFunction = function(LoadingSummary) {
        $scope.obJgrandtotalLoadingSummary.m20 += LoadingSummary.m20
        $scope.obJgrandtotalLoadingSummary.m40 += LoadingSummary.m40
        $scope.obJgrandtotalLoadingSummary.m45 += LoadingSummary.m45
        $scope.obJgrandtotalLoadingSummary.d20 += LoadingSummary.d20
        $scope.obJgrandtotalLoadingSummary.d40 += LoadingSummary.d40
        $scope.obJgrandtotalLoadingSummary.d45 += LoadingSummary.d45
        $scope.obJgrandtotalLoadingSummary.r20 += LoadingSummary.r20
        $scope.obJgrandtotalLoadingSummary.r40 += LoadingSummary.r40
        $scope.obJgrandtotalLoadingSummary.oog20 += LoadingSummary.oog20
        $scope.obJgrandtotalLoadingSummary.oog40 += LoadingSummary.oog40
        $scope.obJgrandtotalLoadingSummary.rI20 += LoadingSummary.rI20
        $scope.obJgrandtotalLoadingSummary.rI40 += LoadingSummary.rI40
        $scope.obJgrandtotalLoadingSummary.total20 += LoadingSummary.total20
        $scope.obJgrandtotalLoadingSummary.total40 += LoadingSummary.total40
        $scope.obJgrandtotalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.obJgrandtotalLoadingSummary.weight += LoadingSummary.weight
        $scope.obJgrandtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJgrandtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJgrandtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJgrandtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJgrandtotalLoadingSummary.dI40 += LoadingSummary.dI40
        $scope.obJgrandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJgrandtotalLoadingSummary.mI40 += LoadingSummary.mI40
        $scope.obJgrandtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJgrandtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJgrandtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJgrandtotalLoadingSummary.oogi40 += LoadingSummary.oogi40
        $scope.obJgrandtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJgrandtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJgrandtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.obJgrandtotalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.obJgrandtotalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.obJgrandtotalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.obJgrandtotalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.obJgrandtotalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.obJgrandtotalLoadingSummary.totalMoves += LoadingSummary.totalMoves
        $scope.obJgrandtotalLoadingSummary.slotStatusFlag = '';
        $scope.obJgrandtotalLoadingSummary.id = 1
    };
    $scope.rows = [];

    $scope.slotRowWiseObject = {
        pol : '',
        pod : '',
        slotName : '',
        portSequence : '',
        slotList : [],
        finaltotal20 : 0,
        finaltotal40 : 0,
        finaltotaltues : 0,
        finaltotalweight : 0,
        finaltotalSlotLoss : 0
    }
    $scope.clearslotRowWiseObject = {
        pol : '',
        pod : '',
        slotName : '',
        portSequence : '',
        slotList : [],
        finaltotal20 : 0,
        finaltotal40 : 0,
        finaltotaltues : 0,
        finaltotalweight : 0,
        finaltotalSlotLoss : 0
    }

    $scope.listForSlotWiseTable = function(loadingSummaryslotList, slotList, portlist) {
        var pushObj = createObject(loadingSummaryslotList[0]);
        $scope.globalPushObj = pushObj;
        for (var portIndex = 0; portIndex < portlist.length; portIndex++) {
            for (var i = 0; i < loadingSummaryslotList.length; i++) {
                if (portlist[portIndex].pod === loadingSummaryslotList[i].pod) {
                    var obj = $filter('filter')(loadingSummaryslotList, {
                        pol : loadingSummaryslotList[i].pol,
                        pod : loadingSummaryslotList[i].pod
                    });
                    if (obj.length > 1) {
                        $scope.slotRowWiseObject.pol = portlist[portIndex].pol;
                        $scope.slotRowWiseObject.pod = portlist[portIndex].pod;
                        var checkdata = [];
                        for (var m = 0; m < slotList.length; m++) {
                            var text = "";
                            checkdata.push(text);
                        }
                        for (var dup = 0; dup < obj.length; dup++) {
                            for (var m = 0; m < slotList.length; m++) {
                                if (slotList[m].slotName === obj[dup].slotName) {
                                    checkdata[m] = obj[dup];

                                }
                            }
                        }
                        //var pushObj = createObject(checkdata[2]);

                        for (var m = 0; m < slotList.length; m++) {
                            $scope.slotRowWiseObject.slotName = slotList[m].slotName;
                            if (checkdata[m])
                                $scope.slotRowWiseObject.slotList.push(checkdata[m]);
                            else
                                $scope.slotRowWiseObject.slotList.push($scope.globalPushObj);

                        }

                        $scope.slotRowWiseObject.finaltotal20 = portlist[portIndex].finaltotal20;
                        $scope.slotRowWiseObject.finaltotal40 = portlist[portIndex].finaltota40;
                        $scope.slotRowWiseObject.finaltotaltues = portlist[portIndex].finaltotaltues;
                        $scope.slotRowWiseObject.finaltotalweight = portlist[portIndex].finaltotalweight;
                        $scope.slotRowWiseObject.finaltotalSlotLoss = portlist[portIndex].finalTotalSlotLoss;
                        $scope.rows.push($scope.slotRowWiseObject);
                        $scope.slotRowWiseObject = angular.copy($scope.clearslotRowWiseObject);
                        if (obj.length == 1) {
                            i++;
                        } else if (obj.length > 1) {
                            i = i + obj.length;
                        }
                    } else {
                        $scope.slotRowWiseObject.pol = portlist[portIndex].pol;
                        $scope.slotRowWiseObject.pod = portlist[portIndex].pod;
                        for (var m = 0; m < slotList.length; m++) {
                            if (slotList[m].slotName === loadingSummaryslotList[i].slotName) {
                                $scope.slotRowWiseObject.slotName = slotList[m].slotName;
                                $scope.slotRowWiseObject.slotList.push(loadingSummaryslotList[i]);
                            } else {
                                $scope.slotRowWiseObject.slotList.push($scope.globalPushObj);
                            }
                        }
                        $scope.slotRowWiseObject.finaltotal20 = portlist[portIndex].finaltotal20;
                        $scope.slotRowWiseObject.finaltotal40 = portlist[portIndex].finaltota40;
                        $scope.slotRowWiseObject.finaltotaltues = portlist[portIndex].finaltotaltues;
                        $scope.slotRowWiseObject.finaltotalweight = portlist[portIndex].finaltotalweight;
                        $scope.slotRowWiseObject.finaltotalSlotLoss = portlist[portIndex].finalTotalSlotLoss;
                        $scope.rows.push($scope.slotRowWiseObject);
                        $scope.slotRowWiseObject = angular.copy($scope.clearslotRowWiseObject);

                    }
                }
            }

        }

        $scope.totalCalculation($scope.rows, portlist);

    }

    function createObject(obj) {
        var newObj = {};
        var keys = Object.keys(obj);
        for (var i = 0; i < keys.length; i++) {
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
        finalSlotloss : ''
    }
    $scope.totalCalculation = function(rowObject, portlist) {
        var newArray = [];
        var ObjArray = [];
        var finalt20 = 0;
        var final40 = 0;
        var finalt = 0;
        var finalw = 0, finalslotLoss = 0;
        var pol = "";
        for (var i = 0; i < rowObject.length; i++) {
            newArray = $scope.getCombineObjectmethod(rowObject[i].slotList);
        }
        for (var indx = 0; indx < portlist.length; indx++) {
            if (portlist[indx].pol != 0 && ObjArray.indexOf(portlist[indx]) == -1) {
                pol = portlist[indx].pol;
                finalt20 += portlist[indx].finaltotal20;
                final40 += portlist[indx].finaltota40;
                finalt += portlist[indx].finaltotaltues;
                finalw += portlist[indx].finaltotalweight;
                finalslotLoss += portlist[indx].finalTotalSlotLoss;
            }
        }
        $scope.subTotalRow.pol = pol;
        $scope.subTotalRow.finalt20 = finalt20;
        $scope.subTotalRow.finalt40 = final40;
        $scope.subTotalRow.finaltot = finalt;
        $scope.subTotalRow.finalweight = finalw.toFixed(2);
        $scope.subTotalRow.finalSlotloss = finalslotLoss.toFixed(2);
        $scope.subTotalRow.subTotalRowValues.push(newArray);

    }
    var combineArray = [];
    $scope.getCombineObjectmethod = function(rowObject) {
        for (var i = 0; i < rowObject.length; i++) {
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
                    combineArray[index].totalSlotLoss = combineArray[index].totalSlotLoss + obj.totalSlotLoss;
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
        for (var i = 0; i < newArray.length; i++) {
            if (newArray[i] != undefined) {
                if (newArray[i].slotName === data.slotName) {
                    return i;
                }
            }
        }
    }

    

    $scope.cancelfls = function() {
        $state.go("app.operations.vesselreport.terminaldeparturereport");
    }

    $scope.printfloadingsummary = function() {

        if ($scope.globalfinalLoadingSummary.pol !== null) {
            var divContents1 = $("#LoadingSummaryDetailsforSlot").html();
        } else {
            var divContents1 = $("#LoadingSummaryDetailsforSlotWithoutPOl").html();
        }
        var divContents = $("#LoadingSummaryDetails").html();

        var printWindow = window.open('', '', 'height=400,width=800');
        printWindow.document.write('<html><head><style>.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;   padding-left: 5px; padding-right: 5px;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 5px; padding-right: 5px;font-family: Arial, Helvetica, sans-serif;font-size: 8pt; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8pt;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 4px;padding-right: 4px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8pt;  font-style: normal;  text-decoration: none;}</style></head><body><table align=center border=0 cellPadding=0 cellSpacing=0 width="90%"><tr><td><br><br><img border="0" src="/MARSALINER/img/marsalogo.png"> <br> <br><table width=100% border=0 cellspacing=0 cellpadding=0 align=center><tr><td><table width=100% border=1 bordercolor="CCCCCC" cellspacing=0 cellpadding=2 align=center><tr><td bgcolor=#ffd06e align=center colspan=42><span class="bold"><font size="3">Final Loading Summary</font></span></td> </table>');
        printWindow.document.write(divContents);
        printWindow.document.write('</br></br></br>');
        printWindow.document.write(divContents1);
        printWindow.document.write('</td></tr></table></td></tr></table></body><center> <span class="normal"><font face="arial"> P.O.Box: 23743, Bank Street, Dubai - UnitedArab Emirates<br>Tel.: 3976222 Fax : 3976600 Telex: 46332 SIMA EM e-mail: support@paragondynamics.in</font><span></center></html>');
        printWindow.document.close();
        printWindow.print();
    }
    $scope.Exportfloadingsummary = function(floadingSummary, slotRows, slotSubtotal, slotPol) {

 
            var exportfinalLoadingSummaryData = {
                'vessel' : floadingSummary.vessel,
                'voyage' : $scope.globalfinalLoadingSummary.voyage,
                'pol' : floadingSummary.pol,
                'pod' : $scope.globalfinalLoadingSummary.pod,
                'slotIterateBeanExport' : slotRows,
                'slotSubTotalExport' : slotSubtotal

            }
//        debugger;
        console.log(exportfinalLoadingSummaryData);

        $http.post('app/terminaldeparture/excelexport', exportfinalLoadingSummaryData).success(function(result) {

            if (result.success) {
                $('#exportXl').append('<a id="flsExcelExport" stype="display:none" href="filePath/TerminalDepartureReport.xlsx" download="TerminalDepartureReport.xlsx"></a>');
                $("#flsExcelExport").bind('click', function() {
                });
                $('#flsExcelExport').simulateClick('click');
            } else {

            }

        }).error(function(result) {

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

    //Send Email
    $scope.sendEmail = function(floadingSummary, slotRows, slotSubtotal, slotPol) {
//       debugger;
       var fileName = "";
        if (floadingSummary.email !== "") {
            if (floadingSummary.fileName !== "") {
                fileName = floadingSummary.fileName;
            } else {
                fileName = $scope.globalfinalLoadingSummary.voyage;
            }

                var exportfinalLoadingSummaryData = {
                    'vessel' : floadingSummary.vessel,
                    'voyage' : $scope.globalfinalLoadingSummary.voyage,
                    'pol' : floadingSummary.pol,
                   
                    'email' : floadingSummary.email,
                    'fileName' : fileName,
                    'slotIterateBeanExport' : slotRows,
                    'slotSubTotalExport' : slotSubtotal,
                }
            

                
            $http.post('app/terminaldeparture/sendMail', exportfinalLoadingSummaryData).success(function(result) {
                if (result.success) {
                    $scope.finalloadingSummaryView.email = "";
                    $scope.finalloadingSummaryView.fileName = "";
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

});
