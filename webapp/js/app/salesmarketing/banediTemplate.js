'use strict';
app.factory('ACTUALVOYAGE', function($http, $q, logger) {
	var ACTUALVOYAGE = new Object();
	ACTUALVOYAGE.getActualVoyageList = function(obj) {
		var voyageData = $q.defer();
		var List;
		$http.post('voyage/actualVoyage/getActualVoyageList', obj).success(function(actualVoyageResultBean) {
			if (actualVoyageResultBean.success = true) {
				voyageData.resolve(actualVoyageResultBean);

			} else {
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return voyageData.promise;
	}

	ACTUALVOYAGE.getActualVoyagefilterList = function(obj) {
		var voyageData = $q.defer();
		var List;
		$http.post('voyage/actualVoyage/getActualVoyagefilterList', obj).success(function(actualVoyageResultBean) {
			if (actualVoyageResultBean.success = true) {
				voyageData.resolve(actualVoyageResultBean);
			} else {
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return voyageData.promise;
	}

	ACTUALVOYAGE.getActualVoyageViewList = function(obj) {
		var voyageData = $q.defer();
		var List;
		$http.post('voyage/actualVoyage/getActualVoyageViewList', obj).success(function(actualVoyageResultBean) {
			if (actualVoyageResultBean.success = true) {
				voyageData.resolve(actualVoyageResultBean);
			} else {
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		return voyageData.promise;
	}
	return ACTUALVOYAGE;

})
app.controller('banbaplieCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window, BaplieService,$state) {

    $scope.backToList = function(){
        $state.go('app.edi.banbapliefileCheck');      
    }
    
	$scope.voyageList = [];

	$scope.banidbean = {
		vessel: '',
		voyage: ''

	}

	$http.get('app/vesselSector/getVessel').success(function(datas) {
		$scope.vesselList = datas.vesselList;
	}).error(function(data) {

	});
	$scope.$watch('banidbean.vessel', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$scope.getVoyage(newValue);
			$scope.voyage = '';
		} else {
			$scope.voyageList = $scope.defaultvoyageList;
			$scope.voyage = '';
			$scope.banidbean.voyage = ''
		}
	});
	$scope.$watch('voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$scope.getVessel(newValue.id);
			$scope.getVoyagePort(newValue.id);
		} else {
			$scope.vessel = '';
			$scope.banidbean.vessel = '';
			$scope.voyageList = $scope.defaultvoyageList;
		}
	});
	$scope.getVoyage = function(vesselCode) {
		BaplieService.voyageList(vesselCode).then(function(result) {
			$scope.voyageList = result.data;
		});

	}
	$scope.getVoyagePort = function(voyageCode) {
		BaplieService.port(voyageCode).then(function(result) {
			$scope.voyagePolList = result.data.listPolList;
			$scope.voyagePodList = result.data.listPodList;
		});

	}
	$scope.getVessel = function(voyageCode) {
		BaplieService.vessel(voyageCode).then(function(result) {
			$scope.vessel = result.data[0].id;
		});
	}

	$scope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
		console.log($scope.excelfile);
	}
	/*$scope.getListDetailsForInyard = function() {
		var url = 'app/banbaplie/inyardList';
		$http.get(url).success(function(data) {
			$scope.rowCollection = data.listDetails;
		}).error(function(data) {
			//logger.logError(" ");
		});
	};
	$scope.getListDetailsForInyard();*/

	$rootScope.uploadFileUpload = function() {
		ngDialog.close();
		var excelfile = $scope.excelfile;
		var fileExtension = excelfile.name;
		var fName = [];
		fName = fileExtension.split(".");
		for (var i = 0; i < fName.length; i++) {
			if (fName[i] == 'xlsx' || fName[i] == 'XLSX' || fName[i] == 'xls' || fName[i] == 'XLS') {
				var frmData = new FormData();
				frmData.append("file", excelfile);
				frmData.append("vessel", $scope.banidbean.vessel);
				frmData.append("voyage", $scope.banidbean.voyage);
				frmData.append("uploadType", 'U');
				$.ajax({
					type: "POST",
					url: "app/banbaplie/uploadfile",
					data: frmData,
					contentType: false,
					processData: false,
					success: function(result) {
						if (result.message == "Success") {
							$scope.banidbean = {
								vessel: '',
								voyage: ''

							}
							//$scope.getListDetailsForInyard();
							logger.logSuccess("Uploaded Successfully");
							$("#tbPdfExport").bind('click', function() {
								//alert('clicked');
							});
							$('#tbPdfExport').simulateClick('click');
						} else if (result.message != "Success" && result.message != "Error") {
							logger.logError(result.message);
						} else {
							logger.logError("Unable generate file");
						}
					}

				});
			}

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

app.factory('BaplieService', function($http) {

	return {
		dropDownList: function() {
			return $http.get('app/loadingSummary/dropDownList').then(function(result) {
				return result;
			});
		},
		voyageList: function(vesselCode) {
			var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		},
		vesselist: function(voyageCode) {
			var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		},
		port: function(voyageCode) {
			var url = 'app/Edi/voyagePort?voyageCode=' + voyageCode;
			return $http.get(url).then(function(result) {
				return result;
			});
		}
	}

});