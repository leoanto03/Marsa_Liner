'use strict';
app.controller('kpiEvalAddEditCtrl', function(
    $scope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties,
    $window, $stateParams, toaster, validationService, $controller, $timeout
) {

    $scope.isEdit = false;
    $scope.kpiEvalScheme = {
        esCode: '', entity: '', efreq: '', schemeName: '',
        validFrom: '', validTill: '', kpiCatDtl: []
    };

    $scope.tempkpicatDtl = {
        kpiDtlCode: '', kpiCatCode: '', kpiCategories: '', percentage: '', select: false
    };

    $scope.eFreqList = [
        { id: 'Monthly',     text: 'Monthly'     },
        { id: 'Quarterly',   text: 'Quarterly'   },
        { id: 'Half Yearly', text: 'Half Yearly' },
        { id: 'Annual',      text: 'Annual'      }
    ];
    $scope.entityList        = [{ id: 'Agency', text: 'Agency' }];
    $scope.kpiCategoriesList = [];

    var esCode = $stateParams.esCode;
    var basePath = 'app/kpiEvalScheme/';

    // ================= FETCH CATEGORIES =================
    $http.get(basePath + 'getKpiCategoriesList').success(function (data) {
        $scope.kpiCategoriesList = data;
        if (!esCode) {
            $scope.kpiEvalScheme.kpiCatDtl = [];
            for (var i = 0; i < data.length; i++) {
                $scope.kpiEvalScheme.kpiCatDtl.push({
                    kpiDtlCode: '', kpiCatCode: data[i].id, kpiCategories: data[i].id,
                    percentage: '', select: false
                });
            }
        }
    }).error(function () {
        logger.logError("Error loading KPI categories");
    });

    // ================= FETCH FOR EDIT =================
   if (esCode) {
    $scope.isEdit = true;
    $http.post(basePath + 'edit?esCode=' + esCode).success(function (result) {
        $scope.kpiEvalScheme = result;
        
        if($scope.kpiEvalScheme.kpiCatDtl) {
            angular.forEach($scope.kpiEvalScheme.kpiCatDtl, function(row) {
                if(row.percentage) {
                    row.percentage = Number(row.percentage);
                }
            });
        }
    }).error(function (data) {
        logger.logError("Server Error during Edit");
    });
}

    // ================= GRID ROW ACTIONS =================
    $scope.addCredRow = function () {
        var tmp = angular.copy($scope.tempkpicatDtl);
        $scope.kpiEvalScheme.kpiCatDtl.push(tmp);
    };

    $scope.removeCredRow = function () {
        var count = 0;
        ngDialog.openConfirm().then(function () {
            for (var i = $scope.kpiEvalScheme.kpiCatDtl.length - 1; i >= 0; i--) {
                if ($scope.kpiEvalScheme.kpiCatDtl[i].select == true) {
                    count++;
                    $scope.kpiEvalScheme.kpiCatDtl.splice(i, 1);
                }
            }
            if (count > 0) { logger.logSuccess('Deleted Successfully'); } 
            else { logger.logError('Please select the row to delete!'); }
        });
    };

    // ================= DUPLICATE CHECK (Deep Watch) =================
    var watchersCreated = {};
    $scope.$watch('kpiEvalScheme.kpiCatDtl', function (newVal, oldVal) {
        if (!newVal || newVal.length === 0) return;

        angular.forEach(newVal, function (row, index) {
            var rowKey = 'row_' + index + '_' + (row.kpiDtlCode || 'new');
            if (watchersCreated[rowKey]) return;

            watchersCreated[rowKey] = true;
            var unwatch = $scope.$watch(function () { return newVal[index] ? newVal[index].kpiCategories : null; }, function (newCat, oldCat) {
                if (newCat === oldCat || !newCat) return;

                var currentRow = $scope.kpiEvalScheme.kpiCatDtl[index];
                if (!currentRow) { unwatch(); return; }

                var selectedCode = (typeof newCat === 'object' && newCat !== null) ? newCat.id : newCat;
                currentRow.kpiCatCode = selectedCode;

                var duplicateFound = false;
                for (var i = 0; i < $scope.kpiEvalScheme.kpiCatDtl.length; i++) {
                    if (i === index) continue;
                    if ($scope.kpiEvalScheme.kpiCatDtl[i].kpiCatCode === selectedCode) {
                        duplicateFound = true; break;
                    }
                }

                if (duplicateFound) {
                    logger.logError("Duplicate category detected! Row will be removed.");
                    $timeout(function () {
                        if ($scope.kpiEvalScheme.kpiCatDtl[index]) {
                            $scope.kpiEvalScheme.kpiCatDtl.splice(index, 1);
                            delete watchersCreated[rowKey];
                            unwatch();
                        }
                    }, 300);
                }
            });
        });
    }, true);

    // ================= VALIDATION =================
    $scope.checkundefined = function (value) {
        return (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '');
    };
    $scope.changecolor = function (id) { $('#' + id).css('border-color', 'red'); };
    $scope.clearcolor = function (id) { $('#' + id).css('border-color', '#e8dddd'); };

    $scope.checkValidation = function () {
        var alertmsg = '<ul><h4>Please fill the required fields</h4>';
        var msg = '';

        if ($scope.checkundefined($scope.kpiEvalScheme.entity)) msg += '<li>Entity is required.</li>';
        if ($scope.checkundefined($scope.kpiEvalScheme.efreq)) msg += '<li>Evaluation Frequency is required.</li>';
        if ($scope.checkundefined($scope.kpiEvalScheme.schemeName)) msg += '<li>Scheme Name is required.</li>';
        if ($scope.checkundefined($scope.kpiEvalScheme.validFrom)) msg += '<li>Valid From Date is required.</li>';
        if ($scope.checkundefined($scope.kpiEvalScheme.validTill)) msg += '<li>Valid Till Date is required.</li>';

        angular.forEach($scope.kpiEvalScheme.kpiCatDtl, function (row, index) {
            if ($scope.checkundefined(row.kpiCategories)) msg += '<li>Row ' + (index + 1) + ' KPI Categories required.</li>';
            if ($scope.checkundefined(row.percentage)) msg += '<li>Row ' + (index + 1) + ' Percentage required.</li>';
            else if (row.percentage < 0 || row.percentage > 100) msg += '<li>Row ' + (index + 1) + ' Percentage must be 0-100.</li>';
        });

        alertmsg = alertmsg + msg + '</ul>';
        return $scope.checkundefined(msg) ? '' : alertmsg;
    };

    // ================= SAVE =================
    $scope.save = function () {
        var msg = $scope.checkValidation();
        if (!$scope.checkundefined(msg)) { logger.logError(msg); return; }

        $http.post(basePath + 'save', $scope.kpiEvalScheme).success(function (data) {
            if (data.isSuccess) {
                logger.logSuccess("Saved Successfully!");
                $state.go('app.master.kpiEvaluationScheme.list');
            } else {
                logger.logError(data.message || "Error occurred while saving.");
            }
        });
    };

    // ================= UPDATE =================
    $scope.update = function () {
        var msg = $scope.checkValidation();
        if (!$scope.checkundefined(msg)) { logger.logError(msg); return; }

        $http.post(basePath + 'update', $scope.kpiEvalScheme).success(function (result) {
            if (result.isSuccess) {
                logger.logSuccess("Updated Successfully!");
                $state.go('app.master.kpiEvaluationScheme.list');
            } else {
                logger.logError(result.message);
            }
        });
    };

    $scope.cancel = () => $state.go('app.master.kpiEvaluationScheme.list');
    $scope.reset = () => $state.reload();
});	