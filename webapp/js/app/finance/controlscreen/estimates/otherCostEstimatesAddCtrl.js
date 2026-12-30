'use strict';
app.controller('otherCostestimatesAddCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $stateParams, $controller, $timeout) {

	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.wprDisabledAccountHeads = [];
	$scope.isPendingWPRClosed = false;
	$scope.isPendingWPRUnlocked = false;
	$scope.isDraft = false;

	$scope.otherCostHdr = {
		vessel: '',
		voyage: '',
		port: '',
		portseq: '',
		jvDate: '',
		jvNo: '',
		otherCostDlt: [],
		files: []
	};

	$scope.getDropdownvalue = function() {
		$scope.defaultvoyageList = [];
		$http.get('app/portTariffDetails/vessel?formCode=' + $('#form_code_id').val()).success(function(datas) {
			$scope.vesselList = datas.lPortTariffBean;
			$scope.defaultvesselList = datas.lPortTariffBean;
		}).error(function(data) {

		});


		// ADDED TO PREVENT APPROVAL FOR '50' OPERATION ACCOUNTHEADS
		$http.get('app/disbursementinvoice/getWPRDisabledAccountHeads').success(function(datas) {
		    $scope.wprDisabledAccountHeads = datas;
		}).error(function(datas) { });
		
		//$scope.onSearch('firstload');
	}
	$scope.getDropdownvalue();

	$scope.$watch('otherCostHdr.vessel', function(newValue, oldValue) {
		var tempvoyagelist = [];
		if (newValue != '' && newValue != undefined) {

			$http.get('app/commonUtility/voyageList?vesselCode=' + newValue.id).success(function(datas) {
				$scope.voyageList = datas;
			}).error(function(data) {

			});

			//$scope.voyage = '';
		} else {

			/*$scope.voyageList = [];
			$scope.voyage = '';
			$scope.otherCostHdr.voyage = ''
			$scope.otherCostHdr.port = '';
			$scope.port = '';
			$scope.portList = [];*/
		}
	});

	$scope.$watch('otherCostHdr.voyage', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.post('app/portTariffDetails/port', newValue.id).success(function(datas) {
				$scope.portList = datas.lPortTariffBean;
			}).error(function(data) {

			});
			
			$http.get('app/weekReport/checkPendingWPRClosed?voyageId='+newValue.id).success(function(data) {
				$scope.isPendingWPRClosed = data;
			}).error(function(data) { });

			$http.get('app/weekReport/checkPendingWPRUnlocked?voyageId='+newValue.id).success(function(data) {
				$scope.isPendingWPRUnlocked = data;
			}).error(function(data) { });

			/*$scope.vessel = newValue.vessel;
			$scope.otherCostHdr.port = '';*/

		} else {


			/*$scope.otherCostHdr.port = '';
			$scope.port = '';
			$scope.portList = [];*/
		}
	});

	$scope.totalCal = function(costType, all) {
		var ocTotal = 0;
		$scope.isDraft = false;
		if (costType == 'other' || all == 'all') {

			angular.forEach($scope.otherCostHdr.otherCostDlt, function(value, key) {
				if (value.bcAmount == '' || value.bcAmount == 'NaN' || value.bcAmount == undefined) {
					ocTotal = ocTotal + parseFloat(0);
				} else {
					ocTotal = ocTotal + parseFloat(value.bcAmount);
				}
				
				if(value.bcAmount > 10000) {
					$scope.isDraft = true;
				}

			});
			$scope.otherCostTotal = ocTotal;
		}

	}

	var path = $location.path();
	var splitPath = path.split("/");
	var selectedmasterCode = splitPath[splitPath.length - 1];

	if (selectedmasterCode == "otherCostestimatesAdd") {
		$scope.isEdit = false;
		$scope.otherCostHdr.isEdit = 'false';
	} else {
		$scope.isEdit = true;
		$scope.otherCostHdr.isEdit = 'true';
		var url = 'app/estimates/getEditList?estidcode=' + selectedmasterCode;
		$http.get(url).success(function(result) {

			let vesselCode = result.otherCostList[0].voyageCode;

			// Split the string using "-" and get the first part
			let extractedCode = vesselCode.split("-")[0];
			$scope.otherCostHdr.vessel = extractedCode;
			$scope.otherCostHdr.voyage = result.otherCostList[0].voyageCode;
			$scope.otherCostHdr.port = result.otherCostList[0].port;
			$scope.otherCostHdr.otherCostDlt = result.otherCostList;

			/*for (let dtlIndex = 0; dtlIndex < $scope.otherCostHdr.otherCostDlt.files_Dlt.length; dtlIndex++) {
				
				}*/

			angular.forEach($scope.otherCostHdr.otherCostDlt[0].files_Dlt, function(row, index) {

				row.file_flag = true;

			});

			$scope.totalCal('other', 'all')
		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});

	}


	$scope.addCredRow = function(otherCostDlt) {
		var len = 0;

		if ($scope.otherCostHdr.otherCostDlt == null || $scope.otherCostHdr.otherCostDlt == undefined) {
			$scope.otherCostHdr.otherCostDlt = [];
		} else {
			len = $scope.otherCostHdr.otherCostDlt.length;
		}
		var crAcct = '', drAcct = '';

		var table = {
			costType: 'Other Cost',
			accountHeadCode: drAcct,
			accountHeadName: '',
			crAccountHeadCode: crAcct,
			crAccountHeadName: '',
			currency: 'USD',
			exchangeRate: 1,
			bcAmount: '',
			tcAmount: '',
			otherRemarks: '',
			journalNo: '',
			slNo: 0,
			port: '',
			drSubAccountCode: '',
			drSubAccountName: '',
			crSubAccountCode: '',
			crSubAccountName: '',
			drSubAccountCodeList: [],
			crSubAccountCodeList: [],
			files_Dlt: []

		};
		table.siNo = len + 1;
		$scope.otherCostHdr.otherCostDlt.push(table);

	};

	$scope.addCredRow();
	/**
  * LPO Detail Table - remove Row
  */
	$scope.otherCostHdr.deletedEstDtl = [];
	var delDtl = [];
	$scope.removeCredRow = function(otherCostDlt) {
		$scope.tablerow = [];
		angular.forEach(otherCostDlt, function(row, index) {
			var check = row.select;
			console.log(index);
			if (check == undefined || check == "") {
				$scope.tablerow.push(row);
			} else {
				if (row.slNo > 0) {
					delDtl.push(row.slNo);
				}
			}
		});
		$scope.otherCostHdr.otherCostDlt = $scope.tablerow;
		$scope.otherCostHdr.deletedEstDtl = delDtl;
		$scope.totalCal('', 'all');
	};

	$scope.getDropDownValues = function() {
		$http.get('app/invoice/lpo/getAccountList').success(function(datas) {
			$scope.accountList = datas;
		}).error(function(datas) {
		});
	};
	$scope.getDropDownValues();

	$scope.cancel = function() {
		$location.path("/controlscreen/otherCostestimatesList");
	};


	$scope.openDatePopup = function(opr, method) {
		$scope.otherCostHdr.operation = opr;
		$('#approvebutton').attr('disabled', true);
		if (method == 'approve' || method == 'saveapprove') {
			$scope.otherCostHdr.method = method;
			ngDialog.open({
				scope: $scope,
				template: 'estimateacctposting',
				controller: $controller('estimatesDateCtrl', {
					$scope: $scope
				}),
				className: 'ngdialog-theme-plain',
				showClose: false,
				closeByDocument: false,
				closeByEscape: false,
				preCloseCallback: $scope.getList
			});
		} else {
			$scope.otherCostHdr.operation = opr;
			$scope.saveEstimates(opr);
		}
	}

	$scope.approveEstimates = function(opr) {

		var i = 1;
		var errorMsg = '';
		var otherCostValid = false;
		angular.forEach($scope.otherCostHdr.otherCostDlt, function(otherCost) {
			if (otherCost.accountHeadCode == '' || otherCost.accountHeadCode == null || otherCost.accountHeadCode == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Dr.Account should be mandatory <br>";
			} else if (otherCost.crAccountHeadCode == '' || otherCost.crAccountHeadCode == null || otherCost.crAccountHeadCode == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Cr.Account should be mandatory <br>";
			} else if (($scope.wprDisabledAccountHeads.includes(otherCost.accountHeadCode) || $scope.wprDisabledAccountHeads.includes(otherCost.crAccountHeadCode)) && $scope.isPendingWPRClosed && otherCost.bcAmount >= 500) {
				otherCostValid = true;
				errorMsg += "Row-" + i + " Pending WPR Closed for the voyage. Amount greater than 500 USD is not allowed for the Accounthead - " + otherCost.accountHeadCode + "<br>";
			}
			
			if(otherCost.accountHeadCode && otherCost.crAccountHeadCode && otherCost.accountHeadCode == otherCost.crAccountHeadCode){
				otherCostValid = true;
				errorMsg += "Row-" + i + " Dr.Account Head-" + otherCost.accountHeadCode + " & Cr.Account Head-" + otherCost.crAccountHeadCode +" should not be the same..!" + "<br>";
			}
			
			if (otherCost.otherRemarks == '' || otherCost.otherRemarks == null || otherCost.otherRemarks == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Other Remarks should be mandatory <br>";
			}
			if (otherCost.accountHeadCode == '20050001' || otherCost.accountHeadCode == '20050002' || otherCost.accountHeadCode == '20050003' || otherCost.accountHeadCode == '20050004' ||
				otherCost.accountHeadCode == '20050005' || otherCost.accountHeadCode == '20050017' || otherCost.accountHeadCode == '20050026' || otherCost.accountHeadCode == '20050031') {
				if (otherCost.port == '' || otherCost.port == null || otherCost.port == undefined) {
					otherCostValid = true;
					errorMsg += 'Row-' + i + " POL should be mandatory <br>";
				}
			}
			i = i + 1;
		});

		if (otherCostValid) {
			$('#approvebutton').attr('disabled', false);
			logger.logError(errorMsg);
		} else if ($scope.isDraft && $scope.isPendingWPRUnlocked) { 
			$scope.saveAsDraft();
			console.log("Draft Entry Saved 1");
		} else {

			if ($scope.otherCostHdr.voyage.text != undefined || $scope.otherCostHdr.vessel.text != undefined) {
				$scope.otherCostHdr.voyage = $scope.otherCostHdr.voyage.text;
				$scope.otherCostHdr.vessel = $scope.otherCostHdr.vessel.text;
			}
			$scope.otherCostHdr.voyageId = $scope.otherCostHdr.voyage;

			$scope.otherCostHdr.otherCostList = $scope.otherCostHdr.otherCostDlt;

			if ($scope.otherCostHdr.isEdit == 'true') {
				$scope.otherCostHdr.masterCode = selectedmasterCode;
				$scope.otherCostHdr.isEdit = 'true';
				$scope.otherCostHdr.otherCostList[0].exchangeRate = 1;
				$scope.otherCostHdr.otherCostList[0].currency = 'USD';
			}

			$http.post('app/estimates/checkShiftBooking', $scope.otherCostHdr).success(function(resultBean) {
				if (resultBean.success || true) {
					$http.post('app/estimates/approveothercostestimate', $scope.otherCostHdr).success(function(resultBean) {
						
						if(resultBean.success == false && resultBean.message) {
							logger.logError(resultBean.message);
							return;
						}
						
						$('#approvebutton').attr('disabled', false);

						if ($scope.isEdit == false) {
							$scope.isFile = false;

							let fileIndex = 0;

							for (let dtlIndex = 0; dtlIndex < resultBean.estimates.otherCostList.length; dtlIndex++) {

								var frmData = new FormData();
								let otherCostDtlId = resultBean.estimates.otherCostList[dtlIndex].otherCostDltId;

								for (let fileCount = 0; fileCount < $scope.files_Dlt.length; fileCount++) {

									if (dtlIndex == $scope.files_Dlt[fileCount].index) {
										const currentFile = $scope.files_Dlt[fileCount];
										frmData.append("files", currentFile.file);
									}

								}
								console.log(frmData.getAll("files"));
								frmData.append("estimateCode", resultBean.estimates.estimateCode);
								frmData.append("otherCostId", otherCostDtlId);

								// logic to save file

								$.ajax({
									type: "POST",
									url: "app/estimates/saveUploadFiles",
									data: frmData,
									enctype: "multipart/form-data",
									contentType: false,
									processData: false,
									success: function(resp) {
										if (resp.success == true) {
											logger.logSuccess("File Uploaded succesfully");
											if (resultBean.success) {
											logger.logSuccess(resultBean.message);
											if (resultBean.code != '') {
												$location.path("/controlscreen/otherCostestimatesList");
												var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
												var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
												wnd.print();
											}

										} else {
											logger.logError(resultBean.message);
										}
										} else {
											logger.logError("Fails to Upload");
										}
									},
									error: function(err) {
										logger.logError("Upload file should not empty");
									}
								});

							}

						} else {
							$scope.isFile = false;

							let fileIndex = 0;

							for (let dtlIndex = 0; dtlIndex < resultBean.estimates.otherCostList.length; dtlIndex++) {

								var frmData = new FormData();
								let otherCostDtlId = selectedmasterCode;

								for (let fileCount = 0; fileCount < $scope.files_Dlt.length; fileCount++) {

									if (dtlIndex == $scope.files_Dlt[fileCount].index) {
										const currentFile = $scope.files_Dlt[fileCount];
										frmData.append("files", currentFile.file);
									}

								}
								console.log(frmData.getAll("files"));
								frmData.append("estimateCode", resultBean.estimates.estimateCode);
								frmData.append("otherCostId", otherCostDtlId);

								// logic to save file

								$.ajax({
									type: "POST",
									url: "app/estimates/saveUploadFiles",
									data: frmData,
									enctype: "multipart/form-data",
									contentType: false,
									processData: false,
									success: function(resp) {
										if (resultBean.success) {
											logger.logSuccess(resultBean.message);
											if (resultBean.code != '') {
												$location.path("/controlscreen/otherCostestimatesList");
												var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
												var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
												wnd.print();
											}
										} else {
											logger.logError(resultBean.message);
										}
									},
									error: function(err) {
										logger.logError("Upload file should not empty");
									}
								});

							}
						}


						/*if (resultBean.success) {

							logger.logSuccess(resultBean.message);

							if (resultBean.code != '') {
								$location.path("/controlscreen/otherCostestimatesList");
								var url = 'app/journalVoucher/print?journalNo=' + resultBean.code;
								var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
								wnd.print();
							}

						} else {
							logger.logError(resultBean.message);
						}*/
					}).error(function(data) {
						logger.logError("Unable to Approve");
					});
				} else {
					logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
				}

			}).error(function(data) {
				logger.logError("Unable to Approve");
			});

		}
	}

	$scope.saveEstimates = function(opr) {
		var i = 1;
		var errorMsg = '';
		var otherCostValid = false;
		angular.forEach($scope.otherCostHdr.otherCostDlt, function(otherCost) {
			if (otherCost.accountHeadCode == '' || otherCost.accountHeadCode == null || otherCost.accountHeadCode == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Dr.Account should be mandatory <br>";
			} else if (otherCost.crAccountHeadCode == '' || otherCost.crAccountHeadCode == null || otherCost.crAccountHeadCode == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Cr.Account should be mandatory <br>";
			} else if (($scope.wprDisabledAccountHeads.includes(otherCost.accountHeadCode) || $scope.wprDisabledAccountHeads.includes(otherCost.crAccountHeadCode)) && $scope.isPendingWPRClosed && otherCost.bcAmount >= 500) {
				otherCostValid = true;
				errorMsg += "Row-" + i + " Pending WPR Closed for the voyage. Amount greater than 500 USD is not allowed for the Accounthead - " + otherCost.accountHeadCode + "<br>";
			}
			
			if(otherCost.accountHeadCode && otherCost.crAccountHeadCode && otherCost.accountHeadCode == otherCost.crAccountHeadCode){
				otherCostValid = true;
				errorMsg += "Row-" + i + " Dr.Account Head-" + otherCost.accountHeadCode + " & Cr.Account Head-" + otherCost.crAccountHeadCode +" should not be the same..!" + "<br>";
			}
			
			if (otherCost.otherRemarks == '' || otherCost.otherRemarks == null || otherCost.otherRemarks == undefined) {
				otherCostValid = true;
				errorMsg += 'Row-' + i + " Other Remarks should be mandatory <br>";
			}
			if (otherCost.accountHeadCode == '20050001' || otherCost.accountHeadCode == '20050002' || otherCost.accountHeadCode == '20050003' || otherCost.accountHeadCode == '20050004' ||
				otherCost.accountHeadCode == '20050005' || otherCost.accountHeadCode == '20050017' || otherCost.accountHeadCode == '20050026' || otherCost.accountHeadCode == '20050031') {
				if (otherCost.port == '' || otherCost.port == null || otherCost.port == undefined) {
					otherCostValid = true;
					errorMsg += 'Row-' + i + " POL should be mandatory <br>";
				}
			}
			i = i + 1;
		});

		if (otherCostValid) {
			$('#approvebutton').attr('disabled', false);
			logger.logError(errorMsg);
		} else {
			if ($scope.isEdit == false) {

				if ($scope.otherCostHdr.voyage.text != undefined || $scope.otherCostHdr.vessel.text != undefined) {
					$scope.otherCostHdr.voyage = $scope.otherCostHdr.voyage.text;
					$scope.otherCostHdr.vessel = $scope.otherCostHdr.vessel.text;
				}
				$scope.otherCostHdr.voyageId = $scope.otherCostHdr.voyage;
				$scope.otherCostHdr.otherCostList = $scope.otherCostHdr.otherCostDlt;

				$http.post('app/estimates/checkShiftBooking', $scope.otherCostHdr).success(function(resultBean) {
					if (resultBean.success) {
						$http.post('app/estimates/saveothercostestimate', $scope.otherCostHdr).success(function(resultBean) {

							if(resultBean.success == false && resultBean.message) {
								logger.logError(resultBean.message);
								return;
							}
							
							$('#approvebutton').attr('disabled', false);

							$scope.isFile = false;

							let fileIndex = 0;

							for (let dtlIndex = 0; dtlIndex < resultBean.estimates.otherCostList.length; dtlIndex++) {

								var frmData = new FormData();
								let otherCostDtlId = resultBean.estimates.otherCostList[dtlIndex].otherCostDltId;

								for (let fileCount = 0; fileCount < $scope.files_Dlt.length; fileCount++) {

									if (dtlIndex == $scope.files_Dlt[fileCount].index) {
										const currentFile = $scope.files_Dlt[fileCount];
										frmData.append("files", currentFile.file);
									}

								}
								console.log(frmData.getAll("files"));
								frmData.append("estimateCode", resultBean.estimates.estimateCode);
								frmData.append("otherCostId", otherCostDtlId);

								// logic to save file

								$.ajax({
									type: "POST",
									url: "app/estimates/saveUploadFiles",
									data: frmData,
									enctype: "multipart/form-data",
									contentType: false,
									processData: false,
									success: function(resp) {
										if (resp.success == true) {
											logger.logSuccess("File Uploaded succesfully");
											if (resultBean.success) {
												logger.logSuccess(resultBean.message);
												$location.path("/controlscreen/otherCostestimatesList");
											} else {
												logger.logError(resultBean.message);
											}
										} else {
											logger.logError("Fails to Upload");
										}
									},
									error: function(err) {
										logger.logError("Upload file should not empty");
									}
								});

							}
						}).error(function(data) {
							logger.logError("Unable to Save");
						});
					} else {
						logger.logError("Can't Approve, Port sequence mismatch between Plan Voyage and loading summary..");
					}
				}).error(function(data) {
					logger.logError("Unable to Save");
					$('#approvebutton').attr('disabled', false);
				});
			} else {
				$scope.otherCostHdr.voyageId = $scope.otherCostHdr.voyage;
				$scope.otherCostHdr.otherCostList = $scope.otherCostHdr.otherCostDlt;
				$scope.otherCostHdr.masterCode = selectedmasterCode;
				$http.post('app/estimates/updateothercostestimate', $scope.otherCostHdr).success(function(resultBean) {
					$('#approvebutton').attr('disabled', false);
					$scope.isFile = false;

					let fileIndex = 0;

					for (let dtlIndex = 0; dtlIndex < resultBean.estimates.otherCostList.length; dtlIndex++) {

						var frmData = new FormData();
						let otherCostDtlId = selectedmasterCode;

						for (let fileCount = 0; fileCount < $scope.files_Dlt.length; fileCount++) {

							if (dtlIndex == $scope.files_Dlt[fileCount].index) {
								const currentFile = $scope.files_Dlt[fileCount];
								frmData.append("files", currentFile.file);
							}

						}
						console.log(frmData.getAll("files"));
						frmData.append("estimateCode", resultBean.estimateCode);
						frmData.append("otherCostId", otherCostDtlId);

						// logic to save file

						$.ajax({
							type: "POST",
							url: "app/estimates/saveUploadFiles",
							data: frmData,
							enctype: "multipart/form-data",
							contentType: false,
							processData: false,
							success: function(resp) {
								if (resp.success == true) {
									logger.logSuccess("File Uploaded succesfully");
									if (resultBean.success) {
										logger.logSuccess(resultBean.message);
										$location.path("/controlscreen/otherCostestimatesList");
									} else {
										logger.logError(resultBean.message);
									}
								} else {
									logger.logError("Fails to Upload");
								}
							},
							error: function(err) {
								logger.logError("Upload file should not empty");
							}
						});

					}

					/*	if (resultBean.success) {
							logger.logSuccess(resultBean.message);
							$location.path("/controlscreen/otherCostestimatesList");
						} else {
							logger.logError(resultBean.message);
						}*/
				}).error(function(data) {
					logger.logError("Unable to Save");
				});
			}
		}

	}
	
	$scope.saveAsDraft = async function() {
		
		const resp = await $http.post('app/estimates/checkShiftBooking', $scope.otherCostHdr);
		
		if(resp.data.success == false) {
			logger.logError("Unable to Approve");
		}
		
		if ($scope.otherCostHdr.voyage.text != undefined || $scope.otherCostHdr.vessel.text != undefined) {
			$scope.otherCostHdr.voyage = $scope.otherCostHdr.voyage.text;
			$scope.otherCostHdr.vessel = $scope.otherCostHdr.vessel.text;
		}
		$scope.otherCostHdr.voyageId = $scope.otherCostHdr.voyage;
		$scope.otherCostHdr.otherCostList = $scope.otherCostHdr.otherCostDlt;
		
		$http.post('app/estimates/saveAsDraftOtherCostEstimates', $scope.otherCostHdr).success(function(resultBean) {
			
			if(resultBean.success) {
				
				if ($scope.files_Dlt.length > 0) {
					
		           angular.forEach($scope.files_Dlt, function(files, index) {
		               var frmData = new FormData();
		               frmData.append("file", files.file);
		               frmData.append("quotation", resultBean.journalNo);
					   
					   $.ajax({
                          type : "POST",
                          url : "app/Quotation/saveuploadfile",
                          data : frmData,
                          contentType : false,
                          processData : false,
                          success : function(result) {
                              logger.logSuccess("Files Uploaded successfully!");
                          }
                      });
		           });
		
		       }
			   
			   logger.logSuccess("Entry Saved As Draft - " + resultBean.journalNo);
			   $scope.cancel();
		   
		   } else if (resultBean.message) { 
			
				logger.logError(message);
			
		   } else {

				logger.logError("Error while Saving Entry");
		   }
			
		}).error(function(err) {
			logger.logError("Error while Saving Entry");
		});
		
	}

	// ----------------------- FILE UPLOAD LOGIC ------------

	$scope.files = [];
	$scope.selectedFiles = [];

	$rootScope.uploadFile = function(element) {
		$scope.selectedFiles = [];
		for (var i = 0; i < element.files.length; i++) {
			$scope.selectedFiles.push(element.files[i]);
		}
	}

	$scope.addSelectedFile = function() {
		var obj = []

		if ($scope.checkundefined($scope.selectedFiles) || $scope.selectedFiles.length == 0) {
			logger.logError("Please select the file");
		} else {
			for (let i = 0; i < $scope.selectedFiles.length; i++) {
				obj = $filter('filter')($scope.otherCostHdr.files, {
					fileName: $scope.selectedFiles[i].name
				}, true);
				if (obj != undefined && obj.length > 0) {
					break;
				}
			}
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError(obj[0].fileName + " same file already added");
		} else {
			var frmData = new FormData();
			angular.forEach($scope.selectedFiles, function(file, index) {
				frmData.append("files", file);
			});
			$.ajax({
				type: "POST",
				url: "app/commonUtility/validateFiles",
				data: frmData,
				contentType: false,
				processData: false,
				success: function(result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function() {
							for (let i = 0; i < $scope.selectedFiles.length; i++) {
								$scope.files.push($scope.selectedFiles[i]);
								$scope.otherCostHdr.files.push({
									fileName: $scope.selectedFiles[i].name,
									filePath: '',
								});
							}
							$scope.isFilesChanged = true;
						}, 200);
					}
				}
			});

		}

	};

	$scope.deleteuploadfiles = function(fileIndex) {
		var deletedFile = $scope.otherCostHdr.files[fileIndex];
		$scope.otherCostHdr.files.splice(fileIndex, 1);
		angular.forEach($scope.files, function(file, index) {
			if (file.name == deletedFile.fileName) {
				$scope.files.splice(index, 1);
				return false;
			}
		});
	};

	$scope.downloadNewFile = function(id) {
		debugger;

		document.getElementById('tbnewExport' + id).click();

	}

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined'
			|| value == null || value == 'null'
			|| value == '') {
			invalid = true;
		}
		return invalid;
	};


	$scope.upload = false;

	// ----------------------- FILE UPLOAD LOGIC DLT------------

	$rootScope.uploadFile_dlt = function(files) {

		for (var i = 0; i < files.length; i++) {
			$scope.excelfile = files[i];

		}

	}

	$scope.files_Dlt = [];
	$scope.addFile = function(i) {
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the Image");
		} else {
			obj = $filter('filter')($scope.otherCostHdr.otherCostDlt[i].files_Dlt, {
				fileName: $scope.excelfile.name
			}, true);
		}

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + "  already Added");
		} else {

			//             $scope.files.push($scope.excelfile);

			$scope.files_Dlt.push({
				file: $scope.excelfile,
				index: i,
			});

			/*$scope.files_Dlt_1.push({
				file: $scope.excelfile,
				//index: i,
			});*/

			$scope.otherCostHdr.otherCostDlt[i].files_Dlt.push({
				fileName: $scope.excelfile.name,
				filePath: ''
			});

		}

	}

	/// download
	$scope.downloadNewFile_Dlt = function(id) {
		$timeout(function() { $("#tbnewExport" + id).simulateClick('click') }, 100);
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



	$scope.deleteuploadfiles_Dlt = function(filelist, filename, index, i) {

		var deletedFile = $scope.otherCostHdr.otherCostDlt[i].files_Dlt[index];
		// Remove the file from the list
		if ($scope.otherCostHdr.otherCostDlt[i].files_Dlt.length > index) {
			$scope.otherCostHdr.otherCostDlt[i].files_Dlt.splice(index, 1);
		}
		angular.forEach($scope.files_Dlt, function(file, index) {
			if (file.file.name == deletedFile.fileName && $scope.files_Dlt[i].index == i ) {
				$scope.files_Dlt.splice(index, 1);	
				return false;
			}
		});

	}

});


