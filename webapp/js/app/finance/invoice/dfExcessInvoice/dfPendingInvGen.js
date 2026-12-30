app.controller('dfPendingInvoiceGenerateCtrl', function($scope,$controller, $rootScope, $http,$filter,$timeout, $location, logger, utilsService, $state, $window, sharedProperties,$stateParams,ngDialog,$injector,toaster) {

	$scope.invoiceGenerateData = {
		vessel: '',
		voyage: '',
		customer: '',
		status: '',
		files:[],
		filePath:'',
		fileName:''
	};


	$scope.sectorList = [];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.polList = [];
	$scope.podList = [];
	$scope.slotList = [];
	$scope.rowCollection = [];
	$scope.rowCollectionChecked = [];
	$scope.customerList = [];
	$scope.activity;
	$scope.company;
	$scope.service;
	$scope.tempFlag = false;


	$scope.getDropdown = function() {

		$http.get('app/commonUtility/getVesselList').success(function(data) {
			$scope.vesselList = data;
		});

		$http.get('app/deadFreightProvision/getCustomerList').success(function(datas) {
			$scope.customerList = datas;
		});
	}

	$scope.getDropdown();

	$scope.statusList = [
		{ id: 'Approved', text: 'Approved' },
		{ id: 'Pending', text: 'Pending' },
		{ id: 'GI Draft', text: 'GI Draft' },
		{ id: 'All', text: 'All' }
	];


	$scope.$watch('invoiceGenerateData.vessel', function(newValue, oldValue) {
		$scope.invoiceGenerateData.voyage = ''
		$scope.voyageList = [];
		if (newValue != '') {
			$scope.onChangeVesselNew($scope.invoiceGenerateData.vessel);
		}
	});

	//Get Voyage dropDown
	$scope.onChangeVesselNew = function(vessel) {
		$http.get('app/dfexclusion/voyageList?vesselCode=' + vessel).success(function(data) {
			$scope.voyageList = data;
		});
	};

	// //////////////view function//////////////////////////////
	$scope.view = function() {
		$http.get('app/dfinvoice/dfPendingInvoiceGenerateNewlist').success(function(data) {
			if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceGenerateList)) {
				$scope.rowCollection = $scope.rowCollection.concat(data.invoiceGenerateList);
			} else {
				logger.logError("No Records Found");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	}
	$scope.view();

	$scope.viewFilter = function(objBean) {

		if (($scope.invoiceGenerateData.vessel != undefined && $scope.invoiceGenerateData.vessel != '') ||
			($scope.invoiceGenerateData.voyage != undefined && $scope.invoiceGenerateData.voyage != '') ||
			($scope.invoiceGenerateData.customer != undefined && $scope.invoiceGenerateData.customer != '') ||
			($scope.invoiceGenerateData.status != undefined && $scope.invoiceGenerateData.status != '')) {
				
			$http.post('app/dfinvoice/dfPendingInvoiceGenerateFilterlist', $scope.invoiceGenerateData).success(function(data) {
				if (data.success == true && !utilsService.isUndefinedOrNull(data.invoiceGenerateList)) {
					$scope.rowCollection = data.invoiceGenerateList;
					
//					angular.forEach($scope.rowCollection, function(row, index) {
//						if (row.status == 'Approved') {
//							$scope.tempFlag = true;
//						} else {
//							$scope.tempFlag = false;
//						}
//					})

					$scope.tempFlag = $scope.rowCollection.some(row => row.status === 'Approved');
					
				} else {
					logger.logError("No Records Found");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});

		} else {
			log.logError("Please select any one of the field for performing Search!")
		}
	}

	$scope.generateInvoiceDraft = function(quotationNo,dftype,voyage,cust) {
		var quot = quotationNo;
		var type = dftype;
		var voy = voyage;
		var mlo = cust;
		$state.go('app.finance.invoice.generalinvoicedfadd', { quotNo: quot, quotType: type, voyage:voy , mlostr:mlo });
	}

	// ///////////Reset function////////////////

	$scope.reset = function() {
		$state.reload();
	}
	
	
	$scope.generateInvoice = function(){
		 ngDialog.open({
                scope : $scope,
                template : 'file_upload'
            });
    }
    
	$scope.consolidatedGIView = function() {

		var invoiceGenrate = false;
		$scope.rowCollectionChecked = [];
		var checkmlo = '';
		for (var i = 0; i < $scope.rowCollection.length; i++) {
			if ($scope.rowCollection[i].check == true) {
				if (checkmlo == '') {
					checkmlo = $scope.rowCollection[i].mlo;
					$scope.rowCollection[i].quotNo = $scope.rowCollection[i].quotationNo;
						$scope.rowCollection[i].quotType = $scope.rowCollection[i].type;
						$scope.rowCollection[i].consol_quot = $scope.rowCollection[i].quotNo;
						$scope.rowCollectionChecked.push($scope.rowCollection[i]);
				} else {
					if (checkmlo == $scope.rowCollection[i].mlo) {
						invoiceGenrate = true;
						$scope.rowCollection[i].quotNo = $scope.rowCollection[i].quotationNo;
						$scope.rowCollection[i].quotType = $scope.rowCollection[i].type;
						$scope.rowCollection[i].consol_quot = $scope.rowCollection[i].consol_quot+','+$scope.rowCollection[i].quotNo;
						$scope.rowCollectionChecked.push($scope.rowCollection[i]);
					} else {
						logger.logError("Customer's should me same for all the selected Rows!...'");
						$scope.rowCollection[i].check = false;
						invoiceGenrate = false;
						break;
					}
				}
			}
		}
		
		$http.post('app/dfinvoice/checkInvoiced', $scope.rowCollectionChecked).success(function(data) {
			if (data.success == true) {
				if (invoiceGenrate) {
					$scope.fulllist = $scope.rowCollectionChecked;
					debugger;
					ngDialog.open({
						template: 'views/finance/invoice/dfExcessInvoice/dfConsolidatedGIPopUp',
						scope: $scope,
						controller: $controller('remarksPopCtrl', {
							$scope: $scope,
							data: $scope.fulllist,
							$http: $http,
							ngDialog: ngDialog,
							logger: logger,
							$injector: $injector,
							sharedProperties: sharedProperties,
							toaster: toaster,
							$rootScope: $rootScope
						}),
						closeByEscape: false,
					})
				} else {
					if ($scope.rowCollectionChecked == []) {
						logger.logError("Please select atleast one row!");
					}
				}
			} else {
				logger.logError(data.message);
			}
		});


	}
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.invoiceGenerateData.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.excelfile.name = '';
			$scope.excelfile = '';
		}
		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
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
							$scope.invoiceGenerateData.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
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
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.invoiceGenerateData.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $scope.files = $scope.tempfiles;
        $scope.invoiceGenerateData.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    $scope.genInv = function(){
	
        var invoiceGenrate = false;
		for (var i = 0; i < $scope.rowCollection.length; i++) {
			if ($scope.rowCollection[i].check == true) {
				$scope.rowCollection[i].quotNo = $scope.rowCollection[i].quotationNo;
				$scope.rowCollection[i].quotType = $scope.rowCollection[i].type;
				invoiceGenrate = true;
				$scope.rowCollectionChecked.push($scope.rowCollection[i]);
			}
        }
        if(invoiceGenrate){
            var url = 'app/dfinvoice/saveGIDF';
            var viewData = $scope.rowCollectionChecked;
            $http.post(url, viewData).success(function(data) {
                if(data.success==true){
		               if ($scope.files.length > 0) {
			var invoice = data.invoiceNo.split(',');
	               angular.forEach(invoice,function(rows,ind){		
						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", rows);
							$.ajax({
								type: "POST",
								url: "app/Quotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
						});
	                 });
					}
					ngDialog.close();
					logger.logSuccess("Invoices generated!");
                    $state.reload();
                }else{
                    logger.logError("Unable to generate invoice!");
                }
            })
        }else{
            logger.logError("Please select atleast one row!");
        }
       }
       
   $scope.closeDialog = function(){
	 ngDialog.close();
	 $scope.files = [];
     $scope.invoiceGenerateData.files = [];
   }
   
   $scope.exportExcel = function(params){
		
		//if ($scope.invoiceGenerateData.swapDec != undefined && $scope.invoiceGenerateData.swapDec != '') {
			$http.post('app/dfinvoice/excelExportDFPending', $scope.invoiceGenerateData).success(function(data) {
				if (data.success == true) {
					logger.logSuccess("Report Exported successfully!");
					$scope.invoiceGenerateData.filePath = "filePath/" + data.fileName;
					$scope.invoiceGenerateData.fileName = data.fileName;
					$timeout(function() { $('#excelExport1').simulateClick('click') }, 100);
				}else{
					if(data.message != ""){
						logger.logError(data.message);
					}else{
						logger.logError("Error while Export!");
					}
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
		/*} else {
			logger.logError("Please Select the Swap!");
		}*/
		
	};
	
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

app.controller('remarksPopCtrl', function($scope, $timeout, $stateParams,
        $filter, $rootScope, $http, $location, logger, $state, ngDialog) {
    
    
    $scope.payerList = [];
        
    $scope.cancel =function(){
        ngDialog.close();
    }
    
    $scope.dfGenInv = {
		company:'',
		companyName:'',
		invDate:'',
		dfRelated:true,
		vessel: '',
		vesselName:'',
		voyage: '',
		customer: '',
		customerName:'',
		payer:'',
		payerName:'',
		currency:'',
		exRate:'',
		subject:'',
		unit20:'',
		unit40:'',
		pol:'',
		pod:'',
		service:'',
		quotNo:'',
		files:[],
		workorder:'',
		GIDtl:[{
			 select : '',
                accounthead : '',
                subaccount : '',
                narration:'',
                bcAmount : '',
                tcAmount : '',
                voyagecode : '',
                vesselcode : '',
                sectorcode : ''
		}],
		gidtl:[],
		checkedList:[],
		TotalTCamount:'',
		TotalBCamount:'',
		bcamt:0,
        provisionAmt:'',
		refId:'',
		quotType:''
	};

	$scope.$watch('dfGenInv.customer', function(newValue, oldValue) {

		if (newValue != "") {

			$http.get('app/dfinvoice/getpayerList?customer=' + newValue).success(function(data) {
				$scope.payerList = data;
			});

		}

	});
	
//	$scope.$watch('dfGenInv.payer', function(newValue, oldValue) {
//
//		if (newValue != "") {
//
//			for(var i=0;i<$scope.payerList.length;i++){
//				if($scope.payerList.get[i].id == newValue){
//					$scope.dfGenInv.payerName = $scope.payerList.get[i].text;
//				}
//			}
//
//		}
//
//	});

	$scope.dfView = function() {
		
		$scope.tempList = [];
		
		var url = 'app/dfinvoice/viewGIDFConsolidated';
		var viewData = $scope.fulllist;
		$http.post(url,viewData).success(function(result) {
			debugger;
			$scope.dfGenInv.company = result.company;
			$scope.dfGenInv.companyName = result.companyName;
			$scope.dfGenInv.quotType = 'DF';
			$scope.dfGenInv.vessel = result.vessel;
			$scope.dfGenInv.vesselName = result.vesselName;
			$scope.dfGenInv.voyage = result.voyage;
			$scope.dfGenInv.customer = result.customer;
			$scope.dfGenInv.customerName = result.customerName;
			$scope.dfGenInv.payer = result.payer;
			$scope.dfGenInv.payerName = result.payerName;
			$scope.dfGenInv.checkedList = angular.copy($scope.fulllist);

			/*var date = result.invDate;
			var d = new Date(date.split("-").reverse().join("/"));
			var dd = d.getDate();
			var mm = d.getMonth() + 1;
			var yy = d.getFullYear();
			var invoiceFormattedDate = dd + "/" + mm + "/" + yy;*/

			$scope.dfGenInv.invDate = result.invDate;
			$scope.dfGenInv.currency = result.currency;
			$scope.dfGenInv.exRate = result.exRate;
			$scope.dfGenInv.Pod = result.Pod;
			$scope.dfGenInv.Pol = result.Pol;
			$scope.dfGenInv.subject = result.subject;
			$scope.dfGenInv.Unit20 = result.Unit20;
			$scope.dfGenInv.Unit40 = result.Unit40;
			$scope.dfGenInv.service = result.service;
			$scope.dfGenInv.quotNo = result.quotNo;

			angular.forEach(result.gidtl,function(row,index){
				
				$scope.calculateBCtoTCAmount(row.bcAmount,row);
				
				var table = {
					select : '',
                accounthead : row.accounthead,
                accountheadName:row.accountheadName,
                subaccount : '',
                narration:row.narration,
                bcAmount : row.bcAmount,
                tcAmount : row.tcAmount,
                voyagecode : row.voyagecode,
                vesselcode : row.vesselcode,
                sectorcode : row.sectorcode	
				}			
				$scope.dfGenInv.bcamt = $scope.dfGenInv.bcamt + row.bcAmount;
                $scope.dfGenInv.provisionAmt = row.bcAmount;
				
				$scope.tempList.push(table);
				
			});
			
			$scope.dfGenInv.GIDtl = $scope.tempList;
			$scope.dfGenInv.gidtl = angular.copy($scope.dfGenInv.GIDtl);

			$scope.calculateTotalAmount($scope.dfGenInv.GIDtl);

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.dfView($scope.fulllist);
	
	$scope.calculateBCtoTCAmount = function(bcAmount, row) {
        debugger;
        if (bcAmount != null) {
            if ($scope.dfGenInv.exRate != 0 && $scope.dfGenInv.exRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.dfGenInv.exRate).toFixed(2);
                var tcAmt = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount) * parseFloat($scope.dfGenInv.exRate))*100)/100;
                row.tcAmount =isNaN(tcAmt)?0:tcAmt;
            }                
            else{
                bcAmount = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount))*100)/100;
                var tcAmt = (parseFloat(bcAmount)).toFixed(2);
                row.tcAmount = isNaN(tcAmt)?0:tcAmt;
            }
                
        } else {
            row.bcAmount = 0.0;
            row.tcAmount = 0.0;
        }
        $scope.calculateTotalAmount($scope.dfGenInv.GIDtl);
    };
    
	$scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
        });
      if(TotalBCamount=='NaN' || TotalTCamount=='NaN'){  
          if(TotalBCamount=='NaN'){
        $scope.dfGenInv.TotalBCamount = 0.0;
        }
        if(TotalTCamount=='NaN'){
        $scope.dfGenInv.TotalTCamount = 0.0;
        
        }
      }
        else{
            $scope.dfGenInv.TotalBCamount = TotalBCamount;
            $scope.dfGenInv.TotalTCamount = TotalTCamount;
            
        }
    };
    
     $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.dfGenInv.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.excelfile.name = '';
			$scope.excelfile = '';
		}
		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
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
							$scope.dfGenInv.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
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
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.dfGenInv.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $scope.files = $scope.tempfiles;
        $scope.dfGenInv.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

     $scope.consolidatedGI = function() {
	
	
				 if ($scope.files.length > 0) {

		var url = 'app/dfinvoice/saveGIDFConsolidated';
		//var viewData =  $scope.dfGenInv;
		$http.post(url, $scope.dfGenInv).success(function(data) {
			if (data.success == true) {
			var invoice = data.invoiceNo.split(',');
	               angular.forEach(invoice,function(rows,ind){		
						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", rows);
							$.ajax({
								type: "POST",
								url: "app/Quotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
								}
							});
						});
	                 });
				ngDialog.close();
				logger.logSuccess("Invoice - " + data.invoiceNo + " generated successfully!");
				$state.reload();
			} else {
				logger.logError("Unable to generate invoice!");
			}
		})
		}else{
			logger.logError("Please Upload a File!");
		}

	}


});


