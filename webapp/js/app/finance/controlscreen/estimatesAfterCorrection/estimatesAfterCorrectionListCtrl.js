'use strict';
app.controller('estimatesAfterCorrectionListCtrl', function ($scope, ngDialog, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $controller,$filter) {
	
	$scope.hideBreadcrumb=true;
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 200;
    $scope.updatedData = [];
	$scope.itemsByPage = 150;
    $scope.pageCounters = [ 5, 10, 20, 50, 100, 150, 200 ];
	$scope.itemsByPage = 150;
	$scope.loggedInUser = null;
	
	$scope.voyageList = [];
	$scope.portList = [];
	$scope.accountHeadList = [];
	
	$scope.allList = [];
	$scope.correctionList = [];
	
	$scope.selectedList = [];
	
	$scope.estimates = {
		jvDate: null,
		approveList: []
	};
	
	$scope.searchObj = {
		voyage: '',
		port: '',
		accountHead: '',
	};
	
	$scope.pendingStatus = false;
	$scope.approveStatus = false;
	
	$scope.isApproving = false;
	
	$http.post('app/dashboard/getUserObj').success(function(datas){
	    $scope.userId = datas.userId;
		$scope.loggedInUser = datas;
	});
	
	$http.get('app/commonUtility/getVoyageList').success(function(data) {
        $scope.voyageList = data;
    }).error(function(data) {
    });
	
	$http.get('app/purchaseinvoice/getAccountList').success(function(data) {
        $scope.accountHeadList = data;
    }).error(function(data) {
    });
	
	
	$scope.$watch('searchObj.voyage', function(newValue, oldValue) {
		
		if(!newValue) return;
		
		var url = 'app/commonUtility/getPortByVoyage?voyageId=' + newValue;
        $http.get(url).success(function(datas) {
        	$scope.portList = datas.voyagebasedportList;
		}).error(function(datas) {
		});
		
	});


	$scope.search = function () {
		$http.get('app/estimatesAfterCorrection/list?voyage=' + $scope.searchObj.voyage + '&port=' + $scope.searchObj.port + '&accountHead=' + $scope.searchObj.accountHead + '&limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount).success(function(data) {
			$scope.allList = data;
			$scope.correctionList = data;
		}).error(function(err) {
			console.log(err);
			logger.logError("Error while loading list");
		});
	};
	
	$scope.checkEntryAvailable = function() {
		
		var parts = $scope.searchObj.port.split('-');
		var searchPortSequence = parts[0];
		var searchPortCode = parts[1] ? parts[1] : '';
		
		return $scope.allList.some(function(item) {
		    return item.voyage.includes($scope.searchObj.voyage) && item.port === searchPortCode && item.portSequence == searchPortSequence;
		});
	};

	$scope.refreshVoyage = function () {
		
		if(!$scope.searchObj.voyage || !$scope.searchObj.port) {
			logger.logError("Please Select Voyage and Port!");
			return;
		}
		
		$http.get('app/estimatesAfterCorrection/getChargeDifference?voyage=' + $scope.searchObj.voyage + '&port=' + $scope.searchObj.port + '&accountHead=' + $scope.searchObj.accountHead).success(function(data) {
			
			if(data.success) {
				logger.logSuccess("Voyage Refreshed Successfully!");
				$scope.search();
			} else {
				logger.logError("Error while Refreshing!");
			}
			
		}).error(function(err) {
			console.log(err);
			logger.logError("Error while loading list");
		});
	};
	
	$scope.export = function() {
		$http.get('app/estimatesAfterCorrection/exportExcelReport?voyage=' + $scope.searchObj.voyage + '&port=' + $scope.searchObj.port + '&accountHead=' + $scope.searchObj.accountHead + '&limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount).success(function(data) {

			if (data.length > 0) {
				$("#BQExport").bind('click', function() {
				});
				$('#BQExport').simulateClick('click');
				logger.logSuccess("Exported successfully!");
			} else {
				logger.logError("Error Please Try Again");
			}

		}).error(function(err) {
			console.log(err);
			logger.logError("Error while loading list");
		});
		
	};
	
	
	$scope.reset = function() {
		location.reload()
	};
	
	$scope.search();
	
	$scope.approveEntries = function() {
		
		$http.post('app/estimatesAfterCorrection/approve', $scope.estimates).success(function(resp) {
			
			if(resp.success) {
				logger.logSuccess("Entries approved successfully");
				$scope.search();
				ngDialog.close();
				$scope.isApproving = false;
			}
			
		}).error(function(err) {
			console.log(err);
			logger.logError("Error while approving Entries");
			$scope.search();
			ngDialog.close();
			$scope.isApproving = false;
		});
		
	};
	
	$scope.deleteEntry = function(id, index) {
		
		ngDialog.openConfirm().then(function() {
	        var deleteUrl = `app/estimatesAfterCorrection/deleteEntry?id=${id}`;
	        $http({
	            method : 'post',
	            url : deleteUrl,
	            data : {},
	        }).success(function(data) {
	            if (data.success == true) {
	                var tableData = $scope.correctionList;
	                $scope.correctionList.splice(index, 1);
	                logger.logSuccess("deleted successfully");
	                $state.reload();
	            } else {
	                logger.logError("Error in deleting Employee!");
	            }
	        }).error(function(data) {
	            logger.logSuccess("Error in Delete!");
	        });
	    });
		
	}
	
	$scope.openPopup = function(bean) {
		
		$scope.selectedList = [];
		
		if(bean) {
			$scope.selectedList.push(bean);
		} else {
			$scope.selectedList = $filter("filter")($scope.correctionList, item => item.select == true);
		}
		 
        $('#approvebutton').attr('disabled', true);
           ngDialog.open({
           scope : $scope,
           template : 'approvePopup',
           controller : $controller('approvePopupCtrl', {
               $scope : $scope
           }),
           className : 'ngdialog-theme-plain',
           showClose : false,
           closeByDocument : false,
           closeByEscape : false,
           preCloseCallback : $scope.getList
       });
	   
	};
	
	$scope.filterList = function() {
	  if (($scope.pendingStatus && $scope.approveStatus) || (!$scope.pendingStatus && !$scope.approveStatus)) {
	    // Both selected or both unselected — show all
	    $scope.correctionList = angular.copy($scope.allList);
	  } else if ($scope.pendingStatus) {
	    // Only pending selected
	    $scope.correctionList = $filter('filter')($scope.allList, { status: 'PENDING' });
	  } else if ($scope.approveStatus) {
	    // Only approved selected
	    $scope.correctionList = $filter('filter')($scope.allList, { status: 'APPROVED' });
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
    
    $scope.printJournalVoucherDiv = function(journalNo){
        var url = 'app/journalVoucher/print?journalNo=' + journalNo;
        
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
     }

});

