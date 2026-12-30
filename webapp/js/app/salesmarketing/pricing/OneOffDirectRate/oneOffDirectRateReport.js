'use strict';
app.controller('OneOffDirectRateReportCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService,$state) {
    
    $scope.oneOffRep = {
        vesselId : '',
        vesselName : '',
        voyageNo : '',
        pol : '',
        pod : '',
        mlo : '',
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
        $('#vesselId').find('.fa-remove').click();
        $('#voyageNo').find('.fa-remove').click();
         $('#mloshortname_id').find('.fa-remove').click();
          $('#pol_id').find('.fa-remove').click();
           $('#pod_id').find('.fa-remove').click();
           $scope.oneOffRep.vesselId = '';
           $scope.oneOffRep.voyageNo = '';
           $scope.oneOffRep.mlo = '';
           $scope.oneOffRep.pol = '';	
           $scope.oneOffRep.pod = '';
           $scope.oneOffRep.fromDate = '';
           $scope.oneOffRep.toDate = '';
    }
    
	$scope.excelexport = function(oneOff) {

		if ($scope.oneOffRep.vesselId != null && $scope.oneOffRep.vesselId != '' && $scope.oneOffRep.vesselId != undefined
			|| $scope.oneOffRep.voyageNo != null && $scope.oneOffRep.voyageNo != '' && $scope.oneOffRep.voyageNo != undefined
			|| $scope.oneOffRep.mlo != null && $scope.oneOffRep.mlo != '' && $scope.oneOffRep.mlo != undefined
			|| $scope.oneOffRep.pol != null && $scope.oneOffRep.pol != '' && $scope.oneOffRep.pol != undefined
			|| $scope.oneOffRep.pod != null && $scope.oneOffRep.pod != '' && $scope.oneOffRep.pod != undefined
			|| $scope.oneOffRep.fromDate != null && $scope.oneOffRep.fromDate != '' && $scope.oneOffRep.fromDate != undefined
			|| $scope.oneOffRep.toDate != null && $scope.oneOffRep.toDate != '' && $scope.oneOffRep.toDate != undefined) {

		$('.LoadingIndicator').show();
		
			$http.post("app/oneOffRateReport/generateExcel", $scope.oneOffRep).success(function(response) {

				if (response) {
					$("#oneoffinvexcrpt").bind('click', function() {
					});
					$('#oneoffinvexcrpt').simulateClick('click');
					logger.logSuccess("Exported successfully!");
					$('.LoadingIndicator').hide();
				} else {
					logger.logError("Failed to export");
				}

			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		} else {
			logger.logError("Please select any one field!");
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