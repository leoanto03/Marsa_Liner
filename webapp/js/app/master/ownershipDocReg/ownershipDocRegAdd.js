'use strict';
app.controller('ownershipDocRegAddCtrl', function($scope, $stateParams, $http, logger, $state, $filter) {
    
    $scope.doc = {
        documentId: null,
        documentName: "",
        documentNumber: "",
        assetType:"",
        issuingAuthority: "",
        issueDate: null,
        expiryDate: null,
        status: "",
        remarks: ""
    };
    $scope.attachments = [];
    $scope.isEdit = false;
    var basePath = 'app/legal/ownershipDocReg/';

    // EDIT FETCH
    var docId = $stateParams.documentId;
    if (docId) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?documentId=' + docId).success(function (result) {
            if (result) {
                angular.extend($scope.doc, result);
                $scope.doc.issueDate = result.issueDate ? new Date(result.issueDate) : null;
                $scope.doc.expiryDate = result.expiryDate ? new Date(result.expiryDate) : null;
                $scope.attachments = result.attachments || [];
            }
        });
    }

    $scope.cancel = function() {
        $state.go('app.master.ownershipDocReg.list');
    };

    $scope.saveDocument = function() {
        if(!$scope.doc.documentName) return logger.logError("Please Enter Document Name");
        
        var fd = new FormData();
        angular.forEach($scope.attachments, function(file) {
            if(file.files) fd.append("files", file.files);
        });
        fd.append("data", JSON.stringify($scope.doc));

        $http.post(basePath + "DocSave", fd, {
            transformRequest: angular.identity,
            headers: { 'Content-Type': undefined }
        }).then(function success(response) {
            if(response.data.success) { 
                logger.logSuccess("Saved successfully!");
                $scope.cancel();
            } else {
                logger.logError(response.data.message || "Save failed");
            }
        });
    };

    $scope.update = function() {       
        var fd = new FormData();
        angular.forEach($scope.attachments, function(file) {
            if(file.files) fd.append("files", file.files);
        });
        fd.append("data", JSON.stringify($scope.doc));

        $http.post(basePath + "update", fd, {
            transformRequest: angular.identity,
            headers: { 'Content-Type': undefined }
        }).then(function success(response) {
            if(response.data.documentId || response.data.success) { 
                logger.logSuccess("Updated successfully!");
                $scope.cancel();
            }
        });
    };

    $scope.onFileSelect = function(files) {
        angular.forEach(files, function(file) {
            $scope.attachments.push({ files: file });
        });
    };
});

// View Controller logic
app.controller('ownershipDocRegViewsCtrl', function($scope, $stateParams, $http, logger, $state) {
    $scope.doc = {};
    $scope.attachments = [];
    var basePath = 'api/legal/ownershipDocReg/';

    if ($stateParams.documentId) {
        $http.post(basePath + 'edit?documentId=' + $stateParams.documentId).success(function (result) {
            $scope.doc = result;
            $scope.attachments = result.attachments || [];
        });
    }
    $scope.cancel = function() { $state.go('app.master.ownershipDocReg.list'); };
});