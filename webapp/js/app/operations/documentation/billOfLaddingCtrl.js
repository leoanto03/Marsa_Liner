'use strict';
app.controller('billofladdingCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {

	// Session Storage to retrive the search values provided in the Field
	if ($window.performance && $window.performance.navigation.type === 1) {
		sessionStorage.removeItem('blSearchFilter');
		sessionStorage.removeItem('blRowCollection');
	}


	$scope.emptyobject = {};

	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.emptyObject = {};
	$scope.pageCounters = [14, 16, 17, 18, 150, 500, 1000];
	$scope.itemsByPage = 150;
	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;

	$scope.BillOfLaddingBean = {
		vesselId: '',
		voyageNo: '',
		blNo: '',
		customerCode: ''
	}
	/*
   $scope.viewRow = function(billData) {
		sharedProperties.setObject(billData);
		$state.go('app.operations.documentation.billofladding.view');

	}
*/

	$scope.getDropdownvalue = function() {

		$http.get('booking/summary/vessel?formCode=' + $('#form_code_id').val()).success(function(data) {
			$scope.vesselList = data.vesselList;
			console.log("vessel list")
			console.log($scope.vesselList)

		});

		$http.get('app/billofladding/blno?formCode=' + $('#form_code_id').val()).success(function(data) {
			console.log("45444454")
			console.log(data)
			//$scope.blnoList = data.blnoList;   

		});
	};
	$scope.$watch('BillOfLaddingBean.vesselId', function(newValue, oldValue) {
		$scope.BillOfLaddingBean.voyageNo = '';
		$scope.voyageList = [];
		if (newValue != '') {
			$scope.onChangeVessel($scope.BillOfLaddingBean.vesselId);

		}
	});
	$scope.getDropdownvalue();

	$scope.onChangeVessel = function(vesselId) {
		$http.get('app/commonUtility/voyageList?vesselCode=' + vesselId).success(function(data) {

			$scope.voyageList = data;
			console.log("vessel list")
			console.log($scope.vesselList)

		});
	};


	$scope.customerList = [];

	$scope.loadCustomerList = function() {
		$http.get('app/commonUtility/getCustomerList')
			.then(function(response) {
				if (angular.isArray(response.data)) {
					$scope.customerList = response.data;
				} else {
					logger.logError("Customer list is not in expected format.");
				}
			}, function() {
				logger.logError("Error loading customer list.");
			});
	};

	$scope.loadCustomerList();

	// ************** VIEW ***************
	var savedFilter = sessionStorage.getItem('blSearchFilter');
	var savedData = sessionStorage.getItem('blRowCollection');

	if (savedFilter) {
		$scope.BillOfLaddingBean = JSON.parse(savedFilter);
	}

	if (savedData) {
		$scope.rowCollection = JSON.parse(savedData);
	}

	$scope.viewRow = function(billData) {
		sessionStorage.setItem('blSelectedRow', JSON.stringify(billData));
		sessionStorage.setItem('blSearchFilter', JSON.stringify($scope.BillOfLaddingBean));
		sessionStorage.setItem('blRowCollection', JSON.stringify($scope.rowCollection));
		sharedProperties.setObject(billData);
		$state.go('app.operations.documentation.billofladding.view');
	};

	// ************** EDIT ***************
	$scope.editRow = function(blNo) {
		//    $state.go('app.operations.documentation.billofladding.edit')
		$location.url('/documentation/billofladding/edit?blNo=' + blNo);
		//  $location.url('/vessel/master/edit?vesselCode=' + vesselCode );
	};

	// ************** PRINT ***************
	$scope.print = function(blNo) {
		const selectedRow = $scope.rowCollection.find(row => row.billNo === blNo);
		if (!selectedRow) {
			logger.logError("Invalid BL selected.");
			return;
		}

		$http.get('app/billofladding/edit?blNo=' + blNo).then(function(response) {
			const fullData = response.data.setEditData;

			$http.post('app/billofladding/GeneratedBLPDFformat', fullData)
				.then(function(response) {
					if (response.data.success === true) {
						$window.open('filePath/BillOfLadding.pdf', 'Simatech',
							'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
					} else {
						logger.logError("Failed to generate PDF.");
					}
				})
				.catch(() => {
					logger.logError("Error while generating PDF.");
				});

		}).catch(() => {
			logger.logError("Failed to fetch full BL data.");
		});
	};

	// ************** FILTER SEARCH ***************
	$scope.search = function() {
		console.log("$scope.BillOfLaddingBean");
		console.log($scope.BillOfLaddingBean);
		/*if($scope.BillOfLaddingBean.voyageNo != "" && $scope.BillOfLaddingBean.vesselId != "")
	  {*/
		$http.post('app/billofladding/list', $scope.BillOfLaddingBean).success(function(data) {

			if (data.success == true && !utilsService.isUndefinedOrNull(data.lBillOfLaddingResultBean)) {
				$scope.rowCollection = data.lBillOfLaddingResultBean;
				sessionStorage.setItem('blSearchFilter', JSON.stringify($scope.BillOfLaddingBean));
				sessionStorage.setItem('blRowCollection', JSON.stringify($scope.rowCollection));

			}
			else {
				logger.logError("No Records Found");
				$scope.rowCollection = [];
			}

		}).error(function(data) {

			logger.logError("Error Please Try Again");
		});
	}

	// ************** EXCEL ***************
	$scope.downloadExcel = function() {
		$http.post('app/billofladding/excelExport', $scope.BillOfLaddingBean)
			.then(function(response) {
				if (response.data.success) {
					const link = document.createElement('a');
					link.href = 'filePath/'+response.data.fileName; // adjust
					link.download = response.data.fileName;
					link.click();
				} else {
					logger.logError("No data found for export.");
				}
			}, function() {
				logger.logError("Error exporting to Excel.");
			});
	};
	
	// ************** PDF ***************
	$scope.downloadPdf = function() {
		
		    var selectedRows = $scope.rowCollection.filter(function(row) {
        return row.selected;
    		});

    var multipleList = selectedRows.length > 0 ? selectedRows : $scope.rowCollection;
		
		$http.post('app/billofladding/pdfExport', multipleList)
			.then(function(response) {
				if (response.data.success) {
					$window.open('filePath/BillOfLadding.pdf', 'Simatech',
							'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
				} else {
					logger.logError("No data found for export.");
				}
			}, function() {
				logger.logError("Error exporting to Excel.");
			});
	};

});
