'use strict';
app.controller('deadFreightEditCtrl', function($scope, $stateParams, $http, logger, $state, $filter, validationService, toaster) {
    
    $scope.freight = {
        code: '', feederOperator: '', service: '', vessel: '', validFrom: '', validTill: '', 
        remarks: '', files: [], freightdtlList: [], deletedList: []
    };

    var basePath = 'app/deadFreightModule/';

    // Dropdown Lists
    $http.post('api/slotPurchase/feederOperatorList').success(data => $scope.freightPartiesList = data);
    $http.post('api/slotPurchase/getServiceList').success(data => $scope.serviceList = data);
    $http.get('app/commonUtility/getVesselList').success(data => $scope.vesselList = data);

    $scope.$watch('freight.service', function(nv) {
        if (nv) $http.post(basePath + 'gettermlist', { service: nv }).success(data => $scope.termlist = data);
    });

    // FETCH DATA FOR EDIT
    var code = $stateParams.code;
    if (code) {
        $http.post(basePath + 'edit?code=' + code).success(function(data) {
            if (data) {
                $scope.freight = data;
                $scope.freight.validFrom = $filter('date')(new Date(data.validFrom), 'dd/MM/yyyy');
                $scope.freight.validTill = $filter('date')(new Date(data.validTill), 'dd/MM/yyyy');
            }
        });
    }

    $scope.addFollowUpRow = function() {
        $scope.freight.freightdtlList.push({ select: false, pol: '', polterminal: '' });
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
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.uploadFiles = function(code) {
        angular.forEach($scope.files, function(file) {
            var fd = new FormData();
            fd.append("file", file);
            fd.append("code", code);
            $http.post(basePath + 'saveuploadfile', fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined}});
        });
    };

    $scope.cancel = () => $state.go('app.master.deadFreight.list');
    $scope.files = [];
    $scope.uploadFile = (el) => { $scope.$apply(() => $scope.excelfile = el.files[0]); };
    $scope.adduploadfiles = () => {
        if ($scope.excelfile) {
            $scope.files.push($scope.excelfile);
            $scope.freight.files.push({ fileName: $scope.excelfile.name, isNew: true });
            $scope.excelfile = null;
        }
    };
});