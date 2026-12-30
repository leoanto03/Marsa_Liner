'use strict';
app.controller('freightreportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, $timeout, utilsService, $controller, $stateParams, $state, $window, sharedProperties) {
	$('#validFromDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$('#validToDate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false
	})
	$scope.pageCounters = [ 10,15, 25, 50, 75, 100, 125,150,500 ];
	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.freightReport = {
		mloshtname: '',
		validFrom: '',
		pod: '',
		pol: '',
		poliso: '',
		podiso: '',
		validTo: '',
		quotationNo: '',
		contType: '',
		vessel: '',
		lpol: [],
		lfpod: [],
		lpoliso: [],
		lpodiso: [],
		lsector: [],
		sector: '',
		voyage: '',
		frmDate: '',
		toDate: '',
		serCheck: false,
		genQuotation: []
	};



	$scope.containerList = [];
	$scope.messageHeaderList = [];
	$scope.polList = [];
	$scope.fpodList = [];
	$scope.portpolIsoList = [];
	$scope.portpodIsoList = [];
	$scope.mlomaster = [];
	$scope.getDropdownvalue = function() {
		$http.get('app/freightReport/reportDesignCustTariff').success(function(datas) {
			$scope.messageHeaderList = datas.headerList;

		}).error(function(data) {

		});

		var formCode = $('#form_code_id').val();
		//        $http.post('portCosting/vessel', formCode).success(function(data) {
		//            $scope.vesselList = data.vesselList;
		//        });

		$http.get('app/Quotation/getCustomerMaster').success(function(datas) {
			$scope.mlomaster = datas.lQuotationBean;
		}).error(function(data) {

		});
		$http.get('app/TransQuot/getPortISO').success(function(datas) {
			$scope.portpolIsoList = datas;
			//POL ISO list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#poliso_id").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.portpolIsoList.length > 0) {
							$scope.freightReport.poliso = '';
							angular.forEach($scope.freightReport.lpoliso, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.poliso = ct;
							});
						}

						else {
							$scope.portpolIsoList = [];
							$scope.portpolIsoList = 'Select';
						}
					}
				});
				$("#poliso_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});
		
        $http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
            $scope.portpodIsoList = datas;

            // PODISO list
            $timeout(function() { // You might need this timeout to be sure
                // its run after DOM render.
                $("#podiso_id").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        console.log(element);
                        var ct = "";
                        if ($scope.portpodIsoList.length > 0) {
                            $scope.freightReport.podiso = '';
                            angular.forEach($scope.freightReport.lpodiso, function(item, key) {
                                if (ct == "") {
                                    ct = "'" + item.id + "'";
                                } else {
                                    ct += ",'" + item.id + "'";
                                }
                                $scope.freightReport.podiso = ct;
                            });
                        }

                        else {
                            $scope.portpodIsoList = [];
                            $scope.portpodIsoList = 'Select';
                        }
                    }
                });
                $("#podiso_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
            }, 2, false);

        }).error(function(data) {

        });

		$http.get('app/TransQuot/getPort').success(function(datas) {
			$scope.polList = datas;
			// pol list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#pol").multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						if ($scope.polList.length > 0) {
							$scope.freightReport.pol = '';
							angular.forEach($scope.freightReport.lpol, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.pol = ct;
							});
						}

						else {
							$scope.polList = [];
							$scope.polList = 'Select';
						}
					}
				});
				$("#pol").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);

		}).error(function(data) {

		});
		

        $http.get('app/TransQuot/getPotPort').success(function(datas) {
            $scope.fpodList = datas;

            // fpod list
            $timeout(function() { // You might need this timeout to be sure
                // its run after DOM render.
                $("#fpod").multiselect({
                    maxHeight: 200,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search',
                    onChange: function(element, checked) {
                        console.log(element);
                        var ct = "";
                        if ($scope.fpodList.length > 0) {
                            $scope.freightReport.pod = '';
                            angular.forEach($scope.freightReport.lfpod, function(item, key) {
                                if (ct == "") {
                                    ct = "'" + item.id + "'";
                                } else {
                                    ct += ",'" + item.id + "'";
                                }
                                $scope.freightReport.pod = ct;
                            });
                        }

                        else {
                            $scope.fpodList = [];
                            $scope.fpodList = 'Select';
                        }
                    }
                });
                $("#fpod").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
            }, 2, false);

        }).error(function(data) {

        });
        
        $http.get('app/commonUtility/getSector').success(function(datas) {
			$scope.sectorList = datas.commonUtilityBean;
			
			//Sector list
			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#sectorid").multiselect({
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
							$scope.freightReport.sector = '';
							angular.forEach($scope.freightReport.lsector, function(item, key) {
								if (ct == "") {
									ct = "'" + item.id + "'";
								} else {
									ct += ",'" + item.id + "'";
								}
								$scope.freightReport.sector = ct;
							});
						}

						else {
							$scope.sectorList = [];
							$scope.sectorList = 'Select';
						}
					}
				});
				$("#sectorid").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5');
			}, 2, false);
			
			}).error(function(data) {

		});
		
	}
	$scope.getDropdownvalue();

	$scope.doMloShortName = function(mloName) {
		$scope.qtyrate.mlo = mloName;
	};

	$scope.doMloName = function(mloName) {
		$scope.qtyrate.mloshtname = mloName;

	};

	$scope.onSelectmlo = function($item, $model, $label) {
		$scope.qtyrate.mlo = $item.mloName;
	};

	$scope.onSelectmloName = function($item, $model, $label) {
		$scope.qtyrate.mloshtname = $item.mloName;

	};


	$scope.$watch('freightReport.poliso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {

				$scope.port = datas.selectList;
				$scope.rowCollection = [];
			}).error(function(data) {

			});
		} else {
			$http.get('app/TransQuot/getPort').success(function(datas) {
				$scope.port = datas;
			}).error(function(data) {

			});

		}
	});

	$scope.$watch('freightReport.podiso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {

				$scope.portFpod = datas.selectList;
				$scope.rowCollection = [];
			}).error(function(data) {

			});
		} else {
			$http.get('app/TransQuot/getPod').success(function(datas) {
				$scope.portFpod = datas;
			}).error(function(data) {

			});

		}
	});

	$scope.$watch('freightReport.mloshtname', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.frmDate', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.toDate', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.lpoliso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.lpodiso', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.lpol', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	$scope.$watch('freightReport.lfpod', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined && oldValue!=newValue) {
			$scope.rowCollection = [];
		} else {
		}
	});
	
	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	
	$scope.generateQuotation = function(freightReport) {
        var msg = '';
		var sQuotation = $filter('filter')($scope.rowCollection, { select: true });
		
		if(sQuotation != undefined && sQuotation != [] && sQuotation != ''){
			
			for(var i=0;i<sQuotation.length;i++){
			if(sQuotation[i].quotationNo.startsWith('RR') && sQuotation[i].mloshtname == 'GNL'){
				$scope.freightReport.genQuotation.push(sQuotation[i]);
			}else{
				if(msg == ''){
				msg = sQuotation[i].quotationNo+" are not allowed for Quotation Generation!";
				sQuotation[i].select = false;
				}else{
					msg = msg + "<br>" +sQuotation[i].quotationNo+" are not allowed for Quotation Generation!";
					sQuotation[i].select = false;
				}
			}
			}
		
       if(msg == ''){
		$http.post('app/freightReport/generateQuote', $scope.freightReport).success(function(result) {
			$scope.freightReport.genQuotation = [];
			if (result.success) {
				msg = 'success';
			} else {
				if (msg == '') {
					msg = "Quotations not Created!";
				} else {
					msg = msg + "Quotations not Created!";
				}

			}
			
			if(msg == 'success'){
				logger.logSuccess("Quotations Created Successfully");
				$scope.search()
				//$window.location.reload("/reports/customerTariffReport");
			}else{
				logger.logError(msg);
			}

		});
		}else{
			logger.logError(msg);
			$scope.freightReport.genQuotation = [];
		}
		}else{
			logger.logError("Please Select Quotations to Generate!");
			$scope.freightReport.genQuotation = [];
		}

	};

	$scope.multiSelect = function(obj) {

		angular.forEach(obj, function(row, index) {
			if (row.quotationNo.startsWith('RR') && row.mloshtname == 'GNL') {
				if (row.select) {
					row.select = false;
				} else {
					row.select = true;
				}
			} else {
				row.select = false;
			}
		});


	};

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}
	
	$scope.exportData = function() {
		if(($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) || ($scope.freightReport.poliso != "" && $scope.freightReport.poliso != undefined) || ($scope.freightReport.pod != "" && $scope.freightReport.pod != undefined) ||
        ($scope.freightReport.pol != "" && $scope.freightReport.pol != undefined) || ($scope.freightReport.podiso != "" && $scope.freightReport.podiso != undefined) ||
        ($scope.freightReport.validTo != "" && $scope.freightReport.validTo != undefined) || ($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)
        || ($scope.freightReport.sector != "" && $scope.freightReport.sector != undefined)){
		$scope.freightReport.validFrom = $('#validFrom').val();
		$scope.freightReport.validTo = $('#validTo').val();

		var d = new Date();
		var n = d.getMinutes();
		var hr = d.getHours();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();

		$scope.freightReport.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xls";
		$scope.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xls";

		$http.post('app/freightReport/viewExcelCustTariff', $scope.freightReport).success(function(data) {
			$('#exportXl').remove();
			$('.excel').append('<div id="exportXl"></div>');
			var file = '<a id="tbExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'
			$('#exportXl').append(file);
			$("#tbExport").bind('click', function() {
				//  alert('clicked');
			});
			$('#tbExport').simulateClick('click');
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		} else {
		logger.logError("Please select at least one field for Export!..");
	}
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

	$scope.reset = function() {
		$scope.freightReport = {
			mloshtname: '',
			validFrom: '',
			pod: '',
			pol: '',
			poliso: '',
			podiso: '',
			validTo: '',
			quotationNo: '',
			contType: '',
			vessel: '',
			lpol: [],
			lfpod: [],
			lpoliso: [],
			lpodiso: [],
			voyage: '',
			frmDate: '',
			toDate: '',
			serCheck: false,
			genQuotation: []
		};
		$scope.rowCollection = [];
		$scope.cleardata('pol');
		$scope.cleardata('fpod');
		$scope.cleardata('poliso_id');
		$scope.cleardata('podiso_id');
		//$scope.cleardata('sector_id');
		//$scope.cleardata('mloshortname_id');
	}

	$scope.search = function(qtyrate) {
		$scope.searchObject = {
			mloshortname: '',
			validfrom: '',
			pod: '',
			pol: '',
			poliso: '',
			podiso: '',
			validto: '',
			quotationNo: ''
		};
		if(($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) || ($scope.freightReport.poliso != "" && $scope.freightReport.poliso != undefined) || ($scope.freightReport.pod != "" && $scope.freightReport.pod != undefined) ||
        ($scope.freightReport.pol != "" && $scope.freightReport.pol != undefined) || ($scope.freightReport.podiso != "" && $scope.freightReport.podiso != undefined) ||
        ($scope.freightReport.validTo != "" && $scope.freightReport.validTo != undefined) || ($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)
        || ($scope.freightReport.sector != "" && $scope.freightReport.sector != undefined)){
		$scope.rowCollection = [];
		$scope.freightReport.validFrom = $('#validFrom').val();
		$scope.freightReport.validTo = $('#validTo').val();

		$http.post('app/freightReport/listCustTariff', $scope.freightReport).success(function(data) {
			if (data.success == true) {
				$scope.pushTranslationListUtil(data);
			} else {
				$scope.showEmptyLabel = true;
				logger.logError("Error Please Try Again");
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		} else {
		logger.logError("Please select at least one field for Search!..");
	}
	}

	$scope.pushTranslationListUtil = function(data) {
		if (utilsService.isUndefinedOrNull(data.lCustomerTariffReportBean)) {
			$scope.showEmptyLabel = true;
		} else {
			$scope.rowCollection = $scope.rowCollection.concat(data.lCustomerTariffReportBean);
		}
	};


	$scope.viewQuotation = function(quotation) {
		$scope.freightReport.quotationNo = quotation;

		if ($scope.freightReport.quotationNo.startsWith('RRT')) {
			$scope.freightReport.serCheck = true;
			ngDialog.open({
				scope: $scope,
				template: 'views/reports/sales/customerTransRateRequestQuotationView',
				controller: $controller('transRRQuoteNoCheck', {
					$stateParams: $stateParams,
					$scope: $scope,
					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window,
					$filter: $filter
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: $scope.getTranslationListUtil
			});
		} else if ($scope.freightReport.quotationNo.startsWith("RR")) {
			ngDialog.open({
				scope: $scope,
				template: 'views/reports/sales/customerRateRequestQuotationView',
				controller: $controller('rrQuoteNoCheck', {
					$stateParams: $stateParams,
					$scope: $scope,
					$timeout: $timeout,
					$rootScope: $rootScope,
					$http: $http,
					$location: $location,
					logger: logger,
					utilsService: utilsService,
					$state: $state,
					$window: $window,
					$filter: $filter
				}),
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: $scope.getTranslationListUtil
			});
		}

	}

	$scope.selectedVisibility = [];
	$scope.getSelectedColumn = function(index) {
		var value = $scope.messageHeaderList.indexOf(index);
		var indexExsists = $scope.selectedVisibility.indexOf(index);
		if (indexExsists == -1) {
			$scope.selectedVisibility.push(value);
		}
	};


	$scope.onDropComplete = function(index, obj, evt) {
		var otherIndex = $scope.messageHeaderList.indexOf(obj);
		if (index != undefined) {
			$scope.messageHeaderList.splice(otherIndex, 1);
			$scope.messageHeaderList.splice(index, 0, obj);
		}
		else if (index = "undefined") {
			$scope.messageHeaderList.splice(otherIndex, 1);
			$scope.messageHeaderList.splice($scope.messageHeaderList.length, 0, obj);
		}
	};

	$scope.visiablefun = function(title) {
		var data = $filter('filter')($scope.messageHeaderList, {
			title: "" + title
		});
		var sdsds = false;
		var index = $scope.messageHeaderList.indexOf(data[0]);
		if ($scope.messageHeaderList[index] != undefined)
			sdsds = $scope.messageHeaderList[index]['visible'];

		return sdsds;
	}

	$scope.SendCustTariff = function(quotation) {
		ngDialog.close();
		ngDialog.open({
			template: 'custTariffMailTemplate',
			scope: $scope
		});
	};

	$scope.CustTariffTermstemplate = function(quotation) {
		ngDialog.close();
		ngDialog.open({
			template: 'views/reports/sales/custTariffTermsTemplate',
			scope: $scope
		});
	};

	$scope.SendMailCustTariff = function() {

		var d = new Date();
		var n = d.getMinutes();
		var hr = d.getHours();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();

		$scope.freightReport.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xls";
		$scope.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".xls";

		var mailCheck = $scope.checkEmailId($scope.freightReport.custEmailId);
		if (mailCheck) {
			$http.post('app/freightReport/sendMailExcelCustTariff', $scope.freightReport).success(function(data) {
				if (data.success == true) {
					logger.logSucess("Mail sent successfully!");
				} else {
					logger.logError("Error! Unable to send!");
				}
			}).error(function(data) {
				logger.logError("Error Please Try Again");
			});
			ngDialog.close();
		} else {
			logger.logError("Email Ids not in valid format, Please provide in comma separated");
		}

	}

	$scope.cancel = function() {
		ngDialog.close();
	}

	$scope.saveTerms = function() {
		var keys = Object.keys(CKEDITOR.instances);
		$scope.freightReport.terms = CKEDITOR.instances[keys[0]].getData();
		console.log($scope.freightReport);
	}

	$scope.checkEmailId = function(MailIds) {
		var emails = MailIds;
		if (emails.split(" ").join("").length == 0)
			return true;
		else {
			var financeemails = emails.split(';').join(',');
			financeemails = financeemails.split(':').join(',');
			financeemails = financeemails.split('\n').join(',');
			financeemails = financeemails.split(' ').join('');
			financeemails = financeemails.split(',,').join(',');
			var emailArray = financeemails.split(",");
			if (emailArray[emailArray.length - 1] == "") {
				logger.logError("Email Ids not ended properly!")
			}
			else {
				var a = true;
				for (var i = 0; i < emailArray.length; i++) {
					var check = emailArray[i];
					if (a) {
						a = checkEmail(check);
					}
				}
				return a;

			}
		}
	}

	function checkEmail(email) {
		var regExp = /^[-_a-zA-Z0-9,]+(\.[-_a-zA-Z0-9]+)*@[a-zA-Z0-9-]+(\.[a-zA-Z0-9-]+)*(\.[a-zA-Z]{2,5})$/;
		var test = regExp.test(email);
		if (test)
			return true;
		else {
			logger.logError("Please correct the email " + email);
			return false;
		}
	}

	$scope.exportPdfData = function() {
      if(($scope.freightReport.mloshtname != "" && $scope.freightReport.mloshtname != undefined) || ($scope.freightReport.poliso != "" && $scope.freightReport.poliso != undefined) || ($scope.freightReport.pod != "" && $scope.freightReport.pod != undefined) ||
        ($scope.freightReport.pol != "" && $scope.freightReport.pol != undefined) || ($scope.freightReport.podiso != "" && $scope.freightReport.podiso != undefined) ||
        ($scope.freightReport.validTo != "" && $scope.freightReport.validTo != undefined) || ($scope.freightReport.validFrom != "" && $scope.freightReport.validFrom != undefined)
        || ($scope.freightReport.sector != "" && $scope.freightReport.sector != undefined)){
		var d = new Date();
		var n = d.getMinutes();
		var hr = d.getHours();
		var s = d.getSeconds();
		var mon = Number(d.getMonth()) + 1;
		var day = d.getDate();
		var yr = d.getFullYear();
		var ms = d.getMilliseconds();

		$scope.freightReport.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".pdf";
		$scope.filename = "CustomerTariffReport_" + day + "_" + mon + "_" + yr + "_" + hr + "" + n + "" + s + ".pdf";

		$http.post('app/freightReport/pdfCustTariff', $scope.freightReport).success(function(data) {
			$('#exportXl').remove();
			$('.excel').append('<div id="exportXl"></div>');
			var file = '<a id="tbPdfExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'
			$('#exportXl').append(file);
			$("#tbPdfExport").bind('click', function() {
				//  alert('clicked');
			});
			$('#tbPdfExport').simulateClick('click');
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		} else {
		logger.logError("Please select at least one field for Search!..");
	}
	};
});

app.controller('rrQuoteNoCheck', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, sharedProperties, $filter) {

	$scope.isCustomer = false;
	$scope.sectorList = [];
	$scope.mloList = [];

	var quotation = $scope.freightReport.quotationNo;
	var newMlo = $scope.freightReport.mloshtname;



	$scope.downloadNewFile = function(id) {
		$("#tbnewExport" + id).bind('click', function() {
			//  alert('clicked');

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

	$http.post('app/dashboard/getUserObj').success(function(comdatas) {
		$scope.companyCode = comdatas.companyCode;
		$scope.userDetails = comdatas;
	}).error(function(datas) {
		logger.logError("Error");
	});

	$http.get('app/Quotation/getCustomerMaster').success(function(datas) {
		$scope.mloList = datas.lQuotationBean;
	}).error(function(data) {

	});

	$http.get('app/customerRateRequest/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;


	}).error(function(data) {

	});

	$scope.ratecontrolList = [];
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;

	var url = 'app/ratecontrol/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
	$http.get(url).success(function(data) {
		if (data.success == true) {
			$scope.ratecontrolList = data.lRateControlBean;
		} else {
			logger.logError("Error Please Try Again");
		}

	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});

	$scope.lQuotationobj = [];

	$http.post('app/customerRateRequest/getQuotationDetails', quotation).success(function(data) {
		console.log(data);
		$scope.lQuotationobj = data.lQuotationBean;
		var genRRQuotation = $scope.lQuotationobj;
	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});

	$scope.cancel = function() {
		ngDialog.close();
	};


});

app.controller('transRRQuoteNoCheck', function($stateParams, $timeout, $scope, $rootScope, $http, $location, logger, utilsService, $state, $window, ngDialog, sharedProperties) {

	var quotation = $scope.freightReport.quotationNo;
	var newMlo = $scope.freightReport.mloshtname;
	$scope.isCustomer = false;
	$scope.lTransQuotobj = [];

	$http.post('app/transCustrateReq/view',
		quotation).success(function(data) {
			console.log(data);
			$scope.lTransQuotobj = data.lTransQuotBean;
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});


	$http.post('app/dashboard/getUserObj').success(function(comdatas) {
		$scope.companyCode = comdatas.companyCode;
	}).error(function(datas) {
		logger.logError("Error");
	});

	$scope.cancel = function() {
		ngDialog.close();
	};

	$http.get('app/Quotation/getCustomerMaster').success(function(datas) {
		$scope.mloList = datas.lQuotationBean;
	}).error(function(data) {

	});

	$scope.ratecontrolList = [];
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;

	var url = 'app/ratecontrol/validlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
	$http.get(url).success(function(data) {
		if (data.success == true) {
			$scope.ratecontrolList = data.lRateControlBean;
		} else {
			logger.logError("Error Please Try Again");
		}

	}).error(function(data) {
		logger.logError("Error Please Try Again");
	});


	$scope.downloadNewFile = function(id) {
		$("#tbnewExport" + id).bind('click', function() {
			//  alert('clicked');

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

	//$scope.saveAs = function() {


	$scope.transQuot[0].serCheck = $scope.freightReport.serCheck;

	$http.post('app/transCustrateReq/save', $scope.transQuot[0]).success(function(data) {
		if (data.success == true) {

			logger.logSuccess("Created Quotation ------ " + data.lTransQuotBean[0].quotationNo);
			ngDialog.close();
			$location.path('/reports/customerTariffReport');

		} else {
			logger.logError(data.message);
			ngDialog.close();
		}

	}).error(function(data) {
		logger.logError("Error Please Try Again");
		ngDialog.close();
	});
	//	}




});
