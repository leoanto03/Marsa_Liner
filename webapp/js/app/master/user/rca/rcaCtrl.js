app.controller('rcaListCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	$scope.dataLoopCount = 0;
	$scope.offsetCount = 0;
	$scope.limitCount = 1000;
	$scope.updatedData = [];
	$scope.rowCollection = [];
	$scope.displayedCollection = [];
	$scope.itemsByPage = 150;
	$scope.hideUploadIcon = true;

	$scope.emptyObject = {};

	$scope.add = function() {
		$state.go('app.master.user.rcaAdd');
	};

	// Redirecting Page For Edit Functionality
	/* $scope.editRow = function(DistanceData) {
		 sharedProperties.setObject(DistanceData);
		 $scope.add();
	 };*/


	$scope.editRow = function(dNo) {
		//$location.url('app.master.user.rcaEdit?tktNo=' + dNo);
		$state.go('app.master.user.rcaEdit', {
			tktNo: dNo
		});
	}


	$scope.getList = function() {
		var url = 'app/RCASupport/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
		$http.get(url).success(function(data) {
			if (data.success == true && !utilsService.isUndefinedOrNull(data.lRCASupportBean)) {
				$scope.rowCollection = $scope.rowCollection.concat(data.lRCASupportBean);
				sharedProperties.setObject($scope.emptyObject);
			}
		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		$scope.offsetCount = $scope.offsetCount + $scope.limitCount;
	};

	$scope.getList();

	// remove to the real data holder
	$scope.deleteRow = function(dNo, index) {
		ngDialog.openConfirm().then(function() {
			var myURL = 'app/distance/delete';
			$http({
				method: 'post',
				url: myURL,
				data: dNo,
			}).success(function(data) {
				if (data == true) {
					var tableData = $scope.rowCollection;
					$scope.rowCollection.splice(index, 1);
					logger.logSuccess("deleted successfully");
					$state.reload();
				} else {
					logger.logError("You Can't Delete this Record, Related Data Exist!");
				}
			}).error(function(data) {
				logger.logSuccess("Error in Delete!");
			});
		});

	};

	$scope.view = function(distanceNo) {
		$location.url('/general/distance/view?dNo=' + distanceNo);
	}

});

app.controller('rcaAddCtrl', function($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $timeout, $filter, $stateParams) {

	/*$scope.userId = document.getElementById('userId').value;
	$scope.userName = document.getElementById('userName').value;
	//alert(userId);
	console.log("userId", $scope.userId);*/

	$scope.toggleBlock = function(blockId) {
		$('#' + blockId).slideToggle(10);
	}
	$("div[id$='Block']").slideToggle(10);

	$scope.edit = false;
	$scope.dropdownserviceHide = false;
	$scope.inputHide = false;
	$scope.employeeMasterList = [];
	$scope.supportTeamUserList = [];
	$scope.isFilesChanged = false;

	$scope.rcaSupportTab1 = {
		issueId: '',
		raisedBy: '',
		requestDate: '',
		subject: '',
		status: '',
		module: '',
		description: '',
		assignedToSupportTeam: '',
		remarks: '',
		tb1_files: [],
		tab: 'tab1'
	}

	$scope.rcaSupportTab2 = {
		issueId: '',
		impactFlag: '',
		description: '',
		tb2_files: [],
		tab: 'tab2'
	}

	$scope.rcaSupportTab3 = {
		issueId: '',
		rootCause: '',
		issueTypeD: '',
		issueTypeM: '',
		techImpactD: '',
		techImpactM: '',
		timeLineInDate: '',
		timeLineDetDate: '',
		remarks_rca: '',
		tab: 'tab3'
	}

	$scope.rcaSupportTab4 = {
		issueId: '',
		fixImplemented: '',
		changesLevel: '',
		tableChanges: '',
		functionChanges: '',
		viewChanges: '',
		codeChanges: '',
		targetComDate: '',
		tb4_files: [],
		tab: 'tab4'
	}

	/*$scope.rcaSupportTab5 = {
		issueId: '',
		testPerformedD: '',
		testPerformedM: '',
		regressionTesting: '',
		regressionTestDlt: '',
		statusAftFix: '',
		dateofTest: '',
		testedBy: '',
		remarks_tested: '',
		tb5_files: [],
		rcaTab5Details:[],
		tab: 'tab5'
	}*/

	$scope.rcaSupportTab5 = {
		issueId: '',
		finalstatusAftFix: '',
		finaldateofTest: '',
		finaltestedBy: '',
		finalremarks: '',
		tb5_files: [],
		rcaTab5Details: [
			{	
				testcase:'Test Case - 1',
				testPerformedD: '',
				testPerformedM: '',
				resultofTesting: '',
				statusAftFix: '',
				dateofTest: '',
				testedBy: ''
			}
		],
		tab: 'tab5'
	};

	$scope.rcaSupportTab6 = {
		issueId: '',
		typeofImpactD: '',
		typeofImpactM: '',
		affectedModule: '',
		riskLevel: '',
		downTimeNeed: '',
		migOrrollPlan: '',
		userImpact: '',
		tab: 'tab6'
	}

	$scope.serviceList = [];
	console.log($stateParams.tktNo);

	$scope.isEditTab1 = false;
	$scope.isEditTab2 = false;
	$scope.isEditTab3 = false;
	$scope.isEditTab4 = false;
	$scope.isEditTab5 = false;
	$scope.isEditTab6 = false;
	var dNo = null;
	if ($stateParams.tktNo) {
		dNo = $stateParams.tktNo;
		$scope.isEditTab1 = true;
		if (!$scope.serviceList.includes(dNo)) {
			$scope.inputHide = true;
		}

		// Check the format
		if (dNo && dNo.startsWith('RCA')) {
			$scope.inputHideEdit = true;
		} else {
			$scope.inputHideEdit = false;
		}


		$http.post('app/RCASupport/edit', dNo).success(function(result) {
			if (result.success == false) {
				logger.logError("Error! Please Try Again");
			} else {
				console.log("************");
				console.log(result);

				// Flags

				$scope.isEditTab2 = result.tab2List && result.tab2List.length > 0;
				$scope.isEditTab3 = result.tab3List && result.tab3List.length > 0;
				$scope.isEditTab4 = result.tab4List && result.tab4List.length > 0;
				$scope.isEditTab5 = result.tab5List && result.tab5List.length > 0;
				$scope.isEditTab6 = result.tab6List && result.tab6List.length > 0;

				// Data Binding
				if (result.tab1List && result.tab1List.length > 0) {
					$scope.rcaSupportTab1 = result.tab1List[0];
				}
				if (result.tab2List && result.tab2List.length > 0) {
					$scope.rcaSupportTab2 = result.tab2List[0];
				}
				if (result.tab3List && result.tab3List.length > 0) {
					$scope.rcaSupportTab3 = result.tab3List[0];
				}
				if (result.tab4List && result.tab4List.length > 0) {
					$scope.rcaSupportTab4 = result.tab4List[0];
				}
				if (result.tab5List && result.tab5List.length > 0) {
					$scope.rcaSupportTab5 = result.tab5List[0];
				}
				if (result.tab6List && result.tab6List.length > 0) {
					$scope.rcaSupportTab6 = result.tab6List[0];
				}

				// Tab1 CKEditor & Files
				if ($scope.isEditTab1) {
					$timeout(function() {
						CKEDITOR.instances["editor1"].setData($scope.rcaSupportTab1.description || '');
					}, 2000);

					$scope.rcaSupportTab1.tb1_files = [];
					angular.forEach(result.tb1_files || [], function(file) {
						$scope.rcaSupportTab1.tb1_files.push({
							fileName: file.fileName || '',
							filePath: file.filePath || ''
						});
					});
				}

				// Tab2 CKEditor & Files
				if ($scope.isEditTab2) {
					$timeout(function() {
						CKEDITOR.instances["editor2"].setData($scope.rcaSupportTab2.description || '');
					}, 2000);

					$scope.rcaSupportTab2.tb2_files = [];
					angular.forEach(result.tb2_files || [], function(file) {
						$scope.rcaSupportTab2.tb2_files.push({
							fileName: file.fileName || '',
							filePath: file.filePath || ''
						});
					});
				}

				//Tab3
				if ($scope.isEditTab3) {
					$timeout(function() {
						CKEDITOR.instances["editor3"].setData($scope.rcaSupportTab3.rootCause || '');
					}, 2000);
				}

				// Tab4 CKEditor & Multi-select & Files
				if ($scope.isEditTab4) {
					$timeout(function() {
						CKEDITOR.instances["editor4"].setData($scope.rcaSupportTab4.fixImplemented || '');
					}, 2000);

					$scope.rcaSupportTab4.changesLevel = ($scope.rcaSupportTab4.changesLevel || '').split(",").map(item => item.trim());
					$scope.cleardata('changesLevelDropdown');
					generateSelectivity('changesLevelDropdown');

					$scope.rcaSupportTab4.tb4_files = [];
					angular.forEach(result.tb4_files || [], function(file) {
						$scope.rcaSupportTab4.tb4_files.push({
							fileName: file.fileName || '',
							filePath: file.filePath || ''
						});
					});
				}

				// Tab5 Files
				if ($scope.isEditTab5) {
					$scope.rcaSupportTab5.tb5_files = [];
					angular.forEach(result.tb5_files || [], function(file) {
						$scope.rcaSupportTab5.tb5_files.push({
							fileName: file.fileName || '',
							filePath: file.filePath || ''
						});
					});
				}

				// Allowed Tabs
				$scope.tabs = ['tab1', 'tab2', 'tab3', 'tab4', 'tab5', 'tab6'];
				$scope.allowedTabs = [];

				// Set allowedTabs based on non-empty tabs
				const filledTabs = [];
				if ($scope.isEditTab1) filledTabs.push('tab1');
				if ($scope.isEditTab1) filledTabs.push('tab2');
				if ($scope.isEditTab2) filledTabs.push('tab3');
				if ($scope.isEditTab3) filledTabs.push('tab4');
				if ($scope.isEditTab4) filledTabs.push('tab5');
				if ($scope.isEditTab5) filledTabs.push('tab6');

				$scope.allowedTabs = angular.copy(filledTabs);

				// Navigate to last filled tab or tab1
				$scope.currentTab = filledTabs.length > 0 ? filledTabs[filledTabs.length - 1] : 'tab1';
				$scope.switchTab($scope.currentTab);
			}
		}).error(function(data) {
			console.log("data" + data);
		});

	}


	$scope.issueTypelist = [];

	$scope.issueTypelist.push(
		'System Bug',
		'Configuration Error',
		'Human Error',
		'Process Gap',
		'Integration Issue',
		'Data Issue',
		'Monitoring Failure',
		'Third-Party Dependency',
		'Infrastructure Failure',
		'Security Flaw',
		'Performance Degradation',
		'Code Regression',
		'Documentation Gap',
		'Change Management Error',
		'Other'
	);

	$scope.techImpactlist = [];

	$scope.techImpactlist.push(
		'Service Downtime',
		'Performance Degradation',
		'Data Loss',
		'Data Corruption',
		'Security Vulnerability',
		'Incorrect Functionality',
		'Deployment Failure',
		'Monitoring/Alerting Failure',
		'User Experience Impact',
		'Scalability Issue',
		'No Observable Impact',
		'Other'
	);

	$scope.changesLevelList = [
		{ id: 'TABLE', text: 'TABLE' },
		{ id: 'FUNCTION', text: 'FUNCTION' },
		{ id: 'VIEW', text: 'VIEW' },
		{ id: 'CODE', text: 'CODE CHANGES' }
	];

	generateSelectivity('changesLevelDropdown');

	$scope.testsPerformedList = [
		'Unit Testing',
		'Integration Testing',
		'System Testing',
		'User Acceptance Testing (UAT)',
		'Smoke Testing',
		'Regression Testing',
		'Sanity Testing',
		'Load Testing',
		'Performance Testing',
		'Security Testing',
		'Manual Verification',
		'Automated Testing',
		'Other'
	];

	$scope.regressionTestingList = ['Yes', 'No'];

	$scope.regressionChecklistItems = [
		'Modules Retested',                  // ✅ Covers functional scope
		'Test Types Used',                   // ✅ Clarity on testing approach
		'Automation Run',                    // ✅ Ensures automation coverage
		'Manual Scenarios Executed',         // ✅ Manual test accountability
		'Data Validations Performed',        // ✅ Very important
		'UI/UX Validations',                 // ✅ Often overlooked, good to include
		'Edge Cases Covered'                 // ✅ Helps catch rare but critical bugs
	];

	$scope.statusAfterFixList = [
		'Passed',
		'Failed',
		'Passed with Warnings',
		'Pending Retest',
		'Not Applicable'
	];

	$scope.typeOfImpactList = [
		'Code Change',
		'Configuration Change',
		'Database Schema Update',
		'Data Migration',
		'Infrastructure Update',
		'Third-Party Service Change',
		'Security Patch',
		'Performance Tuning',
		'UI/UX Update',
		'Logging/Monitoring Update',
		'Documentation Update',
		'Other'
	];

	$scope.downtimeNeededList = [ //Indicates whether applying the fix or change required system downtime, and how it was handled.
		'No Downtime Required',
		'Yes – Scheduled Downtime',
		'Yes – Unscheduled Downtime',
		'Maintenance Window Used',
		'To Be Determined',
		'Not Applicable'
	];

	$scope.rollbackPlanList = [ //Captures what fallback strategy is in place if the fix fails.
		'Rollback Script Available',
		'Feature Toggle Used',
		'Manual Rollback Possible',
		'No Rollback Plan',
		'Hotfix Prepared',
		'Re-deploy Previous Version',
		'Not Applicable'
	];

	$scope.userImpactList = [
		'No User Impact',
		'Minor UI Disruption',
		'Temporary Unavailability',
		'Data Loss Risk',
		'Incorrect Functionality',
		'Slower Response Time',
		'Login/Access Issues',
		'Feature Unavailable',
		'High Impact – Business Critical',
		'Not Applicable'
	];

	$scope.statusListAgent = [
		'Open',
		'Preliminary Analysis',
		'Work InProgress',
		'Deployed',
		'Waiting for User Confirmation',
		'Closed',
		'OnHold',
		'Rejected as Not Feasible',
		'Waiting for Approval',
		'Waiting for Clarification'
	];

	$scope.reset = function(tab) {
		const defaultData = {
			tab1: {
				issueId: '',
				raisedBy: '',
				requestDate: '',
				subject: '',
				status: '',
				module: '',
				description: '',
				assignedToSupportTeam: '',
				remarks: '',
				tb1_files: [],
				tab: 'tab1'
			},
			tab2: {
				issueId: '',
				impactFlag: '',
				description: '',
				tb2_files: [],
				tab: 'tab2'
			},
			tab3: {
				issueId: '',
				rootCause: '',
				issueTypeD: '',
				issueTypeM: '',
				techImpactD: '',
				techImpactM: '',
				timeLineInDate: '',
				timeLineDetDate: '',
				remarks_rca: '',
				tab: 'tab3'
			},
			tab4: {
				issueId: '',
				fixImplemented: '',
				changesLevel: '',
				tableChanges: '',
				functionChanges: '',
				viewChanges: '',
				codeChanges: '',
				targetComDate: '',
				tb4_files: [],
				tab: 'tab4'
			},
			tab5: {
				issueId: '',
				finalstatusAftFix: '',
				finaldateofTest: '',
				finaltestedBy: '',
				finalremarks: '',
				tb5_files: [],
				rcaTab5Details: [
					{
						testcase: 'Test Case - 1',
						testPerformedD: '',
						testPerformedM: '',
						resultofTesting: '',
						statusAftFix: '',
						dateofTest: '',
						testedBy: ''
					}
				],
				tab: 'tab5'
			},
			tab6: {
				issueId: '',
				typeofImpactD: '',
				typeofImpactM: '',
				affectedModule: '',
				riskLevel: '',
				downTimeNeed: '',
				migOrrollPlan: '',
				userImpact: '',
				tab: 'tab6'
			}
		};

		// Assign default object
		if (defaultData[tab]) {
			$scope['rcaSupport' + tab.charAt(0).toUpperCase() + tab.slice(1)] = angular.copy(defaultData[tab]);
		}

		// Clear CKEditor instance data (based on tab)
		switch (tab) {
			case 'tab1':
				if (CKEDITOR.instances["editor1"]) {
					CKEDITOR.instances["editor1"].setData('');
				}
				break;
			case 'tab2':
				if (CKEDITOR.instances["editor2"]) {
					CKEDITOR.instances["editor2"].setData('');
				}
				break;
			case 'tab3':
				if (CKEDITOR.instances["editor3"]) {
					CKEDITOR.instances["editor3"].setData('');
				}
				break;
			case 'tab4':
				if (CKEDITOR.instances["editor4"]) {
					CKEDITOR.instances["editor4"].setData('');
				}
				break;
			// tab5 and tab6 - no CKEditor used
		}
	};


	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1;

	var yyyy = today.getFullYear();
	if (dd < 10) {
		dd = '0' + dd;
	}
	if (mm < 10) {
		mm = '0' + mm;
	}
	var today = dd + '/' + mm + '/' + yyyy;
	$scope.rcaSupportTab1.requestDate = today;

	$scope.cancel = function() {
		/*$state.go("app.master.user.itsupport",{tenantid:$stateParams.tenantid});*/
	};

	var flag = true;
	$http.get("api/ITSupport/getModulesList?edit=" + flag).success(function(response) {
		console.log("ModulesList", response);
		$scope.moduleList = response.modulesList;
	});

	$http.get('app/RCASupport/getissueId').success(function(datas) {

		$scope.serviceList = datas.listString;
	}).error(function(data) {
	});

	$scope.getEmployeeMasterList = function() {
		$http.get("api/ITSupport/getEmployeeMasterList").success(function(response) {
			$scope.employeeMasterList = response.employeeMasterList;
		});
	}
	$scope.getEmployeeMasterList();

	$scope.getSupportTeamUsersList = function() {
		$http.get("api/ITSupport/getSupportTeamUsersList").success(function(response) {
			console.log("SupportTeamUsersList", response);
			$scope.supportTeamUserList = response.supportTeamUserList;
			$scope.rcaSupportTab1.assignedToSupportTeam = 1;
		});
	}
	$scope.getSupportTeamUsersList();


	// Toggle between Manual and Auto mode
	$scope.toggleMode = function() {
		if ($scope.inputHide) {
			$scope.reset("tab1");
			$scope.autoGenIssueId(); // Auto-generate
		} else {
			$scope.rcaSupportTab1.issueId = ''; // Clear for manual
		}
	};

	//Refersh Con.
	$scope.autoGenIssueId = function() {
		$scope.spinHide = true;
		$scope.rcaSupportTab1.issueId = '';
		if ($scope.rcaSupportTab1.issueId == '') {
			$http.get('app/RCASupport/getAutoGenissueId').success(function(datas) {
				$scope.inputHide = true;
				$timeout(function() {
					$scope.spinHide = false;
				}, 750);
				$scope.rcaSupportTab1.issueId = datas.autoGenissueId;
				$scope.rcaSupportTab2.issueId = datas.autoGenissueId;
				$scope.rcaSupportTab3.issueId = datas.autoGenissueId;
				$scope.rcaSupportTab4.issueId = datas.autoGenissueId;
				$scope.rcaSupportTab5.issueId = datas.autoGenissueId;
				$scope.rcaSupportTab6.issueId = datas.autoGenissueId;


			}).error(function(data) {
			});
		} else {
			logger.logError("Please remove the ticket id..!");
		}
	}

	$scope.tabs = ['tab1', 'tab2', 'tab3', 'tab4', 'tab5', 'tab6'];
	$scope.currentTab = 'tab1';
	$scope.allowedTabs = ['tab1']; // Only tab1 is enabled initially

	// Save button logic
	$scope.save = function(tabName, formBean) {
		// Validate form
		if (!validateForm(tabName, formBean)) {
			return;
		}

		// Populate CKEditor data based on tab
		if (tabName === 'tab1' && CKEDITOR.instances["editor1"]) {
			formBean.description = CKEDITOR.instances["editor1"].getData();
		} else if (tabName === 'tab2' && CKEDITOR.instances["editor2"]) {
			formBean.description = CKEDITOR.instances["editor2"].getData();
		} else if (tabName === 'tab3' && CKEDITOR.instances["editor3"]) {
			formBean.rootCause = CKEDITOR.instances["editor3"].getData();
		} else if (tabName === 'tab4' && CKEDITOR.instances["editor4"]) {
			formBean.fixImplemented = CKEDITOR.instances["editor4"].getData();
			formBean.changesLevel = formBean.changesLevel.join(', ');
		}

		// Prepare form data
		var formData = new FormData();
		formData.append("RCASupportBean", new Blob([angular.toJson(formBean)], { type: "application/json" }));

		// Attach file(s) based on tab
		let fileList = [];
		if (tabName === 'tab1') fileList = $scope.tb1_files;
		else if (tabName === 'tab2') fileList = $scope.tb2_files;
		else if (tabName === 'tab4') fileList = $scope.tb4_files;
		else if (tabName === 'tab5') fileList = $scope.tb5_files;

		angular.forEach(fileList, function(file) {
			formData.append("file", file);
		});

		$http.post('app/RCASupport/save', formData, {
			transformRequest: angular.identity,
			headers: { 'Content-Type': undefined }
		}).success(function(result) {
			if (result.success == true) {
				$scope.selectedFiles = [];
				//logger.logSuccess("Saved successfully!");
				const tabNumber = tabName.replace("tab", "");
				//logger.logSuccess("Saved successfully Tab-" + tabNumber + "..!");

				const tabs = $scope.tabs;
				const currentIndex = tabs.indexOf(tabName);

				// Mark current tab as allowed
				if (!$scope.allowedTabs.includes(tabName)) {
					$scope.allowedTabs.push(tabName);
				}

				// Enable next tab
				if (currentIndex < tabs.length - 1) {
					const nextTab = tabs[currentIndex + 1];
					if (!$scope.allowedTabs.includes(nextTab)) {
						$scope.allowedTabs.push(nextTab);
					}
				}

				// Stay on current tab after save
				$scope.switchTab(tabName);

				if (tabName === 'tab6') {
					$scope.cancel();
					logger.logSuccess("All data successfully saved..!");
				} else {
					logger.logSuccess("Saved successfully Tab-" + tabNumber + "..!");
				}

				if (tabName === 'tab1') $scope.isEditTab1 = true;
				else if (tabName === 'tab2') $scope.isEditTab2 = true;
				else if (tabName === 'tab3') $scope.isEditTab3 = true;
				else if (tabName === 'tab4') $scope.isEditTab4 = true;
				else if (tabName === 'tab5') $scope.isEditTab5 = true;
				else if (tabName === 'tab5') $scope.isEditTab6 = true;

			} else {
				logger.logErrorNew(result.message || "Error while saving!");
			}
		}).error(function() {
			logger.logErrorNew("Server error. Try again.");
		});
	};



	$scope.update = function(tabName, formBean) {
		// Validate form
		if (!validateForm(tabName, formBean)) {
			return;
		}

		// Populate CKEditor data based on tab
		if (tabName === 'tab1' && CKEDITOR.instances["editor1"]) {
			formBean.description = CKEDITOR.instances["editor1"].getData();
		} else if (tabName === 'tab2' && CKEDITOR.instances["editor2"]) {
			formBean.description = CKEDITOR.instances["editor2"].getData();
		} else if (tabName === 'tab3' && CKEDITOR.instances["editor3"]) {
			formBean.rootCause = CKEDITOR.instances["editor3"].getData();
		} else if (tabName === 'tab4' && CKEDITOR.instances["editor4"]) {
			formBean.fixImplemented = CKEDITOR.instances["editor4"].getData();
			formBean.changesLevel = formBean.changesLevel.join(', ');
		}

		// Prepare form data
		var formData = new FormData();
		formData.append("RCASupportBean", new Blob([angular.toJson(formBean)], { type: "application/json" }));

		// Attach file(s) based on tab
		let fileList = [];
		if (tabName === 'tab1') fileList = $scope.tb1_files;
		else if (tabName === 'tab2') fileList = $scope.tb2_files;
		else if (tabName === 'tab4') fileList = $scope.tb4_files;
		else if (tabName === 'tab5') fileList = $scope.tb5_files;

		angular.forEach(fileList, function(file) {
			formData.append("file", file);
		});

		$http.post('app/RCASupport/update', formData, {
			transformRequest: angular.identity,
			headers: { 'Content-Type': undefined }
		}).success(function(result) {
			if (result.success == true) {
				$scope.selectedFiles = [];
				//logger.logSuccess("Saved successfully!");
				const tabNumber = tabName.replace("tab", "");
				//logger.logSuccess("Updated successfully Tab-" + tabNumber + "..!");

				/*const tabs = $scope.tabs;
				const currentIndex = tabs.indexOf(tabName);

				// Mark current tab as allowed
				if (!$scope.allowedTabs.includes(tabName)) {
					$scope.allowedTabs.push(tabName);
				}

				// Enable next tab
				if (currentIndex < tabs.length - 1) {
					const nextTab = tabs[currentIndex + 1];
					if (!$scope.allowedTabs.includes(nextTab)) {
						$scope.allowedTabs.push(nextTab);
					}
				}

				// Stay on current tab after save
				$scope.switchTab(tabName);*/

				if (tabName === 'tab6') {
					$scope.cancel();
					logger.logSuccess("All data successfully Updated..!");
				} else {
					logger.logSuccess("Updated successfully Tab-" + tabNumber + "..!");
				}
			} else {
				logger.logErrorNew(result.message || "Error while saving!");
			}
		}).error(function() {
			logger.logErrorNew("Server error. Try again.");
		});
	};


	function validateForm(tabName, formBean) {
		const isEmpty = (v) => !v || v.trim?.() === '';
		let errorMsg = "";

		if (tabName === 'tab1') {
			if (isEmpty(formBean.issueId)) errorMsg = "Please Select Issue ID";
			else if (isEmpty(formBean.raisedBy)) errorMsg = "Please Select Raised By";
			else if (isEmpty(formBean.requestDate)) errorMsg = "Please Enter Request Date";
			else if (isEmpty(formBean.subject)) errorMsg = "Please Enter Subject";
			else if (isEmpty(formBean.status)) errorMsg = "Please Select Status";
			else if (isEmpty(formBean.module)) errorMsg = "Please Select Module";
			else if (isEmpty(CKEDITOR.instances["editor1"].getData())) errorMsg = "Please Enter Description";
			else if (isEmpty(formBean.assignedToSupportTeam)) errorMsg = "Please Select Assigned Support Team";
		}

		else if (tabName === 'tab2') {
			if (isEmpty(CKEDITOR.instances["editor2"].getData())) errorMsg = "Please Enter Description";
			else if (isEmpty(formBean.impactFlag)) errorMsg = "Please Select Impact Flag";
		}

		else if (tabName === 'tab3') {
			if (isEmpty(CKEDITOR.instances["editor3"].getData())) errorMsg = "Please Enter Root Cause";
			else if (isEmpty(formBean.issueTypeD)) errorMsg = "Please Select Issue Type";
			else if (formBean.issueTypeD === 'Other' && isEmpty(formBean.issueTypeM)) errorMsg = "Please Enter Issue Type";
			else if (isEmpty(formBean.techImpactD)) errorMsg = "Please Select Tech Impact";
			else if (formBean.techImpactD === 'Other' && isEmpty(formBean.techImpactM)) errorMsg = "Please Enter Tech Impact";
			else if (isEmpty(formBean.timeLineInDate)) errorMsg = "Please Enter Timeline Investigation Date";
		}

		else if (tabName === 'tab4') {
			if (isEmpty(CKEDITOR.instances["editor4"].getData())) errorMsg = "Please Enter Fix Implemented";
			else if (isEmpty(formBean.targetComDate)) errorMsg = "Please Enter Target Completion Date";
		}

		/*else if (tabName === 'tab5') {
			if (isEmpty(formBean.testPerformedD)) errorMsg = "Please Select Test Performed";
			else if (formBean.testPerformedD === 'Other' && isEmpty(formBean.testPerformedM)) errorMsg = "Please Enter Test Performed";
			else if (isEmpty(formBean.regressionTesting)) errorMsg = "Please Select Regression Testing";
			else if (formBean.regressionTesting === "Yes" && isEmpty(formBean.regressionTestDlt)) errorMsg = "Please Select Regression Test Details";
			else if (isEmpty(formBean.statusAftFix)) errorMsg = "Please Select Status After Fix";
			else if (isEmpty(formBean.dateofTest)) errorMsg = "Please Enter Date of Test";
		}*/
		
		else if (tabName === 'tab5') {
			if (!formBean.rcaTab5Details || formBean.rcaTab5Details.length === 0) {
				errorMsg = "Please add at least one Testing Performed entry";
			} else {
				for (let i = 0; i < formBean.rcaTab5Details.length; i++) {
					const row = formBean.rcaTab5Details[i];
					const rowIndex = i + 1; // for user-friendly messages

					if (isEmpty(row.testcase)) {
						errorMsg = "Please enter Test Case for row " + rowIndex;
						break;
					}
					if (isEmpty(row.testPerformedD)) {
						errorMsg = "Please select Test Performed for row " + rowIndex;
						break;
					}
					if (row.testPerformedD === 'Other' && isEmpty(row.testPerformedM)) {
						errorMsg = "Please enter 'Other' Test Performed details for row " + rowIndex;
						break;
					}
					if (isEmpty(row.resultofTesting)) {
						errorMsg = "Please enter Result of Testing for row " + rowIndex;
						break;
					}
					if (isEmpty(row.statusAftFix)) {
						errorMsg = "Please select Status After Fix for row " + rowIndex;
						break;
					}
					if (isEmpty(row.dateofTest)) {
						errorMsg = "Please enter Date of Test for row " + rowIndex;
						break;
					}
					if (isEmpty(row.testedBy)) {
						errorMsg = "Please enter Tested By for row " + rowIndex;
						break;
					}
				}
			}
		}


		else if (tabName === 'tab6') {
			if (isEmpty(formBean.typeofImpactD)) errorMsg = "Please Select Type of Impact";
			else if (formBean.typeofImpactD === 'Other' && isEmpty(formBean.typeofImpactM)) errorMsg = "Please Enter Type of Impact";
			else if (isEmpty(formBean.affectedModule)) errorMsg = "Please Enter Affected Module";
			else if (isEmpty(formBean.riskLevel)) errorMsg = "Please Select Risk Level";
		}

		if (errorMsg) {
			logger.logError(errorMsg);
			return false;
		}
		return true;
	}

	// Switch to specific tab
	$scope.switchTab = function(tabName) {
		$scope.currentTab = tabName;

		const tabs = $scope.tabs;
		for (let i = 0; i < tabs.length; i++) {
			const tabButton = angular.element(document.querySelector(`.tab button:nth-child(${i + 1})`));
			if (tabName === tabs[i]) {
				$('#' + tabs[i]).show();
				tabButton.addClass('active');
			} else {
				$('#' + tabs[i]).hide();
				tabButton.removeClass('active');
			}
		}
	};

	// Move to next tab (if allowed)
	$scope.goToNextTab = function() {
		const currentIndex = $scope.tabs.indexOf($scope.currentTab);
		if (currentIndex < $scope.tabs.length - 1) {
			const nextTab = $scope.tabs[currentIndex + 1];
			if ($scope.allowedTabs.includes(nextTab)) {
				$scope.switchTab(nextTab);
			}
		}
	};

	// Move to previous tab
	$scope.goToPreviousTab = function() {
		const currentIndex = $scope.tabs.indexOf($scope.currentTab);
		if (currentIndex > 0) {
			const prevTab = $scope.tabs[currentIndex - 1];
			$scope.switchTab(prevTab);
		}
	};

	// Show/hide buttons
	$scope.hasPrevious = function() {
		const currentIndex = $scope.tabs.indexOf($scope.currentTab);
		const prevIndex = currentIndex - 1;
		return prevIndex >= 0 && $scope.allowedTabs.includes($scope.tabs[prevIndex]);
	};

	$scope.hasNext = function() {
		const currentIndex = $scope.tabs.indexOf($scope.currentTab);
		const nextIndex = currentIndex + 1;
		return nextIndex < $scope.tabs.length && $scope.allowedTabs.includes($scope.tabs[nextIndex]);
	};


	$scope.cancel = function() {
		$location.path("/user/rca");
	};


	// ----------------------- FILE UPLOAD LOGIC ------------

	$scope.currentTab = 'tab1'; // default

	$scope.tb1_files = [];
	$scope.tb2_files = [];
	$scope.tb4_files = [];
	$scope.tb5_files = [];
	$scope.selectedFiles = [];

	// File upload handler
	$rootScope.uploadFile = function(element, tabId) {
		$scope.currentTab = tabId;
		$scope.selectedFiles = [];
		for (var i = 0; i < element.files.length; i++) {
			$scope.selectedFiles.push(element.files[i]);
		}
	};

	// Add file to the appropriate tab
	$scope.addSelectedFile = function(tabId) {
		$scope.currentTab = tabId;
		var obj = [];

		if ($scope.checkundefined($scope.selectedFiles) || $scope.selectedFiles.length == 0) {
			logger.logError("Please select the file");
			return;
		}

		// Map tab ID to corresponding file list in scope
		const fileMap = {
			'tab1': { scopeList: $scope.tb1_files, modelList: $scope.rcaSupportTab1.tb1_files },
			'tab2': { scopeList: $scope.tb2_files, modelList: $scope.rcaSupportTab2.tb2_files },
			'tab4': { scopeList: $scope.tb4_files, modelList: $scope.rcaSupportTab4.tb4_files },
			'tab5': { scopeList: $scope.tb5_files, modelList: $scope.rcaSupportTab5.tb5_files }
		};

		const selectedTab = fileMap[tabId];
		let fileList = selectedTab.modelList;

		for (let i = 0; i < $scope.selectedFiles.length; i++) {
			obj = $filter('filter')(fileList, { fileName: $scope.selectedFiles[i].name }, true);
			if (obj && obj.length > 0) break;
		}

		if (obj && obj.length > 0) {
			logger.logError(obj[0].fileName + " same file already added");
		} else {
			var frmData = new FormData();
			angular.forEach($scope.selectedFiles, function(file) {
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
								selectedTab.scopeList.push($scope.selectedFiles[i]);
								selectedTab.modelList.push({
									fileName: $scope.selectedFiles[i].name,
									filePath: ''
								});
							}
							$scope.isFilesChanged = true;
						}, 200);
					}
				}
			});
		}
	};

	// Delete file
	$scope.deleteuploadfiles = function(fileIndex, tabId) {
		const fileMap = {
			'tab1': { scopeList: $scope.tb1_files, modelList: $scope.rcaSupportTab1.tb1_files },
			'tab2': { scopeList: $scope.tb2_files, modelList: $scope.rcaSupportTab2.tb2_files },
			'tab4': { scopeList: $scope.tb4_files, modelList: $scope.rcaSupportTab4.tb4_files },
			'tab5': { scopeList: $scope.tb5_files, modelList: $scope.rcaSupportTab5.tb5_files }
		};

		const selectedTab = fileMap[tabId];
		var deletedFile = selectedTab.modelList[fileIndex];
		selectedTab.modelList.splice(fileIndex, 1);

		angular.forEach(selectedTab.scopeList, function(file, index) {
			if (file.name == deletedFile.fileName) {
				selectedTab.scopeList.splice(index, 1);
				return false;
			}
		});
	};

	// Trigger file download
	$scope.downloadNewFile = function(id) {
		document.getElementById(id).click();
	};

	// Check undefined
	$scope.checkundefined = function(value) {
		return value === undefined || value === 'undefined' || value === null || value === 'null' || value === '';
	};


	$scope.showChangesDescription = true;
	$scope.toggleChangesDescription = function() {
		$scope.showChangesDescription = !$scope.showChangesDescription;
	}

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
	};


	$scope.$watchCollection('rcaSupportTab1.issueId', function(newRows, oldRows) {
		if (newRows != '' && newRows != null && newRows != undefined) {

			$scope.rcaSupportTab2.issueId = newRows;
			$scope.rcaSupportTab3.issueId = newRows;
			$scope.rcaSupportTab4.issueId = newRows;
			$scope.rcaSupportTab5.issueId = newRows;
			$scope.rcaSupportTab6.issueId = newRows;

			var url = 'app/RCASupport/getTicketsDeatils?ticketId=' + newRows;
			$http.get(url).success(function(result) {
				if (result.success) {
					console.log("edit result", result);
					$scope.rcaSupportTab1.requestDate = result.supportBean.requestDate;

					$scope.rcaSupportTab1.subject = result.supportBean.subject;
					$scope.rcaSupportTab1.description = result.supportBean.description;

					$timeout(function() {
						var keys = Object.keys(CKEDITOR.instances);
						$scope.rcaSupportTab1.description = CKEDITOR.instances[keys[0]].setData(result.supportBean.description);
					}, 2000, false);



					$scope.rcaSupportTab1.raisedBy = result.supportBean.raisedBy;
					$scope.rcaSupportTab1.status = result.supportBean.status;

					//$scope.rcaSupportTab1.remarks = result.supportBean.remarks;


					$scope.rcaSupportTab1.assignedToSupportTeam = parseInt(result.supportBean.assignedToSupportTeam);

					$scope.rcaSupportTab1.module = result.supportBean.module;
					/*$scope.itSupport.moduleHead= result.supportBean.moduleHead;
					$scope.itSupport.regionalHead= result.supportBean.regionalHead;
					$scope.isAgent = result.supportBean.isAgent;
					if($scope.isAgent=='Y'){
						$scope.isAgent = true;
					}else if($scope.isAgent=='N'){
						$scope.isAgent = false;
					}*/




					/*if (result.supportBean.files != '' && result.supportBean.files != null && result.supportBean.files != undefined) {
						//$scope.rcaSupportTab1.files= result.supportBean.files;
						$scope.csalogoFilestemp = result.supportBean.files.split(",");
						$scope.existingFiles = $scope.csalogoFilestemp;
						console.log("$scope.existingFiles", $scope.existingFiles);
						angular.forEach($scope.csalogoFilestemp, function(files, index) {
	
							var str = files.split("/");
							$scope.rcaSupportTab1.tb1_files.push({
								fileName: str[str.length - 1],
								filePath: '',
	
							});
						});
						console.log("$scope.rcaSupportTab1.tb1_files:", $scope.rcaSupportTab1.tb1_files);
					}*/
				}
			});
		}
	});


	// Add new empty row
	$scope.addRemittancePaidRow = function(currentRow) {
		const index = $scope.rcaSupportTab5.rcaTab5Details.indexOf(currentRow);
		if (index !== -1) {
			const newTestcase = "Test Case - " + ($scope.rcaSupportTab5.rcaTab5Details.length + 1);
			$scope.rcaSupportTab5.rcaTab5Details.splice(index + 1, 0, {
				testcase: newTestcase,
				testPerformedD: '',
				testPerformedM: '',
				resultofTesting: '',
				statusAftFix: '',
				dateofTest: '',
				testedBy: ''
			});
		}
	};

	// Remove selected row
	$scope.removeRemittancePaidRow = function(currentRow) {
		const index = $scope.rcaSupportTab5.rcaTab5Details.indexOf(currentRow);
		if (index !== -1 && $scope.rcaSupportTab5.rcaTab5Details.length > 1) {
			$scope.rcaSupportTab5.rcaTab5Details.splice(index, 1);
		}
	};

});
