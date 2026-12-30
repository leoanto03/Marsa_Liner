/*'use strict';*/
app.controller('emptyladenrevCtrl', function($scope, $timeout, $compile, $stateParams, $filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, ngDialog, $timeout) {

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.pageCounters = [ 10, 25, 50, 100, 500, 1000 ];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.blno ='';
    $scope.emptyladenrevList = {
        vessel : [],
        voyage : [],
        vesselCode : '',
        voyageCode : '',
        pod : [],
        pol : [],
        pol : '',
        pod : '',
        service : '',
        fromDate : '',
        toDate : '', 
        custwise:"C",
        portwise:"P"
    };
     
    
    $scope.resetAll=function(){
       $state.reload();
            };
        
        
    $scope.custwiseList = [];
    $scope.portwiseList = [];
    $scope.getdroplist = function() {
        
        var data = {};
        data["id"] = "C";
        data["text"] = "Customer Wise";
        $scope.custwiseList.push(data);
        
          data = {};
        data["id"] = "T";
        data["text"] = "Total";
        $scope.custwiseList.push(data);

        data = {};
        data["id"] = "P";
        data["text"] = "Port Wise";
        $scope.portwiseList.push(data);

        data = {};
        data["id"] = "T";
        data["text"] = "Total";
        $scope.portwiseList.push(data);

    }
    $scope.getdroplist();
 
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
                    if ($scope.emptyladenrevList.service.length > 0) {
                        angular.forEach($scope.emptyladenrevList.service, function(item, key) {
                            debugger;
                            if (serviceCodes == "") {
                                serviceCodes = item.service_code;
                            } else {
                                serviceCodes += "," + item.service_code;
                            }
                            $scope.emptyladenrevList.service = serviceCodes;
                        });
                    }
                    console.log($scope.emptyladenrevList.service);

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
                    if ($scope.emptyladenrevList.vessel.length > 0) {
                        angular.forEach($scope.emptyladenrevList.vessel, function(item, key) {
                            debugger;
                            if (vesselCodes == "") {
                                vesselCodes = item.vesselCode;
                            } else {
                                vesselCodes += "," + item.vesselCode;
                            }
                            $scope.emptyladenrevList.vesselCode = vesselCodes;
                        });
                    } else {
                        $scope.voyageList = [];
                        $scope.voyageList = 'Select';
                        $("#txtVoyage").empty();
                        $scope.fetchVoyageListNoData();
                    }
                    $scope.fetchVoyageList(vesselCodes);
                    console.log($scope.emptyladenrevList.vesselCode);

                }
            });
            $("#txtvessel").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
        }, 2, false);
    }).error(function(datas) {
    });

      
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
                            if ($scope.emptyladenrevList.voyage.length > 0) {
                                console.log("$scope.emptyladenrevList.voyage:::::::::::::");
                                console.log($scope.emptyladenrevList.voyage);
                                angular.forEach($scope.emptyladenrevList.voyage, function(item, key) {
                                    if (voyageCodes == "") {
                                        voyageCodes = item.text;
                                    } else {
                                        voyageCodes += "," + item.text;
                                    }
                                    $scope.emptyladenrevList.voyageCode = voyageCodes;
                                });
                            }  
                            console.log($scope.emptyladenrevList.voyageCode);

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
 
            $http.get('app/commonUtility/getPortList').success(function(datas) {
                if (datas.length > 0) {
                    $scope.polList = datas;
                } else {
                    $scope.polList = [];
                    $scope.polList = 'Select';
                }

                if (datas.length > 0) {
                    $scope.podList = datas;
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
         
             

     
    $scope.rowCollection = [];
    $scope.Search = function(emptyladenrevList, methdName) {

        $scope.emptyladenrevList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.emptyladenrevList.toDate = $('#bl_toDate').find(':text').val();

        if (emptyladenrevList.pol == "" && emptyladenrevList.service == "" && emptyladenrevList.pod == "" && emptyladenrevList.vesselCode == "" && emptyladenrevList.voyageCode == ""
            && emptyladenrevList.custwise == "" && emptyladenrevList.portwise == "" && emptyladenrevList.fromDate == "" && emptyladenrevList.toDate == "") {
            logger.logError("Select Search Criteria !");
        }

        else { 
            
            if($scope.emptyladenrevList.portwise == 'T'){
                $scope.emptyladenrevList.pol='';
                $scope.emptyladenrevList.pod='';
            }
            
            $http.post('app/emptyLadenrevenue/getemptyLadenrevenueData', $scope.emptyladenrevList).success(function(data) {
                if (data.success) {
                    $scope.rowCollection = data.emptyLadenRevenueList;
                }
            });

        }

    }
 
 
    $scope.Export = function(emptyladenrevList, methdName) {

        $scope.emptyladenrevList.fromDate = $('#bl_fromDate').find(':text').val();
        $scope.emptyladenrevList.toDate = $('#bl_toDate').find(':text').val();

        if (emptyladenrevList.pol == "" && emptyladenrevList.service == "" && emptyladenrevList.pod == "" && emptyladenrevList.vesselCode == "" && emptyladenrevList.voyageCode == ""
            && emptyladenrevList.custwise == "" && emptyladenrevList.portwise == "" && emptyladenrevList.fromDate == "" && emptyladenrevList.toDate == "") {
            logger.logError("Select Search Criteria !");
        }

        else {
           /* var vessel = pendingblList.vesselCode;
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

            console.log($scope.pendingblList);*/
            if($scope.emptyladenrevList.portwise == 'T'){
                $scope.emptyladenrevList.pol='';
                $scope.emptyladenrevList.pod='';
            }
            $http.post('app/emptyLadenrevenue/exportemptyLadenrevenueData', $scope.emptyladenrevList).success(function(data) {
                console.log(data);
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.emptyladenrevList.filePath = "filePath/" + "EmptyLadenRevenue.xlsx";
                    $scope.emptyladenrevList.fileName = "EmptyLadenRevenue.xlsx";
                    $timeout(function() {
                        $('#tbExcelExport').simulateClick('click')
                    }, 100);

                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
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
 
})

