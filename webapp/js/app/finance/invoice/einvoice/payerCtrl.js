'use strict';
app.controller('payerListCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
	utilsService, $state, sharedProperties, $window) {

	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.showExcel = true;
	$scope.customerList = [];
	$scope.customerExcel = [];
	$scope.itemsByPage = 150;
	$scope.isAgent = false;
	$scope.getList = function() {
		var url = 'app/payer/payerList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true && !utilsService.isUndefinedOrNull(data.customerList)) {
				$scope.customerList = data.customerList;
				/*$scope.isAgent = data.agent;
				$scope.customerShortNameList = data.customerNames;
				$scope.customerExcel = data.lPortMasterBeanExcel;
				sharedProperties.setObject($scope.emptyObject);*/
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;

	};

	$scope.getList();
	$scope.editRow = function(customerCode) {
		$location.path('/invoice/payer/payerEdit/' + customerCode);
	}

});

'use strict';
app.controller('payerEditCtrl', function($scope, $stateParams, $controller, $window, $rootScope, $location, $http, logger, $log,
	ngDialog, $modal, utilsService, $state, vendorMasterService, validationService) {
	$scope.vendorList = [];
	var path = $location.path();
	var splitPath = path.split("/");
	var customerCode = splitPath[splitPath.length - 1];

	$scope.rowCollection = [];
	$scope.emptyObject = {};
	$scope.itemsByPage = 150;
	$scope.showExcel = true;

	$scope.payerMasterObject = {
		customerCode: '',
		payercode: '',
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
		countryCode: '',
	};

	vendorMasterService.dropDownList().then(function(result) {
		$scope.countryCodeList = result.data.listCountryCodeList;

	});
	$scope.stateList = [{ id: '01', text: 'Johor' }, { id: '02', text: 'Kedah' }, { id: '03', text: 'Kelantan' }, { id: '04', text: 'Melaka' }, { id: '05', text: 'Negeri Sembilan' },
	{ id: '06', text: 'Pahang' }, { id: '07', text: 'Pulau Pinang' }, { id: '08', text: 'Perak' }, { id: '09', text: 'Perlis' }, { id: '10', text: 'Selangor' },
	{ id: '11', text: 'Terengganu' }, { id: '12', text: 'Sabah' }, { id: '13', text: 'Sarawak' }, { id: '14', text: 'Wilayah Persekutuan Kuala Lumpur' },
	{ id: '15', text: 'Wilayah Persekutuan Labuan' }, { id: '16', text: 'Wilayah Persekutuan Putrajaya' }, { id: '17', text: 'Not Applicable' }];

	$scope.getEditVendorMaster = function(customerCode) {
		var url = 'app/einvoice/EditPayerList?customerCode=' + customerCode;

		$http.get(url).success(function(result) {
			if (result && result.objEInvoiceBean) {
				var bean = result.objEInvoiceBean;
				$scope.payerMasterObject = {
					cityName: bean.cityName,
					countryCode: bean.countryCode,
					postalCode: bean.postalCode,
					stateCode: bean.stateCode,
					typeID: bean.typeID,
					idType: bean.idType,
					tinNumber: bean.tinNumber,
					sstNumber: bean.sstNumber,
					payercode: bean.payercode,
					payerName: bean.payerName,
					phno: bean.phno,
					email: bean.email
				};
			} else {
				logger.logError("Error Please try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please try Again");
		});
	};

	// Call the function
	$scope.getEditVendorMaster(customerCode);

	vendorMasterService.dropDownList().then(function(result) {
		$scope.countryCodeList = result.data.listCountryCodeList;

	});

	$scope.update = function(payerMasterObject) {

		$http.post('app/einvoice/updatePayer', $scope.payerMasterObject).success(function(result) {
			if (result.success) {
				logger.logSuccess("VendorMaster Updated successfully!");
				$location.path('/invoice/payer/payerlist');
			} else {
				if (result.message != null && result.message != undefined && result.message != '') {
					logger.logError(result.message);
				} else {
					logger.logError("Error Please try Again");
				}
			}
		}).error(function(data) {
			console.log("data" + data);
		});


	};

	$scope.cancel = function() {
		$location.path('/invoice/payer/payerlist');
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
