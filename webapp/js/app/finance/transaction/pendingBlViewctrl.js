app.controller('pendingBlViewctrl', function($scope, $compile, $timeout, $window, $injector,$state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties) {

    var obj = $rootScope.messageHeadrList;
    if (obj !== undefined) {
        localStorage.setItem('listObj', JSON.stringify(obj));
        var list = $rootScope.messageHeadrList;
    } else {
        var retrievedObject = localStorage.getItem('listObj');
        console.log(JSON.parse(retrievedObject));
        var list = JSON.parse(retrievedObject);

    }

    $scope.globalPendingBlSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        company : '',
        fromDate : '',
        toDate : ''
    }

    $scope.flsPendingBlMessageList = [];
    $scope.globalPendingBlSummary = $stateParams;
    $scope.finalPendingBlSummaryView = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        company : '',
        fromDate : '',
        toDate : ''
    }
    $scope.finalPendingBlSummaryView.vessel = $scope.globalPendingBlSummary.vessel;
    $scope.finalPendingBlSummaryView.voyage = $scope.globalPendingBlSummary.voyage;
    $scope.finalPendingBlSummaryView.pol = $scope.globalPendingBlSummary.pol;
    $scope.finalPendingBlSummaryView.pod = $scope.globalPendingBlSummary.pod;
    $scope.finalPendingBlSummaryView.slot = $scope.globalPendingBlSummary.slot;
    $scope.finalPendingBlSummaryView.company = $scope.globalPendingBlSummary.company;
    $scope.finalPendingBlSummaryView.pod = $scope.globalPendingBlSummary.pod;
    $scope.finalPendingBlSummaryView.slot = $scope.globalPendingBlSummary.slot;
    $scope.finalPendingBlSummaryView.company = $scope.globalPendingBlSummary.company;

    $scope.getPendingBlDetails = function(pendingBlSummaryvalues) {
        var pendingBlSummaryData = {
            'vessel' : pendingBlSummaryvalues.vessel,
            'voyage' : pendingBlSummaryvalues.voyage,
            'pol' : pendingBlSummaryvalues.pol,
            'pod' : pendingBlSummaryvalues.pod,
            'slot' : pendingBlSummaryvalues.slotCode,
            'company' : pendingBlSummaryvalues.company,
            'fromDate' : pendingBlSummaryvalues.fromDate,
            'toDate' : pendingBlSummaryvalues.toDate
        }
        
        var loader = $injector.get("cfpLoadingBar"); 
        
        loader.start(); 

        $http.post('app/pendingBL/viewSubmitReport', pendingBlSummaryData).success(function(result) {
            if (result) {
                
                loader.complete();

                $scope.finalPendingBlSummaryView.voyage = pendingBlSummaryvalues.voyage;
                /*$scope.finalPendingBlSummaryView.service =result.objflsBean.service
                $scope.finalPendingBlSummaryView.activity =result.objflsBean.service
                $scope.finalPendingBlSummaryView.vesseloperator =result.objflsBean.vesselOperator*/
                $scope.finalPendingBlSummaryView.companyLocation = pendingBlSummaryvalues.company;

                $scope.flsPendingBlMessageList = result.headerList;
                if(result.headerDataList !=null && result.headerDataList != undefined && result.headerDataList.length>0){
                $scope.globalLoadingSummaryDetails = result.headerDataList;
                }else{
                    
                    logger.logError("No Record Found");
                    
                }
                $scope.listForViewLoadingSummaryDetails1(result.headerDataList);

                $scope.slotHeadings = result.slotHeaderList;
                console.log("sLOT HEADINGS");
                console.log($scope.slotHeadings);
                $scope.slotDynamicHeadingsMap = result.slotDyanamicHeadrList;
                console.log("SLOT DYNAMIC HEADINGS");
                console.log($scope.slotDynamicHeadingsMap);
                $scope.slotRowWiseDetails = result.dynamicSlotrows;
                console.log("SLOT ROW WISE DETAILS");
                console.log($scope.slotRowWiseDetails);
                $scope.slotRowWiseTotalList = result.detailDataSlotValList;
                console.log("tOTAL LIST");
                console.log($scope.slotRowWiseTotalList);

                $scope.listForViewSlotWiseDetails($scope.slotDynamicHeadingsMap, $scope.slotRowWiseDetails, $scope.slotRowWiseTotalList);

            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.getPendingBlDetails($scope.globalPendingBlSummary);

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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment :'',
        quoteStatus :'',
        sailingDt :''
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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment :'',
        quoteStatus :'',
        sailingDt :''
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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment : '',
        quoteStatus :'',
        sailingDt :''
    };

    /***
     * Loading Details WIth Pol
     */

/*    var shtml = "";
    $scope.listForViewLoadingSummaryDetails = function(loadingSummaryListValues) {
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for (var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            if (i == 0) {
                shtml += "<tr>"
                for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                    if ((index >= 6 && index <= 31) || index >= 34) {
                        if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                        } else {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        }

                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);

            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod) {
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 6 && index <= 31) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr> <td  colspan=39>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp; to &nbsp;&nbsp; " + loadingSummaryListValues[i - 1].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i - 1].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i - 1].approvedDt + "</td></tr>" + "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=6 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for (var index = 6; index < $scope.flsPendingBlMessageList.length; index++) {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 6 && index <= 31) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue.slotStatusFlag + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {
                shtml += "<tr> <td colspan=39>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp; To &nbsp;&nbsp; " + loadingSummaryListValues[i].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i].approvedDt + "</td></tr>" + "<tr class='table_customColors' style='color: red;'>" + "  <td data-ng-class={hide:(!flsPendingBlMessageList[0].visible)} colspan=6 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp To &nbsp;&nbsp" + loadingSummaryListValues[i].pod + "</td>"
                for (var index = 6; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;' >" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor' style='color: blue;'>" + "<td colspan=6 > Grand Total  </td>"
                for (var index = 6; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";
            }
        }
        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };
*/
    /***************************************************************************
     * Loading Details WIthout Pol
     */

    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
        console.log(loadingSummaryListValues);
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        var shtml = "";
        console.log(loadingSummaryListValues);
        for (var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            if (i == 0) {
                shtml += "<tr>"
                for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                    console.log(listValue[$scope.flsPendingBlMessageList[index].id]);
                    if ((index >= 9 && index <= 33) || index >= 34) {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 9 && index <= 33) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 9 && index <= 33) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i].pod + "</td>"
                for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;' >" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";
                shtml += "<tr class='table_customGrandTotalColor' style='color: blue;'>" + "<td colspan=9 > Grand Total  </td>"
                for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";

            }
        }
        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };

    $scope.totalLoadingSummaryFunction = function(LoadingSummary) {

        $scope.obJtotalLoadingSummary.m20 += Number(LoadingSummary.m20);
        $scope.obJtotalLoadingSummary.m40 += Number(LoadingSummary.m40);
        $scope.obJtotalLoadingSummary.m45 += Number(LoadingSummary.m45);
        $scope.obJtotalLoadingSummary.d20 += Number(LoadingSummary.d20);
        $scope.obJtotalLoadingSummary.d40 += Number(LoadingSummary.d40);
        $scope.obJtotalLoadingSummary.d45 += Number(LoadingSummary.d45);
        $scope.obJtotalLoadingSummary.r20 += Number(LoadingSummary.r20);
        $scope.obJtotalLoadingSummary.r40 += Number(LoadingSummary.r40);
        $scope.obJtotalLoadingSummary.oog20 += Number(LoadingSummary.oog20);
        $scope.obJtotalLoadingSummary.oog40 += Number(LoadingSummary.oog40);
        $scope.obJtotalLoadingSummary.ri20 += Number(LoadingSummary.ri20);
        $scope.obJtotalLoadingSummary.ri40 += Number(LoadingSummary.ri40);
        $scope.obJtotalLoadingSummary.total20 += Number(LoadingSummary.total20);
        $scope.obJtotalLoadingSummary.total40 += Number(LoadingSummary.total40);
        $scope.obJtotalLoadingSummary.totalTues += Number(LoadingSummary.teus);
        var weigh = Number($scope.obJtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJtotalLoadingSummary.weight = weigh.toFixed(2);
        $scope.obJtotalLoadingSummary.mh40 += Number(LoadingSummary.mh40);
        $scope.obJtotalLoadingSummary.dh40 += Number(LoadingSummary.dh40);
        $scope.obJtotalLoadingSummary.rh40 += Number(LoadingSummary.rh40);
        $scope.obJtotalLoadingSummary.di20 += Number(LoadingSummary.di20);
        $scope.obJtotalLoadingSummary.di40 += Number(LoadingSummary.di40);
        $scope.obJtotalLoadingSummary.mi20 += Number(LoadingSummary.mi20);
        $scope.obJtotalLoadingSummary.mi40 += Number(LoadingSummary.mi40);
        $scope.obJtotalLoadingSummary.oogSlotLoss += Number(LoadingSummary.oogSlotLoss);
        $scope.obJtotalLoadingSummary.id = 1
    };

    $scope.grandtotalLoadingSummaryFunction = function(LoadingSummary) {

        $scope.obJgrandtotalLoadingSummary.m20 += Number(LoadingSummary.m20);
        $scope.obJgrandtotalLoadingSummary.m40 += Number(LoadingSummary.m40);
        $scope.obJgrandtotalLoadingSummary.m45 += Number(LoadingSummary.m45);
        $scope.obJgrandtotalLoadingSummary.d20 += Number(LoadingSummary.d20);
        $scope.obJgrandtotalLoadingSummary.d40 += Number(LoadingSummary.d40);
        $scope.obJgrandtotalLoadingSummary.d45 += Number(LoadingSummary.d45);
        $scope.obJgrandtotalLoadingSummary.r20 += Number(LoadingSummary.r20);
        $scope.obJgrandtotalLoadingSummary.r40 += Number(LoadingSummary.r40);
        $scope.obJgrandtotalLoadingSummary.oog20 += Number(LoadingSummary.oog20);
        $scope.obJgrandtotalLoadingSummary.oog40 += Number(LoadingSummary.oog40);
        $scope.obJgrandtotalLoadingSummary.ri20 += Number(LoadingSummary.ri20);
        $scope.obJgrandtotalLoadingSummary.ri40 += Number(LoadingSummary.ri40);
        $scope.obJgrandtotalLoadingSummary.total20 += Number(LoadingSummary.total20);
        $scope.obJgrandtotalLoadingSummary.total40 += Number(LoadingSummary.total40);
        $scope.obJgrandtotalLoadingSummary.totalTues += Number(LoadingSummary.teus);
        var weigh = Number($scope.obJgrandtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJgrandtotalLoadingSummary.weight = weigh.toFixed(2);
        $scope.obJgrandtotalLoadingSummary.mh40 += Number(LoadingSummary.mh40);
        $scope.obJgrandtotalLoadingSummary.dh40 += Number(LoadingSummary.dh40);
        $scope.obJgrandtotalLoadingSummary.rh40 += Number(LoadingSummary.rh40);
        $scope.obJgrandtotalLoadingSummary.di20 += Number(LoadingSummary.di20);
        $scope.obJgrandtotalLoadingSummary.di40 += Number(LoadingSummary.di40);
        $scope.obJgrandtotalLoadingSummary.mi20 += Number(LoadingSummary.mi20);
        $scope.obJgrandtotalLoadingSummary.mi40 += Number(LoadingSummary.mi40);
        $scope.obJgrandtotalLoadingSummary.oogSlotLoss += Number(LoadingSummary.oogSlotLoss);
        $scope.obJgrandtotalLoadingSummary.id = 1
    };

    /** Slot Wise Method **/
    var sxhtml = "";
    $scope.listForViewSlotWiseDetails = function(dynamicHeadingsMapList, slotRowWiseDetails, slotRowWiseTotalList) {
        sxhtml = "";
        for (var i = 0; i < slotRowWiseDetails.length; i++) {
            var listValue = slotRowWiseDetails[i];
            if (i == 0) {
                sxhtml += "<tr>"
                for (var index = 0; index < dynamicHeadingsMapList.length; index++) {
                    sxhtml += (listValue[dynamicHeadingsMapList[index]] === null) ? "  <td> 0  </td>" : "  <td>" + listValue[dynamicHeadingsMapList[index]] + " </td>" 
                }
                for (var j = 0; j < slotRowWiseTotalList.length; j++) {
                    if (listValue.VOYAGE_ID === slotRowWiseTotalList[j].totVoyage_id && listValue.POL === slotRowWiseTotalList[j].totPol && listValue.POD === slotRowWiseTotalList[j].totPod) {
                        sxhtml += "  <td>" + slotRowWiseTotalList[j].totTwenty + " </td>" + " <td>" + slotRowWiseTotalList[j].totForty + " </td>" + " <td>" + slotRowWiseTotalList[j].totTeus + " </td>"

                    }

                }
                sxhtml += "</tr>";

            } else {
                if (i < slotRowWiseDetails.length) {
                    if (slotRowWiseDetails[i].VOYAGE_ID === slotRowWiseDetails[i - 1].VOYAGE_ID) {
                        sxhtml += "<tr>"
                        for (var index = 0; index < dynamicHeadingsMapList.length; index++) {
                            sxhtml += (listValue[dynamicHeadingsMapList[index]] === null) ? "  <td> 0  </td>" : "  <td>" + listValue[dynamicHeadingsMapList[index]] + " </td>"
                        }
                        for (var j = 0; j < slotRowWiseTotalList.length; j++) {
                            if (listValue.VOYAGE_ID === slotRowWiseTotalList[j].totVoyage_id && listValue.POL === slotRowWiseTotalList[j].totPol && listValue.POD === slotRowWiseTotalList[j].totPod) {
                                sxhtml += "  <td>" + slotRowWiseTotalList[j].totTwenty + " </td>" + " <td>" + slotRowWiseTotalList[j].totForty + " </td>" + " <td>" + slotRowWiseTotalList[j].totTeus + " </td>"

                            }

                        }

                        sxhtml += "</tr>";
                    } else {
                        sxhtml += "<tr>"
                        for (var index = 0; index < dynamicHeadingsMapList.length; index++) {
                            sxhtml += (listValue[dynamicHeadingsMapList[index]] === null) ? "  <td> 0  </td>" : "  <td>" + listValue[dynamicHeadingsMapList[index]] + " </td>"
                        }
                        for (var j = 0; j < slotRowWiseTotalList.length; j++) {
                            if (listValue.VOYAGE_ID === slotRowWiseTotalList[j].totVoyage_id && listValue.POL === slotRowWiseTotalList[j].totPol && listValue.POD === slotRowWiseTotalList[j].totPod) {
                                sxhtml += "  <td>" + slotRowWiseTotalList[j].totTwenty + " </td>" + " <td>" + slotRowWiseTotalList[j].totForty + " </td>" + " <td>" + slotRowWiseTotalList[j].totTeus + " </td>"

                            }

                        }
                        sxhtml += "</tr>";
                    }
                }

            }
        }
        $('#pendingSlotDetails').empty();
        $('#pendingSlotDetails').append($compile(sxhtml)($scope));
    };

    $scope.cancelfls = function() {
        $state.go("app.finance.transaction.pendingBL");
    }
    
    
 $scope.pendingblList={
            
            filePath:'',
            fileName:''
            
    }
    
   /* $scope.ExportTobeInvoice = function(pendingblList) {

        var vessel = $stateParams.vessel;
        var voyage = $stateParams.voyage;
   

        $scope.filterpendingblist = {
            vessel : vessel,
            voyage : voyage,
            pol : '',
            pod : '',
            slot : '',
            company : '',
            fromDate : '',
            toDate : ''

        }

        //console.log($scope.pendingblList);

        $http.post('app/pendingBL/generateExcelTobeInvoice', $scope.filterpendingblist).success(function(data) {
            console.log(data);
            if (data.success == true) {
                logger.logSuccess("Report Exported successfully!");
                $scope.pendingblList.filePath = "filePath/" + data.fileName;
                $scope.pendingblList.fileName = data.fileName;

                $timeout(function() {
                    $('#tbExcelPlExport').simulateClick('click')
                }, 100);

            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        

    }*/
 
 
 $scope.exportExcel = function(voyageNo,type){      
     
     var vessel = $stateParams.vessel;
     var voyage = $stateParams.voyage;
     
     
     if(true){  
         
         $scope.freightManifest1 = {
                 vesselId : '',
                 vesselName : '',
                 slotId : '',
                 slotAc : '',
                 subSlotCode:'',
                 pol : '',
                 pod : '',            
                 sectorName : '',      
                 mloId:'',
                 sailingFromDate:'',
                 sailingToDate:'',
                 voucherFromDate:'',
                 voucherToDate:'',
                 voyageNo : voyage,
                 sectorId : '',
                 invoiceNo:'',
                 quotation :'',
                 polList:[],
                 podList:[],
                 status:type
                 
             };
         
         console.log("Freight Manifest after");
         
         var d = new Date();
         var n = d.getMinutes();
         var s = d.getSeconds();
         var mon=Number(d.getMonth())+1;
         var day=d.getDate();
         var yr=d.getFullYear();
         var ms=d.getMilliseconds();
         
         
            if(type=='freight'){
             
             $scope.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
             
             $scope.freightManifest1.filename="FreightManifest"+day+""+mon+""+yr+""+n+""+s+""+ms;
             
             }
             else{
             
             $scope.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms+".xlsx";
             
             $scope.freightManifest1.filename="PendingBl"+day+""+mon+""+yr+""+n+""+s+""+ms;
             
             }
         
          
         $http.post('app/freightmanifest/excelexportPendingWpr',$scope.freightManifest1).success(function(data) {
             if (data.success == true) {
                 if(data.dynamicConList1.length>0){
                     
                    // $('#exportXl').remove();
                     $('.excel').append('<div id="exportXl"></div>');
                             var file='<a id="tbExcelExportbl" stype="display:none" href="filePath/'+$scope.filename+'" download="'+$scope.filename+'"></a>'
                         
                            $('#exportXl').append(file);
                            $("#tbExcelExportbl").bind('click', function() {
                            });
                            $('#tbExcelExportbl').simulateClick('click');
                     
                     
                  /*   $("#freightManifestExcelLink").bind('click', function() {
                     });
                     $('#freightManifestExcelLink').simulateClick('click');
                  */   logger.logSuccess("Exported successfully!");
                 }
                 else{
                     logger.logError("Record not found!"); 
                 }
             }else{
                 logger.logError("Failed to Export!..");
             }
             
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
     }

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

});


app.controller('pendingPHCViewctrl', function($scope, $compile, $window, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties) {

    var obj = $rootScope.messageHeadrList;
    if (obj !== undefined) {
        localStorage.setItem('listObj', JSON.stringify(obj));
        var list = $rootScope.messageHeadrList;
    } else {
        var retrievedObject = localStorage.getItem('listObj');
        console.log(JSON.parse(retrievedObject));
        var list = JSON.parse(retrievedObject);

    }

    $scope.globalPendingBlSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        company : '',
        fromDate : '',
        toDate : ''
    }

    $scope.flsPendingBlMessageList = [];
    $scope.globalPendingBlSummary = $stateParams;
    $scope.finalPendingBlSummaryView = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        company : '',
        fromDate : '',
        toDate : ''
    }
    $scope.finalPendingBlSummaryView.vessel = $scope.globalPendingBlSummary.vessel;
    $scope.finalPendingBlSummaryView.voyage = $scope.globalPendingBlSummary.voyage;
    $scope.finalPendingBlSummaryView.pol = $scope.globalPendingBlSummary.pol;
    $scope.finalPendingBlSummaryView.pod = $scope.globalPendingBlSummary.pod;
    $scope.finalPendingBlSummaryView.slot = $scope.globalPendingBlSummary.slot;
    $scope.finalPendingBlSummaryView.company = $scope.globalPendingBlSummary.company;
    $scope.finalPendingBlSummaryView.pod = $scope.globalPendingBlSummary.pod;
    $scope.finalPendingBlSummaryView.slot = $scope.globalPendingBlSummary.slot;
    $scope.finalPendingBlSummaryView.company = $scope.globalPendingBlSummary.company;

    $scope.getPendingBlDetails = function(pendingBlSummaryvalues) {
        var pendingBlSummaryData = {
            'vessel' : pendingBlSummaryvalues.vessel,
            'voyage' : pendingBlSummaryvalues.voyage,
            'pol' : pendingBlSummaryvalues.pol,
            'pod' : pendingBlSummaryvalues.pod,
            'slot' : pendingBlSummaryvalues.slotCode,
            'company' : pendingBlSummaryvalues.company,
            'fromDate' : pendingBlSummaryvalues.fromDate,
            'toDate' : pendingBlSummaryvalues.toDate
        }

        $http.post('app/pendingBL/viewPendingPHCReport', pendingBlSummaryData).success(function(result) {
            if (result) {

//                $scope.finalPendingBlSummaryView.voyage = pendingBlSummaryvalues.voyage;
//                $scope.finalPendingBlSummaryView.companyLocation = pendingBlSummaryvalues.company;
//
//                $scope.flsPendingBlMessageList = result.headerList;
//                $scope.globalLoadingSummaryDetails = result.headerDataList;
//                $scope.listForViewLoadingSummaryDetails1(result.headerDataList);
                $scope.pendingRowCollection = result.pendingPhcList;
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.getPendingBlDetails($scope.globalPendingBlSummary);

    /**
     * Table For List Loading Summary Details
     */

    $scope.cancelPHC = function(){
        $state.go("app.finance.transaction.pendingBL");
    }
    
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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment :'',
        leg :'',
        sailingDt :''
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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment :'',
        leg :'',
        sailingDt :''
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
        ri20 : 0,
        ri40 : 0,
        total20 : 0,
        total40 : 0,
        teus : 0,
        weight : 0,
        mh40 : 0,
        dh40 : 0,
        rh40 : 0,
        di20 : 0,
        di40 : 0,
        mi20 : 0,
        mi40 : 0,
        oogSlotLoss : 0,
        remarks : '',
        loadingId : '',
        blno : '',
        shipment : '',
        leg :'',
        sailingDt :''
    };

     

    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
        console.log(loadingSummaryListValues);
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        var shtml = "";
        console.log(loadingSummaryListValues);
        for (var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            if (i == 0) {
                shtml += "<tr>"
                for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                    console.log(listValue[$scope.flsPendingBlMessageList[index].id]);
                    if ((index >= 9 && index <= 33) || index >= 34) {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 9 && index <= 33) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 9 && index <= 33) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i].pod + "</td>"
                for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;' >" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";
                shtml += "<tr class='table_customGrandTotalColor' style='color: blue;'>" + "<td colspan=9 > Grand Total  </td>"
                for (var index = 9; index < $scope.flsPendingBlMessageList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                }
                shtml += "</tr>";

            }
        }
        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };

    $scope.totalLoadingSummaryFunction = function(LoadingSummary) {

        $scope.obJtotalLoadingSummary.m20 += Number(LoadingSummary.m20);
        $scope.obJtotalLoadingSummary.m40 += Number(LoadingSummary.m40);
        $scope.obJtotalLoadingSummary.m45 += Number(LoadingSummary.m45);
        $scope.obJtotalLoadingSummary.d20 += Number(LoadingSummary.d20);
        $scope.obJtotalLoadingSummary.d40 += Number(LoadingSummary.d40);
        $scope.obJtotalLoadingSummary.d45 += Number(LoadingSummary.d45);
        $scope.obJtotalLoadingSummary.r20 += Number(LoadingSummary.r20);
        $scope.obJtotalLoadingSummary.r40 += Number(LoadingSummary.r40);
        $scope.obJtotalLoadingSummary.oog20 += Number(LoadingSummary.oog20);
        $scope.obJtotalLoadingSummary.oog40 += Number(LoadingSummary.oog40);
        $scope.obJtotalLoadingSummary.ri20 += Number(LoadingSummary.ri20);
        $scope.obJtotalLoadingSummary.ri40 += Number(LoadingSummary.ri40);
        $scope.obJtotalLoadingSummary.total20 += Number(LoadingSummary.total20);
        $scope.obJtotalLoadingSummary.total40 += Number(LoadingSummary.total40);
        $scope.obJtotalLoadingSummary.totalTues += Number(LoadingSummary.teus);
        var weigh = Number($scope.obJtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJtotalLoadingSummary.weight = weigh.toFixed(2);
        $scope.obJtotalLoadingSummary.mh40 += Number(LoadingSummary.mh40);
        $scope.obJtotalLoadingSummary.dh40 += Number(LoadingSummary.dh40);
        $scope.obJtotalLoadingSummary.rh40 += Number(LoadingSummary.rh40);
        $scope.obJtotalLoadingSummary.di20 += Number(LoadingSummary.di20);
        $scope.obJtotalLoadingSummary.di40 += Number(LoadingSummary.di40);
        $scope.obJtotalLoadingSummary.mi20 += Number(LoadingSummary.mi20);
        $scope.obJtotalLoadingSummary.mi40 += Number(LoadingSummary.mi40);
        $scope.obJtotalLoadingSummary.oogSlotLoss += Number(LoadingSummary.oogSlotLoss);
        $scope.obJtotalLoadingSummary.id = 1
    };

    $scope.grandtotalLoadingSummaryFunction = function(LoadingSummary) {

        $scope.obJgrandtotalLoadingSummary.m20 += Number(LoadingSummary.m20);
        $scope.obJgrandtotalLoadingSummary.m40 += Number(LoadingSummary.m40);
        $scope.obJgrandtotalLoadingSummary.m45 += Number(LoadingSummary.m45);
        $scope.obJgrandtotalLoadingSummary.d20 += Number(LoadingSummary.d20);
        $scope.obJgrandtotalLoadingSummary.d40 += Number(LoadingSummary.d40);
        $scope.obJgrandtotalLoadingSummary.d45 += Number(LoadingSummary.d45);
        $scope.obJgrandtotalLoadingSummary.r20 += Number(LoadingSummary.r20);
        $scope.obJgrandtotalLoadingSummary.r40 += Number(LoadingSummary.r40);
        $scope.obJgrandtotalLoadingSummary.oog20 += Number(LoadingSummary.oog20);
        $scope.obJgrandtotalLoadingSummary.oog40 += Number(LoadingSummary.oog40);
        $scope.obJgrandtotalLoadingSummary.ri20 += Number(LoadingSummary.ri20);
        $scope.obJgrandtotalLoadingSummary.ri40 += Number(LoadingSummary.ri40);
        $scope.obJgrandtotalLoadingSummary.total20 += Number(LoadingSummary.total20);
        $scope.obJgrandtotalLoadingSummary.total40 += Number(LoadingSummary.total40);
        $scope.obJgrandtotalLoadingSummary.totalTues += Number(LoadingSummary.teus);
        var weigh = Number($scope.obJgrandtotalLoadingSummary.weight) + Number(LoadingSummary.weight);
        $scope.obJgrandtotalLoadingSummary.weight = weigh.toFixed(2);
        $scope.obJgrandtotalLoadingSummary.mh40 += Number(LoadingSummary.mh40);
        $scope.obJgrandtotalLoadingSummary.dh40 += Number(LoadingSummary.dh40);
        $scope.obJgrandtotalLoadingSummary.rh40 += Number(LoadingSummary.rh40);
        $scope.obJgrandtotalLoadingSummary.di20 += Number(LoadingSummary.di20);
        $scope.obJgrandtotalLoadingSummary.di40 += Number(LoadingSummary.di40);
        $scope.obJgrandtotalLoadingSummary.mi20 += Number(LoadingSummary.mi20);
        $scope.obJgrandtotalLoadingSummary.mi40 += Number(LoadingSummary.mi40);
        $scope.obJgrandtotalLoadingSummary.oogSlotLoss += Number(LoadingSummary.oogSlotLoss);
        $scope.obJgrandtotalLoadingSummary.id = 1
    };

     

    $scope.cancelfls = function() {
        $state.go("app.finance.transaction.pendingBL");
    }

});