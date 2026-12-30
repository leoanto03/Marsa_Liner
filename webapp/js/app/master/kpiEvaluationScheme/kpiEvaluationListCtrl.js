'use strict';

app.controller('kpiEvalListCtrl', function($scope, $http, logger, $state, ngDialog, $rootScope, $controller) {

    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    var basePath = 'app/kpiEvalScheme/';

    // GET LIST
    $scope.getList = function() {
        $http.get(basePath + 'list').success(function(datas) {
            $scope.rowCollection = datas;
        }).error(function() {
            logger.logError("Error in fetching list");
        });
    };
    $scope.getList();

    // NAVIGATION
    $scope.add = () => $state.go('app.master.kpiEvaluationScheme.add');
    $scope.editRow = (code) => $state.go('app.master.kpiEvaluationScheme.edit', { esCode: code });

    // DELETE
    $scope.deleteRow = function(code) {
        ngDialog.openConfirm().then(function() {
            $http.get(basePath + 'delete?esCode=' + code).success(function(res) {
                if (res.isSuccess || res == true) { 
                    logger.logSuccess("Deleted Successfully"); 
                    $scope.getList(); 
                } else { 
                    logger.logError("Delete Failed! Related data exists."); 
                }
            });
        });
    };

    // VIEW POPUP
    $scope.view = function(esCode) {
        $rootScope.selectedEsCode = esCode;
        ngDialog.open({
            template: 'views/master/kpiEvaluationScheme/kpiEvalSchemeView',
            controller: 'poPopupCtrl', // Refers to the popup controller below
            className: 'ngdialog-theme-plain',
            scope: $scope,
            width: '80%'
        });
    };
});

// POPUP VIEW CONTROLLER
app.controller('poPopupCtrl', function($scope, $http, $rootScope) {
    $scope.doc = {};
    if ($rootScope.selectedEsCode) {
        $http.post('app/kpiEvalScheme/view?esCode=' + $rootScope.selectedEsCode).success(function(res) {
            $scope.doc = res;
        });
    }
    $scope.closePopup = () => $scope.closeThisDialog();
});
