'use strict';
app.controller('insMasterAddCtrl', function($scope, $stateParams, $http, $location, logger, $state) {
      
    $scope.doc = {
         company: [], policyNumber: "", insuranceType: "", insuranceCompany: "",
         policyStartDate: "", policyExpiryDate: "", coverageAmount: "", premiumAmount: "",
         paymentInterval: "", policyStatus: 'ACTIVE', detailList: [], deletedList: []
    };
    
    $scope.attachments = [];
    $scope.riskTypeList = [];
    $scope.riskReferenceList = [];
    // Item 10 (Option A): claim type list — same source as Legal Claim's claim type dropdown.
    $scope.claimTypeList = [];

    var basePath = 'app/insMaster/'; // MARSALINER base path

    // Fetch Dropdowns
    $http.get(basePath + 'getRiskTypeDropDown').success(function(data){ $scope.riskTypeList = data; });
    $http.get(basePath + 'getRiskReferenceDropDown').success(function(data){ $scope.riskReferenceList = data; });
    $http.post('app/legal/claimTypeDropDown').success(function(data){ $scope.claimTypeList = data; });
    
    $scope.isEdit = false;
    var documentId = $stateParams.documentId;
      
    // FETCH EDIT DATA
    if (documentId) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?documentId=' + documentId).success(function (result) {
            if (result) {
                $scope.doc = result;
                $scope.doc.company = result.company ? result.company.split(',') : [];
                if(result.policyStartDate) $scope.doc.policyStartDate = new Date(result.policyStartDate);
                if(result.policyExpiryDate) $scope.doc.policyExpiryDate = new Date(result.policyExpiryDate);
                $scope.attachments = result.attachments ? result.attachments : [];
            }
        });
    }

    $scope.addRow = function() {
        $scope.doc.detailList.push({ id: 0, select: false, deductibleUsd: 0, limitOfLiability: 0, limitPerYear: 0 });
    };
	
    $scope.removeRow = function() {
        var temp = [];
        if(!$scope.doc.deletedList) $scope.doc.deletedList = [];
        angular.forEach($scope.doc.detailList, function(row) {
            if(row.select && row.dtlId) {
                $scope.doc.deletedList.push(row.dtlId);
            } else if (!row.select) {
                temp.push(row);
            }
        });
        $scope.doc.detailList = temp;
    };

    // ================== STRICT UI VALIDATION ==================
    $scope.validateMandatoryFields = function() {
        if (!$scope.doc.company || $scope.doc.company.length === 0) { logger.logError("Please select Company!"); return false; }
        if (!$scope.doc.policyNumber) { logger.logError("Please enter Policy Number!"); return false; }
        if (!$scope.doc.insuranceType) { logger.logError("Please select Insurance Type!"); return false; }
        if (!$scope.doc.insuranceCompany) { logger.logError("Please enter Insurance Company!"); return false; }
        if (!$scope.doc.policyStartDate) { logger.logError("Please select Policy Start Date!"); return false; }
        if (!$scope.doc.policyExpiryDate) { logger.logError("Please select Policy Expiry Date!"); return false; }
        
        // Attachment is mandatory for Add (Not strictly mandatory for Edit if already uploaded)
        if (!$scope.isEdit && $scope.attachments.length === 0) {
            logger.logError("Please attach at least one file!"); return false;
        }

        // Detail List Validation
        if (!$scope.doc.detailList || $scope.doc.detailList.length === 0) {
            logger.logError("Please add at least one Detail row!"); return false;
        }

        for (var i = 0; i < $scope.doc.detailList.length; i++) {
            var row = $scope.doc.detailList[i];
            // Item 10: Claim Type is what Legal Claim looks up for auto-fill, so it's required.
            if (!row.claimType)     { logger.logError("Row " + (i + 1) + ": Claim Type is mandatory!"); return false; }
            if (!row.riskType)      { logger.logError("Row " + (i + 1) + ": Risk Type is mandatory!"); return false; }
            if (!row.riskReference) { logger.logError("Row " + (i + 1) + ": Risk Reference is mandatory!"); return false; }
        }

        return true; // All good
    };
    // ==========================================================

    $scope.saveInsurance = function() {
        // Stop saving if validation fails
        if (!$scope.validateMandatoryFields()) {
            return;
        }

        var fd = new FormData();
        angular.forEach($scope.attachments, function(file){ if(file.files) fd.append("files", file.files); });
        
        var data = angular.copy($scope.doc);
        data.company = data.company.join(',');
        fd.append("data", JSON.stringify(data));

        $http.post(basePath + "leaseDocSave", fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
        .success(function(response) {
            if(response && response.success) { 
                logger.logSuccess("Saved successfully !");
                $scope.cancel();
            } else {
            	logger.logError("Failed to save! Please check backend logs.");
            }
        }).error(function() {
            logger.logError("Server Error! Check backend DB logic.");
        });
    };
    
    $scope.updateInsurance = function() {   
        // Stop updating if validation fails
        if (!$scope.validateMandatoryFields()) {
            return;
        }

        var fd = new FormData();
        angular.forEach($scope.attachments, function(file){ if(file.files) fd.append("files", file.files); });
        
        var data = angular.copy($scope.doc);
        data.company = data.company.join(',');
        fd.append("data", JSON.stringify(data));

        $http.post(basePath + "update", fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
        .success(function(response) {
            if(response && response.success) { 
                logger.logSuccess("Updated successfully !");
                $scope.cancel();
            } else {
            	logger.logError("Failed to update! Please check backend logs.");
            }
        }).error(function() {
            logger.logError("Server Error! Check backend DB logic.");
        });
    };

    $scope.onFileSelect = function(files) {
        if (!files || files.length === 0) return;
        angular.forEach(files, function(file){ $scope.attachments.push({ files: file }); });
    };

    $scope.cancel = function() {
    	$state.go('app.master.insMaster.list');
    };
    
    $scope.reset = function() {
    	$state.reload();
    };
});