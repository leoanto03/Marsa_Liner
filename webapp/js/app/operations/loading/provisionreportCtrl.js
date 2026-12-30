'use strict';
app.controller('provisionreprotCtrl', function($scope,$state, $rootScope, $http, $location,
        logger, $log, ngDialog, $modal, utilsService,$filter,sharedProperties, $controller,$timeout,flsPolPodObject) {
    
    
    
    $scope.robreport = {
         vesselId : '',
         voyage : '',
         customer : '',
         pol : '',
         sector : '',
         pod : '',
         filePath:'',
         fileName:''
           
    }
    $scope.formreset = function() {
        $scope.robreport = {
         vesselId : '',
         voyage : '',
         customer : '',
         pol : '',
         sector : '',
         pod : '',
         filePath:'',
         fileName:''
           
    }
    };
     
    
   $scope.vesselist = [];
   $scope.voyageList = [];
    $scope.getvessel = function(){
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
        });
    }
    $scope.getvessel();
    
  
     $scope.$watch('robreport.vesselId', function(newValue, oldValue) {
        
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList=data; 
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
     });
     
     $http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
        $scope.customerList = datas.customerList;
    }).error(function(datas) {
    });
    
   /* $scope.getDropdownvalue = function() {

        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;

        }).error(function(data) {

        });

    }
    $scope.getDropdownvalue();*/
    
     $scope.$watch('robreport.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/loadingSummary/voyagePort?voyageCode=' + newValue).success(function(datas) {
                $scope.port = datas.listPolList;
            }).error(function(data) {
            });
        } else {
            $scope.voyageList = [];
            $scope.quotation.voyage = '';
        }
    })
    
    $http.get('app/commonUtility/getSectorList').success(function(datas) {
            $scope.sectorList = datas;

        }).error(function(data) {

        });
	$scope.export = function(robreport) {

		console.log("data");
		console.log($scope.robreport);
		if (((robreport.pol != null && robreport.pol != '') || (robreport.pod != null && robreport.pod != ''))
			&& ((robreport.sector != null && robreport.sector != '')
			|| (robreport.customer != null && robreport.customer != '') || (robreport.voyage != null && robreport.voyage != '')) 
			|| (robreport.sector != null && robreport.sector != '')
			|| (robreport.customer != null && robreport.customer != '') || (robreport.voyage != null && robreport.voyage != '')) {

			$http.post("app/deadFreightProvision/excessExport", $scope.robreport).success(function(data) {

				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.robreport.filePath = "filePath/" + data.fileName;
					$scope.robreport.fileName = data.fileName;
					$timeout(function() { $('#excelExportDF').simulateClick('click') }, 100);
				} else {
					if (data.message != "") {
						logger.logError(data.message);
					} else {
						logger.logError("Error while Export!");
					}
				}

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});


		}
		else {
			logger.logError("Please select either sector or voyage or customer to Export");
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



	}
     
});