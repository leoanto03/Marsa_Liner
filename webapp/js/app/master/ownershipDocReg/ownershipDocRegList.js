'use strict';
app.controller('ownershipDocRegListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;  

    var basePath = 'app/legal/ownershipDocReg/';

    $scope.getList = function() {
        $http.get(basePath + 'Doclist').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    $scope.add = function() {
        $state.go('app.master.ownershipDocReg.add');
    }; 

    $scope.editRow = function(id) {
        $state.go('app.master.ownershipDocReg.edit', { documentId: id });
    };
    
    $scope.viewRow = function(id) {
        $state.go('app.master.ownershipDocReg.view', { documentId: id });
    };
    
    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?documentId=' + id).success(function(result) {
                if (result == true) {
                    logger.logSuccess("Deleted Successfully");
                    $scope.getList();
                } else {
                    logger.logError("Error in Delete");
                }
            });
        });
    };

    // Upload the physically-signed scan as the final registered copy; locks further uploads.
    $scope.uploadSigned = function(el, documentId) {
        var file = el.files[0];
        if (!file) return;
        var fd = new FormData();
        fd.append("file", file);
        fd.append("documentId", documentId);
        $http.post(basePath + 'uploadSigned', fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
            .then(function(res) {
                if (res.data && res.data.success) {
                    logger.logSuccess("Signed copy uploaded — document is now registered.");
                    $scope.getList();
                } else {
                    logger.logError((res.data && res.data.message) || "Upload failed");
                }
            });
        el.value = null;
    };

    $scope.viewSigned = function(path) {
        if (path) { window.open(path, '_blank'); }
    };
});
