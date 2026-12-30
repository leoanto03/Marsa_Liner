app.controller('completedVoyageListCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster, $state,) {
   
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.companyList = [];
    $scope.searchList = [];
    $scope.searchListNew = [];
    $scope.completedVoyageListDetails = false;
    $scope.completedVoyageListDetailsNew = false;
    
    $scope.completedVoyageList = {
        fromDate : '',
        toDate : '',
        companyCode : ''
    }
    
    $scope.dropDownList = function() {
        $http.post('app/completedVoyageList/getCompanyList').success(function(result) {
            $scope.companyList = result.companyList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
    };
    
    $scope.dropDownList();
    
    $('#completedVoyageList_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#completedVoyageList_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $scope.viewCompletedVoyageListReport = function(){
        $scope.completedVoyageList.fromDate = $('#fromDate').val();
        $scope.completedVoyageList.toDate = $('#toDate').val();
        if($scope.completedVoyageList.toDate !='' && $scope.completedVoyageList.fromDate != ''){
            if($scope.completedVoyageList.companyCode !='' && $scope.completedVoyageList.companyCode != undefined && $scope.completedVoyageList.companyCode != null){
                $http.post('app/completedVoyageList/viewReport', $scope.completedVoyageList).success(function(datas) {
                    if (datas.listBean != null && datas.listBean.length > 0) {
                        $scope.searchList = datas.listBean;
                        $scope.completedVoyageListDetails = true;
                        $scope.showEmptyLabel = false;
                    }else{
                        $scope.searchList = [];
                        $scope.completedVoyageListDetails = true;
                        $scope.showEmptyLabel = true; 
                    }
                    if (datas.listBeanNew != null && datas.listBeanNew.length > 0) {
                        $scope.searchListNew = datas.listBeanNew;
                        $scope.completedVoyageListDetailsNew = true;
                        $scope.showEmptyLabelNew = false;
                    }else{
                        $scope.searchListNew = [];
                        $scope.completedVoyageListDetailsNew = true;
                        $scope.showEmptyLabelNew = true; 
                    }
                   }).error(function(datas) {
                       logger.logError("Error Please Try Again");
               }); 
            }else{
                logger.logError("Please Select Company");
            }
        }else{
            logger.logError("Please select valid date range");
        }
    }
    
    $scope.exportCompletedVoyageListExcel = function() {
        $scope.completedVoyageList.fromDate = $('#fromDate').val();
        $scope.completedVoyageList.toDate = $('#toDate').val();
        if($scope.completedVoyageList.toDate !='' && $scope.completedVoyageList.fromDate != ''){
            if($scope.completedVoyageList.companyCode !='' && $scope.completedVoyageList.companyCode != undefined && $scope.completedVoyageList.companyCode != null){
                $http.get('app/completedVoyageList/exportCompletedVoyageListExcel?fromDt=' + $scope.completedVoyageList.fromDate + '&toDt=' + $scope.completedVoyageList.toDate + '&companyCode=' + $scope.completedVoyageList.companyCode).success(function(data) {
                    if (data) {
                        debugger;
                        $("#CompletedVoyageListExcelExport").bind('click', function() {
                        });
                        $('#CompletedVoyageListExcelExport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    } else {
                        logger.logSuccess("Failed to export");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }else{
                logger.logError("Please Select Company");
            }
        }else{
           logger.logError("Please select valid date range");
        }
    };
    
    $.fn.simulateClick = function() {
        return this.each(function() {
            if ('createEvent' in document) {
                var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                this.dispatchEvent(evt);
            } else {
                this.click(); // IE
            }
        });
    }
    
    $scope.formreset = function() {
        $scope.completedVoyageList.fromDate = '';
        $scope.completedVoyageList.toDate = '';
        $scope.completedVoyageList.companyCode = '';
        $scope.completedVoyageListDetails = false;
        $scope.completedVoyageListDetailsNew = false;
    }
    
});