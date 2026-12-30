'use strict';

app.controller('emailbankListCtrl', function($scope, $rootScope, $http, ngDialog, $location, logger, utilsService, $state, sharedProperties, $window) {
    $scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;

    $scope.containerTypeList = [];

    $scope.pageCounters = [ 14, 16, 17, 18, 150, 500, 1000 ];
    $scope.itemsByPage = 150;

    $scope.emptyObject = {};

    $scope.add = function() {
        $state.go('app.salesmarketing.pricing.emailbankAdd');
    };

   
    $scope.editRow = function(emailBankID) {
        $location.url('/emailbank/bankcode/edit?serviceCode='+emailBankID);
    };

    $scope.viewRow = function(emailBankID) {
        $location.url('/emailbank/bankcode/view?serviceCode='+emailBankID);
    };

    $scope.getList = function() {
        var url = 'app/tsPortCost/emailbanklist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true ) {
                $scope.rowCollection = data.lRateControlBean;
                $scope.emailBankExcel = data.objEmailBankExcel;
                
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();


    //Delete
    
    $scope.deleteRow = function(rCode) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/tsPortCost/delete1?allocId=' + rCode;
            $http({
                method : 'post',
                url : myURL,
                data : rCode,
            }).success(function(data) {
                if (data == true) {
                    
                    logger.logSuccess("Deleted successfully");
                    $scope.getList();
                 
                } else {
                    logger.logError("Error in deleting Rate Control!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

    $scope.excel=function(){
       	var objWholeData = {
        	'objEmailBankExcel'  :$scope.emailBankExcel,
          	};  
        $http.post("app/tsPortCost/generateExcelEmailBank",objWholeData).success(function(response) {
        	$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/EmailBank.xlsx" download="EmailBank.xlsx"></a>');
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

