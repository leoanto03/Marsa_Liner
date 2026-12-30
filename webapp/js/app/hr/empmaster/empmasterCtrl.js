'use strict';
app.controller('empmasterCtrl', function($scope, $rootScope, $http, $location,ngDialog, logger, utilsService,$state,sharedProperties,$window) {

    $scope.showExcel = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.empexcel = [];
    $scope.hideUploadIcon = true;
    
    $scope.emptyObject={};
    $scope.add = function() {
        $state.go('app.master.employee.empmaster-Add');    
    };
    
    
 // Redirecting Page For Edit Functionality
    $scope.editRow = function(empId) {
        $location.url('/empmaster/edit?empId='+empId);
    };
    
    $scope.getList = function() {
        var url = 'app/empmaster/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            
          console.log("test list for excel");                     
          console.log(data);
            if (data.success == true && !utilsService.isUndefinedOrNull(data.lEmpmasterBean)) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lEmpmasterBean);
                $scope.empexcel  =  data.lEmpmasterBeanExcel;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    
    // remove to the real data holder
    $scope.deleteRow = function(empId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/empmaster/delete';
            $http({
                method : 'post',
                url : myURL,
                data : empId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Employee!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    $scope.view=function(empId){
        $location.url('/empmaster/view?empId='+empId);
    }
   //excel 
    $scope.excel=function(){
        console.log("rowCollection");
        console.log($scope.excelBean);
              var objWholeData = {
                 'lEmpmasterBeanExcel'  :  $scope.empexcel              
                                };  
                              $http.post("app/empmaster/generateExcel",objWholeData).success(function(response) {
                             $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/UserMaster.xlsx" download="UserMaster.xlsx"></a>');
                                      $("#tbExcelExport").bind('click', function() {
                                      });
                                      $('#tbExcelExport').simulateClick('click');
                      
                               }).error(function(result) {
                                   logger.logError("Error Please Try Again");
                               });
                                             $.fn.simulateClick = function() {   return this.each(function() {
                                           if ('createEvent' in document) {
                                               var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
                                               evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
                                                this.dispatchEvent(evt);
                                            } else {
                                               this.click(); // IE
                                           }
                                       });
                                   }

                              
              
          }
    
});
