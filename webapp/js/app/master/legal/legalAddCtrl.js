'use strict';
app.controller('legalAddCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope,
		$http, $location, logger, utilsService, $state,
		sharedProperties, $window, ngDialog, $interval,
		validationService, toaster, $controller, $injector) {
		
        $scope.isEdit = false;
		$scope.legal = {
				blNo: '', claimType: '', pol: '', pod: '', voyage: '', commodity: '',
				shipperId: '', shipperName: '', consigneeId: '', incidentDate: '',
				notifyParty: '', bookingParty: '', polAgent: '', podAgent: '',
				claimingcode:'', legalStage: 'Pre Litigation',
				currency: 'AED', containerList: [], documentList: [],
		}
		
        $scope.claimTypeList = []; $scope.portList = []; $scope.voyageList = [];
		$scope.vesselList = []; $scope.agentList = []; $scope.customerList = [];
		$scope.slotList = []; $scope.currencyList = []; $scope.files = [];
		$scope.legalFiles = [];
		// Item 14: Party Liable list now loaded from the new Party Liable Master
		$scope.partyLiableList = [];
		$http.get('api/partyLiable/dropdown').success(function(data) {
			$scope.partyLiableList = data || [];
		});

		// Item 10 (Option A, 2026-05-08): Insurance Policy dropdown
		$scope.insurancePolicyList = [];
		$http.get('app/legal/getInsurancePolicyList').success(function(data) {
			$scope.insurancePolicyList = data || [];
		});

		// Manager approval routing (2026-05-08)
		$scope.employeeList = [];
		$http.get('app/legal/getEmployeeList').success(function(data) {
			$scope.employeeList = data || [];
		});
		$scope.currentUserId = '';
		$http.get('app/legal/getCurrentUser').success(function(data) {
			$scope.currentUserId = (data && data.userId) ? data.userId : '';
		});
		// In Add mode, no claim exists yet — there's no approval state to act on
		// (this controller is only used for fresh creates), so canApproveClaim is always false.
		$scope.canApproveClaim = function() { return false; };
		
		$scope.tab4FileUpload = false;
		$scope.currentLegalClaimId = '';
		$scope.tempUpload = {
			documentType: '', fileName: '', uploadFileName: '', notes: '',
			files: [{filename: '', filepath: ''}],
		}
		
		var claimingcode = $location.search().claimingcode;
		$scope.legal.claimingcode = claimingcode;
		var blNoParam = $location.search().blNo;
		var containerNoParam = $location.search().containerNo; 

		$scope.viewdtl = false;

		if (claimingcode != null && claimingcode != '' && claimingcode != undefined) {
		    $scope.viewdtl = true;
		    $scope.legal.claimingcode = claimingcode;
		    
		    $http.post('app/legal/getBlDetailsfromcd?claimingcode=' + claimingcode).success(function(datas) {
		        if (datas.success) {
		            $scope.customerList = datas.customerList;
		            $scope.vesselList = datas.vesselList;
		            $scope.legal = datas.legalData;
		            $scope.legal.containerList = datas.containerList;
		            $scope.legal.blNo = datas.legalData.blNo;
		            setTimeout(function () {
		                 $('#blno').selectivity('value', datas.legalData.blNo); 
		            }, 200);
		        } else {
		            resetLegalData();
		            logger.logError("Fail to fetch data !");
		        }
		    });
		} else if (blNoParam != null && blNoParam != '' && blNoParam != undefined) {
		    $scope.viewdtl = true;
		    $scope.legal.blNo = blNoParam;

		    $http.post('app/legal/getDetailsByBlNo?blNo=' + blNoParam + '&containerNo=' + containerNoParam).success(function(datas) {
		        if (datas.success) {
		            $scope.customerList = datas.customerList;
		            $scope.vesselList = datas.vesselList;
		            $scope.legal = datas.legalData;
		            $scope.legal.containerList = datas.containerList;
		            setTimeout(function () {
		                 $('#blno').selectivity('value', datas.legalData.blNo); 
		            }, 200);
		        } else {
		            logger.logError("Fail to fetch data for selected containers!");
		        }
		    });
		} else {
		    resetLegalData();
		}

		function resetLegalData() {
		    $scope.vesselList = []; $scope.voyageList = []; $scope.customerList = [];
		    $scope.legal = {
		        blNo: '', claimType: '', pol: '', pod: '', voyage: '', commodity: '', 
		        shipperId: '', shipperName: '', consigneeId: '', incidentDate: '', 
		        notifyParty: '', bookingParty: '', polAgent: '', podAgent: '', 
		        claimingcode: '', legalStage: 'Pre Litigation',
		        currency: 'AED', containerList: [], documentList: [],
		    };
		}
		
		$http.post('app/legal/getlegalStageList').success(function(data) {
			$scope.legalStageList = data;
			// Item D: resolve workflow stage codes by name so the JSP can show/hide
			// the Payout block and Generate Receipt button against a stable id rather
			// than a hardcoded code.
			angular.forEach(data, function(s) {
				if (s.text === 'Request to Close') $scope.requestToCloseCode = s.id;
				if (s.text === 'Closed')           $scope.closedCode          = s.id;
			});
		});
        
		$scope.documentTypeList = [
			{id: 'Survey Report', text: 'Survey Report'}, {id: 'Invoice', text: 'Invoice'},
			{id: 'Legal Notice', text: 'Legal Notice'}, {id: 'Court Filing', text: 'Court Filing'},
		]
		
		// get port List
		$http.post('app/ratequotation/getOriginDestination').success(function(data) {
			$scope.portList = data;			        		
		});
		
		// get consignee List
		$http.get('api/outWard/getConsignee').success(function(data) {
  	   		$scope.consigneeList = data;
  	   	});
		
		// get Agent List
		$http.get('app/ratequotation/agentList').success(function(datas) {
			  $scope.agentList = datas;
		});
		
		// claim type list
		$http.post('app/legal/claimTypeDropDown').success(function(data) {
			$scope.claimTypeList = data;			        		
		});
		
		// slot list
		$http.get('api/slotPurchase/feederOperatorList').success(function(data) {
    $scope.slotList = data;
});

$http.get('app/commonUtility/getPortList').success(function(data) {
    $scope.portList = data.commonUtilityBean || data.lCommonUtilityBean || data;
});

$http.get('app/commonUtility/getAgentList').success(function(data) {
    $scope.agentList = data.commonUtilityBean || data.lCommonUtilityBean || data;
});

$http.get('app/commonUtility/getVesselList').success(function(data) {
    $scope.vesselList = data.commonUtilityBean || data.lCommonUtilityBean || data;
});

$scope.$watch('legal.vessel', function(newValue, oldValue) {
    if (newValue != null && newValue != undefined && newValue != '') {
        
        $http.post('app/commonUtility/getVoyageListByVessel', newValue).success(function(data) {
            $scope.voyageList = data.commonUtilityBean || data.lCommonUtilityBean || data;
        });
    } else {
        $scope.voyageList = [];
    }
});

$http.get('app/commonUtility/getCustomerList').success(function(data) {
    $scope.consigneeList = data.commonUtilityBean || data.lCommonUtilityBean || data;
    $scope.customerList = data.commonUtilityBean || data.lCommonUtilityBean || data;
});

$http.get('api/slotPurchase/feederOperatorList').success(function(data) {
    $scope.slotList = data;
});

		// get currency list
		$http.get('app/legal/getCurrencyList').success(function(data) {
		    $scope.currencyList = data;
		});
		
		$('#blno').selectivity({
			ajax: {
				url: 'app/legal/getBlList',
				dataType: 'json',
				minimumInputLength: 4,
				quietMillis: 250,
				params: function(term, offset) {
					return { blno: term, page: 1 + Math.floor(offset / 30) };
				},
				processItem: function(item) {
					return { id: item.id, text: item.text };
				},
				results: function(data, offset) {
					return { results: data, more: (offset + data.length > data.total_count) };
				}
			},
			allowClear: true, placeholder: ' ', showSearchInputInDropdown: false,
			templates: {
				resultItem: function(item) {
					return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
				}
			}
		});
		
		$('#blno').on('change', function() {
		    var val = $(this).selectivity('value');
		    $scope.legal.blNo = val;
		    $scope.$apply(); 
		});
		
		// get bl details
		$scope.$watch('legal.blNo', function(newValue, oldValue) {
		    if ($scope.legal.blNo) {
		        if (!blNoParam && !$location.search().claimingcode) { 
		            if (newValue != oldValue) {
		                $http.post('app/legal/getBlDetails', $scope.legal).success(function(datas) {
		                    if (datas.success) {
		                        $scope.customerList = datas.customerList;
		                        $scope.vesselList = datas.vesselList;
		                        $scope.legal = datas.legalData;
		                        $scope.legal.voyage = '';
		                    } else {
		                        resetLegalData();
		                        logger.logError("Fail to fetch data !");
		                    }
		                });
		            }
		        }
		    }
		});
		
		// Bug fix 2026-05-08: removed the duplicate vessel watcher that called
		// app/legal/getVoyageDropDown?blNo=... — it was racing the watcher above
		// (line ~144 -> getVoyageListByVessel) and, because BL was removed
		// from the form, it returned nothing and overwrote voyageList with [].
		// The first watcher loads the voyage list correctly from vessel alone.
		
		// Claim Type Drop Down List
		$http.get('app/legalProcess/claimTypeDropDown?blNo=' + $scope.legal.blNo).success(function(datas) {
			if(datas) {
				if($location.search().claimingcode==null || $location.search().claimingcode==''  || $location.search().claimingcode==undefined) {
				    $scope.legal = datas;
				}
			}
		});
		
		$scope.$watch('legal.voyage', function(newValue, oldValue) {
		    if ($scope.legal.voyage) {
		        if (!blNoParam && !claimingcode) {
		            if (newValue != oldValue) {
		                $http.post('app/legal/getDetails', $scope.legal).success(function(datas) {
		                    if (datas.success) {
		                        $scope.legal.containerList = datas.containerList;
		                    } else {
		                        $scope.voyageList = [];
		                        $scope.legal.voyage = '';
		                    } 
		                });
		            }
		        }
		    }
		});
		
		$scope.removeContainerRow = function() {
			let tempContainerDtlList = [];
			for(let i=0;i<$scope.legal.containerList.length;i++) {
				if(!$scope.legal.containerList[i].select) {
					tempContainerDtlList.push($scope.legal.containerList[i]);
				}
			}
			$scope.legal.containerList = tempContainerDtlList;
		}

		// Item 12: add an empty row so the user can manually key in a container
		$scope.addContainerRow = function() {
			if(!$scope.legal.containerList) $scope.legal.containerList = [];
			$scope.legal.containerList.push({
				select: false, containerNo: '', containerType: '', cargoDescription: '',
				slotOperator: '', currentStatus: '', accruedCost: 0, accruedCostbc: 0,
			});
		}

		// Item 12: when the user types a container number and tabs away, try to
		// auto-fill container type and owner type (OWN/SOC) from existing system data.
		$scope.lookupContainer = function(trIndex) {
			var row = $scope.legal.containerList[trIndex];
			if(!row || !row.containerNo) return;
			$http.get('app/legal/getContainerInfo?containerNo=' + encodeURIComponent(row.containerNo))
				.success(function(data) {
					if(data && data.success) {
						if(!row.containerType) row.containerType = data.containerType || '';
						// ownerType is OWN / SOC — surface it on the row so the user can see who owns the box
						row.ownerType = data.ownerType || '';
					}
				});
		}
		
		$scope.cancel = function() {
			$state.go('app.master.legal.list');
		}
		
		$scope.$watch('legal.currency', function(newValue, oldValue) {
			if(newValue) {
				if(claimingcode==null || claimingcode==''  || claimingcode==undefined) {
				$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
		            if (data.success) {
		                $scope.legal.exchangeRate = data.exchangeRate;
		                $scope.legal.oldExchangeRate = data.exchangeRate;
		                $scope.legal.fromCurrency = data.fromCurrency;
		                $scope.legal.toCurrency = data.toCurrency;
		                $scope.legal.policyDeductableAmount = Number(($scope.legal.policyDeductableAmountBcAmount * $scope.legal.exchangeRate).toFixed(3));
		                $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));
		            } else {
		            	$scope.legal.policyDeductableAmount = 0;
		                $scope.legal.exchangeRate = '';
		            }
		        }).error(function(data) {});
			    }
			}
		});
		
		$scope.$watch('legal.exchangeRate', function(newValue, oldValue) {
				if(!($scope.legal.exchangeRate >= $scope.legal.fromCurrency && $scope.legal.exchangeRate <= $scope.legal.toCurrency) && $scope.legal.fromCurrency && $scope.legal.toCurrency) {
					logger.logError('Exchange Rate is between (' + $scope.legal.fromCurrency + ' & ' + $scope.legal.toCurrency + ')');
					$scope.legal.exchangeRate = $scope.legal.oldExchangeRate;
				} else {
	                $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));
				}
		});
		
		$scope.changeLcAmount = function() {
			$scope.legal.claimedAmount = Number(($scope.legal.claimedAmountUsd * $scope.legal.exchangeRate).toFixed(3));
			$scope.evaluateDeductibleRule();
		}
		$scope.changeUsdAmount = function() {
            $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));
			$scope.evaluateDeductibleRule();
		}

		// Item 10 (Option A, 2026-05-08): when both Insurance Policy and Claim Type are
		// chosen, look up the matching deductible (USD) from insurance_master_dtl and
		// flow it into the form (BcAmount = USD; LCAmount = BcAmount × exchangeRate).
		$scope.fetchPolicyDeductible = function() {
			if (!$scope.legal.insurancePolicyNo || !$scope.legal.claimType) return;
			$http.get('app/legal/getDeductibleByPolicyAndClaim'
					+ '?policyNumber=' + encodeURIComponent($scope.legal.insurancePolicyNo)
					+ '&claimType='    + encodeURIComponent($scope.legal.claimType))
				.success(function(deductibleUsd) {
					var usd = Number(deductibleUsd) || 0;
					$scope.legal.policyDeductableAmountBcAmount = usd;
					var rate = Number($scope.legal.exchangeRate) || 1;
					$scope.legal.policyDeductableAmount = Number((usd * rate).toFixed(3));
					if ($scope.evaluateDeductibleRule) $scope.evaluateDeductibleRule();
				});
		};
		$scope.$watch('legal.insurancePolicyNo', function() { $scope.fetchPolicyDeductible(); });
		$scope.$watch('legal.claimType',         function() { $scope.fetchPolicyDeductible(); });

		// Item D: Generate Receipt — redirect to Cash Bank Receipt with the claim
		// pre-filled.  When deductible > claim value (Item 11 "Not Applicable"
		// case) the company is paying out, so route to Cash Bank Payment instead.
		// The target finance controllers should read these query params on init —
		// follow-up: wire prefill in cashBankReceiptAddCtrl / cashBankPaymentCtrl.
		$scope.generateReceipt = function() {
			var params = {
				fromClaim:   $scope.legal.claimCode,
				party:       $scope.legal.consigneeId,
				amount:      $scope.legal.payout || $scope.legal.expectedPayOut,
				currency:    $scope.legal.currency,
				exchangeRate: $scope.legal.exchangeRate,
				claimRef:    $scope.legal.claimCode
			};
			if ($scope.legal.notApplicable) {
				$state.go('app.finance.transaction.cashbankpaymenthdr.add', params);
			} else {
				$state.go('app.finance.transaction.cashbankreceipt-add', params);
			}
		}

		// Item 11: when deductible >= claim value, mark the claim as "Not Applicable" — the
		// insurer pays nothing and the company bears the full cost. We zero the expected payout
		// so users can see at a glance that nothing is recoverable.
		$scope.evaluateDeductibleRule = function() {
			var deduct = Number($scope.legal.policyDeductableAmount) || 0;
			var claim  = Number($scope.legal.claimedAmount) || 0;
			if (deduct > 0 && claim > 0 && deduct > claim) {
				$scope.legal.notApplicable = true;
				$scope.legal.expectedPayOut = 0;
			} else {
				$scope.legal.notApplicable = false;
			}
		}
		// Re-evaluate whenever any of the inputs to the rule change
		$scope.$watch('legal.policyDeductableAmount', function() { $scope.evaluateDeductibleRule(); });
		$scope.$watch('legal.claimedAmount',          function() { $scope.evaluateDeductibleRule(); });
		
		$scope.addNewDocument = function() {
			$scope.tab4FileUpload = true;
			$scope.tempUpload = { documentType: '', fileName: '', notes: '', uploadFileName: '', isNew : true }
		}
		
		// tab functionality
		$scope.currentTab = 1;
		$scope.changeTab = function(tab) {
			$scope.currentTab = tab;
		}
		
		$scope.addDocument = function() {
			if(!$scope.tempUpload.documentType) return logger.logError("Please Select the Document Type !...");
			if(!$scope.files[0]) return logger.logError("Please Select the File !...");
			if(!$scope.tempUpload.notes) return logger.logError("Please Enter Notes !...");
			
			if(!$scope.legal.documentList) $scope.legal.documentList = [];
			$scope.legal.documentList.push($scope.tempUpload);
			$scope.tab4FileUpload = false;
			$scope.legalFiles.push($scope.files[0]);
		}
		
		$scope.cancelDocument = function() { $scope.tab4FileUpload = false; }

		$scope.uploadFile = function(fileList) {
			$scope.files = [];
		    if (!fileList || fileList.length === 0) return logger.logError("Please Choose or Drop a file");
		    
		    angular.forEach(fileList, function(file) {
		        var exist = $filter('filter')($scope.tempUpload.files, { filename: file.name }, true);
		        $scope.files.push(file);
		        if(!$scope.tempUpload.files) $scope.tempUpload.files = [];
		        $scope.tempUpload.files.push({ filename: file.name, filepath: "" });
		        $scope.tempUpload.uploadFileName = file.name.toString();
		    });
		};
		
		$scope.validationCheck = function() {
			let tempData = $scope.legal;
			let flag = true;

			// Points 1, 3, 5, 6: BL No / POD / Shipper / Booking Party / POL Agent removed from the form
			if(!tempData.vessel) { flag = false; return logger.logError("Please Select Vessel !"); }
			if(!tempData.voyage) { flag = false; return logger.logError("Please Select Voyage !"); }
			if(!tempData.claimType) { flag = false; return logger.logError("Please Select Claim Type !"); }
			if(!tempData.pol) { flag = false; logger.logError("Port is required !"); }
			if(!tempData.consigneeId) { flag = false; logger.logError("Customer is required !"); }
			if(!tempData.podAgent) { flag = false; logger.logError("Destination Port Agent is required !"); }
			if(!tempData.currency) { flag = false; logger.logError("Please Select Currency !"); }
			if(!tempData.incidentDate) { flag = false; logger.logError("Incident Date is required !"); }
			if(!tempData.legalStage) { flag = false; logger.logError("Legal Stage is required !"); }
			if(!tempData.partyLiable) { flag = false; logger.logError("Party Liable is required !"); }

			// Container Details only required when claim is a container claim
			if(tempData.claimType == 'Container Claim' && (!tempData.containerList || tempData.containerList.length == 0)) {
				flag = false;
				logger.logError("Container Details is required !");
			}
			return flag;
		}
		
		$scope.save = function() {
		   if(!$scope.validationCheck()) return;

		   // Manager approval routing: when the user submits with stage = "Request to Close",
		   // the approver is mandatory and we tag the claim as PENDING so it shows up
		   // in the approver's list with Approve/Reject buttons.
		   if ($scope.legal.legalStage == $scope.requestToCloseCode) {
			   if (!$scope.legal.payout) { return logger.logError("Please enter the Payout amount."); }
			   if (!$scope.legal.approverId) { return logger.logError("Please choose who to send for approval."); }
			   $scope.legal.approvalStatus = 'PENDING';
		   }

			$scope.legal.claimingcode = claimingcode;
	       var fd = new FormData();
	       angular.forEach($scope.legalFiles, function(file) {
	           fd.append("files", file);
	       });

	       fd.append("data", JSON.stringify($scope.legal));

	       $http.post("app/legal/save", fd, {
	           transformRequest: angular.identity,
	           headers: { 'Content-Type': undefined }
	       }).then(function success(response) {
	    	   if(response.data.success) {
				   logger.logSuccess("Saved successfully !");
				   $state.go('app.master.legal.list');
	    	   } else {
	    		   logger.logError(response.data.message ? response.data.message : "Unable to Save !");
	    	   }
	       }, function error(err) {
	    	   logger.logError("Error in Save !");
	       });
		}
});

