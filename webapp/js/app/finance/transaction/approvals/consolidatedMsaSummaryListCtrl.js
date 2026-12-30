app.controller('consolidatedmsasummarylistCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce, $filter, $timeout, validationService, toaster) {

    $scope.hideUploadIcon = true;
    $scope.hideAddIcon = true;
    $scope.hideEditIcon = true;
    $scope.supplierList = [];
    $scope.companyList = [];

    $scope.consolidatedMsaSummary = {
        supplierCode : '',
        companyCode : '',
        filePath : '',
        fileName : ''
    }

    $('#mnthYear').datetimepicker({
        format : "MMMM-YYYY",
        viewMode : "months",
		useCurrent: false
    })

    $('#mnthYearNew').datetimepicker({
        format : "MMMM-YYYY",
        viewMode : "months",
		useCurrent: false
    })

    $scope.dropDownList = function() {
        $http.post('app/consolidatedMsaSummary/getAgentList').success(function(result) {
            $scope.supplierList = result.agentList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
        $http.post('app/consolidatedMsaSummary/getCompanyList').success(function(result) {
            $scope.companyList = result.companyList;
            console.log(result)
        }).error(function(result) {
            console.log("data" + result);
        });
    };
    $scope.dropDownList();

    $scope.exportConsolidatedExcel = function() { // work
    	/*var supplierName = getSupplierTextById($scope.consolidatedMsaSummary.supplierCode);
    	var companyName = getCompanyTextById($scope.consolidatedMsaSummary.companyCode);
    	
    	var SupplierName = "";
		
		supplierName = supplierName.replace("/", "_");
    	
		$scope.consolidatedMsaSummary.filePath = "filePath/ConsolidatedSummaryExcel-"+SupplierName+"-"+companyName+".xls";
		$scope.consolidatedMsaSummary.fileName = "ConsolidatedSummaryExcel-"+SupplierName+"-"+companyName+".xls";*/
		
		var supplierName = getSupplierTextById($scope.consolidatedMsaSummary.supplierCode);
		var companyName = getCompanyTextById($scope.consolidatedMsaSummary.companyCode);

		// Ensure both variables are non-null strings
		supplierName = supplierName ? supplierName.replace("/", "_") : "";
		companyName = companyName || "";

		// Construct file name and path using cleaned supplier name
		var finalSupplierName = supplierName; // consistent naming

		var fileName = "ConsolidatedSummaryExcel-" + finalSupplierName + "-" + companyName + ".xls";
		$scope.consolidatedMsaSummary.filePath = "filePath/" + fileName;
		$scope.consolidatedMsaSummary.fileName = fileName;
		
		
        if (new validationService().checkFormValidity($scope.consolidatedMsaSummaryForm)) {
            $scope.consolidatedMsaSummary.mnthYear = $('#mnthYear').find(':text').val();
            $scope.consolidatedMsaSummary.mnthYearNew = $('#mnthYearNew').find(':text').val();
            if ($scope.consolidatedMsaSummary.mnthYear != null && $scope.consolidatedMsaSummary.mnthYear != '' && $scope.consolidatedMsaSummary.mnthYear != undefined) {
                if ($scope.consolidatedMsaSummary.mnthYearNew != null && $scope.consolidatedMsaSummary.mnthYearNew != '' && $scope.consolidatedMsaSummary.mnthYearNew != undefined) {
                    $http.get('app/consolidatedMsaSummary/exportConsolidatedExcel?agent=' + $scope.consolidatedMsaSummary.supplierCode + '&monthYear=' + $scope.consolidatedMsaSummary.mnthYear + '&monthYearNew=' + $scope.consolidatedMsaSummary.mnthYearNew + '&companyCode=' + $scope.consolidatedMsaSummary.companyCode).success(function(data) {
                        if (data.success) {
                            debugger;
                            $("#ConsolidatedSummaryExport").bind('click', function() {
                            });
                            $('#ConsolidatedSummaryExport').simulateClick('click');
                            logger.logSuccess("Exported successfully!");
                        } else {
                            logger.logError("Failed to export");
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                } else {
                    logger.logError("Please Fill the To Month & Year");
                }
            } else {
                logger.logError("Please Fill the From Month & Year");
            }
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.consolidatedMsaSummaryForm.$validationSummary), 5000, 'trustedHtml');
        }

    };
    
	function getSupplierTextById(supplierId) {
		var supplier = $scope.supplierList.find(function(item) {
			return item.id === supplierId;
		});
		return supplier ? supplier.text : '';
	}
	
	function getCompanyTextById(companyid) {
		var company = $scope.companyList.find(function(item) {
			return item.id === companyid;
		});
		return company ? company.text : '';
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
        $scope.consolidatedMsaSummary.supplierCode ='';
        $scope.consolidatedMsaSummary.companyCode = '';
        $scope.consolidatedMsaSummary.mnthYears = '';
        $scope.consolidatedMsaSummary.mnthYearsNew = '';
    }

});