app.controller('DischargeSubmitCtrl', function($scope, $window, $state, $compile, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties,LoadingSummaryErrorService) {
    $scope.isCollapsed = true;
    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.globalfinalLoadingSummary = $stateParams;
    $('#LoadingSummaryDetailsforSlotWithoutPOl').hide();
    $scope.finalloadingSummaryView = {
        vessel : '',
        vesselName : '',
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
    
    $scope.finalloadingSummaryView.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryView.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryView.pol = $scope.globalfinalLoadingSummary.pol;
    
    $scope.Sectorvoyage = function(voyageNo) {
        $http.post('booking/summary/service', voyageNo).success(function(data) {
            $scope.sectorId = data[0].sectorId;
        }).error(function(data) {
        });
    };
    $scope.Sectorvoyage($scope.globalfinalLoadingSummary.voyage);   

    $scope.getLoadingSummaryDetails = function(finalloadingSummaryvalues) {
            var finalloadingSummaryData = {
                'vessel' : finalloadingSummaryvalues.vessel,
                'voyage' : finalloadingSummaryvalues.voyage,
                'pol' : finalloadingSummaryvalues.pol,
                'pod' : finalloadingSummaryvalues.pod,
                'slot' : finalloadingSummaryvalues.slot,
                'stack' : $scope.globalfinalLoadingSummary.stack,
                'methodName' : 'flsSubmit'
            }

            $http.post('app/dischargeSummary/viewSubmitReport', finalloadingSummaryData).success(function(result) {

                if (result.success) {
                    $scope.slotList = result.slotHeaderList;
                    $scope.finalloadingSummaryView.voyage = result.objflsBean.voyage;
                    $scope.finalloadingSummaryView.service = result.objflsBean.service;
                    $scope.finalloadingSummaryView.activity = result.objflsBean.activity;
                    $scope.finalloadingSummaryView.vesselName = result.objflsBean.vesselName;
                    $scope.finalloadingSummaryView.vesseloperator = result.objflsBean.vesselOperator;
                    $scope.finalloadingSummaryView.companyLocation = result.objflsBean.companyLocation;
                    $scope.globalLoadingSummaryDetails = result.getLoadingSummaryDetails;
                    $scope.flsmessageHeaderList=result.headerList;
                    $scope.listForViewLoadingSummaryDetails1(result.getLoadingSummaryDetails);
                    $scope.listForSlotWiseTable1(result.slotTotalLoadingSummary, result.slotHeaderList, result.slotPortWiseLoadingSummary);
                    $scope.isConfirmed=result.confirmed;
                    if(!$scope.isConfirmed){
                        $scope.code=result.code;
                    }
                    $scope.getAllocationTues(finalloadingSummaryvalues.vessel, $scope.sectorId);
                    $scope.utilizedTues(finalloadingSummaryData);

                    $('#LoadingSummaryDetailsforSlotWithoutPOl').show();
                }
            }).error(function(data) {
                console.log("data" + data);
            });
    }

    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);
    
    $scope.openErrorDialog1 = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl1',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog1 = function() {
        ngDialog.close();
        $state.go("app.operations.vesselreport.dischargeSummary");
        
    }


    /**
     * Table For List Loading Summary Details
     */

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
        remarks : '',
        fpod : '',
        special : '',
        billingTerms :''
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
        totalMoves : 0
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
        totalMoves : 0
    };

    /***
     * Loading Details WIth Pol
     */
    var colSpanIndex = 6;
    var shtml = "";

    /***************************************************************************
     * Loading Details WIthout Pol
     */

    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for (var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];

            if (i == 0) {
                shtml += "<tr>"
                for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                    if ((index >= 7 && index <= 34) || index >= 38) {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"

                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5'>" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 7 && index <= 34) || index >= 38) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr> <td  colspan=43 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp; to &nbsp;&nbsp; " + loadingSummaryListValues[i - 1].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i - 1].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i - 1].approvedDt + "</td></tr>" + "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=" + colSpanIndex + " class='em'>  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 7 && index <= 34) || index >= 38) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"

                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)}   class='normal width_5'>" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr> <td colspan=43 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp; To &nbsp;&nbsp; " + loadingSummaryListValues[i].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i].approvedDt + "</td></tr>" + "<tr class='table_customColors' style='color: red;'>" + "  <td data-ng-class={hide:(!flsmessageHeaderList[0].visible)} colspan=" + colSpanIndex + " class='em' >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp To &nbsp;&nbsp" + loadingSummaryListValues[i].pod + "</td>"
                for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor normal' style='color: blue;'>" + "<td colspan=" + colSpanIndex + " class='em' > Grand Total  </td>"
                for (var index = 7; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal width_5' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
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
        var totWei = Number($scope.obJtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJtotalLoadingSummary.weight = totWei.toFixed(2);
        $scope.obJtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJtotalLoadingSummary.dI40 += LoadingSummary.dI40
        $scope.obJtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJtotalLoadingSummary.mI40 += LoadingSummary.mI40
        $scope.obJtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.obJtotalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.obJtotalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.obJtotalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.obJtotalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.obJtotalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.obJtotalLoadingSummary.totalMoves += LoadingSummary.totalMoves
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
        var totWei = Number($scope.obJgrandtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJgrandtotalLoadingSummary.weight = totWei.toFixed(2);
        $scope.obJgrandtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJgrandtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJgrandtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJgrandtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJgrandtotalLoadingSummary.dI40 += LoadingSummary.dI40
        $scope.obJgrandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJgrandtotalLoadingSummary.mI40 += LoadingSummary.mI40
        $scope.obJgrandtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJgrandtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJgrandtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJgrandtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJgrandtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.obJgrandtotalLoadingSummary.totalEmpty += LoadingSummary.totalEmpty
        $scope.obJgrandtotalLoadingSummary.totalRefer += LoadingSummary.totalRefer
        $scope.obJgrandtotalLoadingSummary.totaloogSlot += LoadingSummary.totaloogSlot
        $scope.obJgrandtotalLoadingSummary.totalEmptyMoves += LoadingSummary.totalEmptyMoves
        $scope.obJgrandtotalLoadingSummary.totalLadenMoves += LoadingSummary.totalLadenMoves
        $scope.obJgrandtotalLoadingSummary.totalMoves += LoadingSummary.totalMoves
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


    function createObject(obj) {
        var newObj = {};
        var keys = Object.keys(obj);
        for (var i = 0; i < keys.length; i++) {
            keys[i] = keys[i].replace(/"/g, "");
            newObj[keys[i]] = 0;
        }
        return newObj;
    }

    function createObject1(obj, slotObject) {
        var newObj = {};
        var keys = Object.keys(obj);
        for (var i = 0; i < keys.length; i++) {
            if ("slotName" === keys[i]) {
                newObj[keys[i]] = slotObject.slotName;
            } else {
                keys[i] = keys[i].replace(/"/g, "");
                newObj[keys[i]] = 0;
            }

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

    $scope.listForSlotWiseTable1 = function(loadingSummaryslotList, slotList, portlist) {
        var pushObj = createObject(loadingSummaryslotList[0]);
        $scope.globalPushObj = pushObj;
        for (var portIndex = 0; portIndex < portlist.length; portIndex++) {
            for (var i = 0; i < loadingSummaryslotList.length; i++) {
                if ((portlist[portIndex].pol === loadingSummaryslotList[i].pol) && (portlist[portIndex].pod === loadingSummaryslotList[i].pod) && (portlist[portIndex].polSeq === loadingSummaryslotList[i].polSeq)) {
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
                            else {
                                $scope.newObj = createObject1(loadingSummaryslotList[i], slotList[m]);
                                $scope.slotRowWiseObject.slotList.push($scope.newObj);
                                $scope.newObj = {};
                                //$scope.slotRowWiseObject.slotList.push($scope.globalPushObj);
                            }

                        }
                        $scope.slotRowWiseObject.portSequence = portlist[portIndex].polSeq;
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
                                $scope.newObj = createObject1(loadingSummaryslotList[i], slotList[m]);
                                $scope.slotRowWiseObject.slotList.push($scope.newObj);
                                $scope.newObj = {};

                            }
                        }

                        $scope.slotRowWiseObject.portSequence = portlist[portIndex].polSeq;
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
        $scope.totalCalculation1($scope.rows, portlist);
    }

    $scope.totalCalculation1 = function(rowObject1, portlist) {
        var rowObject = angular.copy(rowObject1, rowObject);

        $scope.samePol = [];
        $scope.subTotalRow = [];
        for (var k = 0; k < rowObject.length; k++) {

            var foundItem = $filter('filter')($scope.samePol, {
                portSequence : rowObject[k].portSequence
            }, true)[0];
            var index = $scope.samePol.indexOf(foundItem);

            if (index > -1) {

                for (var i = 0; i < rowObject[k].slotList.length; i++) {
                    var foundObj = rowObject[k].slotList[i];
                    var arrayObj = $scope.samePol[index].slotSubTotalList;
                    var foundItem1 = $filter('filter')(arrayObj, {
                        slotName : foundObj.slotName
                    }, true)[0];
                    var index1 = arrayObj.indexOf(foundItem1);
                    if (index1 > -1) {
                        $scope.samePol[index].slotSubTotalList[index1].total20 += foundObj.total20
                        $scope.samePol[index].slotSubTotalList[index1].tota40 += foundObj.tota40
                        $scope.samePol[index].slotSubTotalList[index1].totaltues += foundObj.totaltues
                        var totObj = Number($scope.samePol[index].slotSubTotalList[index1].totalweight) + Number(foundObj.totalweight);
                        $scope.samePol[index].slotSubTotalList[index1].totalweight = totObj.toFixed(2);
                        $scope.samePol[index].slotSubTotalList[index1].totalSlotLoss += foundObj.totalSlotLoss
                        rowObject1[k]['subTotal'] = $scope.samePol[index];
                        var prev = k;
                        if (rowObject1[k].portSequence == rowObject1[prev - 1].portSequence) {
                            rowObject1[prev - 1]['repeat'] = false;
                        }
                        rowObject1[k]['repeat'] = true;
                    } else {

                    }

                }

            } else {
                var tempObj = {};
                tempObj.pol = rowObject[k].pol;
                tempObj.portSequence = rowObject[k].portSequence;
                tempObj.finaltotal20 = 0;
                tempObj.finaltotal40 = 0;
                tempObj.finaltotaltues = 0;
                tempObj.finaltotalweight = 0;
                tempObj.finaltotalSlotLoss = 0;
                tempObj.slotSubTotalList = [];
                var slotList = rowObject[k].slotList;
                for (var g = 0; g < slotList.length; g++) {
                    tempObj.slotSubTotalList.push(slotList[g]);
                }
                rowObject1[k]['subTotal'] = tempObj;
                rowObject1[k]['repeat'] = true;
                $scope.samePol.push(tempObj);

            }

        }

        for (var k = 0; k < rowObject.length; k++) {
            var foundItem2 = $filter('filter')(portlist, {
                polSeq : rowObject[k].portSequence
            }, true);
            var fi = $filter('filter')($scope.samePol, {
                portSequence : portlist[k].polSeq
            }, true)[0];
            var index = $scope.samePol.indexOf(fi);
            if (foundItem2.length > -1) {
                for (var m = 0; m < foundItem2.length; m++) {

                    $scope.samePol[index].finaltotal20 += foundItem2[m].finaltotal20;
                    $scope.samePol[index].finaltotal40 += foundItem2[m].finaltota40;
                    $scope.samePol[index].finaltotaltues += foundItem2[m].finaltotaltues;
                    var totweigh = Number($scope.samePol[index].finaltotalweight) + Number(foundItem2[m].finaltotalweight);
                    $scope.samePol[index].finaltotalweight = totweigh.toFixed(2);
                    $scope.samePol[index].finaltotalSlotLoss += foundItem2[m].finalTotalSlotLoss;
                }
            }
            k = k + (foundItem2.length - 1);
        }

        $scope.calculateGradTotal($scope.samePol);
    }

    $scope.gradTotalForVesslVoy = {};
    $scope.calculateGradTotal = function(SubToalList) {
        var gFinal20 = 0, gFinal40 = 0, gFinaltues = 0, gfinalWeight = 0, gFinalSlotLoss = 0, gSlotList = [];
        $scope.grandTotal = [];
        var grandTotalList = angular.copy(SubToalList, grandTotalList);
        for (var i = 0; i < grandTotalList.length; i++) {
            for (var j = 0; j < grandTotalList[i].slotSubTotalList.length; j++) {
                if ($scope.grandTotal.length > 0) {
                    if (grandTotalList[i].slotSubTotalList[j].slotName != 0) {
                        var fi = $filter('filter')($scope.grandTotal, {
                            name : grandTotalList[i].slotSubTotalList[j].slotName
                        }, true)[0];
                        var indi = $scope.grandTotal.indexOf(fi);
                        if (indi > -1) {
                            var name = "";
                            name = grandTotalList[i].slotSubTotalList[j].slotName;
                            $scope.grandTotal[indi].total20 += grandTotalList[i].slotSubTotalList[j].total20;
                            $scope.grandTotal[indi].tota40 += grandTotalList[i].slotSubTotalList[j].tota40;
                            $scope.grandTotal[indi].totaltues += grandTotalList[i].slotSubTotalList[j].totaltues;
                            var granObj = Number($scope.grandTotal[indi].totalweight) + Number(grandTotalList[i].slotSubTotalList[j].totalweight);
                            $scope.grandTotal[indi].totalweight = granObj.toFixed(2);

                            $scope.grandTotal[indi].totalSlotLoss += grandTotalList[i].slotSubTotalList[j].totalSlotLoss;
                        } else {
                            var gObj = {};
                            gObj.name = grandTotalList[i].slotSubTotalList[j].slotName;
                            gObj.total20 = 0;
                            gObj.tota40 = 0;
                            gObj.totaltues = 0;
                            gObj.totalweight = 0;
                            gObj.totalSlotLoss = 0;

                            gObj.total20 += grandTotalList[i].slotSubTotalList[j].total20;
                            gObj.tota40 += grandTotalList[i].slotSubTotalList[j].tota40;
                            gObj.totaltues += grandTotalList[i].slotSubTotalList[j].totaltues;
                            var granObj = Number(gObj.totalweight) + Number(grandTotalList[i].slotSubTotalList[j].totalweight);
                            gObj.totalweight = granObj.toFixed(2);
                            gObj.totalSlotLoss += grandTotalList[i].slotSubTotalList[j].totalSlotLoss;
                            $scope.grandTotal.push(gObj);
                        }
                    } else if (grandTotalList[i].slotSubTotalList[j].slotName == 0) {
                        var finla = $filter('filter')($scope.grandTotal, {
                            name : grandTotalList[i].slotSubTotalList[j].slotName
                        }, true)[0];
                        var ia = $scope.grandTotal.indexOf(finla);
                        if (ia > -1) {

                        } else {

                            var k = 1;
                            var gObj = {};
                            gObj.name = grandTotalList[i].slotSubTotalList[j].slotName;
                            gObj.total20 = 0;
                            gObj.tota40 = 0;
                            gObj.totaltues = 0;
                            gObj.totalweight = 0;
                            gObj.totalSlotLoss = 0;

                            // $scope.grandTotal.push(gObj);
                        }
                    }
                } else {
                    if (grandTotalList[i].slotSubTotalList[j].slotName != 0) {
                        var gObj = {};
                        gObj.name = grandTotalList[i].slotSubTotalList[j].slotName;
                        gObj.total20 = 0;
                        gObj.tota40 = 0;
                        gObj.totaltues = 0;
                        gObj.totalweight = 0;
                        gObj.totalSlotLoss = 0;

                        gObj.total20 += grandTotalList[i].slotSubTotalList[j].total20;
                        gObj.tota40 += grandTotalList[i].slotSubTotalList[j].tota40;
                        gObj.totaltues += grandTotalList[i].slotSubTotalList[j].totaltues;
                        var granObj = Number(gObj.totalweight) + Number(grandTotalList[i].slotSubTotalList[j].totalweight);
                        gObj.totalweight = granObj.toFixed(2);
                        gObj.totalSlotLoss += grandTotalList[i].slotSubTotalList[j].totalSlotLoss;
                        $scope.grandTotal.push(gObj);
                    } else {
                        var gObj = {};
                        gObj.name = $scope.slotList[i].slotName;
                        gObj.total20 = 0;
                        gObj.tota40 = 0;
                        gObj.totaltues = 0;
                        gObj.totalweight = 0;
                        gObj.totalSlotLoss = 0;
                        $scope.grandTotal.push(gObj);

                    }
                }

            }

            gFinal20 += grandTotalList[i].finaltotal20
            gFinal40 += grandTotalList[i].finaltotal40
            gFinaltues += grandTotalList[i].finaltotaltues
            var gObj = Number(gfinalWeight) + Number(grandTotalList[i].finaltotalweight);
            gfinalWeight = gObj.toFixed(2);
            gFinalSlotLoss += grandTotalList[i].finaltotalSlotLoss
            gSlotList = $scope.grandTotal;
        }

        $scope.gradTotalForVesslVoy.finaltotal20 = gFinal20;
        $scope.gradTotalForVesslVoy.finaltotal40 = gFinal40;
        $scope.gradTotalForVesslVoy.finaltotaltues = gFinaltues;
        $scope.gradTotalForVesslVoy.finaltotalweight = gfinalWeight;
        $scope.gradTotalForVesslVoy.finaltotalSlotLoss = gFinalSlotLoss;
        $scope.gradTotalForVesslVoy.slot = gSlotList;
    };

    $scope.cancelfls = function() {
        $state.go("app.operations.vesselreport.dischargeSummary");
    };

    $scope.printfloadingsummary = function(rows, subtotal, loadingSummaryView) {
        $(".em").attr('colspan', 7);
        
            var divContents1 = $("#LoadingSummaryDetailsforSlotWithoutPOl").html();
       
        var divContents = $("#LoadingSummaryDetails").html();

        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.write('<html><head><style media="print">@page {size: landscape}</style><style>.width_5 {width: 5%; }.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}</style></head><body><table border=0 cellPadding=0 cellSpacing=0><tr><td><br><br><img border="0" src="/MARSALINER/img/marsalogo.png" /> <br> <br><table border=0 cellspacing=0 cellpadding=0 ><tr><td>');
        printWindow.document.write('<table width=100% border=1 bordercolor="CCCCCC" cellspacing=0 cellpadding=2 align=center><tr><td bgcolor=#ffd06e align=center colspan=42><span class="bold"><font size="3">Discharge Summary</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.vesselName + '</td><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.voyage + '</td><td colspan="2" class="bold">Service</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.service + '</td></tr><tr><td colspan="2" class="bold">Activity</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.activity + '</td><td colspan="2" class="bold">Vessel Operator</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.vesseloperator + '</td><td colspan="2" class="bold">Company Location</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.companyLocation + '</td> </tr></table>');
        printWindow.document.write(divContents);
        printWindow.document.write('</br></br></br>');
        printWindow.document.write(divContents1);
        printWindow.document.write('</td></tr></table></td></tr>');
        printWindow.document.write('<tr><td style="text-align:center"><span class="normal"><font face="arial"> P.O.Box: 23743,Bank Street, Dubai - UnitedArab Emirates<br>Tel.: 3976222 Fax :3976600 Telex: 46332 SIMA EM e-mail: support@paragondynamics.in</font></span></td> </tr></table></body></html>');
        printWindow.document.close();
        $(printWindow).ready(function() {  
            setTimeout(
              function(){
                  printWindow.print(); 
              },(1000));
          });    
        $(".em").attr('colspan', 6);
        
        
    };
    $scope.Exportfloadingsummary = function(floadingSummary, slotRows, slotSubtotal, slotPol) {

       
            var exportfinalLoadingSummaryData = {
                    'vessel' : floadingSummary.vessel,
                    'voyage' : floadingSummary.voyage,
                    'pol' : floadingSummary.pol,
                    'pod' : $scope.globalfinalLoadingSummary.pod,
                    'slot' : $scope.globalfinalLoadingSummary.slot,
                    'stack' : $scope.globalfinalLoadingSummary.stack,
                    'slotIterateBeanExport' : slotRows,
                    'slotIterateBeanExportSubTotal' : slotPol,
                    'slotFinalTotalExport' : $scope.gradTotalForVesslVoy
        }

        $http.post('app/dischargeSummary/excelexport', exportfinalLoadingSummaryData).success(function(result) {

            if (result.success) {
                $('#exportXl').append('<a id="flsExcelExport" stype="display:none" href="filePath/DischargeSummary.xlsx" download="DischargeSummary.xlsx"></a>');
                $("#flsExcelExport").bind('click', function() {
                });
                $('#flsExcelExport').simulateClick('click');
            } else {

            }

        }).error(function(result) {

        });

    };

    //Send Email
    $scope.sendEmail = function(floadingSummary, slotRows, slotSubtotal, slotPol) {
        var fileName = "";
        if (floadingSummary.email !== "") {
            if (floadingSummary.fileName !== "") {
                fileName = floadingSummary.fileName;
            } else {
                fileName = floadingSummary.voyage;
            }

                var exportfinalLoadingSummaryData = {
                        'vessel' : floadingSummary.vessel,
                        'vesselName' : floadingSummary.vesselName,
                        'voyage' : floadingSummary.voyage,
                        'pol' : floadingSummary.pol,
                        'pod' : $scope.globalfinalLoadingSummary.pod,
                        'email' : floadingSummary.email,
                        'slot' : $scope.globalfinalLoadingSummary.slot,
                        'stack' : $scope.globalfinalLoadingSummary.stack,
                        'fileName' : fileName,
                        'slotIterateBeanExport' : slotRows,
                        'slotIterateBeanExportSubTotal' : slotPol,
                        'slotFinalTotalExport' : $scope.gradTotalForVesslVoy

                    }
            

            $http.post('app/dischargeSummary/sendMail', exportfinalLoadingSummaryData).success(function(result) {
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

        var value = $scope.flsmessageHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }
        if (value === 6) {
            if (index.visible) {
                colSpanIndex = colSpanIndex + 1;
                $(".em").attr('colspan', 7);
            } else {
                colSpanIndex = colSpanIndex - 1;
                $(".em").attr('colspan', 6);
            }

        }
    };

    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.flsmessageHeaderList.indexOf(obj);

        if (index != undefined) {
            $scope.flsmessageHeaderList.splice(otherIndex, 1);
            $scope.flsmessageHeaderList.splice(index, 0, obj);
        }

        else if (index = "undefined") {
            $scope.flsmessageHeaderList.splice(otherIndex, 1);
            $scope.flsmessageHeaderList.splice($scope.flsmessageHeaderList.length, 0, obj);
        }
        if ($scope.globalfinalLoadingSummary.pol === null) {
            $scope.listForViewLoadingSummaryDetails1($scope.globalLoadingSummaryDetails);
        } 

    };
    $scope.visiablefun = function(title) {
        var data = $filter('filter')($scope.flsmessageHeaderList, {
            id : "" + title

        });
        var sdsds = false;
        var index = $scope.flsmessageHeaderList.indexOf(data[0]);
        if ($scope.flsmessageHeaderList[index] != undefined)
            sdsds = $scope.flsmessageHeaderList[index]['visible'];

        return sdsds;
    }
    //get allocated tues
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
                    
                    //total percentage
                    var totalPercentage = (value.utilizedTues / value.slotallocteus) * 100;
                    var newnumber = totalPercentage.toFixed(parseInt(2));
                    if (newnumber != 0 && newnumber != 'NaN') {
                        $scope.allocationList[key].slotutilpercentage = newnumber + '%';
                    } else {
                        $scope.allocationList[key].slotutilpercentage = 0;
                    }

                    //weight percentage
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
            //  angular.forEach($scope.utilizedList, function(value, key) {

            //   });
        });

    }

    $scope.utilizedTues = function(finalloadingsummary) {
        $http.post('app/finalloadingsummary/getUtilizedTeus', finalloadingsummary).success(function(data) {
            if (data.utilizedList != null)
                $scope.utilizedList = data.utilizedList;

        }).error(function(data) {
        });
    };
    $scope.totContainerDetails={
            totTeus:'',
            totContainers:''
    };
    $scope.checkTotalTeus=function(finalloadingsummary) {
        var totTeus=0,totContainers=0;
        angular.forEach($scope.globalLoadingSummaryDetails,function(value,index){
            totTeus=Number(totTeus) + Number(value.totalTues);
            totContainers=Number(totContainers) +Number(value.totalMoves);
        });
        $scope.totContainerDetails.totTeus=totTeus;
         $scope.totContainerDetails.totContainers= totContainers;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    };
    $scope.closeErrorDialog = function() {
        ngDialog.close();
    };
    
    $scope.confrimValues = function(totContainerDetails) {
        var jsonData = {
                'vesselId' : $scope.globalfinalLoadingSummary.vessel,
                'voyage' : $scope.globalfinalLoadingSummary.voyage,
                'pod' : $scope.globalfinalLoadingSummary.pod,
                'totTeus' :totContainerDetails.totTeus,
                'totContainers' :totContainerDetails.totContainers,
        }
      $http.post('app/dischargeSummary/cofirmationTotteusandCont', jsonData).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Saved successfully!");
                    ngDialog.close();
                    $scope.isConfirmed=false;
                    $scope.code="C";
                } else {
                    logger.logError(data.errors[0]);
                    $scope.isConfirmed=true;
                }
            }).error(function(data) {
                console.log("data" + data);
            });
      
        
        
    };
    $scope.rejectValues = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'fileModal',
            scope :$scope
        });
    };
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
    }
    
    $rootScope.closeFileDialog = function() {
        ngDialog.close();
     };
     
     $rootScope.uploadSlotMessage =function(){
         ngDialog.close();
         var excelfile=$scope.excelfile;
         var fileExtension= excelfile.name;
         var fName=[];
         fName=fileExtension.split("."); 
   
                 var frmData=new FormData();
                 frmData.append("file",excelfile);
                 $.ajax({
                     type : "POST",
                     url : "app/dischargeSummary/uploadfile?file="+frmData + "&vessel="+$scope.globalfinalLoadingSummary.vessel + "&voyage="+$scope.globalfinalLoadingSummary.voyage +"&pod="+$scope.globalfinalLoadingSummary.pod,
                     data : frmData,
                     contentType: false,
                     processData: false,
                     success : function(result) {
                         if(result.success){
                             logger.logSuccess(result.message);
                         }else{
                             logger.logError(result.message);    
                         }
                         }
                 });
         }
    
});
