'use strict';
app.controller('exchangeRateCtrl', function($scope, $rootScope, $http, $location, ngDialog,logger, utilsService,$state,sharedProperties,$window) {
    
    $scope.showExcel = true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
    $scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;
    
    $scope.emptyObject={};
    
    $scope.add = function() {
        $state.go('app.finance.controlscreen.exchangerate.exchangeRateAdd');    
    };  
    
    $scope.showEmptyLabel = false;    
    
    // Redirecting Page For Edit Functionality
    $scope.editRow = function(exchangeRateCode) {
        $state.go('app.finance.controlscreen.exchangerate.exchangeRateEdit',{exchangeRateCode:exchangeRateCode});
        
    };
 
    $scope.getExchangeRateListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/exchangerate/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            
            if (data.success == true) {
                $scope.pushExchangeRateListUtil(data);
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

    $scope.pushExchangeRateListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lExchangeRateBean)) {
            
            if ($scope.dataLoopCount == 0) {
                $scope.showEmptyLabel = true;
            }
        } else { //forloop
            
            for(var i =0;i<data.lExchangeRateBean.length;i++){
                var dateSplitted = data.lExchangeRateBean[i].exchangeRateDate.split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted);
                console.log(dateSplitted +" : " +ms)
                data.lExchangeRateBean[i].exchangeDate=ms;
             }
            
            $scope.rowCollection = $scope.rowCollection.concat(data.lExchangeRateBean);
            sharedProperties.setObject($scope.emptyObject);

        }
    };

    $scope.getExchangeRateList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.offsetCount = 0;
        $scope.limitCount = 1000;
        $scope.rowCollection = [];
        $scope.getExchangeRateListUtil($scope.limitCount, $scope.offsetCount);
    };

    $scope.getExchangeRateList();
    
    
    /**
     * Delete Row
     */
    $scope.deleteRow = function(eRCode, index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/exchangerate/delete?exchangeRateCode';
            $http({
                method : 'post',
                url : myURL,
                data : eRCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Exchange Rate!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });
    };
    
    $scope.excel = function() {
		$http.post("app/exchangerate/generateExcel").success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/ExchangeRate_Master.xlsx" download="ExchangeRate_Master.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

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
