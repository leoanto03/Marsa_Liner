
app.controller('costcompletClosureSearchCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state, $controller,
	$modal, $location, $sce, $filter, $timeout) {

	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;
	$scope.rowCollection = [];

	$scope.costCompletion = {
		month: '',
		year: '',
		filePath: '',
		fileName: '',
		vesselCode: '',
		accountHead: '',
		accountHeadName: '',
		voyageCode: '',
		saildate: '',
		port: '',
		accountHeadl: [],
		method: '',
		includeHideVoy: false,
		objCompCodes: [],
		company: ''
	}

	$('#saildate').datetimepicker({
		format: 'DD/MM/YYYY',
		pickTime: false,
		minDate: "01/01/2015"
	})

	$scope.monthList = [];
	month = {};
	month.id = 'Jan';
	month.text = 'January';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Feb';
	month.text = 'Febuary';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Mar';
	month.text = 'March';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Apr';
	month.text = 'April';
	$scope.monthList.push(month);

	month = {};
	month.id = 'May';
	month.text = 'May';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Jun';
	month.text = 'June';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Jul';
	month.text = 'July';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Aug';
	month.text = 'August';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Sep';
	month.text = 'September';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Oct';
	month.text = 'October';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Nov';
	month.text = 'November';
	$scope.monthList.push(month);

	month = {};
	month.id = 'Dec';
	month.text = 'December';
	$scope.monthList.push(month);

	$scope.yearList = [];
	for (var i = 2024; i <= 2030; i++) {
		var year = {};
		year.id = i;
		year.text = '' + i;
		$scope.yearList.push(year);
	}

	$scope.companyList = [];


	$scope.dropDownList = function() {

		$http.post('app/operations/arrivalreport/vesselList').success(function(arrivalReportResultBean) {
			$scope.vesselList = arrivalReportResultBean.vesselList;
		}).error(function(data) {
			//logger.logError("Error Please Try Again");
		});

		$http.get('app/commonUtility/getCompanyList').success(function(datas) {
		    $scope.companyList = datas;
		    var defaultCompany = datas.find(function(c) { return c.baseCompany == 1; });
		    var defaultId = defaultCompany ? defaultCompany.id : (datas.length ? datas[0].id : null);
		    if (defaultId) {
		        $scope.costCompletion.objCompCodes = [defaultId];
		        $scope.costCompletion.company = defaultId;
		    }
		    $timeout(function() {
		        $("#txtCompanyCode option").each(function() {
		            $(this).prop('selected', $scope.costCompletion.objCompCodes.indexOf($(this).val().replace('string:', '')) !== -1);
		        });
		        $("#txtCompanyCode").multiselect({
		            maxHeight: 200,
		            includeSelectAllOption: true,
		            disableIfEmpty: true,
		            enableCaseInsensitiveFiltering: true,
		            onChange: function(element, checked) {
		                $timeout(function() {
		                    var selectedValues = $("#txtCompanyCode").val() || [];
		                    var cleanValues = selectedValues.map(function(v) { return v.replace('string:', ''); });
		                    $scope.costCompletion.company = cleanValues.join(",");
		                    $scope.costCompletion.objCompCodes = cleanValues;
		                });
		            }
		        });
		        $("#txtCompanyCode").multiselect('rebuild');
		    }, 1000, false);
		    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
		}).error(function(datas) {
		});

		$http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
			$scope.accountHeadList = datas.commonUtilityBean;

			$timeout(function() { // You might need this timeout to be sure
				// its run after DOM render.
				$("#ah_id").multiselect({
					maxHeight: 200,
					width: 160,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onChange: function(element, checked) {
						console.log(element);
						var ct = "";
						var ctname = "";
						if ($scope.accountHeadList.length > 0) {
							$scope.costCompletion.accountHead = '';
							angular.forEach($scope.costCompletion.accountHeadl, function(item, key) {
								if (ct == "") {
									ct = item.id;
									ctname = item.text;
								} else {
									ct += "~~" + item.id;
									ctname += "~~" + item.text;
								}
								$scope.costCompletion.accountHead = ct;
								$scope.costCompletion.accountHeadName = ctname;
							});
						}

						else {
							$scope.accountHeadList = [];
							$scope.accountHeadList = 'Select';
						}
					}
				});
				$("#ah_id").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-2');
			}, 2, false);

		}).error(function(data) {

		});

	};
	$scope.dropDownList();

	$scope.$watch('costCompletion.vesselCode', function(newValue, oldValue) {
		$scope.costCompletion.voyageCode = "";
		if (newValue != '' && newValue != undefined) {
			$http.post('app/operations/arrivalreport/voyageListbyTimeframe', $scope.costCompletion).success(function(arrivalReportResultBean) {
				$scope.voyageList = arrivalReportResultBean.voyageList;
			}).error(function(data) {
				//logger.logError("Error Please Try Again");
			});
		} else {
			$scope.voaygeList = [];
			$scope.costCompletion.voyageCode = '';
		}

	});

	$scope.$watch('costCompletion.voyageCode', function(newValue, oldValue) {

		if (newValue != '' && newValue != undefined) {
			$http.get('app/loadingSummary/voyagePort?voyageCode=' + newValue).success(function(datas) {
				$scope.polList = datas.listPolList;
			}).error(function(data) {
			});
		} else {
			$scope.polList = [];
			$scope.costCompletion.port = '';
		}

	});

	$scope.getInitialList = function() {

		$('.LoadingIndicator').show();

		$scope.costCompletion.method = 'List';

		$http.post('app/costCompletion/getList', $scope.costCompletion).success(function(data) {
			$scope.rowCollection = data.listBean;
			$('.LoadingIndicator').hide();
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	$scope.getInitialList();

	$scope.search = function() {

		$scope.costCompletion.method = 'Search';
		$('.LoadingIndicator').show();
		$http.post('app/costCompletion/getList', $scope.costCompletion).success(function(data) {
			$scope.rowCollection = data.listBean;
			$('.LoadingIndicator').hide();
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	};

	$scope.formreset = function() {

		$scope.costCompletion = {
			month: '',
			year: '',
			company: '',
			filePath: '',
			fileName: '',
			vesselCode: '',
			accountHead: '',
			accountHeadName: '',
			voyageCode: '',
			saildate: '',
			port: '',
			accountHeadl: [],
			method: ''
		};

		$scope.cleardata('ah_id');
		$scope.cleardata('txtCompanyCode');
	}

	$scope.cleardata = function(id) {
		$timeout(function() {
			$("#" + id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	}

	$scope.viewProvision = function(rowdet) {

		var vessel = rowdet.vesselId;
		var voyage = rowdet.voyageId;
		var year = rowdet.year;
		var month = rowdet.month;

		$('.LoadingIndicator').show();

		// Use $state.go with state options to prevent URL parameters
		$state.go('app.finance.reports.expense.costcompletClosureadd', {}, {
			reload: true,
			inherit: false,
			notify: true
		});

		// You can also pass parameters without them being part of the URL directly through $rootScope or a service
		$rootScope.vessel = vessel;
		$rootScope.voyage = voyage;
		$rootScope.year = year;
		$rootScope.month = month;
		$rootScope.ahname = rowdet.accountHeadName;
		$rootScope.ahid = rowdet.accountHead;

	}

	$scope.hideVoyage = function(rowdet, type) {


		$scope.costCompletion.vesselId = rowdet.vesselId;
		$scope.costCompletion.voyageId = rowdet.voyageId;
		$scope.costCompletion.month = rowdet.month;
		$scope.costCompletion.year = rowdet.year;
		$scope.costCompletion.voyhide = type;

		$http.post('app/costCompletion/voyageHide', $scope.costCompletion).success(function(data) {
			if (data.success) {
				if (type == 'Hide') {
					logger.logSuccess(rowdet.voyageId + ' Voyage was made hidden Successfully..!');
				} else {
					logger.logSuccess(rowdet.voyageId + ' Voyage opened Successfully..!');
				}
				$state.reload();
			} else {
				logger.logError("Please check with Support..!");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

});


app.controller('costcompletClosureAddCtrl', function($templateCache, $scope, $rootScope, $http, logger, $log, ngDialog, $state, $controller,
	$modal, $location, $sce, $filter, $timeout, $window) {

	$scope.hideUploadIcon = true;
	$scope.hideAddIcon = true;
	$scope.hideEditIcon = true;
	$scope.acctHeadList = [];
	$scope.popupTotal = 0;

	$scope.costCompl = {
		accountHead: $rootScope.ahid,
		accountHeadName: $rootScope.ahname,
		ahcode: '',
		voyageId: $rootScope.voyage,
		port: '',
		month: $rootScope.month,
		year: $rootScope.year,
		detailList: [],
		method: '',
		jvDate: ''
	};

	$scope.subCostCompl = {
		accountHead: '',
		accountHeadName: '',
		ahcode: '',
		voyageId: '',
		port: '',
		month: '',
		year: '',
		subdetailList: [],
		breakUpList: [],
		method: '',
		jvDate: '',
		remarks: '',
		rowindex: '',
		ind: '',
		portrowindex: '',
		check: false,
		oppAcctHead: '',
		oppAcctHead1: ''
	};

	var ahlist = $rootScope.ahname.split("~~");
	console.log(ahlist);

	angular.forEach(ahlist, function(row, ind) {

		var table = {
			id: row.slice(0, 8),
			text: row
		}

		$scope.acctHeadList.push(table);

	});

	$scope.getDetailList = function() {

		$scope.costCompl.method = 'voySearch';
		$('.LoadingIndicator').show();

		$http.post('app/costCompletion/getBalanceList', $scope.costCompl).success(function(data) {
			$scope.costCompl.detailList = data.listBean;
			$('.LoadingIndicator').hide();
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});

	}

	$scope.getDetailList();


	$scope.$watch('costCompl.ahcode', function(newValue, oldValue) {

		$scope.costCompl.accountHead = newValue;
		$scope.costCompl.method = 'voySearch';
		$('.LoadingIndicator').show();
		$scope.getDetailList();
		$('.LoadingIndicator').hide();


	});


	var oldIndex = 0;
	var oldfirInd = 0;
	var checkind = 0;
	$scope.mergecol = false;

	$scope.toggleTable = function(trIndex, objItem, trxIndex, objSubItem) {

		$('.LoadingIndicator').show();

		if ((oldIndex != trxIndex && oldfirInd != trIndex) || (oldfirInd == trIndex && oldIndex != trxIndex) ||
			(oldfirInd != trIndex && oldIndex == trxIndex)) {
			$scope.costCompl.detailList[oldfirInd].subdetailList[oldIndex].subListStatus = false;
		}
		$scope.mergecol = false;
		$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].subListStatus = $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].subListStatus == true ? false : true;
		oldfirInd = trIndex;
		oldIndex = trxIndex;
		$scope.mergecol = true;
		$scope.nonjv = false;
		$scope.breakUpList = [];
		var objectBean = {
			accountHead: objItem.accountHead,
			voyageId: $rootScope.voyage,
			port: objSubItem.port,
			provision: objSubItem.provision
		}

		$http.post('app/costCompletion/getBrkList', objectBean).success(function(data) {
			$scope.breakUpList = data.listBean;

			angular.forEach($scope.breakUpList, function(row, index) {
				$timeout(function() {
					$('#jvdate' + index).datetimepicker({
						format: 'DD/MM/YYYY',
						pickTime: false
					})
				}, 500);

			});

			let uniqueList = data.oppAcctHeadList.filter((obj, index, self) =>
				index === self.findIndex(o => o.id === obj.id && o.port === objSubItem.port)
			);

			$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList = angular.copy($scope.breakUpList);
			$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].oppAcctHeadList = uniqueList;

			$('.LoadingIndicator').hide();

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
	};

	$scope.nonjv = false;
	$scope.others = false;

	$scope.fetchDetails = function(trIndex, objItem, trxIndex, objSubItem, brkIndex, objBrkItem) {

		if (objBrkItem.oppAcctHead === 'Others') {
			$scope.others = true;
			$scope.nonjv = true;
		} else {

			$scope.others = false;
			var acctheadlist = $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].oppAcctHeadList.filter(row => row.id === objBrkItem.oppAcctHead);
			console.log(acctheadlist);

			$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].narration = acctheadlist[0].narration;
			$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks = acctheadlist[0].remarks;
			$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].draftjv = acctheadlist[0].draftjv;

			if (acctheadlist[0].draftjv != '-') {
				$scope.nonjv = true;
			}
		}

	};


	$scope.saveRemarks = function(trIndex, objItem, trxIndex, objSubItem, brkIndex, objBrkItem) {

		$('.LoadingIndicator').show();

		if ($scope.others && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead === 'Others' &&
			($scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead != '')) {
				
			if ($scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks != '') {

				var objectBean = {
					voyageId: $rootScope.voyage,
					month: $rootScope.month,
					year: $rootScope.year,
					port: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].port,
					accountHead: $scope.costCompl.detailList[trIndex].accountHead,
					saildate: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].saildate,
					remarks: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks,
					oppAcctHead: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead,
					oppAcctHead1: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead1
				}

				$http.post('app/costCompletion/saveRemarks', objectBean).success(function(data) {
					if (data.success) {
						logger.logSuccess("Remarks Saved Successfully...!");
					} else {
						logger.logError("Error while saving the Remarks, please check with Support!");
					}

				}).error(function(data) {
					logger.logError("Error Please Try Again");
				});

			} else {
				logger.logError("Please provide the remarks on the row number - " + (brkIndex + 1) + "..!");
			}

		} else {
			logger.logError("Please provide the Opposite Account Head on - " + (brkIndex + 1) + " for posting the JV !");
		}


		$('.LoadingIndicator').hide();

	};

	$scope.breakUP = function(trIndex, objItem, trxIndex, objSubItem, brkIndex, objBrkItem) {

		$('.LoadingIndicator').show();

		$scope.subCostCompl.accountHead = objItem.accountHead;
		$scope.subCostCompl.ahcode = objItem.accountHead;
		$scope.subCostCompl.voyageId = $rootScope.voyage;
		$scope.subCostCompl.month = $rootScope.month;
		$scope.subCostCompl.year = $rootScope.year;
		$scope.subCostCompl.port = objSubItem.port;
		$scope.subCostCompl.ind = trIndex;
		$scope.subCostCompl.rowindex = trxIndex;
		$scope.subCostCompl.portrowindex = brkIndex;

		var tempbreakUpList = $scope.subCostCompl.breakUpList;
		$scope.subCostCompl.breakUpList = [];

		$http.post('app/costCompletion/getBreakUp', $scope.subCostCompl).success(function(result1) {
			$scope.subCostCompl.breakUpList = result1.breakUpList;

			angular.forEach(tempbreakUpList, function(row, ind) {
				angular.forEach($scope.subCostCompl.breakUpList, function(rowx, indx) {
					if (rowx.chargetype == row.chargetype) {
						if (row.check) {
							rowx.check = true;
							rowx.select = true;
						} else {
							rowx.check = false;
							rowx.select = false;
						}
					}

				});

			});

			ngDialog.open({
				scope: $scope,
				template: 'breakUpTemplate',
				controller: $controller('breakUpCtrl', {
					$scope: $scope,
				}),
				className: 'ngdialog-theme-plain',
				showClose: false,
				closeByDocument: false,
				closeByEscape: true
			});

		});

		$('.LoadingIndicator').hide();

	}

	$scope.popupCancel = function() {
		ngDialog.close();
	};

	var oldValue = 0;
	var oldInd = 99;
	var estimateAct = 0;
	$scope.calculateEstPopup = function(list, ind, rowindex, portrowindex, trIndex) {

		if (oldInd == 99 || oldInd != rowindex) {
			estimateAct = 0;
			oldInd = rowindex;
		}

		if (oldValue == 0) {
			oldValue = $scope.costCompl.detailList[ind].subdetailList[rowindex].breakUpList[portrowindex].provision;
		}

		angular.forEach(list, function(row, index) {
			if (index == trIndex) {
				if (row.select) {
					row.check = true;
					estimateAct = estimateAct + row.bcamount;
				} else {
					if (row.check) {
						row.check = false;
						estimateAct = estimateAct - row.bcamount;
					}
				}
			}

		});

		$scope.popupTotal = parseFloat(estimateAct.toFixed(2));

		if ($scope.popupTotal == 0) {
			$scope.costCompl.detailList[ind].subdetailList[rowindex].breakUpList[portrowindex].provision = parseFloat(oldValue);
		} else {
			$scope.costCompl.detailList[ind].subdetailList[rowindex].breakUpList[portrowindex].provision = parseFloat("-" + $scope.popupTotal);
		}

	};

	$scope.closeProvision = function(trIndex, objItem, trxIndex, objSubItem, brkIndex, objBrkItem) {

		$('.LoadingIndicator').show();

		$scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].jvDate = $('#jvDateVal' + brkIndex).val();

		if ($scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks != '') {
			if ($scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].jvDate != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].jvDate != '') {

				if (($scope.others && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead === 'Others' &&
					($scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead1 != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead1 != '')) || 
					(!$scope.others && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead != undefined && $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead != '')) {

					var objectBean = {
						voyageId: $rootScope.voyage,
						month: $rootScope.month,
						year: $rootScope.year,
						port: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].port,
						accountHead: $scope.costCompl.detailList[trIndex].accountHead,
						saildate: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].saildate,
						remarks: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].remarks,
						provision: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].provision,
						oppAcctHead: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead,
						oppAcctHead1: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].oppAcctHead1,
						jvDate: $scope.costCompl.detailList[trIndex].subdetailList[trxIndex].breakUpList[brkIndex].jvDate
					}

					$http.post('app/costCompletion/closeProvision', objectBean).success(function(data) {
						if (data.success) {
							logger.logSuccess("Provision closed successfully - " + data.closedJV);
							$scope.getDetailList();
						} else {
							if (data.message != '') {
								logger.logError(data.message);
							} else {
								logger.logError("Error in Closing Provision, Please check with Support for further assitance!");
							}
						}

					}).error(function(data) {
						logger.logError("Error Please Try Again");
					});

				} else {
					logger.logError("Please provide the Opposite Account Head on - " + (brkIndex + 1) + " for posting the JV !");
				}

			} else {
				logger.logError("Please provide the Date on - " + (brkIndex + 1) + " as this will be considered as the JV date for the JV posting!");
			}
		} else {
			logger.logError("Please provide the remarks on the row number - " + (brkIndex + 1) + " as this will be used as narration for the JV posting!");
		}

		$('.LoadingIndicator').hide();

	}

	$scope.viewJv = function(draftjv) {

		// Convert to a valid string (if it's an object)
		let draftjvId = encodeURIComponent(draftjv.id || draftjv.toString()); // Use a unique property or stringify
		let newPath = "/MARSALINER/#/transaction/journalvoucher/costClosureDraftApprovel/" + draftjvId;

		$window.open(newPath);
	}

});

app.controller('breakUpCtrl', function($scope, $http, ngDialog, logger, toaster, $rootScope, $filter) {

	$scope.seldel = function(calculateEstPopup, selectAll) {

		angular.forEach(calculateEstPopup, function(row, index) {

			if (row.status != 'Approved') {

				if (selectAll) {

					row.select = true;
				} else {
					row.select = false;
				}

			} else {
				row.select = false;
			}

		});
	}

	$scope.popupCancel = function() {
		ngDialog.close();
	};


});