
app.controller('invoicesummaryreportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.searchList = []; 
    $scope.bean = { fromDate:'', toDate : '', filePath: '',fileName:'' }
    
    $('#tdr_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tdr_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
        
        /*$scope.viewReport = function(){
            $scope.bean.fromDate = $('#fromDate').val();
            $scope.bean.toDate = $('#toDate').val();
            if($scope.bean.fromDate != null && $scope.bean.fromDate != '' && $scope.bean.toDate !=null && $scope.bean.toDate != ''){
                $http.post('app/sireport/viewSubmitReport', $scope.bean).success(function(datas) {
                        if (datas.listBean != null && datas.listBean.length > 0) {
                            $scope.searchList = datas.listBean; 
                        }
                       }).error(function(datas) {
                   });
            }else{
                if($scope.bean.toDate =='' || $scope.bean.fromDate == '')
                    logger.logError("Please select valid date range");
                else if($scope.bean.toDate =='' && $scope.bean.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }*/
        
     
        $scope.exportreport = function(bean) {
            $scope.bean.fromDate = $('#fromDate').val();
            $scope.bean.toDate = $('#toDate').val();
            if($scope.bean.fromDate != null && $scope.bean.fromDate != '' && $scope.bean.toDate !=null && $scope.bean.toDate != ''){
            $http.post('app/reports/generateExcelReport', $scope.bean).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.bean.filePath="filePath/"+data.fileName;
                    $scope.bean.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportStorageInvoice').simulateClick('click')},100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            } else {
                if($scope.bean.toDate =='' && $scope.bean.fromDate == ''){
                    logger.logError("Please select FromDate date and ToDate date ");
                }else if($scope.bean.toDate !='' || $scope.bean.fromDate == ''){
                    logger.logError("Please select FromDate date ");
            }else if($scope.bean.toDate =='' && $scope.bean.fromDate != ''){
                    logger.logError("Please select ToDate date ");
            }
            }
        }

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
        $scope.bean.fromDate = $('#fromDate').val();
        $scope.bean.toDate = $('#toDate').val();
        $scope.bean.fromDate ='';
        $scope.bean.toDate = '';
    }
    
            
 });
