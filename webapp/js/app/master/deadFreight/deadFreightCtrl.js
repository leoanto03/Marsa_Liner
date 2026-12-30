'use strict';
app.controller('deadFreightAddCtrl', function($scope, $stateParams, $http, logger, $state, $filter, validationService, toaster) {
    
    $scope.freightPartiesList = [];
    $scope.serviceList = [];
    $scope.vesselList = [];
    $scope.termlist = [];

    $scope.freight = {
        feederOperator: '', service: '', vessel: '', validFrom: '', validTill: '', 
        remarks: '', files: [], freightdtlList: [{ select: false, pol: '', polterminal: '', amountUsd: null }]
    };

    $scope.isEdit = false;
    $scope.isView = ($state.current.name.indexOf('view') !== -1);
    
    var basePath = 'app/deadFreightModule/';

    // 2. Fetch Data from Backend
    $http.get(basePath + 'getPartyList').success(function(data) {
        $scope.freightPartiesList = data ? data : [];
    });

    $http.get(basePath + 'getServiceList').success(function(data) {
        $scope.serviceList = data ? data : [];
    });

    $http.get(basePath + 'getVesselList').success(function(data) {
        $scope.vesselList = data ? data : [];
    });

    // Load the selected service's full port rotation (from sector_port, ordered by sl_no).
    //   autofill=true  -> user picked a service: replace the detail rows with the rotation.
    //   autofill=false -> edit/view load: only populate the Terminal dropdown options so the
    //                     saved rows render their names, WITHOUT clobbering the saved rows.
    $scope.loadRotation = function(serviceCode, autofill) {
        if (!serviceCode) { $scope.termlist = []; return; }
        $http.post(basePath + 'getRotation', { service: serviceCode }).success(function(data) {
            $scope.termlist = data ? data : [];
            if (autofill) {
                $scope.freight.freightdtlList = ($scope.termlist).map(function(p) {
                    return { select: false, polterminal: p.id, pol: p.text, amountUsd: null };
                });
                if ($scope.freight.freightdtlList.length === 0) {
                    $scope.freight.freightdtlList = [{ select: false, pol: '', polterminal: '', amountUsd: null }];
                }
            }
        });
    };

    // User picked a Service -> auto-load its rotation into the detail table.
    $scope.onServiceChange = function() {
        $scope.loadRotation($scope.freight.service, true);
    };

    // Keep the Port cell in sync if the user changes a row's Terminal manually.
    $scope.onTerminalChange = function(row) {
        var match = ($scope.termlist || []).filter(function(t) { return t.id === row.polterminal; })[0];
        row.pol = match ? match.text : '';
    };

    // EDIT/VIEW FETCH
    if ($stateParams.code) {
        $scope.isEdit = !$scope.isView;
        $http.post(basePath + 'edit?code=' + $stateParams.code).success(function(data) {
            if(data) {
                $scope.freight = data;
                if(data.validFrom) $scope.freight.validFrom = $filter('date')(new Date(data.validFrom), 'dd/MM/yyyy');
                if(data.validTill) $scope.freight.validTill = $filter('date')(new Date(data.validTill), 'dd/MM/yyyy');
                $scope.loadRotation($scope.freight.service, false);
            }
        });
    }

    // Rows add/remove
    $scope.addFollowUpRow = function() {
        $scope.freight.freightdtlList.push({ select: false, pol: '', polterminal: '', amountUsd: null });
    };

    $scope.removeFollowUpRow = function() {
        var temp = [];
        if (!$scope.freight.deletedList) $scope.freight.deletedList = [];
        angular.forEach($scope.freight.freightdtlList, function(row) {
            if (row.select) {
                if (row.freightDtlId) $scope.freight.deletedList.push(row.freightDtlId);
            } else {
                temp.push(row);
            }
        });
        $scope.freight.freightdtlList = temp;
    };

    // Save
    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'save', $scope.freight).success(function(res) {
                if (res.success || res.code) {
                    if($scope.files && $scope.files.length > 0) {
                        $scope.uploadFiles(res.code || res.id);
                    }
                    logger.logSuccess("Saved Successfully!");
                    $scope.cancel();
                }
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    // Update
    $scope.update = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post(basePath + 'update', $scope.freight).success(function(res) {
                if ($scope.files && $scope.files.length > 0) {
                    $scope.uploadFiles($scope.freight.code);
                }
                logger.logSuccess("Updated Successfully!");
                $scope.cancel();
            });
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    // Upload files logic
    $scope.uploadFiles = function(code) {
        angular.forEach($scope.files, function(file) {
            var fd = new FormData();
            fd.append("file", file);
            fd.append("code", code);
            $http.post(basePath + 'saveuploadfile', fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined}});
        });
    };

    $scope.cancel = function() {
        $state.go('app.master.deadFreight.list');
    };
    
    $scope.files = [];
    $scope.uploadFile = function(el) { 
        $scope.$apply(function() {
            $scope.excelfile = el.files[0];
        }); 
    };
    
    $scope.adduploadfiles = function() {
        if ($scope.excelfile) {
            $scope.files.push($scope.excelfile);
            $scope.freight.files.push({ fileName: $scope.excelfile.name, isNew: true });
            $scope.excelfile = null;
        }
    };
});