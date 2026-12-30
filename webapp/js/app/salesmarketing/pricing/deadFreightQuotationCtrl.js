'use strict';

app.controller('DeadFreightQuotationListCtrl', function($scope, $rootScope, $http, $controller, $stateParams, $timeout, $state, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $window, dfQuotService) {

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
	$scope.voyageList = [];
	$scope.statusList = [];
	$scope.quotation = {
		quotationNo: '',
		pod: '',
		pol: '',
		validTo: '',
		holdRls: '',
		qpp_id: '',
		validFrom: '',
		customerCode: '',
		sector: '',
		voyage: '',
		lsec: [],
		lvoy: [],
		status: '',		
		validFromMonth:null,
		validToMonth: null,
		splQuote : false,
		fromYear:'',
		toYear:''
	}; 
	
	$scope.statusList = [{
		id: 'Y',
		text: 'Draft'
	}, {
		id: 'N',
		text: 'Approved'
	}];

	// To hold which quotation is holded or released
	$scope.selectedQuotation = null;

	$scope.reset = function() {
		$scope.quotation = {
			quotationNo: '',
			pod: '',
			pol: '',
			validTo: '',
			validFrom: '',
			customerCode: '',
			lsec: [],
			lvoy: [],
			voyage: '',
			sector: '',
			status:'',
		    validFromMonth:null,
			validToMonth: null,
			fromYear: '',
			toYear: ''
		};
		dfQuotService.setObject($scope.quotation);
		$scope.cleardata('sector');
		$scope.cleardata('voy_id');
		$scope.getTranslationList();
		$("#quotationNo .selectivity-single-select-input").val('');
	}
	
	$scope.cleardata=function(id){
        $timeout(function() {
            $("#"+id).multiselect('deselectAll', false);
            $("#"+id).multiselect('updateButtonText');
            $("#"+id).multiselect('rebuild');
        
        }, 2, false);
    }

	//    $('#validFromDate').datetimepicker({
	//        format : 'DD/MM/YYYY',
	//        pickTime : false
	//    })
	//    $('#validToDate').datetimepicker({
	//        format : 'DD/MM/YYYY',
	//        pickTime : false
	//    })


	$('#validFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	}).on("dp.change", function(e) {
		var formattedDate = moment(e.date).format("DD/MM/YYYY");
		$scope.$apply(function() {
			$scope.quotation.validFrom = formattedDate; // Store as a formatted string
		});
	});

	$('#validToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	}).on("dp.change", function(e) {
		var formattedDate = moment(e.date).format("DD/MM/YYYY");
		$scope.$apply(function() {
			$scope.quotation.validTo = formattedDate;
		});
	});

	$scope.monthList = [{ "id": "1", "text": "JANUARY" }, { "id": "2", "text": "FEBRUARY" }, { "id": "3", "text": "MARCH" },
	{ "id": "4", "text": "APRIL" }, { "id": "5", "text": "MAY" }, { "id": "6", "text": "JUNE" },
	{ "id": "7", "text": "JULY" }, { "id": "8", "text": "AUGUST" }, { "id": "9", "text": "SEPTEMBER" },
	{ "id": "10", "text": "OCTOBER" }, { "id": "11", "text": "NOVEMBER" }, { "id": "12", "text": "DECEMBER" }];

	$scope.getLastFiveyears = function() {
		debugger;
		var fiveYearList = [];
		var nxtYear = 0;
		for (var i = 0; i <= 6; i++) {
			debugger;
			var fiveYrObj = {};

			fiveYrObj.id = "" + (new Date().getFullYear() - nxtYear);
			fiveYrObj.text = "" + (new Date().getFullYear() - nxtYear);
			nxtYear++;

			fiveYearList.push(fiveYrObj);
		}
		$scope.yearList = fiveYearList;
	}
	$scope.getLastFiveyears();


	$('#quotationNo').selectivity({
		ajax: {
			url: 'app/deadFreightQuotation/getQuotation',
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

	$http.get('app/deadFreightQuotation/getCustomerList').success(function(datas) {
		$scope.customerList = datas.customerList;
	}).error(function(datas) {
	});

	$http.get('app/deadFreightQuotation/getDFVoyageList').success(function(datas) {
		$scope.voyageList = datas.voyageList;
		
		$timeout(function() { // You might need this timeout to be sure
			// its run after DOM render.
			$("#voy_id").multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onChange: function(element, checked) {
					console.log(element);
					var ct = "";
					if ($scope.voyageList.length > 0) {
						$scope.quotation.voyage = '';
						angular.forEach($scope.quotation.lvoy, function(item, key) {
							if (ct == "") {
								ct = "'" + item.id + "'";
							} else {
								ct += ",'" + item.id + "'";
							}
							$scope.quotation.voyage = ct;
						});
					}

					else {
						$scope.voyageList = [];
						$scope.voyageList = 'Select';
					}
				}
			});
			$("#voy_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
		}, 2, false);
		
	}).error(function(datas) {
	});

	$scope.sectorList = [];

	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;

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
		var url = 'app/deadFreightQuotation/list?limit=' + limit + '&offset=' + offset;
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

			angular.forEach($scope.rowCollection, function(row, idx) {
				if (row.cnNoExc != '' && row.cnNoExc != '-') {
					row.cnNo = row.cnNo + ',' + row.cnNoExc;
				}
				if (row.dbNoExc != '' && row.dbNoExc != '-') {
					row.dbNo = row.dbNo + ',' + row.dbNoExc;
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

		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			validTo: '',
			customerCode: '',
			sector: '',
			voyage: '',
			status: '',
			validFromMonth: '',
			validToMonth: ''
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

		if (quotation.customerCode != '' && quotation.customerCode != null)
			$scope.searchObject.customerCode = quotation.customerCode;

		if (quotation.validTo != '' && quotation.validTo != null)
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

		if (quotation.validFrom != '' && quotation.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

		if (quotation.sector != '' && quotation.sector != null)
			$scope.searchObject.sector = quotation.sector;

		if (quotation.voyage != '' && quotation.voyage != null)
			$scope.searchObject.voyage = quotation.voyage;

		if (quotation.status != '' && quotation.status != null)
			$scope.searchObject.status = quotation.status;

		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}

		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}


		// To load the list with critriea provided in the search fields when we return to list page
		dfQuotService.setObject($scope.searchObject);

		console.log($scope.searchObject);

		$http.post('app/deadFreightQuotation/pendingExcess', $scope.quotation).success(function(datas) {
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

		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			validTo: '',
			customerCode: '',
			sector: '',
			voyage: '',
			status: '',
			validFromMonth: '',
			validToMonth: ''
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

		if (quotation.customerCode != '' && quotation.customerCode != null)
			$scope.searchObject.customerCode = quotation.customerCode;

		if (quotation.validTo != '' && quotation.validTo != null)
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

		if (quotation.validFrom != '' && quotation.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

		if (quotation.sector != '' && quotation.sector != null)
			$scope.searchObject.sector = quotation.sector;

		if (quotation.voyage != '' && quotation.voyage != null)
			$scope.searchObject.voyage = quotation.voyage;

		if (quotation.status != '' && quotation.status != null)
			$scope.searchObject.status = quotation.status;

		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}

		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}


		// To load the list with critriea provided in the search fields when we return to list page
		dfQuotService.setObject($scope.searchObject);

		console.log($scope.searchObject);

		$http.post('app/deadFreightQuotation/excessBuild', $scope.quotation).success(function(data) {
			$scope.rowCollection = data.lQuotationExcessBuildBean;
		}).error(function(data) {

		});

	}
	
	
	$scope.inActive = function() {

		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			validTo: '',
			customerCode: '',
			sector: '',
			voyage: '',
			status: '',
			validFromMonth: '',
			validToMonth: ''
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

		if (quotation.customerCode != '' && quotation.customerCode != null)
			$scope.searchObject.customerCode = quotation.customerCode;

		if (quotation.validTo != '' && quotation.validTo != null)
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

		if (quotation.validFrom != '' && quotation.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

		if (quotation.sector != '' && quotation.sector != null)
			$scope.searchObject.sector = quotation.sector;

		if (quotation.voyage != '' && quotation.voyage != null)
			$scope.searchObject.voyage = quotation.voyage;

		if (quotation.status != '' && quotation.status != null)
			$scope.searchObject.status = quotation.status;

		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}

		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}


		// To load the list with critriea provided in the search fields when we return to list page
		dfQuotService.setObject($scope.searchObject);

		console.log($scope.searchObject);

		$http.post('app/deadFreightQuotation/inActive', $scope.quotation).success(function(data) {
			$scope.rowCollection = data.lQuotationInactiveQuotesBean;
		}).error(function(data) {

		});

	}

	$scope.search = function(quotation) {
		
		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			validTo: '',
			customerCode: '',
			sector: '',
			voyage: '',
			status: '',
			validFromMonth: '',
			validToMonth: ''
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

		if (quotation.customerCode != '' && quotation.customerCode != null)
			$scope.searchObject.customerCode = quotation.customerCode;

		if (quotation.validTo != '' && quotation.validTo != null)
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');

		if (quotation.validFrom != '' && quotation.validFrom != null)
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');

		if (quotation.sector != '' && quotation.sector != null)
			$scope.searchObject.sector = quotation.sector;

		if (quotation.voyage != '' && quotation.voyage != null)
			$scope.searchObject.voyage = quotation.voyage;

		if (quotation.status != '' && quotation.status != null)
			$scope.searchObject.status = quotation.status;

		// Month-based filter (overrides full date filters)
		if (quotation.validFromMonth && quotation.validFromMonth !== '') {
			$scope.searchObject.validFromMonth = quotation.validFromMonth;
			$scope.searchObject.validFrom = ''; // override date filter
		}

		if (quotation.validToMonth && quotation.validToMonth !== '') {
			$scope.searchObject.validToMonth = quotation.validToMonth;
			$scope.searchObject.validTo = ''; // override date filter
		}

		// Else use date-based filters if month not set
		if ((!quotation.validFromMonth || quotation.validFromMonth === '') &&
			quotation.validFrom && quotation.validFrom !== '') {
			quotation.validFrom = $('#validFrom').val();
			$scope.searchObject.validFrom = $filter('date')(quotation.validFrom, 'dd/MM/yyyy');
		}

		if ((!quotation.validToMonth || quotation.validToMonth === '') &&
			quotation.validTo && quotation.validTo !== '') {
			quotation.validTo = $('#validTo').val();
			$scope.searchObject.validTo = $filter('date')(quotation.validTo, 'dd/MM/yyyy');
		}

		if (quotation.fromYear && quotation.fromYear !== '') {
			$scope.searchObject.fromYear = quotation.fromYear;
		}

		if (quotation.toYear && quotation.toYear !== '') {
			$scope.searchObject.toYear = quotation.toYear;
		}

		// To load the list with critriea provided in the search fields when we return to list page
		dfQuotService.setObject($scope.searchObject);

		console.log($scope.searchObject);
		$http.post('app/deadFreightQuotation/searchQuoation', $scope.searchObject).success(function(data) {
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

		$http.post('app/deadFreightQuotation/excelExport', $scope.quotation).success(function(datas) {
			if (datas.success) {
				/*$('#excel_export').remove();
				$('#excel_export').append('<a id="tbExcelExport1" stype="display:none" href="filePath/"'+datas.fileName+'" download="'+datas.fileName+'"></a>');
				$("#tbExcelExport1").bind('click', function() {
				});
				$('#tbExcelExport1').simulateClick('click');*/

				$('#excel_export').remove();
				$('.excel').append('<div id="excel_export"></div>');
				var file = '<a id="tbExcelExport1" stype="display:none" href="filePath/DFQuoteExcelExport.xlsx" download="DFQuoteExcelExport.xlsx"></a>'

				$('#excel_export').append(file);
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

	$scope.setDataOld = function(obj) {
		//		debugger;
		if (angular.isDefined(obj)) {
			if (obj.validFrom != undefined && obj.validFrom != null && obj.validFrom != '') {
				$scope.quotation.validFrom = $('#validFrom').val(moment(obj.validFrom, "DD/MM/YYYY").format("DD/MM/YYYY"));
			}
			if (obj.validTo != undefined && obj.validTo != null && obj.validTo != '') {
				$scope.quotation.validTo = $('#validTo').val(moment(obj.validTo, "DD/MM/YYYY").format("DD/MM/YYYY"));
			}
			$scope.quotation.customerCode = obj.customerCode;
			var seclist = obj.sector.split(',').map(str => str.replaceAll("'", ""));
			var voylist = obj.voyage.split(',').map(str => str.replaceAll("'", ""));
			$scope.quotation.sector = obj.sector;
			$scope.quotation.pol = obj.pol;
			$scope.quotation.pod = obj.pod;
			$scope.quotation.voyage = obj.voyage;
			$scope.quotation.validFromMonth = obj.validFromMonth;
			$scope.quotation.validToMonth = obj.validToMonth;
			$scope.quotation.fromYear = obj.fromYear;
			$scope.quotation.toYear = obj.toYear;
			$("#quotationNo .selectivity-single-select-input").val(obj.quotationNo);
			$scope.quotation.quotationNo = obj.quotationNo;
			
			$http.get('app/commonUtility/getSector').success(function(datas) {
				$scope.sectorList = datas.commonUtilityBean;
				
				$scope.quotation.lsec = [];
				
				angular.forEach(seclist,function(objrow,objindex){
				angular.forEach($scope.sectorList,function(row,index){
					if(objrow == row.id){
					$scope.quotation.lsec.push(row);
					}
				});
				});
				
				$timeout(function() { // You might need this timeout to be sure
			// its run after DOM render.
			$("#sector").multiselect('destroy');
			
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
						//$scope.sectorList = [];
						$scope.sectorList = 'Select';
					}
				}
			});
			
			var selectedValues = $scope.quotation.lsec.map(item => item.id);
            $("#sector").multiselect('select', selectedValues);
			$("#sector").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
		},100);
		
			});
			
			$http.get('app/deadFreightQuotation/getDFVoyageList').success(function(datas) {
				$scope.voyageList = datas.voyageList;
				
				$scope.quotation.lvoy = [];
				
				angular.forEach(voylist,function(objrow,objindex){
				angular.forEach($scope.voyageList,function(row,index){
					if(objrow == row.id){
					$scope.quotation.lvoy.push(row);
					}
				});
				});

				$timeout(function() { // You might need this timeout to be sure
					// its run after DOM render.
					$("#voy_id").multiselect('destroy');
					
					$("#voy_id").multiselect({
						maxHeight: 200,
						includeSelectAllOption: true,
						selectAllText: 'Select All',
						enableFiltering: true,
						enableCaseInsensitiveFiltering: true,
						filterPlaceholder: 'Search',
						onChange: function(element, checked) {
							console.log(element);
							var ct = "";
							if ($scope.voyageList.length > 0) {
								$scope.quotation.voyage = '';
								angular.forEach($scope.quotation.lvoy, function(item, key) {
									if (ct == "") {
										ct = "'" + item.id + "'";
									} else {
										ct += ",'" + item.id + "'";
									}
									$scope.quotation.voyage = ct;
								});
							}

							else {
								//$scope.voyageList = [];
								$scope.voyageList = 'Select';
							}
						}
					});
					
					var selectedValues = $scope.quotation.lsec.map(item => item.id);
					$("#voy_id").multiselect('select', selectedValues);
					$("#voy_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
				}, 100, false);

			}).error(function(datas) {
			});
			console.log("0" + $scope.quotation.lsec);
			console.log("0" + $scope.quotation.sector);
		}
	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '' || value == 0 || value == '0') {
			invalid = true;
		}
		return invalid;

	}

	$scope.getTranslationList = function() {
		console.log('inside');
		$scope.showEmptyLabel = false;
		$scope.offsetCount = 0;
		$scope.limitCount = 1000;
		$scope.rowCollection = [];
		var start = new Date().getTime();
		var obj = dfQuotService.getObject();
		console.log(dfQuotService.getObject());

		$scope.searchObject = {
			quotationNo: '',
			validFrom: '',
			pod: '',
			pol: '',
			validTo: '',
			customerCode: '',
			sector: '',
			voyage: ''
		};

		if ((angular.isDefined(obj.quotationNo) && obj.quotationNo != '') || (angular.isDefined(obj.customerCode) && obj.customerCode != '')
			|| (angular.isDefined(obj.validFrom) && obj.validFrom != '') || (angular.isDefined(obj.pol) && obj.pol != '')
			|| (angular.isDefined(obj.pod) && obj.pod != '') || (angular.isDefined(obj.validTo) && obj.validTo != '')
			|| (angular.isDefined(obj.sector) && obj.sector != '') || (angular.isDefined(obj.voyage) && obj.voyage != '')
			|| (angular.isDefined(obj.validFromMonth) && obj.validFromMonth != '') || (angular.isDefined(obj.validToMonth) && obj.validToMonth != '')
			|| (angular.isDefined(obj.fromYear) && obj.fromYear != '') || (angular.isDefined(obj.toYear) && obj.toYear != '')) {

			$scope.setDataOld(obj);
			$scope.search($scope.quotation);
		} else {

			var url = 'app/deadFreightQuotation/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
			$http.get(url).success(function(data) {
				if (data.success == true) {
					//forloop...time to ms
					for (var i = 0; i < data.lQuotationBean.length; i++) {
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
					}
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

		}

		console.log($scope.quotation);
	};

	$scope.getTranslationList();

	$scope.getDropdownvalue();	
	
	// FLS View - By clicking on DF Excess Teus
	$scope.doSubmit=function(quotation_ind,methodName){
       
       var voysplit = quotation_ind.voyage.split('-');
       
            var vessel= voysplit[0];
            var voyage=quotation_ind.voyage;
            var pol='';
            var pod='';
            var slot='';
            var subslot='';
            var fpod= ''; 
            var mloshtname=quotation_ind.customer; 
            var stack='';
            
            var d = new Date();            
            
		switch (methodName) {
			case 'submitViewDF':
				$state.go('app.operations.loading.finalloadingsummarydfview', ({ 'vessel': vessel, 'voyage': voyage, 'slot': slot, 'stack': stack, 'sid': 3, 'sec': d.getMilliseconds(), 'fpod': fpod, 'subslot': subslot, 'mloshtname': mloshtname }));
		}
    }
    // FLS View - By clicking on DF Excess Teus

	/** ********Add,Edit and Delete******** */

	$scope.deleteRow = function(quotationNo, index) {

		ngDialog.openConfirm().then(function() {
			var myURL = 'app/deadFreightQuotation/deleteQuotation';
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
		$location.path("/deadFreightQuotation/copy/" + quotationNo);
	}

	$scope.addMode = false;
	$scope.add = function() {
		$location.path("/deadFreightQuotation/add");
	};

	$scope.editRowBtn = function(quotationNo) {
		$location.path("/deadFreightQuotation/edit/" + quotationNo);
	}

	$scope.editRowBtnExcess = function(quotationNo) {
		//$location.path("/deadFreightQuotation/editExcess/"+ quotationNo);
		$state.go('app.salesmarketing.deadfreight.deadFreightQuotationeditExcess', { quotationNo: quotationNo, refId: 'E' });
	}

	$scope.editRowBtnInvoiced = function(quotationNo) {
		$location.path("/deadFreightQuotation/editInv/" + quotationNo);
	}

	/** ********Hold,Release functions******** */
	$scope.holdbutton = function(quotation, qpp_id, index, quotationObj) {
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls = 'H';
		$scope.index = index;
		$scope.selectedQuotation = quotationObj;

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

	$scope.relsbutton = function(quotation, qpp_id, index, quotationObj) {
		var isOpenModal = true;
		$scope.quotation.quotationNo = quotation;
		$scope.quotation.qpp_id = qpp_id;
		$scope.quotation.holdRls = 'R';
		$scope.index = index;
		$scope.selectedQuotation = quotationObj;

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


});

app.controller('DeadFreightQuotationAddCtrl', function($scope, $stateParams, validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, $state) {

	$scope.delfiles = [];
	$scope.quotation = {
		dfRate: 0.0,
		dfTeus: 0.0,
		mtRate: 0.0,
		mtTeus: 0.0,
		ptrTeus: 0.0,
		dfWeight: 0.0,
		dfAmount: 0.0,
		remarks: '',
		operatorCode: '',
		customer: '',
		currency: '',
		dftype: '',
		baf: '',
		bafDetails: '',
		sailingDate: '',
		type: '',
		option: '',
		oldDate: '',
		oldPol: '',
		podhdr: [],
		polhdr: [],
		files: [],
		delfiles: [],
		service: '',
		serviceName: '',
		splQuote : '',
		chargesDetails: [{
			sector: '',
			sectorName: '',
			pol: '',
			pod: '',
			dftues: '',
			subValidfroms: '',
			subValidTos: '',
			premarks: ''
			//,exvol:0.0
		}]
	}
	$scope.slotOperatorList = [];
	$scope.customerList = [];
	$scope.vesselList = [];
	$scope.TypeList = [{
		id: '1',
		text: 'BUY'
	}, {
		id: '2',
		text: 'SELL'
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
		text: 'Multiple Port Pair'
	}, {
		id: '2',
		text: 'Round Trip'
	}, {
		id: '3',
		text: 'Legwise'
	}];
	$scope.BAFList = [{
		id: '1',
		text: 'YES'
	}, {
		id: '2',
		text: 'NO'
	}];

	$scope.getWeightType = [{
		Type: 'REEFER',
		text: 'REEFER'
	}, {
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

	$scope.$watch('quotation.type', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/cust&supplier?type=' + newValue).success(function(datas) {
				$scope.customerList = datas.customerList;
				$scope.cleardata('mloshortname_id');
				$scope.cleardata('mloshortname_id1');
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

	$scope.$watch('quotation.vesselId', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.voyageList = datas;
				// $scope.quotation.voyage='';
				if (oldValue != '' && oldValue != undefined) {
					$scope.quotation.pol = '';
				}
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}
	})

	/*$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/getSailDate?voyage=' + newValue).success(function(datas) {
				$scope.quotation.sailingDate = datas.sailingDate;
			}).error(function(data) {
			});
		} else {
			$scope.quotation.sailingDate = '';
		}
	})*/

	$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {

			$http.get('app/loadingSummary/voyagePort?voyageCode=' + newValue).success(function(datas) {
				$scope.polList = datas.listPolList;
			}).error(function(data) {
			});
			
			$http.get('app/commonUtility/getPortByVoyage?voyageId=' + newValue).success(function(datas) {
				$scope.podList = datas.portList;
			}).error(function(data) {
			});
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/getSectorBasedOnVoyage?voyage=' + newValue).success(function(datas) {
				$scope.quotation.serviceName = datas.sector;

				// Find the index of the last hyphen
				const lastHyphenIndex = datas.sector.lastIndexOf('~');

				// Extract the substring to the left of the last hyphe				
				var fname = datas.sector.substring(0, lastHyphenIndex);
				$scope.quotation.service = fname;

			});
		}

	})

	$scope.$watch('quotation.customer', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var val = $scope.checkundefined(newValue) ? '' : newValue.join("','");
			var url = 'app/deadFreightQuotation/getPayerList?customer=' + val;
			$http.get(url).success(function(datas) {
				$scope.payerList = datas.payerList;
			});
		}

	});

	$scope.$watch('quotation.pol', function(newValue, oldValue) {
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

	$scope.copyQuot = function(index, row) {
		var idx = index - 1;
		$("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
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

	//    $scope.sectorList = [];
	//     $scope.sectorListNew = [];
	var bean = [];
	//    $http.get('app/commonUtility/getSector').success(function(datas) {
	//        $scope.sectorList = datas.commonUtilityBean;
	//         $scope.sectorListNew = datas.commonUtilityBean;
	//        console.log($scope.sectorList)
	//        $scope.cleardata('sector_id');
	//				$scope.cleardata('sector_id1');
	//        // -- Edited
	//          //$scope.functiondata();
	//    }).error(function(data) {
	//
	//    });

	$scope.editdata = function() {
		$scope.edit = true;

		$http.post('app/deadFreightQuotation/editQuotationDetails', $scope.id).success(function(datas) {
			$scope.quotationdata = datas.lQuotationBean[0];

			$scope.filePathdata = datas.lQuotationBean[0].filePath;

			//             $http.get('app/commonUtility/getSector').success(function(datas) {
			//				$scope.sectorList = datas.commonUtilityBean;
			//				$scope.sectorListNew = datas.commonUtilityBean;
			//				console.log($scope.sectorList)
			//				$scope.cleardata('sector_id');
			//				$scope.cleardata('sector_id1');
			//			}).error(function(data) {
			//
			//			});

			$timeout(function() {

				$scope.quotation = {
					dfRate: $scope.quotationdata.dfRate,
					remarks: $scope.quotationdata.remarks,
					dfTeus: $scope.quotationdata.dfTeus,
					mtRate: $scope.quotationdata.mtRate,
					mtTeus: $scope.quotationdata.mtTeus,
					ptrTeus: $scope.quotationdata.ptrTeus,
					dfAmount: $scope.quotationdata.dfAmount,
					operatorCode: $scope.quotationdata.operatorCode,
					customer: $scope.quotationdata.customer.split(","),
					dftype: $scope.quotationdata.dftype,
					baf: $scope.quotationdata.baf,
					bafDetails: $scope.quotationdata.bafDetails,
					type: $scope.quotationdata.type,
					option: $scope.quotationdata.option,
					dfWeight: $scope.quotationdata.dfWeight,
					service: $scope.quotationdata.service,
					payerCode: $scope.quotationdata.payerCode,
					currency: $scope.quotationdata.currency,
					vesselId: $scope.quotationdata.vesselId,
					voyage: $scope.quotationdata.voyage,
					sailingDate: $scope.quotationdata.sailingDate,
					oldPol: $scope.quotationdata.chargesDetails[0].pol,
					oldDate: $scope.quotationdata.sailingDate,
					pol: $scope.quotationdata.pol,
					pod: $scope.quotationdata.pod,
					autoInvoice: $scope.quotationdata.autoInvoice,
					isDraft: $scope.quotationdata.isDraft,
					splQuote: $scope.quotationdata.splQuote,
					chargesDetails: [],
					delfiles: []
				}

				angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {
					var table = {};
					//                var arr = row.sectorCode.split(",");

					if (row.validFrom == '01/01/0001') {
						row.validFrom = '';
					}

					if (row.validTill == '01/01/0001') {
						row.validTill = '';
					}

					table = {
						select: '',
						pol: row.pol,
						pod: row.pod,
						subValidfroms: row.validFrom,
						subValidTos: row.validTill,
						sector: row.sectorCode,
						portList: row.portList,
						dftues: row.dftues,
						premarks: row.premarks,
						holdrelease: row.holdrelease,
						holdBy: row.holdBy,
						holdDate: row.holdDate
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
							hideActivePapersWeight(index, 'handsonweight', row.handsonweight, $scope.container);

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

			}, 2, false);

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
			ptrTeus: 0.0,
			dfWeight: 0.0,
			dfAmount: 0.0,
			remarks: '',
			operatorCode: '',
			currency: 'USD',
			customer: '',
			dftype: '',
			baf: '',
			bafDetails: '',
			type: '',
			option: '',
			isDraft: '',
			files: [],
			delfiles: [],
			chargesDetails: [{
				sector: '',
				sectorName: '',
				pol: '',
				pod: '',
				subValidfroms: '',
				subValidTos: '',
				portList: [],
				premarks: ''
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

				hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container);
				hideActivePapersWeight(0, 'handsonweight', $scope.getWeightType, $scope.container);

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

		//        $http.get('app/commonUtility/getSector').success(function(datas) {
		//            $scope.sectorList = datas.commonUtilityBean;
		//         $scope.sectorListNew = datas.commonUtilityBean;
		//            console.log($scope.sectorList)
		//            $scope.cleardata('sector_id');
		//				$scope.cleardata('sector_id1');
		//        }).error(function(data) {
		//
		//        });

	}

	$scope.addRow = function(tables) {

		var table = {
			select: '',
			sector: $scope.quotation.service,
			sectorName: $scope.quotation.serviceName,
			pol: '',
			pod: '',
			subValidfroms: '',
			subValidTos: '',
			portList: [],
			premarks: ''
			//,exvol:0.0
		};

		$scope.getWeightType = [{
			Type: 'REEFER',
			text: 'REEFER'
		}, {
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
		//        $http.get('app/commonUtility/getSector').success(function(datas) {
		//            $scope.sectorList = datas.commonUtilityBean;
		//         $scope.sectorListNew = datas.commonUtilityBean;
		//            console.log($scope.sectorList)
		//            $scope.cleardata('sector_id');
		//				$scope.cleardata('sector_id1');
		//        }).error(function(data) {
		//
		//        });
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container);
				hideActivePapersWeight(ln, 'handsonweight', $scope.getWeightType, $scope.container);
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
			$("#mloshortname_id1").multiselect('disable');
			//            $("#sector_id1").multiselect('disable');

		}, 2, false);
	}

	$scope.generateSel = function(id) {
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
	}
	$scope.generateSel('mloshortname_id');
	$scope.generateSel('mloshortname_id1');
	//    $scope.generateSel('sector_id');
	//    $scope.generateSel('sector_id1');

	$scope.save = function(quotationForm) {
		$scope.quotation.isDraft = 'N';
		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			if ($scope.quotation.dfAmount > 0) {
				$scope.saveForm();
			} else {
				logger.logError("Total value of DF must be greater than 0");
			}
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	$scope.saveDraft = function(quotationForm) {
		// $scope.quotation.isDraft = 'Y';
		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			if ($scope.quotation.dfAmount > 0) {
				$scope.quotation.isDraft = 'Y';
				$scope.saveForm();
			} else {
				logger.logError("Total value of DF must be greater than 0");
			}
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	$scope.saveAs = function(quotationForm) {
		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
		}
		if ($scope.quotation.dfAmount > 0) {
			$location.path("/deadFreightQuotation/copy/" + $stateParams.quotationNo);
		} else {
			logger.logError("Total value of DF must be greater than 0");
		}
	};

	$scope.update = function(quotationForm) {

		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			$scope.updateForm(true);
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	$scope.updateAppr = function(quotationForm) {
		$scope.quotation.isDraft = 'N';
		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			$scope.updateForm(false);
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	// $scope.functiondata = function() {
	$scope.id = $stateParams.quotationNo;
	if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
		$scope.editdata();
		$scope.edit = true;
	} else {
		$scope.edit = false;
		$scope.dropdownvalue();
	}
	//}
	//$scope.functiondata();
	$scope.saveForm = function() {
		//        $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		$scope.quotation.oldQuotationNo = $stateParams.quotationNo;
		var quotation = $scope.quotation;

		$scope.quotation.delfiles = angular.copy($scope.delfiles);

		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;

		});

		if (quotation.customer != '' || quotation.operatorCode != '') {
			console.log($scope.quotation);
			$http.post('app/deadFreightQuotation/saveQuotation', $scope.quotation).success(function(data) {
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
					$location.path('/deadFreightQuotation/view/' + data.lQuotationBean[0].quotationNo);

				} else {
					logger.logError(data.message);
					$scope.quotation.isDraft = '';
					$scope.quotation.customer = $scope.quotation.customer.split(",");
					//                    $scope.quotation.service = $scope.quotation.service.split(",");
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
	$scope.updateForm = function(isUpdate, quotationForm, quotation) {
		var quotation = $scope.quotation;

		$scope.quotation.delfiles = angular.copy($scope.delfiles);

		//        $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;

		});

		$scope.quotation.quotationNo = $stateParams.quotationNo;
		console.log($scope.quotation);
		if (quotation.customer != '' || quotation.operatorCode != '') {
			$http.post('app/deadFreightQuotation/updateQuotation?isUpdate=' + isUpdate, $scope.quotation).success(function(data) {

				console.log(data)
				if (data.success == false) {

					logger.logError(data.message);
					$scope.quotation.customer = $scope.quotation.customer.split(",");
					//                    $scope.quotation.service = $scope.quotation.service.split(",");

				} else {

					if ($scope.files.length > 0) {

						//$scope.files = $scope.quotation.files;

						/*if($scope.files == null || $scope.files == '' || $scope.files == undefined){
							var quotationNo = data.lQuotationBean[0].quotationNo;
							$http.post('app/deadFreightQuotation/uploaddelete',quotationNo).success(
									function(data) {
										console.log(data);
									    
									}).error(function(data) {
							});
						}

						for (var i = 0; i < $scope.files.length; i++) {
							var quotationNo = $scope.quotation.quotationNo;
							if ($scope.files[i].name != null) {
								dataFiles = $scope.files[i];
								filepaths = $scope.quotation.files[i];
								frmData.append("file", dataFiles);
								frmData.append("quotationNo", quotationNo);
								frmData.append("titlePath", filepaths);
							} else {
								filepaths = $scope.quotation.files[i];
								frmData.append("titlePath", filepaths);
								frmData.append("quotationNo", quotationNo);

							}
						}

						$.ajax({
							type : "POST",
							url : "app/deadFreightQuotation/updateuploadfile",
							data : frmData,
							contentType : false,
							processData : false,
							success : function(result) {
								$state.reload();
							}
						});*/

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

					logger.logSuccess("Data Updated Successfully");
					$location.path('/deadFreightQuotation/view/' + data.lQuotationBean[0].quotationNo);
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
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45"],
			colWidths: [300, 80, 80, 80, 80, 80, 80, 80],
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
			}, {
				"data": "M45",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
			}, {
				"data": "D20",
				"format": "0.00",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
			}, {
				"data": "D45",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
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
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}

	//handsontable for weight

	function hideActivePapersWeight(index, handsontable, data, container) {

		var hot = $("#handsonweight" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE", "Rate"],
			colWidths: [300, 80],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getWeightType,
				"strict": false
			}, {
				"data": "weight",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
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

	}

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
		$location.path("/deadFreightQuotation/list");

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
		$scope.tempfilename = [];
		$scope.tempDelfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.quotation.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			} else {
				$scope.tempDelfilename.push(row);
			}

		});
		$scope.files = $scope.tempfiles;
		$scope.quotation.files = $scope.tempfilename;
		$scope.delfiles = $scope.tempDelfilename;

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

app.controller('DeadFreightQuotationCopyCtrl', function($scope, $stateParams, validationService, toaster, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, $state) {

	$scope.delfiles = [];
	$scope.fileAdded = false;
	
	$scope.quotation = {
		dfRate: 0.0,
		dfTeus: 0.0,
		mtRate: 0.0,
		mtTeus: 0.0,
		ptrTeus: 0.0,
		dfWeight: 0.0,
		dfAmount: 0.0,
		remarks: '',
		operatorCode: '',
		customer: '',
		currency: '',
		dftype: '',
		baf: '',
		bafDetails: '',
		type: '',
		option: '',
		oldPol: '',
		oldDate: '',
		podhdr: [],
		polhdr: [],
		files: [],
		delfiles: [],
		service: '',
		serviceName: '',
		lservice: '',
		chargesDetails: [{
			sector: '',
			sectorName: '',
			pol: '',
			pod: '',
			subValidfroms: '',
			subValidTos: '',
			premarks: ''
			//,exvol:0.0
		}]
	}

	$scope.files = [];
	$scope.slotOperatorList = [];
	$scope.customerList = [];
	$scope.vesselList = [];

	$scope.TypeList = [{
		id: '1',
		text: 'BUY'
	}, {
		id: '2',
		text: 'SELL'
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
		text: 'Multiple Port Pair'
	}, {
		id: '2',
		text: 'Round Trip'
	}, {
		id: '3',
		text: 'Legwise'
	}];
	$scope.BAFList = [{
		id: '1',
		text: 'YES'
	}, {
		id: '2',
		text: 'NO'
	}];

	$scope.getWeightType = [{
		Type: 'REEFER',
		text: 'REEFER'
	}, {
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

	$scope.$watch('quotation.type', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/cust&supplier?type=' + newValue).success(function(datas) {
				$scope.customerList = datas.customerList;
				$scope.cleardata('mloshortname_id');
				$scope.cleardata('mloshortname_id1');
			});
		}

	});

	$scope.$watch('quotation.vesselId', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
				// $scope.voyageList=[];
				$scope.voyageList = datas;
				// $scope.quotation.voyage='';
				if (oldValue != '' && oldValue != undefined) {
					$scope.quotation.pol = '';
					$scope.quotation.sailingDate = '';
				}
			}).error(function(data) {

			});
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}
	})

	$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/loadingSummary/voyagePort?voyageCode=' + newValue).success(function(datas) {
				$scope.polList = datas.listPolList;
				if (oldValue != '' && oldValue != undefined) {
					$scope.quotation.pol = '';
					$scope.quotation.sailingDate = '';
				}
			}).error(function(data) {
			});
			
			$http.get('app/commonUtility/getPortByVoyage?voyageId=' + newValue).success(function(datas) {
				$scope.podList = datas.portList;
				if (oldValue != '' && oldValue != undefined) {
					$scope.quotation.pod = '';
				}
			}).error(function(data) {
			});
			
		} else {
			$scope.voyageList = [];
			$scope.quotation.voyage = '';
		}

		if (newValue != '' && newValue != undefined) {
			$http.get('app/deadFreightQuotation/getSectorBasedOnVoyage?voyage=' + newValue).success(function(datas) {
				$scope.quotation.serviceName = datas.sector;

				var fname = datas.sector.substring(0, datas.sector.indexOf('-'));
				$scope.quotation.service = fname;
			});
		}

	})

	$scope.$watch('quotation.customer', function(newValue, oldValue) {
		//        var newValue=$scope.checkundefined(newValue)?'':newValue.join("','"); 
		if (newValue != '' && newValue != undefined) {
			var val = $scope.checkundefined(newValue) ? '' : newValue.join("','");
			var url = 'app/deadFreightQuotation/getPayerList?customer=' + val;
			$http.get(url).success(function(datas) {
				$scope.payerList = datas.payerList;
			});
		}

	});

	$scope.$watch('quotation.pol', function(newValue, oldValue) {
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

	$scope.copyQuot = function(index, row) {
		var idx = index - 1;
		$("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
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
	$scope.sectorListNew = [];
	var bean = [];



	$scope.editdata = function() {
		$scope.edit = true;

		$http.post('app/deadFreightQuotation/editQuotationDetails', $scope.id).success(function(datas) {
			$scope.quotationdata = datas.lQuotationBean[0];

			$scope.filePathdata = datas.lQuotationBean[0].filePath;

			//            $http.get('app/commonUtility/getSector').success(function(datas) {
			//				$scope.sectorList = datas.commonUtilityBean;
			//				$scope.sectorListNew = datas.commonUtilityBean;
			//				console.log($scope.sectorList)
			//				$scope.cleardata('sector_id');
			//				$scope.cleardata('sector_id1');
			//			}).error(function(data) {
			//
			//			});

			$timeout(function() {
				$scope.quotation = {
					dfRate: $scope.quotationdata.dfRate,
					remarks: $scope.quotationdata.remarks,
					dfTeus: $scope.quotationdata.dfTeus,
					mtRate: $scope.quotationdata.mtRate,
					mtTeus: $scope.quotationdata.mtTeus,
					ptrTeus: $scope.quotationdata.ptrTeus,
					dfAmount: $scope.quotationdata.dfAmount,
					operatorCode: $scope.quotationdata.operatorCode,
					customer: $scope.quotationdata.customer.split(","),
					dftype: $scope.quotationdata.dftype,
					baf: $scope.quotationdata.baf,
					bafDetails: $scope.quotationdata.bafDetails,
					type: $scope.quotationdata.type,
					option: $scope.quotationdata.option,
					dfWeight: $scope.quotationdata.dfWeight,
					service: $scope.quotationdata.service,
					currency: $scope.quotationdata.currency,
					payerCode: $scope.quotationdata.payerCode,
					vesselId: $scope.quotationdata.vesselId,
					voyage: $scope.quotationdata.voyage,
					sailingDate: $scope.quotationdata.sailingDate,
					oldPol: $scope.quotationdata.chargesDetails[0].pol,
					oldDate: $scope.quotationdata.sailingDate,
					pol: $scope.quotationdata.pol,
					pod: $scope.quotationdata.pod,
					autoInvoice: $scope.quotationdata.autoInvoice,
					isDraft: $scope.quotationdata.isDraft,
					chargesDetails: [],
					delfiles: []
				}

				angular.forEach($scope.quotationdata.chargesDetails, function(row, index) {
					var table = {};
					//                var arr = row.sectorCode.split(",");

					if (row.validFrom == '01/01/0001') {
						row.validFrom = '';
					}

					if (row.validTill == '01/01/0001') {
						row.validTill = '';
					}

					table = {
						select: '',
						pol: row.pol,
						pod: row.pod,
						subValidfroms: row.validFrom,
						subValidTos: row.validTill,
						sector: row.sectorCode,
						portList: row.portList,
						dftues: row.dftues,
						premarks: row.premarks,
						holdrelease: row.holdrelease,
						holdBy: row.holdBy,
						holdDate: row.holdDate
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
							hideActivePapersWeight(index, 'handsonweight', row.handsonweight, $scope.container);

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
				//            $scope.quotation.files = dum;
				bean.push($scope.quotation.files);

				$scope.quotation.polhdr = datas.lQuotationBean[0].polhdr;
				$scope.quotation.podhdr = datas.lQuotationBean[0].podhdr;
				console.log($scope.quotation);

			}, 2, false);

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
			ptrTeus: 0.0,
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
			delfiles: [],
			chargesDetails: [{
				sector: '',
				sectorName: '',
				pol: '',
				pod: '',
				subValidfroms: '',
				subValidTos: '',
				portList: [],
				premarks: ''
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

				hideActivePapers(0, 'handson', $scope.surchargesData, $scope.container);
				hideActivePapersWeight(0, 'handsonweight', $scope.getWeightType, $scope.container);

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

		//        $http.get('app/commonUtility/getSector').success(function(datas) {
		//            $scope.sectorList = datas.commonUtilityBean;
		//         $scope.sectorListNew = datas.commonUtilityBean;
		//            console.log($scope.sectorList)
		//            //                $scope.cleardata('sector_id');
		//        }).error(function(data) {
		//
		//        });

	}

	$scope.addRow = function(tables) {

		var table = {
			select: '',
			sector: $scope.quotation.service,
			sectorName: $scope.quotation.serviceName,
			pol: '',
			pod: '',
			subValidfroms: '',
			subValidTos: '',
			portList: [],
			premarks: ''
			//,exvol:0.0
		};

		$scope.getWeightType = [{
			Type: 'REEFER',
			text: 'REEFER'
		}, {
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
		//        $http.get('app/commonUtility/getSector').success(function(datas) {
		//            $scope.sectorList = datas.commonUtilityBean;
		//         $scope.sectorListNew = datas.commonUtilityBean;
		//            console.log($scope.sectorList)
		//            //                $scope.cleardata('sector_id');
		//        }).error(function(data) {
		//
		//        });
		$http.get('app/Quotation/handsonData').success(function(datas) {
			if (datas.success == true) {
				var data = datas.ldata;
				$scope.surcharge = data[0].surchargeDefault;
				$scope.surchargesData = data[0].surchargeDefault;
				$scope.defaultdata = angular.copy($scope.surchargesData);
				$scope.container = data[0].container;
				$scope.getSurchargeNOTDefault = data[0].surcharge;

				hideActivePapers(ln, 'handson', $scope.surchargesData, $scope.container);
				hideActivePapersWeight(ln, 'handsonweight', $scope.getWeightType, $scope.container);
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
			$("#mloshortname_id1").multiselect('disable');
			//            $("#sector_id1").multiselect('disable');

		}, 2, false);
	}

	$scope.generateSel = function(id) {
		$("#" + id).multiselect({
			maxHeight: 200,
			includeSelectAllOption: true,
			disableIfEmpty: true,
			enableCaseInsensitiveFiltering: true,
			onDropdownHide: function(event) {

			}
		});
	}
	$scope.generateSel('mloshortname_id');
	$scope.generateSel('mloshortname_id1');
	//    $scope.generateSel('sector_id');
	//     $scope.generateSel('sector_id1');

	$scope.save = function(quotationForm) {
		//            $scope.quotation.isDraft='N';
		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			$scope.saveForm();
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	$scope.update = function(quotationForm) {

		if (new validationService().checkFormValidity($scope.quotationForm) && $scope.quotation.voyage != '' && $scope.quotation.mlo != '') {
			$scope.updateForm();
		} else {
			toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.quotationForm.$validationSummary), 5500, 'trustedHtml');
			logger.logError("Please select voyage,POL & POD!");
		}
	};

	$scope.functiondata = function() {
		$scope.id = $stateParams.quotationNo;
		if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
			$scope.editdata();
			//              $scope.edit=true;
			if ($stateParams.refId == 'E') {

			}

		} else {
			$scope.edit = false;
			$scope.dropdownvalue();
		}
	}
	$scope.functiondata();
	$scope.saveForm = function() {
		//        if(Array.isArray($scope.quotation.service)==true){
		//            $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		//        }

		if (Array.isArray($scope.quotation.customer) == true) {
			$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		}

		$scope.quotation.oldQuotationNo = $stateParams.quotationNo;
		var quotation = $scope.quotation;

		$scope.quotation.delfiles = angular.copy($scope.delfiles);

		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;

		});

		if (quotation.customer != '' || quotation.operatorCode != '') {
			console.log($scope.quotation);
			$http.post('app/deadFreightQuotation/saveQuotation', $scope.quotation).success(function(data) {
				if (data.success == true) {
					
					if($scope.fileAdded) {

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
					}

					logger.logSuccess("Data Save Successfully");
					$location.path('/deadFreightQuotation/view/' + data.lQuotationBean[0].quotationNo);

				} else {
					logger.logError(data.message);
					$scope.quotation.customer = $scope.quotation.customer.split(",");
					//                    $scope.quotation.service = $scope.quotation.service.split(",");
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

		$scope.quotation.delfiles = angular.copy($scope.delfiles);

		//        $scope.quotation.service = $scope.checkundefined($scope.quotation.service) ? '' : $scope.quotation.service.join(",");
		$scope.quotation.customer = $scope.checkundefined($scope.quotation.customer) ? '' : $scope.quotation.customer.join(",");
		angular.forEach($scope.quotation.chargesDetails, function(row, index) {
			var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
			var gtJSON = JSON.parse(gtdata);
			row.handson = gtJSON;

			var gtdataweight = JSON.stringify($("#handsonweight" + index).handsontable("getData"));
			var gtJSONweight = JSON.parse(gtdataweight);
			row.handsonweight = gtJSONweight;

		});

		$scope.quotation.quotationNo = $stateParams.quotationNo;
		console.log($scope.quotation);
		if (quotation.customer != '' || quotation.operatorCode != '') {
			$http.post('app/deadFreightQuotation/updateQuotation', $scope.quotation).success(function(data) {

				console.log(data)
				if (data.success == true) {

					if ($scope.files.length > 0) {

						//$scope.files = $scope.quotation.files;

						/*if($scope.files == null || $scope.files == '' || $scope.files == undefined){
							var quotationNo = data.lQuotationBean[0].quotationNo;
							$http.post('app/deadFreightQuotation/uploaddelete',quotationNo).success(
									function(data) {
										console.log(data);
									    
									}).error(function(data) {
							});
						}
						for (var i = 0; i < $scope.files.length; i++) {
							var quotationNo = $scope.quotation.quotationNo;
							if ($scope.files[i].name != null) {
								dataFiles = $scope.files[i];
								filepaths = $scope.quotation.files[i];
								frmData.append("file", dataFiles);
								frmData.append("quotationNo", quotationNo);
								frmData.append("titlePath", filepaths);
							} else {
								filepaths = $scope.quotation.files[i];
								frmData.append("titlePath", filepaths);
								frmData.append("quotationNo", quotationNo);

							}
						}

						$.ajax({
							type : "POST",
							url : "app/deadFreightQuotation/updateuploadfile",
							data : frmData,
							contentType : false,
							processData : false,
							success : function(result) {
								$state.reload();
							}
						});*/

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

					logger.logSuccess("Data Updated Successfully");
					$location.path('/deadFreightQuotation/view/' + data.lQuotationBean[0].quotationNo);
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
			colHeaders: ["TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45"],
			colWidths: [300, 80, 80, 80, 80, 80, 80, 80],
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
			}, {
				"data": "M45",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
			}, {
				"data": "D20",
				"format": "0.00",
				"type": "numeric"
			}, {
				"data": "D40",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
			}, {
				"data": "D45",
				"format": "0.00",
				"type": "numeric",
				//                    "readOnly": true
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
						$("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

					}

					if (columnHeader == "D20") {
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
						$('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

					}

				}

			}

		});

	}

	//handsontable for weight

	function hideActivePapersWeight(index, handsontable, data, container) {

		var hot = $("#handsonweight" + index).handsontable({
			data: data,
			fillHandle: false,

			minSpareRows: 1,
			colHeaders: ["TYPE", "Rate"],
			colWidths: [300, 80],
			columns: [{

				"data": "Type",
				"type": 'autocomplete',
				"source": $scope.getWeightType,
				"strict": false
			}, {
				"data": "weight",
				"format": "0.00",
				"type": "numeric",
				"default": 0.0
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

	}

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
		$location.path("/deadFreightQuotation/list");

	};

	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
	}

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
							$scope.fileAdded = true;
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
		$scope.tempfilename = [];
		$scope.tempDelfilename = [];
		angular.forEach($scope.files, function(row, index) {
			if (filename != row) {
				$scope.tempfiles.push(row);
			}

		});

		angular.forEach($scope.quotation.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			} else {
				$scope.tempDelfilename.push(row);
			}

		});
		$scope.files = $scope.tempfiles;
		$scope.quotation.files = $scope.tempfilename;
		$scope.delfiles = $scope.tempDelfilename;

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
	/* $scope.$watch('quotation.chargesDetails[trIndex].sector', function(newValue, oldValue) {
		 if (newValue != '' && newValue != undefined) {
			 var data = newValue;
			 $http.post('app/deadFreightQuotation/getServicePort', data).success(function(data) {
				 $scope.quotation.chargesDetails[$scope.$index].portList = data;
			 }).error(function(data) {
 
			 });
		 } else {
			 $scope.quotation.chargesDetails[$scope.$index].portList = [];
			 $scope.quotation.chargesDetails[$scope.$index].pol = '';
			 $scope.quotation.chargesDetails[$scope.$index].pod = '';
		 }
	 });*/

	$scope.$watch('quotation.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			var data = newValue;
			$http.post('app/deadFreightQuotation/getServicePortwithSeq', data).success(function(data) {
				$scope.quotation.chargesDetails[$scope.$index].portList = data;
			}).error(function(data) {

			});
		} else {
			$scope.quotation.chargesDetails[$scope.$index].portList = [];
			$scope.quotation.chargesDetails[$scope.$index].pol = '';
			$scope.quotation.chargesDetails[$scope.$index].pod = '';
		}
	});

	$scope.$watch('quotation.serviceName', function(newValue, oldValue) {


		if (newValue != undefined && newValue != '') {
			$scope.quotation.chargesDetails[$scope.$index].sectorName = newValue;

			// Find the index of the last hyphen
			const lastHyphenIndex = newValue.lastIndexOf('~');

			// Extract the substring to the left of the last hyphe				
			var fName = newValue.substring(0, lastHyphenIndex);
			$scope.quotation.chargesDetails[$scope.$index].sector = fName;
		} else {
			$scope.quotation.chargesDetails[$scope.$index].sector = '';
		}

		//		$http.get('app/commonUtility/getSector').success(function(datas) {
		//			$scope.sectorList = datas.commonUtilityBean;
		//
		//			if (Array.isArray(newValue)) {
		//				if (newValue != []) {
		//					$scope.tempList = [];
		//					//var splittext = $scope.quotation.service.split(",");
		//					angular.forEach(newValue, function(row, index) {
		//						angular.forEach($scope.sectorList, function(row1, index1) {
		//							if (row1.id == row) {
		//								$scope.tempList.push(row1);
		//							}
		//						})
		//						$scope.sectorListNew = $scope.tempList;
		//					})
		//				}
		//			}
		//
		//		}).error(function(data) {
		//
		//		});

	});


	/* $scope.$watch('quotation.chargesDetails[0].pol', function(newValue, oldValue) {
		 if (newValue != '' && newValue != undefined) {
		   if($scope.quotation.oldPol == newValue){
			   $scope.quotation.sailingDate = $scope.quotation.oldDate;
		   }else{
			 
		   }
		 } else {
			 if ($scope.edit) {
 
			 } else {
				 $scope.quotation.sailingDate = '';
			 }
		 }
	 }); */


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

app.controller('DeadFreightQuotationViewCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
	var quotation = $stateParams.quotationNo;

	$scope.lQuotationobj = [];
	$scope.files = [];
	var bean = [];
	$http.post('app/deadFreightQuotation/editQuotationDetails', quotation).success(function(data) {
		console.log(data);
		$scope.lQuotationobj = data.lQuotationBean;
		$scope.filePathdata = data.lQuotationBean[0].filePath;
		$scope.lQuotationobj[0].customer = data.lQuotationBean[0].customer.split(",")
		$scope.lQuotationobj[0].service = data.lQuotationBean[0].service.split(",")
		angular.forEach($scope.lQuotationobj, function(value, index) {

			if (value.option == '1') {
				value.option = 'Multiple Port Pair';
			}
			if (value.option == '2') {
				value.option = 'Round Trip';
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
			$location.path("/deadFreightQuotation/copy/" + $stateParams.quotationNo);
		};

		angular.forEach(data.lQuotationBean[0].lBean, function(value, index) {

			var dummy = value.fileName;

			$scope.files.push(dummy);

		});
		angular.forEach(data.lQuotationBean, function(value, index) {
			if (value.dftype == '1') {
				value.dftype = 'JV with slot operator'
			}
			if (value.dftype == '2') {
				value.dftype = 'MARSALINER with slot operator'
			}
			if (value.dftype == '3') {
				value.dftype = 'DF with MARSALINER'
			}

			if (value.dftype == '4') {
				value.dftype = 'DF with JV'
			}

			if (value.type == '1') {
				value.type = 'BUY'
			}
			if (value.type == '2') {
				value.type = 'SELL'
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
		// $scope.lQuotationobj.files = dum;
		bean.push($scope.lQuotationobj.files);
	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});

	$scope.back = function(quotationForm) {
		$location.path("/deadFreightQuotation/copy/" + $stateParams.quotationNo);
	};

	$scope.cancel = function() {
		$location.path("/deadFreightQuotation/list");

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

		$http.post('app/deadFreightQuotation/popupcontrolctrl', $scope.quotation).success(function(result) {
			if (result.success) {
				logger.logSuccess(result.message);
				if ($scope.quotation.holdRls == 'H') {
					// $scope.rowCollection[$scope.index].holdrelease = true;
					$scope.selectedQuotation.holdrelease = true;
				} else if ($scope.quotation.holdRls == 'R') {
					// $scope.rowCollection[$scope.index].holdrelease = false;
					$scope.selectedQuotation.holdrelease = false;
				}
				ngDialog.close();
			} else {
				let errorMsg = "Unable to Save";
				if (result.message == "Hold and Release user must be same") {
					errorMsg = result.message;
				}
				logger.logError(errorMsg);
				ngDialog.close();
			}

		}).error(function(result) {
			logger.logError("Unable to Save");
			ngDialog.close();
		})

	}



});

