'use strict';
app.factory('TariffTicketService', function($http, $q, logger) {
    var tariffTicketService = new Object();
	
    tariffTicketService.uploadFile = function(files, tariffTicketNo, uploadType, isFilesChanged) {
        var uploadDeferred = $q.defer();
		
		if(!isFilesChanged) {
			uploadDeferred.resolve("Files doesn't changed");
			return uploadDeferred.promise;
		}
		
		var frmData = new FormData();
		frmData.append("tariffTicketNo", tariffTicketNo);            
		frmData.append("uploadType", uploadType);    
		        
	    angular.forEach(files, function(file, index) { 		                                                                     
	        frmData.append("files", file);                                 
	    });
		$.ajax({
            type: "POST",
            url: "app/tariffticket/saveUploadFiles",
            data: frmData,
            contentType: false,
            processData: false,
            success: function(resp) {
                if (resp.success == true) {
					uploadDeferred.resolve(resp);
                } else {
					uploadDeferred.reject(resp);
                }
            },
            error: function(err) {
				uploadDeferred.reject(err);
            }
        });

        return uploadDeferred.promise;
    };
	
	tariffTicketService.validateRequest = function(requestObj) {
		let errorMsg = "";
		
		if(requestObj.tariffType.trim() == '') {
			errorMsg = "Please Select Tariff Type";
		} else if(requestObj.ports.length == 0) {
			errorMsg = "Please Select Port";
		} else if(requestObj.requestType.trim() == '') {
			errorMsg = "Please Select Request Type";
		} else if(requestObj.effectiveDate.trim() == '') {
			errorMsg = "Please Select Effective Date";
		} else if(requestObj.currency.trim() == ''){
    		errorMsg = 'Please Select Currency';
		} else if(requestObj.approvedBy.trim() == '') {
			errorMsg = "Please Select Approve User";
		} else if(requestObj.description.trim() == '') {
			errorMsg = "Please Enter Description";
		} else if(requestObj.files.length == 0) {
			errorMsg = "Please Upload Attachment Files";
		}
		
		if(errorMsg.length > 0) {
			logger.logError(errorMsg);
		}
		
		return errorMsg.length == 0;
	};
	
	tariffTicketService.validateResponse = function(responseObj) {
		let errorMsg = "";
		
		if(responseObj.responseBy == '') {
			errorMsg = "Please Select Response User";
		} else if(responseObj.remarks.trim() == '') {
			errorMsg = "Please Enter Support Team Remarks"
		} else if(responseObj.changesLevel.includes('TABLE') && responseObj.tableChanges == '') {
			errorMsg = "Enter Table Changes Details";
		} else if(responseObj.changesLevel.includes('FUNCTION') && responseObj.functionChanges == '') {
			errorMsg = "Enter Function Changes Details";
		} else if(responseObj.changesLevel.includes('VIEW') && responseObj.viewChanges == '') {
			errorMsg = "Enter View Changes Details";
		} else if(responseObj.changesLevel.includes('CODE') && responseObj.codeChanges == '') {
			errorMsg = "Enter Code Changes Details";
		} else if(responseObj.otherModuleChangesAvailable && responseObj.modules.length == 0) {
			errorMsg = "Please Select Modules";
		} else if(responseObj.skypeOrCallDiscussionAvailable && responseObj.discussions.length == 0) {
			errorMsg = "Enter Discussion Details";
		} else if(responseObj.moreThanOneCurrencyCalculation && responseObj.currencies.length == 0) {
			errorMsg = "Please Select Currencies";
		}
		
		if(errorMsg.length > 0) {
			logger.logError(errorMsg);
		}
		
		return errorMsg.length == 0;
	};
	

    return tariffTicketService;

});
app.controller('tariffTicketListCtrl', function ($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window) {
	
	$scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 200;
    $scope.updatedData = [];
	$scope.itemsByPage = 150;
    $scope.pageCounters = [ 5, 10, 20, 50, 100, 150, 200 ];
	$scope.itemsByPage = 150;
	$scope.loggedInUser = null;
	
	$scope.searchObj = {
		tariffType: '',
		port: '',
		status: '',
	};
	
	$scope.tariffTickets = [];

	$http.post('app/dashboard/getUserObj').success(function(datas){
	    $scope.userId = datas.userId;
		$scope.loggedInUser = datas;
	});
	
	$scope.statusTypes = [
		{
			id: 'SAVED',
			text: 'Saved'
		}, {
			id: 'SUBMITTED',
			text: 'Submitted'
		}, {
			id: 'APPROVED',
			text: 'Approved'
		}, {
			id: 'AMENDED',
			text: 'Amended'
		}
	];
	
	$scope.tariffTypesList = [
		{ id: 'AGENCY', text: 'AGENCY TARIFF' },
		{ id: 'AQABA', text: 'AQABA COST' },
		{ id: 'CUSTOMER', text: 'CUSTOMER TARIFF' },
		{ id: 'DARDANELLES', text: 'DARDANELLES' },
		{ id: 'FREIGHT', text: 'FREIGHT TAX' },
		{ id: 'IPASTEVEDORE', text: 'IPA STEVEDORING COST' },
		{ id: 'ITT', text: 'ITT CHARGES' },
		{ id: 'LASHINGUNLASHING', text: 'LASHING/UNLASHING' },
		{ id: 'PORT', text: 'PORT TARIFF' },
		{ id: 'PORTCHANGE', text: 'PORT CHANGE CHARGE' },
		{ id: 'STATEAGENT', text: 'STATE AGENT EMPTY MONITORING' },
		{ id: 'SUEZCANAL', text: 'SUEZ CANAL TRANSIT CHARGE' },
		{ id: 'TALLY', text: 'TALLY' },
		{ id: 'TERMINALSTEVEDORE', text: 'TERMINAL STEVEDORE' },
		{ id: 'THC', text: 'THC TARIFF' },
		{ id: 'TSTHC', text: 'T/S THC TARIFF' },
		{ id: 'TS COST PRIVATE VENDOR', text: 'T/S COST FOR PRIVATE VENDOR' }
	];
	
	$http.get("app/commonUtility/getPort").success(function(data) {
		$scope.portList = data.commonUtilityBean;
	}).error(function(err) {
		console.log("Error while getting port list");
	});


	$scope.search = function () {
		$http.get('app/tariffticket/list?tariffType=' + $scope.searchObj.tariffType + '&port=' + $scope.searchObj.port + '&status=' + $scope.searchObj.status + '&limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount).success(function(data) {
			$scope.tariffTickets = data;
		}).error(function(err) {
			console.log(err);
			logger.logError("Error while loading list");
		});
	};
	
	$scope.search();

	$scope.add = function () {
		$location.path('controlscreen/tariffticket/newRequest');
	}
	
	$scope.navigateTariffTicket = function(ticketObj, pageType) {
		let navigateUrl = "";
		
		switch(pageType) {
			case "view" : navigateUrl = '/controlscreen/tariffticket/view/'; break;
			case "edit" : navigateUrl = '/controlscreen/tariffticket/editRequest/'; break;
			case "approve" : navigateUrl = '/controlscreen/tariffticket/approveRequest/'; break;
			case "amend" : navigateUrl = '/controlscreen/tariffticket/amendRequest/'; break;
		}
		if(pageType == "amend"){
			$window.open('/MARSALINER/#' + navigateUrl + ticketObj.tariffTicketNo, '_blank');
		}else{
			$location.path(navigateUrl + ticketObj.tariffTicketNo);
		}
	}
	
	
	$scope.deleteTariffTicket = function(tariffTicketNo, index) {
	    ngDialog.openConfirm().then(function() {
	        var deleteUrl = `app/tariffticket/deleteTariffTicket?tariffTicketNo=${tariffTicketNo}`;
	        $http({
	            method : 'post',
	            url : deleteUrl,
	            data : {},
	        }).success(function(data) {
	            if (data.success == true) {
	                var tableData = $scope.tariffTickets;
	                $scope.tariffTickets.splice(index, 1);
	                logger.logSuccess("deleted successfully");
	                $state.reload();
	            } else {
	                logger.logError("Error in deleting Employee!");
	            }
	        }).error(function(data) {
	            logger.logSuccess("Error in Delete!");
	        });
	    });
	};

});

