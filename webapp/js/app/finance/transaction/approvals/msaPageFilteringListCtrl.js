app.controller('msapagefilteringlistctrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster, $state,) {

    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.supplierList = [];
    $scope.companyList = [];
    $scope.yearList = [];

    $scope.msaPageFiltering = {
        supplierCode : '',
        companyCode : '',
        year : ''
    }

    $scope.dropDownList = function() {
        $http.post('app/msaPageFiltering/getCompanyList').success(function(result) {
            $scope.companyList = result.companyList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
    };
    $scope.dropDownList();
    
    $scope.$watch('msaPageFiltering.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/msaPageFiltering/getAgentList?companyCode='+newValue).success(function(datas) {
                $scope.supplierList = datas;
            }).error(function(data) {

            });
        }else{
            $scope.supplierList = []; 
        }
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();

    for (var i = yyyy; i >= 2010; i--) {
        var year = {};
        year.id = i;
        year.text = '' + i;
        $scope.yearList.push(year);
    }

    $scope.submit = function(msaPageFiltering) {
        if (new validationService().checkFormValidity($scope.msaPageFilteringForm)) {
            var urlNew = $state.href('app.finance.transaction.disbursementaccounting.mdaAgentMonth', {
                agentCode : $scope.msaPageFiltering.supplierCode,
                year : $scope.msaPageFiltering.year,
                companyCode : $scope.msaPageFiltering.companyCode
            });
            window.open(urlNew, '_blank'); 
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.msaPageFilteringForm.$validationSummary), 5000, 'trustedHtml');
        }
    }

    $scope.formreset = function() {
        $scope.msaPageFiltering.supplierCode = '';
        $scope.msaPageFiltering.companyCode = '';
        $scope.msaPageFiltering.year = '';
    }

});