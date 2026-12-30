'use strict';

app.controller('maershInvoiceGenerateCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, $state, $window, sharedProperties,$filter,hapGroupInvService) {
    $scope.currentURL=$location.protocol() + '://'+ $location.host() +':'+  $location.port()+"/#" +$location.path();



    $scope.invoiceGenerateData = {
        sectorCode : '',
        sectorName : '',
        vesselCode : '',
        vesselName : '',
        voyageId : '',
        pol : '',
        pod : '',
        slot : '',
        customer : '',
    };
    
    
    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.slotList = [];
    $scope.rowCollection = [];
    $scope.customerList = [];
    $scope.activity;
    $scope.company;
    $scope.service;

    $scope.selectedSlotList = {
        vesselCode : '',
        voyageCode : '',
        pol : '',
        polSeqNumber : '',
        pod : ''

    };


    $scope.offsetCount = 0;
    $scope.limitCount = 100;

    $scope.loadinglist = {
        vessel : '',
        voyage : '',
        pol : ''
    }
    $scope.loadinglistClone = {
            vessel : '',
            voyage : '',
            pol : ''
        }
    $scope.defaultvesselist = [];
    $scope.defaultvoyageList = [];
    $scope.customerList = [];
    $scope.mlomastershortname = [];
    
    $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselist = data.vesselList;
        });
    };
    $scope.getVesselList();
    
    $scope.$watch('loadinglist.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
			if (newValue.id == undefined) { 
            	$scope.getVoyage(newValue);
            } else {
            	$scope.getVoyage(newValue.id);
            }
            $scope.voyage = '';
        } else {
            $scope.voyageList = $scope.defaultvoyageList;
            $scope.voyage = '';
            $scope.loadinglist.voyage = '';
            $scope.loadinglist.pol = '';
            $scope.voyagePolList= [];
        }
    });
    $scope.$watch('loadinglist.voyage', function(newValue, oldValue) {
        if (newValue != null && newValue != '' && newValue != undefined) {
			if (newValue.id == undefined) { 
            	$scope.getVessel(newValue);
            	$scope.getVoyagePort(newValue);
            } else {
            	$scope.getVessel(newValue.id);
            	$scope.getVoyagePort(newValue.id);
            }
        } else {
            $scope.vessel = '';
            $scope.loadinglist.vessel = '';
            $scope.voyageList = $scope.defaultvoyageList;
        }
    });
    $scope.getVoyage = function(vesselCode) {
        hapGroupInvService.voyageList(vesselCode).then(function(result) {
            $scope.voyageList = result.data;
        });

    }
    $scope.getVoyagePort = function(voyageCode) {
        hapGroupInvService.port(voyageCode).then(function(result) {
            $scope.voyagePolList = result.data.listPolList;
        });

    }
    $scope.getVessel = function(voyageCode) {
        hapGroupInvService.vesseldropdown(voyageCode).then(function(result) {
           /* $scope.vessel1 = result.data[0].id.toString();
            $scope.vessel = $scope.vessel1;*/
        });
    }

    // //////////////view function//////////////////////////////
    $scope.view = function() {
        $http.get('app/dfinvoice/maerskInvoiceGeneratelist').success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.maershInvoiceGenerateList)) {
               $scope.rowCollection = $scope.rowCollection.concat(data.maershInvoiceGenerateList);
           } else {
               logger.logError("No Records Found");
           }
       }).error(function(data) {
           logger.logError("Error Please Try Again");
       });
    }
    $scope.view();
    
    
	$scope.getLoadingSearchList = function(loadingWOListForm, bean) {
		/*var vessel = $scope.loadinglist.vessel.id;
		var vesselID = $scope.loadinglist.vessel;
		var voyageID = $scope.loadinglist.voyage;
		var pol = $scope.loadinglist.pol;*/

		$scope.loadinglistClone = $scope.loadinglist;
		$scope.loadinglistClone.vessel = $scope.loadinglist.vessel.id;
		$http.post('app/dfinvoice/maershInvoiceGeneratelistsearch', $scope.loadinglistClone).success(function(data) {
			if (data.success == true && !utilsService.isUndefinedOrNull(data.maershInvoiceGenerateList)) {
				$scope.rowCollection = [];
				$scope.rowCollection = $scope.rowCollection.concat(data.maershInvoiceGenerateList);
			} else {
				logger.logError("No Records Found");
			}
		}).error(function(result) {
			console.log("data" + result);
		});
    };
    
	$scope.reset = function() {
		$scope.loadinglist = {
			vessel: '',
			voyage: '',
			pol: ''
		}
		$scope.view();
    }

	$scope.generateInvoice = function() {
		var ct = '';
		var invoice = '';
		var sQuotation = $filter('filter')($scope.rowCollection, { select: true });
		var woValidation = true;
		if (sQuotation != undefined && sQuotation != [] && sQuotation != '') {
//			if (sQuotation != undefined && sQuotation != [] && sQuotation != '' && sQuotation.length > 1) {
			var sQuotationIterator = sQuotation;
			for (var i = 0; i < sQuotation.length; i++) {
				if (ct == "") {
					ct = "'" + sQuotation[i].invoiceNo + "'";
				} else {
					ct += ",'" + sQuotation[i].invoiceNo + "'";
				}
				invoice = ct;

				for (var j = 0; j < sQuotationIterator.length; j++) {
					if (sQuotationIterator[j].period != sQuotation[i].period) {
						woValidation = false;
					}
				}
			}
			if (woValidation) {
				var url = 'app/dfinvoice/maerskInvoiceGenerate';
				$http.post(url, invoice).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("Invoices generated!");
						$state.reload();
					} else {
						logger.logError("Unable to generate invoice!");
					}
				})
			} else {
				logger.logError("Invoice Cycle not Matching");
			}
//			} else {
//			logger.logError("Group invoice not allowed for single selection!");
//		}
		} else {
			logger.logError("Please Select Invoices to Generate!");
		}

    }

    // ///////////Reset function////////////////

    $scope.reset = function() {
        $state.reload();
    }


});


app.factory('hapGroupInvService', function($http) {

    return {
        dropDownList : function() {
            return $http.get('app/loadingSummary/dropDownList').then(function(result) {
                return result;
            });
        },
        voyageList : function(vesselCode) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + vesselCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        vesseldropdown : function(voyageCode) {
            var url = 'app/loadingSummary/vesselList?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        },
        port : function(voyageCode) {
            var url = 'app/loadingSummary/voyagePort?voyageCode=' + voyageCode;
            return $http.get(url).then(function(result) {
                return result;
            });
        }
    }

});

