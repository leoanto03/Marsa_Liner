app.controller('conscyclecostsListCtrl', function($scope, $rootScope, $stateParams, $state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService, validationService, toaster) {
    $scope.add = function(stackCostId) {
        $location.path("/controlscreen/conscyclecostsAdd");

    }
    $scope.edit = function(number) {

        $location.path("/controlscreen/conscyclecostsEdit/" + number);

    }

    $scope.deleteRow = function(index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/cosortCycleCost/delete';
            $http({
                method : 'post',
                url : myURL,
                data : index,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted Successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

    $scope.getTranslationList = function() {
        console.log('inside');
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/cosortCycleCost/list';
        $http.get(url).success(function(data) {
            $scope.pushTranslationListUtil(data);

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        console.log($scope.quotation);
    };

    $scope.view = function(jounalNo) {

        // $location.path("/transaction/journalvoucher/view/" + jounalNo);

        var url = 'app/journalVoucher/print?journalNo=' + jounalNo;

        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lConsortiumCycleCostBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lConsortiumCycleCostBean);

        }
    };
    $scope.getTranslationList();
});

app.controller('conscyclecostsAddCtrl', function($scope, $rootScope, $stateParams, $state, $http, logger, $log, ngDialog, $modal, $location, $timeout, $filter, utilsService, validationService, toaster) {

    $scope.voyageList = [];
    $scope.sectorList = [];
    $scope.$watch('cycle.service', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getVoyageService?service=' + newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        }
    });

    var cycleno = $stateParams.cycleno;
    $scope.addRow = function(cycle) {

        var chargedata = {
            vesselOptr : '',
            vessel : '',
            voyage : '',
            percentage : 0
        }
        $scope.cycle.allocation.push(chargedata);

    }
    $scope.removeRow = function(cycle) {
        $scope.tablerow = [];
        angular.forEach($scope.cycle.allocation, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.cycle.allocation = $scope.tablerow;
    };
    $scope.dropdown = function() {
        $scope.cycle = {
            service : '',
            number : '',
            commenceMent : '',
            allocatedDate : '',
            charterhire : 0.0,
            bunker : 0.0,
            portcharges : 0.0,
            mainvoyage : '',
            allocation : [ {
                vesselOptr : '',
                vessel : '',
                voyage : '',
                percentage : 0
            } ]
        }
        $scope.cycleList = [];
        for (var i = 1; i < 56; i++) {
            $scope.cycleList.push({
                id : i,
                text : "" + i
            })
        }
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(data) {

        });
        $http.post('voyage/planVoyage/getVesselOperator').success(function(datas) {
            $scope.vesseloptrList = datas.mloShortNameList;
        }).error(function(data) {

        });
        $('#commenceDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
            minDate : "01/01/2015"
        });
        $('#allocatedDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
            minDate : "01/01/2015"
        })

    }
    $scope.editdata = function() {
        $scope.cycle = {
            service : '',
            number : '',
            commenceMent : '',
            allocatedDate : '',
            charterhire : 0.0,
            bunker : 0.0,
            portcharges : 0.0,
            mainvoyage : '',
            allocation : [ {
                
                dtlCost : 0.0,
                vesselOptr : '',
                vessel : '',
                voyage : '',
              
                percentage : 0
            } ],
            totalCost : '',
            
            jounalNo : '',
            
            narration:''
        }
        $scope.cycleList = [];
        for (var i = 1; i < 56; i++) {
            $scope.cycleList.push({
                id : i,
                text : "" + i
            })
        }
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;

            $http.get('app/TransQuot/getVessel').success(function(datas) {
                $scope.vesselList = datas;

                $http.post('voyage/planVoyage/getVesselOperator').success(function(datas) {
                    $scope.vesseloptrList = datas.mloShortNameList;

                    $http.post('app/cosortCycleCost/edit', cycleno).success(function(datas) {
                        $scope.cycle = datas.bConsortiumCycleCostBean;

                        $http.get('app/commonUtility/getVoyageService?service=' + $scope.cycle.service).success(function(voydatas) {
                            $scope.voyageList = voydatas;
                            $scope.cycle.tst = datas.bConsortiumCycleCostBean.number;
                            $timeout(function() {
                                $scope.cycle.charterhire = parseFloat(parseFloat(datas.bConsortiumCycleCostBean.charterhire).toFixed(2));
                                $scope.cycle.bunker = parseFloat(parseFloat(datas.bConsortiumCycleCostBean.bunker).toFixed(2));
                                $scope.cycle.portcharges = parseFloat(parseFloat(datas.bConsortiumCycleCostBean.portcharges).toFixed(2));
                            }, 1000);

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
        $('#commenceDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
            minDate : "01/01/2015"
        });
        $('#allocatedDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false,
            minDate : "01/01/2015"
        })

    }

    if (cycleno != null && cycleno != '' && cycleno != undefined) {
        $scope.editdata();
    } else {
        $scope.dropdown();
    }
    $scope.submit = function(savestatus, allocationstatus) {

        $scope.cycle.totalCost = $scope.cycle.charterhire + $scope.cycle.bunker + $scope.cycle.portcharges;
        var numberofsharing = $scope.cycle.allocation.length;
        for(var i=0 ;i< numberofsharing ;i++){
            var j =$scope.cycle.allocation[i].percentage / 100; 
            $scope.cycle.allocation[i].dtlCost = $scope.cycle.totalCost  * (j);
        }
        
      

        $scope.cycle.savestatus = savestatus;
        $scope.cycle.allocationstatus = allocationstatus;
        $scope.cycle.commenceMent = $('#commenceMent').val();
        $scope.cycle.allocatedDt = $('#allocatedDt').val();
        if (cycleno != null && cycleno != '' && cycleno != undefined) {
            $scope.cycle.id = cycleno;
            $http.post('app/cosortCycleCost/update', $scope.cycle).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Data Updated Successfully");
                    $scope.cycle.tst = data.listConsortiumCycleCostBean.journalNo;
                    $location.path("/controlscreen/conscyclecostsList");
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {

            });

        } else {

            $http.post('app/cosortCycleCost/save', $scope.cycle).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Data Saved Successfully");
                    $location.path("/controlscreen/conscyclecostsList");
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {

            });

        }
    }
});
app.controller('cyclecosttableCtrl', function($scope, $http, $filter, logger) {
    debugger;
    $scope.$watch('cycle.allocation[trIndex].vessel', function(newValue, oldValue) {
        $scope.cycle.allocation[$scope.$index].voyageList = [];
        if (newValue != '' && newValue != undefined) {

            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                $scope.cycle.allocation[$scope.$index].voyageList = datas;

            }).error(function(data) {

            });
        } else {

        }

    });
    $scope.$watch('cycle.allocation[trIndex].voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var obj = $filter('filter')($scope.cycle.allocation[$scope.$index].voyageList, {
                id : newValue
            }, true);
            if (obj != undefined && obj.length > 0) {
                $scope.cycle.allocation[$scope.$index].vesselOptr = obj[0].vesselOptr;

            }

            var url = 'app/portTariffDetails/refresh?voyage=' + newValue + '&vessel=' + $scope.cycle.allocation[$scope.$index].vessel;
            $http.get(url).success(function(datas) {
                var arr = [];
                angular.forEach($scope.cycle.allocation, function(row, idx) {
                    if (row.voyage != '' && row.voyage != null && row.voyage != undefined) {
                        arr.push(row.voyage);
                    }
                });
                if (arr != null && arr.length > 0) {
                    var s = arr.join("','");
                    s = "'" + s + "'"
                    $http.post('app/commonUtility/getCost', s).success(function(costdata) {
                        $scope.cycle.charterhire = parseFloat(parseFloat(costdata.charterhirecost).toFixed(2));
                        $scope.cycle.bunker = parseFloat(parseFloat(costdata.bunkercost).toFixed(2));
                        $scope.cycle.portcharges = parseFloat(parseFloat(costdata.portcharges).toFixed(2));

                    }).error(function(data) {

                    });
                }
            }).error(function(data) {

            });

        }

    });
});

app.filter('numfloat', function() {
    return function(input) {
        return parseFloat(input, 10);
    }
});