
app.controller('averaggenratereportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {
  
    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.searchList = []; 
    $scope.bean = { fromdate:'', todate : '', filePath: '',fileName:'' }
    
    $('#tdr_fromdate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tdr_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
        
        $scope.viewReport = function(){
            $scope.bean.fromdate = $('#fromdate').val();
            $scope.bean.todate = $('#todate').val();
            if($scope.bean.fromdate != null && $scope.bean.fromdate != '' && $scope.bean.todate !=null && $scope.bean.todate != ''){
                $http.post('app/reports1/viewSubmitReport', $scope.bean).success(function(datas) {
                        if (datas.listBean != null && datas.listBean.length > 0) {
                            $scope.searchList = datas.listBean; 
                        }
                       }).error(function(datas) {
                   });
            }else{
                if($scope.bean.todate =='' && $scope.bean.fromdate == ''){
                    logger.logError("Please select FromDate date and ToDate date ");
                }else if($scope.bean.todate !='' || $scope.bean.fromdate == ''){
                    logger.logError("Please select FromDate date ");
            }else if($scope.bean.todate =='' && $scope.bean.fromdate != ''){
                    logger.logError("Please select ToDate date ");
            }
        }
        }
        
     
        $scope.exportreport1 = function(bean) {
            $scope.bean.fromdate = $('#fromdate').val();
            $scope.bean.todate = $('#todate').val();
            if($scope.bean.fromdate != null && $scope.bean.fromdate != '' && $scope.bean.todate !=null && $scope.bean.todate != ''){
            $http.post('app/reports1/generateExcelReport', $scope.bean).success(function(data) {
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
                if($scope.bean.todate =='' && $scope.bean.fromdate == ''){
                    logger.logError("Please select FromDate date and ToDate date ");
                }else if($scope.bean.todate !='' || $scope.bean.fromdate == ''){
                    logger.logError("Please select FromDate date ");
            }else if($scope.bean.todate =='' && $scope.bean.fromdate != ''){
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
    
            
 });
