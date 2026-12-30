/*'use strict';*/
app.controller('pendingBLCtrl', function($scope, $timeout, $compile, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, $timeout) {

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.blno ='';
    $scope.pendingblList = {
        vessel : [],
        voyage : [],
        vesselCode : '',
        voyageCode : '',
        pod : [],
        pol : [],
        slotCode : [],
        pol : '',
        pod : '',
        blno :'',
        company : [],
        companyCode : '',
        slotCode : '',
        service : '',
        fromDate : '',
        toDate : '',
        checkList : [],
        checkbox : '',
        checkList1 : [],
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
        leg : '',
        sailingDt : ''
    };
    
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.userId = datas.userId;
            $scope.companyCode=datas.companyCode;
        }).error(function(datas){
            logger.logError("Error");
        });

    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];

    $('#bl_fromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#bl_toDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $scope.getServiceOptionId = function(option) {
        return option.id;
    };
    $scope.getVesseleOptionId = function(option) {
        return option.id;
    };

    $scope.getCompanyOptionId = function(option) {
        return option.id;
    };

    $scope.getVoyageOptionId = function(option) {
        return option.id;
    };
    $scope.getPodOptionId = function(option) {
        return option.id;
    };
    $scope.getPolOptionId = function(option) {
        return option.id;
    };
    $scope.getSlotOptionId = function(option) {
        return option.id;
    };
    $('#blno').on('selectivity-selected', function(obj) {
        $scope.pendingblList.blno = obj.id;
    });
    $('#blno').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.pendingblList.blno = '';
        }
    });
    $('#blno').selectivity({
        ajax : {
            url : 'app/pendingBL/getBlNo',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    blno : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("BL")
                 console.log(data)
                return {
                  
                    results : data.listbl,
                    more : (offset + data.listbl.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (
                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'
                        );
            }
        }
    });
    // get Vessel List
    $http.get('app/pendingBL/getServiceList').success(function(datas) {
        console.log("datas::::::::::::::::::::::::getServiceList::::::::::");
        $scope.serviceList = datas;
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#txtservice").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var serviceCodes = "";
                    if ($scope.pendingblList.service.length > 0) {
                        angular.forEach($scope.pendingblList.service, function(item, key) {
                            debugger;
                            if (serviceCodes == "") {
                                serviceCodes = item.service_code;
                            } else {
                                serviceCodes += "," + item.service_code;
                            }
                            $scope.pendingblList.service = serviceCodes;
                        });
                    }
                    console.log($scope.pendingblList.service);

                }
            });
            $("#txtservice").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
    }).error(function(datas) {
    });

    $http.get('app/pendingBL/getVesselList').success(function(datas) {
        console.log("datas::::::::::::::::::::::::getList::::::::::");
        debugger;
        console.log(datas);
        $scope.vesselList = datas;
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#txtvessel").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var vesselCodes = "";
                    if ($scope.pendingblList.vessel.length > 0) {
                        angular.forEach($scope.pendingblList.vessel, function(item, key) {
                            debugger;
                            if (vesselCodes == "") {
                                vesselCodes = item.vesselCode;
                            } else {
                                vesselCodes += "," + item.vesselCode;
                            }
                            $scope.pendingblList.vesselCode = vesselCodes;
                        });
                    } else {
                        $scope.voyageList = [];
                        $scope.voyageList = 'Select';
                        $("#txtVoyage").empty();
                        $scope.fetchVoyageListNoData();
                    }
                    $scope.fetchVoyageList(vesselCodes);
                    console.log($scope.pendingblList.vesselCode);

                }
            });
            $("#txtvessel").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
    }).error(function(datas) {
    });

    
   /* $scope.employeeID = function() {
    $http.get('app/pendingBL/getemployeeID').success(function(employee) {
        console.log(employee)
        if (employee != null && employee != undefined && employee != '') {
            $scope.employeeID = employee;
            alert($scope.employeeID);
        }
     }).error(function(employee) {
     });
    }
    $scope.employeeID();*/
    
    $scope.fetchVoyageListNoData = function() {
        $timeout(function() {
            $("#txtVoyage").multiselect({
                maxHeight : 200,
            });
            $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);

    }
    $scope.fetchVoyageListNoData();

    $scope.fetchVoyageList = function(vesselCodes) {
        debugger;
        if (vesselCodes != "" && vesselCodes != undefined && vesselCodes != null) {
            var url = 'app/pendingBL/getVoyageList?vesselId=' + vesselCodes;
            $http.get(url).success(function(datas) {

                if (datas.voyageList.length > 0) {
                    $scope.voyageList = datas.voyageList;
                } else {
                    $scope.voyageList = [];
                    $scope.voyageList = 'Select';
                }

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#txtVoyage").multiselect('destroy');
                    $("#txtVoyage").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var voyageCodes = "";
                            if ($scope.pendingblList.voyage.length > 0) {
                                console.log("$scope.pendingblList.voyage:::::::::::::");
                                console.log($scope.pendingblList.voyage);
                                angular.forEach($scope.pendingblList.voyage, function(item, key) {
                                    if (voyageCodes == "") {
                                        voyageCodes = item.text;
                                    } else {
                                        voyageCodes += "," + item.text;
                                    }
                                    $scope.pendingblList.voyageCode = voyageCodes;
                                });
                            } else {
                                $scope.polList = [];
                                $scope.polList = 'Select';
                                $("#txtPol").empty();

                                $scope.podList = [];
                                $scope.podList = 'Select';
                                $("#txtPod").empty();
                                $scope.fetchPolListNoData();
                            }

                            $scope.fetchPortList(voyageCodes);
                            console.log($scope.pendingblList.voyageCode);

                        }
                    });
                    $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);
            }).error(function(datas) {
            });
        } else {
            debugger;
            $("#txtVoyage").multiselect('destroy');
            $("#txtVoyage").multiselect({
                maxHeight : 200,
            });
            $("#txtVoyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }
    }

    $scope.fetchVoyageListNoData = function() {
        $timeout(function() {
            $("#txtPol").multiselect({
                maxHeight : 200,
            });
            $("#txtPod").multiselect({
                maxHeight : 200,
            });
            $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
            $("#txtPod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);

    }
    $scope.fetchVoyageListNoData();

    $scope.fetchPortList = function(voyageCodes) {
        debugger;
        if (voyageCodes != "" && voyageCodes != undefined && voyageCodes != null) {
            var url = 'app/pendingBL/getPortList?voyageId=' + voyageCodes;
            $http.get(url).success(function(datas) {

                if (datas.portList.length > 0) {
                    $scope.polList = datas.portList;
                } else {
                    $scope.polList = [];
                    $scope.polList = 'Select';
                }

                if (datas.portList.length > 0) {
                    $scope.podList = datas.portList;
                } else {
                    $scope.podList = [];
                    $scope.podList = 'Select';
                }

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#txtPol").multiselect('destroy');
                    $("#txtPol").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var polCodes = "";
                            if ($scope.pendingblList.pol.length > 0) {
                                console.log("$scope.pendingblList.voyage:::::::::::::");
                                console.log($scope.pendingblList.pol);
                                angular.forEach($scope.pendingblList.pol, function(item, key) {
                                    if (polCodes == "") {
                                        polCodes = item.text;
                                    } else {
                                        polCodes += "," + item.text;
                                    }
                                    $scope.pendingblList.pol = polCodes;
                                });
                            }
                            console.log($scope.pendingblList.pol);

                        }
                    });
                    $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);

                $timeout(function() { // You might need this timeout to be
                    // sure its run after DOM render.
                    $("#txtPod").multiselect('destroy');
                    $("#txtPod").multiselect({
                        maxHeight : 200,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search',
                        onChange : function(element, checked) {

                            var podCodes = "";
                            if ($scope.pendingblList.pod.length > 0) {
                                console.log("$scope.pendingblList.voyage:::::::::::::");
                                console.log($scope.pendingblList.pod);
                                angular.forEach($scope.pendingblList.pod, function(item, key) {
                                    if (podCodes == "") {
                                        podCodes = item.text;
                                    } else {
                                        podCodes += "," + item.text;
                                    }
                                    $scope.pendingblList.pod = podCodes;
                                });
                            }
                            console.log($scope.pendingblList.pod);

                        }
                    });
                    $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
                }, 2, false);

            }).error(function(datas) {
            });

        } else {
            debugger;
            $("#txtPol").multiselect('destroy');
            $("#txtPol").multiselect({
                maxHeight : 200,
            });
            $("#txtPol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }

    }

    $http.get('app/pendingBL/getCompanyList').success(function(datas) {
        console.log("datas::::::::::::::::::::::::getList::::::::::");
        debugger;
        console.log(datas);
        $scope.companylist = datas;
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#txtcompany").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange: function(element, checked) {
                    // company is now ["C0001", "C0002"] - plain strings, not objects
                    $scope.pendingblList.companyCode = $scope.pendingblList.company.join(",");
                    console.log($scope.pendingblList.companyCode);
                }
            });
            
             // Auto-select first item if only one company
        if ($scope.companylist.length === 1) {
            $scope.pendingblList.company = [$scope.companylist[0].companyCode];
            $scope.pendingblList.companyCode = $scope.companylist[0].companyCode;
        }
        
         $('#txtcompany').multiselect('rebuild');
         
      // select AFTER rebuild
         if ($scope.companylist.length === 1) {
        	 // Select using native jQuery - works regardless of Angular's value format
        	    $('#txtcompany option').prop('selected', true);
        	    $('#txtcompany').multiselect('refresh');
         }
         
        $("#txtcompany").parent().find('.btn-group #multiselect-button')
            .addClass('width_100 input-sm line-height-5');
        }, 200);
    }).error(function(datas) {
        logger.logError("Error loading company list");
    });

    $http.get('app/pendingBL/getSlotList').success(function(datas) {
        console.log("datas::::::::::::::::::::::::getList::::::::::");
        debugger;
        console.log(datas);
        $scope.slotList = datas;
        $timeout(function() { // You might need this timeout to be sure its
            // run after DOM render.
            $("#txtSlot").multiselect({
                maxHeight : 200,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    console.log(element);
                    var slotCodes = "";
                    if ($scope.pendingblList.slotCode.length > 0) {
                        angular.forEach($scope.pendingblList.slotCode, function(item, key) {
                            debugger;
                            if (slotCodes == "") {
                                slotCodes = item.mloCode;
                            } else {
                                slotCodes += "," + item.mloCode;
                            }
                            $scope.pendingblList.slotCode = slotCodes;
                        });
                    }
                    console.log($scope.pendingblList.slotCode);

                }
            });
            $("#txtcompany").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
    }).error(function(datas) {
    });

    // service ,slotCode,vesselCode,voyageCode,pod,pol,company
    $scope.flsPendingBlMessageList = [];
    $scope.Submit = function(pendingblList, methdName) {

        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();

        if (pendingblList.pol == "" && pendingblList.service == "" && pendingblList.slotCode == "" && pendingblList.vesselCode == "" && pendingblList.voyageCode == "" && pendingblList.pol == "" && pendingblList.pod == "" && pendingblList.fromDate == "" && pendingblList.toDate == "") {
            logger.logError("Select Search Criteria !");
        }

        else {
            var vessel = pendingblList.vesselCode;
            var voyage = pendingblList.voyageCode;
            var pol = pendingblList.pol;
            var pod = pendingblList.pod;
            var slot = pendingblList.slotCode;
            var company = pendingblList.companyCode;
            var fromDate = pendingblList.fromDate;
            var toDate = pendingblList.toDate;

            $state.go('app.finance.transaction.pendingBLView', ({
                'vessel' : vessel,
                'voyage' : voyage,
                'pol' : pol,
                'pod' : pod,
                'slot' : slot,
                'company' : company,
                'fromDate' : fromDate,
                'toDate' : toDate
            }));

        }

    }

    $scope.Search = function(pendingblList, methdName) {

        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();

        // if (pendingblList.pol == "" && pendingblList.service == "" &&
        // pendingblList.slotCode == "" && pendingblList.vesselCode == "" &&
        // pendingblList.voyageCode == "" && pendingblList.pol == "" &&
        // pendingblList.pod == "" && pendingblList.fromDate == "" &&
        // pendingblList.toDate == "") {
        // logger.logError("Select Search Criteria !");
        // }

        // else {
        var vessel = pendingblList.vesselCode;
        var voyage = pendingblList.voyageCode;
        var pol = pendingblList.pol;
        var pod = pendingblList.pod;
        var slot = pendingblList.slotCode;
        var company = pendingblList.companyCode;
        var fromDate = pendingblList.fromDate;
        var toDate = pendingblList.toDate;

        var pendingBlSummaryData = {
            'vessel' : pendingblList.vesselCode,
            'voyage' : pendingblList.voyageCode,
            'pol' : pendingblList.pol,
            'pod' : pendingblList.pod,
            'slot' : pendingblList.slotCode,
            'company' : pendingblList.companyCode,
            'fromDate' : pendingblList.fromDate,
            'toDate' : pendingblList.toDate,
            'blno'   : pendingblList.blno
        }

        $http.post('app/pendingBL/viewSearchReport', pendingBlSummaryData).success(function(result) {
            if (result) {

                $scope.flsPendingBlMessageList = result.headerList;
                $scope.listForViewLoadingSummaryDetails1(result.headerDataList);
                $scope.pendingblList.checkList = result.headerDataList;
            }
        }).error(function(data) {
            console.log("data" + data);
        });

        // }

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
        shipment : '',
        quoteStatus : '',
        sailingDt : ''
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
        shipment : '',
        quoteStatus : '',
        sailingDt : ''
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
        quoteStatus : '',
        sailingDt : ''
    };
    /*
     * $scope.departmentList = [];
     * 
     * $scope.departmentList = [ { id : 'DP016', text : 'BILLING' }, { id :
     * 'DP003', text : 'CSR' }, { id : 'DP002', text : 'OPERATION' }, { id :
     * 'DP013', text : 'PRICING' }, ];
     */

  /*  $scope.pendingblList.selectAll = false;

    $scope.toggleAllPendingBlCheckbox = function () {

        var checkValue = $scope.pendingblList.selectAll;

        // Loop through all row data
        for (var i = 0; i < $scope.pendingblList.checkList.length; i++) {

            $scope.pendingblList.checkList[i].checkbox = checkValue;
        }

        // Re-render table so UI updates
        $scope.listForViewLoadingSummaryDetails1($scope.pendingblList.checkList);
    }; */

    
    $scope.listForViewLoadingSummaryDetails1 = function(loadingSummaryListValues) {
    	$scope.loadingSummaryListValues = loadingSummaryListValues;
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

                    /*
                     * var datetimepickerHtml1 = "<td>" + "<selectivity
                     * list='departmentList' name='department'" + "
                     * id='department'" + " ></selectivity>" + "</td>"; var
                     * datetimepickerHtml = "<td>" + "<input type='checkbox'
                     * class='form-control' name='selectedTypes[]'" + "</td>";
                     * 
                     * if ((index == 0)) { shtml += datetimepickerHtml; } else
                     * if (index == 39) {
                     * 
                     * shtml += datetimepickerHtml1; } else
                     */
                    if ((index >= 9 && index <= 33) || index >= 34) {

                        if ($scope.flsPendingBlMessageList[index].id == "department") {
                            shtml += "<td>" + "<select  id='department{{" + i + "}}'> <option value='Select'> Select </option> <option value='BILLING'>BILLING</option> <option value='PRICING'>PRICING</option> <option value='OPERATIONS'>OPERATIONS</option><option value='PRICING/OPERATIONS'>PRICING/OPERATIONS</option><option value='PRICING/CSR'>PRICING/CSR</option><option value='OPERATION/CSR'>OPERATION/CSR</option><option value='POL Agent'>POL Agent</option> <option value='CSR'>CSR</option> <option value='SALES'>SALES</option> <option value='IT SUPPORT'>IT SUPPORT</option> <option value='Management'>Management</option> <option value='Credit Control'>Credit Control</option> <option value='T/S(Transhipment)'>T/S(Transhipment)</option> <option value='Pricing India'>Pricing India</option> <option value='Red Sea Team'>Red Sea Team</option> <option value='Mediterranean team'>Mediterranean team</option> <option value='Tender team'>Tender team</option> <option value='Singapore team'>Singapore team</option>" + " ></select>" + "</td>";
                        } else if ($scope.flsPendingBlMessageList[index].id == "userRemarks") {
                            shtml += "<td>" + "  <textarea  type='text' id='userRemarks{{" + i + "}}' > </textarea>" + "</td>";
                        }

                        else {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        }

                    } else {
                        if ($scope.flsPendingBlMessageList[index].id != "") {
                            shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                        } else {
                            shtml += "<td>" + "<input type='checkbox' ng-model='pendingblList.checkList[" + i + "].checkbox'  id='select{{" + i + "}}' ng-change='updateSelectAllStatus()' > </td>";
                        }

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

                                    if ($scope.flsPendingBlMessageList[index].id == "department") {
                                        shtml += "<td>" + "<select  id='department{{" + i + "}}'> <option value='Select'> Select </option> <option value='BILLING'>BILLING</option> <option value='PRICING'>PRICING</option> <option value='OPERATIONS'>OPERATIONS</option><option value='PRICING/OPERATIONS'>PRICING/OPERATIONS</option> <option value='PRICING/CSR'>PRICING/CSR</option><option value='OPERATION/CSR'>OPERATION/CSR</option> <option value='POL Agent'>POL Agent</option> <option value='CSR'>CSR</option> <option value='SALES'>SALES</option> <option value='IT SUPPORT'>IT SUPPORT</option> <option value='Management'>Management</option> <option value='Credit Control'>Credit Control</option> <option value='T/S(Transhipment)'>T/S(Transhipment)</option> <option value='Pricing India'>Pricing India</option> <option value='Red Sea Team'>Red Sea Team</option> <option value='Mediterranean team'>Mediterranean team</option> <option value='Tender team'>Tender team</option> <option value='Singapore team'>Singapore team</option> " + " ></select>" + "</td>";
                                    } else if ($scope.flsPendingBlMessageList[index].id == "userRemarks") {
                                        shtml += "<td>" + "  <textarea  type='text' id='userRemarks{{" + i + "}}' > </textarea> " + "</td>";
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                    }

                                } else {

                                    if ($scope.flsPendingBlMessageList[index].id == "department") {
                                        shtml += "<td>" + "<select  id='department{{" + i + "}}'> <option value='Select'> Select </option> <option value='BILLING'>BILLING</option> <option value='PRICING'>PRICING</option> <option value='OPERATIONS'>OPERATIONS</option><option value='PRICING/OPERATIONS'>PRICING/OPERATIONS</option> <option value='PRICING/CSR'>PRICING/CSR</option><option value='OPERATION/CSR'>OPERATION/CSR</option> <option value='POL Agent'>POL Agent</option> <option value='CSR'>CSR</option> <option value='SALES'>SALES</option> <option value='IT SUPPORT'>IT SUPPORT</option> <option value='Management'>Management</option> <option value='Credit Control'>Credit Control</option> <option value='T/S(Transhipment)'>T/S(Transhipment)</option> <option value='Pricing India'>Pricing India</option>  <option value='Red Sea Team'>Red Sea Team</option> <option value='Mediterranean team'>Mediterranean team</option> <option value='Tender team'>Tender team</option> <option value='Singapore team'>Singapore team</option> " + " ></select>" + "</td>";
                                    } else if ($scope.flsPendingBlMessageList[index].id == "userRemarks") {
                                        shtml += "<td>" + "  <textarea  type='text' id='userRemarks{{" + i + "}}' > </textarea>  " + "</td>";
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                    }

                                }
                            } else {
                                if ($scope.flsPendingBlMessageList[index].id != "") {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                } else {
                                    shtml += "<td>" + "<input type='checkbox'  ng-model='pendingblList.checkList[" + i + "].checkbox' id='select{{" + i + "}}' ng-change='updateSelectAllStatus()' > </td>";
                                }
                            }
                        }
                        shtml += "</tr>";
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                    } else {

                        // if ((index == 0)) {
                        // shtml += datetimepickerHtml;
                        // } else if (index == 39) {
                        //
                        // shtml += datetimepickerHtml1;
                        // }
                        shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i - 1].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i - 1].pod + "</td>"
                        shtml += "<td> </td>";
                        for (var index = 10; index < $scope.flsPendingBlMessageList.length; index++) {
                            if (index == 38 || index == 39 || index == 40 || index == 41) {
                                shtml += "<td> </td>";
                            } else {
                                shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;'>" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                            }

                        }
                        shtml += "</tr>";
                        $scope.obJtotalLoadingSummary = angular.copy($scope.cleartotalLoadingSummary);
                        $scope.totalLoadingSummaryFunction(listValue);
                        $scope.grandtotalLoadingSummaryFunction(listValue);
                        shtml += "<tr>"
                        for (var index = 0; index < $scope.flsPendingBlMessageList.length; index++) {
                            if ((index >= 9 && index <= 33) || index >= 34) {
                                if (listValue[$scope.flsPendingBlMessageList[index].id] === true || listValue[$scope.flsPendingBlMessageList[index].id] === false) {

                                    if ($scope.flsPendingBlMessageList[index].id == "department") {
                                        shtml += "<td>" + "<select  id='department{{" + i + "}}'> <option value='Select'> Select </option> <option value='BILLING'>BILLING</option> <option value='PRICING'>PRICING</option> <option value='OPERATIONS'>OPERATIONS</option><option value='PRICING/OPERATIONS'>PRICING/OPERATIONS</option> <option value='PRICING/CSR'>PRICING/CSR</option><option value='OPERATION/CSR'>OPERATION/CSR</option>  <option value='POL Agent'>POL Agent</option> <option value='CSR'>CSR</option> <option value='SALES'>SALES</option> <option value='IT SUPPORT'>IT SUPPORT</option> <option value='Management'>Management</option> <option value='Credit Control'>Credit Control</option> <option value='T/S(Transhipment)'>T/S(Transhipment)</option> <option value='Pricing India'>Pricing India</option> <option value='Red Sea Team'>Red Sea Team</option> <option value='Mediterranean team'>Mediterranean team</option> <option value='Tender team'>Tender team</option> <option value='Singapore team'>Singapore team</option>" + " ></select>" + "</td>";
                                    } else if ($scope.flsPendingBlMessageList[index].id == "userRemarks") {
                                        shtml += "<td>" + "  <textarea  type='text' id='userRemarks{{" + i + "}}' > </textarea>" + "</td>";
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} > <span data-ng-if=" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-up  text-success'></i></span>" + "<span data-ng-if=!" + listValue[$scope.flsPendingBlMessageList[index].id] + "><i class='fa  fa-thumbs-down  text-danger-dker'></i></span>" + " </td>"
                                    }

                                } else {

                                    if ($scope.flsPendingBlMessageList[index].id == "department") {
                                        shtml += "<td>" + "<select  id='department{{" + i + "}}'> <option value='Select'> Select </option> <option value='BILLING'>BILLING</option> <option value='PRICING'>PRICING</option> <option value='OPERATIONS'>OPERATIONS</option><option value='PRICING/OPERATIONS'>PRICING/OPERATIONS</option> <option value='PRICING/CSR'>PRICING/CSR</option><option value='OPERATION/CSR'>OPERATION/CSR</option> <option value='POL Agent'>POL Agent</option> <option value='CSR'>CSR</option> <option value='SALES'>SALES</option> <option value='IT SUPPORT'>IT SUPPORT</option> <option value='Management'>Management</option> <option value='Credit Control'>Credit Control</option> <option value='T/S(Transhipment)'>T/S(Transhipment)</option> <option value='Pricing India'>Pricing India</option> <option value='Red Sea Team'>Red Sea Team</option> <option value='Mediterranean team'>Mediterranean team</option> <option value='Tender team'>Tender team</option> <option value='Singapore team'>Singapore team</option>" + " ></select>" + "</td>";
                                    } else if ($scope.flsPendingBlMessageList[index].id == "userRemarks") {
                                        shtml += "<td>" + "  <textarea  type='text' id='userRemarks{{" + i + "}}' > </textarea> " + "</td>";
                                    } else {
                                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;' >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                    }

                                }
                            } else {
                                if ($scope.flsPendingBlMessageList[index].id != "") {
                                    shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} >" + listValue[$scope.flsPendingBlMessageList[index].id] + " </td>"
                                } else {
                                    shtml += "<td>" + "<input type='checkbox' ng-model='pendingblList.checkList[" + i + "].checkbox'  id='select{{" + i + "}}' ng-change='updateSelectAllStatus()' > </td>";
                                }
                            }
                        }
                        shtml += "</tr>";
                    }
                }
            }
            if (i === loadingSummaryListValues.length - 1) {

                shtml += "<tr class='table_customColors' style='color: red;'>" + "  <td colspan=9 >  Total For &nbsp;&nbsp;" + loadingSummaryListValues[i].pol + "&nbsp;&nbsp TO " + loadingSummaryListValues[i].pod + "</td>"
                shtml += "<td></td>";
                for (var index = 10; index < $scope.flsPendingBlMessageList.length; index++) {

                    if (index == 38 || index == 39 || index == 40 || index == 41) {
                        shtml += "<td> </td>";
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)}  class='text-right' style='text-align: right;' >" + $scope.obJtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    }

                }
                shtml += "</tr>";
                shtml += "<tr class='table_customGrandTotalColor' style='color: blue;'>" + "<td colspan=9 > Grand Total  </td>"
                shtml += "<td></td>";

                for (var index = 10; index < $scope.flsPendingBlMessageList.length; index++) {
                    if (index == 38 || index == 39 || index == 40 || index == 41) {
                        shtml += "<td> </td>";
                    } else {
                        shtml += "  <td data-ng-class={hide:(!flsPendingBlMessageList[" + index + "].visible)} class='text-right' style='text-align: right;'  >" + $scope.obJgrandtotalLoadingSummary[$scope.flsPendingBlMessageList[index].id] + " </td>"
                    }
                }
                shtml += "</tr>";

            }
        }
        $('#viewLoadingSummary').empty();
        $('#viewLoadingSummary').append($compile(shtml)($scope));
    };

    $scope.updateSelectAllStatus = function () {

        var allChecked = true;

        for (var i = 0; i < $scope.pendingblList.checkList.length; i++) {

            if (!$scope.pendingblList.checkList[i].checkbox) {
                allChecked = false;
                break;
            }
        }

        $scope.pendingblList.selectAll = allChecked;
    };

    
    $scope.totalLoadingSummaryFunction = function(LoadingSummary) {
        debugger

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

	$scope.isPendingBlExporting = false;
    $scope.ExportPendingBl = function(pendingblList, methdName) {

        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();

        if (pendingblList.pol == "" && pendingblList.service == "" && pendingblList.slotCode == "" && pendingblList.vesselCode == "" && pendingblList.voyageCode == "" && pendingblList.pol == "" && pendingblList.pod == "" && pendingblList.fromDate == "" && pendingblList.toDate == "") {
            logger.logError("Select Search Criteria !");
        }

        else {
            var vessel = pendingblList.vesselCode;
            var voyage = pendingblList.voyageCode;
            var pol = pendingblList.pol;
            var pod = pendingblList.pod;
            var slot = pendingblList.slotCode;
            var company = pendingblList.companyCode;
            var fromDate = pendingblList.fromDate;
            var toDate = pendingblList.toDate;

            $scope.filterpendingblist = {
                vessel : pendingblList.vesselCode,
                voyage : pendingblList.voyageCode,
                pol : pendingblList.pol,
                pod : pendingblList.pod,
                slot : pendingblList.slotCode,
                company : pendingblList.companyCode,
                fromDate : pendingblList.fromDate,
                toDate : pendingblList.toDate

            }

            console.log($scope.pendingblList);
		$scope.isPendingBlExporting = true;
            $http.post('app/pendingBL/generateExcelReport', $scope.filterpendingblist).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.pendingblList.filePath = "filePath/" + data.fileName;
                    $scope.pendingblList.fileName = data.fileName;
                    // $scope.$digest();
                    /*
                     * $('#exportXl').append('<a id="tbExcelExport"
                     * stype="display:none" href="filePath/"'+data.fileName+'
                     * download='+data.fileName+'></a>');
                     */$timeout(function() {
                        $('#tbExcelExport').simulateClick('click')
                    }, 100);

                }
                $scope.isPendingBlExporting = false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isPendingBlExporting = false;
            });
        }

    }
	
	$scope.isExportTobeInvoice = false;
    $scope.ExportTobeInvoice = function(pendingblList, methdName) {

        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();
        if (pendingblList.fromDate == "" && pendingblList.toDate == "") {
            logger.logError("Please Select From Date and To date!");
        }
		 else {
        var vessel = pendingblList.vesselCode;
        var voyage = pendingblList.voyageCode;
        var pol = pendingblList.pol;
        var pod = pendingblList.pod;
        var slot = pendingblList.slotCode;
        var company = pendingblList.companyCode;
        var fromDate = pendingblList.fromDate;
        var toDate = pendingblList.toDate;
        var blno = pendingblList.blno;

        $scope.filterpendingblist = {
            vessel : pendingblList.vesselCode,
            voyage : pendingblList.voyageCode,
            pol : pendingblList.pol,
            pod : pendingblList.pod,
            slot : pendingblList.slotCode,
            company : pendingblList.companyCode,
            fromDate : pendingblList.fromDate,
            toDate : pendingblList.toDate,
            blno : pendingblList.blno

        }

        console.log($scope.pendingblList);
        
        $scope.isExportTobeInvoice = true;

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
            $scope.isExportTobeInvoice = false;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
            $scope.isExportTobeInvoice = false;
        });

    }
    }
    
    
    $scope.trgPendingScheduler = function() {
        $http.post('app/pendingBL/triggerPendingSchedule').success(function(data) {
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

	$scope.isExportPHCTobeInvoice = false;
    $scope.ExportPHCTobeInvoice = function(pendingblList, methdName) {
        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();

        // if(($scope.pendingblList.fromDate==null ||
        // $scope.pendingblList.fromDate==''
        // || $scope.pendingblList.fromDate==undefined
        // || $scope.pendingblList.toDate==null ||
        // $scope.pendingblList.toDate=='' ||
        // $scope.pendingblList.toDate==undefined)
        // && ((pendingblList.pol.indexOf('PSA')==-1 &&
        // pendingblList.pod.indexOf('PSA')==-1) || pendingblList.vesselCode ==
        // "")){
        // logger.logError("Please select Either Date Range or Voyage with PSA
        // as pol or
        // pod!");
        // }
        //
        // else {

        if ($scope.pendingblList.fromDate != null && $scope.pendingblList.fromDate != undefined && $scope.pendingblList.fromDate != '' && $scope.pendingblList.toDate != null && $scope.pendingblList.toDate != undefined && $scope.pendingblList.toDate != '') {
            logger.logSuccess('Report filtered based on date!');
        }
        if (($scope.pendingblList.voyageCode != null && $scope.pendingblList.voyageCode != undefined && $scope.pendingblList.voyageCode != '')) {
            logger.logSuccess('Report filtered based voyage Details!');
        }
        if (($scope.pendingblList.fromDate != null && $scope.pendingblList.fromDate != undefined && $scope.pendingblList.fromDate != '' && $scope.pendingblList.toDate != null && $scope.pendingblList.toDate != undefined && $scope.pendingblList.toDate != '') || ($scope.pendingblList.voyageCode != null && $scope.pendingblList.voyageCode != undefined && $scope.pendingblList.voyageCode != '')) {

            var vessel = pendingblList.vesselCode;
            var voyage = pendingblList.voyageCode;
            var pol = pendingblList.pol;
            var pod = pendingblList.pod;
            var slot = pendingblList.slotCode;
            var company = pendingblList.companyCode;
            var fromDate = pendingblList.fromDate;
            var toDate = pendingblList.toDate;

            $scope.filterpendingblist = {
                vessel : pendingblList.vesselCode,
                voyage : pendingblList.voyageCode,
                pol : pendingblList.pol,
                pod : pendingblList.pod,
                slot : pendingblList.slotCode,
                company : pendingblList.companyCode,
                fromDate : pendingblList.fromDate,
                toDate : pendingblList.toDate

            }

            console.log($scope.pendingblList);
			$scope.isExportPHCTobeInvoice = false;
            $http.post('app/pendingBL/generateExcelTobeInvoicePHC', $scope.filterpendingblist).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.pendingblList.filePath = "filePath/" + data.fileName;
                    $scope.pendingblList.fileName = data.fileName;

                    $timeout(function() {
                        $('#tbExcelPHCExport').simulateClick('click')
                    }, 100);

                }
                $scope.isExportPHCTobeInvoice = false;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
                $scope.isExportPHCTobeInvoice = false;
            });
        } else {
            logger.logError('Please select Voyage or Date fields');
        }

        // }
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

    $scope.SubmitPHC = function(pendingblList, methdName) {

        $scope.pendingblList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.pendingblList.toDate = $('#bl_toDate').find(':text').val();

        // if ((pendingblList.pol.indexOf('PSA')==-1 &&
        // pendingblList.pod.indexOf('PSA')==-1) || pendingblList.vesselCode ==
        // "") {
        // logger.logError("Please select voyage and either pol or pod should be
        // PSA");
        // }
        //
        // else {
        if ($scope.pendingblList.fromDate != null && $scope.pendingblList.fromDate != undefined && $scope.pendingblList.fromDate != '' && $scope.pendingblList.toDate != null && $scope.pendingblList.toDate != undefined && $scope.pendingblList.toDate != '') {
            logger.logSuccess('Report filtered based on date!');
        }
        if ($scope.pendingblList.voyageCode != null && $scope.pendingblList.voyageCode != undefined && $scope.pendingblList.voyageCode != '') {
            logger.logSuccess('Report filtered based voyage Details!');
        }
        if (($scope.pendingblList.fromDate != null && $scope.pendingblList.fromDate != undefined && $scope.pendingblList.fromDate != '' && $scope.pendingblList.toDate != null && $scope.pendingblList.toDate != undefined && $scope.pendingblList.toDate != '') || ($scope.pendingblList.voyageCode != null && $scope.pendingblList.voyageCode != undefined && $scope.pendingblList.voyageCode != '')) {
            var vessel = pendingblList.vesselCode;
            var voyage = pendingblList.voyageCode;
            var pol = pendingblList.pol;
            var pod = pendingblList.pod;
            var slot = pendingblList.slotCode;
            var company = pendingblList.companyCode;
            var fromDate = pendingblList.fromDate;
            var toDate = pendingblList.toDate;

            $state.go('app.finance.transaction.pendingPHCView', ({
                'vessel' : vessel,
                'voyage' : voyage,
                'pol' : pol,
                'pod' : pod,
                'slot' : slot,
                'company' : company,
                'fromDate' : fromDate,
                'toDate' : toDate
            }));
        } else {
            logger.logError('Please select Voyage or Date fields');
        }
        // }

    }

    $scope.checkedPendingBL = function(checked, index) {
        if (checked) {
            $scope.pendingblList.checkList[index].checkbox = true;
        }

    }

    $scope.deptPendingBL = function(department, index) {
        alert(1);
        if (department) {
            $scope.pendingblList.checkList[index].department = "";
        }

    }

    $scope.updatePendingBl = function() {
        var voyage = '';
        $scope.pendingblList.checkList1 = [];
        var len = $scope.pendingblList.checkList.length;
        console.log($scope.pendingblList.checkList);
        var leng = 0;
        for (var i = 0; i < len; i++) {
            var rowData = $scope.pendingblList.checkList[i];

            $scope.pendingblList.checkList[i].department = $('#department' + i).val();
            $scope.pendingblList.checkList[i].userRemarks = $('#userRemarks' + i).val();

            if ($('#department' + i).val() == "Select") {
                $scope.pendingblList.checkList[i].department = "";
            }

            if ($('#select' + i).prop('checked') == true) {
                $scope.pendingblList.checkList1.push($scope.pendingblList.checkList[i]);
            }
        }

        if ($scope.pendingblList.checkList1.length > 0) {
            /*
             * for (var i = 0; i < len; i++) {
             * 
             * var rowData = $scope.pendingblList.checkList[i] if (typeof
             * rowData.checkbox == "undefined") { rowData["checkbox"] = false; }
             * if (rowData.checkbox == true) {
             * 
             * $scope.pendingblList.checkList1.push(rowData); } }
             */

            $scope.update = function() {

                $http.post('app/pendingBL/updatePendingBL', $scope.pendingblList.checkList1).success(function(result) {

                    if (result.success == true) {
                        logger.logSuccess("Updated Successfully");

                        $state.reload();

                    } else {
                        logger.logError("Unable to Update!");
                        return false;
                    }

                });

            }
            $scope.update();

        } else {
            logger.logError("Please select atleast one row");
        }

    }

    /*
     * $scope.update = function() {
     * 
     * $http.post('app/pendingBL/updatePendingBL',
     * $scope.pendingblList.checkList).success(function(result) {
     * 
     * if (result.success == true) { logger.logSuccess("Updated Successfully");
     * 
     * $state.reload(); } else { logger.logError("Unable to Update!"); return
     * false; }
     * 
     * }); } $scope.update(); }
     */

    /* ===== Embedded Invoice Reason Check (reuses invoiceReasonCheck/* endpoints) ===== */
    $scope.showReasonPanel = false;
    $scope.reasonData = { blNo : '', quotationNo : '' };
    $scope.reasonBlList = [];
    $scope.reasonQuotationList = [];
    $scope.reasonResult = null;
    $scope.reasonBlLoaded = false;

    $scope.toggleReasonPanel = function() {
        $scope.showReasonPanel = !$scope.showReasonPanel;
        if ($scope.showReasonPanel && !$scope.reasonBlLoaded) {
            $http.post('invoiceReasonCheck/listBl').success(function(data) {
                $scope.reasonBlList = data.lBlList;
                $scope.reasonBlLoaded = true;
            }).error(function() {
                logger.logError("Error loading BL list");
            });
        }
    };

    $scope.$watch('reasonData.blNo', function(newValue, oldValue) {
        if (newValue === oldValue) { return; }
        $scope.reasonData.quotationNo = '';
        $scope.reasonQuotationList = [];
        $scope.reasonResult = null;
        if (newValue != null && newValue !== '') {
            $http.post('invoiceReasonCheck/listQuotation?blNo=' + newValue).success(function(data) {
                $scope.reasonQuotationList = data.lQuotationList;
            }).error(function() {
                logger.logError("Error loading quotation list");
            });
        }
    });

    $scope.findReasonPbl = function() {
        if ($scope.reasonData.blNo == null || $scope.reasonData.blNo === '') {
            logger.logError("Please select a BL"); return;
        }
        if ($scope.reasonData.quotationNo == null || $scope.reasonData.quotationNo === '') {
            logger.logError("Please select a Quotation"); return;
        }
        $http.post('invoiceReasonCheck/findReason', $scope.reasonData).success(function(data) {
            $scope.reasonResult = data;
        }).error(function() {
            logger.logError("Error finding invoice reason");
        });
    };

    $scope.resetReason = function() {
        $scope.reasonData = { blNo : '', quotationNo : '' };
        $scope.reasonQuotationList = [];
        $scope.reasonResult = null;
    };

})

