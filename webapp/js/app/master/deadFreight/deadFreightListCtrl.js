'use strict';
app.controller('deadFreightListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    var basePath = 'app/deadFreightModule/';

    $scope.getList = function() {
        $http.post(basePath + 'list').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();
    
    

    $scope.add = function() {
        $state.go('app.master.deadFreight.add');
    };

    $scope.editRow = function(collection) {
        $state.go('app.master.deadFreight.edit', { code: collection.code });
    };
    
    $scope.view = function(code) {
        $state.go('app.master.deadFreight.view', { code: code });
    };
    
    $scope.deleteRow = function(collection) {
        ngDialog.openConfirm().then(function() {
            $http.post(basePath + 'delete?code=' + collection.code).success(function(response) {
                if (response) {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList();
                }
            });
        });
    };

    // Upload a physically-signed slot agreement (MULTIPLE allowed — like Agency addendums).
    $scope.signedDocs = [];
    $scope.signedCode = null;

    $scope.uploadSigned = function(el, code) {
        var file = el.files[0];
        if (!file) { return; }
        var fd = new FormData();
        fd.append("file", file);
        fd.append("code", code);
        $http.post(basePath + 'uploadSigned', fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
            .then(function(res) {
                if (res.data && res.data.success) {
                    logger.logSuccess("Signed copy uploaded");
                    if ($scope.signedCode == code) { $scope.loadSigned(code); }
                } else {
                    logger.logError((res.data && res.data.message) || "Upload failed");
                }
            });
        el.value = null;
    };

    $scope.loadSigned = function(code) {
        $http.get(basePath + 'getSignedDocs?code=' + code).success(function(data) {
            $scope.signedDocs = data || [];
        });
    };

    $scope.viewSigned = function(code) {
        $scope.signedCode = code;
        $scope.signedDocs = [];
        $scope.loadSigned(code);
        ngDialog.open({ template: 'dfSignedDialog', scope: $scope, className: 'ngdialog-theme-default', width: 640 });
    };

    $scope.openSignedFile = function(path) {
        if (path) { window.open('filePath/' + path, '_blank'); }
    };

    $scope.deleteSignedDoc = function(signedId) {
        $http.post(basePath + 'deleteSignedDoc?signedId=' + signedId).success(function(ok) {
            if (ok) { logger.logSuccess('Removed'); $scope.loadSigned($scope.signedCode); }
            else { logger.logError('Delete failed'); }
        });
    };

    // Generate + open the slot-agreement Word doc, blanks filled from this record's data.
    $scope.downloadDoc = function(code) {
        $http.post(basePath + 'downloadDoc?code=' + code).success(function(res) {
            if (res && res.success && res.filePath) {
                logger.logSuccess("Document generated.");
                window.open(res.filePath, '_blank');
            } else {
                logger.logError((res && res.message) || "Could not generate document");
            }
        });
    };
});
