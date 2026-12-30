'use strict';
app.controller('vendorListCtrl', function($scope, $stateParams, $controller, $window, $rootScope, $location, $http, logger, $log,
	ngDialog, $modal, utilsService, $state) {


	$scope.rowCollection = [];
	$scope.emptyObject = {};
	$scope.itemsByPage = 150;
	$scope.showExcel = true;

	$scope.getCharterhireList = function() {

		$http.get('app/vendorMaster/list').success(function(data) {
			console.log("list data")
			console.log(data)
			$scope.rowCollection = data;
			console.log($scope.rowCollection);
			sharedProperties.setObject($scope.emptyObject);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.getCharterhireList();


	$scope.editVendorMaster = function(vendorCode) {
		$location.path('/invoice/vendor/vendorEdit/' + vendorCode);
	}

});

'use strict';
app.controller('vendorEditCtrl', function($scope, $stateParams, $controller, $window, $rootScope, $location, $http, logger, $log,
	ngDialog, $modal, utilsService, $state, vendorMasterService, validationService) {
	$scope.vendorList = [];
	var path = $location.path();
	var splitPath = path.split("/");
	var vendorCode = splitPath[splitPath.length - 1];

	$scope.rowCollection = [];
	$scope.emptyObject = {};
	$scope.itemsByPage = 150;
	$scope.showExcel = true;

	$scope.vendorMasterObject = {
		vendorCode: '',
		vendorName: '',
		tinNumber: '',
		idType: '',
		typeID: '',
		stateCode: '',
		postalCode: '',
		countryCode: '',
		cityName: '',
		sstNumber:'',
		email:'',
		phno:'',
		countryCode: ''
	};

	vendorMasterService.dropDownList().then(function(result) {
		$scope.countryCodeList = result.data.listCountryCodeList;

	});
	$scope.stateList = [{ id: '01', text: 'Johor' }, { id: '02', text: 'Kedah' }, { id: '03', text: 'Kelantan' }, { id: '04', text: 'Melaka' }, { id: '05', text: 'Negeri Sembilan' },
	{ id: '06', text: 'Pahang' }, { id: '07', text: 'Pulau Pinang' }, { id: '08', text: 'Perak' }, { id: '09', text: 'Perlis' }, { id: '10', text: 'Selangor' },
	{ id: '11', text: 'Terengganu' }, { id: '12', text: 'Sabah' }, { id: '13', text: 'Sarawak' }, { id: '14', text: 'Wilayah Persekutuan Kuala Lumpur' },
	{ id: '15', text: 'Wilayah Persekutuan Labuan' }, { id: '16', text: 'Wilayah Persekutuan Putrajaya' }, { id: '17', text: 'Not Applicable' }];

	$scope.getEditVendorMaster = function(vendorCode) {
		var url = 'app/einvoice/EditList?vendorCode=' + vendorCode;

		$http.get(url).success(function(result) {
			console.log("**********************");

			if (result && result.objEInvoiceBean) {
				var bean = result.objEInvoiceBean;

				$scope.vendorMasterObject = {
					cityName: bean.cityName,
					countryCode: bean.countryCode,
					postalCode: bean.postalCode,
					stateCode: bean.stateCode,
					typeID: bean.typeID,
					idType: bean.idType,
					tinNumber: bean.tinNumber,
					sstNumber: bean.sstNumber,
					vendorCode: bean.vendorCode,
					vendorName: bean.vendorName,
					phno: bean.phno,
					email: bean.email
				};
			} else {
				logger.logError("Invalid response received from server.");
			}

		}).error(function(data) {
			logger.logError("Error Connection Problem");
		});
	};

	// Trigger the call
	$scope.getEditVendorMaster(vendorCode);

	vendorMasterService.dropDownList().then(function(result) {
		$scope.countryCodeList = result.data.listCountryCodeList;

	});

	$scope.update = function(vendorMasterObject) {

		$http.post('app/einvoice/updateVendor', $scope.vendorMasterObject).success(function(result) {
			if (result.success) {
				logger.logSuccess("VendorMaster Updated successfully!");
				$location.path('/invoice/vendor/vendorlist');
			} else {
				if (result.message != null && result.message != undefined && result.message != '') {
					logger.logError(result.message);
				} else {
					logger.logError("Not Update! Data Already Exist");
				}
			}
		}).error(function(data) {
			console.log("data" + data);
		});


	};

	$scope.cancel = function() {
		$location.path('/invoice/vendor/vendorlist');
	};

});

app.factory('vendorMasterService', function($http) {

	return {


		dropDownList: function() {
			return $http.get('app/vendorMaster/dropDownList').then(function(result) {
				return result;
			});
		}

	}

});
