'use strict';

app.controller('SalesReportListCtrl',function($scope, $timeout, $state, $http, ngDialog, logger,$location, $controller, $injector, sharedProperties,toaster, $rootScope, $stateParams, $filter, validationService) {


    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.userDetails = {}; 
    $scope.userDetails.agent='';
    
    $scope.filterData = {
    	    vessel: '',
    	    voyage: '',
    	    pol: '',
    	    search: ''
    	};

    	$scope.vesselList = [];
    	$scope.voyageList = [];
    	$scope.polList = [];
    	
    	$scope.trackerFilter = {
    		    service: '',
    		    vessel: '',
    		    voyage: '',
    		    search: '',
    		    completeness: ''
    		};

    		$scope.serviceList = [];
    		$scope.trackerVesselList = [];
    		$scope.trackerVoyageList = [];
    		
    		
    
    $scope.checkUserRole = function() {
        $http.post('app/dashboard/getUserObj').success(function(comdatas) {
            $scope.userDetails = comdatas;
            $scope.getlist();
        }).error(function(datas) {
            logger.logError("Error fetching user details");
            
        });
    };
    $scope.checkUserRole();
    
    $scope.switchTab = function(tab) {
        $scope.activeTab = tab;
        
        $scope.rowCollection = [];
        $scope.displayedCollection = [];

        $timeout(function() {
            $scope.getlist();
        }, 50); 
    };
    
    $scope.activeTab = 'tracker'; 
  $scope.scheduleVoyage = {
     
      vesselName:'',
      serviceId:'',
      voyageId:'',
      createdBy:'',
      createdDate:'',
      modifieddate:''
      
  };
    

  $scope.add = function() {

	    if ($scope.userDetails.agent || $scope.activeTab === 'forecast') {

	        $state.go('app.reports.agentForecastTracker');

	    } else {

	        // Employee on the Performance Tracker tab. This branch was empty (the only
	        // navigation line was commented out), so the + button did nothing at all.
	        // dailysalesRptAdd loads salesRptCtrl with no state params, which leaves
	        // isEdit/isView false and the Service/Vessel/Voyage selectors blank.
	        $state.go('app.reports.dailysalesRptAdd');
	    }
	};
 
	
	
	$scope.getlist = function() {
	    $scope.rowCollection = [];

	    let url = '';

	    if ($scope.userDetails.agent) {
	        url = 'btl/Reports/getAgentForecastList';
	    } else {
	        if ($scope.activeTab === 'tracker') {
	            url = 'btl/Reports/trackerlist';
	        } else if ($scope.activeTab === 'forecast') {
	            url = 'btl/Reports/getAgentForecastList';
	        }
	    }

	    $http.get(url).success(function(response) {

	        let data;

	        if ($scope.userDetails.agent || $scope.activeTab === 'forecast') {
	            data = response.forecastDtlList;
	        } else {
	            data = response.lBtlReports;
	        }

	        if (data && data.length > 0) {
	        	
	        	// $scope.originalCollection = angular.copy(data);
	            $scope.rowCollection = angular.copy(data);
	            $scope.displayedCollection = [].concat($scope.rowCollection);
	            
//	            $scope.allVesselList = [...new Set(
//	            	    $scope.rowCollection.map(x => x.vessel)
//	            	)];
//
//	            	$scope.allVoyageList = [...new Set(
//	            	    $scope.rowCollection.map(x => x.vslVoy)
//	            	)];
//
//	            	$scope.allPolList = [...new Set(
//	            	    $scope.rowCollection.map(x => x.pol)
//	            	)];
//
//	            	$scope.vesselList = angular.copy($scope.allVesselList);
//	            	$scope.voyageList = angular.copy($scope.allVoyageList);
//	            	$scope.polList = angular.copy($scope.allPolList);
	            
	            if ($scope.activeTab === 'forecast' || $scope.userDetails.agent) {

	                $scope.originalCollection = angular.copy(data);

	                $scope.allVesselList = [...new Set(
	                    data.map(x => x.vessel)
	                )];

	                $scope.allVoyageList = [...new Set(
	                    data.map(x => x.vslVoy)
	                )];

	                $scope.allPolList = [...new Set(
	                    data.map(x => x.pol)
	                )];

	                $scope.vesselList =
	                    angular.copy($scope.allVesselList);

	                $scope.voyageList =
	                    angular.copy($scope.allVoyageList);

	                $scope.polList =
	                    angular.copy($scope.allPolList);
	            }

	            /* =========================
	               TRACKER TAB
	            ========================= */

	            if ($scope.activeTab === 'tracker' && !$scope.userDetails.agent) {

	                $scope.originalTrackerCollection =
	                    angular.copy(data);

	                $scope.serviceList = [...new Set(
	                    data.map(x => x.serviceId)
	                )];

	                $scope.allTrackerVesselList = [...new Set(
	                    data.map(x => x.vesselName)
	                )];

	                $scope.allTrackerVoyageList = [...new Set(
	                    data.map(x => x.voyageId)
	                )];

	                $scope.trackerVesselList =
	                    angular.copy($scope.allTrackerVesselList);

	                $scope.trackerVoyageList =
	                    angular.copy($scope.allTrackerVoyageList);
	            }
	            

	        } else {
	            $scope.rowCollection = [];
	            $scope.displayedCollection = [];
	            logger.logError("Data not found.");
	        }

	    });
	};
 
   
   //edit
   $scope.editVoyage = function (vesselName,serviceId,voyageId){
       
       $state.go('app.reports.dailysalesRptEdit',{vesselName:vesselName,serviceId:serviceId,voyage:voyageId,flag:'E'});
   }
   
   $scope.editForecast = function(country, pol,createdBy,vslVoy) {
	   let cleanPol = pol;

	   if (pol && pol.includes('-')) {
	        cleanPol = pol.split('-')[1];
	    }

	    if (cleanPol) {
	        cleanPol = cleanPol.replace(/\s+/g, ' ').trim();
	    }
	   
	    $state.go('app.reports.agentForecastTrackerEdit', { 
	        countryCode: country, 
	        pol: cleanPol,
	        flag:'E',
	        createdBy:createdBy,
	        voyageNo:vslVoy
	    });
	};

	  $scope.viewForecast = function(country, pol,createdBy,vslVoy) {
		   let cleanPol = pol;

		   if (pol && pol.includes('-')) {
		        cleanPol = pol.split('-')[1];
		    }

		    if (cleanPol) {
		        cleanPol = cleanPol.replace(/\s+/g, ' ').trim();
		    }
		   
		    $state.go('app.reports.agentForecastTrackerEdit', { 
		        countryCode: country, 
		        pol: cleanPol,
		        flag:'V',
		        createdBy:createdBy,
		        voyageNo:vslVoy
		        
		    });
		};
  
     $scope.updateCalen = function (postPlanId)
     {
    	 $location.url('/salescall/edit?salescallAutoId='+postPlanId);
	  
     }

     
     //view
     $scope.viewVoyage = function (vesselName,serviceId,voyage){
            
            $state.go('app.reports.dailysalesRptView',{vesselName:vesselName,serviceId:serviceId,voyage:voyage,flag:'V'});
        }
 
     
//EventLog
     $scope.vieweventlog = function(vesselName,serviceId){
    	 $rootScope.btlObj = {
    		        vesselName: vesselName,
    		        serviceId: serviceId
    		    };
     	$scope.callQCDialog($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope);
     	};
   
     	$scope.callQCDialog = function($scope,$http, ngDialog, logger,$injector, sharedProperties,$stateParams, toaster,$rootScope){
   	   ngDialog.open({
      		scope: $scope,
      		template: 'views/reports/sales/btlViewEventLog',
      		controller: $controller('eventLogPopCtrl', {
      		$scope: $scope,
      		$http:$http,
      		ngDialog:ngDialog,
      		logger:logger,
      		$injector:$injector,
      		sharedProperties:sharedProperties,
      		toaster:toaster,
      		$rootScope:$rootScope
      		}),
      		className: 'ngdialog-theme-plain',
      		showClose: false,
      		closeByDocument: false,
      		closeByEscape: false,
      		preCloseCallback : $scope.getList
      		});
      };
     
     $scope.cancel = function() {
 	
    	  ngDialog.close(); 

   }
     
     
     //Excel export
     
     $scope.fileUpload = function () {

    	    ngDialog.open({
    	        template: 'fileModal',
    	        scope: $scope
    	    });

    	    $scope.hideUploadIcon = true;
    	};
    	
    	   $rootScope.uploadFile = function(element) {

    	        console.log("excel file");
    	        $scope.excelfile = element.files[0];
    	        console.log($scope.excelfile);
    	    }

    	    $rootScope.closeFileDialog = function() {
    			ngDialog.close();
    			$scope.hideUploadIcon = false;
    	    };
    	
    	    $rootScope.uploadPTR = function() {

    	        console.log("upload PTR file");

    	        if($scope.excelfile != undefined && $scope.excelfile.size > 0){

    	            $('.LoadingIndicator').show();
    	            ngDialog.close();

    	            var excelfile = $scope.excelfile;
    	            var fileExtension = excelfile.name;
    	            var fName = fileExtension.split(".");

    	            if (fName[fName.length - 1] == "XLS" || 
    	                fName[fName.length - 1] == "xls" ||  
    	                fName[fName.length - 1] == "XLSX" ||  
    	                fName[fName.length - 1] == "xlsx") {

    	                var frmData = new FormData();
    	                frmData.append("file", excelfile);
    	              //  frmData.append("actionFlag", actionFlag);

    	                $.ajax({
    	                    type : "POST",
    	                    url : "btl/Reports/uploadExcel",   // PTR API
    	                    data : frmData,
    	                    contentType : false,
    	                    processData : false,
    	                    success : function(result) {
    	                        console.log(result);
    	                        if (result.success) {
    	                            $scope.errorData = result.message;
    	                            logger.logSuccess("File Uploaded Successfully");
    	                            ngDialog.open({
    	                                template : 'uploadAlertModal',
    	                                scope : $scope,
    	                                showClose: false
    	                            });
    	                        } 
    	                        else {
    	                            toaster.pop(
    	                                'error',
    	                                "Please check errors",
    	                                result.message,
    	                                50000,
    	                                'trustedHtml'
    	                            );
    	                            $scope.uploadFailAlertModalMsg = result.message;
    	                            ngDialog.open({
    	                                template : 'uploadFailAlertModal',
    	                                scope : $scope,
    	                                showClose: false
    	                            });
    	                        }
    	                        $('.LoadingIndicator').hide();
    	                        $scope.hideUploadIcon = false;
    	                    }
    	                });
    	            } 
    	            else {
    	                logger.logError('Please upload file in .xls or .xlsx format');
    	                $scope.hideUploadIcon = false;
    	            }
    	        } 
    	        else {

    	            logger.logError('Please choose a file !');
    	        }
    	    };
    	
    	$scope.closeErrorDialog = function() {
    	        ngDialog.close();
    	    } 
	
    	// Forecast Filter
    	
    	$scope.applyForecastFilter = function () {

    	    // Guarded for the same reason as the tracker tab: originalCollection is only
    	    // assigned in the getlist() success handler, and the search box can fire this
    	    // while the list is still loading.
    	    $scope.displayedCollection = ($scope.originalCollection || []).filter(function(item) {

    	        let vesselMatch =
    	            !$scope.filterData.vessel ||
    	            item.vessel === $scope.filterData.vessel;

    	        let voyageMatch =
    	            !$scope.filterData.voyage ||
    	            item.vslVoy === $scope.filterData.voyage;

    	        let polMatch =
    	            !$scope.filterData.pol ||
    	            item.pol === $scope.filterData.pol;

    	        // Free-text across the identifying columns, mirroring the tracker tab.
    	        let searchMatch =
    	            !$scope.filterData.search ||
    	            ((item.countryName || '') + ' ' +
    	             (item.pol         || '') + ' ' +
    	             (item.vesselName  || '') + ' ' +
    	             (item.vslVoy      || '') + ' ' +
    	             (item.createdBy   || ''))
    	                .toUpperCase()
    	                .indexOf($scope.filterData.search.toUpperCase()) > -1;

    	        return vesselMatch && voyageMatch && polMatch && searchMatch;
    	    });
    	    
    	    $scope.rowCollection =
    	        angular.copy($scope.displayedCollection);
    	};
    	
    	$scope.onVesselChange = function () {

    	    $scope.filterData.voyage = '';
    	    $scope.filterData.pol = '';

    	    let filteredData = $scope.originalCollection;

    	    if ($scope.filterData.vessel) {

    	        filteredData = filteredData.filter(function(item) {
    	            return item.vessel === $scope.filterData.vessel;
    	        });
    	    }

    	    $scope.voyageList = [...new Set(
    	        filteredData.map(x => x.vslVoy)
    	    )];

    	    $scope.polList = [...new Set(
    	        filteredData.map(x => x.pol)
    	    )];
    	};


    	$scope.onVoyageChange = function () {

    	    $scope.filterData.pol = '';

    	    let filteredData = $scope.originalCollection;

    	    if ($scope.filterData.vessel) {
    	        filteredData = filteredData.filter(function(item) {
    	            return item.vessel === $scope.filterData.vessel;
    	        });
    	    }

    	    if ($scope.filterData.voyage) {
    	        filteredData = filteredData.filter(function(item) {
    	            return item.vslVoy === $scope.filterData.voyage;
    	        });
    	    }

    	    $scope.polList = [...new Set(
    	        filteredData.map(x => x.pol)
    	    )];
    	};

    	$scope.resetForecastFilter = function () {

    	    $scope.filterData = {
    	        vessel: '',
    	        voyage: '',
    	        pol: '',
    	        search: ''
    	    };

    	    $scope.getlist();
    	};
    	
    	// Performance Trance Tracker Filter
    	
    	$scope.onTrackerServiceChange = function () {

    	    $scope.trackerFilter.vessel = '';
    	    $scope.trackerFilter.voyage = '';

    	    let filteredData =
    	        angular.copy($scope.originalTrackerCollection);

    	    if ($scope.trackerFilter.service) {

    	        filteredData = filteredData.filter(function(item) {

    	            return item.serviceId ===
    	                   $scope.trackerFilter.service;
    	        });
    	    }

    	    $scope.trackerVesselList = [...new Set(
    	        filteredData.map(x => x.vesselName)
    	    )];

    	    $scope.trackerVoyageList = [...new Set(
    	        filteredData.map(x => x.voyageId)
    	    )];
    	};
    	
    	$scope.onTrackerVesselChange = function () {

    	    $scope.trackerFilter.voyage = '';

    	    let filteredData =
    	        angular.copy($scope.originalTrackerCollection);

    	    if ($scope.trackerFilter.service) {

    	        filteredData = filteredData.filter(function(item) {

    	            return item.serviceId ===
    	                   $scope.trackerFilter.service;
    	        });
    	    }

    	    if ($scope.trackerFilter.vessel) {

    	        filteredData = filteredData.filter(function(item) {

    	            return item.vesselName ===
    	                   $scope.trackerFilter.vessel;
    	        });
    	    }

    	    $scope.trackerVoyageList = [...new Set(
    	        filteredData.map(x => x.voyageId)
    	    )];
    	};
    	
    	$scope.applyTrackerFilter = function () {

    	    // Guarded because originalTrackerCollection is only assigned in the getlist()
    	    // success handler. The search box and completeness chips can fire this while
    	    // the list is still loading, which the Apply button never realistically did.
    	    $scope.displayedCollection =
    	        ($scope.originalTrackerCollection || []).filter(function(item) {

    	        let serviceMatch =
    	            !$scope.trackerFilter.service ||
    	            item.serviceId ===
    	            $scope.trackerFilter.service;

    	        let vesselMatch =
    	            !$scope.trackerFilter.vessel ||
    	            item.vesselName ===
    	            $scope.trackerFilter.vessel;

    	        let voyageMatch =
    	            !$scope.trackerFilter.voyage ||
    	            item.voyageId ===
    	            $scope.trackerFilter.voyage;

    	        // Free-text across the identifying columns, so one box replaces
    	        // three dropdowns when the user already knows the voyage.
    	        let searchMatch =
    	            !$scope.trackerFilter.search ||
    	            ((item.vesselName || '') + ' ' +
    	             (item.vesselId   || '') + ' ' +
    	             (item.voyageId   || '') + ' ' +
    	             (item.serviceId  || ''))
    	                .toUpperCase()
    	                .indexOf($scope.trackerFilter.search.toUpperCase()) > -1;

    	        // "Needs BSA" / "Needs BTL" = at least one load port on the voyage
    	        // still has nothing entered.
    	        let completenessMatch =
    	            !$scope.trackerFilter.completeness ||
    	            ($scope.trackerFilter.completeness === 'bsa'
    	                ? (item.bsaPolCount || 0) < (item.polCount || 0)
    	                : (item.btlPolCount || 0) < (item.polCount || 0));

    	        return serviceMatch &&
    	               vesselMatch &&
    	               voyageMatch &&
    	               searchMatch &&
    	               completenessMatch;
    	    });

    	    $scope.rowCollection =
    	        angular.copy($scope.displayedCollection);
    	};
    	
    	$scope.resetTrackerFilter = function () {

    	    $scope.trackerFilter = {
    	        service: '',
    	        vessel: '',
    	        voyage: '',
    	        search: '',
    	        completeness: ''
    	    };

    	    $scope.getlist();
    	};

    	// Clicking the active chip clears it, so the chips act as a toggle.
    	$scope.setCompletenessFilter = function (value) {

    	    $scope.trackerFilter.completeness =
    	        ($scope.trackerFilter.completeness === value) ? '' : value;

    	    $scope.applyTrackerFilter();
    	};

    	$scope.trackerIncompleteCount = function (which) {

    	    return ($scope.originalTrackerCollection || []).filter(function (item) {

    	        let done = (which === 'bsa') ? (item.bsaPolCount || 0) : (item.btlPolCount || 0);

    	        return done < (item.polCount || 0);
    	    }).length;
    	};
    	
    	
   });



app.controller('eventLogPopCtrl', function($scope, $state, $http, $location, sharedProperties,toaster,
		$injector,logger,ngDialog,$rootScope,$controller,$stateParams) {
	$scope.eventList = [];
    var obj = $rootScope.btlObj;

    $http.post('btl/Reports/searchBTLDetails', obj).success(function(response) {
        
        if (response.lBtlLogReports == null || response.lBtlLogReports.length == 0) {
            logger.logError("No Log Records Found");
            $scope.eventList = [];
        } else {
            $scope.eventList = response.lBtlLogReports;
        }

    }).error(function(data) {
        logger.logError("Error fetching event logs.");
    });

    $scope.cancel = function() {
        ngDialog.close();
    };
			   
});


