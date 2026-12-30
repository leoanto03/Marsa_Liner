'use strict';
app.controller('offHireClaimReportAddCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams, $filter, $timeout) {

	$scope.offsetCount = 0;
	$scope.limitCount = 1000;

	$scope.cancel = function() {
		$state.go('app.operations.opsreports.vesselTechnicalIncidentSummaryList');
	};

	$('#validFromPicker').datetimepicker({
		format: 'DD/MM/YYYY'
	}).on('dp.change', function(e) {
		$scope.$apply(function() {
			$scope.offHireClaimReport.validFrom = moment(e.date).format('DD/MM/YYYY');
		});
	});

	$scope.isVessel = true
	$scope.isVoyage = true
	$scope.isPort = true


	$scope.approvedList = [
		{ id: '1', text: 'Approved' },
		{ id: '2', text: 'Reject' }
	];

	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.portList = [];
	$scope.offhireList = [];

	$scope.offHireClaimReport = {
		vesselCode: '',
		voyageCode: '',
		portCode: '',
		vesselIssue: '',
		stoppage: '',
		validFrom: '',
		validTo: '',
		totalLost: '',
		charterHireRate: '',
		offHireAmt: '',
		bunkerAmt: '',
		totaloffHireAmt: '',
		berthingDelay: '',
		costForRecovery: '',
		ttlCost: '',
		ownerApproved: '',
		amtDifference: '',
		remarks: '',
		files: []
	};

	//	// Get vessel dropdown
	//	$scope.getDropdownvalue = function() {
	//		$http.get('app/offHireClaimReport/getVesselList').success(function(datas) {
	//			$scope.vesselList = datas.vesselList;
	//		});
	//	};
	//	$scope.getDropdownvalue();
	//
	//	// Watch for vessel selection and fetch voyage list
	//	$scope.$watch('offHireClaimReport.vesselCode', function(newValue) {
	//		if (newValue) {
	//			$http.get('app/offHireClaimReport/getVoyageList?vesselCode=' + newValue).success(function(datas) {
	//				$scope.voyageList = datas.getVoyageList;
	//			});
	//		}
	//	});
	//
	//	// Watch for voyage selection and fetch port list
	//	$scope.$watch('offHireClaimReport.voyageCode', function(newValue, oldValue) {
	//		if (newValue != '' && newValue != undefined) {
	//			$http.get('app/offHireClaimReport/getPortList?voyageCode=' + newValue).success(function(datas) {
	//				$scope.portList = datas.getPortList;
	//			});
	//		}
	//	});

	///////////////////////////////////////////////

	$scope.fieldsDisabled = true;

	// Get vessel dropdown
	$scope.getDropdownvalue = function() {
		$http.get('app/offHireClaimReport/getVesselList')
			.success(function(datas) {
				$scope.vesselList = datas.vesselList;
			})
			.error(function(data) {
				console.error("Error fetching vessel list", data);
			});
	};
	$scope.getDropdownvalue();

	// Watch for vessel selection and fetch voyage list
	$scope.$watch('offHireClaimReport.vesselCode', function(newValue, oldValue) {
		if (newValue !== '' && newValue !== undefined) {
			$http.get('app/offHireClaimReport/getVoyageList?vesselCode=' + newValue)
				.success(function(datas) {
					console.log(datas.getVoyageList)
					$scope.voyageList = datas.getVoyageList;
				})
				.error(function(data) {
					console.error("Error fetching voyage list", data);
				});
		}
	});

	// Watch for voyage selection and fetch port list
	$scope.$watch('offHireClaimReport.voyageCode', function(newValue, oldValue) {
		if (newValue !== '' && newValue !== undefined) {
			$http.get('app/offHireClaimReport/getPortList?voyageCode=' + newValue)
				.success(function(datas) {
					$scope.portList = datas.getPortList;
				})
				.error(function(data) {
					console.error("Error fetching port list", data);
				});
		}
	});


	$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
	}).error(function(datas) {
	});




	$scope.offHireClaimReport.offclaimNo = $location.search().claimNo;
	$scope.isEdit = ($scope.offHireClaimReport.offclaimNo !== undefined);
	if ($scope.offHireClaimReport.offclaimNo == undefined) {
		$scope.isEdit = false;
	} else if ($location.search().claimNo) {
		$http.post('app/offHireClaimReport/edit', $scope.offHireClaimReport.offclaimNo).success(function(result) {

			if (result.isEdit == false) {
				logger.logError("Please Try Again");
			} else {

				$scope.originalData = angular.copy(result);
				$scope.offHireClaimReport.vesselCode = result.vesselCode;
				$scope.offHireClaimReport.voyageCode = result.voyageCode;
				$scope.offHireClaimReport.portCode = result.portCode;
				$scope.offHireClaimReport.vesselIssue = result.vesselIssue;
				$scope.offHireClaimReport.stoppage = result.stoppage;
				$scope.offHireClaimReport.validFrom = result.validFrom;
				$scope.offHireClaimReport.validTo = result.validTo;
				$scope.offHireClaimReport.totalLost = result.totalLost;
				$scope.offHireClaimReport.charterHireRate = result.charterHireRate;
				$scope.offHireClaimReport.offHireAmt = result.offHireAmt;
				$scope.offHireClaimReport.bunkerAmt = result.bunkerAmt;
				$scope.offHireClaimReport.totaloffHireAmt = result.totaloffHireAmt;
				$scope.offHireClaimReport.berthingDelay = result.berthingDelay;
				$scope.offHireClaimReport.costForRecovery = result.costForRecovery;
				$scope.offHireClaimReport.ttlCost = result.ttlCost;
				$scope.offHireClaimReport.ownerApproved = result.ownerApproved;
				$scope.offHireClaimReport.amtDifference = result.amtDifference;
				$scope.offHireClaimReport.remarks = result.remarks;

				$scope.offHireClaimReport.createdBy = result.createdBy;
				$scope.offHireClaimReport.createdDate = result.createdDate;
				$scope.offHireClaimReport.modifiedBy = result.modifiedBy;
				$scope.offHireClaimReport.modifiedOn = result.modifiedOn;

				$scope.offHireClaimReport.files = [];
				angular.forEach(result.files || [], function(file) {
					$scope.offHireClaimReport.files.push({
						filename: file.filename || '',
						filepath: file.filepath || '',
						offclaimNo: $scope.offHireClaimReport.offclaimNo
					});
				});

				$scope.isEdit = true;


			}
		}).error(function(data) {
			console.log("data" + data);
		});
	}


	$scope.$watchGroup(['offHireClaimReport.validFrom', 'offHireClaimReport.validTo'], function(newValues) {
		const validFromStr = newValues[0];
		const validToStr = newValues[1];

		if (validFromStr && validToStr) {
			const validFrom = moment(validFromStr, "DD/MM/YYYY HH:mm", true);
			const validTo = moment(validToStr, "DD/MM/YYYY HH:mm", true);

			if (validFrom.isValid() && validTo.isValid()) {
				if (validFrom.isAfter(validTo)) {
					logger.logError("Valid From must not be after Valid To");
					$scope.offHireClaimReport.validFrom = '';
					return;
				} else {
					$scope.loadTime();
				}
			}
		}
	});

	function parseDurationToDays(durationStr) {
		var weeks = 0, days = 0, hours = 0, minutes = 0;

		if (!durationStr) return 0;

		// Match using regex
		var weekMatch = durationStr.match(/(\d+)\s*week/);
		var dayMatch = durationStr.match(/(\d+)\s*day/);
		var hourMatch = durationStr.match(/(\d+)\s*hour/);
		var minuteMatch = durationStr.match(/(\d+)\s*mi/);

		if (weekMatch) weeks = parseInt(weekMatch[1]);
		if (dayMatch) days = parseInt(dayMatch[1]);
		if (hourMatch) hours = parseInt(hourMatch[1]);
		if (minuteMatch) minutes = parseInt(minuteMatch[1]);

		// Convert everything to days
		var totalDays = (weeks * 7) + days + (hours / 24) + (minutes / 1440);
		return totalDays;
	}

	/*$scope.$watchGroup(['offHireClaimReport.validFrom', 'offHireClaimReport.validTo', 'offHireClaimReport.charterHireRate'], function(newValues) {
		var validFrom = parseFloat(newValues[0]) || 0;
		var validTo = parseFloat(newValues[1]) || 0;
		var charterHireRate = parseFloat(newValues[2]) || 0;
		$scope.offHireClaimReport.totalLost = (validTo - validFrom).toFixed(2);
		$scope.offHireClaimReport.offHireAmt = ($scope.offHireClaimReport.stoppage * charterHireRate).toFixed(2);
	});*/

	$scope.$watchGroup(['offHireClaimReport.totaloffHireAmt', 'offHireClaimReport.costForRecovery'], function(newValues) {
		var totaloffHireAmt = parseFloat(newValues[0]) || 0;
		var costForRecovery = parseFloat(newValues[1]) || 0;
		$scope.offHireClaimReport.ttlCost = (totaloffHireAmt + costForRecovery).toFixed(2);
	});

	$scope.$watchGroup(['offHireClaimReport.ttlCost', 'offHireClaimReport.totaloffHireAmt'], function(newValues) {
		var ttlCost = parseFloat(newValues[0]) || 0;
		var totaloffHireAmt = parseFloat(newValues[1]) || 0;
		$scope.offHireClaimReport.amtDifference = (ttlCost - totaloffHireAmt).toFixed(2);
	});

	$scope.$watchGroup(['offHireClaimReport.bunkerAmt', 'offHireClaimReport.offHireAmt'], function(newValues) {
		var bunkerAmt = parseFloat(newValues[0]) || 0;
		var offHireAmt = parseFloat(newValues[1]) || 0;

		$scope.offHireClaimReport.totaloffHireAmt = (bunkerAmt + offHireAmt).toFixed(2);
	});

	$scope.onlyNumber = function(event) {
		var keyCode = event.which ? event.which : event.keyCode;
		if (!(keyCode >= 48 && keyCode <= 57) && keyCode !== 46) {
			event.preventDefault();
		}
	};

	//	if (!$scope.isEdit) {
	//    $scope.$watchGroup(['offHireClaimReport.voyageCode', 'offHireClaimReport.portCode'], function (newValues) {
	//        const [voyageCode, portCode] = newValues;
	//
	//        if (voyageCode && portCode) {
	//            $http.get(`app/offHireClaimReport/getVoyagePortDetails?voyageCode=${voyageCode}&portCode=${portCode}`)
	//                .success(function (response) {
	//                    if (response.success && response.voyagePortDetails) {
	//                        const data = response.voyagePortDetails;
	//
	//                        $scope.offHireClaimReport.validFrom = data.validFrom || '';
	//                        $scope.offHireClaimReport.validTo = data.validTo || '';
	//                        $scope.offHireClaimReport.totalLost = data.totalLost || '';
	//                        $scope.offHireClaimReport.charterHireRate = data.charterHireRate || '';
	//                        $scope.offHireClaimReport.offHireAmt = data.offHireAmt || '';
	//                        $scope.offHireClaimReport.bunkerAmt = data.bunkerAmt || '';
	//                        $scope.offHireClaimReport.totaloffHireAmt = data.totaloffHireAmt || '';
	//
	//                        $scope.fieldsDisabled = true; 
	//                    } else {
	//  
	//                        $scope.offHireClaimReport.validFrom = '';
	//                        $scope.offHireClaimReport.validTo = '';
	//                        $scope.offHireClaimReport.totalLost = '';
	//                        $scope.offHireClaimReport.charterHireRate = '';
	//                        $scope.offHireClaimReport.offHireAmt = '';
	//                        $scope.offHireClaimReport.bunkerAmt = '';
	//                        $scope.offHireClaimReport.totaloffHireAmt = '';
	//
	//                        $scope.fieldsDisabled = false;
	//                    }
	//                })
	//                .error(function () {
	//                    $scope.offHireClaimReport.validFrom = '';
	//                    $scope.offHireClaimReport.validTo = '';
	//                    $scope.offHireClaimReport.totalLost = '';
	//                    $scope.offHireClaimReport.charterHireRate = '';
	//                    $scope.offHireClaimReport.offHireAmt = '';
	//                    $scope.offHireClaimReport.bunkerAmt = '';
	//                    $scope.offHireClaimReport.totaloffHireAmt = '';
	//
	//                    $scope.fieldsDisabled = false;
	//                    logger.logError("Error fetching voyage port details");
	//                });
	//        }
	//    });
	//}

	$scope.loadTime = function() {
		const from = moment($scope.offHireClaimReport.validFrom, "DD/MM/YYYY HH:mm , true");
		const to = moment($scope.offHireClaimReport.validTo, "DD/MM/YYYY HH:mm , true");

		if (from.isValid() && to.isValid() && to.isAfter(from)) {
			const duration = moment.duration(to.diff(from));

			const totalDays = Math.floor(duration.asDays());
			const weeks = Math.floor(totalDays / 7);
			const days = totalDays % 7;
			const hours = duration.hours();
			const minutes = duration.minutes();

			let result = '';
			result += `${weeks} week${weeks > 1 ? 's' : ''} `;
			result += `${days} day${days > 1 ? 's' : ''} `;
			result += `${hours} hour${hours > 1 ? 's' : ''} `;
			result += `${minutes} minute${minutes > 1 ? 's' : ''}`;

			$scope.offHireClaimReport.totalLost = result.trim();

			if ($scope.offHireClaimReport.charterHireRate) {
				const dailyRate = parseFloat($scope.offHireClaimReport.charterHireRate);
				const hoursLost = duration.asHours();
				const offHireAmt = (dailyRate / 24) * hoursLost;
				$scope.offHireClaimReport.offHireAmt = offHireAmt.toFixed(2);
				//$scope.offHireClaimReport.totaloffHireAmt =  (parseFloat($scope.offHireClaimReport.bunkerAmt) + parseFloat($scope.offHireClaimReport.offHireAmt)).toFixed(2);
				$scope.offHireClaimReport.totaloffHireAmt = (parseFloat($scope.offHireClaimReport.bunkerAmt || 0) + parseFloat($scope.offHireClaimReport.offHireAmt || 0)).toFixed(2);
			}
		} else {
			$scope.offHireClaimReport.totalLost = 0;
			$scope.offHireClaimReport.offHireAmt = 0;
		}
	};

	$scope.offHirefieldsDisabled = false;
	if (!$scope.isEdit) {
		$scope.$watchGroup(['offHireClaimReport.voyageCode', 'offHireClaimReport.portCode'], function(newValues) {
			const [voyageCode, portCode] = newValues;

			if (voyageCode && portCode) {
				$http.get(`app/offHireClaimReport/getoffhireList?voyageCode=${voyageCode}&portCode=${portCode}`)
					.success(function(response) {
						if (response.getoffhireList.length > 0) {
							$scope.offhireList = response.getoffhireList;
							$scope.offHirefieldsDisabled = true;
							$scope.fieldsDisabled = true;
						} else {
							$scope.offHirefieldsDisabled = false;
							$scope.fieldsDisabled = false;
						}
					})
					.error(function() {
						logger.logError("Error fetching voyage port details");
					});
			} else {
				$scope.offHirefieldsDisabled = false;
			}
		});
	}

	if (!$scope.isEdit) {
		$scope.$watchGroup(['offHireClaimReport.voyageCode', 'offHireClaimReport.portCode','offHireClaimReport.offHireNo'], function(newValues) {
			const [voyageCode, portCode, offHireNo] = newValues;

			if (voyageCode && portCode && offHireNo) {
				$http.get(`app/offHireClaimReport/getVoyagePortDetails?voyageCode=${voyageCode}&portCode=${portCode}&offHireNo=${offHireNo}`)
					.success(function(response) {
						if (response.success && response.voyagePortDetails) {
							const data = response.voyagePortDetails;

							$scope.offHireClaimReport.validFrom = data.validFrom || '';
							$scope.offHireClaimReport.validTo = data.validTo || '';
							$scope.offHireClaimReport.totalLost = data.totalLost || '';
							$scope.offHireClaimReport.charterHireRate = data.charterHireRate || '';
							$scope.offHireClaimReport.offHireAmt = data.offHireAmt || '';
							$scope.offHireClaimReport.bunkerAmt = data.bunkerAmt || '';
							$scope.offHireClaimReport.totaloffHireAmt = data.totaloffHireAmt || '';

							$scope.fieldsDisabled = true;
						} else {

							$scope.offHireClaimReport.validFrom = '';
							$scope.offHireClaimReport.validTo = '';
							$scope.offHireClaimReport.totalLost = '';
							$scope.offHireClaimReport.charterHireRate = '';
							$scope.offHireClaimReport.offHireAmt = '';
							$scope.offHireClaimReport.bunkerAmt = '';
							$scope.offHireClaimReport.totaloffHireAmt = '';

							$scope.fieldsDisabled = false;

							$scope.$watch('offHireClaimReport.charterHireRate', function(newValue) {
								if (newValue) {
									const dailyRate = parseFloat(newValue);
									const from = moment($scope.offHireClaimReport.validFrom, "DD/MM/YYYY HH:mm", true);
									const to = moment($scope.offHireClaimReport.validTo, "DD/MM/YYYY HH:mm", true);

									if (from.isValid() && to.isValid() && to.isAfter(from)) {
										const duration = moment.duration(to.diff(from));
										const hoursLost = duration.asHours();
										const offHireAmt = (dailyRate / 24) * hoursLost;

										$scope.offHireClaimReport.offHireAmt = offHireAmt.toFixed(2);
										$scope.offHireClaimReport.totaloffHireAmt = (parseFloat($scope.offHireClaimReport.bunkerAmt || 0) +
											parseFloat($scope.offHireClaimReport.offHireAmt || 0)).toFixed(2);
									}
								}
							});
						}
					})
					.error(function() {

						$scope.offHireClaimReport.validFrom = '';
						$scope.offHireClaimReport.validTo = '';
						$scope.offHireClaimReport.totalLost = '';
						$scope.offHireClaimReport.charterHireRate = '';
						$scope.offHireClaimReport.offHireAmt = '';
						$scope.offHireClaimReport.bunkerAmt = '';
						$scope.offHireClaimReport.totaloffHireAmt = '';

						$scope.fieldsDisabled = false;

						$scope.$watch('offHireClaimReport.charterHireRate', function(newValue) {
							if (newValue) {
								const dailyRate = parseFloat(newValue);
								const from = moment($scope.offHireClaimReport.validFrom, "DD/MM/YYYY HH:mm", true);
								const to = moment($scope.offHireClaimReport.validTo, "DD/MM/YYYY HH:mm", true);

								if (from.isValid() && to.isValid() && to.isAfter(from)) {
									const duration = moment.duration(to.diff(from));
									const hoursLost = duration.asHours();
									const offHireAmt = (dailyRate / 24) * hoursLost;

									$scope.offHireClaimReport.offHireAmt = offHireAmt.toFixed(2);
									$scope.offHireClaimReport.totaloffHireAmt = (parseFloat($scope.offHireClaimReport.bunkerAmt || 0) +
										parseFloat($scope.offHireClaimReport.offHireAmt || 0)).toFixed(2);
								}
							}
						});

						logger.logError("Error fetching voyage port details");
					});
			}
		});
	}

	//     Save function
	$scope.save = function(offHireClaimReportAddForm, offHireClaimReport, offHireClaimReportValidateData) {
		if (new validationService().checkFormValidity(offHireClaimReportAddForm)) {

			if (!$scope.offHireClaimReport.ownerApproved) {
				toaster.pop('error', "Validation Error", "Please select Owners Approved (Approve or Reject)");
				return;
			}
			// Prepare form data
			var formData = new FormData();
			formData.append("offHireClaimReportBean", new Blob([angular.toJson(offHireClaimReport)], { type: "application/json" }));

			// Attach file(s) based on tab
			angular.forEach($scope.files, function(file) {
				formData.append("file", file);
			});

			$http.post('app/offHireClaimReport/save', formData, {
				transformRequest: angular.identity,
				headers: { 'Content-Type': undefined }
			}).success(function(data) {
				if (data.success && !data.message) {
					logger.logSuccess("Saved Successfully..!");
					$state.go('app.operations.opsreports.vesselTechnicalIncidentSummaryList');
				} else {
					logger.logError(data.message || "Not Saved!!");
				}
			});
		} else {
			toaster.pop('error', "Please fill required fields", "Validation failed");
		}
	};

	$scope.update = function(offHireClaimReport, ClaimValidateData) {

		// Prepare form data
		var formData = new FormData();
		formData.append("offHireClaimReportBean", new Blob([angular.toJson(offHireClaimReport)], { type: "application/json" }));

		// Attach file(s) based on tab
		angular.forEach($scope.files, function(file) {
			formData.append("file", file);
		});

		$http.post('app/offHireClaimReport/update', formData, {
			transformRequest: angular.identity,
			headers: { 'Content-Type': undefined }
		}).success(function(result) {
			if (result.success) {
				logger.logSuccess("Updated successfully!");
				$state.go('app.operations.opsreports.vesselTechnicalIncidentSummaryList');
			} else {
				logger.logError("Update failed!");
			}
		}).error(function() {
			logger.logError("Error during update!");
		});

	}


	$rootScope.uploadFile = function(element) {
		$scope.excelfile = element.files[0];
		$timeout(function() {
			$scope.offHireClaimReport.addblock = false;
		}, 100);
	}

	$scope.files = [];
	$scope.adduploadfiles = function() {
		$scope.offHireClaimReport.addblock = true;
		var obj = []

		if ($scope.checkundefined($scope.excelfile)) {
			logger.logError("Please select the file");
		} else {
			obj = $filter('filter')($scope.offHireClaimReport.files, {
				filename: $scope.excelfile.name
			}, true);
		}

		var file = $scope.excelfile.name.split('.').pop();
		var ext = 'msg,pdf,txt,xls,xlsx,zip,xps,docx,doc,jpeg,png,jpg,MSG,PDF,TXT,XLS,XLSX,ZIP,XPS,DOCX,DOC,JPEG,PNG,JPG';
		if (!ext.includes(file)) {
			logger.logError("Please upload correct file extension name is irrelevant.File name -" + '\n' + '\'' + $scope.excelfile.name + '\'');
			$scope.offHireClaimReport.files = [];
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
							$scope.offHireClaimReport.files.push({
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

		angular.forEach($scope.offHireClaimReport.files, function(row, index) {
			if (filename != row.filename) {
				$scope.tempfilename.push(row);
			}

		});

		$timeout(function() {
			$scope.offHireClaimReport.addblock = false;
		}, 100);
		$scope.files = $scope.tempfiles;
		$scope.offHireClaimReport.files = $scope.tempfilename;

	}

	$scope.downloadNewFile = function(id) {
		document.getElementById("tbnewExport" + id).click();
	};

	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
			invalid = true;
		}
		return invalid;

	}



});


