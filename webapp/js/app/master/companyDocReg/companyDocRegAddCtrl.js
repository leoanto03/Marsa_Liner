'use strict';
app.controller('companyDocRegAddCtrl', function($scope, $stateParams, $http, logger, $state, $filter, validationService, toaster) {
    
    $scope.filestax = [];
    $scope.isEdit = false;
    var basePath = 'app/companyDocReg/';

    $scope.doc = {
        documentId: null, documentName: "", documentNumber: "", issuingAuthority: "",
        issueDate: null, expiryDate: null, hasExpiry: true, status: "", remarks: "", filestax: [], docType: ""
    };
    
    $scope.docTypeList = [
        {id:'Trade/Company', text:'Trade License / Company Registration'},
        {id:'VAT', text:'VAT Certificate'}, {id:'MOA', text:'MOA'},
        {id:'MOU', text:'MOU'}, {id:'Other', text:'Other corporate documents'}
    ];
    
    // FETCH EDIT DATA
    if ($stateParams.companyDocID) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?companyDocID=' + $stateParams.companyDocID).success(function(result) {
            if (result) {
                angular.extend($scope.doc, result);
                // issueDate / expiryDate arrive as dd/MM/yyyy strings (to_char) — keep for the datepicker
                $scope.doc.hasExpiry = !!$scope.doc.expiryDate;
                
                $scope.doc.filestax = [];
                if (result.attachments) {
                    angular.forEach(result.attachments, function(file) {
                        $scope.doc.filestax.push({ filename: file.fileName, filepath: file.filePath, isExisting: true });
                    });
                }
            }
        });
    }

    // FILE UPLOAD LOGIC
    $scope.uploadFile = (el) => $scope.$apply(() => $scope.documents = el.files[0]);

    $scope.adduploadfilesTax = function() {
        if (!$scope.documents) return logger.logError("Please select a file");
        
        var exists = $filter('filter')($scope.doc.filestax, { filename: $scope.documents.name }, true);
        if (exists && exists.length > 0) return logger.logError("File already added");

        $scope.filestax.push($scope.documents);
        $scope.doc.filestax.push({ filename: $scope.documents.name, isNew: true });
        angular.element("input[type='file']").val(null);
        $scope.documents = null;
    };

    $scope.deleteuploadfilestax = function(filename) {
        $scope.filestax = $scope.filestax.filter(f => f.name !== filename && f.filename !== filename);
        $scope.doc.filestax = $scope.doc.filestax.filter(f => f.filename !== filename);
    };
    
    $scope.downloadFile = (path) => window.open(path, '_blank');

    // Non-expiring docs (e.g. VAT certificate): clear expiry when the box is unchecked.
    $scope.onExpiryToggle = function() {
        if (!$scope.doc.hasExpiry) { $scope.doc.expiryDate = null; }
    };

    // dates are dd/MM/yyyy strings from the datepicker
    function parseDmy(s) {
        if (!s) return null;
        if (s instanceof Date) return s;
        var p = String(s).split('/');
        if (p.length !== 3) return null;
        return new Date(parseInt(p[2], 10), parseInt(p[1], 10) - 1, parseInt(p[0], 10));
    }

    // DATE VALIDATION
    $scope.validateDates = function() {
        var today = new Date(); today.setHours(0, 0, 0, 0);
        var iss = parseDmy($scope.doc.issueDate);
        var exp = parseDmy($scope.doc.expiryDate);
        if (iss && iss > today) {
            logger.logError("Issue Date cannot be a future date");
            $scope.doc.issueDate = null; return false;
        }
        if (exp) {
            if (exp < today) {
                logger.logError("Expiry Date cannot be a past date");
                $scope.doc.expiryDate = null; return false;
            }
            if (iss && exp < iss) {
                logger.logError("Expiry Date cannot be less than Issue Date");
                $scope.doc.expiryDate = null; return false;
            }
        }
        return true;
    };

    // SAVE
    $scope.saveDocument = function(form) {
        if (new validationService().checkFormValidity(form) && $scope.validateDates()) {
            var fd = new FormData();
            angular.forEach($scope.filestax, f => fd.append("files", f));
            fd.append("data", JSON.stringify($scope.doc));

            $http.post(basePath + "companyDocSave", fd, { transformRequest: angular.identity, headers: {'Content-Type': undefined} })
            .then(function(res) {
                if(res.data.success) { logger.logSuccess("Saved successfully!"); $scope.cancel(); }
                else { logger.logError(res.data.message || "Save failed!"); }
            });
        } else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };
    
    // UPDATE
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

    $scope.cancel = () => $state.go('app.master.companyDocReg.list');
    $scope.reset = () => $state.reload();
});

// ================= VIEW CONTROLLER =================
app.controller('companyDocRegViewCtrl', function($scope, $stateParams, $http, $state) {
    $scope.doc = {};
    if ($stateParams.documentId) {
        $http.post('api/companyDocReg/view?documentId=' + $stateParams.documentId).success(function(result) {
            $scope.doc = result;
        });
    }
    $scope.cancel = () => $state.go('app.master.companyDocReg.list');
});