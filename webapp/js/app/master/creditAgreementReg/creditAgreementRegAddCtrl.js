'use strict';
app.controller('creditAgreementRegAddCtrl', function($scope, $stateParams, $http, logger, $state, $filter, $timeout, validationService, toaster) {

    $scope.filestax = [];
    $scope.isEdit = false;
    var basePath = 'app/creditAgreementReg/';

    // guard so the payer-driven auto-fill does not overwrite saved values while an
    // existing agreement is being loaded for edit.
    var suppressAutofill = false;

    $scope.doc = {
        creditId: null, payerCode: "", payerName: "", agreementDate: null,
        currencyCode: "", creditLimit: "", creditDays: "", status: "ACTIVE",
        remarks: "", filestax: []
    };

    $scope.payerList = [];
    $scope.currencyList = [];

    // DROPDOWNS
    $http.get(basePath + 'getPayerList').success(function(res) { $scope.payerList = res || []; });
    $http.get(basePath + 'getCurrencyList').success(function(res) { $scope.currencyList = res || []; });

    // When a customer (payer) is picked, seed name + currency/limit/days from the
    // payer master as defaults. The user may override any of them afterwards.
    $scope.onPayerChange = function() {
        if (!$scope.doc.payerCode) return;
        var sel = $filter('filter')($scope.payerList, { id: $scope.doc.payerCode }, true);
        if (sel && sel.length) {
            var txt = sel[0].text || "";
            $scope.doc.payerName = txt.indexOf(' - ') > -1 ? txt.substring(txt.indexOf(' - ') + 3) : txt;
        }
        $http.get(basePath + 'getPayerCredit?payerCode=' + encodeURIComponent($scope.doc.payerCode)).success(function(res) {
            if (res) {
                if (res.payername) { $scope.doc.payerName = res.payername; }
                if (res.currencycode) { $scope.doc.currencyCode = res.currencycode; }
                if (res.creditlimit !== null && res.creditlimit !== undefined) { $scope.doc.creditLimit = '' + res.creditlimit; }
                if (res.creditdays !== null && res.creditdays !== undefined) { $scope.doc.creditDays = '' + res.creditdays; }
            }
        });
    };

    $scope.$watch('doc.payerCode', function(n, o) {
        if (n && n !== o && !suppressAutofill) { $scope.onPayerChange(); }
    });

    // FETCH EDIT DATA
    if ($stateParams.creditId) {
        $scope.isEdit = true;
        suppressAutofill = true;
        $http.get(basePath + 'edit?creditId=' + $stateParams.creditId).success(function(result) {
            if (result) {
                angular.extend($scope.doc, result);
                // agreementDate arrives as a dd/MM/yyyy string (to_char) — keep for the datepicker
                $scope.doc.filestax = [];
                if (result.attachments) {
                    angular.forEach(result.attachments, function(file) {
                        $scope.doc.filestax.push({ filename: file.fileName, filepath: file.filePath, isExisting: true });
                    });
                }
            }
            // re-enable auto-fill only after the model settles, so future user picks work
            $timeout(function() { suppressAutofill = false; });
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

    // dates are dd/MM/yyyy strings from the datepicker
    function parseDmy(s) {
        if (!s) return null;
        if (s instanceof Date) return s;
        var p = String(s).split('/');
        if (p.length !== 3) return null;
        return new Date(parseInt(p[2], 10), parseInt(p[1], 10) - 1, parseInt(p[0], 10));
    }

    // DATE VALIDATION — agreement date cannot be in the future
    $scope.validateDates = function() {
        var today = new Date(); today.setHours(0, 0, 0, 0);
        var agr = parseDmy($scope.doc.agreementDate);
        if (agr && agr > today) {
            logger.logError("Agreement Date cannot be a future date");
            $scope.doc.agreementDate = null; return false;
        }
        return true;
    };

    // SAVE
    $scope.saveDocument = function(form) {
        if (new validationService().checkFormValidity(form) && $scope.validateDates()) {
            var fd = new FormData();
            angular.forEach($scope.filestax, f => fd.append("files", f));
            fd.append("data", JSON.stringify($scope.doc));
            $http.post(basePath + "creditAgreementSave", fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
                .then(function(res) {
                    if (res.data.success) { logger.logSuccess("Saved successfully!"); $scope.cancel(); }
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
            $http.post(basePath + "update", fd, { transformRequest: angular.identity, headers: { 'Content-Type': undefined } })
                .then(function(res) {
                    if (res.data.success) { logger.logSuccess("Updated successfully!"); $scope.cancel(); }
                    else { logger.logError(res.data.message || "Update failed!"); }
                });
        }
    };

    $scope.cancel = () => $state.go('app.master.creditAgreementReg.list');
    $scope.reset = () => $state.reload();
});

// ================= VIEW CONTROLLER =================
app.controller('creditAgreementRegViewCtrl', function($scope, $stateParams, $http, $state) {
    $scope.doc = {};
    if ($stateParams.creditId) {
        $http.post('app/creditAgreementReg/view?creditId=' + $stateParams.creditId).success(function(result) {
            $scope.doc = result;
        });
    }
    $scope.downloadFile = (path) => window.open(path, '_blank');
    $scope.cancel = () => $state.go('app.master.creditAgreementReg.list');
});