// -------------------------------------------------------------------------
// Container Details Table Controller
// -------------------------------------------------------------------------

app.controller('legalContainerDetailsTableCtrl', function($scope, $http, $filter, logger,$stateParams,ngDialog, $rootScope) {
	
    $scope.$watch('legal.containerList[trIndex].accruedCost', function(newValue, oldValue) {
        if (newValue !== undefined && newValue !== null) {
            var row = $scope.legal.containerList[$scope.$index];
            var globalExRate = parseFloat($scope.legal.exchangeRate);

            if (globalExRate && globalExRate > 0) {
                row.accruedCostbc = Number((newValue / globalExRate).toFixed(3));
            } else {
                row.accruedCostbc = 0;
            }
        }
    });

    $scope.$watch('legal.exchangeRate', function(newValue, oldValue) {
    	if(!($scope.legal.exchangeRate >= $scope.legal.fromCurrency && $scope.legal.exchangeRate <= $scope.legal.toCurrency) && $scope.legal.fromCurrency && $scope.legal.toCurrency) {
			logger.logError('Exchange Rate is between (' + $scope.legal.fromCurrency + ' & ' + $scope.legal.toCurrency + ')');
			$scope.legal.exchangeRate = $scope.legal.oldExchangeRate;
			return;
		} else {
            $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));
		}
        if (newValue && parseFloat(newValue) > 0) {
            angular.forEach($scope.legal.containerList, function(row) {
                if (row.accruedCost) {
                    row.accruedCostbc = Number((row.accruedCost / parseFloat(newValue)).toFixed(3));
                }
            });
        }
    });

	$scope.$watch('legal.containerList[trIndex].currency', function(newValue, oldValue) {
		var claimingcode = $location.search().claimingcode;
		if(claimingcode==null || claimingcode==''  || claimingcode==undefined) {
		$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
            if (data.success) {
                $scope.legal.containerList[$scope.$index].exchangeRate = data.exchangeRate;
                $scope.legal.containerList[$scope.$index].fromCurrency = data.fromCurrency;
                $scope.legal.containerList[$scope.$index].toCurrency = data.toCurrency;
            } else {
                $scope.legal.containerList[$scope.$index].exchangeRate = '';
            }
        }).error(function(data) {});
	    }
	});
	
	$scope.calculateDaysDifference = function(startDate, endDate) {
		var startparts = startDate.split("/");
		var endparts = endDate.split("/");
		var start = new Date(startparts[2], startparts[1] - 1, startparts[0]);
		var end = new Date(endparts[2], endparts[1] - 1, endparts[0]);
		var diffInMs = end - start;  
		return Math.ceil(diffInMs / (1000 * 60 * 60 * 24));
	}
	
	$scope.$watch('legal.containerList[trIndex].accruedCostbc', function(newValue, oldValue) {
		// Item 10 (Option A, 2026-05-08): when the user has chosen an Insurance Policy,
		// the Policy Deductible Amount is driven by insurance_master_dtl, NOT by the sum
		// of container accrued costs.  In that case skip the legacy aggregation so we
		// don't clobber the value the policy-watcher just set.
		if ($scope.legal && $scope.legal.insurancePolicyNo) return;

		let temp = 0;
		if($scope.legal.containerList[$scope.$index].accruedCostbc) {
			for(let i=0;i<$scope.legal.containerList.length;i++) {
				temp += $scope.legal.containerList[i].accruedCostbc ? $scope.legal.containerList[i].accruedCostbc : 0;
			}
			$scope.legal.policyDeductableAmountBcAmount = temp;

			var claimingcode = $location.search().claimingcode;
			if($scope.legal.currency) {
				$scope.legal.policyDeductableAmount = Number(($scope.legal.policyDeductableAmountBcAmount * $scope.legal.exchangeRate).toFixed(3));
			}if(claimingcode==null || claimingcode==''  || claimingcode==undefined) {
				$scope.legal.policyDeductableAmount = Number(($scope.legal.policyDeductableAmountBcAmount * $scope.legal.exchangeRate).toFixed(3));
			}
		}
	});
});

