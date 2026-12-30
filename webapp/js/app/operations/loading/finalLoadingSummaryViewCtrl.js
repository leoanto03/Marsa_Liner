app.controller('finalLoadingSummarySubmitCtrl', function($scope, $compile, $window, $timeout, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, LoadingSummaryErrorService, flsPolPodObject) {

    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        fpod : '',
        mloshtname : '',
        subslot : '',
        slot : '',
        stack : '',
        sid : '',
        sec : '',
        polList : [],
        podList : []
    }
    $scope.globalfinalLoadingSummary = $stateParams;
    var emptyObj = {};
    if (!angular.equals(flsPolPodObject.getPortObject(), emptyObj)) {
        localStorage.setItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec, JSON.stringify(flsPolPodObject.getPortObject()));
        var list = flsPolPodObject.getPortObject();
        $scope.globalfinalLoadingSummary.polList = list.polList === "" ? [] : list.polList;
        $scope.globalfinalLoadingSummary.podList = list.podList === "" ? [] : list.podList;
    } else {
        var retrievedObject = localStorage.getItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
        var list = JSON.parse(retrievedObject);
        $scope.globalfinalLoadingSummary.polList = list.polList === "" ? [] : list.polList;
        $scope.globalfinalLoadingSummary.podList = list.podList === "" ? [] : list.podList;
    }

    $scope.isCollapsed = true;

    $('#LoadingSummaryDetailsforSlotWithoutPOl').hide();

    $scope.finalloadingSummaryView = {
        vesselName : '',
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
    $('#FinalLoadingSummaryDF').hide();
    
    $scope.finalloadingSummaryView.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryView.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryView.polList = $scope.globalfinalLoadingSummary.polList;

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
            'polList' : finalloadingSummaryvalues.polList,
            'podList' : finalloadingSummaryvalues.podList,
            'slot' : finalloadingSummaryvalues.slot,
            'subslot' : finalloadingSummaryvalues.subslot,
            'fpod' : finalloadingSummaryvalues.fpod,
            'mloshtname' : finalloadingSummaryvalues.mloshtname,
            'stack' : $scope.globalfinalLoadingSummary.stack,
            'methodName' : 'flsSubmit',
            'sid' : $scope.globalfinalLoadingSummary.sid
        }

        $http.post('app/finalloadingsummary/viewSubmitReport', finalloadingSummaryData).success(function(result) {

            if (result.success) {

                $scope.slotList = result.slotHeaderList;
                $scope.finalloadingSummaryView.voyage = result.objflsBean.voyage
                $scope.finalloadingSummaryView.service = result.objflsBean.service
                $scope.finalloadingSummaryView.activity = result.objflsBean.activity
                $scope.finalloadingSummaryView.vesseloperator = result.objflsBean.vesselOperator
                $scope.finalloadingSummaryView.vesselName = result.objflsBean.vesselName;

                $scope.finalloadingSummaryView.companyLocation = result.objflsBean.companyLocation
                $scope.flsmessageHeaderList = result.headerList;
                $scope.flsmessageHeaderListSame = result.headerList;
                $scope.globalLoadingSummaryDetails = result.getLoadingSummaryDetailsWthCont;
                $scope.listForViewLoadingSummaryDetails1(result.getLoadingSummaryDetailsWthCont);
                $scope.listForSlotWiseTable1(result.slotTotalLoadingSummary, result.slotHeaderList, result.slotPortWiseLoadingSummary);
                //$scope.getAllocationTues(finalloadingSummaryvalues.vessel, $scope.sectorId);
                $scope.utilizedTues(finalloadingSummaryData);
                $('#LoadingSummaryDetailsforSlotWithoutPOl').show();
            } else {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);

    $timeout(function() {
        $scope.$broadcast("renderScrollableTable");
    }, 2);
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.operations.loading.finalloadingsummary");
        localStorage.removeItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
    }

    /**
     * Booking / loading trail for one FLS row, opened by the info icon.
     * Approving the booking is what creates the loading row, so booking
     * approval is not a separate milestone.
     */
    $scope.rowAudit = {};
    $scope.openRowAudit = function(loadingId) {
        $scope.rowAudit = {};
        $scope.rowAuditFound = false;
        $http.post('app/finalloadingsummary/rowAuditTrail?loadingId=' + encodeURIComponent(loadingId)).success(function(result) {
            $scope.rowAuditFound = result.success;
            $scope.rowAudit = result.success ? result.rowAuditTrail : {
                loadingId : loadingId
            };
            ngDialog.open({
                template : 'rowAuditPopup',
                scope : $scope
            });
        }).error(function(data) {
            console.log("data" + data);
        });
    }
    $scope.closeRowAudit = function() {
        ngDialog.close();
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
        slotStatusFlag : '',
        exvoyage : '',
        polIsoCode : '',
        podIsoCode : '',
        fpodIsoCode : '',
        shipment : '',
        originalPol : '',
        originalPod : '',
        slotStatusFlag1 : '',
        woNumber : '',
        invoiceTo : '',
        billingTerms:'',
        loadingId :'',
        bookDetailId :''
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
    };

    /***************************************************************************
     * Loading Details WIth Pol
     */
    var colSpanIndex = 7;
    var shtml = "";
    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for ( var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            var flsFlag = listValue.flag >= 3 ? 'fls_flag_or_Color' : (listValue.flag == 2 ? 'fls_flag_Bl_Color' : (listValue.flag == 1 && listValue.shipment.includes('CY/FO') ? 'fls_flag_CYFO_Color' : (listValue.flag === 1 ? 'fls_flag_Gr_Color' : '')));
            if (i == 0) {
                shtml += "<tr class=" + flsFlag + ">"
                var rowInfoIcon = "<i class='fa fa-info-circle text-info' style='cursor:pointer;padding-right:5px;' title='Booking / Loading trail' data-ng-click=\"openRowAudit('" + listValue.loadingId + "')\"></i>";
                for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                    if ((index >= 8 && index <= 40) || index >= 49) {
                        if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                            if (listValue.totalTues === 0 && listValue[$scope.flsmessageHeaderList[index].id]) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span ><i class='fa  fa-thumbs-up  text-warning'></i></span> </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                            }
                        } else {
                            if(index==9){
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                            }else{
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                            }
                        }
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal ' >" + (index === 0 ? rowInfoIcon : "") + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr class=" + flsFlag + ">"
                        var rowInfoIcon = "<i class='fa fa-info-circle text-info' style='cursor:pointer;padding-right:5px;' title='Booking / Loading trail' data-ng-click=\"openRowAudit('" + listValue.loadingId + "')\"></i>";
                        for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 8 && index <= 40) || index >= 49) {
                                if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                                    if (listValue.totalTues === 0 && listValue[$scope.flsmessageHeaderList[index].id]) {
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span ><i class='fa  fa-thumbs-up  text-warning'></i></span> </td>"
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                    }
                                } else {
                                    if(index==9){
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                                    }else{
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                                    }
                                }
                            } else if (index == 0 || index == 1) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > " + (index === 0 ? rowInfoIcon : "") + " </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal ' >" + (index === 0 ? rowInfoIcon : "") + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr> <td  colspan=61 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp; to &nbsp;&nbsp; " + loadingSummaryListValues[i - 1].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i - 1].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i - 1].approvedDt + "</td></tr>" + "<tr class='table_customColors normal' style='color: red;'>" + "  <td colspan=" + colSpanIndex + " class='em'>  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                            shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr class=" + flsFlag + ">"
                        var rowInfoIcon = "<i class='fa fa-info-circle text-info' style='cursor:pointer;padding-right:5px;' title='Booking / Loading trail' data-ng-click=\"openRowAudit('" + listValue.loadingId + "')\"></i>";
                        for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 8 && index <= 40) || index >= 49) {
                                if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    if(index==9){
//                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a  target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                                    }else{
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                                    }
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal '>" + (index === 0 ? rowInfoIcon : "") + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr> <td colspan=61 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp; To &nbsp;&nbsp; " + loadingSummaryListValues[i].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i].approvedDt + "</td></tr>" + "<tr class='table_customColors normal' style='color: red;'>" + "  <td data-ng-class={hide:(!flsmessageHeaderList[0].visible)} colspan=" + colSpanIndex + " class='em' >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp To &nbsp;&nbsp" + loadingSummaryListValues[i].pod + "</td>"
                for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor normal' style='color: blue;'>" + "<td colspan=" + colSpanIndex + " class='em' > Grand Total  </td>"
                for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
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

        $scope.obJtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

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

        $scope.obJgrandtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJgrandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJgrandtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJgrandtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJgrandtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJgrandtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJgrandtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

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

    function createObject(obj) {
        var newObj = {};
        var keys = Object.keys(obj);
        for ( var i = 0; i < keys.length; i++) {
            keys[i] = keys[i].replace(/"/g, "");
            newObj[keys[i]] = 0;
        }
        return newObj;
    }

    function createObject1(obj, slotObject) {
        var newObj = {};
        var keys = Object.keys(obj);
        for ( var i = 0; i < keys.length; i++) {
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
        for ( var portIndex = 0; portIndex < portlist.length; portIndex++) {
            for ( var i = 0; i < loadingSummaryslotList.length; i++) {
                if ((portlist[portIndex].pol === loadingSummaryslotList[i].pol) && (portlist[portIndex].pod === loadingSummaryslotList[i].pod) && (portlist[portIndex].polSeq === loadingSummaryslotList[i].polSeq)) {
                    var obj = $filter('filter')(loadingSummaryslotList, {
                        pol : loadingSummaryslotList[i].pol,
                        pod : loadingSummaryslotList[i].pod,
                        polSeq : loadingSummaryslotList[i].polSeq
                    }, true);
                    if (obj.length > 1) {
                        $scope.slotRowWiseObject.pol = portlist[portIndex].pol;
                        $scope.slotRowWiseObject.pod = portlist[portIndex].pod;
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
                            $scope.slotRowWiseObject.slotName = slotList[m].slotName;
                            if (checkdata[m])
                                $scope.slotRowWiseObject.slotList.push(checkdata[m]);
                            else {
                                $scope.newObj = createObject1(loadingSummaryslotList[i], slotList[m]);
                                $scope.slotRowWiseObject.slotList.push($scope.newObj);
                                $scope.newObj = {};
                                // $scope.slotRowWiseObject.slotList.push($scope.globalPushObj);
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
                        for ( var m = 0; m < slotList.length; m++) {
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
        for ( var k = 0; k < rowObject.length; k++) {

            var foundItem = $filter('filter')($scope.samePol, {
                portSequence : rowObject[k].portSequence
            }, true)[0];
            var index = $scope.samePol.indexOf(foundItem);

            if (index > -1) {

                for ( var i = 0; i < rowObject[k].slotList.length; i++) {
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
                for ( var g = 0; g < slotList.length; g++) {
                    tempObj.slotSubTotalList.push(slotList[g]);
                }
                rowObject1[k]['subTotal'] = tempObj;
                rowObject1[k]['repeat'] = true;
                $scope.samePol.push(tempObj);

            }

        }

        for ( var k = 0; k < rowObject.length; k++) {
            var foundItem2 = $filter('filter')(portlist, {
                polSeq : rowObject[k].portSequence
            }, true);
            var fi = $filter('filter')($scope.samePol, {
                portSequence : portlist[k].polSeq
            }, true)[0];
            var index = $scope.samePol.indexOf(fi);
            if (foundItem2.length > -1) {
                for ( var m = 0; m < foundItem2.length; m++) {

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
        for ( var i = 0; i < grandTotalList.length; i++) {
            for ( var j = 0; j < grandTotalList[i].slotSubTotalList.length; j++) {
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
        
        $timeout(function() {
            $scope.$broadcast("renderScrollableTable");
        }, 3500);
    }

    $scope.cancelfls = function() {
        $state.go("app.operations.loading.finalloadingsummary");
        localStorage.removeItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
    }

    $scope.printfloadingsummary = function() {
        $(".em").attr('colspan', 8);
        var divContents1 = $("#LoadingSummaryDetailsforSlotWithoutPOl").html();
        var divContents = $("#LoadingSummaryDetails").html();
        var printWindow = window.open('', '', 'height=800,width=1024');
        printWindow.document.open();
        printWindow.document.write('<html><head><style media="all">@page {size: landscape}</style>' + '<style>' + '@media print {body {margin-top:10%;} #section-to-print {position: absolute;left: 0;top: 10px;}}' + '.th-inner{  margin-left: 0px !important;   width: 18px !important; display: inline;}.width_5 {width: 5% !important; }' + '.padding-spac{  padding-top: 5px !important; padding-bottom: 5px !important;}' + '.normal {    padding-top: 10px;padding-bottom: 10px;padding-left: 2px; padding-right: 2px;font-family: Arial, Helvetica, sans-serif;font-size: 8px; font-style: normal;font-weight: normal; color: #000000; text-decoration: none;}.bold {font-family: Arial, Helvetica, sans-serif;font-size: 8px;font-style: normal;  font-weight: bold;  color: #000000; text-decoration: none;  padding-left: 2px;padding-right: 2px;}.subcolor { background-color: #ffffff;  color: #000000;  font-family: Arial, Helvetica, sans-serif;  font-size: 8px;  font-style: normal;  text-decoration: none;}tbody td {text-overflow: ellipsis !important; overflow: hidden !important;}</style></head><body>' + '<div id="section-to-print"><table border=0 cellPadding=0 cellSpacing=0><tr><td>');
        printWindow.document.write('<img src="/MARSALINER/img/marsalogo.png" />');
        printWindow.document.write('</td></tr><tr><td><table border=0 cellspacing=0 cellpadding=0 ><tr><td>');
        printWindow.document.write('<table width=100% border=1 bordercolor="CCCCCC" cellspacing=0 cellpadding=2 align=center><tr><td bgcolor=#ffd06e align=center colspan=42><span class="bold"><font size="3">Final Loading Summary</font></span></td></tr><tr><td colspan="2" class="bold">Vessel</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.vesselName + '</td><td colspan="2" class="bold">Voyage</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.voyage + '</td><td colspan="2" class="bold">Service</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.service + '</td></tr><tr><td colspan="2" class="bold">Activity</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.activity + '</td><td colspan="2" class="bold">Vessel Operator</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.vesseloperator + '</td><td colspan="2" class="bold">Company Location</td><td colspan="2" class="normal">' + $scope.finalloadingSummaryView.companyLocation + '</td> </tr></table>');
        printWindow.document.write(divContents);
        printWindow.document.write('</br></br></br>');
        printWindow.document.write(divContents1);
        printWindow.document.write('</td></tr></table></td></tr>');
        printWindow.document.write('<tr><td style="text-align:center"><span class="normal"><font face="arial"> P.O.Box: 23743,Bank Street, Dubai - UnitedArab Emirates<br>Tel.: 3976222 Fax :3976600 Telex: 46332 SIMA EM e-mail:appsupport@marsaocean.com</font></span></td> </tr></table></div></body></html>');
        printWindow.document.close();

        $(printWindow).ready(function() {
            setTimeout(function() {
                printWindow.print();
            }, (1000));
        });

        $(".em").attr('colspan', 7);
    }
    $scope.Exportfloadingsummary = function(floadingSummary, slotRows, slotSubtotal, slotPol) {
        var exportfinalLoadingSummaryData = {
            'vessel' : floadingSummary.vessel,
            'voyage' : floadingSummary.voyage,
            'polList' : floadingSummary.polList,
            'podList' : $scope.globalfinalLoadingSummary.podList,
            'companyCode' : $scope.globalfinalLoadingSummary.mloshtname,
            'slot' : $scope.globalfinalLoadingSummary.slot,
            'stack' : $scope.globalfinalLoadingSummary.stack,
            'slotIterateBeanExport' : slotRows,
            'slotIterateBeanExportSubTotal' : slotPol,
            'slotFinalTotalExport' : $scope.gradTotalForVesslVoy

        }

        $http.post('app/finalloadingsummary/excelexport', exportfinalLoadingSummaryData).success(function(result) {

            if (result.success) {
                $('#exportXl').append('<a id="flsExcelExport" stype="display:none" href="filePath/' + result.code + '.xlsx" download="' + floadingSummary.voyage + '_FinalLoadingSummary.xlsx"></a>');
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

    $scope.selectedVisibility = [];

    $scope.selectall = false;
    $scope.selectAll = function(checkvalue) {

        angular.forEach($scope.flsmessageHeaderListSame, function(value, index) {
            if (!value.isDefault) {
                value.visible = checkvalue ? true : false;
            }
            if (index === 7) {
                if (checkvalue) {
                    colSpanIndex = colSpanIndex + 1;
                    $(".em").attr('colspan', 8);
                } else {
                    colSpanIndex = colSpanIndex - 1;
                    $(".em").attr('colspan', 7);
                }
            }
        });
        $scope.flsmessageHeaderList = angular.copy($scope.flsmessageHeaderListSame);
        $scope.$broadcast("renderScrollableTable");
    }

    $scope.getSelectedColumn = function(index) {
        var value = $scope.flsmessageHeaderListSame.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }
        if (index.id === "subSlot") {
            if (index.visible) {
                colSpanIndex = colSpanIndex + 1;
                $(".em").attr('colspan', 8);
            } else {
                colSpanIndex = colSpanIndex - 1;
                $(".em").attr('colspan', 7);
            }
        }
        $timeout(function() {
            $scope.$broadcast("renderScrollableTable");
        }, 2);
    };

    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.flsmessageHeaderListSame.indexOf(obj);
        if (index != undefined) {
            $scope.flsmessageHeaderListSame.splice(otherIndex, 1);
            $scope.flsmessageHeaderListSame.splice(index, 0, obj);
        } else if (index = "undefined") {
            $scope.flsmessageHeaderListSame.splice(otherIndex, 1);
            $scope.flsmessageHeaderListSame.splice($scope.flsmessageHeaderListSame.length, 0, obj);
        }
        $scope.listForViewLoadingSummaryDetails1($scope.globalLoadingSummaryDetails);

        $scope.flsmessageHeaderList = angular.copy($scope.flsmessageHeaderListSame);
        $scope.$broadcast("renderScrollableTable");

    };

    // Send Email
    $scope.emailFormat = /^[\W]*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4}[\W]*,{1}[\W]*)*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4})[\W]*$/;
    $scope.sendEmail = function(floadingSummary, slotRows, slotSubtotal, slotPol) {
        var fileName = "";
        if (!utilsService.isUndefinedOrNull(floadingSummary.email)) {
            if (floadingSummary.fileName !== "") {
                fileName = floadingSummary.fileName;
            } else {
                fileName = floadingSummary.voyage;
            }

            var exportfinalLoadingSummaryData = {
                'vessel' : floadingSummary.vessel,
                'vesselName' : floadingSummary.vesselName,
                'voyage' : floadingSummary.voyage,
                'polList' : floadingSummary.polList,
                'podList' : $scope.globalfinalLoadingSummary.podList,
                'email' : floadingSummary.email,
                'slot' : $scope.globalfinalLoadingSummary.slot,
                'stack' : $scope.globalfinalLoadingSummary.stack,
                'fileName' : fileName,
                'slotIterateBeanExport' : slotRows,
                'slotIterateBeanExportSubTotal' : slotPol,
                'slotFinalTotalExport' : $scope.gradTotalForVesslVoy

            }

            $http.post('app/finalloadingsummary/sendMail', exportfinalLoadingSummaryData).success(function(result) {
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
                $scope.getAllocationTues($scope.globalfinalLoadingSummary.vessel, $scope.sectorId);
        }).error(function(data) {
        });

    }

});
app.controller('finalLoadingSummaryHistoryCtrl', function($scope, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties) {

    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        slot : '',
        stack : ''
    }
    $scope.globalfinalLoadingSummary = $stateParams;

    $scope.finalloadingSummaryView = {
        vessel : '',
        voyage : '',
        service : '',
        activity : '',
        vesseloperator : '',
        companyLocation : '',
        pol : '',
        pod : ''
    }
    $scope.finalloadingSummaryView.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryView.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryView.pol = $scope.globalfinalLoadingSummary.pol;

    $scope.getLoadingSummaryDetails = function(finalloadingSummaryvalues) {
        var finalloadingSummaryData = {
            'vessel' : finalloadingSummaryvalues.vessel,
            'voyage' : finalloadingSummaryvalues.voyage,
            'pol' : finalloadingSummaryvalues.pol,
            'pod' : finalloadingSummaryvalues.pod,
            'slot' : finalloadingSummaryvalues.slot,
            'stack' : finalloadingSummaryvalues.stack,
            'methodName' : 'flshistory'

        }
        $http.post('app/finalloadingsummary/viewFlsHistory', finalloadingSummaryData).success(function(result) {
            if (result) {
                $scope.slotList = result.slotHeaderList;
                $scope.finalloadingSummaryView.voyage = result.objflsBean.voyage
                $scope.finalloadingSummaryView.service = result.objflsBean.service
                $scope.finalloadingSummaryView.activity = result.objflsBean.service
                $scope.finalloadingSummaryView.vesseloperator = result.objflsBean.vesselOperator
                $scope.finalloadingSummaryView.companyLocation = result.objflsBean.companyLocation
                $scope.listForViewLoadingSummaryDetails(result.getLoadingSummaryDetails);
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }

    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);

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
        total20s : 0,
        total40s : 0,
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
        total20s : 0,
        total40s : 0,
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
        total20s : 0,
        total40s : 0,
        totalTues : 0,
        weight : 0,
        mH40 : 0,
        dh40 : 0,
        rH40 : 0,
        dI20 : 0,
        dI40 : 0,

        dI40 : 0,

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
    };

    var shtml = "";
    $scope.listForViewLoadingSummaryDetails = function(loadingSummaryListValues) {
        for ( var i = 0; i < loadingSummaryListValues.length; i++) {
            if (i == 0) {
                shtml += "<tr>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pol + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].fpod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].mloName + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].stack + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].slotName + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].m40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].rI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].totalTues + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].dh40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rH40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogslotLoss + " </td>" + "  <td>" + loadingSummaryListValues[i].remarks + " </td>" + "  <td>" + loadingSummaryListValues[i].modifiedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].approvedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].unlockBy + " </td>" + "  <td>" + loadingSummaryListValues[i].loadingId + " </td>" + "</tr>";
                $scope.totalLoadingSummaryFunction(loadingSummaryListValues[i]);
                $scope.grandtotalLoadingSummaryFunction(loadingSummaryListValues[i]);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pol + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].fpod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].mloName + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].stack + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].slotName + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].m40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].rI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].totalTues + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].dh40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rH40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogslotLoss + " </td>" + "  <td>" + loadingSummaryListValues[i].remarks + " </td>" + "  <td>" + loadingSummaryListValues[i].modifiedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].approvedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].unlockBy + " </td>" + "  <td>" + loadingSummaryListValues[i].loadingId + " </td>" + "</tr>";
                        $scope.totalLoadingSummaryFunction(loadingSummaryListValues[i]);
                        $scope.grandtotalLoadingSummaryFunction(loadingSummaryListValues[i]);
                    } else {
                        shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=6 >  Total For " + loadingSummaryListValues[i - 1].pod + "</td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m20 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m40 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m45 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d20 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d40 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d45 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.r20 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.r40 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oog20 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oog40 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rI20 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rI40 + " </td>" + "  <td class='text-right' style='text-align: right;' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.total20s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.total40s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.totalTues + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dh40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.flexi40 + " </td> " + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.im20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.im40 + " </td> "

                        + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oogslotLoss + " </td>"

                        "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(loadingSummaryListValues[i]);
                        $scope.grandtotalLoadingSummaryFunction(loadingSummaryListValues[i]);
                        shtml += "<tr>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pol + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].pod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].fpod + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].mloName + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].stack + " </td>" + "  <td style='text-align: center'>" + loadingSummaryListValues[i].slotName + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].m40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].m45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].d45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].r40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oog40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].rI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].total40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].totalTues + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + loadingSummaryListValues[i].dh40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].rH40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].dI45 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].flexi40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].im40 + " </td>"

                        + "  <td class='text-right' style='text-align: right;' >" + loadingSummaryListValues[i].oogslotLoss + " </td>"

                        + "  <td>" + loadingSummaryListValues[i].remarks + " </td>" + "  <td>" + loadingSummaryListValues[i].modifiedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].approvedBy + " </td>" + "  <td>" + loadingSummaryListValues[i].unlockBy + " </td>" + "  <td>" + loadingSummaryListValues[i].loadingId + " </td>" + "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {
                shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=6 >  Total For " + loadingSummaryListValues[i].pod + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.m45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.d45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.r20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.r40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oog20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oog40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rI40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.total20s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.total40s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.totalTues + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dh40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.rH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.dI45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJtotalLoadingSummary[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJtotalLoadingSummary[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJtotalLoadingSummary[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJtotalLoadingSummary[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.flexi40 + " </td> " + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.im20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.im40 + " </td> "

                + "  <td class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary.oogslotLoss + " </td>" + "</tr>";

                shtml += "<tr class='table_customGrandTotalColor' style='color: blue;'>" + "  <td colspan=6 > Grand Total  </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.m20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.m40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.m45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.d20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.d40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.d45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.r20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.r40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.oog20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.oog40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.rI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.rI40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.total20s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.total40s + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.totalTues + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.weight + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.mH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.dh40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.rH40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.dI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.dI40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.dI45 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.mI20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.mI40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJgrandtotalLoadingSummary[i].odo20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJgrandtotalLoadingSummary[i].odo40 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJgrandtotalLoadingSummary[i].oogi20 + " </td>" + "  <td class='text-right' style='text-align: right;' >" + obJgrandtotalLoadingSummary[i].oogi40 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.flexi20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.flexi40 + " </td> " + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.im20 + " </td>" + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.im40 + " </td> "

                + "  <td class='text-right' style='text-align: right;'>" + $scope.obJgrandtotalLoadingSummary.oogslotLoss + " </td>" + "</tr>";

            }
        }
        $('#viewLoadingSummary').html(shtml);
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
        $scope.obJtotalLoadingSummary.total20s += LoadingSummary.total20
        $scope.obJtotalLoadingSummary.total40s += LoadingSummary.total40
        $scope.obJtotalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.obJtotalLoadingSummary.weight += LoadingSummary.weight
        $scope.obJtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJtotalLoadingSummary.dI40 += LoadingSummary.dI40

        $scope.obJtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

        $scope.obJtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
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
        $scope.obJgrandtotalLoadingSummary.total20s += LoadingSummary.total20
        $scope.obJgrandtotalLoadingSummary.total40s += LoadingSummary.total40
        $scope.obJgrandtotalLoadingSummary.totalTues += LoadingSummary.totalTues
        $scope.obJgrandtotalLoadingSummary.weight += LoadingSummary.weight
        $scope.obJgrandtotalLoadingSummary.mH40 += LoadingSummary.mH40
        $scope.obJgrandtotalLoadingSummary.dh40 += LoadingSummary.dh40
        $scope.obJgrandtotalLoadingSummary.rH40 += LoadingSummary.rH40
        $scope.obJgrandtotalLoadingSummary.dI20 += LoadingSummary.dI20
        $scope.obJgrandtotalLoadingSummary.dI40 += LoadingSummary.dI40

        $scope.obJgrandtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJgrandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJgrandtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJgrandtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJgrandtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJgrandtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJgrandtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

        $scope.obJgrandtotalLoadingSummary.flexi20 += LoadingSummary.flexi20;
        $scope.obJgrandtotalLoadingSummary.flexi40 += LoadingSummary.flexi40;
        $scope.obJgrandtotalLoadingSummary.im20 += LoadingSummary.im20;
        $scope.obJgrandtotalLoadingSummary.im40 += LoadingSummary.im40;
        $scope.obJgrandtotalLoadingSummary.oogslotLoss += LoadingSummary.oogslotLoss;
        $scope.obJgrandtotalLoadingSummary.id = 1
    };

    $scope.cancelfls = function() {
        $state.go("app.operations.loading.finalloadingsummary");
    }

    $scope.printfloadingsummary = function(rows, subtotal, loadingSummaryView) {
        var divContents = $("#LoadingSummaryDetails").html();
        var divContents1 = $("#LoadingSummaryDetailsforSlot").html();
        var printWindow = window.open('', '', 'height=400,width=800');
        printWindow.document.write('<html><head>');
        printWindow.document.write('</head><body>');
        printWindow.document.write(divContents);
        printWindow.document.write('</br></br></br></br></br></br></br>');
        printWindow.document.write(divContents1);
        printWindow.document.write('</body></html>');
        printWindow.document.close();
        printWindow.print();
    }
    $scope.Exportfloadingsummary = function(floadingSummary, slotRows, slotSubtotal) {
        var exportfinalLoadingSummaryData = {
            'vessel' : floadingSummary.vessel,
            'voyage' : floadingSummary.voyage,
            'pol' : floadingSummary.pol,
            'slotIterateBeanExport' : slotRows,
            'slotSubTotalExport' : slotSubtotal
        }

        $http.post('app/finalloadingsummary/excelexportHistory', exportfinalLoadingSummaryData).success(function(result) {

            if (result.success) {
                $('#exportXl').append('<a id="flsExcelExport" stype="display:none" href="filePath/FinalLoadingSummaryHistory.xlsx" download="FinalLoadingSummaryHistory.xlsx"></a>');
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

});
app.controller('finalLoadingSummaryContainerCtrl', function($scope, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, LoadingSummaryErrorService, flsPolPodObject) {

    $('#FinalLoadingSummarySubmit').hide();
    $('#FinalLoadingSummaryDF').hide();
    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        fpod : '',
        subslot : '',
        mloshtname:'',
        slot : '',
        stack : '',
        polList : [],
        podList : [],
        method : ''
    }
    $scope.globalfinalLoadingSummary = $stateParams;

    var ListObj = flsPolPodObject.getPortObject();
    $scope.globalfinalLoadingSummary.polList = ListObj.polList === "" ? [] : ListObj.polList;
    $scope.globalfinalLoadingSummary.podList = ListObj.podList === "" ? [] : ListObj.podList;

    $scope.finalloadingSummaryContainer = {
        vessel : '',
        voyage : '',
        service : '',
        activity : '',
        uniqueContPAir : '',
        vesseloperator : '',
        companyLocation : '',
        pol : '',
        pod : ''
    }
    $scope.finalloadingSummaryContainer.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryContainer.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryContainer.pol = $scope.globalfinalLoadingSummary.pol;

    $scope.getLoadingSummaryDetails = function(finalloadingSummaryvalues) {
        $scope.listForLoadingSummaryDetails = [];
        var finalloadingSummaryData = {
            'vessel' : finalloadingSummaryvalues.vessel,
            'voyage' : finalloadingSummaryvalues.voyage,
            'polList' : finalloadingSummaryvalues.polList,
            'podList' : finalloadingSummaryvalues.podList,
            'subslot' : finalloadingSummaryvalues.subslot,
            'fpod' : finalloadingSummaryvalues.fpod,
            'mloshtname' : finalloadingSummaryvalues.mloshtname,
            'slot' : finalloadingSummaryvalues.slot,
            'stack' : finalloadingSummaryvalues.stack,
            'methodName' : finalloadingSummaryvalues.method === "0" ? 'containerMap' :  'tscontainerMap',
            'sid' : 0
        }
        
        $http.post('app/finalloadingsummary/viewSubmitReport', finalloadingSummaryData).success(function(result) {
            console.log(result);
            if (result.success) {
                console.log(result);
                $scope.slotList = result.slotHeaderList;
                $scope.finalloadingSummaryContainer.voyage = result.objflsBean.voyage;
                $scope.finalloadingSummaryContainer.activity = result.objflsBean.activity;
                $scope.finalloadingSummaryContainer.vesseloperator = result.objflsBean.vesselOperator;
                $scope.finalloadingSummaryContainer.vesselName = result.objflsBean.vesselName;
                $scope.finalloadingSummaryContainer.companyLocation = result.objflsBean.companyLocation
                $scope.finalloadingSummaryContainer.uniqueContPAir = result.uniqueContainerpair;
                var rowObj = $filter('filter')(result.getLoadingSummaryDetailsWthCont, {
                    slotStatusFlag : false
                }, true);
                if (rowObj != undefined)
                    if (rowObj.length > 0) {
                        $scope.listForLoadingSummaryDetails = rowObj;
                    } else {
                        $scope.errorValue = LoadingSummaryErrorService.errorName("RecordsEmpty");
                        $scope.openErrorDialog($scope.errorValue);
                    }

            } else {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);

    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.operations.loading.finalloadingsummary");
    }

    $scope.expandForContainerDetails = function(index, objlistLoadingSummary, finalloadingSummaryvalues) {
        var jsonData = {
            'vesselId' : finalloadingSummaryvalues.vessel,
            'voyage' : finalloadingSummaryvalues.voyage,
            'pol' : objlistLoadingSummary.pol,
            'pod' : objlistLoadingSummary.pod,
            'mloCode' : objlistLoadingSummary.mlo,
            'slotCode' : objlistLoadingSummary.slotId,
            'stackType' : objlistLoadingSummary.stack,
            'fpod' : objlistLoadingSummary.fpod,

        }
        $http.post('app/finalloadingsummary/containerMapValues', jsonData).success(function(result) {
            if (result) {
                $scope.openContainerPopup(result.containerMapValues)
            } else {
                logger.log("No Container Details");
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.openContainerPopup = function(containerlist) {
        $scope.rowContainerList = containerlist;
        ngDialog.open({
            template : 'containerPopup',
            className : 'ngdialog-theme-default',
            scope : $scope,

        });
    }
    $scope.closeContainerDialog = function() {
        ngDialog.close();

    }

    $scope.cancelfls = function() {
        $state.go("app.operations.loading.finalloadingsummary");
    }

    $scope.onchangeContainerCheck = function(parentIndex, rowIndex, containerConfrm, rowList) {
        if (angular.lowercase($scope.listForLoadingSummaryDetails[parentIndex].remarks).match("bundle")) {
            $scope.bundleMap(parentIndex, rowIndex, containerConfrm, rowList);
        } else {
            var globalRowCount = 0;
            if (containerConfrm) {
                angular.forEach($scope.listForLoadingSummaryDetails[parentIndex], function(value, index) {
                    if (index.toUpperCase() === rowList.typeId) {
                        if (value > 0) {
                            $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[rowIndex].containerMap = false;
                            var rowObj1 = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                typeId : index.toUpperCase(),
                                containerMap : true,
                                containerMapDisabled : false
                            }, true);

                            var rowObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                typeId : index.toUpperCase(),
                                containerMap : false,
                                containerMapDisabled : false
                            }, true);

                            if (index === "m20") {
                                var temp20 = value - $scope.listForLoadingSummaryDetails[parentIndex].mI20;
                                value = (temp20 === 0) ? value : temp20;
                            }
                            if (index === "m40") {
                                var temp40 = value - $scope.listForLoadingSummaryDetails[parentIndex].mI40;
                                value = (temp40 === 0) ? value : temp40;
                            }
                            if (index === "d20") {
                                var tempd20 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI20;
                                value = (tempd20 === 0) ? value : tempd20;
                                /*if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog20 > 0) {
                                    value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog20;
                                }*/
                            }
                            if (index === "d40") {
                                var tempd40 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI40;
                                value = (tempd40 === 0) ? value : tempd40;
                                /*if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog40 > 0) {
                                    value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog40;
                                }*/
                            }

                            if (index === "d45") {
                                var tempd40 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI45;
                                value = (tempd40 === 0) ? value : tempd40;
                                /*if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog40 > 0) {
                                    value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog40;
                                }*/
                            }

                            // rowObj.length <= value &&
                            if (rowObj1.length < value && rowObj.length !== 0) {
                                $scope.listForLoadingSummaryDetails[parentIndex].defaultcheckBoxId = true;
                                $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[rowIndex].containerMap = true;
                                for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                                    var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                                        containerno : rowList.containerno,
                                        containerMap : false,
                                        containerMapDisabled : false,
                                        //slNO : rowList.slotMsgDtlId
                                        slotMsgDtlId : rowList.slotMsgDtlId
                                    }, true);
                                    if (containerDisable != undefined)
                                        if (containerDisable.length > 0) {
                                            if (rowList.loadingId !== containerDisable[0].loadingId) {
                                                var disablindx = containerDisable[0].rowCount;
                                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;
                                            }
                                        }
                                }
                            } else {
                                $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[rowIndex].containerMap = false;
                            }

                        } else {
                            $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[rowIndex].containerMap = false;
                        }
                    }
                });

            } else if (!containerConfrm) {
                var obj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                    containerMap : true
                }, true);
                if (obj.length === 0) {
                    $scope.listForLoadingSummaryDetails[parentIndex].defaultcheckBoxId = false;
                }
                for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                    var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                        containerno : rowList.containerno
                    }, true);
                    if (containerDisable != undefined)
                        if (containerDisable.length > 0) {
                            if (rowList.loadingId !== containerDisable[0].loadingId) {
                                var disablindx = containerDisable[0].rowCount;
                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                            }
                        }
                }
            }
        }
    };
    $scope.bundleMap = function(partIndx, rwIndx, containerConfrm, rowList) {
        if (containerConfrm) {
            $scope.listForLoadingSummaryDetails[partIndx].defaultcheckBoxId = true;
            for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                    containerno : rowList.containerno,
                    containerMap : false,
                    containerMapDisabled : false,
                    //slNO : rowList.slNO
                    slotMsgDtlId : rowList.slotMsgDtlId
                }, true);
                if (containerDisable != undefined)
                    if (containerDisable.length > 0 && angular.lowercase(containerDisable[0].remarks).match("bundle")) {
                        if ((rowList.loadingId !== containerDisable[0].loadingId)) {
                            var disablindx = containerDisable[0].rowCount;
                            $scope.listForLoadingSummaryDetails[partIndx].finalloadingSummarContBean[rwIndx].containerMap = true;
                            $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;
                        }
                    }
            }
        } else if (!containerConfrm) {
            var obj = $filter('filter')($scope.listForLoadingSummaryDetails[partIndx].finalloadingSummarContBean, {
                containerMap : true
            }, true);
            if (obj.length === 0) {
                $scope.listForLoadingSummaryDetails[partIndx].defaultcheckBoxId = false;
            }
            for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                    containerno : rowList.containerno
                }, true);
                if (containerDisable != undefined)
                    if (containerDisable.length > 0) {
                        if (rowList.loadingId !== containerDisable[0].loadingId) {
                            var disablindx = containerDisable[0].rowCount;
                            $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                        }
                    }
            }
        }
    };
    $scope.onchangeContainerCheck1 = function(parentIndex, containerConfrm, parentRowValue) {
        //$timeout.cancel(100000000);
        var length;
        var toselect;
        if (angular.lowercase($scope.listForLoadingSummaryDetails[parentIndex].remarks).match("bundle")) {
            $scope.bundleMapList(parentIndex, containerConfrm, parentRowValue);
        } else {
            var globalRowCount = 1;
            if (containerConfrm) {
                angular.forEach($scope.listForLoadingSummaryDetails[parentIndex], function(value, index) {
                    globalRowCount = 1;
                    if (value > 0) {
                           length = $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean.length;
                           if ($scope.listForLoadingSummaryDetails[parentIndex].special === 'DAMAGED UNIT') {
                               if ($scope.listForLoadingSummaryDetails[parentIndex].m20 > 0 && index === 'm20') {
                                   var arryObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                       typeId : 'OOG20',
                                       containerMap : false,
                                       containerMapDisabled : false
                                   }, true);                                   
                               } else if ($scope.listForLoadingSummaryDetails[parentIndex].m40 > 0 && index === 'm40') {
                                   var arryObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                       typeId : 'OOG40',
                                       containerMap : false,
                                       containerMapDisabled : false
                                   }, true);                                   
                               } else {
                                   var arryObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                       typeId : index.toUpperCase(),
                                       containerMap : false,
                                       containerMapDisabled : false
                                   }, true);                                   
                               }                            
                           } else {
                               var arryObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                                   typeId : index.toUpperCase(),
                                   containerMap : false,
                                   containerMapDisabled : false
                               }, true);
                           }
                        if (arryObj != undefined) {

                            if (arryObj.length > 0) {
                                if (index === "m20") {
                                    var temp20 = value - $scope.listForLoadingSummaryDetails[parentIndex].mI20;
                                    value = (temp20 === 0) ? value : temp20;
                                }
                                if (index === "m40") {
                                    var temp40 = value - $scope.listForLoadingSummaryDetails[parentIndex].mI40;
                                    value = (temp40 === 0) ? value : temp40;
                                }
                                if (index === "d20") {
                                    var tempd20 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI20;
                                    value = (tempd20 === 0) ? value : tempd20;
                                   /* if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog20 > 0) {
                                        value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog20;
                                    }*/
                                }
                                if (index === "d40") {
                                    var tempd40 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI40;
                                    value = (tempd40 === 0) ? value : tempd40;
                                  /*  if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog40 > 0) {
                                        value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog40;
                                    }*/
                                }

                                if (index === "d45") {
                                    var tempd40 = value - $scope.listForLoadingSummaryDetails[parentIndex].dI45;
                                    value = (tempd40 === 0) ? value : tempd40;
                                    /*if ($scope.listForLoadingSummaryDetails[parentIndex].special === "Nil Slot Loss" && $scope.listForLoadingSummaryDetails[parentIndex].oog40 > 0) {
                                        value = value + $scope.listForLoadingSummaryDetails[parentIndex].oog40;
                                    }*/
                                }
                                
                                var wono = $scope.listForLoadingSummaryDetails[parentIndex].woNumber.toUpperCase();
                                
                                if(wono!=undefined && wono!='' && (wono.includes("EX.VOY:") || wono.includes("CARCNT"))){
                                    toselect = value;
                                    value = length;
                                }
                                
                                for ( var index = 0; index < arryObj.length; index++) {

                                    if (globalRowCount <= value) {
                                        var indx = arryObj[index].rowCount;
                                        var globalloadingId = arryObj[index].loadingId;
                                        
                                        /*if(wono.includes("EX.VOY:")){
                                            if (globalRowCount <= toselect) {
                                                $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[indx].containerMap = true;
                                            }
                                        }else{
                                            $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[indx].containerMap = true;
                                        }*/
                                        $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[indx].containerMap = true;
                                        globalRowCount = globalRowCount + 1;
                                        for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                                            var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                                                containerno : arryObj[index].containerno
                                            }, true);
                                            if (containerDisable != undefined)
                                                if (containerDisable.length > 0) {
                                                    if (globalloadingId !== containerDisable[0].loadingId) {
                                                        var disablindx = containerDisable[0].rowCount;
                                                        /*if(wono.includes("EX.VOY:")){
                                                            if (globalRowCount <= toselect) {
                                                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;
                                                            }
                                                        }else{
                                                            $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;
                                                        }*/
                                                        $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;

                                                         if((containerDisable[0].remarks!=null && containerDisable[0].remarks!=undefined && wono!=null && wono!=undefined)&& (containerDisable[0].remarks.replace(/\s/g, '').toUpperCase().indexOf(wono.replace(/\s/g, '').toUpperCase())==-1) && wono.replace(/\s/g, '').indexOf("EX.VOY:")!=-1 ){
                                                          //wono.includes("EX.VOY:")
                                                          //  if(!(containerDisable[0].remarks.toUpperCase().includes(wono))){
                                                             globalRowCount = globalRowCount -1;
                                                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                                                                $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[disablindx].containerMap = false;
                                                                
                                                           // }
                                                        }

                                                        if(wono.replace(/\s/g, '').toUpperCase().indexOf("CARCNT")!=-1 &&   (containerDisable[0].remarks.replace(/\s/g, '').toUpperCase().indexOf(wono.replace(/\s/g, '').toUpperCase())==-1) && (containerDisable[0].remarks!=null && containerDisable[0].remarks!=undefined && wono!=null && wono!=undefined)){ 
                                                         //wono.includes("CARCNT")
                                                         //   if(!(containerDisable[0].remarks.toUpperCase().includes(wono))){
                                                            globalRowCount = globalRowCount -1;
                                                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                                                                $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[disablindx].containerMap = false;
                                                           // }
                                                        } 
                                                    }
                                                }                                            
                                        }
                                    }
                                }

                            }
                        }
                    }
                });

            } else if (!containerConfrm) {

                angular.forEach($scope.listForLoadingSummaryDetails[parentIndex], function(value, index) {
                    if (value > 0) {
                        var arryObj = $filter('filter')($scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean, {
                            typeId : index.toUpperCase()
                        }, true);
                        if (arryObj != undefined)
                            if (arryObj.length > 0) {
                                for ( var index = 0; index < arryObj.length; index++) {
                                    var indx = arryObj[index].rowCount;
                                    var globalloadingId = arryObj[index].loadingId;
                                    $scope.listForLoadingSummaryDetails[parentIndex].finalloadingSummarContBean[indx].containerMap = false;
                                    for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                                        var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                                            containerno : arryObj[index].containerno,
                                            //slNO : arryObj[index].slNO
                                            slotMsgDtlId : arryObj[index].slotMsgDtlId
                                        }, true);
                                        if (containerDisable != undefined)
                                            if (containerDisable.length > 0) {
                                                if (globalloadingId !== containerDisable[0].loadingId) {
                                                    var disablindx = containerDisable[0].rowCount;
                                                    $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                                                }
                                            }
                                    }

                                }
                            }
                    }
                });
            }
        }
    }

    $scope.bundleMapList = function(parntIndx, valCheckd, rowParentObj) {
        if (valCheckd) {
            var arryObj = $filter('filter')(rowParentObj.finalloadingSummarContBean, {
                containerMap : false,
                containerMapDisabled : false
            }, true);
            if (arryObj != undefined)
                for ( var index = 0; index < arryObj.length; index++) {
                    if (angular.lowercase(arryObj[index].remarks).match("bundle")) {
                        var indx = arryObj[index].rowCount;
                        var globalloadingId = arryObj[index].loadingId;
                        $scope.listForLoadingSummaryDetails[parntIndx].finalloadingSummarContBean[indx].containerMap = true;
                        for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                            var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                                containerno : arryObj[index].containerno,
                                //slNO : arryObj[index].slNO
                                slotMsgDtlId : arryObj[index].slotMsgDtlId
                            }, true);
                            if (containerDisable != undefined)
                                if (containerDisable.length > 0) {
                                    if (globalloadingId !== containerDisable[0].loadingId) {
                                        var disablindx = containerDisable[0].rowCount;
                                        $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = true;
                                    }
                                }
                        }

                    }
                }

        } else if (!valCheckd) {
            angular.forEach($scope.listForLoadingSummaryDetails[parntIndx], function(value, index) {
                if (value > 0) {
                    var arryObj = $filter('filter')(rowParentObj.finalloadingSummarContBean, {
                        containerMap : true,
                        containerMapDisabled : false
                    }, true);
                    if (arryObj != undefined)
                        if (arryObj.length > 0) {
                            for ( var index = 0; index < arryObj.length; index++) {
                                var indx = arryObj[index].rowCount;
                                var globalloadingId = arryObj[index].loadingId;
                                $scope.listForLoadingSummaryDetails[parntIndx].finalloadingSummarContBean[indx].containerMap = false;
                                for ( var i = 0; i < $scope.listForLoadingSummaryDetails.length; i++) {
                                    var containerDisable = $filter('filter')($scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean, {
                                        containerno : arryObj[index].containerno,
                                        //slNO : arryObj[index].slNO
                                        slotMsgDtlId : arryObj[index].slotMsgDtlId
                                    }, true);
                                    if (containerDisable != undefined)
                                        if (containerDisable.length > 0) {
                                            if (globalloadingId !== containerDisable[0].loadingId) {
                                                var disablindx = containerDisable[0].rowCount;
                                                $scope.listForLoadingSummaryDetails[i].finalloadingSummarContBean[disablindx].containerMapDisabled = false;
                                            }
                                        }
                                }

                            }
                        }
                }
            });
        }
    };

    $scope.containerMap = function(listFlsDetails,methodid) {
        var error = "";
        angular.forEach($scope.finalloadingSummaryContainer.uniqueContPAir, function(val, key) {
            var contPairObj = $filter('filter')(listFlsDetails, {
                containerPairID : val,
            }, true);

            if (contPairObj.length > 1) {
                angular.forEach(contPairObj, function(innrValue, innrKey) {
                    if (!angular.lowercase(innrValue.remarks).match("bundle")) {
                        if (innrValue.finalloadingSummarContBean.length > 0) {
                            var contPairObjeach = $filter('filter')(innrValue.finalloadingSummarContBean, {
                                containerMap : true
                            }, true);

                            if ((innrValue.total20 + innrValue.total40) !== contPairObjeach.length) {
                                var tot2040 = innrValue.total20 + innrValue.total40;
                                error += "<li>" + innrValue.loadingId + " -- Required - " + tot2040 + " , Mapped Container " + contPairObjeach.length + " or Please Upload the Slot message !</li>"
                            }
                        } else {
                            error += "<li>" + innrValue.loadingId + " -- Please Upload the Slot Message and Map the Container Details!</li>"
                        }
                    }
                });
            }
        });

        if (error !== "") {
            logger.logError(error);
        } else {
            var mappedFlsList = $filter('filter')(listFlsDetails, {
                defaultcheckBoxId : true
            }, true);
            if (mappedFlsList.length > 0 && mappedFlsList != undefined) {
                angular.forEach(mappedFlsList, function(innrValue, innrKey) {
                    if (innrValue.finalloadingSummarContBean.length > 0 && !angular.lowercase(innrValue.remarks).match("bundle")) {
                        var contPairObjeach = $filter('filter')(innrValue.finalloadingSummarContBean, {
                            containerMap : true
                        }, true);

                        if ((innrValue.total20 + innrValue.total40) !== contPairObjeach.length) {
                            var tot2040 = innrValue.total20 + innrValue.total40;
                            error += "<li>" + innrValue.loadingId + " -- Required - " + tot2040 + " , Mapped Container " + contPairObjeach.length + " or Please Upload the Slot message !</li>"
                        }
                    }

                });
            }
            if (error !== "") {
                logger.logError(error);
            } else {
                var jsonData = {
                    'loadingsummCont' : listFlsDetails,
                     'methodId': methodid
                }
                console.log(jsonData);
                $http.post('app/finalloadingsummary/updatecontainerMapValues', jsonData).success(function(result) {
                    if (result.success) {
                        logger.logSuccess("Updated Successfully")
                        $state.go("app.operations.loading.finalloadingsummary");
                    } else if (!result.success && result.message != null && result.message != undefined  && result.message != '') {
                        logger.logError(result.message);
                        $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);
                    } else {
                        logger.log("Not Updated");
                    }
                }).error(function(data) {
                    console.log("data" + data);
                });
            }

        }
    };
});
app.controller('finalLoadingSummaryTsDtlCtrl', function($scope, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, LoadingSummaryErrorService, flsPolPodObject) {
    var BkNo = $stateParams.BkNo;    
    if(BkNo != undefined && BkNo != ''){
        $http.get('transhipment/summary/bookingsummaryFLS?BkNo='+ BkNo+'').success(function(data) {
            $scope.lBookingSummary = data.lBookingSummary; 
        })
    }
    
})
app.controller('finalLoadingSummaryDFCtrl', function($scope, $compile, $window, $timeout, $state, $stateParams, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $filter, sharedProperties, LoadingSummaryErrorService, flsPolPodObject) {


    $('#FinalLoadingSummaryConatiner').hide();
    $('#FinalLoadingSummarySubmit').hide();
    
    
    $scope.globalfinalLoadingSummary = {
        vessel : '',
        voyage : '',
        pol : '',
        pod : '',
        fpod : '',
        mloshtname : '',
        subslot : '',
        slot : '',
        stack : '',
        sid : '',
        sec : '',
        polList : [],
        podList : []
    }
    $scope.globalfinalLoadingSummary = $stateParams;
    
//    var emptyObj = {};
//    if (!angular.equals(flsPolPodObject.getPortObject(), emptyObj)) {
//        localStorage.setItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec, JSON.stringify(flsPolPodObject.getPortObject()));
//        var list = flsPolPodObject.getPortObject();
//        $scope.globalfinalLoadingSummary.polList = list.polList === "" ? [] : list.polList;
//        $scope.globalfinalLoadingSummary.podList = list.podList === "" ? [] : list.podList;
//    } else {
//        var retrievedObject = localStorage.getItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
//        var list = JSON.parse(retrievedObject);
//        $scope.globalfinalLoadingSummary.polList = list.polList === "" ? [] : list.polList;
//        $scope.globalfinalLoadingSummary.podList = list.podList === "" ? [] : list.podList;
//    }

    $scope.isCollapsed = true;

    $('#LoadingSummaryDetailsforSlotWithoutPOlDF').hide();

    $scope.finalloadingSummaryView = {
        vesselName : '',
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
    
    $scope.finalloadingSummaryView.vessel = $scope.globalfinalLoadingSummary.vessel;
    $scope.finalloadingSummaryView.voyage = $scope.globalfinalLoadingSummary.voyage;
    $scope.finalloadingSummaryView.polList = $scope.globalfinalLoadingSummary.polList;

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
            'polList' : finalloadingSummaryvalues.polList,
            'podList' : finalloadingSummaryvalues.podList,
            'slot' : finalloadingSummaryvalues.slot,
            'subslot' : finalloadingSummaryvalues.subslot,
            'fpod' : finalloadingSummaryvalues.fpod,
            'mloshtname' : finalloadingSummaryvalues.mloshtname,
            'stack' : $scope.globalfinalLoadingSummary.stack,
            'methodName' : 'flsSubmitDF',
            'sid' : $scope.globalfinalLoadingSummary.sid
        }

        $http.post('app/finalloadingsummary/viewSubmitReport', finalloadingSummaryData).success(function(result) {

            if (result.success) {

                $scope.slotList = result.slotHeaderList;
                $scope.finalloadingSummaryView.voyage = result.objflsBean.voyage
                $scope.finalloadingSummaryView.service = result.objflsBean.service
                $scope.finalloadingSummaryView.activity = result.objflsBean.activity
                $scope.finalloadingSummaryView.vesseloperator = result.objflsBean.vesselOperator
                $scope.finalloadingSummaryView.vesselName = result.objflsBean.vesselName;

                $scope.finalloadingSummaryView.companyLocation = result.objflsBean.companyLocation
                $scope.flsmessageHeaderList = result.headerList;
                $scope.flsmessageHeaderListSame = result.headerList;
                $scope.globalLoadingSummaryDetails = result.getLoadingSummaryDetailsWthCont;
                $scope.listForViewLoadingSummaryDetails1(result.getLoadingSummaryDetailsWthCont);
                $scope.listForSlotWiseTable1(result.slotTotalLoadingSummary, result.slotHeaderList, result.slotPortWiseLoadingSummary);
                //$scope.getAllocationTues(finalloadingSummaryvalues.vessel, $scope.sectorId);
                $scope.utilizedTues(finalloadingSummaryData);
                $('#LoadingSummaryDetailsforSlotWithoutPOlDF').show();
            } else {
                $scope.errorCode = LoadingSummaryErrorService.errorCodes(result.errors);
                $scope.errorValue = LoadingSummaryErrorService.errorName($scope.errorCode);
                $scope.openErrorDialog($scope.errorValue);
            }
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.getLoadingSummaryDetails($scope.globalfinalLoadingSummary);

    $timeout(function() {
        $scope.$broadcast("renderScrollableTable");
    }, 2);
    $scope.openErrorDialog = function(errorValue) {
        $scope.errorName = errorValue;
        ngDialog.open({
            template : 'myModalContentl',
            scope : $scope,

        });
    }
    $scope.closeErrorDialog = function() {
        ngDialog.close();
        $state.go("app.salesmarketing.deadfreight.deadFreightQuotation");
        localStorage.removeItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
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
        slotStatusFlag : '',
        exvoyage : '',
        polIsoCode : '',
        podIsoCode : '',
        fpodIsoCode : '',
        shipment : '',
        originalPol : '',
        originalPod : '',
        slotStatusFlag1 : '',
        woNumber : '',
        invoiceTo : '',
        billingTerms:'',
        loadingId :'',
        bookDetailId :''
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
    };

    /***************************************************************************
     * Loading Details WIth Pol
     */
    var colSpanIndex = 7;
    var shtml = "";
    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        $scope.obJgrandtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
        shtml = "";
        for ( var i = 0; i < loadingSummaryListValues.length; i++) {
            var listValue = loadingSummaryListValues[i];
            var flsFlag = listValue.flag >= 3 ? 'fls_flag_or_Color' : (listValue.flag == 2 ? 'fls_flag_Bl_Color' : (listValue.flag == 1 && listValue.shipment.includes('CY/FO') ? 'fls_flag_CYFO_Color' : (listValue.flag === 1 ? 'fls_flag_Gr_Color' : '')));
            if (i == 0) {
                shtml += "<tr class=" + flsFlag + ">"
                for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                    if ((index >= 8 && index <= 40) || index >= 49) {
                        if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                            if (listValue.totalTues === 0 && listValue[$scope.flsmessageHeaderList[index].id]) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span ><i class='fa  fa-thumbs-up  text-warning'></i></span> </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                            }
                        } else {
                            if(index==9){
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                            }else{
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                            }
                        }
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal ' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";
                $scope.totalLoadingSummaryFunction(listValue);
                $scope.grandtotalLoadingSummaryFunction(listValue);
            } else {
                if (i < loadingSummaryListValues.length) {
                    if (loadingSummaryListValues[i].pod === loadingSummaryListValues[i - 1].pod && loadingSummaryListValues[i].pol === loadingSummaryListValues[i - 1].pol) {
                        shtml += "<tr class=" + flsFlag + ">"
                        for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 8 && index <= 40) || index >= 49) {
                                if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                                    if (listValue.totalTues === 0 && listValue[$scope.flsmessageHeaderList[index].id]) {
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span ><i class='fa  fa-thumbs-up  text-warning'></i></span> </td>"
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                    }
                                } else {
                                    if(index==9){
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                                    }else{
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                                    }
                                }
                            } else if (index == 0 || index == 1) {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > </td>"
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal ' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {
                        shtml += "<tr> <td  colspan=61 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp; to &nbsp;&nbsp; " + loadingSummaryListValues[i - 1].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i - 1].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i - 1].approvedDt + "</td></tr>" + "<tr class='table_customColors normal' style='color: red;'>" + "  <td colspan=" + colSpanIndex + " class='em'>  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                            shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr class=" + flsFlag + ">"
                        for ( var index = 0; index < $scope.flsmessageHeaderList.length; index++) {
                            if ((index >= 8 && index <= 40) || index >= 49) {
                                if (listValue[$scope.flsmessageHeaderList[index].id] === true || listValue[$scope.flsmessageHeaderList[index].id] === false) {
                                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsmessageHeaderList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                } else {
                                    if(index==9){
//                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' ><a  target='_blank' href='#/operations/loading/fls/viewTdDet/"+listValue[$scope.flsmessageHeaderList[index].id]+"'>" + listValue[$scope.flsmessageHeaderList[index].id] + "</a> </td>"
                                    }else{
                                        shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;' >" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"    
                                    }
                                }
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='normal '>" + listValue[$scope.flsmessageHeaderList[index].id] + " </td>"
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr> <td colspan=61 class='normal'>Sailing Date for &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp; To &nbsp;&nbsp; " + loadingSummaryListValues[i].pod + "&nbsp; is : &nbsp;" + loadingSummaryListValues[i].sailingDate + "&nbsp;&nbsp;&nbsp;&nbsp; Approved Date : &nbsp;" + loadingSummaryListValues[i].approvedDt + "</td></tr>" + "<tr class='table_customColors normal' style='color: red;'>" + "  <td data-ng-class={hide:(!flsmessageHeaderList[0].visible)} colspan=" + colSpanIndex + " class='em' >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp To &nbsp;&nbsp" + loadingSummaryListValues[i].pod + "</td>"
                for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                }
                shtml += "</tr>";

                shtml += "<tr class='table_customGrandTotalColor normal' style='color: blue;'>" + "<td colspan=" + colSpanIndex + " class='em' > Grand Total  </td>"
                for ( var index = 8; index < $scope.flsmessageHeaderList.length; index++) {
                    shtml += "  <td data-ng-class={hide:(!flsmessageHeaderList[" + index + "].visible)} class='text-right normal ' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsmessageHeaderList[index].id] + " </td>"
                }
                shtml += "</tr>";

            }
        }
        $('#viewLoadingSummaryDF').empty();
        $('#viewLoadingSummaryDF').append($compile(shtml)($scope));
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

        $scope.obJtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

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

        $scope.obJgrandtotalLoadingSummary.dI45 += LoadingSummary.dI45

        $scope.obJgrandtotalLoadingSummary.mI20 += LoadingSummary.mI20
        $scope.obJgrandtotalLoadingSummary.mI40 += LoadingSummary.mI40

        $scope.obJgrandtotalLoadingSummary.odo20 += LoadingSummary.odo20
        $scope.obJgrandtotalLoadingSummary.odo40 += LoadingSummary.odo40
        $scope.obJgrandtotalLoadingSummary.oogi20 += LoadingSummary.oogi20
        $scope.obJgrandtotalLoadingSummary.oogi40 += LoadingSummary.oogi40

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

    function createObject(obj) {
        var newObj = {};
        var keys = Object.keys(obj);
        for ( var i = 0; i < keys.length; i++) {
            keys[i] = keys[i].replace(/"/g, "");
            newObj[keys[i]] = 0;
        }
        return newObj;
    }

    function createObject1(obj, slotObject) {
        var newObj = {};
        var keys = Object.keys(obj);
        for ( var i = 0; i < keys.length; i++) {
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
        for ( var portIndex = 0; portIndex < portlist.length; portIndex++) {
            for ( var i = 0; i < loadingSummaryslotList.length; i++) {
                if ((portlist[portIndex].pol === loadingSummaryslotList[i].pol) && (portlist[portIndex].pod === loadingSummaryslotList[i].pod) && (portlist[portIndex].polSeq === loadingSummaryslotList[i].polSeq)) {
                    var obj = $filter('filter')(loadingSummaryslotList, {
                        pol : loadingSummaryslotList[i].pol,
                        pod : loadingSummaryslotList[i].pod,
                        polSeq : loadingSummaryslotList[i].polSeq
                    }, true);
                    if (obj.length > 1) {
                        $scope.slotRowWiseObject.pol = portlist[portIndex].pol;
                        $scope.slotRowWiseObject.pod = portlist[portIndex].pod;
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
                            $scope.slotRowWiseObject.slotName = slotList[m].slotName;
                            if (checkdata[m])
                                $scope.slotRowWiseObject.slotList.push(checkdata[m]);
                            else {
                                $scope.newObj = createObject1(loadingSummaryslotList[i], slotList[m]);
                                $scope.slotRowWiseObject.slotList.push($scope.newObj);
                                $scope.newObj = {};
                                // $scope.slotRowWiseObject.slotList.push($scope.globalPushObj);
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
                        for ( var m = 0; m < slotList.length; m++) {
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
        for ( var k = 0; k < rowObject.length; k++) {

            var foundItem = $filter('filter')($scope.samePol, {
                portSequence : rowObject[k].portSequence
            }, true)[0];
            var index = $scope.samePol.indexOf(foundItem);

            if (index > -1) {

                for ( var i = 0; i < rowObject[k].slotList.length; i++) {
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
                for ( var g = 0; g < slotList.length; g++) {
                    tempObj.slotSubTotalList.push(slotList[g]);
                }
                rowObject1[k]['subTotal'] = tempObj;
                rowObject1[k]['repeat'] = true;
                $scope.samePol.push(tempObj);

            }

        }

        for ( var k = 0; k < rowObject.length; k++) {
            var foundItem2 = $filter('filter')(portlist, {
                polSeq : rowObject[k].portSequence
            }, true);
            var fi = $filter('filter')($scope.samePol, {
                portSequence : portlist[k].polSeq
            }, true)[0];
            var index = $scope.samePol.indexOf(fi);
            if (foundItem2.length > -1) {
                for ( var m = 0; m < foundItem2.length; m++) {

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
        for ( var i = 0; i < grandTotalList.length; i++) {
            for ( var j = 0; j < grandTotalList[i].slotSubTotalList.length; j++) {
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
        
        $timeout(function() {
            $scope.$broadcast("renderScrollableTable");
        }, 3500);
    }

    $scope.cancelfls = function() {
        $state.go("app.salesmarketing.deadfreight.deadFreightQuotation");
        localStorage.removeItem('listPortDtls_' + $scope.globalfinalLoadingSummary.sec);
    }
 
    $scope.selectedVisibility = [];

    $scope.selectall = false;
    $scope.selectAll = function(checkvalue) {

        angular.forEach($scope.flsmessageHeaderListSame, function(value, index) {
            if (!value.isDefault) {
                value.visible = checkvalue ? true : false;
            }
            if (index === 7) {
                if (checkvalue) {
                    colSpanIndex = colSpanIndex + 1;
                    $(".em").attr('colspan', 8);
                } else {
                    colSpanIndex = colSpanIndex - 1;
                    $(".em").attr('colspan', 7);
                }
            }
        });
        $scope.flsmessageHeaderList = angular.copy($scope.flsmessageHeaderListSame);
        $scope.$broadcast("renderScrollableTable");
    }

    $scope.getSelectedColumn = function(index) {
        var value = $scope.flsmessageHeaderListSame.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if (indexExsists == -1) {
            $scope.selectedVisibility.push(value);
        }
        if (index.id === "subSlot") {
            if (index.visible) {
                colSpanIndex = colSpanIndex + 1;
                $(".em").attr('colspan', 8);
            } else {
                colSpanIndex = colSpanIndex - 1;
                $(".em").attr('colspan', 7);
            }
        }
        $timeout(function() {
            $scope.$broadcast("renderScrollableTable");
        }, 2);
    };

    $scope.onDropComplete = function(index, obj, evt) {
        var otherIndex = $scope.flsmessageHeaderListSame.indexOf(obj);
        if (index != undefined) {
            $scope.flsmessageHeaderListSame.splice(otherIndex, 1);
            $scope.flsmessageHeaderListSame.splice(index, 0, obj);
        } else if (index = "undefined") {
            $scope.flsmessageHeaderListSame.splice(otherIndex, 1);
            $scope.flsmessageHeaderListSame.splice($scope.flsmessageHeaderListSame.length, 0, obj);
        }
        $scope.listForViewLoadingSummaryDetails1($scope.globalLoadingSummaryDetails);

        $scope.flsmessageHeaderList = angular.copy($scope.flsmessageHeaderListSame);
        $scope.$broadcast("renderScrollableTable");

    };

    // Send Email
//    $scope.emailFormat = /^[\W]*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4}[\W]*,{1}[\W]*)*([\w+\-.%]+@[\w\-.]+\.[A-Za-z]{2,4})[\W]*$/;
//    $scope.sendEmail = function(floadingSummary, slotRows, slotSubtotal, slotPol) {
//        var fileName = "";
//        if (!utilsService.isUndefinedOrNull(floadingSummary.email)) {
//            if (floadingSummary.fileName !== "") {
//                fileName = floadingSummary.fileName;
//            } else {
//                fileName = floadingSummary.voyage;
//            }
//
//            var exportfinalLoadingSummaryData = {
//                'vessel' : floadingSummary.vessel,
//                'vesselName' : floadingSummary.vesselName,
//                'voyage' : floadingSummary.voyage,
//                'polList' : floadingSummary.polList,
//                'podList' : $scope.globalfinalLoadingSummary.podList,
//                'email' : floadingSummary.email,
//                'slot' : $scope.globalfinalLoadingSummary.slot,
//                'stack' : $scope.globalfinalLoadingSummary.stack,
//                'fileName' : fileName,
//                'slotIterateBeanExport' : slotRows,
//                'slotIterateBeanExportSubTotal' : slotPol,
//                'slotFinalTotalExport' : $scope.gradTotalForVesslVoy
//
//            }
//
//            $http.post('app/finalloadingsummary/sendMail', exportfinalLoadingSummaryData).success(function(result) {
//                if (result.success) {
//                    $scope.finalloadingSummaryView.email = "";
//                    $scope.finalloadingSummaryView.fileName = "";
//                    logger.logSuccess("Mail Sent SuccessFully");
//                } else {
//                    logger.logError("Error Please Try Again");
//
//                }
//
//            }).error(function(result) {
//
//            });
//
//        } else {
//            $scope.errObj = {
//                'Email' : "Please Enter  Email"
//            };
//            logger.logError('Please correct the errors' + logger.getErrorHtml($scope.errObj));
//        }
//    }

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
                $scope.getAllocationTues($scope.globalfinalLoadingSummary.vessel, $scope.sectorId);
        }).error(function(data) {
        });

    }

});