'use strict';

// ================= ADD / EDIT CONTROLLER =================
app.controller('insuranceDocRegAddCtrl', function($scope, $stateParams, $http, logger, $state, validationService, toaster) {
      
    $scope.doc = {
         policyNumber: "", insuranceType: "", insuranceCompany: "",
         policyStartDate: "", policyExpiryDate: "", coverageAmount: "", premiumAmount: "",
         paymentInterval: "", policyStatus: 'ACTIVE',
         // 2026-05-22 (UAT review): deductible-detail rows tagged by claim type
         detailList: [], deletedList: []
    };
    $scope.attachments = [];
    $scope.isEdit = false;
    var basePath = 'app/insDocReg/';

    // Document-register policy categories. These are intentionally separate
    // from the vessel/charter insurance calculation types.
    $scope.insuranceTypeList = [
        { id: 'CONTAINER', text: 'Container' },
        { id: 'PI', text: 'P&I' },
        { id: 'HM', text: 'H&M' },
        { id: 'WAR', text: 'War' }
    ];

    // 2026-05-22 (UAT review): dropdowns for the merged deductible grid
    $scope.claimTypeList = [];
    $scope.riskTypeList = [];
    $scope.riskReferenceList = [];
    $http.get(basePath + 'getClaimTypeDropDown').success(function(d){ $scope.claimTypeList = d || []; });
    $http.get(basePath + 'getRiskTypeDropDown').success(function(d){ $scope.riskTypeList = d || []; });
    $http.get(basePath + 'getRiskReferenceDropDown').success(function(d){ $scope.riskReferenceList = d || []; });

    // EDIT FETCH
    if ($stateParams.documentId) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?documentId=' + $stateParams.documentId).success(function (result) {
            if (result) {
                angular.extend($scope.doc, result);
                // policyStartDate / policyExpiryDate arrive as dd/MM/yyyy strings (to_char)
                $scope.attachments = result.attachments || [];
                $scope.doc.detailList = result.detailList || [];
                $scope.doc.deletedList = [];
            }
        });
    }

    // 2026-05-22 (UAT review): detail-row management for the deductible grid
    $scope.addRow = function() {
        $scope.doc.detailList.push({ dtlId: '', select: false, deductibleUsd: 0, limitOfLiability: 0, limitPerYear: 0 });
    };

    $scope.removeRow = function() {
        var keep = [];
        if (!$scope.doc.deletedList) $scope.doc.deletedList = [];
        angular.forEach($scope.doc.detailList, function(row) {
            if (row.select && row.dtlId) {
                $scope.doc.deletedList.push(String(row.dtlId));
            } else if (!row.select) {
                keep.push(row);
            }
        });
        $scope.doc.detailList = keep;
    };

    $scope.saveInsurance = function(form) {
        if (new validationService().checkFormValidity(form)) {
            var fd = new FormData();
            angular.forEach($scope.attachments, file => fd.append("files", file.files));
            var data = angular.copy($scope.doc);
            fd.append("data", JSON.stringify(data));

            $http.post(basePath + "leaseDocSave", fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined}}).then(function (res) {
                if(res.data.success) { logger.logSuccess("Saved successfully!"); $scope.cancel(); }
                else { logger.logError("Save Failed"); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.updateInsurance = function(form) {
        if (new validationService().checkFormValidity(form)) {
            var fd = new FormData();
            angular.forEach($scope.attachments, file => fd.append("files", file.files));
            var data = angular.copy($scope.doc);
            fd.append("data", JSON.stringify(data));

            $http.post(basePath + "update", fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined}}).then(function (res) {
                if(res.data.success) { logger.logSuccess("Updated successfully!"); $scope.cancel(); }
            });
        }
    };
 
    $scope.onFileSelect = function(files) {
        angular.forEach(files, file => $scope.attachments.push({ files: file }));
    };

    $scope.cancel = () => $state.go('app.master.insuranceDocReg.list');
    $scope.reset = () => $state.reload();
});

// ================= VIEW CONTROLLER =================
app.controller('insuranceDocRegViewCtrl', function($scope, $stateParams, $http, $state) {
    $scope.doc = {};
    $scope.attachments = [];
    if ($stateParams.documentId) {
        $http.post('app/insDocReg/edit?documentId=' + $stateParams.documentId).success(function (result) {
            $scope.doc = result;
            $scope.attachments = result.attachments || [];
        });
    }
    $scope.downloadFile = (path) => window.open(path, '_blank');
    $scope.cancel = () => $state.go('app.master.insuranceDocReg.list');
});
