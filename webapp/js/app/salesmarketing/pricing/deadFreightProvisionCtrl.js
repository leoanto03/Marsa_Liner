'use strict';

app.controller('DeadFreightProvisionListCtrl', function($scope, $rootScope, $http, $controller, $stateParams, $timeout, $state, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window) {

	$scope.quotation = [];
	$scope.check = false;
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.mlomaster = [];
	$scope.portISOList = [];
	$scope.quotation = {
		quotationNo: '',
		pod: '',
		pol: '',
		polIso: '',
		podIso: '',
		validTo: '',
		holdRls: '',
		qpp_id: '',
		validFrom: '',
		customerCode: '',
		sector: '',
		lsec: []
	};
	$scope.reset = function() {
		$scope.quotation = {
			quotationNo: '',
			pod: '',
			pol: '',
			polIso: '',
			podIso: '',
			validTo: '',
			validFrom: '',
			customerCode: '',
			lsec: [],
			sector: ''
		};
		$scope.cleardata('sector');
		$scope.getTranslationList();
	}

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$('#validFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$('#validToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	$('#quotationNo').selectivity({
		ajax: {
			url: 'app/deadFreightProvision/getQuotation',
			dataType: 'json',
			minimumInputLength: 3,
			quietMillis: 250,
			params: function(term, offset) {
				return {
					quotation: term,
					page: 1 + Math.floor(offset / 30)
				};
			},
			processItem: function(item) {
				return {
					id: item.id,
					text: item.text
				};
			},
			results: function(data, offset) {
				return {
					results: data.lQuotationBean,
					more: (offset + data.lQuotationBean.length > data.total_count)
				};
			}
		},
		allowClear: true,
		showSearchInputInDropdown: false,
		placeholder: ' ',
		templates: {
			resultItem: function(item) {
				return (

					'<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

				);
			}
		}
	});

	$('#quotationNo').on('selectivity-selected', function(obj) {
		$scope.quotation.quotationNo = obj.id;
	}).find(':text').blur(function() {
		var value = $(this).val();
		if (value.length == 0) {
			$scope.quotation.quotationNo = '';
		}
	});

	/*$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
		$scope.customerList = datas.customerList;
	}).error(function(datas) {
	});*/

	$http.get('app/deadFreightProvision/getCustomerList').success(function(datas) {
		$scope.customerList = datas;
	}).error(function(datas) {
	});

	$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
		$scope.portISOList = datas;
	}).error(function(datas) {
	});

	$scope.sectorList = [];

	$http.get('app/deadFreightProvision/getSector').success(function(datas) {
		$scope.sectorList = datas;

		$timeout(function() { // You might need this timeout to be sure
			// its run after DOM render.
			$("#sector").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					console.log(element);
					var ct = "";
					if ($scope.sectorList.length > 0) {
						$scope.quotation.sector = '';
						angular.forEach($scope.quotation.lsec, function(item, key) {
							if (ct == "") {
								ct = "'" + item.id + "'";
							} else {
								ct += ",'" + item.id + "'";
							}
							$scope.quotation.sector = ct;
						});
					}

					else {
						$scope.sectorList = [];
						$scope.sectorList = 'Select';
					}
				}
			});
			$("#sector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
		}, 2, false);


	}).error(function(datas) {
	});

	$scope.getTranslationListUtil = function(limit, offset) {
		var url = 'app/deadFreightProvision/list?limit=' + limit + '&offset=' + offset;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
				$scope.dataLoopCount++;
			} else {
				if ($scope.dataLoopCount == 0) {
					$scope.showEmptyLabel = true;
				}
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lQuotationBean)) {

			$scope.showEmptyLabel = true;

		} else {

			$scope.rowCollection = $scope.rowCollection.concat(data.lQuotationBean);

			angular.forEach($scope.rowCollection, function(row, index) {

				if (row.invVoy.indexOf('/') !== -1) { // Check if "/" exists in the string
					var firstSlashIndex = row.invVoy.indexOf('/'); // Find the index of the first "/"
					row.invoiceVoy = row.invVoy;
					row.invVoy = row.invVoy.substring(0, firstSlashIndex) + ",...";

					var firstSlashIndex1 = row.invNo.indexOf('/'); // Find the index of the first "/"

					if (row.invNo.length > 29) {
						var temp = "";
						var tempind = 0;
						for (var i = 30; i < row.invNo.length;) {
							if (i < row.invNo.length && temp == "") {
								temp += row.invNo.substring(0, i) + "-";
								i = i + 30;
								tempind = i;
							} else if (i < row.invNo.length) {
								temp += row.invNo.substring(i - 30, i) + "-";
								i = i + 30;
								tempind = i;
							}
						}

						temp += row.invNo.substring(tempind - 30, row.invNo.length - 1);
						row.invoiceNo = temp;

					} else {
						row.invoiceNo = row.invNo;
					}

					row.invNo = row.invNo.substring(0, firstSlashIndex1) + ",...";

				} else {
					row.invoiceVoy = row.invVoy;
					row.invoiceNo = row.invNo;
				}

			});

		}

	};

	$scope.getDropdownvalue = function() {

		$http.get('app/Quotation/getPort').success(function(datas) {
			$scope.port = datas.lQuotationBean;

		}).error(function(data) {

		});

	}

	$scope.pendingExcess = function() {

		$scope.quotation.validFrom = $('#validFrom').val();
		$scope.quotation.validTo = $('#validTo').val();

		$http.post('app/deadFreightProvision/pendingExcess', $scope.quotation).success(function(datas) {
			$scope.rowCollection = datas.lQuotationPendingExcessBean;
			if (datas.lQuotationPendingExcessBean.length > 0) {
				$('#fMCustomerWiseExcelLink').append('<a id="tbExcelExport" stype="display:none" href="filePath/PendingExcessInvoice.xlsx" download="PendingExcessInvoice.xlsx"></a>');
				$("#tbExcelExport").bind('click', function() {
				});
				$('#tbExcelExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Record not found!");
			}

		}).error(function(data) {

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

	}

	$scope.excessBuild = function() {

		$scope.quotation.validFrom = $('#validFrom').val();
		$scope.quotation.validTo = $('#validTo').val();

		$http.post('app/deadFreightProvision/excessBuild', $scope.quotation).success(function(data) {
			$scope.rowCollection = data.lQuotationExcessBuildBean;
		}).error(function(data) {

		});

	}
	$scope.inActive = function() {

		$scope.quotation.validFrom = $('#validFrom').val();
		$scope.quotation.validTo = $('#validTo').val();

		$http.post('app/deadFreightProvision/inActive', $scope.quotation).success(function(data) {
			$scope.rowCollection = data.lQuotationInactiveQuotesBean;
		}).error(function(data) {

		});

	}

	$scope.search = function(quotation) {
		console.log(quotation);
		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			polIso: '',
			podIso: '',
			validTo: '',
			customerCode: '',
			sector: '',
		};

		quotation.validFrom = $('#validFrom').val();
		quotation.validTo = $('#validTo').val();

		$scope.rowCollection = [];

		if (quotation.quotationNo != '' && quotation.quotationNo != null)
			$scope.searchObject.quotationNo = quotation.quotationNo;

		if (quotation.pod != '' && quotation.pod != null)
			$scope.searchObject.pod = quotation.pod;

		if (quotation.pol != '' && quotation.pol != null)
			$scope.searchObject.pol = quotation.pol;

		if (quotation.podIso != '' && quotation.podIso != null)
			$scope.searchObject.podIso = quotation.podIso;

		if (quotation.polIso != '' && quotation.polIso != null)
			$scope.searchObject.polIso = quotation.polIso;

		if (quotation.customerCode != '' && quotation.customerCode != null)
			$scope.searchObject.customerCode = quotation.customerCode;

		if (quotation.validTo != '' && quotation.validTo != null)
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

		if (quotation.validFrom != '' && quotation.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

		if (quotation.sector != '' && quotation.sector != null)
			$scope.searchObject.sector = quotation.sector;

		console.log($scope.searchObject);
		$http.post('app/deadFreightProvision/searchQuoation', $scope.searchObject).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}


	$scope.excelExport = function() {

		$scope.quotation.validFrom = $('#validFrom').val();
		$scope.quotation.validTo = $('#validTo').val();

		$http.post('app/deadFreightProvision/excelExport', $scope.quotation).success(function(datas) {
			if (datas.success) {
				$('#excel_export').append('<a id="tbExcelExport1" stype="display:none" href="filePath/DFQuotExcelExport.xlsx" download="DFQuotExcelExport.xlsx"></a>');
				$("#tbExcelExport1").bind('click', function() {
				});
				$('#tbExcelExport1').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Record not found!");
			}

		}).error(function(data) {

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

	}

	$scope.getTranslationList = function() {
		console.log('inside');
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		var start = new Date().getTime();
		var url = 'app/deadFreightProvision/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				//forloop...time to ms
				/* for (var i = 0; i < data.lQuotationBean.length; i++) {
					 var dateSplitted = data.lQuotationBean[i].validFrom.split("/").reverse().join("/");
					 var ms = Date.parse(dateSplitted);
					 console.log(dateSplitted + " : " + ms)
					 data.lQuotationBean[i].validFrom1 = ms;
				 }
 
				 //forloop...time to ms
				 for (var i = 0; i < data.lQuotationBean.length; i++) {
					 var dateSplitted = data.lQuotationBean[i].validTill.split("/").reverse().join("/");
					 var ms = Date.parse(dateSplitted);
					 console.log(dateSplitted + " : " + ms)
					 data.lQuotationBean[i].validTill1 = ms;
				 }*/
				$scope.pushTranslationListUtil(data);
			} else {

				$scope.showEmptyLabel = true;

				logger.logError("Error Please Try Again");
			}
			var end = new Date().getTime();
			var time = end - start;
			console.log('Execution time: ' + time);
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

		console.log($scope.quotation);
	};

	$scope.getTranslationList();

	$scope.getDropdownvalue();

	/** ********Add,Edit and Delete******** */

	$scope.deleteRow = function(quotationNo, index) {

		ngDialog.openConfirm().then(function() {
			var myURL = 'app/deadFreightProvision/deleteQuotation';
			$http({
				url: myURL,
				data: quotationNo,
				method: 'post',
				dataType: 'json',
				headers: {
					'Accept': 'application/json',
					'Content-Type': 'application/json'
				}
			}).success(function(data) {
				if (data == true) {
					var tableData = $scope.rowCollection;
					$scope.result = [];
					angular.forEach($scope.rowCollection, function(row, idx) {
						if (row.quotationNo != quotationNo) {
							$scope.result.push(row);
						}

					});
					$scope.rowCollection = $scope.result;

					logger.logSuccess("Dead Freight Quotation Deleted Successfully");
				} else {
					logger.logError("Error in Delete Quotation!");
				}
			}).error(function(data) {
				logger.logSuccess("Error in Delete Quotation!");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});

	};

	$scope.copyRow = function(quotationNo) {
		$location.path("/deadFreightProvision/copy/" + quotationNo);
	}

	$scope.addMode = false;
	$scope.add = function() {
		$location.path("/deadFreightProvision/add");
	};

	$scope.editRowBtn = function(quotationNo) {
		$location.path("/deadFreightProvision/edit/" + quotationNo);
	}
	/** ********Hold,Release functions******** */
	$scope.holdbutton = function(quotation, qpp_id, index) {
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls = 'H';
		$scope.index = index;

		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
				scope: $scope,
				template: 'popupctrl',
				controller: $controller('popupctrcheckctrl', {
					$stateParams: $stateParams,
					$scope: $scope,
					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window
				}),
				showClose: false,
				closeByDocument: $scope.rowCollection[index].holdrelease = false,
				closeByEscape: false,
				preCloseCallback: $scope.rowCollection[index].holdrelease = false
			});

		}

	}

	$scope.relsbutton = function(quotation, qpp_id, index) {
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls = 'R';
		$scope.index = index;

		if (isOpenModal) {
			ngDialog.close();
			ngDialog.open({
				scope: $scope,
				template: 'releasectrl',
				controller: $controller('popupctrcheckctrl', {
					$stateParams: $stateParams,
					$scope: $scope,

					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window
				}),
				showClose: false,
				closeByDocument: $scope.rowCollection[index].holdrelease = true,
				closeByEscape: false,
				preCloseCallback: $scope.rowCollection[index].holdrelease = true
			});
		}
		;
	}

	$scope.getInvandVoyList = [];
	$scope.getInvandVoy = function(row) {

		$scope.quot = row.quotationNo;

		$scope.tempBean = {
			quotationNo: row.quotationNo,
			type: row.type,
			customer: row.customer,
			sector: row.sectorName,
			voyage: row.voyage
		}
		ngDialog.close();
		ngDialog.open({
			template: 'generatedInvandVoyInfo',
			scope: $scope
		});

		$http.post('app/deadFreightProvision/getGenVoyInfo', $scope.tempBean).success(function(response) {
			$scope.getInvandVoyList = response.invoiceList;
		});

	}

	$scope.closeDialog = function() {
		ngDialog.close();
	};

});

app.controller('DeadFreightProvisionAddCtrl', function($scope, $state, $stateParams, validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {
	$scope.quotation = {
		dfRate: 0.0,
		dfTeus: 0.0,
		mtRate: 0.0,
		mtTeus: 0.0,
		dfWeight: 0.0,
		dfAmount: 0.0,
		remarks: '',
		operatorCode: '',
		customer: '',
		currency: 'USD',
		dftype: '',
		baf: '',
		bafDetails: '',
		sailingDate: '',
		validTill: '',
		validFrom: '',
		payerCode: '',
		type: '',
		option: '',
		dfinvoice: '1',
		oldDate: '',
		oldPol: '',
		podhdr: [],
		polhdr: [],
		files: [],
		vesselId: '',
		sport: '',
		chargesDetails: [{
			sector: '',
			voyage: '',
			pol: '',
			pod: '',
			polIso: '',
			podIso: '',
			dfRate: '',
			dfteus: '',
			dfptw: '',
			alloctw: '',
			ldnRate: '',
			mtyRate: '',
			sizeFlag: false
		}]
	}


	$scope.disableIfEmpty = false;
	$scope.slotOperatorList = [];
	$scope.customerList = [];
	$scope.TypeList = [{
		id: '1',
		text: 'BUY'
	}, {
		id: '2',
		text: 'SELL'
	}, {
		id: '3',
		text: 'BOX'
	}];
	$scope.DFtypeList = [{
		id: '1',
		text: 'JV with slot operator'
	}, {
		id: '2',
		text: 'MARSALINER with slot operator'
	}, {
		id: '3',
		text: 'DF with MARSALINER'
	}, {
		id: '4',
		text: 'DF with JV'
	}];
	$scope.contractList = [{
		id: '1',
		text: 'ROB'
	}, {
		id: '2',
		text: 'Legwise'
	}];
	$scope.invoiceList = [{
		id: '1',
		text: 'Voyage Start'
	}, {
		id: '2',
		text: 'Voyage closing'
	}];



	$scope.BAFList = [{
		id: '1',
		text: 'YES'
	}, {
		id: '2',
		text: 'NO'
	}];

	$scope.getWeightType = [
	{
		Type: 'IMCO 5.1',
		text: 'IMCO 5.1'
	}, {
		Type: 'IMCO',
		text: 'IMCO'
	}, {
		Type: 'REEFER SURCHARGE',
		text: 'REEFER SURCHARGE'
	}];


	/*	$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
				$scope.customerList = datas.customerList;
			}).error(function(datas) {
			});*/
	$scope.$watch('quotation.type', function(newValue, oldValue) {
		
		$scope.payerList = [];

		if (newValue != '' && newValue != undefined) {
			if(newValue == '3') {
				$scope.customerList = [{
					id: 'CBOX0002',
					text: 'Box'
				}];
				return;
			}
			$http.get('app/deadFreightQuotation/cust&supplier?type=' + newValue).success(function(datas) {
				$scope.customerList = datas.customerList;
				// $scope.cleardata('mloshortname_id');
			});
		}

	});
	
	$scope.$watch('quotation.sport', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/getSailDateWithPol?pol=' + newValue + '&voyage=' + $scope.quotation.voyage).success(function(datas) {
				$scope.quotation.sailingDate = datas.sailingDate;
			}).error(function(data) {
			});
		}

	});

	$scope.currencyList = [];
	var currList = {};
	currList["id"] = "USD";
	currList["text"] = "USD";
	$scope.currencyList.push(currList);
	currList = {};
	currList["id"] = "EUR";
	currList["text"] = "EUR";

	$scope.currencyList.push(currList);

	$scope.$watch('quotation.service', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			$http.get('app/commonUtility/getSectorBasedVesselList?service=' + newValue).success(function(datas) {
				$scope.vesselList = datas;
			});

		} else {
			$scope.vesselList = [];
			$scope.quotation.vesselId = '';
		}
	})

	$scope.$watch('quotation.vesselId', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				$scope.voyageList = datas;
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}
	})



	$scope.$watch('quotation.customer', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			/* var val = $scope.checkundefined(newValue) ? '' : newValue.join("','");
			 var url = 'app/deadFreightQuotation/getPayerList?customer=' + val;
			 $http.get(url).success(function(datas) {
			  $scope.payerList = datas.payerList;
			 });*/
			 if(newValue == 'CBOX0002') {
				 $scope.payerList = [
				 		{
					 		id : 'P03243',
					 		text: 'XPF - DXB - X-PRESS FEEDERS'
				 		}, {
					 		id : 'P03200',
					 		text: 'BTL - SIN - BENGAL TIGER LINE PTE LTD'
				 		}];
				 return;
			 }
			$http.get('app/deadFreightQuotation/getPayerList?customer=' + newValue).success(function(datas) {
				$scope.payerList = datas.payerList;
			}).error(function(data) {
			});
		}

	});
	
	$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
		$scope.portIsoList = datas;

	});

	$scope.$watch('quotation.service', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightProvision/getportByService?service=' + newValue).success(function(datas) {
				//$scope.disableIfEmpty = false;
				$scope.portIsoList = datas;
			}).error(function(data) {
			});
		}
	});

	$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByVoyage?voyageId=' + newValue).success(function(datas) {
				$scope.disableIfEmpty = true;
				$scope.polList = datas.portList;

			}).error(function(data) {
			});

		} else {

			$http.get('app/deadFreightProvision/getportByService?service=' + $scope.quotation.service).success(function(datas) {
				$scope.disableIfEmpty = false;
				$scope.portIsoList = datas;
			}).error(function(data) {
			});

		}


	});





	/*$scope.disableIfEmpty = false;
		$scope.$watch('quotation.option', function(newValue, oldValue) {
			if (newValue != '' && newValue != undefined) {
				if (newValue === '2'||oldValue === '2') {
					$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
						$scope.polList = datas;
						$scope.disableIfEmpty =true;
					});
				}
			}
	
		});
		
		$scope.$watch('quotation.option', function(newValue, oldValue) {
			if (newValue != '' && newValue != undefined) {
				if (newValue === '1'||oldValue === '1') {
					$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
						$scope.polList = datas;
						$scope.disableIfEmpty =true;
					});
				}
			}
	
		});*/

	$http.get('app/deadFreightQuotation/slotOperator').success(function(datas) {
		$scope.slotOperatorList = datas.lQuotationBean;
		//$scope.customerList = datas.customerList;
	});



	$http.get('app/deadFreightQuotation/getpolhdr').success(function(datas) {

		console.log(datas);
		$scope.polhdrList = datas.polList;

		$timeout(function() { // You might need this timeout to be sure its run after DOM render.                
			$("#pol").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					var id = "";
					if ($scope.quotation.polhdr.length > 0) {
						angular.forEach($scope.quotation.polhdr, function(item, key) {
							if (id == "") {
								id = item;
							} else {
								id += "," + item;
							}
							//$scope.quotation.polhdr = id;
						});
					} else {
						//$scope.quotation.polhdr = '';
					}
				}
			});
			$("#pol").parent().find('.btn-group').addClass('p-l-15');
		}, 2, false);

	});

	$http.get('app/deadFreightQuotation/getpodhdr').success(function(datas) {
		console.log(datas);
		$scope.podhdrList = datas.podList;

		$timeout(function() { // You might need this timeout to be sure its run after DOM render.                
			$("#pod").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					var id = "";
					if ($scope.quotation.podhdr.length > 0) {
						angular.forEach($scope.quotation.podhdr, function(item, key) {
							if (id == "") {
								id = item;
							} else {
								id += "," + item;
							}
							//$scope.quotation.podhdr = id;
						});
					} else {
						//$scope.quotation.podhdr = '';
					}
				}
			});
			$("#pod").parent().find('.btn-group').addClass('p-l-15');
		}, 2, false);

	});
	$scope.$watch('quotation.chargesDetails[trIndex].pod', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			if ($scope.quotation.polhdr == newValue) {
				$scope.quotation.podhdr = '';
				logger.logError("Please select different POL and POD");
			} else {

			}
		}

	});

	/* $scope.$watch('quotation.podhdr', function(newValue, oldValue) {
 
		 if (newValue != '' && newValue != undefined) {
			 if ($scope.quotation.polhdr == newValue) {
				 $scope.quotation.podhdr = '';
				 logger.logError("Please select different POL and POD");
			 } else {
 
			 }
		 }
 
	 });*/

	$scope.doubleshowTable = function(index, row) {
		var n = $("#handsondiv" + index).css("display");
		if (n == 'none') {
			$("#handsondiv" + index).css("display", "block");
			$scope.addindex = index;
		} else if (n == 'block') {
			$("#handsondiv" + index).css("display", "none");
		}
	}

	/*   $scope.copyQuot = function(index, row) {
		   var idx = index - 1;
		   $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
	   } */

	$scope.copyQuot = function(index, row, chargesDetails) {

		angular.forEach(chargesDetails, function(obj, cindex) {
			var check = obj.select;
			console.log(cindex);
			if (check != undefined && check != "" && check != false) {
				$("#handson" + index).handsontable("loadData", angular.copy($("#handson" + cindex).handsontable("getData")));
				//$("#handsonswap" + index).handsontable("loadData", angular.copy($("#handsonswap" + cindex).handsontable("getData")));
			} else {
				//logger.logError("Please select the sector for which the Voyage is going to be added!");
			}

		});
	}

	$scope.teusChange = function(dfteus) {

		$scope.quotation.dfAmount = parseFloat((isNaN(parseFloat($scope.quotation.dfRate)) ? 0 : $scope.quotation.dfRate) * (isNaN(parseFloat(dfteus)) ? 0 : dfteus)).toFixed(2);
	}
	$scope.rateChange = function(dfrate) {

		$scope.quotation.dfAmount = parseFloat((isNaN(parseFloat($scope.quotation.dfTeus)) ? 0 : $scope.quotation.dfTeus) * (isNaN(parseFloat(dfrate)) ? 0 : dfrate)).toFixed(2);
	}



	// Datepicker
	$('#dfFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	$('#dfToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	$("#dfFromDate").on("dp.change", function(e) {
		$scope.quotation.dfFrom = $('#dfFrom').val();
	});

	$("#dfToDate").on("dp.change", function(e) {
		$scope.quotation.dfTo = $('#dfTo').val();
	});

	$scope.sectorList = [];
	var bean = [];
	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
		console.log($scope.sectorList)
		$scope.cleardata('sector_id');
	}).error(function(data) {

	});

	$scope.editdata = function() {
		$scope.edit = true;

		$http.post('app/deadFreightProvision/editQuotationDetails', $scope.id).success(function(datas) {
			$scope.quotationdata = datas.lQuotationBean[0];

			$scope.filePathdata = datas.lQuotationBean[0].filePath;
			
			if($scope.quotationdata.voyage == undefined || $scope.quotationdata.voyage == ''){
				$scope.disableIfEmpty = false;
			}else{
				$scope.disableIfEmpty = true;
			}
			
			
			$scope.quotation = {
				dfRate: $scope.quotationdata.dfRate,
				remarks: $scope.quotationdata.remarks,
				dfTeus: $scope.quotationdata.dfTeus,
				dfptw: $scope.quotationdata.dfptw,
				mtRate: $scope.quotationdata.mtRate,
				mtTeus: $scope.quotationdata.mtTeus,
				dfAmount: $scope.quotationdata.dfAmount,
				operatorCode: $scope.quotationdata.operatorCode,
				customer: $scope.quotationdata.customer,
				dftype: $scope.quotationdata.dftype,
				baf: $scope.quotationdata.baf,
				bafDetails: $scope.quotationdata.bafDetails,
				type: $scope.quotationdata.dftype,
				option: $scope.quotationdata.option,
				dfWeight: $scope.quotationdata.dfWeight,
				service: $scope.quotationdata.service,
				dfinvoice: $scope.quotationdata.dfinvoice,
				payerCode: $scope.quotationdata.payerCode,
				currency: $scope.quotationdata.currency,
				vesselId: $scope.quotationdata.vesselId,
				voyage: $scope.quotationdata.voyage,
				sailingDate: $scope.quotationdata.sailingDate,
				validFrom: $scope.quotationdata.validFrom,
				validTill: $scope.quotationdata.validTill,
				oldPol: $scope.quotationdata.chargesDetails[0].pol,
				oldDate: $scope.quotationdata.sailingDate,
				pol: $scope.quotationdata.pol,
				autoInvoice: $scope.quotationdata.autoInvoice,
				isDraft: $scope.quotationdata.isDraft,
				sport: $scope.quotationdata.sport,
				chargesDetails: []
			}

			angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {
				var table = {};
				//var arr = row.sectorCode.split(",");

				if (row.validFrom == '01/01/0001') {
					row.validFrom = '';
				}

				if (row.validTill == '01/01/0001') {
					row.validTill = '';
				}

				table = {
					pol: row.pol,
					pod: row.pod,
					voyage: row.voyage,
					polIso: row.polIso,
					podIso: row.podIso,
					//payerCode : row.payername,
					//payercode:row.payerCode,
					dfteus: row.dfTeus,
					dfptw: row.dfptw,
					alloctw: row.alloctw,
					ldnRate: row.ldnRate,
					mtyRate: row.mtyRate,
					dfRate: row.dfRate,
					subValidfroms: row.validFrom,
					subValidTos: row.validTill,
					sizeFlag: true,
					premarks: row.premarks
					//exvol:row.exvol
				};
				console.log(table);
				$scope.quotation.chargesDetails.push(table);

			});

			$http.get('app/deadFreightQuotation/handsonData').success(function(datas) {
				if (datas.success == true) {
					var data = datas.ldata;
					$scope.surcharge = data[0].surchargeDefault;
					$scope.surchargesData = data[0].surchargeDefault;
					$scope.defaultdata = angular.copy($scope.surchargesData);
					$scope.container = data[0].container;
					$scope.getSurchargeNOTDefault = data[0].surcharge;

					angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {

						hideActivePapers(index, 'handson', row.handson, $scope.container);
						//hideActivePapersWeight(index, 'handsonweight', row.handsonweight, $scope.container);

						$('#subValidToDate' + index).datetimepicker({
							format: 'DD/MM/YYYY',
							pickTime: false
						})
						$("#subValidToDate" + index).on("dp.change", function(e) {
							var from = $("#subValidfrom" + index).val();
							$scope.quotation.chargesDetails[index].subValidTos = $("#subValidTo" + index).val();
							var date = from.split("/");
							from = new Date(date[2], date[1] - 1, date[0]);
							var to = e.date._d;
							if (to < from) {
								logger.logError("Please Select Valid To greater then  Valid From");
								$("#subValidTo" + index).val('');
								$scope.quotation.chargesDetails[index].subValidTos = $("#subValidTo" + index).val();
							}

						});
						$('#subValidfromDate' + index).datetimepicker({
							format: 'DD/MM/YYYY',
							pickTime: false
						})
						$("#subValidfromDate" + index).on("dp.change", function(e) {
							var to = $("#subValidTo" + index).val();
							$scope.quotation.chargesDetails[index].subValidfroms = $("#subValidfrom" + index).val();
							var date = to.split("/");
							to = new Date(date[2], date[1] - 1, date[0]);

							var from = e.date._d;
							if (to < from) {
								logger.logError("Please Select Valid From less then  Valid To");
								$("#subValidfrom" + index).val('');
								$scope.quotation.chargesDetails[index].subValidfroms = $("#subValidfrom" + index).val();
							}

						});

					});

				}
			}).error(function(data) {

			});

			angular.forEach(datas.lQuotationBean[0].lBean, function(value, index) {

				var dummy = value.fileName;

				$scope.files.push(dummy);

			});
			$scope.quotation.files = [];
			for (var i = 0; i < $scope.files.length; i++) {
				var subString = "/";
				if ($scope.files[i].indexOf(subString) !== -1) {

					if ($scope.files[i].indexOf(subString) !== -1) {
						var val = $scope.files[i].split("/");
						var value = val[6];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					} else {
						var val = $scope.files[i].split("\\");
						value = val[6];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					}
				} else {

					if ($scope.files[i].indexOf(subString) !== -1) {
						var val = $scope.files[i].split("/");
						var value = val[0];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					} else {
						var val = $scope.files[i].split("\\");
						value = val[0];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					}
				}

			}
			//  $scope.quotation.files = dum;
			bean.push($scope.quotation.files);

			$scope.quotation.polhdr = datas.lQuotationBean[0].polhdr;
			$scope.quotation.podhdr = datas.lQuotationBean[0].podhdr;
			console.log($scope.quotation);

			$("#pol").multiselect('destroy');
			$timeout(function() { // You might need this timeout to be sure its run after DOM render.
				$("#pol").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						var id = "";
						if ($scope.quotation.polhdr.length > 0) {
							angular.forEach($scope.quotation.polhdr, function(item, key) {
								if (id == "") {
									id = item;
								} else {
									id += "," + item;
								}
								//$scope.quotation.polhdr = id;
							});
						} else {
							//$scope.quotation.polhdr = '';
						}
					}
				});
				$("#pol").parent().find('.btn-group').addClass('p-l-15');
			}, 2, false);

			$("#pod").multiselect('destroy');
			$timeout(function() { // You might need this timeout to be sure its run after DOM render.
				$("#pod").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						var id = "";
						if ($scope.quotation.podhdr.length > 0) {
							angular.forEach($scope.quotation.podhdr, function(item, key) {
								if (id == "") {
									id = item;
								} else {
									id += "," + item;
								}
								//$scope.quotation.podhdr = id;
							});
						} else {
							//$scope.quotation.podhdr = '';
						}
					}
				});
				$("#pol").parent().find('.btn-group').addClass('p-l-15');
			}, 2, false);

		}).error(function(data) {

		});
	}

	$scope.getOptionId = function(option) {
		return option.id;
	};

	$scope.dropdownvalue = function() {
		$scope.edit = false;
		$scope.quotation = {

			dfRate: 0.0,
			dfTeus: 0.0,
			dfptw: 0.0,
			mtRate: 0.0,
			mtTeus: 0.0,
			dfWeight: 0.0,
			dfAmount: 0.0,
			remarks: '',
			operatorCode: '',
			currency: 'USD',
			customer: '',
			dftype: '',
			payerCode: '',
			baf: '',
			bafDetails: '',
			type: '',
			quotjv: '',
			option: '',
			isDraft: '',
			files: [],
			chargesDetails: [{
				sector: '',
				voyage: '',
				pol: '',
				pod: '',
				polIso: '',
				podIso: '',
				//payercode:'',
				dfrate: '',
				dfteus: '',
				dfptw: '',
				subValidfroms: '',
				subValidTos: '',
				premarks: '',
				alloctw: '',
				ldnRate: '',
				mtyRate: '',
				sizeFlag: false
				//,exvol:0.0
			}]
		}

		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(0, 'handson', $scope.getWeightType, $scope.container);
				//  hideActivePapersWeight(0, 'handsonweight', $scope.getWeightType, $scope.container);

				$('#subValidToDate0').datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$("#subValidToDate0").on("dp.change", function(e) {
					var from = $("#subValidfrom0").val();
					$scope.quotation.chargesDetails[0].subValidTos = $("#subValidTo0").val();
					var date = from.split("/");
					from = new Date(date[2], date[1] - 1, date[0]);
					var to = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid To greater then  Valid From");
						$("#subValidTo0").val('')

						$scope.quotation.chargesDetails[0].subValidTos = $("#subValidTo0").val();
					}

				});
				$('#subValidfromDate0').datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$("#subValidfromDate0").on("dp.change", function(e) {
					$scope.quotation.chargesDetails[0].subValidfroms = $("#subValidfrom0").val();
					var to = $("#subValidTo0").val();
					var date = to.split("/");
					to = new Date(date[2], date[1] - 1, date[0]);

					var from = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid From less then  Valid To");
						$("#subValidfrom0").val('');
						$scope.quotation.chargesDetails[0].subValidfroms = $("#subValidfrom0").val();
					}

				});

			}
		}).error(function(data) {

		});

		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
			console.log($scope.sectorList)
			$scope.cleardata('sector_id');
		}).error(function(data) {

		});

	}

	$scope.addRow = function(tables) {

		var table = {
			select: '',
			sector: '',
			pol: '',
			pod: '',
			polIso: '',
			podIso: '',
			subValidfroms: '',
			subValidTos: '',
			portList: [],
			premarks: '',
			alloctw: '',
			ldnRate: '',
			mtyRate: '',
			sizeFlag: false
			//,exvol:0.0
		};

		$scope.getWeightType = [{
			Type: 'IMCO 5.1',
			text: 'IMCO 5.1'
		}, {
			Type: 'IMCO',
			text: 'IMCO'
		}, {
			Type: 'REEFER SURCHARGE',
			text: 'REEFER SURCHARGE'
		}];
		
		
		$scope.quotation.chargesDetails.push(table);
		var len = $scope.quotation.chargesDetails.length;
		var ln = len - 1;
		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
			console.log($scope.sectorList)
			$scope.cleardata('sector_id');
		}).error(function(data) {

		});
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(ln, 'handson', $scope.getWeightType, $scope.container);
				// hideActivePapersWeight(ln, 'handsonweight', $scope.getWeightType, $scope.container);
				$('#subValidToDate' + ln).datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$('#subValidToDate' + ln).on("dp.change", function(e) {
					var from = $('#subValidfrom' + ln).val();
					$scope.quotation.chargesDetails[ln].subValidTos = $("#subValidTo" + ln).val();
					var date = from.split("/");
					from = new Date(date[2], date[1] - 1, date[0]);
					var to = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid To greater then  Valid From");
						$('#subValidTo' + ln).val('');
						$scope.quotation.chargesDetails[ln].subValidTos = $("#subValidTo" + ln).val();
					}

				});
				$('#subValidfromDate' + ln).datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$('#subValidfromDate' + ln).on("dp.change", function(e) {
					var to = $('#subValidTo' + ln).val();
					$scope.quotation.chargesDetails[ln].subValidfroms = $("#subValidfrom" + ln).val();
					var date = to.split("/");
					to = new Date(date[2], date[1] - 1, date[0]);

					var from = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid From less then  Valid To");
						$('#subValidfrom' + ln).val('');
						$scope.quotation.chargesDetails[ln].subValidfroms = $("#subValidfrom" + ln).val();
					}

				});

			}
		}).error(function(data) {

		});

	};

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	/* $scope.generateSel = function(id) {
		 $("#" + id).multiselect({
			 maxHeight : 200,
			 includeSelectAllOption : true,
			 disableIfEmpty : true,
			 enableCaseInsensitiveFiltering : true,
			 onDropdownHide : function(event) {
 
			 }
		 });
	 }*/
	// $scope.generateSel('mloshortname_id');
	//$scope.generateSel('sector_id');

	$scope.save = function(quotationForm) {

		if (new validationService().checkFormValidity($scope.quotationForm)) {

			$scope.saveForm();
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.saveDraft = function(quotationForm) {

		var errMsg = '';
		if (new validationService().checkFormValidity($scope.quotationForm)) {

			if ($scope.quotation.voyage != undefined && $scope.quotation.voyage != '') {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.pol == null || row.pol == '') {
						errMsg += 'Please select POL on ' + parseInt(rowInd) + '!\n';
					}
					if (row.pod == null || row.pod == '') {
						errMsg += 'Please select POD on ' + parseInt(rowInd) + '!\n';
					}

					row.polIso = '';
					row.podIso = '';

				});
			} else {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.polIso == null || row.polIso == '') {
						errMsg += 'Please select POLISO on ' + parseInt(rowInd) + '!\n';
					}
					if (row.podIso == null || row.podIso == '') {
						errMsg += 'Please select PODISO on ' + parseInt(rowInd) + '!\n';
					}

					row.pol = '';
					row.pod = '';

				});
			}

			if ($scope.quotation.validFrom != undefined && $scope.quotation.validFrom != '' && $scope.quotation.validTill != undefined && $scope.quotation.validTill != '') {

			} else {
				if (($scope.quotation.voyage == undefined && $scope.quotation.voyage == '') || ($scope.quotation.sailingDate == undefined || $scope.quotation.sailingDate == '')) {
					errMsg += 'Please select either Valid From and Valid Till (or) the Voyage and the Sailing Date!';
				}
			}

			if (errMsg == '') {
				$scope.saveForm();
			} else {
				logger.logError(errMsg);
			}

		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.saveAs = function(quotationForm) {
		if (new validationService().checkFormValidity($scope.quotationForm)) {
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
		}
		if ($scope.quotation.dfAmount > 0) {
			$location.path("/deadFreightProvision/copy/" + $stateParams.quotationNo);
		} else {
			logger.logError("Total value of DF must be greater than 0");
		}
	};

	$scope.update = function(quotationForm) {

		var errMsg = '';
		if (new validationService().checkFormValidity($scope.quotationForm)) {

			if ($scope.quotation.voyage != undefined && $scope.quotation.voyage != '') {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.pol == null || row.pol == '') {
						errMsg += 'Please select POL on ' + parseInt(rowInd) + '!\n';
					}
					if (row.pod == null || row.pod == '') {
						errMsg += 'Please select POD on ' + parseInt(rowInd) + '!\n';
					}

					row.polIso = '';
					row.podIso = '';

				});
			} else {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.polIso == null || row.polIso == '') {
						errMsg += 'Please select POLISO on ' + parseInt(rowInd) + '!\n';
					}
					if (row.podIso == null || row.podIso == '') {
						errMsg += 'Please select PODISO on ' + parseInt(rowInd) + '!\n';
					}

					row.pol = '';
					row.pod = '';

				});
			}

			if ($scope.quotation.validFrom != undefined && $scope.quotation.validFrom != '' && $scope.quotation.validTill != undefined && $scope.quotation.validTill != '') {

			} else {
				if (($scope.quotation.voyage == undefined && $scope.quotation.voyage == '') || ($scope.quotation.sailingDate == undefined || $scope.quotation.sailingDate == '')) {
					errMsg += 'Please select either Valid From and Valid Till (or) the Voyage and the Sailing Date!';
				}
			}

			if (errMsg == '') {
				$scope.updateForm();
			} else {
				logger.logError(errMsg);
			}

		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.apporovejv = function(refid) {

		if (new validationService().checkFormValidity($scope.quotationForm)) {
			$scope.apporovejv(refid);
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.updateAppr = function(quotationForm) {

		var errMsg = '';
		if (new validationService().checkFormValidity($scope.quotationForm)) {

			if ($scope.quotation.voyage != undefined && $scope.quotation.voyage != '') {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.pol == null || row.pol == '') {
						errMsg += 'Please select POL on ' + parseInt(rowInd) + '!\n';
					}
					if (row.pod == null || row.pod == '') {
						errMsg += 'Please select POD on ' + parseInt(rowInd) + '!\n';
					}

					row.polIso = '';
					row.podIso = '';

				});
			} else {
				errMsg += 'Please select Voyage as it is mandatory to create a DF Quote!';
			}

			if ($scope.quotation.validFrom == undefined || $scope.quotation.validFrom == '' || $scope.quotation.validTill == undefined || $scope.quotation.validTill == '') {
					errMsg += 'Please select Valid From and Valid Till!';	
			}

			if (errMsg == '') {
				$scope.generateQuote($scope.quotation);
			} else {
				logger.logError(errMsg);
			}

		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};
	

	$scope.generateQuote = function(quotation) {
			
		 $scope.quotationApp = {
        dfRate : $scope.quotation.dfRate,
        dfTeus : $scope.quotation.dfTeus,
        mtRate : 0.0,
        mtTeus : 0.0,
        ptrTeus: 0.0,
        dfWeight : 0.0,
        dfAmount : $scope.quotation.dfAmount,
        remarks : '',
        operatorCode : '',
        customer : $scope.quotation.customer,
        payerCode : $scope.quotation.payerCode,
        currency : $scope.quotation.currency,
        dftype : $scope.quotation.dftype,
        baf : '',
        bafDetails : '',
        sailingDate : $scope.quotation.sailingDate,
        type : $scope.quotation.type,
        option : $scope.quotation.option,
        oldDate : '',
        oldPol : '',
        podhdr : [],
        polhdr : [],
        files:[],
        service: $scope.quotation.service,
        voyage : $scope.quotation.voyage,
        vesselId : $scope.quotation.vesselId,
        pol : $scope.quotation.sport,
        operatorCode : $scope.quotation.operatorCode,
        chargesDetails : []
    }
		
		$scope.quotationApp.oldQuotationNo = $scope.id;
		var quotation = $scope.quotationApp;

		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			
			var table = {
				handson: gtJSON,
				pol: row.pol,
				pod: row.pod,
				subValidfroms: $scope.quotation.validFrom,
				subValidTos: $scope.quotation.validTill,
				sector: $scope.quotation.service,
				dftues: row.dfptw,
				premarks : ''
			};
			
		$scope.quotationApp.chargesDetails.push(table);
		});

		if (quotation.customer != '' || quotation.operatorCode != '') {
			
			$http.post('app/deadFreightQuotation/saveQuotation', $scope.quotationApp).success(function(data) {
				if (data.success == true) {

				/*	if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {

							var quotationNo = data.lQuotationBean[0].quotationNo;

							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotationNo", quotationNo);

							$.ajax({
								type: "POST",
								url: "app/deadFreightQuotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									$state.reload();
								}
							});
						});

					}*/

					logger.logSuccess("Data Save Successfully");
					$location.path('/deadFreightQuotation/view/' + data.lQuotationBean[0].quotationNo);

				} else {
					logger.logError(data.message);
				}
				console.log(data)

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(" Please select either Party Or Slot Operator field");

		}
	}

	
	$scope.apporovejv = function(refid) {

		var quotation = $scope.quotation;
		$scope.quotation.quotationNo = $stateParams.quotationNo;
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			/*var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;*/

		});

		$scope.quotation.quotjv = refid;
		if (quotation.quotjv == 'CA' && quotation.voayge == 'CA') {
			if (quotation.voayge != null && quotation.voayge != '') {
				$http.post('app/deadFreightProvision/approveJv', $scope.quotation).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("DF quote Save Successfully...!");
						$state.go('app.salesmarketing.deadfreight.deadFreightProvision');
					} else {
						logger.logError("DF quote not generated...!");

					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			}
			else {
				logger.logError("voyage is empty DF quote created. ");
			}
		} else {

			if (quotation.voyage != null && quotation.voyage != '') {
				$scope.quotation.isDraft = 'N';
				$http.post('app/deadFreightProvision/approveJv', $scope.quotation).success(function(data) {
					if (data.success == true) {
						logger.logSuccess("DF quote Save Successfully...!");
						$state.go('app.salesmarketing.deadfreight.deadFreightProvision');

					} else {
						logger.logError("DF quote not generated...!");
					}
				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});
			} else {
				logger.logError("Please Select Voyage For Creating DF Quote");
			}

		}
	}

	$scope.functiondata = function() {
		$scope.id = $stateParams.quotationNo;
		if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
			$scope.editdata();
			$scope.edit = true;
		} else {
			$scope.edit = false;
			$scope.dropdownvalue();
		}
	}
	$scope.functiondata();
	
	$scope.saveForm = function() {
		// $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		//$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		$scope.quotation.oldQuotationNo = $stateParams.quotationNo;
		var quotation = $scope.quotation;

		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			/* var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			 var gtJSONweight = JSON.parse(gtdataweight);
			 row.handsonweight = gtJSONweight;*/

		});

		if (quotation.customer != '' || quotation.operatorCode != '') {
			console.log($scope.quotation);
			$scope.quotation.isDraft = 'Y';
			$http.post('app/deadFreightProvision/saveQuotation', $scope.quotation).success(function(data) {
				if (data.success == true) {

					if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {

							var quotationNo = data.lQuotationBean[0].quotationNo;

							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotationNo", quotationNo);

							$.ajax({
								type: "POST",
								url: "app/deadFreightQuotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									$state.reload();
								}
							});
						});

					}

					logger.logSuccess("Data Save Successfully");
					$location.path('/deadFreightProvision/view/' + data.lQuotationBean[0].quotationNo);

				} else {
					logger.logError(data.message);
					// $scope.quotationdata.customer = $scope.quotationdata.customer.split(",");
					// $scope.quotationdata.service = $scope.quotationdata.service.split(",");
				}
				console.log(data)

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(" Please select either Party Or Slot Operator field");

		}

	}
	
	var frmData = new FormData();
	var filepaths;
	var dataFiles;
	
	$scope.updateForm = function(quotationForm, quotation) {
		var quotation = $scope.quotation;
		//$scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		/// $scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			/*var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;*/

		});

		$scope.quotation.quotationNo = $stateParams.quotationNo;
		console.log($scope.quotation);
		if (quotation.customer != '' || quotation.operatorCode != '') {
			$http.post('app/deadFreightProvision/updateQuotation', $scope.quotation).success(function(data) {

				console.log(data)
				if (data.success == false) {

					logger.logError(data.message);

				} else {

					if ($scope.files.length > 0) {
						async function uploadFiles() {
							for (var i = 0; i < $scope.files.length; i++) {
								var quotationNo = $scope.quotation.quotationNo;
								var dataFiles, filepaths;

								if ($scope.files[i].name != null) {
									dataFiles = $scope.files[i];
									filepaths = (i < $scope.quotation.files.length) ? $scope.quotation.files[i].filename : '';
								} else {
									dataFiles = $scope.files[i];
									filepaths = $scope.quotation.files[i].filename;
								}

								frmData.append("file", dataFiles);
								frmData.append("quotationNo", quotationNo);
								frmData.append("titlePath", filepaths);

								// Wrap AJAX call inside a promise
								await new Promise(function(resolve, reject) {
									$.ajax({
										type: "POST",
										url: "app/deadFreightQuotation/updateuploadfile",
										data: frmData,
										contentType: false,
										processData: false,
										success: function(result) {
											resolve(); // Resolve the promise if AJAX call is successful
										},
										error: function(xhr, status, error) {
											reject(error); // Reject the promise if AJAX call fails
										}
									});
								});
							}
						}

						// Call the async function to upload files
						uploadFiles()
							.then(function() {
								logger.logSuccess("Data Updated Successfully");
								$location.path('/deadFreightProvision/view/' + data.lQuotationBean[0].quotationNo);
							})
							.catch(function(error) {
								console.error("Error occurred during file upload:", error);
							});
					}


					/*angular.forEach($scope.files, function(files, index) {

						var quotationNo = data.lQuotationBean[0].quotationNo;

						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("quotationNo", quotationNo);

						$.ajax({
							type : "POST",
							url : "app/deadFreightQuotation/saveuploadfile",
							data : frmData,
							contentType : false,
							processData : false,
							success : function(result) {
								$state.reload();
							}
						});
					});
				    
				}*/

				$location.path('/deadFreightProvision/view/' + data.lQuotationBean[0].quotationNo);

				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(" Please select either Party Or Slot Operator field");

		}
	}

	function hideActivePapers(index, handsontable, data, container) {

		var hot = $("#handson" + index).handsontable({
			data: data,
			fillHandle: false,
			height: 150,
			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40"],
			colWidths: [300, 80, 80,80, 80],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": false
			},{
				"data": "D20",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "D40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": false
			}],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];

					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];

					if (columnHeader == 'Type') {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
								if (handsondata == changes[i][3]) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						//$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					/*if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 1, value/2 , 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}*/

				}

			}

		});

	}

	//handsontable for weight

	/* function hideActivePapersWeight(index, handsontable, data, container) {
 
		 var hot = $("#handsonweight" + index).handsontable({
			 data : data,
			 fillHandle : false,
 
			 minSpareRows : 1,
			 colHeaders : [ "TYPE", "Rate" ],
			 colWidths : [ 300, 80 ],
			 columns : [ {
 
				 "data" : "Type",
				 "type" : 'autocomplete',
				 "source" : $scope.getWeightType,
				 "strict" : false
			 }, {
				 "data" : "weight",
				 "format" : "0.00",
				 "type" : "numeric",
				 "default" : 0.0
			 } ],
			 autoWrapRow : true,
			 contextMenu : true,
 
			 afterChange : function(changes, source) {
 
				 if (source === 'convert')
					 return;
 
				 var r, g, b, hex, i = 0, len, value;
				 if (changes != null) {
 
					 value = changes[i][3];
 
					 console.log(i);
					 var columnHeader = changes[i][1];
					 var rownum = changes[i][0];
 
					 if (columnHeader == 'Type') {
 
						 if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							 $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							 return;
						 }
						 if (changes[i][3] != changes[i][2]) {
							 var data = $("#" + handsontable + "" + index).handsontable('getData');
 
							 var vaild = false;
							 angular.forEach($scope.getWeightType, function(handsondata, index) {
								 if (handsondata == changes[i][3]) {
									 vaild = true;
								 }
							 });
 
							 if (!vaild) {
								 $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
 
								 logger.logError(changes[i][3] + " Type not present in system");
								 return;
							 }
							 var evaild = true;
							 angular.forEach(data, function(handsondata, index) {
								 if (index != rownum) {
									 if (handsondata.Type == changes[i][3]) {
										 evaild = false;
									 }
								 }
 
							 });
 
							 if (!evaild) {
								 $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
 
								 logger.logError(changes[i][3] + " Already exists");
								 return;
							 }
 
							 for (var i = 1; i <= 6; i++) {
								 $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							 }
						 }
 
					 }
 
				 }
 
			 }
 
		 });
 
	 }*/

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.quotation.chargesDetails = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/deadFreightProvision/list");

	};

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];

	$scope.quotation.files = [];
	$scope.adduploadfiles = function() {
		debugger
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.quotation.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + "same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});

						}, 1000);
					}
				}
			});

		}

	}

	$scope.deleteuploadfiles = function(filename) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.delete1 = [];
		$scope.add1 = [];

		$scope.tempfiles = $scope.quotation.files;

		for (var i = 0; i < $scope.tempfiles.length; i++) {
			if (filename == $scope.tempfiles[i].filename) {

				$scope.delete1.push($scope.tempfiles[i]);
				$scope.delete1 = [];

			} else {

				$scope.add1.push($scope.tempfiles[i]);

			}
			$scope.quotation.files = $scope.delete1;
			$scope.quotation.files = $scope.add1;

		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.downloadNewFile = function(id) {
		$("#tbnewExport" + id).bind('click', function() {
			// alert('clicked');

		});
		$("#tbnewExport" + id).simulateClick('click');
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

app.controller('DeadFreightProvisionCopyCtrl', function($scope, $stateParams, validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService) {
	$scope.quotation = {
		dfRate: 0.0,
		dfTeus: 0.0,
		mtRate: 0.0,
		mtTeus: 0.0,
		dfWeight: 0.0,
		dfAmount: 0.0,
		remarks: '',
		operatorCode: '',
		customer: '',
		currency: 'USD',
		dftype: '',
		baf: '',
		bafDetails: '',
		sailingDate: '',
		validTill: '',
		validFrom: '',
		payerCode: '',
		type: '',
		option: '',
		dfinvoice: '1',
		oldDate: '',
		oldPol: '',
		podhdr: [],
		polhdr: [],
		files: [],
		vesselId: '',
		sport: '',
		chargesDetails: [{
			sector: '',
			voyage: '',
			pol: '',
			pod: '',
			polIso: '',
			podIso: '',
			dfRate: '',
			dfteus: '',
			dfptw: '',
			alloctw: '',
			ldnRate: '',
			mtyRate: '',
			sizeFlag: false
		}]
	}


	$scope.disableIfEmpty = false;
	
	$scope.slotOperatorList = [];
	$scope.customerList = [];
	$scope.TypeList = [{
		id: '1',
		text: 'BUY'
	}, {
		id: '2',
		text: 'SELL'
	}, {
		id: '3',
		text: 'BOX'
	}];
	$scope.DFtypeList = [{
		id: '1',
		text: 'JV with slot operator'
	}, {
		id: '2',
		text: 'MARSALINER with slot operator'
	}, {
		id: '3',
		text: 'DF with MARSALINER'
	}, {
		id: '4',
		text: 'DF with JV'
	}];
	$scope.contractList = [{
		id: '1',
		text: 'ROB'
	}, {
		id: '2',
		text: 'Legwise'
	}];
	$scope.invoiceList = [{
		id: '1',
		text: 'Voyage Start'
	}, {
		id: '2',
		text: 'Voyage closing'
	}];



	$scope.BAFList = [{
		id: '1',
		text: 'YES'
	}, {
		id: '2',
		text: 'NO'
	}];

	$scope.getWeightType = [{
		Type: 'IMCO 5.1',
		text: 'IMCO 5.1'
	}, {
		Type: 'IMCO',
		text: 'IMCO'
	}, {
		Type: 'REEFER SURCHARGE',
		text: 'REEFER SURCHARGE'
	}];

	$http.get('app/TransQuot/getVessel').success(function(datas) {
		$scope.vesselList = datas;
	})
	$scope.currencyList = [];
	var currList = {};
	currList["id"] = "USD";
	currList["text"] = "USD";
	$scope.currencyList.push(currList);
	currList = {};
	currList["id"] = "EUR";
	currList["text"] = "EUR";

	$scope.currencyList.push(currList);

	$scope.$watch('quotation.type', function(newValue, oldValue) {

		$scope.payerList = [];
		
		if (newValue == '3') {
			$scope.customerList = [{
				id: 'CBOX0002',
				text: 'Box'
			}];
			return;
		}
		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/cust&supplier?type=' + newValue).success(function(datas) {
				$scope.customerList = datas.customerList;
				//$scope.cleardata('mloshortname_id');
			});
		}

	});

	$scope.$watch('quotation.service', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			$http.get('app/commonUtility/getSectorBasedVesselList?service=' + newValue).success(function(datas) {
				$scope.vesselList = datas;
			});

		} else {
			$scope.vesselList = [];
			$scope.quotation.vesselId = '';
		}
	})

	$scope.$watch('quotation.vesselId', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				$scope.voyageList = datas;
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}
	})

	$http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
		$scope.portIsoList = datas;

	});

	$scope.$watch('quotation.service', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightProvision/getportByService?service=' + newValue).success(function(datas) {
				//$scope.disableIfEmpty = false;
				$scope.portIsoList = datas;
			}).error(function(data) {
			});
		}
	});

	$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByVoyage?voyageId=' + newValue).success(function(datas) {
				$scope.disableIfEmpty = true;
				$scope.polList = datas.portList;

			}).error(function(data) {
			});

		} else {

			$http.get('app/deadFreightProvision/getportByService?service=' + $scope.quotation.service).success(function(datas) {
				$scope.disableIfEmpty = false;
				$scope.portIsoList = datas;
			}).error(function(data) {
			});

		}


	});

	$scope.$watch('quotation.customer', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			/* var val = $scope.checkundefined(newValue) ? '' : newValue.join("','");
			 var url = 'app/deadFreightQuotation/getPayerList?customer=' + val;
			 $http.get(url).success(function(datas) {
			  $scope.payerList = datas.payerList;
			 });*/
			 if(newValue == 'CBOX0002') {
				 $scope.payerList = [
				 		{
					 		id : 'P03243',
					 		text: 'XPF - DXB - X-PRESS FEEDERS'
				 		}, {
					 		id : 'P03200',
					 		text: 'BTL - SIN - BENGAL TIGER LINE PTE LTD'
				 		}];
				 return;
			 }
			$http.get('app/deadFreightQuotation/getPayerList?customer=' + newValue).success(function(datas) {
				$scope.payerList = datas.payerList;
			}).error(function(data) {
			});
		}

	});

	
	$scope.$watch('quotation.sport', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/getSailDateWithPol?pol=' + newValue + '&voyage=' + $scope.quotation.voyage).success(function(datas) {
				$scope.quotation.sailingDate = datas.sailingDate;
			}).error(function(data) {
			});
		}

	});

	$http.get('app/deadFreightQuotation/slotOperator').success(function(datas) {
		$scope.slotOperatorList = datas.lQuotationBean;
		//$scope.customerList = datas.customerList;
	});

	$http.get('app/deadFreightQuotation/getpolhdr').success(function(datas) {

		console.log(datas);
		$scope.polhdrList = datas.polList;

		$timeout(function() { // You might need this timeout to be sure its run after DOM render.                
			$("#pol").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					var id = "";
					if ($scope.quotation.polhdr.length > 0) {
						angular.forEach($scope.quotation.polhdr, function(item, key) {
							if (id == "") {
								id = item;
							} else {
								id += "," + item;
							}
							//$scope.quotation.polhdr = id;
						});
					} else {
						//$scope.quotation.polhdr = '';
					}
				}
			});
			$("#pol").parent().find('.btn-group').addClass('p-l-15');
		}, 2, false);

	});

	$http.get('app/deadFreightQuotation/getpodhdr').success(function(datas) {
		console.log(datas);
		$scope.podhdrList = datas.podList;

		$timeout(function() { // You might need this timeout to be sure its run after DOM render.                
			$("#pod").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					var id = "";
					if ($scope.quotation.podhdr.length > 0) {
						angular.forEach($scope.quotation.podhdr, function(item, key) {
							if (id == "") {
								id = item;
							} else {
								id += "," + item;
							}
							//$scope.quotation.podhdr = id;
						});
					} else {
						//$scope.quotation.podhdr = '';
					}
				}
			});
			$("#pod").parent().find('.btn-group').addClass('p-l-15');
		}, 2, false);

	});

	$scope.$watch('quotation.podhdr', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			if ($scope.quotation.polhdr == newValue) {
				$scope.quotation.podhdr = '';
				logger.logError("Please select different POL and POD");
			} else {

			}
		}

	});

	$scope.doubleshowTable = function(index, row) {
		var n = $("#handsondiv" + index).css("display");
		if (n == 'none') {
			$("#handsondiv" + index).css("display", "block");
			$scope.addindex = index;
		} else if (n == 'block') {
			$("#handsondiv" + index).css("display", "none");
		}
	}

	/*  $scope.copyQuot = function(index, row) {
		  var idx = index - 1;
		  $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
	  }
  */
	$scope.copyQuot = function(index, row, chargesDetails) {

		angular.forEach(chargesDetails, function(obj, cindex) {
			var check = obj.select;
			console.log(cindex);
			if (check != undefined && check != "" && check != false) {
				$("#handson" + index).handsontable("loadData", angular.copy($("#handson" + cindex).handsontable("getData")));
				//$("#handsonswap" + index).handsontable("loadData", angular.copy($("#handsonswap" + cindex).handsontable("getData")));
			} else {
				//logger.logError("Please select the sector for which the Voyage is going to be added!");
			}

		});
	}

	$scope.teusChange = function(dfteus) {

		$scope.quotation.dfAmount = parseFloat((isNaN(parseFloat($scope.quotation.dfRate)) ? 0 : $scope.quotation.dfRate) * (isNaN(parseFloat(dfteus)) ? 0 : dfteus)).toFixed(2);
	}
	$scope.rateChange = function(dfrate) {

		$scope.quotation.dfAmount = parseFloat((isNaN(parseFloat($scope.quotation.dfTeus)) ? 0 : $scope.quotation.dfTeus) * (isNaN(parseFloat(dfrate)) ? 0 : dfrate)).toFixed(2);
	}

	// Datepicker
	$('#dfFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	$('#dfToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})

	$("#dfFromDate").on("dp.change", function(e) {
		$scope.quotation.dfFrom = $('#dfFrom').val();
	});

	$("#dfToDate").on("dp.change", function(e) {
		$scope.quotation.dfTo = $('#dfTo').val();
	});

	$scope.sectorList = [];
	var bean = [];

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
		console.log($scope.sectorList)
		$scope.cleardata('sector_id');
	}).error(function(data) {

	});

	$scope.editdata = function() {
		$scope.edit = true;

		$http.post('app/deadFreightProvision/editQuotationDetails', $scope.id).success(function(datas) {
			$scope.quotationdata = datas.lQuotationBean[0];

			$scope.filePathdata = datas.lQuotationBean[0].filePath;
			
			if($scope.quotationdata.voyage == undefined || $scope.quotationdata.voyage == ''){
				$scope.disableIfEmpty = false;
			}else{
				$scope.disableIfEmpty = true;
			}
			
			$scope.quotation = {
				dfRate: $scope.quotationdata.dfRate,
				remarks: $scope.quotationdata.remarks,
				dfTeus: $scope.quotationdata.dfTeus,
				dfptw: $scope.quotationdata.dfptw,
				mtRate: $scope.quotationdata.mtRate,
				mtTeus: $scope.quotationdata.mtTeus,
				dfAmount: $scope.quotationdata.dfAmount,
				operatorCode: $scope.quotationdata.operatorCode,
				customer: $scope.quotationdata.customer,
				dftype: $scope.quotationdata.dftype,
				baf: $scope.quotationdata.baf,
				bafDetails: $scope.quotationdata.bafDetails,
				type: $scope.quotationdata.dftype,
				option: $scope.quotationdata.option,
				dfWeight: $scope.quotationdata.dfWeight,
				service: $scope.quotationdata.service,
				dfinvoice: $scope.quotationdata.dfinvoice,
				payerCode: $scope.quotationdata.payerCode,
				currency: $scope.quotationdata.currency,
				vesselId: $scope.quotationdata.vesselId,
				voyage: $scope.quotationdata.voyage,
				sailingDate: $scope.quotationdata.sailingDate,
				validFrom: $scope.quotationdata.validFrom,
				validTill: $scope.quotationdata.validTill,
				oldPol: $scope.quotationdata.chargesDetails[0].pol,
				oldDate: $scope.quotationdata.sailingDate,
				pol: $scope.quotationdata.pol,
				autoInvoice: $scope.quotationdata.autoInvoice,
				isDraft: $scope.quotationdata.isDraft,
				sport: $scope.quotationdata.sport,
				chargesDetails: []
			}

			angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {
				var table = {};
				//var arr = row.sectorCode.split(",");

				if (row.validFrom == '01/01/0001') {
					row.validFrom = '';
				}

				if (row.validTill == '01/01/0001') {
					row.validTill = '';
				}

				table = {
					pol: row.pol,
					pod: row.pod,
					voyage: row.voyage,
					polIso: row.polIso,
					podIso: row.podIso,
					//payerCode : row.payername,
					//payercode:row.payerCode,
					dfteus: row.dfTeus,
					dfptw: row.dfptw,
					alloctw: row.alloctw,
					ldnRate: row.ldnRate,
					mtyRate: row.mtyRate,
					dfRate: row.dfRate,
					subValidfroms: row.validFrom,
					subValidTos: row.validTill,
					sizeFlag: true,
					premarks: row.premarks
					//exvol:row.exvol
				};
				console.log(table);
				$scope.quotation.chargesDetails.push(table);

			});

			$http.get('app/deadFreightQuotation/handsonData').success(function(datas) {
				if (datas.success == true) {
					var data = datas.ldata;
					$scope.surcharge = data[0].surchargeDefault;
					$scope.surchargesData = data[0].surchargeDefault;
					$scope.defaultdata = angular.copy($scope.surchargesData);
					$scope.container = data[0].container;
					$scope.getSurchargeNOTDefault = data[0].surcharge;

					angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {

						hideActivePapers(index, 'handson', row.handson, $scope.container);
						//hideActivePapersWeight(index, 'handsonweight', row.handsonweight, $scope.container);

						$('#subValidToDate' + index).datetimepicker({
							format: 'DD/MM/YYYY',
							pickTime: false
						})
						$("#subValidToDate" + index).on("dp.change", function(e) {
							var from = $("#subValidfrom" + index).val();
							$scope.quotation.chargesDetails[index].subValidTos = $("#subValidTo" + index).val();
							var date = from.split("/");
							from = new Date(date[2], date[1] - 1, date[0]);
							var to = e.date._d;
							if (to < from) {
								logger.logError("Please Select Valid To greater then  Valid From");
								$("#subValidTo" + index).val('');
								$scope.quotation.chargesDetails[index].subValidTos = $("#subValidTo" + index).val();
							}

						});
						$('#subValidfromDate' + index).datetimepicker({
							format: 'DD/MM/YYYY',
							pickTime: false
						})
						$("#subValidfromDate" + index).on("dp.change", function(e) {
							var to = $("#subValidTo" + index).val();
							$scope.quotation.chargesDetails[index].subValidfroms = $("#subValidfrom" + index).val();
							var date = to.split("/");
							to = new Date(date[2], date[1] - 1, date[0]);

							var from = e.date._d;
							if (to < from) {
								logger.logError("Please Select Valid From less then  Valid To");
								$("#subValidfrom" + index).val('');
								$scope.quotation.chargesDetails[index].subValidfroms = $("#subValidfrom" + index).val();
							}

						});

					});

				}
			}).error(function(data) {

			});

			angular.forEach(datas.lQuotationBean[0].lBean, function(value, index) {

				var dummy = value.fileName;

				$scope.files.push(dummy);

			});
			$scope.quotation.files = [];
			for (var i = 0; i < $scope.files.length; i++) {
				var subString = "/";
				if ($scope.files[i].indexOf(subString) !== -1) {

					if ($scope.files[i].indexOf(subString) !== -1) {
						var val = $scope.files[i].split("/");
						var value = val[6];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					} else {
						var val = $scope.files[i].split("\\");
						value = val[6];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					}
				} else {

					if ($scope.files[i].indexOf(subString) !== -1) {
						var val = $scope.files[i].split("/");
						var value = val[0];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					} else {
						var val = $scope.files[i].split("\\");
						value = val[0];
						$scope.quotation.files.push({
							filename: value,
							filepath: $scope.filePathdata,
							quotation: $scope.id
						});
					}
				}

			}
			//$scope.quotation.files = dum;
			bean.push($scope.quotation.files);

			$scope.quotation.polhdr = datas.lQuotationBean[0].polhdr;
			$scope.quotation.podhdr = datas.lQuotationBean[0].podhdr;
			console.log($scope.quotation);

			$("#pol").multiselect('destroy');
			$timeout(function() { // You might need this timeout to be sure its run after DOM render.
				$("#pol").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						var id = "";
						if ($scope.quotation.polhdr.length > 0) {
							angular.forEach($scope.quotation.polhdr, function(item, key) {
								if (id == "") {
									id = item;
								} else {
									id += "," + item;
								}
								//$scope.quotation.polhdr = id;
							});
						} else {
							//$scope.quotation.polhdr = '';
						}
					}
				});
				$("#pol").parent().find('.btn-group').addClass('p-l-15');
			}, 2, false);

			$("#pod").multiselect('destroy');
			$timeout(function() { // You might need this timeout to be sure its run after DOM render.
				$("#pod").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						var id = "";
						if ($scope.quotation.podhdr.length > 0) {
							angular.forEach($scope.quotation.podhdr, function(item, key) {
								if (id == "") {
									id = item;
								} else {
									id += "," + item;
								}
								//$scope.quotation.podhdr = id;
							});
						} else {
							//$scope.quotation.podhdr = '';
						}
					}
				});
				$("#pol").parent().find('.btn-group').addClass('p-l-15');
			}, 2, false);

		}).error(function(data) {

		});
	}

	$scope.getOptionId = function(option) {
		return option.id;
	};

	$scope.dropdownvalue = function() {
		$scope.edit = false;
		$scope.quotation = {

			dfRate: 0.0,
			dfTeus: 0.0,
			mtRate: 0.0,
			mtTeus: 0.0,
			dfWeight: 0.0,
			dfAmount: 0.0,
			remarks: '',
			operatorCode: '',
			currency: '',
			customer: '',
			dftype: '',
			baf: '',
			bafDetails: '',
			type: '',
			option: '',
			files: [],
			chargesDetails: [{
				sector: '',
				pol: '',
				pod: '',
				polIso: '',
				podIso: '',
				dfptw: '',
				portList: [],
				premarks: '',
				alloctw: '',
				ldnRate: '',
				mtyRate: '',
				sizeFlag: false
				//,exvol:0.0
			}]
		}

		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(0, 'handson', $scope.getWeightType, $scope.container);
				//hideActivePapersWeight(0, 'handsonweight', $scope.getWeightType, $scope.container);


				$('#subValidToDate0').datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$("#subValidToDate0").on("dp.change", function(e) {
					var from = $("#subValidfrom0").val();
					$scope.quotation.chargesDetails[0].subValidTos = $("#subValidTo0").val();
					var date = from.split("/");
					from = new Date(date[2], date[1] - 1, date[0]);
					var to = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid To greater then  Valid From");
						$("#subValidTo0").val('')

						$scope.quotation.chargesDetails[0].subValidTos = $("#subValidTo0").val();
					}

				});
				$('#subValidfromDate0').datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$("#subValidfromDate0").on("dp.change", function(e) {
					$scope.quotation.chargesDetails[0].subValidfroms = $("#subValidfrom0").val();
					var to = $("#subValidTo0").val();
					var date = to.split("/");
					to = new Date(date[2], date[1] - 1, date[0]);

					var from = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid From less then  Valid To");
						$("#subValidfrom0").val('');
						$scope.quotation.chargesDetails[0].subValidfroms = $("#subValidfrom0").val();
					}

				});

			}
		}).error(function(data) {

		});

		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
			console.log($scope.sectorList)
			//                $scope.cleardata('sector_id');
		}).error(function(data) {

		});

	}

	$scope.addRow = function(tables) {

		var table = {
			select: '',
			sector: '',
			pol: '',
			pod: '',
			polIso: '',
			podIso: '',
			portList: [],
			premarks: '',
			alloctw: '',
			ldnRate: '',
			mtyRate: '',
			sizeFlag: false
			//,exvol:0.0
		};

		$scope.getWeightType = [{
			Type: 'IMCO 5.1',
			text: 'IMCO 5.1'
		}, {
			Type: 'IMCO',
			text: 'IMCO'
		}, {
			Type: 'REEFER SURCHARGE',
			text: 'REEFER SURCHARGE'
		}];
		$scope.quotation.chargesDetails.push(table);
		var len = $scope.quotation.chargesDetails.length;
		var ln = len - 1;
		$http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
			console.log($scope.sectorList)
			//                $scope.cleardata('sector_id');
		}).error(function(data) {

		});
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(ln, 'handson', $scope.getWeightType, $scope.container);
				//hideActivePapersWeight(ln, 'handsonweight', $scope.getWeightType, $scope.container);
				$('#subValidToDate' + ln).datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$('#subValidToDate' + ln).on("dp.change", function(e) {
					var from = $('#subValidfrom' + ln).val();
					$scope.quotation.chargesDetails[ln].subValidTos = $("#subValidTo" + ln).val();
					var date = from.split("/");
					from = new Date(date[2], date[1] - 1, date[0]);
					var to = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid To greater then  Valid From");
						$('#subValidTo' + ln).val('');
						$scope.quotation.chargesDetails[ln].subValidTos = $("#subValidTo" + ln).val();
					}

				});
				$('#subValidfromDate' + ln).datetimepicker({
					format: 'DD/MM/YYYY',
					pickTime: false
				})
				$('#subValidfromDate' + ln).on("dp.change", function(e) {
					var to = $('#subValidTo' + ln).val();
					$scope.quotation.chargesDetails[ln].subValidfroms = $("#subValidfrom" + ln).val();
					var date = to.split("/");
					to = new Date(date[2], date[1] - 1, date[0]);

					var from = e.date._d;
					if (to < from) {
						logger.logError("Please Select Valid From less then  Valid To");
						$('#subValidfrom' + ln).val('');
						$scope.quotation.chargesDetails[ln].subValidfroms = $("#subValidfrom" + ln).val();
					}

				});

			}
		}).error(function(data) {

		});

	};

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}



	$scope.save = function(quotationForm) {
		$scope.quotation.isDraft = 'N';
		if (new validationService().checkFormValidity($scope.quotationForm)) {
			$scope.saveForm();
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.saveDraft = function(quotationForm) {

		var errMsg = '';
		if (new validationService().checkFormValidity($scope.quotationForm)) {

			if ($scope.quotation.voyage != undefined && $scope.quotation.voyage != '') {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.pol == null || row.pol == '') {
						errMsg += 'Please select POL on ' + parseInt(rowInd) + '!\n';
					}
					if (row.pod == null || row.pod == '') {
						errMsg += 'Please select POD on ' + parseInt(rowInd) + '!\n';
					}

					row.polIso = '';
					row.podIso = '';

				});
			} else {
				angular.forEach($scope.quotation.chargesDetails, function(row, ind) {
					var rowInd = ind + 1;
					if (row.polIso == null || row.polIso == '') {
						errMsg += 'Please select POLISO on ' + parseInt(rowInd) + '!\n';
					}
					if (row.podIso == null || row.podIso == '') {
						errMsg += 'Please select PODISO on ' + parseInt(rowInd) + '!\n';
					}

					row.pol = '';
					row.pod = '';

				});
			}

			if ($scope.quotation.validFrom != undefined && $scope.quotation.validFrom != '' && $scope.quotation.validTill != undefined && $scope.quotation.validTill != '') {

			} else {
				if (($scope.quotation.voyage == undefined && $scope.quotation.voyage == '') || ($scope.quotation.sailingDate == undefined || $scope.quotation.sailingDate == '')) {
					errMsg += 'Please select either Valid From and Valid Till (or) the Voyage and the Sailing Date!';
				}
			}

			if (errMsg == '') {
				$scope.saveForm();
			} else {
				logger.logError(errMsg);
			}

		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.update = function(quotationForm) {

		if (new validationService().checkFormValidity($scope.quotationForm)) {
			$scope.updateForm();
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');

		}
	};

	$scope.functiondata = function() {
		$scope.id = $stateParams.quotationNo;
		if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
			$scope.editdata();
			//              $scope.edit=true;
		} else {
			$scope.edit = false;
			$scope.dropdownvalue();
		}
	}
	$scope.functiondata();

	$scope.saveForm = function() {
		/*   if(Array.isArray($scope.quotation.service)==true){
			   $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		   }
		   
		   if(Array.isArray($scope.quotation.customer)==true){
			   $scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		   } */

		$scope.quotation.oldQuotationNo = $stateParams.quotationNo;
		var quotation = $scope.quotation;

		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			/*var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;*/

		});

		if (quotation.customer != '' || quotation.operatorCode != '') {
			console.log($scope.quotation);
			$scope.quotation.isDraft = 'Y';
			$http.post('app/deadFreightProvision/saveQuotation', $scope.quotation).success(function(data) {
				if (data.success == true) {

					if ($scope.files.length > 0) {

						angular.forEach($scope.files, function(files, index) {

							var quotationNo = data.lQuotationBean[0].quotationNo;

							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotationNo", quotationNo);

							$.ajax({
								type: "POST",
								url: "app/deadFreightQuotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									//$state.reload();
								}
							});
						});

					}

					logger.logSuccess("Data Save Successfully");
					$location.path('/deadFreightProvision/view/' + data.lQuotationBean[0].quotationNo);

				} else {
					logger.logError(data.message);
					// $scope.quotationdata.customer = $scope.quotationdata.customer.split(",");
					// $scope.quotationdata.service = $scope.quotationdata.service.split(",");
				}
				console.log(data)

			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(" Please select either Party Or Slot Operator field");

		}

	}
	var frmData = new FormData();
	var filepaths;
	var dataFiles;
	$scope.updateForm = function(quotationForm, quotation) {
		var quotation = $scope.quotation;
		$scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			//var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			//var gtJSONweight = JSON.parse(gtdataweight);
			//row.handsonweight = gtJSONweight;

		});

		$scope.quotation.quotationNo = $stateParams.quotationNo;
		console.log($scope.quotation);
		if (quotation.customer != '' || quotation.operatorCode != '') {
			$http.post('app/deadFreightProvision/updateQuotation', $scope.quotation).success(function(data) {

				console.log(data)
				if (data.success == true) {

					if ($scope.files.length > 0) {



						for (var i = 0; i < $scope.files.length; i++) {
							var quotationNo = $scope.quotation.quotationNo;
							if ($scope.files[i].name != null) {
								
								dataFiles = $scope.files[i];
								if(i<$scope.quotation.files.length){
								filepaths = $scope.quotation.files[i].filename;
								}else{
									filepaths = '';
								}
								frmData.append("file", dataFiles);
								frmData.append("quotationNo", quotationNo);
								frmData.append("titlePath", filepaths);
								
							} else {
								
								dataFiles = $scope.files[i];
								filepaths = $scope.quotation.files[i];
								
								frmData.append("file", dataFiles);
								frmData.append("titlePath", filepaths);
								frmData.append("quotationNo", quotationNo);

							}
							}

							$.ajax({
								type: "POST",
								url: "app/deadFreightQuotation/updateuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
									//$state.reload();
								}
							});

						

						logger.logSuccess("Data Updated Successfully");
						$location.path('/deadFreightProvision/view/' + data.lQuotationBean[0].quotationNo);

					}

					/*angular.forEach($scope.files, function(files, index) {

						var quotationNo = data.lQuotationBean[0].quotationNo;

						var frmData = new FormData();
						frmData.append("file", files);
						frmData.append("quotationNo", quotationNo);

						$.ajax({
							type : "POST",
							url : "app/deadFreightQuotation/saveuploadfile",
							data : frmData,
							contentType : false,
							processData : false,
							success : function(result) {
								$state.reload();
							}
						});
					});
				    
				}*/


				} else {
					logger.logError(data.message);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError(" Please select either Party Or Slot Operator field");

		}
	}

	function hideActivePapers(index, handsontable, data, container) {

		var hot = $("#handson" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "D20", "D40"],
			colWidths: [300, 80, 80,80, 80],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getSurchargeNOTDefault,
				"strict": false
			}, {
				"data": "M20",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "M40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": false
			},{
				"data": "D20",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
			}, {
				"data": "D40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": false
			}],
			autoWrapRow: true,
			contextMenu: true,

			afterChange: function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];

					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];

					if (columnHeader == 'Type') {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
								if (handsondata == changes[i][3]) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Surcharge not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

					if (columnHeader == "M20") {
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
						//$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					/*if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 1, value/2 , 'convert');
						//$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}*/

				}

			}

		});

	}

	//handsontable for weight

	/*function hideActivePapersWeight(index, handsontable, data, container) {

		var hot = $("#handsonweight" + index).handsontable({
			data : data,
			fillHandle : false,

			minSpareRows : 1,
			colHeaders : [ "TYPE", "Rate" ],
			colWidths : [ 300, 80 ],
			columns : [ {

				"data" : "Type",
				"type" : 'autocomplete',
				"source" : $scope.getWeightType,
				"strict" : false
			}, {
				"data" : "weight",
				"format" : "0.00",
				"type" : "numeric",
				"default" : 0.0
			} ],
			autoWrapRow : true,
			contextMenu : true,

			afterChange : function(changes, source) {

				if (source === 'convert')
					return;

				var r, g, b, hex, i = 0, len, value;
				if (changes != null) {

					value = changes[i][3];

					console.log(i);
					var columnHeader = changes[i][1];
					var rownum = changes[i][0];

					if (columnHeader == 'Type') {

						if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
							$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
							return;
						}
						if (changes[i][3] != changes[i][2]) {
							var data = $("#" + handsontable + "" + index).handsontable('getData');

							var vaild = false;
							angular.forEach($scope.getWeightType, function(handsondata, index) {
								if (handsondata == changes[i][3]) {
									vaild = true;
								}
							});

							if (!vaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Type not present in system");
								return;
							}
							var evaild = true;
							angular.forEach(data, function(handsondata, index) {
								if (index != rownum) {
									if (handsondata.Type == changes[i][3]) {
										evaild = false;
									}
								}

							});

							if (!evaild) {
								$("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

								logger.logError(changes[i][3] + " Already exists");
								return;
							}

							for (var i = 1; i <= 6; i++) {
								$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
							}
						}

					}

				}

			}

		});

	}*/

	$scope.removeRow = function(table) {
		$scope.tablerow = [];
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var check = row.select;// $('#section' + index + ':checked').val();
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {

			}
		});
		$scope.quotation.chargesDetails = $scope.tablerow;
	};

	$scope.cancel = function() {
		$location.path("/deadFreightProvision/list");

	};

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}
	$scope.files = [];

	$scope.adduploadfiles = function() {
		debugger
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.quotation.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + "same file already added");
		} else {
			var frmData = new FormData();
			frmData.append("file", $scope.excelfile);
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFile",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.quotation.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});

						}, 1000);
					}
				}
			});

		}

	}

	$scope.deleteuploadfiles = function(filename) {
		$scope.tempfiles = [];
		$scope.tempfiles1 = [];
		$scope.tempfiles2 = [];
		$scope.delete1 = [];
		$scope.add1 = [];

		$scope.tempfiles = $scope.quotation.files;

		for (var i = 0; i < $scope.tempfiles.length; i++) {
			if (filename == $scope.tempfiles[i].filename) {

				$scope.delete1.push($scope.tempfiles[i]);
				$scope.delete1 = [];

			} else {

				$scope.add1.push($scope.tempfiles[i]);

			}
			$scope.quotation.files = $scope.delete1;
			$scope.quotation.files = $scope.add1;

		}

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}

	$scope.downloadNewFile = function(id) {
		$("#tbnewExport" + id).bind('click', function() {
			// alert('clicked');

		});
		$("#tbnewExport" + id).simulateClick('click');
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

app.controller('deadFreightQuotTblCtrl', function($scope, $http, $filter, logger) {
	//$scope.trIndex = 0;

	$scope.$watch('quotation.chargesDetails[' + $scope.trIndex + '].dfRate', function(newValue, oldValue) {
		if (newValue !== '' && newValue !== undefined) {
			if ($scope.quotation.chargesDetails[$scope.trIndex].dfteus !== undefined && $scope.quotation.chargesDetails[$scope.trIndex].dfteus !== '') {
				$scope.quotation.chargesDetails[$scope.trIndex].dfAmount = $scope.quotation.chargesDetails[$scope.trIndex].dfteus * newValue;
			}
		}
	});
	$scope.$watch('quotation.chargesDetails[' + $scope.trIndex + '].dfteus', function(newValue, oldValue) {
		if (newValue !== '' && newValue !== undefined) {
			if ($scope.quotation.chargesDetails[$scope.trIndex].dfRate !== undefined && $scope.quotation.chargesDetails[$scope.trIndex].dfRate !== '') {
				$scope.quotation.chargesDetails[$scope.trIndex].dfAmount = $scope.quotation.chargesDetails[$scope.trIndex].dfRate * newValue;
			}
		}
	});




	$scope.$watch('quotation.chargesDetails[trIndex].sector', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var data = newValue;
			$http.post('app/deadFreightQuotation/getServicePort', data).success(function(data) {
				// $scope.quotation.chargesDetails[$scope.$index].portList = data;
			}).error(function(data) {

			});
		} else {

		}
	});

	$scope.$watch('quotation.chargesDetails[0].pol', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			if ($scope.quotation.oldPol == newValue) {
				$scope.quotation.sailingDate = $scope.quotation.oldDate;
			} else {

			}
		} else {
			$scope.quotation.sailingDate = '';
		}
	});


	$scope.$watch('quotation.chargesDetails[trIndex].pol', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			var pod = $scope.quotation.chargesDetails[$scope.$index].pod;
			if (pod != null && pod != '' && pod != undefined && pod != '') {
				if (pod == newValue) {
					$scope.quotation.chargesDetails[$scope.$index].pol = '';
					logger.logError("Please select different POL and POD");
					return false;
				}
				var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
				if (colHeaderList != undefined && colHeaderList.length > 0) {
					colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
					$("#handson" + $scope.$index).handsontable("updateSettings", {
						colHeaders: colHeaderList
					});
				}

			}
		} else {

		}

	});

	$scope.$watch('quotation.chargesDetails[trIndex].pod', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			var pol = $scope.quotation.chargesDetails[$scope.$index].pol;
			if (pol != null && pol != '' && pol != undefined && pol != '') {
				if (pol == newValue) {
					$scope.quotation.chargesDetails[$scope.$index].pod = '';
					logger.logError("Please select different POL and POD");
					return false;
				}
				var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
				if (colHeaderList != undefined && colHeaderList.length > 0) {
					colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
					$("#handson" + $scope.$index).handsontable("updateSettings", {
						colHeaders: colHeaderList
					});
				}

			}

		} else {

		}

	});

});

