'use strict';
app.controller('invoiceDelayReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    
    $scope.invoicedelayRep = {
        fromDate : '',
        toDate : ''
    };
    
    $scope.getDropdownvalue = function() {
	
	//Get Vessel dropDown
        $http.post('app/commonUtility/getVesselList').success(function(data) {
            $scope.vesselList = data;
        });
        
         //Get Customer dropDown 
        $http.get('app/Quotation/getCustomerMaster').success(function(datas) {
                $scope.mloList = datas.lQuotationBean;
        });       
    };
    
    $scope.$watch('oneOffRep.vesselId', function(newValue, oldValue) {
        $scope.oneOffRep.voyageNo = '';
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.oneOffRep.vesselId);
        }
     
    });
    
  //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselId) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselId).success(function(data) {
            $scope.voyageList = data;
        });
    }; 
    
     $scope.$watch('oneOffRep.voyageNo', function(newValue, oldValue) {
        $scope.oneOffRep.pol = '';
        $scope.oneOffRep.pod = '';
        $scope.pollist = [];
        $scope.podlist = [];
        if(newValue != ''){
            $scope.onChangeVoyage($scope.oneOffRep.voyageNo);
        }
     
    }); 
    
     //Get POL and POD dropDown
    $scope.onChangeVoyage = function(voyageNo) {
        $http.get('app/loadingSummary/voyagePort?voyageCode=' + voyageNo).success(function(result) {
            $scope.pollist = result.listPolList;
            $scope.podlist = result.listPodList;
        });
    }; 
    
    $scope.getDropdownvalue();    
    
    $scope.resetAll = function(){
           $scope.invoicedelayRep.fromDate = '';
           $scope.invoicedelayRep.toDate = '';
    }
    
	$scope.excelexport = function(invoicedelayRep) {
		if ($scope.invoicedelayRep.fromDate != null && $scope.invoicedelayRep.fromDate != '' && $scope.invoicedelayRep.fromDate != undefined
			&& $scope.invoicedelayRep.toDate != null && $scope.invoicedelayRep.toDate != '' && $scope.invoicedelayRep.toDate != undefined) {
			$http.post("app/invoiceDelayReport/generateExcel", $scope.invoicedelayRep).success(function(response) {
				if (response) {
					$("#invoiceDealyRpt").bind('click', function() {
					});
					$('#invoiceDealyRpt').simulateClick('click');
					logger.logSuccess("Exported successfully!");
				} else {
					logger.logError("Failed to export");
				}
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select the field!");
		}

		$.fn.simulateClick = function() {
			return this.each(function() {
				if ('createEvent' in document) {
					var doc = this.ownerDocument, evt = doc.createEvent('MouseEvents');
					evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0, 0, 0, 0, false, false, false, false, 0, null);
					this.dispatchEvent(evt);
				} else {
					this.click();
				}
			});
		}
	};
    
});