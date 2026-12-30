'use strict';

// ================= ADD / EDIT CONTROLLER =================
app.controller('leaseDocRegAddCtrl', function($scope, $stateParams, $http, logger, $state, $filter, validationService, toaster) {
      
    $scope.filestax = [];
    $scope.documents = null;
    $scope.isEdit = false;

    $scope.doc = {
        documentId: null, documentName: "", documentNumber: "",
        issuingAuthority: "", issueDate: null, expiryDate: null,
        status: "", remarks: "", filestax: [] 
   	};
    
    var basePath = 'app/leaseDocReg/';

    // EDIT FETCH
    if ($stateParams.documentId) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?documentId=' + $stateParams.documentId).success(function (result) {
            if (result) {
                angular.extend($scope.doc, result);
                $scope.doc.issueDate = result.issueDate ? new Date(result.issueDate) : null;
                $scope.doc.expiryDate = result.expiryDate ? new Date(result.expiryDate) : null;
                $scope.doc.filestax = [];
                if (result.attachments && result.attachments.length > 0) {
                    angular.forEach(result.attachments, function(file) {
                        $scope.doc.filestax.push({ filename: file.fileName, filepath: file.filePath, isExisting: true });
                    });
                }
            }
        });
    }

    $scope.validateDates = function() {
        var today = new Date(); today.setHours(0, 0, 0, 0); 
        if ($scope.doc.issueDate && new Date($scope.doc.issueDate) > today) {
            logger.logError("Issue Date cannot be a future date");
            $scope.doc.issueDate = null; return false;
        }
        if ($scope.doc.expiryDate) {
            var exp = new Date($scope.doc.expiryDate);
            if (exp < today) {
                logger.logError("Expiry Date cannot be a past date");
                $scope.doc.expiryDate = null; return false;
            }
            if ($scope.doc.issueDate && exp < new Date($scope.doc.issueDate)) {
                logger.logError("Expiry Date cannot be less than Issue Date");
                $scope.doc.expiryDate = null; return false;
            }
        }
        return true;
    };

    $scope.uploadFile = (el) => $scope.$apply(() => $scope.documents = el.files[0]);
    
    $scope.adduploadfilesTax = function() {
        if (!$scope.documents) return logger.logError("Please select the file");
        var obj = $filter('filter')($scope.doc.filestax, { filename: $scope.documents.name }, true);
        if (obj && obj.length > 0) return logger.logError("File already added");

        $scope.filestax.push($scope.documents); 
        $scope.doc.filestax.push({ filename: $scope.documents.name, filepath: '', isNew: true });
        angular.element("input[type='file']").val(null); 
        $scope.documents = null;
    };

    $scope.deleteuploadfilestax = function(filename) {
        $scope.filestax = $scope.filestax.filter(f => f.name !== filename && f.filename !== filename);
        $scope.doc.filestax = $scope.doc.filestax.filter(f => f.filename !== filename);
    };

    $scope.downloadFile = function(path) { if(path) window.open(path, '_blank'); };

    $scope.saveDocument = function(form) {
        if (new validationService().checkFormValidity(form) && $scope.validateDates()) {
            var fd = new FormData();
            angular.forEach($scope.filestax, f => fd.append("files", f));
            fd.append("data", JSON.stringify($scope.doc));

            $http.post(basePath + "leaseDocSave", fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined} })
            .then(function(res) {
                if(res.data.success) { logger.logSuccess("Saved successfully!"); $scope.cancel(); }
                else { logger.logError(res.data.message || "Save failed!"); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.update = function(form) {       
        if (new validationService().checkFormValidity(form) && $scope.validateDates()) {
            var fd = new FormData();
            angular.forEach($scope.filestax, f => fd.append("files", f));
            fd.append("data", JSON.stringify($scope.doc));

            $http.post(basePath + "update", fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined} })
            .then(function(res) {
                if(res.data.success) { logger.logSuccess("Updated successfully!"); $scope.cancel(); }
                else { logger.logError(res.data.message || "Update failed!"); }
            });
        }
    };

    $scope.cancel = () => $state.go('app.master.leaseDocReg.list');
    $scope.reset = () => $state.reload();
});

// ================= VIEW CONTROLLER =================
app.controller('leaseDocRegViewCtrl', function($scope, $stateParams, $http, $state) {
    $scope.doc = {};
    if ($stateParams.documentId) {
        $http.post('api/leaseDocReg/edit?documentId=' + $stateParams.documentId).success(function (result) {
            $scope.doc = result;
        });
    }
    $scope.downloadFile = (path) => { if(path) window.open(path, '_blank'); };
    $scope.cancel = () => $state.go('app.master.leaseDocReg.list');
});