app.controller('approvePopupCtrl', function ($scope, $rootScope, sharedProperties,
	logger, $http, $filter, $location, $stateParams, validationService, toaster, $window, ngDialog, $timeout) {
		
	$timeout(function () {
		$('#estimate_approve_Date').datetimepicker({
			format: 'DD/MM/YYYY',
			pickTime: false
		});
	}, 500);

	$scope.confirm = async function () {
		
		$scope.isApproving = true;
		
		logger.clearNew();
		$scope.estimates.jvDate = $('#approvedDt').val();
		if ($scope.estimates.jvDate == '' || $scope.estimates.jvDate == null) {
			logger.logErrorNew("Please select date.");
			$scope.isApproving = false;
			return;
		}
		
		var res = $scope.estimates.jvDate.split("/");
		
		// CHECK FOR ACCOUNTING PERIOD CLOSE
		let accountPeriodNotClosed = await $http.get(`app/cashbankreceipt/getloggedcompany?closingDate=${$scope.estimates.jvDate}`);
		if(accountPeriodNotClosed.data) {
			logger.logErrorNew("Account close for year " + res[2]);
			$scope.isApproving = false;
			return;
		}
		
		// CHECK FOR PENDINGWPR AND SHIFTBOOKING
		const checkedVoyages = [];
		$scope.estimates.approveList = [];
		
		for(let bean of $scope.selectedList) {
			
			if(!checkedVoyages.includes(bean.voyage)) {
			
				let url1 = `app/weekReport/checkPendingWPRClosed?voyageId=${bean.voyage}`;
				let url2 = `app/portTariffDetails/checkShiftBooking`;
				
				const [resp1, resp2] = await Promise.all([
			      $http.get(url1),
			      $http.post(url2, bean)
			    ]);
				
				// CHECK FOR PENDING WPR
				console.log("RESPONSE1 => ", resp1.data, "RESPONSE1 => ", resp2.data.success);
				if(resp1.data == true && bean.difference >= 500) {
					logger.logErrorNew(`Pending WPR Closed for the voyage ${bean.voyage} . Amount greater than 500 USD is not allowed`);
					$scope.isApproving = false;
					return;
				}
				
				// CHECK FOR SHIFT BOOKING
				if(resp2.data.success == false) {
					logger.logErrorNew(`Can't Approve, Port sequence mismatch between Plan Voyage and loading summary.. for ${bean.voyage}`);
					$scope.isApproving = false;
					return;
				}
				
				checkedVoyages.push(bean.voyage);
			
			}
			
			$scope.estimates.approveList.push({
				port: bean.port,
				portSequence: bean.portSequence,
				voyageCode: bean.voyage,
				accountHeadCode: bean.accountHeadCode,
				bcAmount: bean.difference
			});
			
		}
		
		$scope.approveEntries();
		
	}
	
	$scope.closePopup = function () {
		ngDialog.close();
		$('#approvebutton').attr('disabled', false);
	}
	
});

