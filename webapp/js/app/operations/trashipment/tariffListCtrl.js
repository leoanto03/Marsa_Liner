'use strict';

app.controller('tariffListCtrl', function($scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;


    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.operations.transhipment.tariffAdd');
        /*$http.get('app/tariffs/add').success(function(data) {
            console.log(data);
            sharedProperties.setObject(data);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });*/
    };

    $scope.editRow = function(costId) {
        $location.url('/tariff/edit?costId='+ costId);
       // $state.go('app.operations.transhipment.tariffEdit');
    };

    $scope.view = function(costId) {
        $location.path('/tariffs/view/' + costId);
        //$state.go('app.operations.transhipment.tariffView');
    };
    
    // excel export
    $scope.excel=function(){
        $http.post("app/tariffs/generateExcel?formCode=" +$('#form_code_id').val()).success(function(response) {
         debugger;
        $("#exportXl").bind('click', function() {
        });
        $('#exportXl').simulateClick('click');
        
        logger.logSuccess("Exported successfully!");
    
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
    
    


    /*$scope.getRateControlListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/tariffs/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.pushRateControlListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };

    $scope.pushRateControlListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lRateControlBean)) {
            console.log("1");
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else {
            console.log("2");
            $scope.rowCollection = $scope.rowCollection.concat(data.lRateControlBean);
            sharedProperties.setObject($scope.emptyObject);
            console.log($scope.rowCollection);

        }
    };*/

    $scope.getlist = function() {
        var url = 'app/tariffs/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lTariffsBean);
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getlist();

    /**
     * Delete Row
     */
    $scope.deleteRow = function(costId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/tariffs/delete';
            $http({
                method : 'post',
                url : myURL,
                data : costId,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Rate Control!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

});