app.controller('tableCtrl', function($scope, $http, $filter, logger) {
	$scope.$watch('otherCostHdr.otherCostDlt[trIndex].accountHeadCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			//  $scope.otherCostHdr.otherCostDlt[$scope.$index].isCurrencyBlocked=false;
			if (newValue == '10080001') {
				$http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010001' || newValue == '10120001' || newValue == '10040004') {
				$http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '10070001') {
				$http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010004') {
				$http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010002') {
				$http.get('app/commonUtility/getAgentList').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else {
				$scope.otherCostHdr.otherCostDlt[$scope.$index].drSubAccountCodeList = [];
				$scope.otherCostHdr.otherCostDlt[$scope.$index].drIsSubAccountCode = false;
			}
			

		}
	});

	$scope.$watch('otherCostHdr.otherCostDlt[trIndex].currency', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			// get exchange rate for currency
			$http.get('app/commonUtility/getExchangeRate?currencyCode=' + newValue).success(function(data) {
				$scope.otherCostHdr.otherCostDlt[$scope.$index].exchangeRate = data;
			}).error(function(data) {
			});

		}
	});

	$scope.$watch('otherCostHdr.otherCostDlt[trIndex].crAccountHeadCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			//  $scope.otherCostHdr.otherCostDlt[$scope.$index].isCurrencyBlocked=false;
			if (newValue == '10080001') {
				$http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010001' || newValue == '10120001' || newValue == '10040004') {
				$http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '10070001') {
				$http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010004') {
				$http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else if (newValue == '20010002') {
				$http.get('app/commonUtility/getAgentList').success(function(datas) {
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = datas;
					$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = true;
				}).error(function(datas) {
				});
			} else {
				$scope.otherCostHdr.otherCostDlt[$scope.$index].crSubAccountCodeList = [];
				$scope.otherCostHdr.otherCostDlt[$scope.$index].crIsSubAccountCode = false;
			}

		}
	});

});