'use strict';
app.controller('offHireClaimReportListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, validationService, toaster, $controller, $stateParams, $filter, $timeout) {

	$scope.emptyobject = {};
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;

	$scope.vesselList = [];
	$scope.voyageList = [];
	$scope.portList = [];

	$scope.offHireClaimReport = {
		vesselCode: '',
		voyageCode: '',
		portCode: '',
		vesselIssue: '',
		stoppage: '',
		validFrom: '',
		validTo: '',
		totalLost: '',
		charterHireRate: '',
		offHireAmt: '',
		bunkerAmt: '',
		totaloffHireAmt: '',
		berthingDelay: '',
		costForRecovery: '',
		ttlCost: '',
		ownerApproved: '',
		amtDifference: '',
		remarks: '',
		files: []
	};

	$scope.reset = function() {
		$scope.offHireClaimReport = {
			vesselCode: '',
			voyageCode: '',
			portCode: '',
			vesselIssue: '',
			stoppage: '',
			validFrom: '',
			validTo: '',
			totalLost: '',
			charterHireRate: '',
			offHireAmt: '',
			bunkerAmt: '',
			totaloffHireAmt: '',
			berthingDelay: '',
			costForRecovery: '',
			ttlCost: '',
			ownerApproved: '',
			amtDifference: '',
			remarks: '',
			files: []
		}
	}

	// Get vessel dropdown
	$scope.getDropdownvalue = function() {
		$http.get('app/offHireClaimReport/getVesselList').success(function(datas) {
			$scope.vesselList = datas.vesselList;
		});
	};
	$scope.getDropdownvalue();

	// Watch for vessel selection and fetch voyage list
	$scope.$watch('offHireClaimReport.vesselCode', function(newValue, oldValue) {
		if (newValue) {
			$http.get('app/offHireClaimReport/getVoyageList?vesselCode=' + newValue).success(function(datas) {
				$scope.voyageList = datas.getVoyageList;
			});
		}
	});

	/*// Watch for voyage selection and fetch port list
	$scope.$watch('offHireClaimReport.voyageCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			$http.get('app/offHireClaimReport/getPortList?voyageCode=' + newValue).success(function(datas) {
				$scope.portList = datas.getPortList;
			});
		}
	});*/

	$scope.offHireClaimReportList = function() {
		var url = 'app/offHireClaimReport/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lOffHireClaimReportBean);
				$scope.displayedCollection = [].concat($scope.rowCollection);
				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	$scope.offHireClaimReportList();

	/*$http.get('app/commonUtility/getSector').success(function(datas) {
		$scope.sectorList = datas.commonUtilityBean;
	}).error(function(datas) {
	});*/

	$scope.add = function() {
		$state.go('app.operations.opsreports.vesselTechnicalIncidentSummaryAdd');
	};
	$scope.editRow = function(claimNo, $index) {
		$location.url('/operations/opsreports/vesselTechnicalIncidentSummaryEdit?claimNo=' + claimNo);
	};

	$scope.onView = function(claimNo, $index) {
		$scope.offHireClaimReport = claimNo
		$location.url('/operations/opsreports/vesselTechnicalIncidentSummaryview?claimNo=' + claimNo);
	}

	$scope.deleteRow = function(claimNo, index) {
		ngDialog.openConfirm().then(function() {

			var url = 'app/offHireClaimReport/delete?claimNo=' + claimNo;
			$http.get(url).success(function(result) {
				if (result == true) {
					logger.logSuccess("Deleted successfully");
					$state.reload();
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist! ");
				}
			}).error(function(result) {
				logger.logError("Error Please Try Again");
			});
		}, function(reason) {
			console.log('Modal promise rejected. Reason: ', reason);
		});
	};

	/*$scope.getDropdownvalueport = function() {
		$http.get("app/commonUtility/getPort").success(function(data) {
			$scope.cleardata('portListDropdown');
			$scope.portList = data.commonUtilityBean;
			generateSelectivity('portListDropdown');
		}).error(function(err) {
			console.log("Error while getting port list");
		});
	}
	$scope.getDropdownvalueport();

	$scope.cleardata = function(id) {
		$timeout(function() {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	};

	function generateSelectivity(id) {

		$timeout(function() {

			$("#" + id).multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onDropdownHide: function(event) {

				}
			});

			$("#" + id).multiselect('refresh');
			$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

		}, 0);
	};*/




	$scope.export = function(offHireClaimReport) {
		$scope.offHireClaimReport.isCheckOpt = true;
		$scope.offHireClaimReport.filePath = "filePath/VESSEL_TECHNICAL_INCIDENT_SUMMARY_REPORT.xls";
		$scope.offHireClaimReport.fileName = "VESSEL_TECHNICAL_INCIDENT_SUMMARY_REPORT.xls";

		var url = 'app/offHireClaimReport/offHireClaimExportExcel';
		$http.post(url, offHireClaimReport).success(function(data) {
			if (data.success == true) {
				$scope.offHireClaimReport.isCheckOpt = false;
				logger.logSuccess("Report Exported successfully!");
				$("#tbOffHireClaimReportExcelExport").bind('click', function() {
				});
				$('#tbOffHireClaimReportExcelExport').simulateClick('click');
			} else {
				$scope.offHireClaimReport.isCheckOpt = false;
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
			$scope.offHireClaimReport.isCheckOpt = false;
		});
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

