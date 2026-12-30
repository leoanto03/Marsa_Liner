
app.controller('sailingVsTdrApprCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, 
        $modal, $location, $sce, $filter, $timeout) {
  
    $scope.searchList = []; 
    $scope.sailingBean = { fromDate:'', toDate : '', filePath: '',fileName:'' }
    
    $('#tdr_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    
    $('#tdr_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
        
        $scope.viewReport = function(){
            $scope.sailingBean.fromDate = $('#fromDate').val();
            $scope.sailingBean.toDate = $('#toDate').val();
            if($scope.sailingBean.fromDate != null && $scope.sailingBean.fromDate != '' && $scope.sailingBean.toDate !=null && $scope.sailingBean.toDate != ''){
                $http.post('app/sailingvstdrapproval/viewSubmitReport', $scope.sailingBean).success(function(datas) {
						if (datas.listBean != null && datas.listBean.length > 0) {
							$scope.searchList = datas.listBean; 
						}
                       }).error(function(datas) {
                   });
            }else{
                if($scope.sailingBean.toDate =='' || $scope.sailingBean.fromDate == '')
                    logger.logError("Please select valid date range");
                else if($scope.sailingBean.toDate =='' && $scope.sailingBean.fromDate == '')
                    logger.logError("Please select valid date range");
            }
        }
        
     
        $scope.exportSailTDR = function(bean) {
            $scope.sailingBean.fromDate = $('#fromDate').val();
            $scope.sailingBean.toDate = $('#toDate').val();
            if($scope.sailingBean.fromDate != null && $scope.sailingBean.fromDate != '' && $scope.sailingBean.toDate !=null && $scope.sailingBean.toDate != ''){
            $http.post('app/sailingvstdrapproval/generateExcelReport', $scope.sailingBean).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Report Exported successfully!");
                    $scope.sailingBean.filePath="filePath/"+data.fileName;
                    $scope.sailingBean.fileName=data.fileName;
                    $timeout(function(){ $('#excelExportSailTDR').simulateClick('click')},100);
                }
           }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            } else {
                if ($scope.sailingBean.toDate =='' || $scope.sailingBean.fromDate == '') {
                    logger.logError("Please select valid date range");
                } else if ($scope.sailingBean.toDate =='' && $scope.sailingBean.fromDate == '') {
                    logger.logError("Please select valid date range");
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