app.controller('estimatesDateCtrl', function($scope, $rootScope, sharedProperties,
	logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, ngDialog, $timeout) {
	$timeout(function() {
		$('#estimate_approve_Date').datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false
		});
	}, 500);


	$scope.confirm = function() {
		$scope.otherCostHdr.jvDate = $('#approvedDt').val();
		if ($scope.otherCostHdr.jvDate == '' || $scope.otherCostHdr.jvDate == null) {
			logger.logError("Please select date.");
			$('#approvebutton').attr('disabled', false);
		} else {
			var res = $scope.otherCostHdr.jvDate.split("/");
			$http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.otherCostHdr.jvDate).success(function(datas) {
				if (datas) {
					logger.logError("Account closed for year " + res[2]);
					$scope.otherCostHdr.jvDate = '';
					$('#approvedDt').val('')
				} else {

					let today = new Date();
					let fiveDaysAgo = new Date(today);
					fiveDaysAgo.setDate(today.getDate() - 0);

					const formatDate = (date) => {
						let day = String(date.getDate()).padStart(2, '0');
						let month = String(date.getMonth() + 1).padStart(2, '0');
						let year = date.getFullYear();
						return `${day}/${month}/${year}`;
					};

					let todayFormatted = formatDate(today);
					let fiveDaysAgoFormatted = formatDate(fiveDaysAgo);

					function stringToDate(_date, _format, _delimiter) {
						var formatLowerCase = _format.toLowerCase();
						var formatItems = formatLowerCase.split(_delimiter);
						var dateItems = _date.split(_delimiter);
						var monthIndex = formatItems.indexOf("mm");
						var dayIndex = formatItems.indexOf("dd");
						var yearIndex = formatItems.indexOf("yyyy");
						var month = parseInt(dateItems[monthIndex]);
						month -= 1;
						var formatedDate = new Date(dateItems[yearIndex], month, dateItems[dayIndex]);
						return formatedDate;
					}

					stringToDate("17/9/2014", "dd/MM/yyyy", "/");
					stringToDate("9/17/2014", "mm/dd/yyyy", "/")
					stringToDate("9-17-2014", "mm-dd-yyyy", "-")

					var date1 = stringToDate($scope.otherCostHdr.jvDate, "dd/MM/yyyy", "/");
					var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");

					var resd = $scope.otherCostHdr.jvDate;
					var res = $scope.otherCostHdr.jvDate.split("/");
					var year = (new Date).getFullYear();

					if (date1 > date2) {
						//logger.logError("System will not allow backdated entry.");
						logger.logError("System will not allow future date entry.");
						$scope.otherCostHdr.jvDate = "";
					} else if (res[2] > year) {
						logger.logError("System will not allow to post future year of entry" + '\n' + resd + ". Please select current year's date.");
						$scope.otherCostHdr.jvDate = "";
					} else {
						if ($scope.otherCostHdr.method == "saveapprove") {
							$scope.approveEstimates($scope.otherCostHdr.operation);
							$('#approvebutton').attr('disabled', false);
							ngDialog.close();
						}

					}
				}

			})
		}
	}
	$scope.closePopup = function() {
		ngDialog.close();
		$('#approvebutton').attr('disabled', false);
	}
});



