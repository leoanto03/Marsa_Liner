/**
 * 
 */
'use strict';
app.controller('DfMloListCtrl', function($scope, $rootScope, $http, sharedProperties, $stateParams, $location, logger, $log, ngDialog, $state, $modal, utilsService) {


    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideUploadIcon = true;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.salesmarketing.deadfreight.dfmloAdd');
    };

    $scope.getList = function() {
        var url = 'app/dfMlo/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = $scope.rowCollection.concat(data.lDfMloBean);
                $scope.empexcel = data.lDfMloBean;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();
    /** ********Add,Edit and Delete******** */



    // remove to the real data holder
    $scope.deleteRow = function(dfId, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/dfMlo/delete';
            $http({
                url: myURL,
                data: dfId,
                method: 'post',
                dataType: 'json',
                headers: {
                    'Accept': 'application/json',
                    'Content-Type': 'application/json'
                }
            }).success(function(data) {
                if (data == false) {
                    logger.logError("Delete UnSuccessfull");
                } else {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess(" Deleted Successfully");
                    //$scope.getList();
                }
            }).error(function(data) {
                logger.logError("Error in Delete!");
            });
        }), function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        }

    };

    // Redirecting Page  

    $scope.EditRow = function(dfId) {
        sharedProperties.setObject(dfId);
        $state.go('app.salesmarketing.pricing.dfmloedit');
        //        $location.path('/dfmlo/edit?dfId='+dfId);
    };

    $scope.excel = function() {
        console.log("rowCollection");
        console.log($scope.excelBean);
        var objWholeData = {
            'lDfMloBean': $scope.empexcel
        };
        $http.post('app/dfMlo/generateExcell', objWholeData).success(function(result) {
            $('#exportXl').append('<a id="tbPdfExport" stype="display:none" href="filePath/DfmloStartPort.xlsx" download="DfmloStartPort.xlsx"></a>');
            $("#tbPdfExport").bind('click', function() {
            });
            $('#tbPdfExport').simulateClick('click');

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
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



    }


});