// -------------------------------------------------------------------------
// Edit Controller
// -------------------------------------------------------------------------

app.controller('legalEditCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope,
			$http, $location, logger, utilsService, $state,
			sharedProperties, $window, ngDialog, $interval,
			validationService, toaster, $controller, $injector) {
			
			$scope.isEdit = true;
			$scope.legal = {
					claimCode: '', blNo: '', claimType: '', pol: '', pod: '',
					voyage: '', commodity: '', shipperId: '', shipperName: '',
					consigneeId: '', incidentDate: '', notifyParty: '', bookingParty: '',
					polAgent: '', podAgent: '',
					containerList: [], documentList: [], followUpList: [],
			}
			$scope.claimTypeList = []; $scope.portList = []; $scope.voyageList = [];
			$scope.vesselList = []; $scope.agentList = []; $scope.customerList = [];
			$scope.slotList = []; $scope.currencyList = []; $scope.files = [];
			$scope.legalFiles = []; $scope.userList = [];

			$scope.currentLegalClaimId = '';

			// Item 14: Party Liable list now loaded from the new Party Liable Master
			$scope.partyLiableList = [];
			$http.get('api/partyLiable/dropdown').success(function(data) {
				$scope.partyLiableList = data || [];
			});

			// Item 10 (Option A, 2026-05-08): Insurance Policy dropdown
			$scope.insurancePolicyList = [];
			$http.get('app/legal/getInsurancePolicyList').success(function(data) {
				$scope.insurancePolicyList = data || [];
			});

			// Manager approval routing (2026-05-08)
			$scope.employeeList = [];
			$http.get('app/legal/getEmployeeList').success(function(data) {
				$scope.employeeList = data || [];
			});
			$scope.currentUserId = '';
			$http.get('app/legal/getCurrentUser').success(function(data) {
				$scope.currentUserId = (data && data.userId) ? data.userId : '';
			});

			// Approve/Reject buttons render only when this user is the assigned approver
			// AND the claim is currently PENDING. Backend re-checks both on every action.
			$scope.canApproveClaim = function() {
				return !!$scope.legal
					&& $scope.legal.approvalStatus === 'PENDING'
					&& !!$scope.currentUserId
					&& $scope.legal.approverId === $scope.currentUserId;
			};

			$scope.approveClaim = function() {
				if (!$scope.canApproveClaim()) return;
				if (!confirm('Approve this claim and close it?')) return;
				var remarks = prompt('Approval remarks (optional):', '') || '';
				var fd = new FormData();
				fd.append('claimCode', $scope.legal.claimCode);
				fd.append('remarks', remarks);
				$http.post('app/legal/approveClaim', fd, {
					transformRequest: angular.identity,
					headers: { 'Content-Type': undefined }
				}).then(function (resp) {
					if (resp.data && resp.data.success) {
						logger.logSuccess(resp.data.message || 'Claim approved.');
						$state.reload();
					} else {
						logger.logError(resp.data && resp.data.message ? resp.data.message : 'Approval failed.');
					}
				}, function () {
					logger.logError('Server error during approval.');
				});
			};

			$scope.rejectClaim = function() {
				if (!$scope.canApproveClaim()) return;
				var remarks = prompt('Reject reason (required):', '');
				if (!remarks) { logger.logError('Reject reason is required.'); return; }
				var fd = new FormData();
				fd.append('claimCode', $scope.legal.claimCode);
				fd.append('remarks', remarks);
				$http.post('app/legal/rejectClaim', fd, {
					transformRequest: angular.identity,
					headers: { 'Content-Type': undefined }
				}).then(function (resp) {
					if (resp.data && resp.data.success) {
						logger.logSuccess(resp.data.message || 'Claim rejected.');
						$state.reload();
					} else {
						logger.logError(resp.data && resp.data.message ? resp.data.message : 'Reject failed.');
					}
				}, function () {
					logger.logError('Server error during reject.');
				});
			};
			
			$http.post('app/legal/getlegalStageList').success(function(data) {
				$scope.legalStageList = data;
				// Item D: resolve workflow stage codes by name
				angular.forEach(data, function(s) {
					if (s.text === 'Request to Close') $scope.requestToCloseCode = s.id;
					if (s.text === 'Closed')           $scope.closedCode          = s.id;
				});
			});

			// Tracking tab (2026-07-27): one node per Legal Stage master row (in flow order),
			// green + dated once legal.stageLogList shows the claim reached it. legal.stageLogList
			// itself comes back embedded on the edit() response (see LegalDaoImpl.edit()).
			$scope.getStageTrack = function() {
				if (!$scope.legalStageList || !$scope.legal) return [];
				var logByCode = {};
				angular.forEach($scope.legal.stageLogList || [], function(log) {
					// keep the earliest time the claim reached this stage
					if (!logByCode[log.stageCode]) logByCode[log.stageCode] = log;
				});
				return $scope.legalStageList.map(function(stage) {
					var log = logByCode[stage.id];
					return {
						stageCode: stage.id,
						stageName: stage.text,
						reached: !!log,
						current: stage.id === $scope.legal.legalStage,
						changedBy: log ? log.changedBy : null,
						changedDate: log ? log.changedDate : null,
						remarks: log ? log.remarks : null
					};
				});
			};
			
			$scope.tab4FileUpload = false;
			
			$scope.tempUpload = {
				documentType: '', fileName: '', uploadFileName: '', notes: '',
				files: [{filename: '', filepath: ''}],
			}
			
			$scope.documentTypeList = [
				{id: 'Survey Report', text: 'Survey Report'}, {id: 'Invoice', text: 'Invoice'},
				{id: 'Legal Notice', text: 'Legal Notice'}, {id: 'Court Filing', text: 'Court Filing'},
			]
			
			// APIs
			$http.post('app/ratequotation/getOriginDestination').success(function(data) { $scope.portList = data; });
			$http.get('api/outWard/getConsignee').success(function(data) { $scope.consigneeList = data; });
			$http.get('app/ratequotation/agentList').success(function(datas) { $scope.agentList = datas; });
			$http.post('app/legal/claimTypeDropDown').success(function(data) { $scope.claimTypeList = data; });
			$http.post('api/slotPurchase/feederOperatorList').success(function(data) { $scope.slotList = data; });
			$http.get('app/legal/getCurrencyList').success(function(data) { $scope.currencyList = data; });
			$http.get('app/commonUtility/getVesselList').success(function(data) { $scope.vesselList = data; });
			$http.get('app/usermaster/usercompanymodulelist').success(function(datas) { $scope.userList = datas.lUserMasterBean; });
			$http.get('app/ratequotation/getshipConsigneeList').success(function(data1) { $scope.customerList = data1; });
			
			$scope.$watch('legal.vessel', function(newValue, oldValue) {
				if (newValue != null && newValue != undefined && newValue != '') {
					  $http.post('app/commonUtility/getVoyageListByVessel',newValue).success(function(data) {
							$scope.voyageList = data;
			    	  });
				}
			});
			
            // Marsa routing uses stateParams for URL variables defined in state
			$scope.legal.claimCode = $stateParams.legalClaimCode || $location.search().legalClaimCode;

			if($scope.legal.claimCode) {
				$http.post('app/legal/edit?legalClaimId=' + $scope.legal.claimCode).success(function(datas) {
					if(datas.success) {
						$scope.legal = datas.legalData;
					} else {
						logger.logError("Error in Fetching Data !...")
					}
				});
			}

			$scope.cancel = function() {
				$state.go('app.master.legal.list');
			}
			
			$scope.validationCheck = function() {
				let tempData = $scope.legal;
				let flag = true;

				// Points 1, 3, 5, 6: BL No / POD / Shipper / Booking Party / POL Agent removed from the form
				if(!tempData.vessel) { flag = false; return logger.logError("Please Select Vessel !"); }
				if(!tempData.voyage) { flag = false; return logger.logError("Please Select Voyage !"); }
				if(!tempData.claimType) { flag = false; return logger.logError("Please Select Claim Type !"); }
				if(!tempData.pol) { flag = false; logger.logError("Port is required !"); }
				if(!tempData.consigneeId) { flag = false; logger.logError("Customer is required !"); }
				if(!tempData.podAgent) { flag = false; logger.logError("Destination Port Agent is required !"); }
				if(!tempData.currency) { flag = false; logger.logError("Please Select Currency !"); }
				if(!tempData.incidentDate) { flag = false; logger.logError("Incident Date is required !"); }
				if(!tempData.legalStage) { flag = false; logger.logError("Legal Stage is required !"); }
				if(!tempData.partyLiable) { flag = false; logger.logError("Party Liable is required !"); }

				// Container Details only required when claim is a container claim
				if(tempData.claimType == 'Container Claim' && (!tempData.containerList || tempData.containerList.length == 0)) {
					flag = false;
					logger.logError("Container Details is required !");
				}
				return flag;
			}
			
			$scope.changeLcAmount = function() {
					$scope.legal.claimedAmount = Number(($scope.legal.claimedAmountUsd * $scope.legal.exchangeRate).toFixed(3));
					$scope.evaluateDeductibleRule();
			}
			$scope.changeUsdAmount = function() {
		        $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));
				$scope.evaluateDeductibleRule();
			}

			// Item 10 (Option A): when Insurance Policy or Claim Type changes,
			// look up the matching deductible from insurance_master_dtl.
			$scope.fetchPolicyDeductible = function() {
				if (!$scope.legal.insurancePolicyNo || !$scope.legal.claimType) return;
				$http.get('app/legal/getDeductibleByPolicyAndClaim'
						+ '?policyNumber=' + encodeURIComponent($scope.legal.insurancePolicyNo)
						+ '&claimType='    + encodeURIComponent($scope.legal.claimType))
					.success(function(deductibleUsd) {
						var usd = Number(deductibleUsd) || 0;
						$scope.legal.policyDeductableAmountBcAmount = usd;
						var rate = Number($scope.legal.exchangeRate) || 1;
						$scope.legal.policyDeductableAmount = Number((usd * rate).toFixed(3));
						if ($scope.evaluateDeductibleRule) $scope.evaluateDeductibleRule();
					});
			};
			$scope.$watch('legal.insurancePolicyNo', function() { $scope.fetchPolicyDeductible(); });
			$scope.$watch('legal.claimType',         function() { $scope.fetchPolicyDeductible(); });

			// Item D: Generate Receipt — redirect to Cash Bank Receipt or Payment.
			$scope.generateReceipt = function() {
				var params = {
					fromClaim:   $scope.legal.claimCode,
					party:       $scope.legal.consigneeId,
					amount:      $scope.legal.payout || $scope.legal.expectedPayOut,
					currency:    $scope.legal.currency,
					exchangeRate: $scope.legal.exchangeRate,
					claimRef:    $scope.legal.claimCode
				};
				if ($scope.legal.notApplicable) {
					$state.go('app.finance.transaction.cashbankpaymenthdr.add', params);
				} else {
					$state.go('app.finance.transaction.cashbankreceipt-add', params);
				}
			}

			// Item 11: deductible > claim value => Not Applicable
			$scope.evaluateDeductibleRule = function() {
				var deduct = Number($scope.legal.policyDeductableAmount) || 0;
				var claim  = Number($scope.legal.claimedAmount) || 0;
				if (deduct > 0 && claim > 0 && deduct > claim) {
					$scope.legal.notApplicable = true;
					$scope.legal.expectedPayOut = 0;
				} else {
					$scope.legal.notApplicable = false;
				}
			}
			$scope.$watch('legal.policyDeductableAmount', function() { $scope.evaluateDeductibleRule(); });
			$scope.$watch('legal.claimedAmount',          function() { $scope.evaluateDeductibleRule(); });
			
			$scope.update = function() {
				if(!$scope.validationCheck()) {
					   return;
			    }

				// Manager approval routing: when stage = Request to Close, payout + approver
				// are mandatory and we (re-)tag the claim as PENDING. After a rejection, this
				// is what re-submits the claim to the approver.
				if ($scope.legal.legalStage == $scope.requestToCloseCode) {
					if (!$scope.legal.payout) { return logger.logError("Please enter the Payout amount."); }
					if (!$scope.legal.approverId) { return logger.logError("Please choose who to send for approval."); }
					$scope.legal.approvalStatus = 'PENDING';
				}

				$scope.legal.claimCode = $stateParams.legalClaimCode || $location.search().legalClaimCode;
				var fd = new FormData();

				angular.forEach($scope.legalFiles, function(file) {
					fd.append("files", file);
				});

				fd.append("data", JSON.stringify($scope.legal));

				$http.post("app/legal/update", fd, {
					transformRequest: angular.identity,
					headers: { 'Content-Type': undefined }
				}).then(function success(response) {
					if(response.data.success) {
						logger.logSuccess("Updated successfully !");
						$state.go('app.master.legal.list');
					} else {
						logger.logError(response.data.message ? response.data.message : "Unable to Update !");
					}
				}, function error(err) {
					logger.logError("Error in Update !");
				});
			}
			
			$scope.$watch('legal.currency', function(newValue, oldValue) {
				if(newValue) {
					if($scope.legal.claimCode==null || $scope.legal.claimCode==''  || $scope.legal.claimCode==undefined) {
					$http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
			            if (data.success) {
			                $scope.legal.exchangeRate = data.exchangeRate;
			                $scope.legal.fromCurrency = data.fromCurrency;
			                $scope.legal.toCurrency = data.toCurrency;
			                $scope.legal.oldExchangeRate = data.exchangeRate;
			                $scope.legal.policyDeductableAmount = Number(($scope.legal.policyDeductableAmountBcAmount * $scope.legal.exchangeRate).toFixed(3));
			                $scope.legal.claimedAmountUsd = Number(($scope.legal.claimedAmount / $scope.legal.exchangeRate).toFixed(3));

			            } else {
			            	$scope.legal.policyDeductableAmount = 0;
			                $scope.legal.exchangeRate = '';
			            }
			        }).error(function(data) {});
				    }
				}
			});
			
			$scope.downloadBundle = function() {
				$scope.legal.claimCode = $stateParams.legalClaimCode || $location.search().legalClaimCode;
				$scope.currentLegalClaimId = $scope.legal.claimCode;
				$http.post('app/legal/zipCovert?legalClaimId=' + $scope.legal.claimCode).success(function(datas) {
					if(datas.success) {
						$("#ExportZipFile").bind('click', function() { });
	                    $('#ExportZipFile').simulateClick('click');
	                    logger.logSuccess("Exported successfully!");
					} else {
						logger.logError("Error in Converting Zip File !...")
					}
				});
			}
			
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
			
			// tab functionality
			$scope.currentTab = 1;
			$scope.changeTab = function(tab) {
				$scope.currentTab = tab;
			}
			
			$scope.addNewDocument = function() {
				$scope.tab4FileUpload = true;
				$scope.tempUpload = {
						documentType: '', fileName: '', notes: '', uploadFileName: '', isNew : true,
				}
			}

			$scope.addFollowUp = function() {
				if(!$scope.legal.followUpList) $scope.legal.followUpList = [];
				$scope.legal.followUpList.push({
					id: 0, followUpDate: '', remarks: '', followedBy: '', nextAction: '', exposureAmount: '',
				})
			}
			
			$scope.addDocument = function() {
				if(!$scope.tempUpload.documentType) return logger.logError("Please Select the Document Type !...");
				if(!$scope.files[0]) return logger.logError("Please Select the File !...");
				if(!$scope.tempUpload.notes) return logger.logError("Please Enter Notes !...");
				
				if(!$scope.legal.documentList) $scope.legal.documentList = [];
				$scope.legal.documentList.push($scope.tempUpload);
				$scope.tab4FileUpload = false;
				$scope.legalFiles.push($scope.files[0]);
			}
			
			$scope.cancelDocument = function() {
				$scope.tab4FileUpload = false;
			}

			$scope.uploadFile = function(fileList) {
				$scope.files = [];
			    if (!fileList || fileList.length === 0) return logger.logError("Please Choose or Drop a file");
			    
			    angular.forEach(fileList, function(file) {
			        var exist = $filter('filter')($scope.tempUpload.files, { filename: file.name }, true);
			        $scope.files.push(file);
			        if(!$scope.tempUpload.files) $scope.tempUpload.files = [];
			        $scope.tempUpload.files.push({ filename: file.name, filepath: "" });
			        $scope.tempUpload.uploadFileName = file.name.toString();
			    });
			};
});