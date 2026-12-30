'use strict';
app.controller('salesRptWithAvgCtrl', function($scope, $timeout, $rootScope, $http, logger, ngDialog, $modal, $location,$filter,finalLoadingSummaryService) {

	$scope.salesRpt = {
		lsector: [],
		sector: '',
		lvoyage: [],
		voyage: '',
		filePath: '',
		fileName:'',
		slot:'',
		subslot: '',
		fromDate: '',
		toDate: '',
		//            vessel : '',
		//            pol : '',
		//            pod : '',
		//            customer : '',
		//            serviceHub : 'Consolidated',
		//            mktgflag : 'Consolidated',
		//            fromDate : '',
		//            toDate : '',
		//            options : '',
		//            polList : [],
		//            podList : []
	}

	$scope.formreset = function() {
		$scope.salesRpt = {
			lsector: [],
			sector: '',
			lvoyage: [],
			voyage: '',
			filePath: '',
			fileName: '',
			slot: '',
			subslot: '',
			fromDate: '',
			toDate: '',
		}
		$scope.getSectorList();		
		$scope.cleardata('sector');
		$scope.cleardata('voyage');
	};
	
	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}
	
	  $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#fromdateDate").on("dp.change", function(e) {
        $scope.salesRpt.fromDate = $("#fromdate").val();
    });

    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $("#todateDate").on("dp.change", function(e) {
        $scope.salesRpt.toDate = $("#todate").val();
    });

	$scope.sectorList = [];
	$scope.voyageList = [];
	
	  finalLoadingSummaryService.dropDownList().then(function(result) {
//        $scope.defaultvoyageList=result.data.voyageList;
//        $scope.voyageList = result.data.voyageList;
        $scope.slotList = result.data.slotList;
        $scope.subslotList = result.data.subslotList;
        
//        $http.get('booking/summary/stack').success(function(datas) {
//            $scope.stackList = datas.stackList;     
//        });

        
    });
    
     $scope.$watch('salesRpt.slot', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
			$scope.salesRpt.subslot = newValue;
        } else {
            $scope.salesRpt.subslot = '';
        }
    });

	$scope.getSectorList = function() {
		var url = 'app/salesrptavg/getService';
		$http.get(url).success(function(data) {
			$scope.sectorList = data;

			$timeout(function() {
				$("#sector").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						if ($scope.sectorList.length > 0) {
							$scope.salesRpt.sector = '';
							angular.forEach($scope.salesRpt.lsector, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.salesRpt.sector = ct;
							});
										
							$scope.getvoyage();
							
						} else {
							$scope.salesRpt.sector = '';
						}
					}
				});
				$("#sector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		
		
		var url = 'app/salesrptavg/getVoyage';
		$http.get(url).success(function(data) {
			$scope.voyageList = data;

			$timeout(function() {
				$("#voyage").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						if ($scope.voyageList.length > 0) {
							$scope.salesRpt.voyage = '';
							angular.forEach($scope.salesRpt.lvoyage, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.salesRpt.voyage = ct;
							});
						} else {
							$scope.voyageList = [];
							$scope.salesRpt.voyage = '';
						}
					}
				});
				$("#voyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.getSectorList();
	
	
	$scope.getvoyage = function (){
	
           var url = 'app/salesrptavg/getVoyageService?service='+ $scope.salesRpt.sector;
		$http.get(url).success(function(data) {
			$scope.voyageList = data;

			$timeout(function() {
				$("#voyage").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						debugger;
						var ct = "";
						if ($scope.voyageList.length > 0) {
							$scope.salesRpt.voyage = '';
							angular.forEach($scope.salesRpt.lvoyage, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.salesRpt.voyage = ct;
							});
						} else {
							$scope.voyageList = [];
							$scope.salesRpt.voyage = '';
						}
					}
				});
				$("#voyage").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');

			}, 1, false);

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
    };
	
	
	$scope.newExportExcel = function(salesRpt){
		
		if(($scope.salesRpt.sector != undefined && $scope.salesRpt.sector != '') && ($scope.salesRpt.voyage != undefined && $scope.salesRpt.voyage != '') &&
		($scope.salesRpt.slot != undefined && $scope.salesRpt.slot != '')) {
			
			$http.post('app/salesrptavg/excessExport?service='+ $scope.salesRpt.sector + '&voyage=' + $scope.salesRpt.voyage + '&slot=' + $scope.salesRpt.slot + '&subslot=' + $scope.salesRpt.subslot + '&fromDate=' + $scope.salesRpt.fromDate + '&toDate=' + $scope.salesRpt.toDate).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.salesRpt.filePath = "filePath/" + data.fileName;
					$scope.salesRpt.fileName = data.fileName;
					$timeout(function() { $('#excelExport').simulateClick('click') }, 100);
				}else{
					if(data.message != ""){
						logger.logError(data.message);
					}else{
						logger.logError("Error while Export!");
					}
				}

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
			
			
		} else {
			logger.logError("Please provide the sector, voyage and the slot!!")
		}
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
	

});

app.factory('finalLoadingSummaryService',function($http){
    
    return {
        dropDownList :function(){
            return $http.get('app/loadingSummary/dropDownList').then(function(result){
                return result;
            });
        }
    }
    
    
});