app.controller('DeadFreightProvisionViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
	var quotation = $stateParams.quotationNo;

	$scope.lQuotationobj = [];
	$scope.files = [];
	var bean = [];
	$http.post('app/deadFreightProvision/editQuotationDetails', quotation).success(function(data) {
		console.log(data);
		$scope.lQuotationobj = data.lQuotationBean;
		$scope.filePathdata = data.lQuotationBean[0].filePath;

		angular.forEach($scope.lQuotationobj, function(value, index) {

			if (value.dftype == '1') {
				value.dftype = 'BUY';
			}
			if (value.dftype == '2') {
				value.dftype = 'SELL';
			}

			if (value.option == '1') {
				value.option = 'ROB';
			}
			if (value.option == '2') {
				value.option = 'POL POD Wise';
			}
			if (value.option == '3') {
				value.option = 'Legwise';
			}


		});

		angular.forEach($scope.lQuotationobj[0].chargesDetails, function(value, index) {

			if (value.validFrom == '01/01/0001') {
				value.validFrom = '';
			}

			if (value.validTill == '01/01/0001') {
				value.validTill = '';
			}
		});

		/* var id="";
		 if($scope.lQuotationobj[0].polhdr.length>0){   
			 angular.forEach($scope.lQuotationobj[0].polhdr, function (item, key) {
				 if(id==""){
					 id = item;
				 }else{
					 id +=","+ item;
				 }       
				 $scope.testpol = id;
			 });                                  
		 }else{                              
			 $scope.testpol = '';
		 }
		 
		 var id1="";
		 if($scope.lQuotationobj[0].podhdr.length>0){   
			 angular.forEach($scope.lQuotationobj[0].podhdr, function (item, key) {
				 if(id1==""){
					 id1 = item;
				 }else{
					 id1 +=","+ item;
				 }       
				 $scope.testpod = id1;
			 });                                  
		 }else{                              
			 $scope.testpod = '';
		 }*/

		$scope.saveAs = function(quotationForm) {
			$location.path("/deadFreightProvision/copy/" + $stateParams.quotationNo);
		};

		angular.forEach(data.lQuotationBean[0].lBean, function(value, index) {

			var dummy = value.fileName;

			$scope.files.push(dummy);

		});
		angular.forEach(data.lQuotationBean, function(value, index) {
			if (value.option == '1') {
				value.option = 'JV with slot operator'
			}
			if (value.option == '2') {
				value.option = 'MARSALINER with slot operator'
			}
			if (value.option == '3') {
				value.option = 'DF with MARSALINER'
			}

			if (value.option == '4') {
				value.option = 'DF with JV'
			}

			if (value.option == '1') {
				value.option = 'BUY'
			}
			if (value.option == '2') {
				value.option = 'SELL'
			}
		});
		$scope.lQuotationobj.files = [];
		for (var i = 0; i < $scope.files.length; i++) {
			var subString = "/";
			if ($scope.files[i].indexOf(subString) !== -1) {

				if ($scope.files[i].indexOf(subString) !== -1) {
					var val = $scope.files[i].split("/");
					var value = val[6];
					$scope.lQuotationobj.files.push({
						filename: value,
						filepath: $scope.filePathdata,
						quotation: $scope.id
					});
				} else {
					var val = $scope.files[i].split("\\");
					value = val[6];
					$scope.lQuotationobj.files.push({
						filename: value,
						filepath: $scope.filePathdata,
						quotation: $scope.id
					});
				}
			} else {

				if ($scope.files[i].indexOf(subString) !== -1) {
					var val = $scope.files[i].split("/");
					var value = val[0];
					$scope.lQuotationobj.files.push({
						filename: value,
						filepath: $scope.filePathdata,
						quotation: $scope.id
					});
				} else {
					var val = $scope.files[i].split("\\");
					value = val[0];
					$scope.lQuotationobj.files.push({
						filename: value,
						filepath: $scope.filePathdata,
						quotation: $scope.id
					});
				}
			}

		}
//		$scope.lQuotationobj.files = dum;
		bean.push($scope.lQuotationobj.files);
	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});

	$scope.back = function(quotationForm) {
		$location.path("/deadFreightProvision/copy/" + $stateParams.quotationNo);
	};

	$scope.cancel = function() {
		$location.path("/deadFreightProvision/list");

	};

	$scope.downloadNewFile = function(id) {
		$("#tbnewExport" + id).bind('click', function() {
			// alert('clicked');

		});
		$("#tbnewExport" + id).simulateClick('click');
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
app.controller('popupctrcheckctrl', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog) {
	$scope.popupctrcheck = function() {

		$http.post('app/deadFreightProvision/popupcontrolctrl', $scope.quotation).success(function(result) {
			if (result.success) {
				logger.logSuccess(result.message);
				if ($scope.quotation.holdRls == 'H') {
					$scope.rowCollection[$scope.index].holdrelease = true;
				} else if ($scope.quotation.holdRls == 'R') {
					$scope.rowCollection[$scope.index].holdrelease = false;
				}
				ngDialog.close();
			} else {
				logger.logError("Unable to Save");
				ngDialog.close();
			}

		}).error(function(result) {
			logger.logError("Unable to Save");
			ngDialog.close();
		})

	}



});

