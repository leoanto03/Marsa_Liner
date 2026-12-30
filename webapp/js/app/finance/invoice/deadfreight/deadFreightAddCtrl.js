'use strict';
app.controller('deadFreightAddCtrl', function($scope, $filter, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams, validationService) {

    // Initial State Object
    $scope.freight = {
        feederOperator: '',
        service: '',
        vessel: '',
        validFrom: '',
        validTill: '',
        remarks: '',
        files: [],
        freightdtlList: [{
            select: false,
            pol: '',
            polterminal: '',
            polList: []
        }]
    };

    $scope.isEdit = false;

    // --- Dropdown Lists ---
    $scope.freightPartiesList = [];
    $http.post('/app/slotPurchase/feederOperatorList').success(function(data) {
        if (data) $scope.freightPartiesList = data;
    });

    $scope.serviceList = [];
    $http.post('/api/slotPurchase/getServiceList').success(function(data) {
        if (data) $scope.serviceList = data;
    });

    $scope.vesselList = [];
    $http.get('/app/commonUtility/getVesselList').success(function(data) {
        if (data) $scope.vesselList = data;
    });

    // --- Dependent Dropdown Logic (Terminal based on Service) ---
    $scope.termlist = [];
    $scope.$watch('freight.service', function(newValue) {
        if (newValue) {
            var params = { "service": newValue };
            $http.post('/app/deadFreightModule/gettermlist', params).success(function(data) {
                if (data) $scope.termlist = data;
            });
        } else {
            $scope.termlist = [];
        }
    });

    // --- Dependent Logic (Port based on Terminal selection in Table) ---
    $scope.$watch('freight.freightdtlList', function(newVal, oldVal) {
        if (newVal) {
            angular.forEach(newVal, function(row, index) {
                var oldRow = (oldVal && oldVal[index]) ? oldVal[index] : null;
                if (oldRow && row.polterminal !== oldRow.polterminal) {
                    row.pol = "";
                    if (row.polterminal) {
                        var params = { "polterminal": row.polterminal };
                        $http.post('/app/deadFreightModule/getPortList', params).success(function(data) {
                            if (data && data.length > 0) {
                                row.pol = data[0].text || data[0].id;
                            }
                        });
                    }
                }
            });
        }
    }, true);

    // --- File Upload Logic ---
    $scope.files = [];
    $scope.uploadFile = function(element) {
        $scope.$apply(function() {
            $scope.excelfile = element.files[0];
        });
    };

    $scope.adduploadfiles = function() {
        if (!$scope.excelfile) {
            logger.logError("Please select the file");
            return;
        }
        $scope.files.push($scope.excelfile);
        $scope.freight.files.push({
            fileName: $scope.excelfile.name,
            filePath: ''
        });
        $scope.excelfile = null;
    };

    $scope.deleteuploadfiles = function(fileName) {
        $scope.files = $scope.files.filter(f => f.name !== fileName);
        $scope.freight.files = $scope.freight.files.filter(f => f.fileName !== fileName);
    };

    // --- Table Row Actions ---
    $scope.addFollowUpRow = function() {
        $scope.freight.freightdtlList.push({
            select: false,
            pol: '',
            polterminal: '',
            polList: []
        });
    };

    $scope.removeFollowUpRow = function() {
        var count = 0;
        var temp = [];
        angular.forEach($scope.freight.freightdtlList, function(row) {
            if (row.select) count++;
            else temp.push(row);
        });
        if (count == 0) logger.logError("Please select row to delete");
        else $scope.freight.freightdtlList = temp;
    };

    // --- Save & Main Actions ---
    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $http.post('/app/deadFreightModule/save', $scope.freight).then(function(response) {
                if (response.data.success || response.data.code) {
                    var freightId = response.data.code;
                    // Upload files if any
                    angular.forEach($scope.files, function(fileItem) {
                        $scope.uploadFileBinary(fileItem, freightId);
                    });
                    logger.logSuccess("Saved Successfully!");
                    $scope.cancel();
                } else {
                    logger.logError(response.data.message || "Error saving");
                }
            });
        } else {
            logger.logError("Please fill all mandatory fields");
        }
    };

    $scope.uploadFileBinary = function(file, code) {
        var frmData = new FormData();
        frmData.append("file", file);
        frmData.append("code", code);
        $.ajax({
            type: "POST",
            url: '/app/deadFreightModule/saveuploadfile',
            data: frmData,
            contentType: false,
            processData: false
        });
    };
$scope.cancel = function() {
    // Force a clean state transition
    $state.go('app.master.deadFreight.list', {}, {reload: true}); 
};

    $scope.reset = function() {
        $state.reload();
    };
});