app.controller('tariffTicketNewTicketCtrl', function ($scope, $timeout, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $filter, TariffTicketService, FileSizeService) {
	
	$scope.tariffRequest = { tariffTicketNo: '', requestBy: '', requestDate: '', effectiveDate: '', approvedBy: '', currency: '', approvedDate: '', tariffType: '', requestType: '', ports: [], subject: '', description: '', status: 'PENDING', approverRemarks: '', files: [] };
	
	$scope.isFilesChanged = false;
	$scope.userId=$('#userId').val();
	
	$scope.saveRequest = function() {
		
		$scope.tariffRequest.description = CKEDITOR.instances['description'].getData();
		
		if(!TariffTicketService.validateRequest($scope.tariffRequest)) {
			return;
		}
		
		$http.post("app/tariffticket/saveRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				$scope.tariffRequest.tariffTicketNo = data.tariffTicketNo;
				logger.logSuccess($scope.tariffRequest.tariffTicketNo + " generated Successfully");
				logger.logSuccess("Request Saved Successfully");
				TariffTicketService.uploadFile($scope.files, $scope.tariffRequest.tariffTicketNo, "REQUEST", $scope.isFilesChanged).then(resp => {
					
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while saving Request");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while saving Request");
			console.log("SAVE ERROR : ", err);
			$scope.cancel();
		});
	};
	
	$scope.submitRequest = function() {
		
		$scope.tariffRequest.description = CKEDITOR.instances['description'].getData();
		
		if(!TariffTicketService.validateRequest($scope.tariffRequest)) {
			return;
		}
				
		$http.post("app/tariffticket/submitRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				$scope.tariffRequest.tariffTicketNo = data.tariffTicketNo;
				logger.logSuccess($scope.tariffRequest.tariffTicketNo + " generated Successfully");
				logger.logSuccess("Request Submitted Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffRequest.tariffTicketNo, "REQUEST", $scope.isFilesChanged).then(resp => {
					// LOGIC TO SEND ALERT
					$http.get("app/tariffticket/sendSubmitAlert?tariffTicketNo=" + $scope.tariffRequest.tariffTicketNo).success(resp => {
						logger.logSuccess("Mail Sent Successfully");
					}).catch(function(err) {
						console.log("Error while sending mail alert");
					});
					$scope.cancel();
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while saving Request");
			}
			
		}).error(function(err) {
			logger.logError("Error while saving Request");
			console.log("SAVE ERROR : ", err);
			$scope.cancel();
		});
	};
	
	// ------------------------------------------------------------------------------------
	
	$scope.statusTypes = [
		{ id: 'APPROVED', text: 'Approved' },
		{ id: 'AMENDED', text: 'Amended' },
		{ id: 'SAVED', text: 'Saved'},
		{ id: 'SUBMITTED', text: 'Submitted'},
		{ id: 'PENDING', text: 'Pending'}
	];


	$scope.requestTypesList = [
		{ id: 'NEW', text: 'NEW' },
		{ id: 'UPDATE', text: 'UPDATE' },
	];

	$scope.moduleList = [
		{ id: 'OPERATIONS', text: 'OPERATIONS' },
		{ id: 'FINANCE', text: 'FINANCE' },
		{ id: 'MASTER', text: 'MASTER' },
		{ id: 'COMMERCIAL', text: 'COMMERCIAL' },
		{ id: 'INSURANCE', text: 'INSURANCE' },
		{ id: 'SALES', text: 'SALES' },
		{ id: 'MIS', text: 'MIS' },
		{ id: 'EDI', text: 'EDI' },
		{ id: 'PRICING', text: 'PRICING' },
	];
	
	
	$scope.tariffTypesList = [
		{ id: 'AGENCY', text: 'AGENCY TARIFF' },
		{ id: 'AQABA', text: 'AQABA COST' },
		{ id: 'CUSTOMER', text: 'CUSTOMER TARIFF' },
		{ id: 'DARDANELLES', text: 'DARDANELLES' },
		{ id: 'FREIGHT', text: 'FREIGHT TAX' },
		{ id: 'IPASTEVEDORE', text: 'IPA STEVEDORING COST' },
		{ id: 'ITT', text: 'ITT CHARGES' },
		{ id: 'LASHINGUNLASHING', text: 'LASHING/UNLASHING' },
		{ id: 'PORT', text: 'PORT TARIFF' },
		{ id: 'PORTCHANGE', text: 'PORT CHANGE CHARGE' },
		{ id: 'STATEAGENT', text: 'STATE AGENT EMPTY MONITORING' },
		{ id: 'SUEZCANAL', text: 'SUEZ CANAL TRANSIT CHARGE' },
		{ id: 'TALLY', text: 'TALLY' },
		{ id: 'TERMINALSTEVEDORE', text: 'TERMINAL STEVEDORE' },
		{ id: 'THC', text: 'THC TARIFF' },
		{ id: 'TSTHC', text: 'T/S THC TARIFF' },
		{ id: 'TS COST PRIVATE VENDOR', text: 'T/S COST FOR PRIVATE VENDOR' }
	];
	
	$scope.currencyList = [];
	
	$scope.getOptionId = function (option) {
		return option.id;
	};


	$scope.loadDropDown = function () {

		$http.post('app/dashboard/getUserObj').success(function(datas){
		    $scope.userId = datas.userId;
		});

		$http.get("app/commonUtility/getPort").success(function(data) {
			$scope.portList = data.commonUtilityBean;
			generateSelectivity('portsDropdown');
		}).error(function(err) {
			console.log("Error while getting port list");
		});

		// -------------- Getting dropdown list datas --------------------------

		$http.get("app/userlog/employeelist").success(function (data) {
			$scope.userList = data.employeeList;
		}).error(function (err) {
			console.log(err);
		});

		$http.get("app/tariffticket/approveUserList").success(function (data) {
			$scope.approveUserList = data;
		}).error(function (err) {
			console.log(err);
		});

		$http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
          	 $scope.currencyList = datas;
          	 $scope.currencyList.push({ id:'NA', text:'NOT AVAILBALE' })
       	}).error(function(err) {
				console.log(err);
       	});
       	
	};

	$scope.cleardata = function (id) {
		$timeout(function () {
			//  $("#"+id).multiselect('deselectAll', false);
			$("#" + id).multiselect('updateButtonText');
			$("#" + id).multiselect('rebuild');

		}, 2, false);
	};
	
	$http.post('app/dashboard/getUserObj').success(function(datas){
		    $scope.userId = datas.userId;
			$scope.tariffRequest.requestBy = $scope.userId;
	});
	
	$scope.cancel = function () {
		const elementId = 'requestDescription'; // Replace with the actual element ID used in CKEDITOR.replace()
	    
	    // Check if CKEditor instance exists for the given elementId
	    if (CKEDITOR.instances['requestDescription']) {
	        CKEDITOR.instances['requestDescription'].destroy(); // Destroy the CKEditor instance
	    }
		
		$location.path('controlscreen/tariffticket/tariffticketlist');
	}
	
	$scope.initCKEditor = function () {
	    $timeout(function () {
	        // Check if CKEditor instance exists and has not been destroyed
	        if (CKEDITOR.instances['requestDescription']) {
	            // Verify that the instance is not null and supports the destroy method
	            if (typeof CKEDITOR.instances['requestDescription'].destroy === 'function') {
	                CKEDITOR.instances['requestDescription'].destroy(true);
	            }
	        }
	        // Create a new instance if an element with the specified ID exists
	        if (document.getElementById('requestDescription')) {
	            CKEDITOR.replace('requestDescription');
	        }
	    }, 0);
	};
	

	function generateSelectivity(id) {

		$timeout(function () {

			$("#" + id).multiselect({
				maxHeight: 200,
				includeSelectAllOption: true,
				selectAllText: 'Select All',
				enableFiltering: true,
				enableCaseInsensitiveFiltering: true,
				filterPlaceholder: 'Search',
				onDropdownHide: function (event) {

				}
			});

			$("#" + id).multiselect('refresh');
			$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

		}, 0);
	};

	$scope.loadDropDown();
	$scope.initCKEditor();
	
	$scope.files = [];
	$scope.selectedFiles = [];

	$rootScope.uploadFile = function (element) {
		$scope.selectedFiles = [];
		for (var i = 0; i < element.files.length; i++) {
			$scope.selectedFiles.push(element.files[i]);
		}
	}

	$scope.addSelectedFile = function () {
		var obj = []

		if ($scope.checkundefined($scope.selectedFiles) || $scope.selectedFiles.length == 0) {
			logger.logError("Please select the file");
		} else {
			for(let i = 0; i < $scope.selectedFiles.length; i++) {
				obj = $filter('filter')($scope.tariffRequest.files, {
					fileName: $scope.selectedFiles[i].name
				}, true);
				if(obj != undefined && obj.length > 0) {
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
				success: function (result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function () {
							for(let i = 0; i < $scope.selectedFiles.length; i++) {
								if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.selectedFiles[i])) {
									$scope.files.push($scope.selectedFiles[i]);
									$scope.tariffRequest.files.push({
										fileName: $scope.selectedFiles[i].name,
										filePath: '',
									});
									$scope.isFilesChanged = true;
								}
							}
						}, 200);
					}
				}
			});

		}

	};
	
	$scope.deleteuploadfiles = function(fileIndex) {
		var deletedFile = $scope.tariffRequest.files[fileIndex];
		$scope.tariffRequest.files.splice(fileIndex, 1);
		angular.forEach($scope.files, function(file, index) {
			if(file.name == deletedFile.fileName) {
				$scope.files.splice(index, 1);
				return false;
			}
		});
	};
	
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined'
				|| value == null || value == 'null'
				|| value == '') {
			invalid = true;
		}
		return invalid;
	};

});


