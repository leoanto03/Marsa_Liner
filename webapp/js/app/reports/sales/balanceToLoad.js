'use strict';
app.controller('balanceToLoadCtrl', function($scope, $timeout, $rootScope, $http, logger, ngDialog, $modal, $location, $filter,$state) {
	$scope.vesselUtil = {
		vesselId: '',
		voyageId: '',
		vesselli: [],
		voyageli: [],
		port:'',
		slotId:'',
		sectorli: [],
		sectorId:''

	};
	$scope.lVoyageList = [];
	$scope.lslotList = [];

	$scope.getVesselList = function() {

		var url = 'app/commonUtility/getSector';
		$http.get(url).success(function(datas) {

			$scope.lsectorList = datas.lCommonUtilityBean;
			
			
				if ($scope.vesselUtil.sectorli.length === 0){ 
					$scope.vesselUtil.sectorli = [$scope.lsectorList[0]];
				}
			
			$timeout(function() {
			$("#sec_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lsectorList.length > 0) {
							$scope.vesselUtil.sectorId = '';
							angular.forEach($scope.vesselUtil.sectorli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.vesselUtil.sectorId = ct;
							});
							$scope.servicePerfChartData();
						} else {
							$scope.lsectorList = [];
							$scope.lsectorList = 'Select';
						}
					}
				});
				$("#sec_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
				
				if ($scope.vesselUtil.sectorId == ''){ 
					$scope.vesselUtil.sectorId = "'" +$scope.vesselUtil.sectorli[0].id+ "'";
					$scope.servicePerfChartData();
				}
				
				}, 1, false);
		}).error(function(datas) {
			logger.logError("Error");
		});
	};
	$scope.getVesselList();
	
	$scope.getList = function() {
		if(($scope.vesselUtil.vesselId != undefined && $scope.vesselUtil.vesselId != '') && ($scope.vesselUtil.voyageId != undefined && $scope.vesselUtil.voyageId != '')){
        $http.post('app/balancetoload/viewReport?vesselId=' + $scope.vesselUtil.vesselId + '&voyageId=' + $scope.vesselUtil.voyageId + '&port=' + $scope.vesselUtil.port + '&slot=' + $scope.vesselUtil.slotId).success(function(data) {
            if (data.success == true) {
	        $scope.rowCollection = data.beanList;
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }else{
			logger.logError("Please select both the vessel and the Voyage!");
		}
    };

	$scope.formreset = function(){
		$state.reload();
	}

	$scope.lVoyageListNew = [];
	$scope.lVesselListNew = [];

//	$scope.$watch('vesselUtil.sectorId', function(newValue, oldValue) {
//		if (newValue != '' && newValue != null) {
//			$scope.servicePerfChartData();
//		}
//	});
	
	$scope.$watch('vesselUtil.vesselId', function(newValue, oldValue) {
	$http.get('app/commonUtility/getVesselBasedSlot?vessel=' + newValue).success(function(result) {
            $scope.lslotList = result;
        }).error(function(datas){
            logger.logError("Error");
        });
	});
        
	
	$http.get('app/utilization/slotList').success(function(result) {
            $scope.lslotList = result.slotList;
        }).error(function(datas){
            logger.logError("Error");
        });
	
	$scope.polList = [];
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.polList = datas;
    });

	$scope.servicePerfChartData = function() {
		var url = 'app/balancetoload/getServiceVoyageList?serviceId=' + $scope.vesselUtil.sectorId;
		$http.get(url).success(function(datas) {
			console.log(datas);
			//  $('.LoadingIndicator').show();

			$scope.lVesselListNew = datas.vesselList;
			//            if($scope.lVesselList.length > 0){
			//                $scope.vesselUtil.vesselId = $scope.lVesselList[0].id;
			//              }

			$timeout(function() {

				$("#ves_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lVesselListNew.length > 0) {
							$scope.vesselUtil.vesselId = '';
							angular.forEach($scope.vesselUtil.vesselli, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.vesselUtil.vesselId = ct;
							});
							$scope.vesselPerfChartData();
						} else {
							$scope.lVesselListNew = [];
							$scope.lVesselListNew = 'Select';
						}
					}
				});
				$("#ves_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 10, false);


			//     $('.LoadingIndicator').hide();


		}).error(function(datas) {
			logger.logError("Error");
		});

	}

	$scope.vesselPerfChartData = function() {
		var url = 'app/balancetoload/getVoyageList?vesselId=' + $scope.vesselUtil.vesselId + '&sector=' + $scope.vesselUtil.sectorId;
		$http.get(url).success(function(datas) {
			console.log(datas);
			$('.LoadingIndicator').show();

			$scope.lVoyageList = datas.chartBean.chartLabel;
			$scope.lVoyageListNew = [];
			angular.forEach($scope.lVoyageList, function(item, key) {
				var templist = {
					id: item,
					text: item
				}
				$scope.lVoyageListNew.push(templist);

			});

			$timeout(function() {
				$("#voy_id").multiselect('destroy').multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.lVoyageListNew.length > 0) {
							$scope.vesselUtil.voyageId = '';
							angular.forEach($scope.vesselUtil.voyageli, function(item, key) {
								if (ct == "") {
									ct = item.id;
								} else {
									ct += "," + item.id;
								}
								$scope.vesselUtil.voyageId = ct;
							});
						}

						else {
							$scope.lVoyageListNew = [];
							$scope.lVoyageListNew = 'Select';
						}
					}
				});
				$("#voy_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 15, false);


			$('.LoadingIndicator').hide();


		}).error(function(datas) {
			logger.logError("Error");
		});

	};

	$scope.newExportExcel = function() {

		var d = new Date();
		var n = d.getMinutes();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();
		$scope.rsbean = {
			fileName: ''
		}
		
		if(($scope.vesselUtil.vesselId != undefined && $scope.vesselUtil.vesselId != '') && ($scope.vesselUtil.voyageId != undefined && $scope.vesselUtil.voyageId != '')){

		$scope.filename = "BTL_Report_" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

		$http.post('app/balancetoload/exportExcel?vesselId=' + $scope.vesselUtil.vesselId + '&voyageId=' + $scope.vesselUtil.voyageId + '&port=' + $scope.vesselUtil.port + '&filename=' + $scope.filename + '&slot=' + $scope.vesselUtil.slotId).success(function(data) {
			if (data.success) {
				$('#BTLExport').children("a").remove();
				$('#BTLExport').append('<a id="BTLexcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>');
				$("#BTLexcelExport").bind('click', function() {
				});
				$('#BTLexcelExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Failed to export");
			}
		});
		}else{
			logger.logError("Please select the vessel and Voyage for exporting the report");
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
	};

});