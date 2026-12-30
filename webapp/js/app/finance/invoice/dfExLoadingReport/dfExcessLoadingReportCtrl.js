app.controller('dfExcessLoadingReportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state, sharedProperties,
	$modal, $location, $sce, $filter, $timeout) {

	$scope.vesselList = [];
	$scope.sectorList = [];
	$scope.voyageList = [];
	$scope.voyagePolList = [];
	$scope.mloList = [];
	$scope.searchList = [];
	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;
	$scope.BoxFlag = false;

	$scope.dfexLoading = {
		vessel: '',
		voyageid: '',
		fileName: '',
		filePath: '',
		pol: '',
		mlo: '',
		saildate: '',
		sectorid: '',
		fromDate: '',
		toDate: '',
		loadingMtyTeus: '',
		LoadingLadenTues: '',
		week: '',
		remarks: '',
		subslot: ''

	};

	$scope.ctrlPass = {
		voyageid: '',
		mlo: '',
		saildate: '',
		sectorid: ''

	};

	$('#tdr_sailDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$('#tdr_fromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$('#tdr_toDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	});

	$scope.weekList = [{
		id: '01',
		text: '01'
	}, {
		id: '02',
		text: '02'
	}, {
		id: '03',
		text: '03'
	}, {
		id: '04',
		text: '04'
	}, {
		id: '05',
		text: '05'
	}, {
		id: '06',
		text: '06'
	}, {
		id: '07',
		text: '07'
	}, {
		id: '08',
		text: '08'
	}, {
		id: '09',
		text: '09'
	}, {
		id: '10',
		text: '10'
	}, {
		id: '11',
		text: '11'
	}, {
		id: '12',
		text: '12'
	}, {
		id: '13',
		text: '13'
	}, {
		id: '14',
		text: '14'
	}, {
		id: '15',
		text: '15'
	}, {
		id: '16',
		text: '16'
	}, {
		id: '17',
		text: '17'
	}, {
		id: '18',
		text: '18'
	}, {
		id: '19',
		text: '19'
	}, {
		id: '20',
		text: '20'
	}, {
		id: '21',
		text: '21'
	}, {
		id: '22',
		text: '22'
	}, {
		id: '23',
		text: '23'
	}, {
		id: '24',
		text: '24'
	}, {
		id: '25',
		text: '25'
	}, {
		id: '26',
		text: '26'
	}, {
		id: '27',
		text: '27'
	}, {
		id: '28',
		text: '28'
	}, {
		id: '29',
		text: '29'
	}, {
		id: '30',
		text: '30'
	}, {
		id: '31',
		text: '31'
	}, {
		id: '32',
		text: '32'
	}, {
		id: '33',
		text: '33'
	}, {
		id: '34',
		text: '34'
	}, {
		id: '35',
		text: '35'
	}, {
		id: '36',
		text: '36'
	}, {
		id: '37',
		text: '37'
	}, {
		id: '38',
		text: '38'
	}, {
		id: '39',
		text: '39'
	}, {
		id: '40',
		text: '40'
	}, {
		id: '41',
		text: '41'
	}, {
		id: '42',
		text: '42'
	}, {
		id: '43',
		text: '43'
	}, {
		id: '44',
		text: '44'
	}, {
		id: '45',
		text: '45'
	}, {
		id: '46',
		text: '46'
	}, {
		id: '47',
		text: '47'
	}, {
		id: '48',
		text: '48'
	}, {
		id: '49',
		text: '49'
	}, {
		id: '50',
		text: '50'
	}, {
		id: '51',
		text: '51'
	}, {
		id: '52',
		text: '52'
	}];

	$scope.getDropDownValue = function() {

		$http.get('app/commonUtility/getSectorList').success(function(data) {
			$scope.sectorList = data;
		});

		$http.get('app/commonUtility/getPortList').success(function(data) {
			$scope.voyagePolList = data;
		});

		$http.get('app/commonUtility/getCustomerList').success(function(datas) {
			$scope.mloList = datas;
		});

	}

	$scope.getDropDownValue();


	$scope.$watch('dfexLoading.sectorid', function(newValue, oldValue) {
		$http.get('app/commonUtility/getSectorVessel?sectorCode=' + newValue).success(function(data) {
			$scope.vesselList = data;
		});
	});

	$scope.$watch('dfexLoading.vessel', function(newValue, oldValue) {
		$scope.dfexLoading.voyageid = ''
		$scope.voyageList = [];
		if (newValue != '') {
			$scope.onChangeVesselNew($scope.dfexLoading.vessel);
		}
	});

	//Get Voyage dropDown
	$scope.onChangeVesselNew = function(vessel) {
		$http.get('app/dfexclusion/voyageList?vesselCode=' + vessel).success(function(data) {
			$scope.voyageList = data;
		});
	};

	$scope.$watch('dfexLoading.voyageid', function(newValue, oldValue) {
		if (newValue != undefined && newValue != '') {
			$http.get('app/dfexclusion/getPortByVoyage?voyage=' + newValue).success(function(data) {
				$scope.voyagePolList = data;
			});
		} else {
			$http.get('app/commonUtility/getPortList').success(function(data) {
				$scope.voyagePolList = data;
			});
		}
	});


	$scope.viewReport = function(dfexLoading) {
		$scope.dfexLoading.saildate = $('#sailDate').val();
		$scope.dfexLoading.fromDate = $('#fromDate').val();
		$scope.dfexLoading.toDate = $('#toDate').val();
		$scope.dfexLoading.remarks = 'Filter';
		$scope.dfexLoading.subslot = '';
		$scope.BoxFlag = false;

		//if ($scope.dfexLoading.sectorid != undefined && $scope.dfexLoading.sectorid != '') {
		$http.post('app/dfexclusion/viewSubmitReport', $scope.dfexLoading).success(function(datas) {
			//			if (datas.tfList != null && datas.tfList.length > 0) {
			$scope.searchList = datas.tfList;

			angular.forEach($scope.searchList, function(row, index) {
				if ($scope.dfexLoading.invoiced === 'Y') {
					row.quoteFlag = false;
				} else {
					if (row.quotation_no === 'No Quote') {
						row.quoteFlag = false;
					} else {
						row.quoteFlag = true;
					}
				}
			});
			//			}
		}).error(function(datas) {
		});
		//} else {
		//	logger.logError("Please select Sector!!!");
		//}

	}

	$scope.viewBOXList = function(dfexLoading) {

		$scope.dfexLoading.saildate = $('#sailDate').val();
		$scope.dfexLoading.fromDate = $('#fromDate').val();
		$scope.dfexLoading.toDate = $('#toDate').val();
		$scope.BoxFlag = true;

		if ($scope.dfexLoading.saildate != '' || $scope.dfexLoading.fromDate != '' || $scope.dfexLoading.toDate != '' || $scope.dfexLoading.vessel != ''
			|| $scope.dfexLoading.voyageid != '' || $scope.dfexLoading.mlo != '' || $scope.dfexLoading.week != '') {
			$scope.dfexLoading.remarks = 'Filter';
		} else {
			$scope.dfexLoading.remarks = '';
		}
		$scope.dfexLoading.subslot = 'BOX';

		$http.post('app/dfexclusion/viewBOX', $scope.dfexLoading).success(function(datas) {
			$scope.searchList = datas.tfBoxList;

			angular.forEach($scope.searchList, function(row, index) {
				if ($scope.dfexLoading.invoiced === 'Y') {
					row.quoteFlag = false;
				} else {
					if (row.quotation_no === 'No Quote') {
						row.quoteFlag = false;
					} else {
						row.quoteFlag = true;
					}
				}
			});
		}).error(function(datas) {
		});

	}



	$scope.getViewReport = function(dfexLoading) {
		$scope.dfexLoading.remarks = 'List';
		$scope.dfexLoading.subslot = '';

		$http.post('app/dfexclusion/viewSubmitReport', $scope.dfexLoading).success(function(datas) {
			//			if (datas.tfList != null && datas.tfList.length > 0) {
			$scope.searchList = datas.tfList;

			angular.forEach($scope.searchList, function(row, index) {
				if ($scope.dfexLoading.invoiced === 'Y') {
					row.quoteFlag = false;
				} else {
					if (row.quotation_no === 'No Quote') {
						row.quoteFlag = false;
					} else {
						row.quoteFlag = true;
					}
				}
			});
			//			}
		}).error(function(datas) {
		});


	}
	$scope.getViewReport();

	$scope.exportdfReport = function(bean) {
		$scope.dfexLoading.saildate = $('#sailDate').val();
		$scope.dfexLoading.fromDate = $('#fromDate').val();
		$scope.dfexLoading.toDate = $('#toDate').val();

		if ($scope.dfexLoading.sectorid != undefined && $scope.dfexLoading.sectorid != '') {
			$http.post('app/dfexclusion/generateExcelReport', $scope.dfexLoading).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.dfexLoading.filePath = "filePath/" + data.fileName;
					$scope.dfexLoading.fileName = data.fileName;
					$timeout(function() { $('#excelExportdfexLoading').simulateClick('click') }, 100);
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			logger.logError("Please select Sector!!!");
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

	$scope.generateInvoice = function(objItem) {

		var url = 'app/dfinvoice/dfExcessInvoiceGenerate';
		var viewData = objItem;
		$http.post(url, viewData).success(function(data) {
			if (data.success == true) {
				logger.logSuccess("Invoices generated!");
				$state.reload();
			} else {
				logger.logError("Unable to generate invoice!");
			}
		})

	}

	$scope.view = function(objItem) {
		$scope.ctrlPass.voyageid = objItem.voyageid;
		$scope.ctrlPass.mlo = objItem.customer;
		$scope.ctrlPass.saildate = objItem.dfsailingdate;
		$scope.ctrlPass.subslot = $scope.dfexLoading.subslot;
		sharedProperties.setObject($scope.ctrlPass);
		$state.go('app.finance.invoice.dfExcessLoadingReport.view');
	}

	$scope.viewBOX = function(objItem) {
		$scope.ctrlPass.voyageid = objItem.voyageid;
		$scope.ctrlPass.mlo = objItem.customer;
		$scope.ctrlPass.saildate = objItem.dfsailingdate;
		$scope.ctrlPass.subslot = $scope.dfexLoading.subslot;
		sharedProperties.setObject($scope.ctrlPass);
		$state.go('app.finance.invoice.dfExcessLoadingReport.viewBox');
	}

	$scope.viewApprovedList = function() {
		$state.go('app.finance.invoice.dfExcessLoadingReport.apprlist');
	}

});

app.controller('dfExcessLoadingReportViewCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout, $stateParams, $controller, sharedProperties) {

	var obj = sharedProperties.getObject();
	var voyageCode = obj.voyageid;
	var mlo = obj.mlo;
	var saildt = obj.saildate;
	$scope.searchList = [];
	$scope.searchList1 = [];
	$scope.dfInvList = [];
	$scope.dfExInvList = [];

	$scope.olddfInvList = [];
	$scope.olddfExInvList = [];
	$scope.oldprovamt = '';

	$scope.excJv = '';
	$scope.exc_quot = '';
	$scope.temp = false;

	$scope.viewData = {
		voyageid: voyageCode,
		customer: mlo,
		saildate: saildt,
		quotNo: '',
		filePath: '',
		fileName: '',
		method: 'view',
		quotation_no: '',
		prov_amount: 0,
		jvDate: '',
		jv_number: '',
		subslot: obj.subslot,
		draftFlag: 'N',
		draftFlag1: 'N',
		changeDF: '',
		changeExDf: '',
		exc_quot: ''
	}


	$scope.getView = function() {

		$http.post('app/dfexclusion/viewLoading', $scope.viewData).success(function(datas) {
			
			if(!datas.errors[0]) {
				
			$scope.searchList = datas.tfList;
			$scope.searchList1 = datas.tfList1;
			$scope.dfInvList = datas.invList;
			$scope.provamt = datas.provamt;
			$scope.excJv = datas.exc_jv_number;
			$scope.exc_quot = datas.exc_quot;
			$scope.dfExInvList = datas.invList1;

			$scope.olddfInvList = angular.copy($scope.dfInvList);
			$scope.olddfExInvList = angular.copy($scope.dfExInvList);
			$scope.oldprovamt = angular.copy($scope.provamt);
			
			// If the minimum sailing date is not matched then the date will be update here
			$scope.viewData.saildate = datas.updatedSailingDate;
			// If the minimum sailing date is not matched then the date will be update here

			angular.forEach($scope.dfInvList, function(row, index) {

				$scope.viewData.quotNo = row.quotation_no;
				if (row.prov_amount != 0 && (row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')) {
					$scope.temp = true;
				}

			});

			if (!$scope.temp) {
				if ($scope.provamt >= 0 && ($scope.excJv == undefined || $scope.excJv == '' || $scope.excJv == '-')) {
					$scope.temp = true;
				} else {
					$scope.temp = false;
				}

				if ($scope.dfExInvList != undefined && $scope.dfExInvList != null && $scope.dfExInvList != []) {

					angular.forEach($scope.dfExInvList, function(row, index) {

						if (row.prov_amount != 0 && (row.exc_jv_number == undefined || row.exc_jv_number == '' || row.exc_jv_number == '-')) {
							$scope.temp = true;
						}

					});

				}

			}
			
			} else {
				logger.logError(datas.errors[0]);
				$state.go('app.finance.invoice.dfExcessLoadingReport');
			}

		}).error(function(datas) {
		});

	};

	$scope.getView();

	$scope.export = function(robreport) {

		$scope.viewData.voyage = $scope.viewData.voyageid;

		$http.post("app/deadFreightProvision/excessExport", $scope.viewData).success(function(data) {

			if (data.success == true) {
				logger.logSuccess("Report Exported successfully!");
				$scope.viewData.filePath = "filePath/" + data.fileName;
				$scope.viewData.fileName = data.fileName;
				$timeout(function() { $('#excelExportDF').simulateClick('click') }, 100);
				$timeout(function() { $state.reload() }, 200);

			} else {
				if (data.message != "") {
					logger.logError(data.message);
				} else {
					logger.logError("Error while Export!");
				}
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
					this.click();
				}
			});
		}
	}

	$scope.provamtCheck = function(amt) {
		$scope.provamt = amt;
	}

	/*$scope.viewReport = function(objItem) {
		$state.go('app.finance.transaction.journalvoucher.copyJV', { cust: $scope.viewData.customer, voyage: $scope.viewData.voyageid });
	}*/

	$scope.openDatePopup = function(trxIndex, objBean, cycle) {
		$scope.poplist = {
			jvcycle: cycle,
			trxInd: trxIndex,
			jvDate: ''
		};
		$('#approvebutton').attr('disabled', true);
		ngDialog.open({
			scope: $scope,
			template: 'estimateacctposting',
			controller: $controller('dfJVpopupCtrl', {
				$scope: $scope
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false,
			preCloseCallback: $scope.getList
		});
	}

});

app.controller('dfExcessLoadingReportBoxViewCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout, $stateParams, $controller, sharedProperties) {

	var obj = sharedProperties.getObject();
	var voyageCode = obj.voyageid;
	var mlo = obj.mlo;
	var saildt = obj.saildate;

	$scope.searchList = [];
	$scope.searchList1 = [];
	$scope.searchList2 = [];
	$scope.searchList3 = [];

	$scope.dfInvList = [];
	$scope.dfInvList1 = [];
	$scope.dfInvList2 = [];
	$scope.dfInvList3 = [];

	$scope.dfExInvList = [];
	$scope.dfExInvList1 = [];
	$scope.dfExInvList2 = [];
	$scope.dfExInvList3 = [];

	$scope.olddfInvList = [];
	$scope.olddfExInvList = [];
	$scope.olddfInvList1 = [];
	$scope.olddfExInvList1 = [];
	$scope.olddfInvList2 = [];
	$scope.olddfExInvList2 = [];
	$scope.olddfInvList3 = [];
	$scope.olddfExInvList3 = [];

	$scope.oldprovamt = '';

	$scope.excJv = '';
	$scope.temp = false;
	$scope.temp1 = false;
	$scope.temp2 = false;
	$scope.temp3 = false;


	$scope.portlist1 = ['SAGT', 'INIXE'];
	$scope.portlist2 = ['INIXE', 'SAGT'];
	$scope.portlist3 = ['SAGT', 'INCOK'];
	$scope.portlist4 = ['INCOK', 'SAGT'];

	$scope.viewData = {
		voyageid: voyageCode,
		customer: mlo,
		saildate: saildt,
		quotNo: '',
		filePath: '',
		fileName: '',
		method: 'view',
		quotation_no: '',
		prov_amount: 0,
		jvDate: '',
		jv_number: '',
		subslot: obj.subslot,
		draftFlag: 'N',
		draftFlag1: 'N',
		changeDF: '',
		changeExDf: '',
		portlist: [],
		exc_quot: ''
	}


	const tabs = document.querySelectorAll('.tab_btn');
	const all_contents = document.querySelectorAll('.content');

	tabs.forEach((tab, index) => {
		tab.addEventListener('click', (e) => {
			tabs.forEach(tab => { tab.classList.remove('active') });
			tab.classList.add('active');

			all_contents.forEach(content => { content.classList.remove('active') });
			all_contents[index].classList.add('active');
		})

	});

	$scope.getView = function() {

		$http.post('app/dfexclusion/viewLoading', $scope.viewData).success(function(datas) {
			
			$scope.searchList = datas.tfList;
			$scope.searchList1 = datas.tfList1;
			$scope.searchList2 = datas.tfList2;
			$scope.searchList3 = datas.tfList3;
			$scope.dfInvList = datas.invList;
			$scope.dfInvList1 = datas.invList1;
			$scope.dfInvList2 = datas.invList2;
			$scope.dfInvList3 = datas.invList3;
			$scope.dfExInvList = datas.exinvList;
			$scope.dfExInvList2 = datas.exinvList2;
			$scope.dfExInvList3 = datas.exinvList3;
			$scope.dfExInvList1 = datas.exinvList1;

			$scope.olddfInvList = angular.copy($scope.dfInvList);
			$scope.olddfExInvList = angular.copy($scope.dfExInvList);
			$scope.olddfInvList1 = angular.copy($scope.dfInvList1);
			$scope.olddfExInvList1 = angular.copy($scope.dfExInvList1);
			$scope.olddfInvList2 = angular.copy($scope.dfInvList2);
			$scope.olddfExInvList2 = angular.copy($scope.dfExInvList2);
			$scope.olddfInvList3 = angular.copy($scope.dfInvList3);
			$scope.olddfExInvList3 = angular.copy($scope.dfExInvList3);

			// First set
			angular.forEach($scope.dfInvList, function(row, index) {

				$scope.viewData.quotNo = row.quotation_no;
				if (row.prov_amount != 0 && (row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')) {
					$scope.temp = true;
				}

			});

			if (!$scope.temp) {

				if ($scope.dfExInvList != undefined && $scope.dfExInvList != null && $scope.dfExInvList != []) {

					angular.forEach($scope.dfExInvList, function(row, index) {

						if (row.prov_amount != 0 && (row.exc_jv_number == undefined || row.exc_jv_number == '' || row.exc_jv_number == '-')) {
							$scope.temp = true;
						}

					});

				}

			}

			//Second set
			angular.forEach($scope.dfInvList1, function(row, index) {

				$scope.viewData.quotNo = row.quotation_no;
				if (row.prov_amount != 0 && (row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')) {
					$scope.temp1 = true;
				}

			});

			if (!$scope.temp1) {

				if ($scope.dfExInvList1 != undefined && $scope.dfExInvList1 != null && $scope.dfExInvList1 != []) {

					angular.forEach($scope.dfExInvList1, function(row, index) {

						if (row.prov_amount != 0 && (row.exc_jv_number == undefined || row.exc_jv_number == '' || row.exc_jv_number == '-')) {
							$scope.temp1 = true;
						}

					});

				}

			}

			//Third set
			angular.forEach($scope.dfInvList2, function(row, index) {

				$scope.viewData.quotNo = row.quotation_no;
				if (row.prov_amount != 0 && (row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')) {
					$scope.temp2 = true;
				}

			});

			if (!$scope.temp2) {

				if ($scope.dfExInvList2 != undefined && $scope.dfExInvList2 != null && $scope.dfExInvList2 != []) {

					angular.forEach($scope.dfExInvList2, function(row, index) {

						if (row.prov_amount != 0 && (row.exc_jv_number == undefined || row.exc_jv_number == '' || row.exc_jv_number == '-')) {
							$scope.temp2 = true;
						}

					});

				}

			}

			//Fourth set
			angular.forEach($scope.dfInvList3, function(row, index) {

				$scope.viewData.quotNo = row.quotation_no;
				if (row.prov_amount != 0 && (row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')) {
					$scope.temp3 = true;
				}

			});

			if (!$scope.temp3) {

				if ($scope.dfExInvList3 != undefined && $scope.dfExInvList3 != null && $scope.dfExInvList3 != []) {

					angular.forEach($scope.dfExInvList3, function(row, index) {

						if (row.prov_amount != 0 && (row.exc_jv_number == undefined || row.exc_jv_number == '' || row.exc_jv_number == '-')) {
							$scope.temp3 = true;
						}

					});

				}

			}
			
		}).error(function(datas) {
		});

	};

	$scope.getView();

	$scope.export = function(robreport, portlist) {

		$scope.viewData.voyage = $scope.viewData.voyageid;
		$scope.viewData.portlist = angular.copy(portlist);

		$http.post("app/deadFreightProvision/excessExport", $scope.viewData).success(function(data) {

			if (data.success == true) {
				logger.logSuccess("Report Exported successfully!");
				$scope.viewData.filePath = "filePath/" + data.fileName;
				$scope.viewData.fileName = data.fileName;
				$timeout(function() { $('#excelExportDF').simulateClick('click') }, 100);
				$timeout(function() { $state.reload() }, 200);

			} else {
				if (data.message != "") {
					logger.logError(data.message);
				} else {
					logger.logError("Error while Export!");
				}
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
					this.click();
				}
			});
		}
	}

	$scope.provamtCheck = function(amt) {
		$scope.provamt = amt;
	}

	/*$scope.viewReport = function(objItem) {
		$state.go('app.finance.transaction.journalvoucher.copyJV', { cust: $scope.viewData.customer, voyage: $scope.viewData.voyageid });
	}*/

	$scope.openDatePopup = function(trxIndex, objBean, portlist) {

		$scope.viewData.portlist = angular.copy(portlist);

		$scope.poplist = {
			jvcycle: '',
			trxInd: trxIndex,
			jvDate: ''
		};
		$('#approvebutton').attr('disabled', true);
		ngDialog.open({
			scope: $scope,
			template: 'estimateacctposting',
			controller: $controller('dfJVpopupCtrl', {
				$scope: $scope
			}),
			className: 'ngdialog-theme-plain',
			showClose: false,
			closeByDocument: false,
			closeByEscape: false,
			preCloseCallback: $scope.getList
		});
	}

});

app.controller('dfJVpopupCtrl', function($scope, $rootScope, sharedProperties,
	logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, ngDialog, $timeout, $state) {
	$timeout(function() {
		$('#estimate_approve_Date').datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false
		});
	}, 500);

	$scope.confirm = function() {
		$scope.poplist.jvDate = $('#approvedDt').val();
		if ($scope.poplist.jvDate == '' || $scope.poplist.jvDate == null) {
			logger.logError("Please select date.");
		}
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.viewReport($scope.poplist.jvDate);
			ngDialog.close();
		}

	}

	$scope.viewReport = function(pdate) {

		var list1 = [];
		var list2 = [];
		var list3 = [];
		var list4 = [];

		if ($scope.viewData.subslot != 'BOX') {
			list1 = angular.copy($scope.dfInvList);
		} else {

			if ($scope.poplist.trxInd == 1) {
				list1 = angular.copy($scope.dfInvList);
				list2 = angular.copy($scope.olddfInvList);
				list3 = angular.copy($scope.dfExInvList);
				list4 = angular.copy($scope.olddfExInvList);
			}
			if ($scope.poplist.trxInd == 2) {
				list1 = angular.copy($scope.dfInvList1);
				list2 = angular.copy($scope.olddfInvList1);
				list3 = angular.copy($scope.dfExInvList1);
				list4 = angular.copy($scope.olddfExInvList1);
			}
			if ($scope.poplist.trxInd == 3) {
				list1 = angular.copy($scope.dfInvList2);
				list2 = angular.copy($scope.olddfInvList2);
				list3 = angular.copy($scope.dfExInvList2);
				list4 = angular.copy($scope.olddfExInvList2);
			}
			if ($scope.poplist.trxInd == 4) {
				list1 = angular.copy($scope.dfInvList3);
				list2 = angular.copy($scope.olddfInvList3);
				list3 = angular.copy($scope.dfExInvList3);
				list4 = angular.copy($scope.olddfExInvList3);
			}


		}

		angular.forEach(list1, function(row, index) {
			if (row.prov_amount > 0 && row.inv_amount == 0 && (row.jv_number == undefined || row.jv_number == null || row.jv_number == '')) {
				if ($scope.viewData.subslot != 'BOX') {
					$scope.viewData.quotation_no = row.quotation_no;
				} else {
					if ($scope.viewData.quotation_no == '') {
						$scope.viewData.quotation_no = row.quotation_no;
					} else {
						$scope.viewData.quotation_no += ',' + row.quotation_no;
					}
				}
			} else {
				if ($scope.viewData.subslot != 'BOX') {
					if (row.invoice_no != undefined && row.invoice_no != null && row.invoice_no != '' && row.invoice_no != '-') {
						$scope.viewData.jv_number = row.invoice_no;
						$scope.viewData.quotation_no = row.quotation_no;
					} else {
						$scope.viewData.jv_number = row.jv_number;
						$scope.viewData.quotation_no = row.quotation_no;
					}
				} else {
					if (row.invoice_no != undefined && row.invoice_no != null && row.invoice_no != '' && row.invoice_no != '-') {
						$scope.viewData.jv_number = row.invoice_no;
						if ($scope.viewData.quotation_no == '') {
							$scope.viewData.quotation_no = row.quotation_no;
						} else {
							$scope.viewData.quotation_no += ',' + row.quotation_no;
						}
					} else {
						$scope.viewData.jv_number = row.jv_number;
						if ($scope.viewData.quotation_no == '') {
							$scope.viewData.quotation_no = row.quotation_no;
						} else {
							$scope.viewData.quotation_no += ',' + row.quotation_no;
						}
					}
				}
			}
		});

		if ($scope.provamt > 0 && ($scope.excJv == '' || $scope.excJv == '-')) {
			$scope.viewData.prov_amount = $scope.provamt;
			$scope.viewData.exc_quot = $scope.exc_quot;
		}
		
		$scope.viewData.jvDate = pdate;

		if($scope.viewData.subslot != 'BOX'){
		// Compare the amounts and get the flag
		let isAmountDifferent = compareLists($scope.olddfInvList, $scope.dfInvList);
		let isAmountDifferent1 = compareAmounts($scope.oldprovamt, $scope.provamt);
		
		$scope.viewData.draftFlag = isAmountDifferent == false?'N':'Y';
		$scope.viewData.draftFlag1 = isAmountDifferent1 == false?'N':'Y';
		
		}else {
			
		// Compare the amounts and get the flag
		compareLists1(list2, list1);
		compareLists2(list4, list3);
		
		}

		$http.post('app/dfexclusion/dfJvInsert', $scope.viewData).success(function(result) {
			if (result.success) {
				logger.logSuccess("Journal Voucher added successfully - " + result.journalNo);
				$state.reload();
				if (!result.journalNo.includes("/")) {
					var journalNo = result.journalNo.split(' - ');
					var url = 'app/journalVoucher/print?journalNo=' + journalNo[1];
					var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
					wnd.print();
				}
			} else {
				if (result.message != null)
					logger.logError(result.message);
				else
					logger.logError("Journal Voucher unable to add..!");
			}
		}).error(function(data) {
			console.log("data" + data);
		});



	};

	// Function to compare the amount property and set a flag
	function compareAmounts(oldObject, newObject) {
		let flag = false;
		if (oldObject !== newObject) {
			flag = true;
			$scope.viewData.changeExDf = newObject;
		}
		return flag;
	}

	// Function to find an object in a list by the 'pol' property
	function findObjectByPol(list, quotation_no) {
		return list.find(obj => obj.quotation_no === quotation_no);
	}

	// Function to compare lists and set a flag if amounts differ
	function compareLists(oldList, newList) {
		let flag = false;

		oldList.forEach(oldObj => {
			let newObj = findObjectByPol(newList, oldObj.quotation_no);
			if (newObj && oldObj.prov_amount !== newObj.prov_amount) {
				flag = true;
				$scope.viewData.changeDF = newObj.prov_amount;
			}
		});

		return flag;
	}

	function compareLists1(oldList, newList) {
		let flag = false;
		$scope.viewData.draftFlag = '';

		oldList.forEach(oldObj => {
			let newObj = findObjectByPol(newList, oldObj.quotation_no);
			if (newObj && oldObj.prov_amount !== newObj.prov_amount) {
				if ($scope.viewData.draftFlag == '') {
					$scope.viewData.draftFlag = 'Y';
					$scope.viewData.changeDF = newObj.prov_amount;
				} else {
					$scope.viewData.draftFlag = $scope.viewData.draftFlag + ',' + 'Y';
					$scope.viewData.changeDF = $scope.viewData.changeDF + ',' + newObj.prov_amount;
				}
			} else {
				if ($scope.viewData.draftFlag == '') {
					$scope.viewData.draftFlag = 'N';
					$scope.viewData.changeDF = newObj.prov_amount;
				} else {
					$scope.viewData.draftFlag = $scope.viewData.draftFlag + ',' + 'N';
					$scope.viewData.changeDF = $scope.viewData.changeDF + ',' + newObj.prov_amount;
				}
			}
		});

		return flag;
	}

	function compareLists2(oldList, newList) {
		let flag = false;
		$scope.viewData.draftFlag1 = '';

		oldList.forEach(oldObj => {
			let newObj = findObjectByPol(newList, oldObj.quotation_no);
			if (newObj && oldObj.prov_amount !== newObj.prov_amount) {
				if ($scope.viewData.draftFlag1 == '') {
					$scope.viewData.draftFlag1 = 'Y';
					$scope.viewData.changeExDf = newObj.prov_amount;
				} else {
					$scope.viewData.draftFlag1 = $scope.viewData.draftFlag1 + ',' + 'Y';
					$scope.viewData.changeExDf = $scope.viewData.changeExDf + ',' + newObj.prov_amount;
				}
			} else {
				if ($scope.viewData.draftFlag1 == '') {
					$scope.viewData.draftFlag1 = 'N';
					$scope.viewData.changeExDf = newObj.prov_amount;
				} else {
					$scope.viewData.draftFlag1 = $scope.viewData.draftFlag1 + ',' + 'N';
					$scope.viewData.changeExDf = $scope.viewData.changeExDf + ',' + newObj.prov_amount;
				}
			}
			$scope.viewData.prov_amount = oldObj.prov_amount;
		});

		return flag;
	}



	$scope.closePopup = function() {
		ngDialog.close();
		$('#approvebutton').attr('disabled', false);
	}
});

app.controller('dfExcessLoadingReportJVCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout, $stateParams) {

	var mlo = $stateParams.cust;
	var voyage = $stateParams.voyage;

	$scope.journalVoucher = {
		jvDate: '', jvNumber: '', narration: '', company: 'C0001', companyCode: 'C0001', companyLocation: '', dataOfIssue: '', approveDate: '', autoFlag: 'No',
		tables: [], files: [], userId: '', createdBy: '', customer: mlo, voyageCode: voyage
	}

	if (mlo == undefined || mlo == '' || mlo == null || voyage == undefined || voyage == '' || voyage == null) {
		$scope.isEdit = false;
	} else {

		$http.get('app/journalVoucher/getJournalVoucherDataForExcessDF?mlo=' + mlo + '&voyage=' + voyage).success(function(data) {

			$scope.journalVoucher = angular.copy(data);
			$scope.journalVoucher.tables = [];
			angular.forEach(data.tables, function(row, rowindex) {
				$scope.journalVoucher.tables.push(row);
			});
			$scope.totalCalculation();

		}).error(function(data) {
		});
	}

	$scope.totalCalculation = function() {
		$scope.totaltcDebit = 0.0;
		$scope.totalbcDebit = 0.0;
		$scope.totaltcCredit = 0.0;
		$scope.totalbcCredit = 0.0;
		angular.forEach($scope.journalVoucher.tables, function(row, rowindex) {
			$scope.totaltcDebit = (parseFloat($scope.totaltcDebit) + parseFloat(row.tcDebitAmount)).toFixed(2);
			$scope.totalbcDebit = (parseFloat($scope.totalbcDebit) + parseFloat(row.bcDebitAmount)).toFixed(2);
			$scope.totaltcCredit = (parseFloat($scope.totaltcCredit) + parseFloat(row.tcCreditAmount)).toFixed(2);
			$scope.totalbcCredit = (parseFloat($scope.totalbcCredit) + parseFloat(row.bcCreditAmount)).toFixed(2);
		});
	}

	$scope.TCtoBCAmountCalculationForPartyAccountDetTbl = function(tcDebitAmount, trIndex, row) {

		if ($scope.journalVoucher.autoFlag == "true") {
			$scope.totalCalculation();
		} else {
			if (row.exchangeRate != 0 && row.exchangeRate != "") {
				var bcDebitAmount = Number(parseFloat(tcDebitAmount) / parseFloat(row.exchangeRate));
				row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
				$scope.totalCalculation();
			}
			else {
				row.exgRate = 1.0;
				var bcDebitAmount = Number(parseFloat(tcDebitAmount) / row.exchangeRate);
				row.bcDebitAmount = parseFloat(bcDebitAmount).toFixed(2);
				$scope.totalCalculation();
			}
		}

	}

	//tc to bc credit amount calculation on detail table
	$scope.TCtoBCAmountCalculation = function(tcCreditAmount, trIndex, row) {

		if ($scope.journalVoucher.autoFlag == "true") {
			$scope.totalCalculation();
		} else {

			if (row.exchangeRate != 0 && row.exchangeRate != "") {
				var bcCreditAmount = Number(parseFloat(tcCreditAmount) / parseFloat(row.exchangeRate));
				row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
				$scope.totalCalculation();
			}
			else {
				row.exgRate = 1.0;
				var bcCreditAmount = Number(parseFloat(tcCreditAmount) / row.exchangeRate);
				row.bcCreditAmount = parseFloat(bcCreditAmount).toFixed(2);
				$scope.totalCalculation();
			}

		}

	}

	/**
	 * bc to tc amount calculation on detail table
	 */
	$scope.BCtoTCAmountCalculationForPartyAccountDetTbl = function(bcDebitAmount, trIndex, row) {

		if ($scope.journalVoucher.autoFlag == "true") {
			$scope.totalCalculation();
		} else {

			if (bcDebitAmount != undefined && bcDebitAmount != 0 && bcDebitAmount != '') {
				if (row.tcDebitAmount != undefined && row.tcDebitAmount != 0 && row.tcDebitAmount != "") {
					var tcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
					row.tcDebitAmount = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(2);
					$scope.totalCalculation();
				}
				else if (row.exchangeRate != undefined && row.exchangeRate != 0 && row.exchangeRate != "") {
					var tcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
					row.tcDebitAmount = parseFloat($scope.checkIsNaN(tcDebitAmount)).toFixed(3);
					$scope.totalCalculation();
				} else {
					row.exchangeRate = 1;
					var bcDebitAmount = Number((parseFloat(bcDebitAmount) * row.exchangeRate));
					row.tcDebitAmount = parseFloat($scope.checkIsNaN(bcDebitAmount)).toFixed(3);
					$scope.totalCalculation();
				}
			}

		}
	}

	/**
	 * bc to tc credit amount calculation on detail table
	 */
	$scope.BCtoTCAmountCalculation = function(bcCreditAmount, trIndex, row) {

		if ($scope.journalVoucher.autoFlag == "true") {
			$scope.totalCalculation();
		} else {

			if (bcCreditAmount != undefined && bcCreditAmount != 0 && bcCreditAmount != '') {
				if (row.tcCreditAmount != undefined && row.tcCreditAmount != 0 && row.tcCreditAmount != "") {
					var tcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
					row.tcCreditAmount = parseFloat($scope.checkIsNaN(tcCreditAmount)).toFixed(3);
					$scope.totalCalculation();
				}
				else if (row.exchangeRate != undefined && row.exchangeRate != 0 && row.exchangeRate != "") {
					var tcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
					row.tcCreditAmount = parseFloat($scope.checkIsNaN(tcCreditAmount)).toFixed(3);
					$scope.totalCalculation();
				} else {
					row.exchangeRate = 1;
					var bcCreditAmount = Number((parseFloat(bcCreditAmount) * row.exchangeRate));
					row.tcCreditAmount = parseFloat($scope.checkIsNaN(bcCreditAmount)).toFixed(3);
					$scope.totalCalculation();
				}
			}
		}
	}

	$scope.checkIsNaN = function(value) {
		if (isNaN(value))
			value = 0

		return value;
	}

	$scope.cancel = function() {
		$state.go('app.finance.invoice.dfExcessLoadingReport.view', { voyageCode: voyage, mlo: mlo });
	}




});

app.controller('dfExcessLoadingReportApprCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout, $stateParams, $controller) {

	$scope.approvedList = [];


	$scope.getView = function() {

		$http.post('app/dfexclusion/viewApprovedLoading', $scope.viewData).success(function(datas) {
			$scope.approvedList = datas.tfList;
		}).error(function(datas) {
		});

	};

	$scope.getView();

	$scope.cancelConfirm = function() {
		$state.go('app.finance.invoice.dfExcessLoadingReport');
	}



});