app.controller('dfPurchaseLoadingReportCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout,$controller,sharedProperties) {

	$scope.vesselList = [];
	$scope.sectorList = [];
	$scope.voyageList = [];
	$scope.voyagePolList = [];
	$scope.supplierList = [];
	$scope.searchList = [];
	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;

	$scope.dfexLoading = {
		vessel: '',
		voyageid: '',
		fileName: '',
		filePath: '',
		pol: '',
		supplier: '',
		saildate: '',
		sectorid: '',
		fromDate: '',
		toDate: '',
		loadingMtyTeus: '',
		LoadingLadenTues: '',
		week: ''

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

		$http.get('app/commonUtility/getSupplierList').success(function(datas) {
			$scope.supplierList = datas;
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
		$http.get('app/dfPurchaseLoading/voyageList?vesselCode=' + vessel).success(function(data) {
			$scope.voyageList = data;
		});
	};

	$scope.$watch('dfexLoading.voyageid', function(newValue, oldValue) {
		if (newValue != undefined && newValue != '') {
			$http.get('app/dfPurchaseLoading/getPortByVoyage?voyage=' + newValue).success(function(data) {
				$scope.voyagePolList = data;
			});
		} else {
			$http.get('app/commonUtility/getPortList').success(function(data) {
				$scope.voyagePolList = data;
			});
		}
	});


	$scope.viewReportFilter = function(dfexLoading) {
		$scope.dfexLoading.saildate = $('#sailDate').val();
		$scope.dfexLoading.fromDate = $('#fromDate').val();
		$scope.dfexLoading.toDate = $('#toDate').val();

		//if ($scope.dfexLoading.sectorid != undefined && $scope.dfexLoading.sectorid != '') {
		$http.post('app/dfPurchaseLoading/viewSubmitReport', $scope.dfexLoading).success(function(datas) {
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



	$scope.getViewReport = function(dfexLoading) {
		$scope.dfexLoading.saildate = $('#sailDate').val();
		$scope.dfexLoading.fromDate = $('#fromDate').val();
		$scope.dfexLoading.toDate = $('#toDate').val();


		$http.post('app/dfPurchaseLoading/viewSubmitReport', $scope.dfexLoading).success(function(datas) {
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
			$http.post('app/dfPurchaseLoading/generateExcelReport', $scope.dfexLoading).success(function(data) {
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

	$scope.ctrlPass = {
		voyageid: '',
		supplier: '',
		saildate: '',
		sector: '',
		supplierName: ''

	};

	$scope.view = function(objItem) {
		$scope.ctrlPass.voyageid = objItem.voyageid;
		$scope.ctrlPass.sector = objItem.sectorid;
		$scope.ctrlPass.supplier = objItem.accountCode;
		$scope.ctrlPass.saildate = objItem.dfsailingdate;
		$scope.ctrlPass.supplierName = objItem.supplier;
		sharedProperties.setObject($scope.ctrlPass);
		$state.go('app.finance.invoice.dfPurchaseLoadingReport.view');
	}

});


app.controller('dfPurchaseLoadingReportViewCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state,
	$modal, $location, $sce, $filter, $timeout, $stateParams,$controller,sharedProperties) {

var obj = sharedProperties.getObject();
	var voyageCode = obj.voyageid;
	var supplier = obj.supplier;
	var sector = obj.sector;
	var supplierName = obj.supplierName;
	var saildt = obj.saildate;
	
	$scope.searchList = [];
	$scope.excJv = '';
	$scope.temp = false;
	$scope.olddfInvList=[];
	$scope.oldprovamt = '';

	$scope.viewData = {
		voyageid: voyageCode,
		supplier: supplier,
		supplierName:supplierName,
		sectorid:sector,
		saildate: saildt,
		quotNo:'',
		filePath: '',
		fileName: '',
		method: 'view',
		quotation_no:'',
		prov_amount:0,
		jvDate: '',
		jv_number:'',
		draftFlag: 'N',
		draftFlag1: 'N',
		changeDF: '',
		changeExDf: ''
	}


	$scope.getView = function() {

		$http.post('app/dfPurchaseLoading/viewLoading', $scope.viewData).success(function(datas) {
			$scope.searchList = datas.tfList;
			$scope.dfInvList = datas.invList;
			$scope.provamt = datas.provamt;
			$scope.excJv = datas.exc_jv_number;
			
			$scope.olddfInvList = angular.copy($scope.dfInvList);
			$scope.oldprovamt = angular.copy($scope.provamt);
			
			
			angular.forEach($scope.dfInvList,function(row,index){
				
				$scope.viewData.quotNo = row.quotation_no;
				if(row.prov_amount != 0 && (row.jv_number == null || row.jv_number == undefined || row.jv_number == '' || row.jv_number == '-')){
					$scope.temp = true;
				}
				
			});
			
			if(!$scope.temp){
			if($scope.provamt > 0 && ($scope.excJv == undefined || $scope.excJv == '' || $scope.excJv == '-')){
				$scope.temp = true;
			}else{
				$scope.temp = false;
			}
			}
			
		}).error(function(datas) {
		});

	};

	$scope.getView();

	$scope.export = function(robreport) {

		$scope.viewData.voyage = $scope.viewData.voyageid;

		$http.post("app/dfPurchaseLoading/excessExport", $scope.viewData).success(function(data) {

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
	
	$scope.provamtCheck = function(amt){
		$scope.provamt = amt;
	}

	$scope.openDatePopup = function(trxIndex, objBean, cycle){
		 $scope.poplist = {
			 jvcycle: cycle,
			 trxInd: trxIndex,
			 jvDate:''
		 }; 
         $('#approvebutton').attr('disabled', true);
              ngDialog.open({
                scope : $scope,
                template : 'estimateacctposting',
                controller : $controller('dfJVPRpopupCtrl', {
                    $scope : $scope
                }),
                className : 'ngdialog-theme-plain',
                showClose : false,
                closeByDocument : false,
                closeByEscape : false,
                preCloseCallback : $scope.getList
            });
         }



});

app.controller('dfJVPRpopupCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window,ngDialog, $timeout,$state) {
    
    $timeout(function() {
        $('#estimate_approve_Date').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });
        }, 500);
    
   $scope.confirm = function(){
        $scope.poplist.jvDate=$('#approvedDt').val();
        if( $scope.poplist.jvDate=='' ||  $scope.poplist.jvDate==null){
            logger.logError("Please select date.");
        }
		else {
			var res = $scope.poplist.jvDate.split("/");
			$scope.viewReport($scope.poplist.jvDate);
			ngDialog.close();
                 }
            
        }
    
    $scope.viewReport = function(pdate) {
		
		angular.forEach($scope.dfInvList,function(row,index){
			if(row.prov_amount > 0 && row.inv_amount == 0 && (row.jv_number == undefined || row.jv_number == null || row.jv_number == '')){
				$scope.viewData.quotation_no = row.quotation_no;
			}else{
				if(row.invoice_no != undefined && row.invoice_no != null && row.invoice_no != '' && row.invoice_no != '-'){
					$scope.viewData.jv_number = row.invoice_no;
				$scope.viewData.quotation_no = row.quotation_no;
				}else{
					$scope.viewData.jv_number = row.jv_number;
				$scope.viewData.quotation_no = row.quotation_no;
				}
			}
		});

		if ($scope.provamt > 0 && ($scope.excJv == '' || $scope.excJv == '-')) {
			$scope.viewData.prov_amount = $scope.provamt;
		}
			
		$scope.viewData.jvDate = pdate;
		
		let isAmountDifferent = compareLists($scope.olddfInvList, $scope.dfInvList);
		let isAmountDifferent1 = compareAmounts($scope.oldprovamt, $scope.provamt);
		
		$scope.viewData.draftFlag = isAmountDifferent == false?'N':'Y';
		$scope.viewData.draftFlag1 = isAmountDifferent1 == false?'N':'Y';

		$http.post('app/dfPurchaseLoading/dfJvprInsert', $scope.viewData).success(function(result) {
			if (result.success) {
				logger.logSuccess("JV Generated successfully - " + result.journalNo);
				if (!result.journalNo.includes('/')) {
					var journalNo = result.journalNo.split(' - ');
					var url = 'app/journalVoucher/print?journalNo=' + journalNo[1];
					var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
					wnd.print();
				}
				$timeout(function() { $state.reload() }, 200);
			} else {
				if (result.message != null)
					logger.logError(result.message);
				else
					logger.logError("unable to generate JV..!");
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
  
    $scope.closePopup = function(){
        ngDialog.close();
        $('#approvebutton').attr('disabled', false);
    }
});