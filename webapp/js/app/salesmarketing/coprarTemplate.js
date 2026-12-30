'use strict';
app.controller('CopraEDICtrl', function($scope, $window, $rootScope, $timeout, $location, $http, logger, $log, ngDialog, $modal, $state, $controller, $filter) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $scope.statusList = [];
    $scope.load = false;
    $scope.discharge = false;
    $scope.check = false;
    $scope.coprar = false;

    $scope.coprarEdi = {
        voyage : '',
        pol : '',
        pod : '',
        load : '',
        discharge : '',
        Editype : '',
        vesselname : '',
        pol : '',
        portsequence : '',
        vesseloptrcode : '',
        vesselimonumber : '',
        sector : '',
        containerno : '',
        conttype : '',
        ie : '',
        containertype : '',
        bookingnumber : '',
        movementtype : '',
        discharge : '',
        delivery : '',
        weight : '',
        shipmentterms : '',
        loadrotno : '',
        disrotno : '',
        shipmentCode:''

    }
    $scope.voyageList = [];
    $scope.voyagePolList = [];
    $scope.voyagePodList = [];
    $scope.shipmentList = [];
    $scope.coprarEdi.Editype = 'load';

    $scope.editypeList = [ {
        id : 'Load',
        text : 'Load'
    }, {
        id : 'Discharge',
        text : 'Discharge'
    } ];



    
    
    
    
    $scope.shipmentList = [ {
        id : ' TBL',
        text : 'TBL'
    }, {
        id : 'CYFO',
        text : 'CYFO'
    },

    {
        id : 'FICY',
        text : 'FICY'
    },

    {
        id : 'STACKUSAGE',
        text : 'STACKUSAGE'
    } ];
    
    
    console.log("shipmentList");
    console.log($scope.shipmentList);

        $timeout(function() {
           // $("#txtShipment").multiselect('destroy')
            $("#txtShipment").multiselect({
                maxHeight : 400,
                includeSelectAllOption : true,
                selectAllText : 'Select All',
                enableFiltering : true,
                enableCaseInsensitiveFiltering : true,
                filterPlaceholder : 'Search',
                onChange : function(element, checked) {
                    debugger;
                    var groupCodes = "";
                    if ($scope.coprarEdi.shipmentterms.length > 0) {
                        angular.forEach($scope.coprarEdi.shipmentterms, function(item, key) {
                            debugger;
                            if ($scope.coprarEdi.shipmentterms.length > 0) {
                                debugger;
                                if ($scope.coprarEdi.shipmentterms[key] != undefined) {

                                    var companyCode = item.id.trim();

                                    if (groupCodes == "") {
                                        groupCodes = item.id.trim();
                                    } else {
                                        groupCodes += "," + item.id.trim();
                                    }
                                    $scope.coprarEdi.shipmentterms = groupCodes;
                                }
                            }
                        });
                    } else {
                        $scope.coprarEdi.shipmentterms = '';
                    }
                    console.log($scope.coprarEdi.shipmentterms);
                }
            });
            $("#txtPortCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

        }, 10, false);
    
    
   
 
    $http.get('app/coprarEdi/getVoyageList').success(function(datas) {
        $scope.voyageList = datas.voyageList;
        console.log("$scope.voyageList::::::::::::::::::::::::::::::");
        console.log($scope.voyageList);
    });

    $scope.$watch('coprarEdi.voyage', function(newValue, oldValue) {

        debugger;
        // $scope.accountheadAdd.voyageCode = '';
        if ($scope.coprarEdi.voyage != '') {

            $http.get('app/coprarEdi/voyagePolList?voyage=' + $scope.coprarEdi.voyage).success(function(data) {
                $scope.voyagePolList = data.voyagePolList;
                if ($scope.voyagePolList.length > 0) {

                }
            });
        } else {

        }
    });

    $scope.$watch('coprarEdi.voyage', function(newValue, oldValue) {

        debugger;
        // $scope.accountheadAdd.voyageCode = '';
        if ($scope.coprarEdi.voyage != '') {
            $http.get('app/coprarEdi/voyagePodList?voyage=' + $scope.coprarEdi.voyage).success(function(data) {
                $scope.voyagePodList = data.voyagePodList;
            });
        } else {

        }
    });

    $scope.$watch('coprarEdi.Editype', function(newValue, oldValue) {

        debugger;
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'load') {

                $scope.load = true;
                $scope.check = true;
                $scope.discharge = false;
                $scope.coprarEdi.voyage = "";
                $scope.coprarEdi.pod = "";
                $scope.coprarEdi.pol = "";
                $scope.coprarEdi.shipmentterms = "";
                $scope.coprarEdi.loadrotno = "";
                $scope.coprarEdi.disrotno = "";

            } else {

                $scope.load = false;
                $scope.discharge = true;
                $scope.check = true;
                $scope.coprarEdi.voyage = "";
                $scope.coprarEdi.pod = "";
                $scope.coprarEdi.pol = "";
                $scope.coprarEdi.shipmentterms = "";
                $scope.coprarEdi.loadrotno = "";
                $scope.coprarEdi.disrotno = "";

            }
        }
    });

    $scope.LoadEDi = function(voyage, pol, pod) {

        $("#ediExport" + voyage).attr('href', "");
        var pol = '';
        var pod = '';
        var loadrotno = '';
        var disrotno = '';

        if ($scope.coprarEdi.Editype == 'load') {

            pol = $scope.coprarEdi.pol;
            

            if ( $scope.coprarEdi.voyage!=undefined && $scope.coprarEdi.voyage != ""||$scope.coprarEdi.loadrotno!=undefined && $scope.coprarEdi.loadrotno != ""  ) {
                    $http.get('app/coprarEdi/loadcoprar?voyage=' + voyage + '&pol=' + pol + '&shipmentterms=' + $scope.coprarEdi.shipmentterms + '&loadrotno=' + $scope.coprarEdi.loadrotno).success(function(data) {
                        if (data.success == true) {
                            console.log(data.fullPath);
                            $("#ediExport").attr('href', "hmmedi/" + data.fullPath)
                            $("#ediExport").bind('click', function() {
                            });
                            $('#ediExport').simulateClick('click');
                        } else {
                            if(data.message != null && data.message != ""){
                                logger.logError(data.message);
                            }
                            
                        }
                    }).error(function(data) {
                        logger.logError("Error! Please Try Again");
                    });
            } else {
                logger.logError("Please select voyage or Rotation no!");
            }
        } else {

            pod = $scope.coprarEdi.pod;

            $scope.coprarEdi.Editype == 'discharge'

            if ( $scope.coprarEdi.voyage!=undefined && $scope.coprarEdi.voyage != ""|| $scope.coprarEdi.disrotno!=undefined && $scope.coprarEdi.disrotno != ""  ) {
                $http.get('app/coprarEdi/dischargecoprar?voyage=' + voyage + '&pod=' + pod + '&shipmentterms=' + $scope.coprarEdi.shipmentterms + '&disrotno=' + $scope.coprarEdi.disrotno).success(function(data) {
                    if (data.success == true) {
                        console.log(data.fullPath);
                        $("#ediExport").attr('href', "hmmedi/" + data.fullPath)
                        $("#ediExport").bind('click', function() {
                        });
                        $('#ediExport').simulateClick('click');
                    } else {
                        if(data.message != null && data.message != ""){
                            logger.logError(data.message);
                        }
                    }
                }).error(function(data) {

                });

            } else {
                logger.logError("Please select voyage or Rotation no!");
            }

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
    
    

});

