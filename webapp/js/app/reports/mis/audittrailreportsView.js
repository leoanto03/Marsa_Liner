'use strict';
app.controller('audittrailreportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $controller) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.rowCollectionlist = [];

	//** ********Add,Edit and Delete******** *//*
	$scope.add = function() {
		$scope.isAdd = true;
		$location.path("/reports/vesselchartAdd");

	};
            var formCode = $('#form_code_id').val();
            
	
		$scope.preliminary = {
		      lsfromdate: '',
		      lstodate: '',
		      formCode:''
		      
		};
	
        $scope.reset = function() {
		$scope.preliminary = {
			     lstodate: '',
		         lsfromdate: ''
		         };
		         
	            }
	

	

	

	
$scope.export = function(vesselchar) {
         console.log("data");
		console.log($scope.preliminary);
		if ( $scope.preliminary.lsfromdate != '' && $scope.preliminary.lsfromdate != null && $scope.preliminary.lsfromdate != undefined) {
			if ($scope.preliminary.lstodate != '' && $scope.preliminary.lstodate != null && $scope.preliminary.lstodate != undefined ) {
			
		$http.post("app/auditreportquote/generateExcel", $scope.preliminary).success(function(response) {

			if (response) {
				;
				$("#ExportAnalysisid").bind('click', function() {
				});
				$('#ExportAnalysisid').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
		} else {
				logger.logError("Please Select To  Date");
			}
			} else {
				logger.logError("Please Select From  Date");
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
	
	
	
	$scope.viewReport = function() {
        
       console.log("data");
		console.log($scope.preliminary);
       if ( $scope.preliminary.lsfromdate != '' && $scope.preliminary.lsfromdate != null && $scope.preliminary.lsfromdate != undefined) {
			if ($scope.preliminary.lstodate != '' && $scope.preliminary.lstodate != null && $scope.preliminary.lstodate != undefined ) {
               
                $http.post('app/auditreportquote/viewReport', $scope.preliminary).success(function(datas) {
                    console.log(datas.viewauditreportbean);
                    if(datas.success==true && datas.viewauditreportbean.length>0){
                        $scope.rowCollectionlist =[];
                        $scope.rowCollectionlist = datas.viewauditreportbean;
                    }else{
                        $scope.rowCollectionlist =[];
                        logger.logError("No Records Found!...");
                    }
                }).error(function(data) {
        
                });
        } else {
				logger.logError("Please Select To  Date");
			}
			} else {
				logger.logError("Please Select From  Date");
			}
             
    };
   

});

