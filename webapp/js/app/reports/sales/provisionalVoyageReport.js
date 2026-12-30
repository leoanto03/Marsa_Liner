'use strict';
app.controller('provisionalVoyageReportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, $timeout, utilsService, $controller, $stateParams, $state, $window, sharedProperties) {

	$scope.polList = [];
	$scope.podList = [];
	$scope.fpodList = [];
	$scope.vesselList = [];

	$scope.bookingSummary = {
		polwithSeq: '',
		podwithSeq: '',
		vesselName: '',
		vesselId: '',
		voyageNo: '',
		polMultiSelectList: [],
		podMultiSelectList: [],
		fpodMultiSelectList: []
	};

	$scope.reset = function() {
		$scope.bookingSummary = {
			polwithSeq: '',
			podwithSeq: '',
			vesselName: '',
			vesselId: '',
			voyageNo: '',
			polMultiSelectList: [],
			podMultiSelectList: [],
			fpodMultiSelectList: []
		};
		$scope.rowCollection = [];
		$scope.cleardata('pol');
		$scope.cleardata('fpod');
		$scope.cleardata('pod');

	}

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.getDropdownvalue = function() {

		$http.get('booking/summary/slot').success(function(datas) {
			$scope.slotList = datas.slotList;
			$scope.subSlotList = datas.subSlotList;
		});

		$http.get('booking/summary/stack').success(function(datas) {
			$scope.stackList = datas.stackList;
		});

		$http.get('booking/summary/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
			$scope.vesselList = data.vesselList;
			$scope.messageHeaderList = data.polPodSummaryHeaderList;
		});
		$scope.$watch('bookingSummary.vesselId', function(newValue, oldValue) {
			$scope.bookingSummary.voyageNo = '';
			$scope.bookingSummary.sectorId = '';
			$scope.voyageList = [];
			if (newValue != '') {
				$scope.onChangeVessel($scope.bookingSummary.vesselId);

			}
		});
	};

	$scope.getDropdownvalue();
	$scope.onChangeVessel = function(vesselId) {
		$http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {

			$scope.voyageList = data;
			$scope.robList = [];
			$scope.isRobView = false;

		});
	};

	//Get Pol dropDown 
	$scope.FetchPort = function(voyageNo) {
		$http.post('booking/summary/pol', voyageNo).success(function(data) {
			$scope.hansonpol = [];
			angular.forEach(data.polList, function(value, key) {
				$scope.hansonpol.push(value.id);
			});
			$scope.polList = angular.copy($scope.hansonpol);
			console.log("$scope.polList");
			console.log($scope.polList)

			$timeout(function() {
				$('#pol').multiselect('deselectAll', false);
				$('#pol').multiselect('updateButtonText');
				$("#pol").multiselect('rebuild');
			}, 2, false);

		});

		$http.post('booking/summary/pod', voyageNo).success(function(data) {
			$scope.hansonpod = [];
			angular.forEach(data.podList, function(value, key) {
				$scope.hansonpod.push(value.id);
			});
			$scope.podList = angular.copy($scope.hansonpod);
			$timeout(function() {
				$('#pod').multiselect('deselectAll', false);
				$('#pod').multiselect('updateButtonText');
				$("#pod").multiselect('rebuild');
			}, 2, false);

		});
		$http.get('app/TransQuotSel/getPort').success(function(datas) {
			$scope.fpodList = datas;
			$scope.cleardata('fpod');
		}).error(function(data) {
		});

	};
	
	 $scope.$watch('bookingSummary.voyageNo', function(newValue, oldValue) {
        $scope.bookingSummary.sectorId = '';
        $scope.sectorList = [];
        $scope.portList = [];
        if (newValue != '') {
            $scope.onChangeVoyage($scope.bookingSummary.voyageNo);
            $scope.FetchPort($scope.bookingSummary.voyageNo);
            $scope.getRobList();
        }
    });
    
    $scope.onChangeVoyage = function(voyageNo) {
        $http.post('booking/summary/service', voyageNo).success(function(data) {
            $scope.sectorList = data;
            $scope.bookingSummary.sectorId = data[0].sectorId;
            $scope.FetchPort(voyageNo);

        }).error(function(data) {
        });
    };

	$("#pol").multiselect({
		maxHeight: 200,
		includeSelectAllOption: true,
		disableIfEmpty: true,
	});

	$("#pod").multiselect({
		maxHeight: 200,
		includeSelectAllOption: true,
		disableIfEmpty: true,
	});

	$("#fpod").multiselect({
		maxHeight: 200,
		includeSelectAllOption: true,
		disableIfEmpty: true,
	});

	//excel export 
	$scope.excel = function(bookingSummary, summaryReportList) {
		
		if(bookingSummary.vesselId !=null && bookingSummary.vesselId !=''&&  bookingSummary.vesselId !=undefined 
		&& bookingSummary.voyageNo !=null && bookingSummary.voyageNo !=''&&  bookingSummary.voyageNo !=undefined){
			
			$http.post("booking/summary/provisionalAmountgenerateExcel", bookingSummary).success(function(response) {
			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/ProvisionalAmountSummary.xlsx" download="ProvisionalAmountSummary.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');
			if ($scope.messageHeaderList.length > 0) {
				$scope.messageHeaderList[$scope.messageHeaderList.length - 2].visible = false;
			}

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
			
		}else{
			logger.logError("Please Select Vessel and Voyage...!");
		}
		
		}

});