app.controller('estimatesViewCtrl', function($scope, $rootScope, $http, $location, logger, $stateParams, $filter, $controller, ngDialog,$timeout) {

	var path = $location.path();
	var splitPath = path.split("/");
	var selectedmasterCode = splitPath[splitPath.length - 1];

	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.currencyList = [];
	$scope.companyList = [];
	$scope.portList = [];

	$scope.otherCostHdr = {
		vessel: '',
		voyage: '',
		port: '',
		portseq: '',
		jvDate: '',
		jvNo: '',
		otherCostDlt: []
	};


	$scope.totalCal = function(costType, all) {
		var ocTotal = 0;
		if (costType == 'other' || all == 'all') {

			angular.forEach($scope.otherCostHdr.otherCostDlt, function(value, key) {
				if (value.bcAmount == '' || value.bcAmount == 'NaN' || value.bcAmount == undefined) {
					ocTotal = ocTotal + parseFloat(0);
				} else {
					ocTotal = ocTotal + parseFloat(value.bcAmount);
				}

			});
			$scope.otherCostTotal = ocTotal;
		}

	}


	$scope.getRateControlEditData = function(selectedmasterCode) {
		var url = 'app/estimates/getEditList?estidcode=' + selectedmasterCode;
		$http.get(url).success(function(result) {

			let vesselCode = result.otherCostList[0].voyageCode;

			// Split the string using "-" and get the first part
			let extractedCode = vesselCode.split("-")[0];
			$scope.otherCostHdr.vessel = extractedCode;
			$scope.otherCostHdr.voyage = result.otherCostList[0].voyageCode;
			$scope.otherCostHdr.port = result.otherCostList[0].port;
			$scope.otherCostHdr.otherCostDlt = result.otherCostList;

			$scope.totalCal('other', 'all')
		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
	}

	$scope.getRateControlEditData(selectedmasterCode);

	$scope.cancel = function() {
		$location.path("/controlscreen/otherCostestimatesList");
	};

	/**
	* print journal voucher 
	*/
	$scope.printJournalVoucherDiv = function(journalNo) {
		var url = 'app/journalVoucher/print?journalNo=' + journalNo;

		var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
		wnd.print();
	}
	
		/// download
	$scope.downloadNewFile_Dlt = function(id) {
		$timeout(function() { $("#tbnewExport" + id).simulateClick('click') }, 100);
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

app.directive('formatNumber', function($filter) {
	return {
		require: 'ngModel',
		link: function(scope, element, attrs, ngModelCtrl) {
			function formatViewValue(value) {
				return value ? $filter('number')(parseFloat(value), 2) : ''; // Ensure it's a valid float
			}

			// Convert formatted value back to number when updating model
			ngModelCtrl.$parsers.push(function(value) {
				return value ? parseFloat(value.replace(/,/g, '')) : null; // Convert back to clean number
			});

			// Format the value when loading data
			ngModelCtrl.$formatters.push(function(value) {
				return formatViewValue(value);
			});

			// Format on blur
			element.bind('blur', function() {
				var formattedValue = formatViewValue(ngModelCtrl.$modelValue);
				element.val(formattedValue);
			});

			// Remove formatting when user focuses on input
			element.bind('focus', function() {
				element.val(ngModelCtrl.$modelValue);
			});
		}
	};
});


