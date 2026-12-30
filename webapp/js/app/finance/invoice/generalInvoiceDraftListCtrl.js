'use strict';
app.controller('generalInvoiceDraftCtrl', function($scope, $stateParams, $controller ,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state) {
	
	
	$scope.cancelList = function() {
        $location.path("/invoice/generalinvoice/list");
    };

	$scope.typeList = [{
		id: 'DF',
		text: 'DF'
	}, {
		id: 'SWAP',
		text: 'SWAP'
	}, {
		id: 'CC',
		text: 'COSTAL COMISSION'
	}];
	
	$scope.gidraft = {
		type:''
	}
	
	$scope.getList = function() {
		$http.get('app/generalinvoice/getdraftlist').success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = data.lGeneralInvoiceList;
			} else {
				logger.logError("No Records Found");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};
	
	$scope.getList();
	
	
	$scope.$watch('gidraft.type',function(newValue,oldValue){
		
		if(newValue != undefined && newValue != ''){
			$http.post('app/generalinvoice/getdraftfilerlist?type=' + newValue).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = data.lGeneralInvoiceList;
			} else {
				logger.logError("No Records Found");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		}
		
	});
	
	$scope.PendingView = function(draftno) {
		$state.go('app.finance.invoice.generalinvoicedraft.view', { invoiceNo: draftno });
	};

	
	});
	
app.controller('generalInvoiceDraftViewCtrl', function($scope, $stateParams, $controller ,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state) {
	
	var draftno = $stateParams.invoiceNo;
	
	$scope.giDraft = {
		draftno:'',
		Company: '',
		CompanyCode: '',
		CustomerName: '',
		workOrder: '',
		MloName: '',
		Voyage: '',
		VesselName: '',
		AccountName: '',
		QuotationNumber: 'NIL',
		ServiceName: '',
		CurrencyName: '',
		ExchangeRate: '',
		fromCurrency: '',
		toCurrency: '',
		Pol: '',
		Pod: '',
		Fpod:'',
		Subject: '',
		Unit20: '',
		Unit40: '', 
		bl: '',
		dfbl: '',
		loadingNo: '',
		ExchangeRateFrom: '',
		ExchangeRateTo: '',
		currencyValue: '',
		fraction: '',
		InvoiceDate: '',
		TotalBCamount: '',
		TotalTCamount: '',
		BlRelated: true,
		dfRelated: false,
		isEdit: false,
		GIDtl: [],
		files: [],
		dfbls: [],
		subslot: ''
	}
	
	$scope.View = function() {
		$http.get('app/generalinvoice/getdraftView?draft='+draftno).success(function(data) {
			
			    $scope.giDraft.draftno = data.draftno;
				$scope.giDraft.Company = data.Company;
				$scope.giDraft.CompanyCode = data.CompanyCode;
				$scope.giDraft.CustomerName = data.CustomerName;
				$scope.giDraft.CustomerCode = data.CustomerCode;
				$scope.giDraft.MloName = data.MloName;
				
				$scope.giDraft.MloCode = data.MloCode;
				$scope.giDraft.Voyage = data.Voyage;
				
				$scope.giDraft.VesselName = data.VesselName;
				$scope.giDraft.QuotationNumber = data.QuotationNumber;
				$scope.giDraft.ServiceName = data.ServiceName;
				$scope.giDraft.CurrencyName = data.CurrencyName;
				$scope.giDraft.ExchangeRate = data.ExchangeRate;
				
				$scope.giDraft.Subject = data.Subject;
				$scope.giDraft.InvoiceDate = data.InvoiceDate;
				$scope.giDraft.TotalBCamount = data.TotalBCamount;
				$scope.giDraft.TotalTCamount = data.TotalTCamount;
				$scope.giDraft.BlRelated = data.BlRelated;
				$scope.giDraft.dfRelated = data.dfRelated;
				$scope.giDraft.draftType = data.draftType;
				$scope.giDraft.fileList = data.fileList;
				//$scope.giDraft.GIDtl = data.GIDtl;
				
				angular.forEach(data.GIDtl,function(row,index){
					var table = {
						subAccountCode: '',
						subAccountName: '',
						accountHead: row.accountHead,
						accountHeadName: row.accountHeadName,
						narration: row.narration,
						bcAmount: row.bcAmount,
						tcAmount: row.tcAmount,
						voyageCode: row.voyageCode,
						vesselCode: row.vesselCode,
						sectorCode: row.sectorCode
					}
					$scope.giDraft.GIDtl.push(table);
					
				});
			
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};
	
	$scope.View();
	
	$scope.cancel = function() {
        $location.path("/invoice/generalinvoice/draft");
    };
    
    
	$scope.CreateGeneralInvoice = function() {

		$http.post('app/generalinvoice/saveDraft', $scope.giDraft).success(function(data) {
			
			if(data.success){
				logger.logSuccess("Invoice Generated Successfully");
				$location.path("/invoice/generalinvoice/draft");
			}else{
				logger.logError("Invoice Not Generated!");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	});