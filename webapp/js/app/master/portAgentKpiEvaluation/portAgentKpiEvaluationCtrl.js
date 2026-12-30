'use strict';

// ================= LIST CONTROLLER =================
app.controller('portAgentKpiEvaluationListCtrl', function($scope, $http, logger, $state, ngDialog) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    var basePath = 'app/portAgentKpiEvaluation/';

    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(datas) {
            $scope.rowCollection = datas;
        });
    };
    $scope.getList();

    $scope.add = () => $state.go('app.master.portAgentKpiEvaluation.add');
    $scope.editRow = (id) => $state.go('app.master.portAgentKpiEvaluation.edit', { portcode: id });

    $scope.view = function(portcode) {
        ngDialog.open({
            template: 'views/master/portAgentKpiEvaluation/portAgentKpiEvaluationView',
            controller: 'poPopupCtrl',
            className: 'ngdialog-theme-plain',
            scope: $scope,
            data: { portcode: portcode }
        });
    };

    $scope.deleteRow = function(id) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?portcode=' + id).success(function(res) {
                if (res) { logger.logSuccess("Deleted Successfully"); $scope.getList(); }
            });
        });
    };
});

// ================= ADD / EDIT CONTROLLER =================
app.controller('portAgentKpiEvaluationAddCtrl', function($scope, $stateParams, $http, logger, $state, validationService, toaster) {
    
    $scope.portagent = { schemeCode: '', agentCode: '', evalFreq: '', frequency: '', kpiRows: [], finalScore: 0 };
    $scope.isEdit = false;
    
    // 1. Path Fix: 'api' -> 'app'
    var basePath = 'app/portAgentKpiEvaluation/';

    $scope.scoreList = [{id:'1', text:'1'},{id:'2', text:'2'},{id:'3', text:'3'},{id:'4', text:'4'},{id:'5', text:'5'}];

    // FETCH DROPDOWNS
    $http.get(basePath + 'agentlist').success(data => $scope.agentList = data);
    $http.get(basePath + 'schemelist').success(data => $scope.SchemeList = data);

    // FETCH FOR EDIT
    if ($stateParams.portcode) {
        $scope.isEdit = true;
        $http.post(basePath + 'edit?portcode=' + $stateParams.portcode).success(function(data) {
            $scope.portagent = data;
            $scope.buildFrequencyList(data.evalFreq);
            $scope.calculateFinalScore(); // Calculate on edit load
        });
    }

    // Watch Scheme to fetch KPI details
    $scope.$watch('portagent.schemeCode', function(newVal) {
        if (!$scope.isEdit && newVal) {
            $http.get(basePath + "getKpiDetailsByScheme?schemeCode=" + newVal).success(function(res) {
                $scope.portagent.evalFreq = res.evalFreq;
                $scope.portagent.kpiRows = res.kpiRows;
                $scope.buildFrequencyList(res.evalFreq);
            });
        }
    });

    // 2. NEW LOGIC: Calculate Final Score
    $scope.calculateFinalScore = function() {
        var total = 0;
        if ($scope.portagent.kpiRows) {
            angular.forEach($scope.portagent.kpiRows, function(row) {
                if (row.weight && row.score) {
                    total += (parseFloat(row.weight) * parseFloat(row.score)) / 100;
                }
            });
        }
        $scope.portagent.finalScore = total.toFixed(2); // Set 2 decimals
    };

    $scope.save = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $scope.calculateFinalScore(); // Ensure score is calculated before save
            $http.post(basePath + 'save', $scope.portagent).success(function(res) {
                if(res.isSuccess !== false) { logger.logSuccess("Saved Successfully!"); $scope.cancel(); }
                else { logger.logError(res.message || "Failed to Save"); }
            });
        }else {
            toaster.pop('error', "Please fill required fields", logger.getErrorHtmlNew(form.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.update = function(form) {
        if (new validationService().checkFormValidity(form)) {
            $scope.calculateFinalScore(); // Ensure score is calculated
            $http.post(basePath + 'update', $scope.portagent).success(function(res) {
                if(res.isSuccess !== false) { logger.logSuccess("Updated Successfully!"); $scope.cancel(); }
                else { logger.logError(res.message || "Failed to Update"); }
            });
        }
    };

    $scope.cancel = () => $state.go('app.master.portAgentKpiEvaluation.list');

    $scope.buildFrequencyList = function(freq) {
        if(!freq) return;
        var f = freq.toLowerCase();
        if(f === 'monthly') $scope.frequencyList = [{id:'1', text:'JAN'},{id:'2', text:'FEB'},{id:'3', text:'MAR'},{id:'4', text:'APR'},{id:'5', text:'MAY'},{id:'6', text:'JUN'},{id:'7', text:'JUL'},{id:'8', text:'AUG'},{id:'9', text:'SEP'},{id:'10', text:'OCT'},{id:'11', text:'NOV'},{id:'12', text:'DEC'}];
        else if(f === 'quarterly') $scope.frequencyList = [{id:'1,2,3', text:'JAN-MAR'},{id:'4,5,6', text:'APR-JUN'},{id:'7,8,9', text:'JUL-SEP'},{id:'10,11,12', text:'OCT-DEC'}];
        else if(f === 'half yearly') $scope.frequencyList = [{id:'1,2,3,4,5,6', text:'JAN-JUN'},{id:'7,8,9,10,11,12', text:'JUL-DEC'}];
        else if(f === 'annual') $scope.frequencyList = [{id:'1-12', text:'JAN-DEC'}];
    };
});

// ================= VIEW POPUP CONTROLLER =================
app.controller('poPopupCtrl', function($scope, $http) {
    $scope.doc = {};
    var portcode = $scope.ngDialogData.portcode;
    $http.post('app/portAgentKpiEvaluation/view?portcode=' + portcode).success(data => {
        $scope.doc = data;
    });
    $scope.closePopup = () => $scope.closeThisDialog();
});