app.controller('dfInvoiceGenCtrl', function($scope, $rootScope, $http,$filter,$timeout, $location, logger, utilsService, $state, $window, sharedProperties,$stateParams) {


	$scope.dfGenInv = {
		company:'',
		companyName:'',
		invDate:'',
		dfRelated:true,
		vessel: '',
		vesselName:'',
		voyage: '',
		customer: '',
		customerName:'',
		payer:'',
		payerName:'',
		currency:'',
		exRate:'',
		subject:'',
		unit20:'',
		unit40:'',
		pol:'',
		pod:'',
		service:'',
		quotNo:'',
		files:[],
		workorder:'',
		GIDtl:[{
			 select : '',
                accounthead : '',
                subaccount : '',
                narration:'',
                bcAmount : '',
                tcAmount : '',
                voyagecode : '',
                vesselcode : '',
                sectorcode : ''
		}],
		gidtl:[],
		TotalTCamount:'',
		TotalBCamount:'',
		bcamt:0,
        provisionAmt:'',
		refId:'',
		quotType:''
	};

	$scope.dfView = function(quotno,qtype,voy,mlo) {
		
		$scope.tempList = [];
		
		var url = 'app/dfinvoice/getdfviewList?quotNo=' + quotno + '&qtype=' + qtype + '&voyage=' + voy + '&cust=' + mlo;
		$http.get(url).success(function(result) {
			debugger;
			$scope.dfGenInv.company = result.company;
			$scope.dfGenInv.companyName = result.companyName;
			$scope.dfGenInv.quotType = qtype;
			$scope.dfGenInv.vessel = result.vessel;
			$scope.dfGenInv.vesselName = result.vesselName;
			$scope.dfGenInv.voyage = result.voyage;
			$scope.dfGenInv.customer = result.customer;
			$scope.dfGenInv.customerName = result.customerName;
			$scope.dfGenInv.payer = result.payer;
			$scope.dfGenInv.payerName = result.payerName;

			var date = result.invDate;
			var d = new Date(date.split("-").reverse().join("/"));
			var dd = d.getDate();
			var mm = d.getMonth() + 1;
			var yy = d.getFullYear();
			var invoiceFormattedDate = dd + "/" + mm + "/" + yy;

			$scope.dfGenInv.invDate = invoiceFormattedDate;
			$scope.dfGenInv.currency = result.currency;
			$scope.dfGenInv.exRate = result.exRate;
			$scope.dfGenInv.Pod = result.Pod;
			$scope.dfGenInv.Pol = result.Pol;
			$scope.dfGenInv.subject = result.subject;
			$scope.dfGenInv.Unit20 = result.Unit20;
			$scope.dfGenInv.Unit40 = result.Unit40;
			$scope.dfGenInv.service = result.service;
			$scope.dfGenInv.quotNo = result.quotNo;

			angular.forEach(result.gidtl,function(row,index){
				
				$scope.calculateBCtoTCAmount(row.bcAmount,row);
				
				var table = {
					select : '',
                accounthead : row.accounthead,
                accountheadName:row.accountheadName,
                subaccount : '',
                narration:row.narration,
                bcAmount : row.bcAmount,
                tcAmount : row.tcAmount,
                voyagecode : row.voyagecode,
                vesselcode : row.vesselcode,
                sectorcode : row.sectorcode	
				}			
				$scope.dfGenInv.bcamt = $scope.dfGenInv.bcamt + row.bcAmount;
                $scope.dfGenInv.provisionAmt = row.bcAmount;
				
				$scope.tempList.push(table);
				
			});
			
			$scope.dfGenInv.GIDtl = $scope.tempList;

			$scope.calculateTotalAmount($scope.dfGenInv.GIDtl);

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	var quotno = $stateParams.quotNo;
	var qtype = $stateParams.quotType;
	var voy = $stateParams.voyage;
	var mlo = $stateParams.mlostr;
	$scope.dfView(quotno,qtype,voy,mlo);
	
	$scope.cancel = function(){
		 $location.path("/invoice/dfPendingInvoiceGenerate");
	}
	
	$scope.calculateBCtoTCAmount = function(bcAmount, row) {
        debugger;
        if (bcAmount != null) {
            if ($scope.dfGenInv.exRate != 0 && $scope.dfGenInv.exRate != ""){
                //var tcAmt = (parseFloat(bcAmount) * $scope.dfGenInv.exRate).toFixed(2);
                var tcAmt = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount) * parseFloat($scope.dfGenInv.exRate))*100)/100;
                row.tcAmount =isNaN(tcAmt)?0:tcAmt;
            }                
            else{
                bcAmount = Math.round(((isNaN(parseFloat( bcAmount, 10))?0: bcAmount))*100)/100;
                var tcAmt = (parseFloat(bcAmount)).toFixed(2);
                row.tcAmount = isNaN(tcAmt)?0:tcAmt;
            }
                
        } else {
            row.bcAmount = 0.0;
            row.tcAmount = 0.0;
        }
        $scope.calculateTotalAmount($scope.dfGenInv.GIDtl);
    };
    
	$scope.calculateTotalAmount = function(tables) {
        debugger;
        var TotalBCamount = 0.0, TotalTCamount = 0.0;
        angular.forEach(tables, function(row, index) {
            TotalBCamount = (parseFloat(TotalBCamount) + parseFloat(row.bcAmount)).toFixed(2);
            TotalTCamount = (parseFloat(TotalTCamount) + parseFloat(row.tcAmount)).toFixed(2);
        });
      if(TotalBCamount=='NaN' || TotalTCamount=='NaN'){  
          if(TotalBCamount=='NaN'){
        $scope.dfGenInv.TotalBCamount = 0.0;
        }
        if(TotalTCamount=='NaN'){
        $scope.dfGenInv.TotalTCamount = 0.0;
        
        }
      }
        else{
            $scope.dfGenInv.TotalBCamount = TotalBCamount;
            $scope.dfGenInv.TotalTCamount = TotalTCamount;
            
        }
    };
    
     $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.dfGenInv.files, {
                filename : $scope.excelfile.name
            }, true);
        }
		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.excelfile.name = '';
			$scope.excelfile = '';
		}
		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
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
							$scope.dfGenInv.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								invoiceno: ''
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
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.dfGenInv.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $scope.files = $scope.tempfiles;
        $scope.dfGenInv.files = $scope.tempfilename;

    }
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
	$scope.onSubmitDraft = function() {
		
		$scope.dfGenInv.gidtl = $scope.dfGenInv.GIDtl;

		var amount = 0;

		angular.forEach($scope.dfGenInv.gidtl, function(row, index) {
			amount = amount + row.bcAmount;
		});

		if (amount != $scope.dfGenInv.bcamt) {

			$scope.dfGenInv.refId = 'Draft';

			$http.post('app/dfinvoice/saveGIDFDraft', $scope.dfGenInv).success(function(data) {
				if (data.success == true) {

					if ($scope.files.length > 0) {
	
						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", data.invoiceNo);
							$.ajax({
								type: "POST",
								url: "app/Quotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
					logger.logSuccess("General Invoice Draft Created successfully- " + data.invoiceNo);
					$location.path("/invoice/dfPendingInvoiceGenerate");
								}
							});
						});
	
					} else {
					logger.logSuccess("General Invoice Draft Created successfully- " + data.invoiceNo);
					$location.path("/invoice/dfPendingInvoiceGenerate");
					}

				} else {
					if (data.message != null && data.message != '') {
						logger.logError(data.message);
					} else {
						logger.logError("Unable to Save");
					}
				}
			}).error(function(data) {
			});


		} else {
			$scope.dfGenInv.refId = 'Save';

			$http.post('app/dfinvoice/saveGIDFDraft', $scope.dfGenInv).success(function(data) {
				if (data.success == true) {

					if ($scope.files.length > 0) {
	
						angular.forEach($scope.files, function(files, index) {
							var frmData = new FormData();
							frmData.append("file", files);
							frmData.append("quotation", data.invoiceNo);
							$.ajax({
								type: "POST",
								url: "app/Quotation/saveuploadfile",
								data: frmData,
								contentType: false,
								processData: false,
								success: function(result) {
					if(data.jvnumber != undefined && data.jvnumber != null && data.jvnumber != ''){
						logger.logSuccess("General Invoice Created successfully - " + data.invoiceNo + "/ Reversed JV - " + data.jvnumber );
					}else{
						logger.logSuccess("General Invoice Created successfully - " + data.invoiceNo);
					}					
					$location.path("/invoice/dfPendingInvoiceGenerate");
								}
							});
						});
	
					}else{
					
					if(data.jvnumber != undefined && data.jvnumber != null && data.jvnumber != ''){
						logger.logSuccess("General Invoice Created successfully - " + data.invoiceNo + "/ Reversed JV - " + data.jvnumber );
					}else{
						logger.logSuccess("General Invoice Created successfully - " + data.invoiceNo);
					}					
					$location.path("/invoice/dfPendingInvoiceGenerate");
					}
				} else {
					if (data.message != null && data.message != '') {
						logger.logError(data.message);
					} else {
						logger.logError("Unable to Save");
					}
				}
			}).error(function(data) {
			});

		}
	}

});