app.controller('tariffTicketEditCtrl', function ($scope, $timeout, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $filter, TariffTicketService, FileSizeService) {
	  
	$scope.initCKEditor = function() {
	    $timeout(function () {
	        const instance = CKEDITOR.instances['requestDescription'];
	         if (document.getElementById('requestDescription')) {
	            CKEDITOR.replace('requestDescription');
	        }
	    }, 0);
	};
		
	$scope.discussionUserListFlag = false;
	$scope.discussionFromUserList = [];
	$scope.discussionToUserList = [];
	$scope.discussionObj = {
		from: '',
		to: '',
		discussionDate: '',
		discussedIn: '',
		content: ''
	};
	
	$scope.disableRequestTab = false;
	$scope.disableResponseTab = false;

	// -------------- Logic -------------------------------

	$scope.tariffRequestCount = 0;
	$scope.tariffTicketNo = $state.params.ticketNo;
	$scope.isFilesChanged = false;
	$scope.userId=$('#userId').val();

	$scope.getData = function () {
		
		$http.get("app/tariffticket/getTariffTicket?ticketNo=" + $scope.tariffTicketNo).success(function(data) {
			$scope.tariffRequest = data.tariffRequest;
			$scope.tariffResponse = data.tariffResponse;
			
			if(data.tariffResponse?.interimCount != null) {
				$scope.tariffResponse.interimCount = String(data.tariffResponse.interimCount);	
			}
						
			if($scope.tariffResponse == null) {
				$scope.createResponse();
			}
			
			if($scope.tariffRequest.status == 'SUBMITTED' || $scope.tariffRequest.status == 'APPROVED' || $scope.tariffRequest.status == 'AMENDED') {
				$scope.disableRequestTab = true;
			}
			if($scope.tariffResponse.status == 'AMENDED') {
				$scope.disableResponseTab = true;
			}
			
			$scope.initCKEditor();
			$scope.updateDropdown();

		}).error(function(err) {
			logger.logError("Error while fetching ticket data!");
			console.log("Error while fetching ticket : ", err);
		});

	}

	$scope.getData();
	
	// -------------------- REQUEST SIDE LOGIC ------------------------
	
	$scope.saveRequest = function() {
					
		var keys = Object.keys(CKEDITOR.instances);
		$scope.tariffRequest.description = CKEDITOR.instances["requestDescription"].getData();
		
		$http.post("app/tariffticket/saveRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Request Saved Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffRequest.tariffTicketNo, "REQUEST", $scope.isFilesChanged).then(resp => {
					logger.logSuccess("Files uploaded succesfully");
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while saving Request");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while saving Request");
			console.log("SAVE ERROR : ", err);
			$scope.cancel();
		});
	};

	$scope.updateRequest = function() {
				
		var keys = Object.keys(CKEDITOR.instances);
		$scope.tariffRequest.description = CKEDITOR.instances["requestDescription"].getData();
		
		$http.post("app/tariffticket/updateRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Request Updated Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffRequest.tariffTicketNo, "REQUEST", $scope.isFilesChanged).then(resp => {
					
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while Updating Request");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while updating Request");
			console.log("UPDATE ERROR : ", err);
			$scope.cancel();
		});
	};

	$scope.submitRequest = function() {
				
		var keys = Object.keys(CKEDITOR.instances);
		$scope.tariffRequest.description = CKEDITOR.instances["requestDescription"].getData();
		
		if(!TariffTicketService.validateRequest($scope.tariffRequest)) {
			return;
		}
		
		$http.post("app/tariffticket/submitRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Request Submitted Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffRequest.tariffTicketNo, "REQUEST", $scope.isFilesChanged).then(resp => {
					
					// LOGIC TO SEND ALERT
					$http.get("app/tariffticket/sendSubmitAlert?tariffTicketNo=" + $scope.tariffRequest.tariffTicketNo).success(resp => {
						if(resp.success) {
							logger.logSuccess("Mail Sent Successfully");
						} else {
							logger.logError("Error while sending mail alert");
						}
					}).error(function(err) {
						logger.logError("Error while sending mail alert");
					});
					$scope.cancel();
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while Submitting Request");
			}
			
		}).error(function(err) {
			logger.logError("Error while Submitting Request");
			console.log("SUBMIT ERROR : ", err);
			$scope.cancel();
		});
	};

	$scope.approveRequest = function() {
		
		let tariffTicketNo = $scope.tariffTicketNo;
		
		if($scope.tariffRequest.approverRemarks == null || $scope.tariffRequest.approverRemarks.trim() == '') {
			logger.logError("Please Enter Approver Remarks");
			return;
		}
		
		$http.post("app/tariffticket/approveRequest", $scope.tariffRequest).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Request Approved Successfully");
			} else {
				logger.logError("Error while Approving Request");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while Approving Request");
			console.log("APPROVE ERROR : ", err);
			$scope.cancel();
		});
	};
	
	
	// -------------------------- RESPONSE SIDE LOGIC --------------------

	$scope.saveResponse = function() {
		
		clearUncheckedFields();
					
		$http.post("app/tariffticket/saveResponse", $scope.tariffResponse).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Response Saved Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffResponse.tariffTicketNo, "RESPONSE", $scope.isFilesChanged).then(resp => {
					
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while saving Response");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while saving Response");
			console.log("SAVE ERROR : ", err);
			$scope.cancel();
		});
	};

	$scope.updateResponse = function() {
		
		clearUncheckedFields();
		
		$http.post("app/tariffticket/updateResponse", $scope.tariffResponse).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Response Updated Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffResponse.tariffTicketNo, "RESPONSE", $scope.isFilesChanged).then(resp => {
					
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while Updating Response");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while updating Response");
			console.log("UPDATE ERROR : ", err);
			$scope.cancel();
		});
	};

	$scope.amendResponse = function() {
		
		clearUncheckedFields();
		
		if(!TariffTicketService.validateResponse($scope.tariffResponse)) {
			return;
		}
		
		$http.post("app/tariffticket/submitResponse", $scope.tariffResponse).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Response Amended Successfully");
				// LOGIC TO SAVE FILE
				TariffTicketService.uploadFile($scope.files, $scope.tariffResponse.tariffTicketNo, "RESPONSE", $scope.isFilesChanged).then(resp => {
					
				}).catch(err => {
					logger.logError("Error while uploading files");
				});
			} else {
				logger.logError("Error while Submitting Response");
			}
			$scope.cancel();
			
		}).error(function(err) {
			logger.logError("Error while Submitting Response");
			console.log("SUBMIT ERROR : ", err);
			$scope.cancel();
		});
	};
	
	$scope.addDiscussion = function() {
		$scope.discussionObj.tariffTicketNo = $scope.tariffTicketNo;
		
		$http.post("app/tariffticket/saveDiscussion", $scope.discussionObj).success(function(data) {
			if(data.success) {
				logger.logSuccess("Discussion Saved Successfully !");
				
				$scope.tempDiscussion = angular.copy($scope.discussionObj);		
				$scope.tempDiscussion.from = $scope.discussionFromUserList.find(item => item.id == $scope.tempDiscussion.from)?.text;
				$scope.tempDiscussion.to = $scope.discussionToUserList.find(item => item.id == $scope.tempDiscussion.to)?.text;					
				
				$scope.tariffResponse.discussions.push(angular.copy($scope.tempDiscussion));
				resetDiscussion();
				$scope.closeDialog();
			} else {
				logger.logError("Error while Saving Discussion !");
			}
		});
	};
	
	function resetDiscussion() {
		$scope.dicussionObj = {
			from: '',
			to: '',
			discussionDate: '',
			discussedIn: '',
			content: ''
		};
	}
	
	function clearUncheckedFields() {
		$scope.tariffResponse.tableChanges = ($scope.tariffResponse.changesLevel.includes("TABLE") ? $scope.tariffResponse.tableChanges : "");
		$scope.tariffResponse.functionChanges = ($scope.tariffResponse.changesLevel.includes("FUNCTION") ? $scope.tariffResponse.functionChanges : "");
		$scope.tariffResponse.viewChanges = ($scope.tariffResponse.changesLevel.includes("VIEW") ? $scope.tariffResponse.viewChanges : "");
		$scope.tariffResponse.codeChanges = ($scope.tariffResponse.changesLevel.includes("CODE") ? $scope.tariffResponse.codeChanges : "");
		$scope.tariffResponse.modules = ($scope.tariffResponse.otherModuleChangesAvailable ? $scope.tariffResponse.modules : []);
		$scope.tariffResponse.currencies = ($scope.tariffResponse.moreThanOneCurrencyCalculation ? $scope.tariffResponse.currencies : []);
	}
	
	// -----------------------------------------------------------------------
	
	$scope.createResponse = function() {
		
		if($scope.tariffResponse != null) {
			return;
		}
		
		$scope.tariffResponse = { tariffTicketNo: $scope.tariffTicketNo, responseBy: '', deploymentNeed: false, changesLevel: [], tableChanges: '', functionChanges: '', viewChanges: '', codeChanges: '', interimCount: 1, otherModuleChangesAvailable: false, modules: [], skypeOrCallDiscussionAvailable: false, discussions: [], moreThanOneCurrencyCalculation: false, currencies: [], remarks: '',  amendmentDate: '', status: 'PENDING', files: [] };
		generateSelectivity('changesLevelDropdown');
		generateSelectivity('currencyDropdown');
		generateSelectivity('otherModulesDropdown');
	}
	
	$scope.exchangeDiscussionUsersList = function() {
		$scope.discussionUserListFlag = !$scope.discussionUserListFlag;
		if($scope.discussionUserListFlag) {
			$scope.discussionFromUserList = $scope.responseUserList;
			$scope.discussionToUserList = $scope.userList;
		} else {
			$scope.discussionFromUserList = $scope.userList;
			$scope.discussionToUserList = $scope.responseUserList
		}
	}

	$scope.switchTab = function (tabName) {
		const tabs = ['addRequestTab', 'amendRequestTab'];
		for (let i = 0; i < tabs.length; i++) {
			const tabButton = angular.element(document.querySelector(`.tab button:nth-child(${i + 1})`));
			if (tabName == tabs[i]) {
				$('#' + tabs[i]).show();
				tabButton.addClass('active'); // Add active class to the current tab
			} else {
				$('#' + tabs[i]).hide();
				tabButton.removeClass('active'); // Remove active class from other tabs
			}
		}
	};
	
	
	$scope.addResponse = function() {
		$scope.createResponse();
		$scope.switchTab('amendRequestTab');
	}
	
	$scope.showDiscussionsHistory = function() {
		ngDialog.open({
			template: 'skype_call_discussions_history_popup',
			scope: $scope
		});
	}

	$scope.showAddDiscussion = function() {
		ngDialog.open({
			template: 'skype_call_discussion_add_popup',
			scope: $scope
		});
	}
	$scope.closeDialog = function() {
		ngDialog.close();
	}
	
	// --------------------- # UI LOGIC -----------------------------------------------
	
	$scope.statusTypes = [
			{ id: 'APPROVED', text: 'Approved' },
			{ id: 'AMENDED', text: 'Amended' },
			{ id: 'SAVED', text: 'Saved'},
			{ id: 'SUBMITTED', text: 'Submitted'},
			{ id: 'PENDING', text: 'Pending'}
		];


		$scope.requestTypesList = [
			{ id: 'NEW', text: 'NEW' },
			{ id: 'UPDATE', text: 'UPDATE' },
		];

		$scope.tariffTypesList = [
			{ id: 'AGENCY', text: 'AGENCY TARIFF' },
			{ id: 'AQABA', text: 'AQABA COST' },
			{ id: 'CUSTOMER', text: 'CUSTOMER TARIFF' },
			{ id: 'DARDANELLES', text: 'DARDANELLES' },
			{ id: 'FREIGHT', text: 'FREIGHT TAX' },
			{ id: 'IPASTEVEDORE', text: 'IPA STEVEDORING COST' },
			{ id: 'ITT', text: 'ITT CHARGES' },
			{ id: 'LASHINGUNLASHING', text: 'LASHING/UNLASHING' },
			{ id: 'PORT', text: 'PORT TARIFF' },
			{ id: 'PORTCHANGE', text: 'PORT CHANGE CHARGE' },
			{ id: 'STATEAGENT', text: 'STATE AGENT EMPTY MONITORING' },
			{ id: 'SUEZCANAL', text: 'SUEZ CANAL TRANSIT CHARGE' },
			{ id: 'TALLY', text: 'TALLY' },
			{ id: 'TERMINALSTEVEDORE', text: 'TERMINAL STEVEDORE' },
			{ id: 'THC', text: 'THC TARIFF' },
			{ id: 'TSTHC', text: 'T/S THC TARIFF' },
			{ id: 'TS COST PRIVATE VENDOR', text: 'T/S COST FOR PRIVATE VENDOR' }
		];
		
		$scope.changesLevelList = [
			{ id: 'TABLE', text: 'TABLE' },
			{ id: 'FUNCTION', text: 'FUNCTION' },
			{ id: 'VIEW', text: 'VIEW' },
			{ id: 'CODE', text: 'CODE CHANGES' }
		];

		$scope.interimCountList = [
			{ id:'0', text: '0' },
			{ id:'1', text: '1' },
			{ id:'2', text: '2' },
			{ id:'3', text: '3' },
			{ id:'4', text: '4' },
			{ id:'5', text: '5' },
		];
		
		$scope.discussionList = [
			{ id: 'SKYPE', text: 'SKYPE' },
			{ id: 'CALL', text: 'CALL' },
			{ id: 'MAIL', text: 'MAIL' }
		];
		
		$scope.currencyList = [];


		$scope.getOptionId = function (option) {
			return option.id;
		};

		
		$scope.updateDropdown = function() {
			$scope.cleardata('portsDropdown');
			generateSelectivity('portsDropdown');
			$scope.cleardata('changesLevelDropdown');
			$scope.cleardata('currencyDropdown');
			$scope.cleardata('otherModulesDropdown');
			generateSelectivity('changesLevelDropdown');
			generateSelectivity('currencyDropdown');
			generateSelectivity('otherModulesDropdown');
			
		};

		$scope.loadDropDown = function () {

			// -------------- Getting dropdown list datas --------------------------
			
			$http.get("app/commonUtility/getPort").success(function(data) {
				$scope.portList = data.commonUtilityBean;
			}).error(function(err) {
				console.log("Error while getting port list");
			});

			$http.get("app/userlog/employeelist").success(function (data) {
				$scope.userList = data.employeeList;
				$scope.discussionToUserList = data.employeeList;
			}).error(function (err) {
				console.log(err);
			});
			
			$http.get("app/tariffticket/getSupportTeamUsersList").success(function(data) {
				$scope.responseUserList = data.supportTeamUserList;
				$scope.discussionFromUserList = data.supportTeamUserList;
			}).error(function (err) {
				console.log(err);
			});
			
			$http.get("app/tariffticket/approveUserList").success(function (data) {
				$scope.approveUserList = data;
			}).error(function (err) {
				console.log(err);
			});
			
			$http.get("api/ITSupport/getModulesList?edit=false").success(function (data) {
				$scope.moduleList = data.modulesList;
				generateSelectivity('otherModulesDropdown');
			}).error(function (err) {
				console.log(err);
			});
			
			$http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
          	   $scope.currencyList = datas;
          	   $scope.currencyList.push({ id:'NA', text:'NOT AVAILABLE' });
       	    }).error(function(err) {
				console.log(err);
        	});
        
		};

		$scope.cleardata = function (id) {
			$timeout(function () {
				//  $("#"+id).multiselect('deselectAll', false);
				$("#" + id).multiselect('updateButtonText');
				$("#" + id).multiselect('rebuild');

			}, 2, false);
		};

		function generateSelectivity(id) {

			$timeout(function () {

				$("#" + id).multiselect({
					maxHeight: 200,
					includeSelectAllOption: true,
					selectAllText: 'Select All',
					enableFiltering: true,
					enableCaseInsensitiveFiltering: true,
					filterPlaceholder: 'Search',
					onDropdownHide: function (event) {

					}
				});

				$("#" + id).multiselect('refresh');
				$("#" + id).parent().find('.btn-group button').addClass('width_100 input-sm line-height-5');

			}, 0);
		};

		$scope.loadDropDown();
		
		$http.post('app/dashboard/getUserObj').success(function(datas){
			    $scope.userId = datas.userId;
		});
		
		$scope.toggleBlock = function (requestNo) {
			$('#' + requestNo).slideToggle(10);
		};

		$scope.cancel = function () {
			const elementId = 'requestDescription'; // Replace with the actual element ID used in CKEDITOR.replace()
	
			// Check if CKEditor instance exists for the given elementId
			if (CKEDITOR.instances['requestDescription']) {
			    CKEDITOR.instances['requestDescription'].destroy(); // Destroy the CKEditor instance
			}
			$location.path('controlscreen/tariffticket/tariffticketlist');
		}
	
	// --------------------------------------------------------------------------------
	

	$scope.files = [];
	$scope.selectedFiles = [];

	$rootScope.uploadFile = function (element) {
		$scope.selectedFiles = [];
		for (var i = 0; i < element.files.length; i++) {
			$scope.selectedFiles.push(element.files[i]);
		}
	}

	$scope.addSelectedFile = function (reqRespObj) {
		var obj = [];

		if ($scope.checkundefined($scope.selectedFiles) || $scope.selectedFiles.length == 0) {
			logger.logError("Please select the file");
		} else {
			for(let i = 0; i < $scope.selectedFiles.length; i++) {
				obj = $filter('filter')(reqRespObj.files, {
					fileName: $scope.selectedFiles[i].name
				}, true);
				if(obj != undefined && obj.length > 0) {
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
				success: function (result) {
					if (!result.success) {
						logger.logError(result.message);
					} else {
						$timeout(function () {
							for(let i = 0; i < $scope.selectedFiles.length; i++) {
								if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.selectedFiles[i])) {
									$scope.files.push($scope.selectedFiles[i]);
									reqRespObj.files.push({
										fileName: $scope.selectedFiles[i].name,
										filePath: '',
									});
									$scope.isFilesChanged = true;
								}
							}
						}, 200);
					}
				}
			});

		}

	};
	
	$scope.deleteuploadfiles = function(fileIndex) {
		var deletedFile = $scope.tariffRequest.files[fileIndex];
		$scope.tariffRequest.files.splice(fileIndex, 1);
		angular.forEach($scope.files, function(file, index) {
			if(file.name == deletedFile.fileName) {
				$scope.files.splice(index, 1);
				return false;
			}
		});
	};
	
	$scope.downloadNewFile = function(id) {
	    debugger;
	    $("#" + id).bind('click', function() {});
	    $("#" + id).simulateClick('click');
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
	
	$scope.checkundefined = function(value) {
		var invalid = false;
		if (value == undefined || value == 'undefined'
				|| value == null || value == 'null'
				|| value == '') {
			invalid = true;
		}
		return invalid;
	};
	
	
	$scope.showChangesDescription = true;
	$scope.toggleChangesDescription = function() {
		$scope.showChangesDescription = !$scope.showChangesDescription;
	}

});


