app.factory('AgentCorrectionService', function($http, $q, logger) {
    var agentCorrectionService = new Object();
	
	agentCorrectionService.hasFiles = function(frmData) {
		var filesArray = frmData.getAll("file");
		if (filesArray.length == 0) {
		   return false;
		}

		return true;
	};
	
    return agentCorrectionService;

});
app.controller('AgentCorrectionListController', function($scope, $filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, 
        utilsService, sharedProperties, $state) 
        {
    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

    $scope.isAdd = false;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.departmentList1 = [];
    
    $scope.claim = {
            agent:'',
            fromDate:'',
            toDate:'',
            isMdaNo : 'False',
            status:'Pending',
            isMdaNo : 'False',
            department:'',
            empnamesh:''
    }
 
    $http.get('app/agent/agentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.agentList = data;
         //   $scope.agentCorrection.agent = data[0].id;
        }

    });
    
     $http.get('app/agent/departmentList1').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList1 = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    
  //Excel Export  
    $scope.exportExcel = function(){
		logger.clearNew();
	/*if($scope.claim.fromDate == undefined || $scope.claim.fromDate == ''){
	logger.logErrorNew("Please Select From Date");
} else if($scope.claim.toDate == undefined || $scope.claim.toDate == ''){
	logger.logErrorNew("Please Select To Date");
}else{*/
         $http.post('app/agent/ExportExcel',$scope.claim).success(function(response) {

                    if(response){
                        debugger;
                        $("#bookingreport").bind('click', function() {
                        });
                        $('#bookingreport').simulateClick('click');
                        logger.logSuccess("Exported successfully!");
                    }else{
                        logger.logErrorNew("Failed to export");
                    }
                    
                }).error(function(response) {
                    logger.logError("Error Please Try Again");
                });
                /*}*/
        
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
    
       $scope.searchfilter = function(agent) {
		logger.clearNew();
      
      /*if($scope.claim.agent == undefined || $scope.claim.agent == ''){
	logger.logErrorNew("Please Select Agent!..");
} else {*/
        $http.post('app/agent/searchFilter', agent).success(function(data) {
            if (data != null) {
                debugger;

                $scope.rowCollection = data.soaCustomerList;
                $scope.useremail = data.userId;
                $scope.userId = data.empId;
                if(data.soaCustomerList.length > 0){
                $scope.claimEmp = data.soaCustomerList[0].claimEmplist;
                }

                console.log($scope.rowCollection);
                console.log($scope.useremail);
                angular.forEach($scope.rowCollection, function(value, key) {

                    if (value.status == 'Pending') {

                        if (value.level2Approval == 'Pending') {

                            if (value.level1Approval == 'Pending') {

                                value.status = value.status

                            } else {

                                value.status = value.level1Approval
                            }

                        } else {

                            $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                                // value.status = value.level2Approval + " by " +
                                // data.approverName
                                value.status = value.level2Approval

                            });

                        }

                    } else {

                        // value.status = value.status;

                        $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                            // value.status = value.status + " by " +
                            // data.approverName
                            value.status = value.status

                        });

                    }
                    if (value.mdaNo != null && value.mdaNo != "") {

                        $scope.claim.isMdaNo = 'True'

                    }

                });

            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        /*}*/

    };
    
 //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
    
    $scope.statusList1 = [
        {id: 'Rejected', text: 'Rejected'},
       {id: 'Pending', text: 'Pending'},
       {id: 'Approved', text: 'Approved'},
       {id: 'All', text: 'All'}
     ];
    
    
    $scope.monthList = [
                        {id: '1', text: 'Jan'},
                       {id: '2', text: 'Feb'},
                       {id: '3', text: 'Mar'},
                       {id: '4', text: 'Apr'},
                       {id: '5', text: 'May'},
                       {id: '6', text: 'Jun'},
                       {id: '7', text: 'July'},
                       {id: '8', text: 'Aug'},
                       {id: '9', text: 'Sep'},
                       {id: '10', text: 'Oct'},
                       {id: '11', text: 'Nov'},
                       {id: '12', text: 'Dec'},
                       
                       
                     ];
    $scope.claimEmp = "";
    $scope.isAgent = true;
    $http.get('app/agent/getlist').success(function(data) {
        if (data != null) {
            debugger;

            $scope.rowCollection = data.soaCustomerList;
            $scope.useremail = data.userId;
            $scope.userId = data.empId;
            if(data.soaCustomerList.length > 0){
            $scope.claimEmp = data.soaCustomerList[0].claimEmplist;
            }
            console.log($scope.rowCollection);
            console.log($scope.useremail);
            if (data.userAgent == 'True') {

                $scope.isAgent = false;
                angular.forEach($scope.rowCollection, function(value, key) {
                    if (value.level1Approval == 'Level One Approved') {
                        value.level1Approval = 'Pending'
                    }
                });

            }
            angular.forEach($scope.rowCollection, function(value, key) {

                if (value.status == 'Pending') {

                    if (value.level2Approval == 'Pending') {

                        if (value.level1Approval == 'Pending') {

                            value.status = value.status

                        } else {

                            value.status = value.level1Approval
                        }

                    } else {

                        $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                            // value.status = value.level2Approval + " by " +
                            // data.approverName
                            value.status = value.level2Approval

                        });

                    }

                } else {

                    // value.status = value.status;

                    $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                        // value.status = value.status + " by " +
                        // data.approverName
                        value.status = value.status

                    });

                }
                if (value.mdaNo != null && value.mdaNo != "") {

                    $scope.claim.isMdaNo = 'True'

                }

            });

        }

    });
	$scope.listSearchText = '';
	$scope.isBackupListStored = false;
	
	$scope.$watch('listSearchText', function(newValue, oldValue) {
		if(newValue == undefined || newValue == null || newValue == '') {
			$scope.rowCollection = $scope.backupList;
			$scope.isBackupListStored = false;
		}
	});
	
	$http.post('app/dashboard/getUserObj').success(function(datas){
	    $scope.userId = datas.userId;
	});

	$scope.filterSearchText = function() {
		if(!$scope.isBackupListStored) {
			$scope.backupList = $scope.rowCollection;
			$scope.isBackupListStored = true;
		}
		$http.get('app/agent/searchText?searchText=' + $scope.listSearchText).success(function(data) {
			$scope.rowCollection = data.soaCustomerList;
		}).error(function(err) {
			console.log("Error while fetching records");
		});
	};

    $scope.add = function() {
        debugger
        $location.path("/transaction/approvals/agentCorrection/Add");

    };

    $scope.editRow = function(agentCorrectionId) {
        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionEdit', {
            agentCorrectionId : agentCorrectionId,
        });
    };
    
    
    $scope.editRow1 = function(agentCorrectionId) {
        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionEditapprove', {
            agentCorrectionId : agentCorrectionId,
        });
    };

    $scope.view = function(agentCorrectionId) {
        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionView', {
            agentCorrectionId : agentCorrectionId,
        });

    };

    $scope.approveRow = function(agentCorrectionId) {

        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionApprove', {
            agentCorrectionId : agentCorrectionId,
        });
    };

    $scope.approvesecondRow = function(agentCorrectionId) {

        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionSecondApprove', {
            agentCorrectionId : agentCorrectionId,
        });
    };
    
    
    $scope.approveclaim = function(agentCorrectionId) {

        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionApproveClaim', {
            agentCorrectionId : agentCorrectionId,
        });
    };
    
    
    $scope.approve = function(agentCorrection) {
	
	logger.clearNew();

        var agentCorrectionId = agentCorrection.agentCorrectionId;

        if (agentCorrection.status == 'Level Two Approved') {

            if (agentCorrection.statusN == 'Pending') {

                $location.url('/transaction/approvals/agentCorrection/approve?agentCorrectionId=' + agentCorrectionId);
            } else {

                if (agentCorrection.statusN == 'Approved') {

                    logger.logErrorNew("Can't be approve Already Approved");

                } else {

                    logger.logErrorNew("Can't be approve claim Rejected");
                }

            }

        } else {

            logger.logErrorNew("Can't be approve Level Two Approval not completed");

        }

        //        
        // if(agentCorrection.level2Approval == 'Level Two Approved'){
        //            
        //           
        // }

    };

    $scope.statusList = [ {
        "id" : "O",
        "text" : "Open"
    }, {
        "id" : "N",
        "text" : "Not to be replied"
    }, {
        "id" : "C",
        "text" : "Closed"
    }, {
        "id" : "W",
        "text" : "Work In Progress"
    } ];
    
    $scope.Excelpath = function() {
        $state.go('app.finance.transaction.disbursementaccounting.agentCorrectionexcelpage');
    };
    
   // app.finance.transaction.disbursementaccounting.agentCorrectionexcelpage
    
  //Excel Export  
 
	  $scope.$watch('claim.department', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
         /*   $http.post('app/agent/userlist1?department='+newValue).success(function(datas) {        
                $scope.employeeList1 = datas.lUserMasterBean;        
            });*/
            
             $http.post('app/agent/userlist?department='+newValue+'&claimId='+"").success(function(datas) {        
                $scope.employeeList = datas.lUserMasterBean;        
            });
						
			// check if the department is same as prev department . If so, update the emplyee name automatically
        }
    });

});


app.controller('AgentCorrectionExcelController', function($scope, $filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) 
        {
    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();

    $scope.isAdd = false;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];

    $scope.claim = {
            agent:'',
            fromDate:'',
            toDate:'',
            isMdaNo : 'False',
            status:'Pending',
                month:''
    }

    $scope.cancel = function() {
        $location.path('/transaction/approvals/agentCorrection/List');
        // $state.go("app.finance.transaction.approvals.disputeCorrection");
    }

    $http.get('app/agent/agentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.agentList = data;
         //   $scope.agentCorrection.agent = data[0].id;
        }

    })
    
    
    $scope.statusList = [
        {id: 'Rejected', text: 'Rejected'},
       {id: 'Pending', text: 'Pending'},
       {id: 'Approved', text: 'Approved'},
       {id: 'All', text: 'All'}
     ];
    
    
    
    
    
    $scope.monthList = [
        {id: '1', text: 'Jan'},
       {id: '2', text: 'Feb'},
       {id: '3', text: 'Mar'},
       {id: '4', text: 'Apr'},
       {id: '5', text: 'May'},
       {id: '6', text: 'Jun'},
       {id: '7', text: 'July'},
       {id: '8', text: 'Aug'},
       {id: '9', text: 'Sep'},
       {id: '10', text: 'Oct'},
       {id: '11', text: 'Nov'},
       {id: '12', text: 'Dec'},
       
       
     ];
    
    

   // app.finance.transaction.disbursementaccounting.agentCorrectionexcelpage
    
  //Excel Export  
   $scope.exportExcel = function(){
	logger.clearNew();
        $http.post('app/agent/ExportExcel',$scope.claim).success(function(response) {

                   if(response){
                       debugger;
                       $("#bookingreport").bind('click', function() {
                       });
                       $('#bookingreport').simulateClick('click');
                       logger.logSuccess("Exported successfully!");
                   }else{
                       logger.logErrorNew("Failed to export");
                   }
                   
               }).error(function(response) {
                   logger.logError("Error Please Try Again");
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
app.controller('AgentCorrectionController', function($stateParams, $state, validationService, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $window, $location, $filter, $timeout, validationService, toaster, AgentCorrectionService, FileSizeService) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $rootScope.dataDispute = [];
    $rootScope.disputeCorrection = [];


    $scope.agentCorrection = {

        agent : '',
        tcAmount : '',
        bcAmount : '',
        department : '',
        currencyCode : '',
        exchangeRate : '',
        approvedBy : '',
        claimReason : '',
        natureOfExpenses : '',
        filePath : '',
        files : [],
        cliamId : '',
        vesselCode : '',
        voyageCode : '',
        portCode:'',
        claimDate:'',
        mail:'',
        empnamesh:'',
        filePathl1 : '',
        filePathl2 : '',
        companyCode :'',
        filesl1 : [],
        filesl2 : [],
        addblock: false,
        invoiceNumber : '',
		invoiceDate : ''

    }
	
	$scope.setInvoiceDate = function() {
	   let today = new Date();
	   let dd = today.getDate();
	   let mm = today.getMonth() + 1;

	   let yyyy = today.getFullYear();
	   if (dd < 10) {
	       dd = '0' + dd;
	   }
	   if (mm < 10) {
	       mm = '0' + mm;
	   }
	   today = dd + '/' + mm + '/' + yyyy;
	   $scope.agentCorrection.invoiceDate = today;
	};
	
	$scope.setInvoiceDate();
	
	$scope.validateInvoiceDate = function() {
		logger.clearNew();
		console.log("ADDED LOG : INVOICE DATE : ", $scope.agentCorrection.invoiceDate);
		let dateString = $scope.agentCorrection.invoiceDate;
		let dateParts = dateString.split("/");
		
		let day = dateParts[0];
		let month = dateParts[1] - 1;
		let year = dateParts[2];
		
		let currentDate = new Date();
		currentDate = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate());
		let dateObj = new Date(year, month, day);
		
		$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.agentCorrection.currencyCode + '&invoicedate=' + $scope.agentCorrection.invoiceDate).success(function(data) {
			$scope.agentCorrection.exchangeRate = data;
			intialexchangerate = $scope.agentCorrection.exchangeRate;
		}).error(function(data) {
		});
		
		if(dateObj.getTime() > currentDate.getTime()) {
			logger.logErrorNew("Please select Current or Previous Invoice Date");
			$scope.setInvoiceDate();
		}
	}
	
	
    $scope.voyageList = [];
    $scope.mailList1 = [];

    
    $scope.statusList = [ {
        "id" : "P",
        "text" : "Pending"
    }, {
        "id" : "C",
        "text" : "Closed"
    }

    ];

    $scope.departmentList = [];
    $scope.departmentList1 = [];
    $scope.currencyList = [];
    $scope.tempDropDownObj = {};
    $scope.supplierCur = [];
    $scope.agentPort=[];
    $scope.activeList=[];
    $scope.accountList=[];
    $scope.subAccountCodeList=[];
    $scope.agentList=[];
    
    
    $('#claim_Date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    /*$timeout(function() {
        $("#txtDueDate").datetimepicker({
            minDate: "01/01/2016",
            format : 'DD/MM/YYYY',
            pickTime: false
        });
     }, 1000);*/
    
  //  $scope.getCurrentDate=function(){
        debugger
    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!
    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var todayDate = dd + '/' + mm + '/' + yyyy;

    $scope.agentCorrection.claimDate = todayDate;
   // }
    
    
    //$scope.getCurrentDate();
    
    

    // Company List
    
    $scope.getDropdownvalue = function() {
        // alert($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode=' + 'F3554' ).success(function(datas) {
            $scope.companyList = [];
            var ii = 0;
            console.log("disbursement company");
            console.log(datas);
            var company1 = $filter('filter')(datas, {
                text : 'SSP-SIN'
            })[0];
            var company2 = $filter('filter')(datas, {
                text : 'MARSALINER-FDR'
            })[0];
            var company3 = $filter('filter')(datas, {
                text : 'SSP-MALAYSIA'
            })[0];
            var company4 = $filter('filter')(datas, {
                text : 'MARSALINER-SIN'
            })[0];
            var company5 = $filter('filter')(datas, {
                text : 'MARSALINER-MALAYSIA'
            })[0];
            if (company1 != undefined) {
                $scope.companyList.push(company1);
            }
            if (company2 != undefined) {
                $scope.companyList.push(company2);
                ii = 1;
            }
            if (company3 != undefined) {
                $scope.companyList.push(company3);
            }
            if (company4 != undefined) {
                $scope.companyList.push(company4);
            }
            if (company5 != undefined) {
                $scope.companyList.push(company5);
            }
            
            if(ii == 0){
                var data1 = {
                        baseCompany: 0,
                        companyCode: null,
                        companyCodesMapped: null,
                        companyUserId: 0,
                        filename: null,
                        id: "C0001",
                        moduleCode: null,
                        text: "MARSALINER-FDR",
                        userId: null,
                        userName: null    
                }
                
                $scope.companyList.push(data1);
            }
            
            console.log("companyList");
            console.log($scope.companyList);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 0
            })[0];
            $scope.agentCorrection.companyCode=foundItemDest.id;
        }).error(function(datas) {
        });
        

    };

    $scope.getDropdownvalue();

    $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
        $scope.vendorList = datas;
        console.log("Vendor List :::");
        console.log(datas);
        }).error(function(datas) {
    });     
    
//    $http.get('app/agent/agentList').success(function(data) {
//        if (data != null) {
//            debugger;
//            $scope.agentList = data;
//            $scope.agentCorrection.agent = data[0].id;
//        }
//
//    })

    $http.get('app/agent/departmentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $http.get('app/agent/departmentList1').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList1 = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $http.get('app/agent/getAccountList').success(function(datas) {
        debugger
        $scope.accountList = datas;
        //$scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
   });
    
    /*$http.get('app/agent/getSubAccountList').success(function(datas) {
        debugger
        $scope.subAccountCodeList = datas;
        //$scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
   });*/
    $scope.$watch('agentCorrection.accountHeadCode', function(newValue, oldValue) {
        debugger
    if (newValue == '10070002' || newValue == '10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
     //   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
        $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
            $scope.subAccountCodeList = datas;
            }).error(function(datas) {
        });                                              
    }
    });

    
    
  /*  $http.get('app/agent/mailList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.mailList1 = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });*/
    

   $http.get('app/exchangerate/getCurrencyList').success(function(datas) {

        $scope.currencyList = datas.currencyList;

    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });

 /*   $http.post('app/commonUtility/getVesselList').success(function(data) {
        $scope.vesselist = data;
    });*/
    
    // ADDED BY SUNDAR FOR COMPANY BASED AGENT LOCK
    
    $scope.$watch('agentCorrection.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            $http.post('app/agent/getAgentList?' + 'companyCode='+newValue).success(function(data){                
                $scope.agentList = data;
                $scope.agentCorrection.agent = data[0].id;  
            });
            $http.post('app/agent/getVesselList?' + 'companyCode='+newValue).success(function(data){                
                
                $scope.agentCorrection.vesselCode= "";
                $scope.agentCorrection.voyageCode= "";
                $scope.voyageList = [];
                $scope.vesselist = data;  
            });                  
        }
    });
    
    // END
   
    /*$scope.getPort = function(voyageNo, portCode, supplierCode) {
        $http.get('app/agent/getPort?voyageNo=' + voyageNo + "&supplierCode=" + supplierCode).success(function(data) {
            console.log('port');
            console.log(data);
            $scope.agentPort = data;
            $scope.agentCorrection.portCode = portCode;

        }).error(function(data) {
        });

    };*/
    
    var intialexchangerate = 0;
	
    
    $scope.$watch('agentCorrection.agent', function(newValue, oldValue) {
        debugger
        if (!$scope.edit) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/agent/getSupplierCur', newValue).success(function(datas) {
                    $scope.supplierCur = datas;
                    $scope.agentCorrection.currencyCode = $scope.supplierCur[0].currency;
             /*       $http.get('app/commonUtility/getDefaultExchangeRate?currencyCode=' + $scope.agentCorrection.currencyCode).success(function(data) {
                        $scope.agentCorrection.exchangeRate = data;
                        intialexchangerate = $scope.agentCorrection.exchangeRate;
                      	*/
					$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.agentCorrection.currencyCode + '&invoicedate=' + $scope.agentCorrection.invoiceDate).success(function(data) {
						$scope.agentCorrection.exchangeRate = data;
						intialexchangerate = $scope.agentCorrection.exchangeRate;
					}).error(function(data) {
					});
                   /* }).error(function(data) {
                    });*/
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            } else {
                $scope.supplierCur = [];
                $scope.agentCorrection.currencyCode = '';
                $scope.agentCorrection.exchangeRate = '';
            }
        }
    });
    
    $scope.$watch('agentCorrection.currencyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            // get exchange rate for currency
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.agentCorrection.exchangeRate = data.exchangeRate;
                    $scope.agentCorrection.fromCurrency = data.fromCurrency;
                    $scope.agentCorrection.toCurrency = data.toCurrency;

                  //  $scope.exchageratehdr(data.exchangeRate);
                } /*else {
                    $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate = '';
                }*/
                
				$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.agentCorrection.currencyCode + '&invoicedate=' + $scope.agentCorrection.invoiceDate).success(function(data) {
					$scope.agentCorrection.exchangeRate = data;
					intialexchangerate = $scope.agentCorrection.exchangeRate;
				}).error(function(data) {
				});
            }).error(function(data) {
            });

        }
    });
    
    
    
    
    
    
    /*$scope.$watch('agentCorrection.agent', function(newValue, oldValue) {
        console.log("supplier watch");

        console.log($scope.tempDropDownObj);
        if (newValue != '') {
            debugger;
            if ($scope.tempDropDownObj.currencyCode != undefined) {
                $scope.agentCorrection.currencyCode = $scope.tempDropDownObj.currencyCode;
            }
            if ($scope.agentCorrection.currencyCode != null && $scope.agentCorrection.currencyCode != '') {

                $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + $scope.agentCorrection.currencyCode).success(function(data) {
                    if (data.success) {

                        $scope.fromCurrency = data.fromCurrency;
                        $scope.toCurrency = data.toCurrency;
                    }
                }).error(function(data) {
                });

            }
          
            $scope.editSupplierCode = "";
        }
    });*/
    
    /*$scope.$watch('agentCorrection.companyCode', function(newValue, oldValue) {
        debugger
         if (newValue != '' && newValue != undefined) {
             $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                 $scope.companyCurrency = datas.CurrencyCode;
             }).error(function(datas) {
             });
         }*/
    

   
    
  /* $scope.$watch('agentCorrection.companyCode', function(newValue, oldValue) {
       debugger
        if (newValue != '' && newValue != undefined) {
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
            }).error(function(datas) {
            });
        }
    });*/

   /*$scope.$watch('agentCorrection.currencyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.agentCorrection.exchangeRate = data.exchangeRate;
                    $scope.agentCorrection.fromCurrency = data.fromCurrency;
                    $scope.agentCorrection.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

        }
    });*/

	$scope.$watch('agentCorrection.vesselCode', function(newValue, oldValue) {
		if (newValue != '' && newValue != undefined) {
			/*  var url = 'app/commonUtility/voyageList?vesselCode=' + newValue;
			  $http.get(url).then(function(data) {
				  $scope.voyageList = data.data;
			  });*/
			$http.get('app/commonUtility/voyageListByVesselAndCompany?vesselCode=' + newValue + '&company=' + $scope.agentCorrection.companyCode).success(function(datas) {
				$scope.voyageList = datas;
			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});
		}
	});
    
    /*$scope.$watch('agentCorrection.voyageCode', function(newValue, oldValue) {
        debugger
        if (!$scope.edit) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/agent/getPort?voyageCode='+newValue+'&supplierCode='+ $scope.agentCorrection.agent).success(function(datas) {
                    $scope.agentPort = datas;
              
        });
            }
        }
    });*/
    $scope.activeList = [ {
        id : 'true',
        text : 'Yes'
    }, {
        id : 'false',
        text : 'No'
    } ];
    $http.post('app/agent/getPort').success(function(datas) {
        $scope.agentPort = datas;
}).error(function(data) {

});
    
    /*$http.get('app/TransQuotSel/getPort').success(function(datas) {
        $scope.agentPort = datas;
        
    }).error(function(data) {

    });*/
    
    $scope.$watch('agentCorrection.department', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            $http.post('app/agent/userlist?department='+newValue+'&claimId='+$scope.agentCorrection.cliamId).success(function(datas) {        
                $scope.employeeList = datas.lUserMasterBean;        
            });
            
          /*  $http.post('app/agent/userlist1?department='+newValue).success(function(datas) {        
                $scope.employeeList1 = datas.lUserMasterBean;        
            });*/
           
            
            var url = 'app/agent/mailList?department=' + newValue;            
            $http.get(url).then(function(data) {
                $scope.mailList1 = data.data;
            });
        }
    });
    
    $scope.$watch('agentCorrection.empnamesh', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            
            $http.post('app/agent/getEmpDtl?' + 'empId='+newValue+ '&department='+$scope.agentCorrection.department).success(function(data){                
                $scope.agentCorrection.approvedBy = data[0].text;  
              /*  if($scope.approveByL1Chk){
                    $scope.approveByL1f();
                }*/
            });                  
            
        }else{
            /*if($scope.approveByL1Chk){
                $scope.approveByL1f();
            }*/
        }
    });
    
    /*$scope.$watch('agentCorrection.department', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var url = 'app/agent/mailList?department=' + newValue;
            $http.get(url).then(function(data) {
                $scope.mailList1 = data.data;
            });
        }
    });*/
    
    var previous = [];

    var updatePrevious = function(newPrevious) {
      angular.copy(newPrevious, previous);
    };

    updatePrevious($scope.employees);
    
    /*$scope.$watch('agentCorrection.approvedBy', function(newValue, oldValue) {
        console.log(newValue.length);
        console.log($scope.mailList1);
        //$scope.agentCorrection.empnamesh = $scope.mailList1[newValue.length].company; 
                
        $http.post('app/agent/getUserDetail?' + 'mail='+newValue).success(function(data){                
            $scope.agentCorrection.empnamesh = data.empId;  
        }); 
        
        
    });*/
    
    $scope.getEmpAppBy = function(listval) {
        console.log("getEmpAppBy:"+listval);
        console.log($scope.mailList1[listval].company);
    }
    

  $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.agentCorrection.exchangeRate != undefined && $scope.agentCorrection.exchangeRate != 0 && $scope.agentCorrection.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agentCorrection.exchangeRate));                
                $scope.agentCorrection.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.agentCorrection.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateExchageRateHdr($scope.agentCorrection.exchangeRate);
            } 
            
            
        }

    }  

 
 $scope.bcToTcHdrAmtCalculation = function(bcAmount) {

        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.agentCorrection.tcAmount != undefined && $scope.agentCorrection.tcAmount != 0 && $scope.agentCorrection.tcAmount != "") {

             	$scope.agentCorrection.exchangeRate = Number(($scope.agentCorrection.tcAmount / parseFloat(bcAmount)));            	
              //  $scope.agentCorrection.exchangeRate = parseFloat($scope.checkIsNaN(exchangeRate)).toFixed(3);
				 $scope.calculateExchageRateHdr($scope.agentCorrection.exchangeRate);
                // $scope.totalCalculation();
            } else if ($scope.agentCorrection.exchangeRate != undefined && $scope.agentCorrection.exchangeRate != 0 && $scope.agentCorrection.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
                // $scope.totalCalculation();
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
               $scope.calculateExchageRateHdr($scope.agentCorrection.exchangeRate);
                // $scope.totalCalculation();
            }
        }
    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    $scope.edit = false;
    

    $scope.validateEmail = function(email) {


        if (email != "") {
	
            var reg = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/
            if (reg.test(email)) {
                return true;

            } else {
                // logger.logError("Please Enter Valida Email Address");

                return false;
            }

        } else {
            return true;
        }
        

    }
    

    $rootScope.uploadFile = function(element) {
		logger.clearNew();
	

        $scope.excelfile = element.files[0];   
         $timeout(function() {
            $scope.agentCorrection.addblock=false;
            }, 100);
        
        //special character with file name changes //
        var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
        $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
        console.log($scope.excelfile);
        // end //
    }
    
    $scope.files = [];
    $scope.agentCorrection.files = [];    
    $scope.adduploadfiles = function() {
        debugger
        var obj = []
     $scope.agentCorrection.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.agentCorrection.files, {
                filename : $scope.excelfile.name
            }, true);
		}

		if (obj != undefined && obj.length > 0) {
		    logger.logErrorNew($scope.excelfile.name + " same file already added");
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
						logger.logErrorNew(result.message);
					} else {
						$timeout(function() {
							if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.excelfile)) {
								$scope.files.push($scope.excelfile);
	//							$scope.agentCorrection.files.push($scope.excelfile.name);
								$scope.agentCorrection.files.push({
	                                filename: $scope.excelfile.name,
	                                filepath: '',
	                                agentCorrectionId: ''
	                            });
							}

						}, 1000);
					}
				}
			});

		}

	}
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete1 = [];
        $scope.add1 = [];
        
        $scope.tempfiles = $scope.agentCorrection.files;
        
        angular.forEach($scope.files, function(row, index) {
            if (filename.filename != row.name) {
                $scope.tempfiles1.push(row);
            }
        });
        
        $scope.files = $scope.tempfiles1;
         
         for(var i=0;i<$scope.tempfiles.length;i++){
             if(filename == $scope.tempfiles[i]){
                            
                 $scope.delete1.push($scope.tempfiles[i]);
                 $scope.delete1 = [];
                
             }else{
                         
                 $scope.add1.push($scope.tempfiles[i]);              
                
                 
             }
             $scope.agentCorrection.files = $scope.delete1;
             $scope.agentCorrection.files = $scope.add1;
             

         }     

    }

    $scope.downloadNewFile = function(id) {
        debugger;
        $("#" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#" + id).simulateClick('click');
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
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    


  $scope.calculateExchageRateHdr = function(exchangeRate) {
	logger.clearNew();

   // if (parseFloat(exchangeRate) == 0) {
       if (parseFloat(exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(exchangeRate) > $scope.agentCorrection.toCurrency) {
           logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
           
           $scope.agentCorrection.exchangeRate = intialexchangerate;
               var tcAmount = Number((parseFloat($scope.agentCorrection.exchangeRate) * $scope.agentCorrection.bcAmount)); // Calculate tcAmount using multiplication
        $scope.agentCorrection.tcAmount = parseFloat(tcAmount).toFixed(2);
        } 
        else {
          /*   if (isNaN(parseFloat($scope.agentCorrection.tcAmount, 10))) {
                debugger;
               if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) * parseFloat(exchangeRate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(exchangeRate)) * 100) / 100;
                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(exchangeRate)) * 100) / 100;
                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(exchangeRate)) * 100) / 100 ;
                $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
            }*/
            
            var tcAmount = Number((parseFloat($scope.agentCorrection.exchangeRate) * $scope.agentCorrection.bcAmount)); // Calculate tcAmount using multiplication
        $scope.agentCorrection.tcAmount = parseFloat(tcAmount).toFixed(2);
        }
   /* } else {
        var tcAmount = Number((parseFloat($scope.agentCorrection.exchangeRate) * $scope.agentCorrection.bcAmount)); // Calculate tcAmount using multiplication
        $scope.agentCorrection.tcAmount = parseFloat(tcAmount).toFixed(2);
    }*/
}  


    $scope.finalsave = function(agentCorrectionForm, agentCorrection, saveType) {
        if (saveType == "S") {
            $scope.saveClaim(agentCorrectionForm, agentCorrection);
        } else if (saveType == "U") {
            $scope.updateClaim(agentCorrectionForm, agentCorrection);

        } else if (saveType == "SS") {
            $scope.save(agentCorrectionForm, agentCorrection);

        } else if (saveType == "SU") {
            $scope.update(agentCorrectionForm, agentCorrection);

        }
    }
	
	$scope.saveClaim = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
				
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
			
		}
		
		if ($scope.files.length == 0) {
			logger.logErrorNew("Please Select the File and Click Plus Button");
			return;
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "P";
				
		var formData = new FormData();

		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));

		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});

		$http.post('app/agent/saveWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
				$scope.agentCorrection.agentCorrectionId = result.agentCorrectionId;
				$scope.agentCorrection.claimId = result.claimId;
		        logger.logSuccess("Saved successfully!");
		        $scope.cancel();
		    } else {
		        logger.logErrorNew(result.message || "Error while saving!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});
				
	}
    
	$scope.save = function(agentCorrectionForm, agentCorrection) {
		logger.clearNew();
		
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
			
		}
		
		if ($scope.files.length == 0) {
			logger.logErrorNew("Please Select the File and Click Plus Button");
			return;
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "A";
		
		var formData = new FormData();

		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));

		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});

		$http.post('app/agent/saveWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
				$scope.agentCorrection.agentCorrectionId = result.agentCorrectionId;
				$scope.agentCorrection.claimId = result.claimId;
		        logger.logSuccess("Submitted successfully!");
				$http.post('app/agent/sendMailAgent', $scope.agentCorrection).success(function(result) {
                    if (result.success == true) {
                        logger.logSuccess("Mail Sent Successfully");
                    }
                });
		        $scope.cancel();
		    } else {
		        logger.logErrorNew(result.message || "Error while saving!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});

		
	}

	$scope.updateClaim = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
				
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "P";
				
		var formData = new FormData();

		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));

		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});

		$http.post('app/agent/updateWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
		        logger.logSuccess("Updated successfully!");
				
				$http.post('app/agent/sendMailAgent', $scope.agentCorrection).success(function(result1) {
	               if (result1.success == true) {
	                   logger.logSuccess("Mail Sent Successfully");
	                   $scope.cancel();
	               }
	           });
				
		        $scope.cancel();
		    } else {
		        logger.logErrorNew("Error while updating!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});
				
	}

	$scope.update = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
				
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
			
		}
		
		if ($scope.agentCorrection.files.length == 0) {
			logger.logErrorNew("Please Select the File and Click Plus Button");
			return;
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "P";
				
		var formData = new FormData();

		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));

		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});

		$http.post('app/agent/updateWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
		        logger.logSuccess("Updated successfully!");
				
				$http.post('app/agent/sendMailAgent', $scope.agentCorrection).success(function(result1) {
                   if (result1.success == true) {
                       logger.logSuccess("Mail Sent Successfully");
                   }
               });
				
		        $scope.cancel();
		    } else {
		        logger.logErrorNew("Error while updating!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});
				
	}


    $scope.chequeview;

    $scope.cancel = function() {
        $location.path('/transaction/approvals/agentCorrection/List');
        // $state.go("app.finance.transaction.approvals.disputeCorrection");
    }

    $scope.reset = function() {

        $scope.agentCorrection.tcAmount = '';
        $scope.agentCorrection.bcAmount = '';
        $scope.agentCorrection.department = '';
        $scope.agentCorrection.currencyCode = '';
        $scope.agentCorrection.exchangeRate = '';
        $scope.agentCorrection.mail = '';
        $scope.agentCorrection.claimReason = '';
        $scope.agentCorrection.natureOfExpenses = '';
        $scope.agentCorrection.files = [];
        $scope.files = [];
        $scope.agentCorrection.vesselCode = '';
        $scope.agentCorrection.voyageCode = '';
        $scope.voyageList = [];
        $scope.agentCorrection.invoiceNumber = '';

    }

});

app.controller('AgentCorrectionViewController', function($stateParams, $state, validationService,
        $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $window, $location, $filter, $timeout, validationService, toaster, FileSizeService) {

    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.emptyObject = {};
    $rootScope.dataDispute = [];
    $rootScope.disputeCorrection = [];
    
    $scope.financeUser = false;
    $scope.financeList = [];

    $scope.agentCorrection = {
        correctionId:'',
        agent : '',
        tcAmount : '',
        bcAmount : '',
        department : '',
        currencyCode : '',
        exchangeRate : '',
        approvedBy : '',
        claimReason : '',
        natureOfExpenses : '',
        filePath : '',
        files : [],
        filePathl1 : '',
        filesl1 : [],
        filesl2 : [],
        cliamId : '',
        vesselCode : '',
        attachmentL1:'N',
        voyageCode : '',
        vesselCode1 : '',
        voyageCode1 : '',
        mail:'',
        costto:'MARSALINER A/c',
        employee:'',
        accountHeadCode:'',
        isSubAccountCode:false,
        userId:'',
        approveDate : '',
        companyCode:'',
        addblock: false,
        invoiceNumber : '',
		invoiceDate : ''
       

    }
    $('#txtExchangeRateDate').datetimepicker({
        format: 'DD/MM/YYYY', 
        pickTime: false,
    });
	
	$scope.savedCompany = '';
	$scope.savedAgent = '';
	
	$scope.setInvoiceDate = function() {
		   let today = new Date();
		   let dd = today.getDate();
		   let mm = today.getMonth() + 1;

		   let yyyy = today.getFullYear();
		   if (dd < 10) {
		       dd = '0' + dd;
		   }
		   if (mm < 10) {
		       mm = '0' + mm;
		   }
		   today = dd + '/' + mm + '/' + yyyy;
		   $scope.agentCorrection.invoiceDate = today;
	};
		
	$scope.setInvoiceDate();
	
	$scope.validateInvoiceDate = function() {
		logger.clearNew();
		console.log("ADDED LOG : INVOICE DATE : ", $scope.agentCorrection.invoiceDate);
		let dateString = $scope.agentCorrection.invoiceDate;
		let dateParts = dateString.split("/");
		
		let day = dateParts[0];
		let month = dateParts[1] - 1;
		let year = dateParts[2];
		
		let currentDate = new Date();
		currentDate = new Date(currentDate.getFullYear(), currentDate.getMonth(), currentDate.getDate());
		let dateObj = new Date(year, month, day);
		
		$http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode=' + $scope.agentCorrection.currencyCode + '&invoicedate=' + $scope.agentCorrection.invoiceDate).success(function(data) {
			$scope.agentCorrection.exchangeRate = data;
			intialexchangerate = $scope.agentCorrection.exchangeRate;
		}).error(function(data) {
		});
		
		if(dateObj.getTime() > currentDate.getTime()) {
			logger.logErrorNew("Please select Current or Previous Invoice Date");
			$scope.setInvoiceDate();
		}
	};
    
    
// Company List
    
    $scope.getDropdownvalue = function() {
        // alert($('#form_code_id').val());
        $http.get('app/usermaster/getCompanyList?formCode=' + 'F3554' ).success(function(datas) {
            $scope.companyList = [];
            var ii = 0;
            console.log("disbursement company");
            console.log(datas);
            var company1 = $filter('filter')(datas, {
                text : 'SSP-SIN'
            })[0];
            var company2 = $filter('filter')(datas, {
                text : 'MARSALINER-FDR'
            })[0];
            var company3 = $filter('filter')(datas, {
                text : 'SSP-MALAYSIA'
            })[0];
            var company4 = $filter('filter')(datas, {
                text : 'MARSALINER-SIN'
            })[0];
            var company5 = $filter('filter')(datas, {
                text : 'MARSALINER-MALAYSIA'
            })[0];
            if (company1 != undefined) {
                $scope.companyList.push(company1);
            }
            if (company2 != undefined) {
                $scope.companyList.push(company2);
                ii = 1;
            }
            if (company3 != undefined) {
                $scope.companyList.push(company3);
            }
            if (company4 != undefined) {
                $scope.companyList.push(company4);
            }
            if (company5 != undefined) {
                $scope.companyList.push(company5);
            }
            
            if(ii == 0){
                var data1 = {
                        baseCompany: 0,
                        companyCode: null,
                        companyCodesMapped: null,
                        companyUserId: 0,
                        filename: null,
                        id: "C0001",
                        moduleCode: null,
                        text: "MARSALINER-FDR",
                        userId: null,
                        userName: null    
                }
                
                $scope.companyList.push(data1);
            }
            
            console.log("companyList");
            console.log($scope.companyList);
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 0
            })[0];
           // $scope.agentCorrection.companyCode=foundItemDest.id;
			$scope.getViewData();
			
        }).error(function(datas) {
        });
        

    };

    $scope.getDropdownvalue();
    
    $scope.getCurrentDate = function(){
        var d=new Date();
        var year=d.getFullYear();
        var month=d.getMonth()+1;
        if (month<10){
            month="0" + month;
        };
        var day=d.getDate();
        if(day<10){
            day="0" + day;
        }
        $scope.date=day + "/" + month + "/" + year;
        $scope.agentCorrection.approveDate=$scope.date;
       /* $scope.exchangeRateData.sourceDate=$scope.date;
        $scope.exchangeRateData.copyDate=$scope.date;*/
   }
   $scope.getCurrentDate();
    
    $scope.statusList = [ {
        "id" : "P",
        "text" : "Pending"
    }, {
        "id" : "C",
        "text" : "Closed"
    }

    ];

    $scope.costtoList = [{ "id" : "MARSALINER A/c", "text" : "MARSALINER A/c" }, { "id" : "Customer A/c", "text" : "Customer A/c" }, { "id" : "JV A/c", "text" : "JV A/c" }];
    
    $scope.filesl1 = [];
    $scope.filesl2 = [];
    $scope.agentCorrection.filesl1 = [];
    $scope.agentCorrection.filesl2 = [];


    $scope.departmentList = [];
    $scope.departmentList1 = [];
    $scope.subAccountCodeList = [];
    $scope.accountList = [];
    $scope.currencyList = [];
    $scope.mailList1=[];
   
    
    /*var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.agentCorrection.cbReceiptDate = today;
    $scope.agentCorrection.chequeDate = today;*/
    
   // $scope.getCurrentDate();

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.agentCorrection.addblock=false;
            }, 100);
        
        //special character with file name changes //
        var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
        $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
        console.log($scope.excelfile);
        // end //
    }
    $scope.files = [];
    $scope.agentCorrection.files = []; 
    $scope.adduploadfiles = function() {
		logger.clearNew();
        debugger
        var obj = []
      $scope.agentCorrection.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.agentCorrection.files, {
                filename: $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logErrorNew($scope.excelfile.name + " same file already added");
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
						logger.logErrorNew(result.message);
					} else {
						$timeout(function() {
							if(FileSizeService.isWithinMaxFileSizeLimit($scope.files, $scope.excelfile)) {
								$scope.files.push($scope.excelfile);
	
								$scope.agentCorrection.files.push({
									filename: $scope.excelfile.name,
									filepath: '',
									agentCorrectionId: ''
								});
							}
						}, 1000);
					}
				}
			});

		}

    }
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete1 = [];
        $scope.add1 = [];
        
        $scope.tempfiles = $scope.agentCorrection.files;
        
        angular.forEach($scope.files, function(row, index) {
            if (filename.filename != row.name) {
                $scope.tempfiles1.push(row);
            }
        });
        
        $scope.files = $scope.tempfiles1; 
        
         for(var i=0;i<$scope.tempfiles.length;i++){
             if(filename == $scope.tempfiles[i]){
                            
                 $scope.delete1.push($scope.tempfiles[i]);
                 $scope.delete1 = [];
                
             }else{
                         
                 $scope.add1.push($scope.tempfiles[i]);              
                
                 
             }
             $scope.agentCorrection.files = $scope.delete1;
             $scope.agentCorrection.files = $scope.add1;
            
             
         }     

    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
        $scope.vendorList = datas;
        console.log("Vendor List :::");
        console.log(datas);
        }).error(function(datas) {
    }); 
    
    $http.get('app/agent/departmentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    
    $http.get('app/agent/getAccountList').success(function(datas) {
        debugger
        $scope.accountList = datas;
        //$scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
   });
    $scope.isSubAccountCode = false;
    
    $scope.$watch('agentCorrection.accountHeadCode', function(newValue, oldValue) {
        debugger
    if (newValue == '10070002' || newValue == '10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004'){
     //   $scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].isSubAccountCode =true;
       
        $scope.isSubAccountCode=true;
        $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
            $scope.subAccountCodeList = datas;
            }).error(function(datas) {
        });                                              
    }else {
        $scope.isSubAccountCode=false;
        $scope.agentCorrection.subAccountCode ='';
    }
    });
    
    
    
   /* $http.get('app/agent/getSubAccountList').success(function(datas) {
        debugger
        $scope.subAccountCodeList = datas;
        //$scope.accountListData.push($scope.accountList);

        }).error(function(datas) {
   });*/
    
    $http.get('app/agent/departmentList1').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList1 = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
	
	// getting approved_by id, department provided when claim is submitted
    
    $scope.$watch('agentCorrection.department', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            
            $http.post('app/agent/userlist?department='+newValue+'&claimId='+$scope.agentCorrection.agentCorrectionId).success(function(datas) {        
                $scope.employeeList = datas.lUserMasterBean;        
            });
            
            $http.post('app/agent/userlist1?department='+newValue).success(function(datas) {        
                $scope.employeeList1 = datas.lUserMasterBean;        
            });
            
            var url = 'app/agent/mailList?department=' + newValue;            
            $http.get(url).then(function(data) {
                $scope.mailList1 = data.data;
            });
			
			
			if(newValue == $scope.departmentOnSubmit) {
				$scope.agentCorrection.empLevel1 = $scope.level1ApproverOnSubmit;
				$scope.agentCorrection.approvedBy = $scope.level1ApproverMailIdOnSubmit;
			} else {
				$scope.agentCorrection.approvedBy = null;
			}
						
			// check if the department is same as prev department . If so, update the emplyee name automatically
        }
    });
    
    
    
    $scope.$watch('agentCorrection.empLevel1', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            
            $http.post('app/agent/getEmpDtl?' + 'empId='+newValue+ '&department='+$scope.agentCorrection.department).success(function(data){                
                $scope.agentCorrection.approvedBy = data[0].text;  
                if($scope.approveByL1Chk){
                    $scope.approveByL1f();
                }
            });                  
            
        }else{
            /*if($scope.approveByL1Chk){
                $scope.approveByL1f();
            }*/
        }
    });
    
    $scope.$watch('agentCorrection.empLevel2', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            
            $http.post('app/agent/getEmpDtl?' + 'empId='+newValue+ '&department='+$scope.agentCorrection.department).success(function(data){                
                $scope.agentCorrection.approvedBy2 = data[0].text;  
                if($scope.approveByL2Chk){
                    $scope.approveByL2f();
                }
            });                   
            
        }else{
            /*if($scope.approveByL2Chk){
                $scope.approveByL2f();
            }*/
        }
    });
    
    
    
    
   /* $http.get('app/agent/mailList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.mailList1 = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    */
    

    $http.get('app/exchangerate/getCurrencyList').success(function(datas) {

        $scope.currencyList = datas.currencyList;

    }).error(function(datas) {
        logger.logError("Error Please Try Again");
    });
    
    
    
    $scope.edit = false;
    $scope.claimEmplist = "";
    $scope.approveByL1 = "";
    $scope.approveByL2 = "";
    $scope.approveByEmpL1 = "";
    $scope.approveByEmpL2 = "";
    
    $scope.approveByL1Chk = true;
    $scope.approveByL2Chk = true;

    $scope.approveByL1f = function() {
        $scope.agentCorrection.approvedBy = $scope.approveByL1;
        $scope.approveByL1Chk = false;
    }
    
    $scope.approveByL2f = function() {
        $scope.agentCorrection.approvedBy2 = $scope.approveByL2;
        $scope.approveByL2Chk = false;
    }

    var agentCorrectionId = $stateParams.agentCorrectionId;
   
	$scope.getViewData = function () {

    var bean =[];
    if (agentCorrectionId != null && agentCorrectionId != undefined) {
        $scope.edit = true;
        
        $scope.updatehistls1 = [];
        $scope.updatehistls2 = [];

        $http.post('app/agent/view', agentCorrectionId).success(function(data) {
            if (data != null) {
                debugger;
                $scope.agentCorrection = data.agentCorrectionBean;
                $scope.agentCorrection.files = data.files;
                $scope.agentCorrection.employee = data.agentCorrectionBean.employee;
                $scope.claimEmplist = data.agentCorrectionBean.claimEmplist;
                $scope.approveByL1 = data.agentCorrectionBean.approvedBy;
                $scope.approveByL2 = data.agentCorrectionBean.approvedBy2;//empLevel1
                $scope.agentCorrection.approvedBy = data.agentCorrectionBean.approvedBy;
                $scope.agentCorrection.approvedBy2 = data.agentCorrectionBean.approvedBy2;
                $scope.approveByEmpL1 = data.agentCorrectionBean.empLevel1;
                $scope.approveByEmpL2 = data.agentCorrectionBean.empLevel2;
                $scope.agentCorrection.empnamesh = data.agentCorrectionBean.empLevel1;
                $scope.agentCorrection.agentName = data.agentCorrectionBean.agentName;
                $scope.agentCorrection.attachmentL1 =data.agentCorrectionBean.attachmentL1;
                $scope.agentCorrection.attachmentL2 =data.agentCorrectionBean.attachmentL2;
                $scope.agentCorrection.userId= data.userId;
				$scope.agentCorrection.invoiceDate = data.agentCorrectionBean.invoiceDate;
				
				// -------------------------------------------------------------
				
				$scope.savedCompany = data.agentCorrectionBean.companyCode;
				$scope.savedAgent = data.agentCorrectionBean.agent;
				$scope.agentCorrection.companyCode = $scope.savedCompany;
				$scope.agentCorrection.agent = $scope.savedAgent;
				
				
				// Picking old values
				$scope.departmentOnSubmit = data.agentCorrectionBean.department;
				$scope.level1ApproverOnSubmit = data.agentCorrectionBean.empLevel1;
				$scope.level1ApproverMailIdOnSubmit = data.agentCorrectionBean.approvedBy;
				
              //  $scope.agentCorrection.empnamesh = $scope.agentCorrection.empnamesh;
                
                if(data.agentCorrectionBean.autoFlag == 'Y' || $scope.agentCorrection.autoFlag == 'true'){
                    $("#isActive").prop('checked',true);
                    $scope.agentCorrection.autoFlag = 'true';
                }else{
                    $("#isActive").prop('checked',false);
                    $scope.agentCorrection.autoFlag = 'false';
                }
                
                
                $scope.isView = true;
                $scope.agentCorrection.filesl1 = data.filesl1;
               // $scope.filesl = data.filesl1;
                console.log($scope.agentCorrection.filesl1);
                
                $scope.agentCorrection.filesl2 = data.filesl2;
                
                 console.log($scope.agentCorrection.filesl2);
                
                $http.post('app/agent/userlist?department='+data.agentCorrectionBean.department+'&claimId='+$scope.agentCorrection.agentCorrectionId).success(function(datas) {        
                    $scope.employeeList = datas.lUserMasterBean;        
                });
                
              /*  $http.get('app/agent/getFinanceUserList').success(function(datas) {
                    $scope.financeList = datas;
                    if($scope.financeList[0].empid.includes($scope.agentCorrection.loginid) && $scope.financeList[0].empid.includes($scope.agentCorrection.empLevel1)){
                        $scope.financeUser = true;
                    } else {
                        $scope.financeUser = false;
                    }        
                }).error(function(datas) {
                });*/
                
                $scope.$watch('agentCorrection.empnamesh', function(newValue, oldValue) {
                    if (newValue != '' && newValue != undefined) {   
                        
                        $http.post('app/agent/getEmpDtl?' + 'empId='+newValue+ '&department='+$scope.agentCorrection.department).success(function(data){                
                            $scope.agentCorrection.approvedBy = data[0].text;  
                          /*  if($scope.approveByL1Chk){
                                $scope.approveByL1f();
                            }*/
                        });                  
                        
                    }else{
                        /*if($scope.approveByL1Chk){
                            $scope.approveByL1f();
                        }*/
                    }
                });
                
                /*$scope.$watch('agentCorrection.voyageCode', function(newValue, oldValue) {
                    debugger
                    if (!$scope.edit) {
                        if (newValue != '' && newValue != undefined) {
                            $http.post('app/agent/getPort?voyageCode='+newValue+'&supplierCode='+ $scope.agentCorrection.agent).success(function(datas) {
                                $scope.agentPort = datas;
                          
                    });
                        }
                    }
                });*/
                
                if(data.agentCorrectionBean.level1Uphist === null){}else{
                   $scope.updatehistls1 = data.agentCorrectionBean.level1Uphist.split(",");
                }if(data.agentCorrectionBean.level2Uphist === null){}else{
                    $scope.updatehistls2 = data.agentCorrectionBean.level2Uphist.split(",");
                }
                
                if (data.agentCorrectionBean.filePath != null) {
                    angular.forEach(data.agentCorrectionBean.l1file, function(value, index) {                                              
                       $scope.filesl.push({
                           filename :  value.fileName,
                           filepath : value.filePath,
                           agentCorrectionId : ''
                       });                       
                   });
                  }
                
                
                if(data.agentCorrectionBean.empLevel1 == null){
                    $http.post('app/agent/getUserDetaill?mail='+data.agentCorrectionBean.approvedBy+'&level=L1').success(function(datav) {   
                        console.log('vlaue'+datav);
                        $scope.agentCorrection.empLevel1 = datav.empId;
                       // $scope.employeeList = datas.lUserMasterBean;        
                    });
                    console.log($scope.agentCorrection.empLevel1);
                }
                
                if (data.agentCorrectionBean.filePath != null) {
                     angular.forEach(data.agentCorrectionBean.lBean, function(value, index) {
                        
                        var dummy = value.fileName;
                        
                        
                       // $scope.files.push(dummy);
                        
                        $scope.files.push({
                            filename :  value.fileName,
                            filepath : value.filePath,
                            agentCorrectionId : ''
                        });

                        
                    });
                     /*
                    var dum = []; 
                      for (var i = 0; i < $scope.files.length; i++) { 
                          var subString = "/"; 
                           if($scope.files[i].indexOf(subString) !== -1){
                                                      
                                  if ($scope.files[i].indexOf(subString) !== -1) {                            
                                      var val = $scope.files[i].split("/");                            
                                      var value = val[6];                            
                                      dum.push(value);                        
                                      } else {                            
                                          var val = $scope.files[i].split("\\");                           
                                          value = val[6];                            
                                          dum.push(value);                        
                                          }   
                           }else{
                                                      
                                  if ($scope.files[i].indexOf(subString) !== -1) {                            
                                      var val = $scope.files[i].split("/");                            
                                      var value = val[0];                            
                                      dum.push(value);                        
                                      } else {                            
                                          var val = $scope.files[i].split("\\");                           
                                          value = val[0];                            
                                          dum.push(value);                        
                                          }   
                           }
                           
                           
                                           
                          }
                   $scope.agentCorrection.files=dum;
                   bean.push($scope.agentCorrection.files);

                */}
                // $scope.agentCorrection.agent=
                // data.agentCorrectionBean.agent.toString();
                
				$http.get('app/agent/getFinanceUserList').success(function(datas) {
					$scope.financeList = datas;
					if ($scope.financeList[0].empid.includes($scope.agentCorrection.loginid) && $scope.financeList[0].empid.includes($scope.agentCorrection.empLevel1)) {
						$scope.financeUser = true;
					} else if ($scope.financeList[0].empid.includes($scope.agentCorrection.loginid) && !$scope.financeList[0].empid.includes($scope.agentCorrection.empLevel1) &&  $scope.agentCorrection.level1Approval =='Level One Approved') {
						$scope.financeUser = true;
					} else {
						$scope.financeUser = false;
					}
				}).error(function(datas) {
				});

            }
        
            
        }).error(function(data)
                
                {
            logger.logError("Error Please Try Again");
                
        });
        }
		
	}	
        

    
    
    $scope.downloadNewFile = function(id) {
        debugger;
        $("#" + id).bind('click', function() {
            // alert('clicked');

        });
        $("#" + id).simulateClick('click');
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
//    $http.get('app/agent/agentList').success(function(data) {
//        if (data != null) {
//            debugger;
//            $scope.agentList = data;
//
//        }
//})
    
    // ADDED BY SUNDAR FOR COMPANY BASED AGENT LOCK
    
    $scope.$watch('agentCorrection.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {   
            $http.post('app/agent/getAgentList?' + 'companyCode='+newValue).success(function(data){                
                $scope.agentList = data;
                $scope.agentCorrection.agent = data[0].id;  
				
				if($scope.savedAgent != '') {
					$scope.agentCorrection.agent = $scope.savedAgent;
					$scope.savedAgent = '';
				}
            });                  
        }
    });
    
    // END

    /*
     * $http.get('app/agent/agentList1').success(function(data) { if (data !=
     * null) { debugger; $scope.agentList = data; //
     * $scope.agentCorrection.agent=data[0].id; } })
     */

    $http.post('app/commonUtility/getVesselList').success(function(data) {
        $scope.vesselist = data;
    });

    $scope.$watch('agentCorrection.vesselCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
           /* var url = 'app/commonUtility/voyageList?vesselCode=' + newValue;
            $http.get(url).then(function(result) {
                $scope.voyageList = result.data;
            });*/
            $http.get('app/commonUtility/voyageListByVesselAndCompany?vesselCode=' + newValue + '&company=' + $scope.agentCorrection.companyCode).success(function(datas) {
				$scope.voyageList = datas;
			}).error(function(datas) {
				logger.logError("Error Please Try Again");
			});
        }
    });
    
    $scope.$watch('agentCorrection.vesselCode1', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var url = 'app/commonUtility/voyageList?vesselCode=' + newValue;
            $http.get(url).then(function(result) {
                $scope.voyageList1 = result.data;
            });
        }
    });

    $scope.cancel = function() {
        $location.path('/transaction/approvals/agentCorrection/List');
        // $state.go("app.finance.transaction.approvals.disputeCorrection");
    }

    $scope.validateEmail = function(email) {

        if (email != "") {

            var reg = /^\w+([-+.']\w+)*@\w+([-.]\w+)*\.\w+([-.]\w+)*$/
            if (reg.test(email)) {
                return true;

            } else {
                // logger.logError("Please Enter Valida Email Address");

                return false;
            }

        } else {
            return true;
        }

    }

    $scope.finalsave1 = function(agentCorrectionForm, agentCorrection, saveType) {
        if (saveType == "S") {
            $scope.saveClaim(agentCorrectionForm, agentCorrection);
        } else if (saveType == "U") {
            $scope.updateClaim(agentCorrectionForm, agentCorrection);

        } else if (saveType == "SS") {
            $scope.save(agentCorrectionForm, agentCorrection);

        } else if (saveType == "US") {
            $scope.update(agentCorrectionForm, agentCorrection);

        }
    }

    
    var frmData = new FormData();
    var filepaths;
    var dataFiles;
	


	$scope.updateClaim = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
				
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
			
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "P";
				
		var formData = new FormData();

		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));

		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});

		$http.post('app/agent/updateACWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
		        logger.logSuccess("Updated successfully!");
				
				$http.post('app/agent/sendMailAgent', $scope.agentCorrection).success(function(result1) {
	               if (result1.success == true) {
	                   logger.logSuccess("Mail Sent Successfully");
	                   $scope.cancel();
	               }
	           });
				
		        $scope.cancel();
		    } else {
		        logger.logErrorNew("Error while updating!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});
				
	}

	$scope.update = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
				
		// EXTRA VALIDTAION 
		if (parseFloat(agentCorrection.exchangeRate) < $scope.agentCorrection.fromCurrency || parseFloat(agentCorrection.exchangeRate) > $scope.agentCorrection.toCurrency) {
		   logger.logErrorNew("Please Enter Exchange Rate Between " + $scope.agentCorrection.fromCurrency + " and " + $scope.agentCorrection.toCurrency);
		   return;
		}
		
		if ($scope.agentCorrection.tcAmount <= 0) { logger.logErrorNew("Please Enter the TC Amount "); return; }
		if ($scope.agentCorrection.bcAmount <= 0) { logger.logErrorNew("Please Enter the BC Amount "); return; }
		
		if ($scope.agentCorrection.invoiceDate == null || $scope.agentCorrection.invoiceDate == undefined || $scope.agentCorrection.invoiceDate == '') {
			logger.logErrorNew("Please Enter Invoice Date");
			return;
		}
		
		
		// FORM VALIDATION
		if (!new validationService().checkFormValidity(agentCorrectionForm)) {
			
			toaster.pop('error', "Please correct the errors", logger.getErrorHtmlNew(agentCorrectionForm.$validationSummary), 555000, 'trustedHtml');
			return;
			
		}
		
		if ($scope.files.length == 0 && $scope.agentCorrection.files.length == 0) {
			logger.logErrorNew("Please Select the File and Click Plus Button");
			return;
		}
		
		if (!$scope.validateEmail($scope.agentCorrection.approvedBy)) {
			logger.logErrorNew("Please Enter Valid a Email Address for To be Apporved by Field");
			return;
		}
		
		$scope.agentCorrection.approveStatus = "A";
				
		var formData = new FormData();
	
		// Append JSON data as string
		formData.append("agentCorrectionBean", new Blob([angular.toJson($scope.agentCorrection)], { type: "application/json" }));
	
		// Append files (if any)
		angular.forEach($scope.files, function (file) {
		    formData.append("file", file);
		});
	
		$http.post('app/agent/updateACWithFile', formData, {
		    transformRequest: angular.identity,
		    headers: { 'Content-Type': undefined }
		}).success(function (result) {
		    if (result.success == true) {
		        logger.logSuccess("Updated successfully!");
				
				$http.post('app/agent/sendMailAgent', $scope.agentCorrection).success(function(result1) {
	               if (result1.success == true) {
	                   logger.logSuccess("Mail Sent Successfully");
	               }
	           });
				
		        $scope.cancel();
		    } else {
		        logger.logErrorNew("Error while updating!");
		    }
		}).error(function () {
		    logger.logErrorNew("Server error. Try again.");
		});
				
	}
	
	
	// ----------------- Added code for confirmation popup --------------------
	
	$scope.showApproveRejectPopup = function(agentCorrectionForm, agentCorrection, level, approveRejectType) {
		
		$scope.level = level;
		$scope.approveRejectType = approveRejectType;
		$scope.agentCorrectionForm = agentCorrectionForm;
		$scope.agentCorrectionTemp = agentCorrection;
						
		if(level == 'LEVEL_ONE' && $scope.validateLevel1Data(agentCorrection, approveRejectType)) {
			
			showPopup();
			
		}
		
		if(level == 'LEVEL_TWO') {
			
			if(approveRejectType == 'APPROVE' && $scope.validateLevel2ApproveData(agentCorrection)) {
				//showPopup("Are you sure you want to Approve?");
				showPopup();
			} else if(approveRejectType == 'REJECT' && $scope.validateLevel2RejectData(agentCorrection)){
				//showPopup("Are you sure you want to Reject?");
				showPopup();
			}
		}
	}
	
	function showPopup(msg) {
			$scope.message = msg;
			ngDialog.close();
			ngDialog.open({
				template: 'approveRejectPopup',
				scope: $scope,
				controller: 'approveRejectPopupCtrl'
			});
	}
	
	$scope.validateLevel1Data = function(agentCorrection, approveRejectType) {
		
		logger.clearNew();
		
		if($scope.approveByL1 != agentCorrection.approvedBy){
		    logger.logErrorNew("Please Update, Mail Id cannot not be changed when Approving"); return false;
		}
		if((agentCorrection.costto == null || agentCorrection.costto == '' || agentCorrection.costto == undefined) && approveRejectType == 'APPROVE') {
			logger.logErrorNew("Select Level 1 'Cost to'"); return false;
		}
		if(agentCorrection.appr1remarks == null || agentCorrection.appr1remarks == '' || agentCorrection.appr1remarks == undefined ) {
			logger.logErrorNew("Enter Level 1 'Comment/Remarks'"); return false;
		}
		
		return true;
	}
	
	$scope.validateLevel2ApproveData = function(agentCorrection) {
		
		logger.clearNew();
		 
		 if(!$scope.validSecoundLevel(agentCorrection)) {
			return false;
		 }
		 
		 if ( $scope.agentCorrection.accountHeadCode == '20010001' && ($scope.agentCorrection.subAccountCode == null 
		              || $scope.agentCorrection.subAccountCode == '' || $scope.agentCorrection.subAccountCode == undefined)) {
		          logger.logErrorNew("Please select subAccountCode field"); return false;
		 }
		 
		 return true;
	}
	
	$scope.validateLevel2RejectData = function(agentCorrection) {
		
		logger.clearNew();

		if($scope.approveByL2 != agentCorrection.approvedBy2){
		    logger.logErrorNew("Please Update, Mail Id cannot not be changed when Rejecting"); return false;
		}

		if(agentCorrection.appr2remarks == null || agentCorrection.appr2remarks == '' || agentCorrection.appr2remarks == undefined ){
			logger.logErrorNew("Enter Level 1 'Comment/Remarks'"); return false;
		}
		
		return true;
	}
	
	$scope.popupConfirm = function() {
		$scope.confirmCloseVoyage();
	}

	$scope.popupCancel = function() {
		$scope.closeVoyageDelayReason = null;
		ngDialog.close();
	}
	
	
	// ------------------------------------------------------------------------
    
    
    $scope.approve = function(agentCorrectionForm, agentCorrection) {
        logger.clearNew();
        $scope.uploadcheck=false;
       
        
        // COMMENTED BY SUGAND - Claim Approval - Attachment missing error.
//        else{
//            if(agentCorrection.attachmentL1!='Y'){
//            logger.logError("Approval mail attachment is missing");return false;
//            }
//        }
      
       
        
        if ($scope.agentCorrection.filesl1.length > 0 || agentCorrection.attachmentL1=='Y') {
			var agentCorrectionId =  $scope.agentCorrection.agentCorrectionId;

            for(var i=0;i<$scope.filesl.length;i++){
                if($scope.filesl[i].name != null){
                    dataFiles = $scope.filesl[i];        
                    filepaths = $scope.agentCorrection.filesl1[i];                                                 
                    frmData.append("file", dataFiles);                                 
                    frmData.append("titlePath", filepaths);
                }else{
                    filepaths = $scope.agentCorrection.filesl1[i];                             
                    frmData.append("titlePath", filepaths);   
                }
           }
		   
		   frmData.delete("agentCorrectionId");
		   frmData.append("agentCorrectionId", agentCorrectionId);

            if($scope.filesl.length>0){
            $.ajax({
                type : "POST",
                url : "app/agent/updateuploadfilel1",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    
                    if (result.success == true) {
                    $scope.updateleveloneNew(agentCorrectionForm, agentCorrection);
                    
                    $scope.agentCorrection.approveStatus = "A";
                    $http.post('app/agent/approveLevelManual', $scope.agentCorrection).success(function(result) {
                        if (result.success == true) {
                            logger.logSuccess("Approved successfully!");
                            $scope.cancel();
                        }else if (result.errorMessage != '') {
                            logger.logErrorNew(result.errorMessage);
                        }
                        else {
                            logger.logErrorNew("Unable to claim. Please try again");
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    
                    }
                    
                    else {

                        logger.logErrorNew("Attachment is missing! Can't save the record")
                    }

                        
                }
            });
            }else{
                
                if ($scope.agentCorrection.filesl1.length > 0 || agentCorrection.attachmentL1=='Y') {
                $scope.updateleveloneNew(agentCorrectionForm, agentCorrection);
                
                $scope.agentCorrection.approveStatus = "A";
                $http.post('app/agent/approveLevelManual', $scope.agentCorrection).success(function(result) {
                    if (result.success == true) {
                        logger.logSuccess("Approved successfully!");
                        $scope.cancel();
                    }
                    else if (result.errorMessage != '') {
                        logger.logErrorNew(result.errorMessage);
                    }
                    else {
                        logger.logErrorNew("Unable to claim. Please try again");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
                }
                
                else {

                    logger.logErrorNew("Attachment is missing! Can't save the record")
                }

            }

        }
     // ADDED BY SUGAND - Claim Approval - Attachment missing error.

        else{
            $scope.updateleveloneNew(agentCorrectionForm, agentCorrection);
            
            $scope.agentCorrection.approveStatus = "A";
            $http.post('app/agent/approveLevelManual', $scope.agentCorrection).success(function(result) {
                if (result.success == true) {
                    logger.logSuccess("Approved successfully!");
                    $scope.cancel();
                }
                else if (result.errorMessage != '') {
                    logger.logErrorNew(result.errorMessage);
                }
                else {
                    logger.logErrorNew("Unable to claim. Please try again");
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        
 //if ($scope.uploadcheck) {}
        
    }
    
    
    
    
    
    
    $rootScope.uploadFilel1 = function(element) {
        $scope.excelfile = element.files[0];
        
        //special character with file name changes //
        var blob = $scope.excelfile.slice(0, $scope.excelfile.size, ''); 
        $scope.excelfile = new File([blob], $scope.excelfile.name.replaceAll("#","_"), {type: ''});
        console.log($scope.excelfile);
        // end //
    }
    $scope.filesl = [];
    $scope.agentCorrection.filesl1 = [{'':''}];
    $scope.adduploadfilesl1 = function() {
		logger.clearNew();
        debugger
        var obj = []
        $scope.agentCorrection.filesl1 = $scope.agentCorrection.filesl1;
    
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.agentCorrection.filesl1, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logErrorNew($scope.excelfile.name + " same file already added");
        } else {
            $scope.filesl.push($scope.excelfile);
            $scope.agentCorrection.filesl1.push({
                filename : $scope.excelfile.name,
                filepath : '',
                agentCorrectionId : ''
            });
      //      $scope.agentCorrection.files.push($scope.excelfile.name);

        }

    }
    
    
    
    
    $scope.deleteuploadfilesl1 = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete1 = [];
        $scope.add1 = [];
        
        $scope.tempfiles = $scope.agentCorrection.filesl1;     
         for(var i=0;i<$scope.tempfiles.length;i++){
             if(filename == $scope.tempfiles[i].filename){
                 $scope.delete1.push($scope.tempfiles[i]);
                 $scope.delete1 = [];
             }else{
                 $scope.add1.push($scope.tempfiles[i]);        
             }
             $scope.agentCorrection.filesl1 = $scope.delete1;
             $scope.agentCorrection.filesl1 = $scope.add1;
         }     

    }
    
$scope.secondapprove = function(agentCorrectionForm, agentCorrection) {
        logger.clearNew();
        $scope.uploadcheck=false;
        
        
if ($scope.agentCorrection.filesl2.length > 0 || agentCorrection.attachmentL2=='Y') {
            
            for(var i=0;i<$scope.filesl1.length;i++){
                var agentCorrectionId =  $scope.agentCorrection.agentCorrectionId;
                if($scope.filesl[i].name != null){
                    dataFiles = $scope.filesl2[i];        
                    filepaths = $scope.agentCorrection.filesl[i];                                                 
                    frmData.append("file", dataFiles);                                 
                    frmData.append("agentCorrectionId", agentCorrectionId);
                    frmData.append("titlePath", filepaths);
                }else{
                    filepaths = $scope.agentCorrection.filesl2[i];                             
                    frmData.append("titlePath", filepaths);
                    frmData.append("agentCorrectionId", agentCorrectionId);
                    
                }
           }
            if($scope.filesl.length>0){
            $.ajax({
                type : "POST",
                url : "app/agent/updateuploadfilel2",
                data : frmData,
                contentType : false,
                processData : false,
                success : function(result) {
                    
                    if (result.success == true) {
                    $scope.updateleveltwo(agentCorrectionForm, agentCorrection);
                    
                    $scope.agentCorrection.approveStatus = "A";
                    $http.post('app/agent/approveLevelManual', $scope.agentCorrection).success(function(result) {
                        if (result.success == true) {
                            logger.logSuccess("Approved successfully!");
                            $scope.cancel();
                        }else if (result.errorMessage != '') {
                            logger.logErrorNew(result.errorMessage);
                        }
                        else {
                            logger.logErrorNew("Unable to claim. Please try again");
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    
                    }
                    
                    else {

                        logger.logErrorNew("Attachment is missing! Can't save the record")
                    }

                        
                }
            });
            }else{
                
                if ($scope.agentCorrection.filesl2.length > 0 || agentCorrection.attachmentL2=='Y') {
                $scope.updateleveltwo(agentCorrectionForm, agentCorrection);
                
                $scope.agentCorrection.approveStatus = "A";
                $http.post('app/agent/approveLevelManual', $scope.agentCorrection).success(function(result) {
                    if (result.success == true) {
                        logger.logSuccess("Approved successfully!");
                        $scope.cancel();
                    }
                    else if (result.errorMessage != '') {
                        logger.logErrorNew(result.errorMessage);
                    }
                    else {
                        logger.logErrorNew("Unable to claim. Please try again");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
                }
                
                else {

                    logger.logErrorNew("Attachment is missing! Can't save the record")
                }

            }

        }
        
        //if ($scope.uploadcheck) {}
        
    }
    
    
    
    
    
    
    
    
    
    $rootScope.uploadFilel2 = function(element) {
        $scope.excelfile2 = element.files[0];
        
        //special character with file name changes //
        var blob = $scope.excelfile2.slice(0, $scope.excelfile2.size, ''); 
        $scope.excelfile2 = new File([blob], $scope.excelfile2.name.replaceAll("#","_"), {type: ''});
        console.log($scope.excelfile2);
        // end //
    }
    $scope.filesl = [];
    $scope.adduploadfilesl2 = function() {
		
		logger.clearNew();
        debugger
        var obj = []
        
        //$scope.agentCorrection.filesl2 =  $scope.agentCorrection.filesl2 ;
        
       /* $scope.agentCorrection.filesl2[{
            {filename :''},
            {filepath : ''},
            {agentCorrectionId : ''}
        }];*/
        
       
		
		if($scope.agentCorrection.filesl2 == undefined || $scope.agentCorrection.filesl2 == null) {
			$scope.agentCorrection.filesl2 =[] ;
		}
        //$scope.agentCorrection.filesl2 = $scope.agentCorrection.filesl2;
        if ($scope.checkundefined($scope.excelfile2)) {
            logger.logErrorNew("Please select the file");
        } else {
            obj = $filter('filter')($scope.agentCorrection.filesl2,{
                filename : $scope.excelfile2.name,
                filepath : '',
                agentCorrectionId : ''
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logErrorNew($scope.excelfile2.name + " same file already added");
        } else {
            $scope.filesl.push($scope.excelfile2);
            $scope.agentCorrection.filesl2.push({
                filename : $scope.excelfile2.name,
                filepath : '',
                agentCorrectionId : ''
            });
      //      $scope.agentCorrection.files.push($scope.excelfile.name);

        }

    }
    
    
    
    
    $scope.deleteuploadfilesl2 = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfiles1 = [];
        $scope.tempfiles2 = [];
        $scope.delete2 = [];
        $scope.add2 = [];
        
        $scope.tempfiles = $scope.agentCorrection.filesl2;     
         for(var i=0;i<$scope.tempfiles.length;i++){
             if(filename == $scope.tempfiles[i].filename){
                 $scope.delete2.push($scope.tempfiles[i]);
                 $scope.delete2 = [];
             }else{
                 $scope.add2.push($scope.tempfiles[i]);        
             }
             $scope.agentCorrection.filesl2 = $scope.delete2;
             $scope.agentCorrection.filesl2 = $scope.add2;
         }     

    }
    
    
    
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    

    $scope.updatelevelone = function(agentCorrectionForm, agentCorrection) {
        console.log(agentCorrection);        
        $scope.uploadcheck=false;
		logger.clearNew();
        if(agentCorrection.empLevel1 != null && agentCorrection.empLevel1 != '' && agentCorrection.empLevel1 != undefined ){
            
        }else{
            logger.logErrorNew("Enter Level 1 'Employee Name'");return false;
        }
        if(agentCorrection.approvedBy != null && agentCorrection.approvedBy != '' && agentCorrection.approvedBy != undefined ){
            
        }else{
            logger.logErrorNew("Enter Level 1 'To be Approved by'");return false;
        }
     
            
    /*    
        if(agentCorrection.filesl1 != null && agentCorrection.filesl1 != '' && agentCorrection.filesl1 != undefined ){

        }else{
               logger.logError("Approval mail attachment is missing");return false;
        }*/
           

        
        for(var i=0;i<$scope.filesl.length;i++){
            if($scope.filesl[i].name != null){
                dataFiles = $scope.filesl[i];        
                filepaths = $scope.agentCorrection.filesl1[i];                                                 
                frmData.append("file", dataFiles);
                frmData.append("titlePath", filepaths);
            }else{
                filepaths = $scope.agentCorrection.filesl1[i];                             
                frmData.append("titlePath", filepaths);
            }
       }
	   
	   var agentCorrectionId =  $scope.agentCorrection.agentCorrectionId;
	    frmData.delete("agentCorrectionId");
	   	frmData.append("agentCorrectionId", agentCorrectionId);
        if($scope.filesl.length>0){
        $.ajax({
            type : "POST",
            url : "app/agent/updateuploadfilel1",
            data : frmData,
            contentType : false,
            processData : false,
            success : function(result) {
                if (result.success == true) {
                    
                    $http.post('app/agent/updatelevel1', $scope.agentCorrection).success(function(result) {
                        if (result.success == true) {
                            
                            logger.logSuccess("Updated successfully!");
                            $scope.cancel();
                            
                        }
                        else {
                            logger.logErrorNew("Unable to claim. Please try again");
                        }
                    }).error(function(data) {
                        logger.logError("Error Please Try Again");
                    });
                    
                    
                
                }else {

                    logger.logErrorNew("Attachment is missing! Can't save the record")
                }
                    
            }
        });
        }else {
            
         //   if (agentCorrection.filesl1 != null && agentCorrection.filesl1 != '' && agentCorrection.filesl1 != undefined ) {
                
                $http.post('app/agent/updatelevel1', $scope.agentCorrection).success(function(result) {
                    if (result.success == true) {
                        
                        logger.logSuccess("Updated successfully!");
                        $scope.cancel();
                        
                    }
                    else {
                        logger.logErrorNew("Unable to claim. Please try again");
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
                
            
        /*    }else {

                logger.logError("Attachment is missing! Can't save the record")
            }*/
            
            
            
        }

    

       // if ($scope.uploadcheck) {} 

    }
    
    
    $scope.updateleveloneNew = function(agentCorrectionForm, agentCorrection) {
		logger.clearNew();
        console.log(agentCorrection);        
        if(agentCorrection.empLevel1 != null && agentCorrection.empLevel1 != '' && agentCorrection.empLevel1 != undefined ){
            
        }else{
            logger.logErrorNew("Enter Level 1 'Employee Name'");return false;
        }
        if(agentCorrection.approvedBy != null && agentCorrection.approvedBy != '' && agentCorrection.approvedBy != undefined ){
            
        }else{
            logger.logErrorNew("Enter Level 1 'To be Approved by'");return false;
        }
      
            
        
        
        $http.post('app/agent/updatelevel1', $scope.agentCorrection).success(function(result) {
            if (result.success == true) {
                

                    $http.post('app/agent/sendMailAgentl1', $scope.agentCorrection).success(function(result) {
                        if (result.success == true) {
                            logger.logSuccess("Mail Sent Successfully");
                            $scope.cancel();
                        }
                    });

                
                logger.logSuccess("Updated successfully!");
                //$scope.cancel();
                
            }
            else {
                logger.logErrorNew("Unable to claim. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
	$scope.updateleveltwo = async function(agentCorrectionForm, agentCorrection) {
	    logger.clearNew();
	    console.log(agentCorrection);

	    if ($scope.agentCorrection.accountHeadCode == '20010001' &&
	        (!$scope.agentCorrection.subAccountCode || $scope.agentCorrection.subAccountCode === '')) {
	        logger.logErrorNew("Please select subAccountCode field");
	        return;
	    }

	    try {
	        // If files present, upload them first
	        if ($scope.filesl.length > 0) {
	            const frmData = new FormData();
	            for (let i = 0; i < $scope.filesl.length; i++) {
	                const agentCorrectionId = $scope.agentCorrection.agentCorrectionId;
	                const dataFiles = $scope.filesl[i];
	                const filepaths = $scope.agentCorrection.filesl2[i];

	                if (dataFiles?.name) {
	                    frmData.append("file", dataFiles);
	                }
	                frmData.append("titlePath", filepaths);
	                frmData.append("agentCorrectionId", agentCorrectionId);
	            }

	            await new Promise((resolve, reject) => {
	                $.ajax({
	                    type: "POST",
	                    url: "app/agent/updateuploadfilel2",
	                    data: frmData,
	                    contentType: false,
	                    processData: false,
	                    success: function(result) {
	                        if (result.success) {
	                            resolve();
	                        } else {
	                            logger.logErrorNew("Attachment is missing! Can't save the record");
	                            reject("Attachment missing");
	                        }
	                    },
	                    error: function(err) {
	                        logger.logError("File upload failed");
	                        reject(err);
	                    }
	                });
	            });
	        }

	        // Now call updatelevel2 API
	        await $http.post('app/agent/updatelevel2', $scope.agentCorrection)
	            .then(function(response) {
	                if (response.data.success) {
	                    logger.logSuccess("Updated successfully!");
	                } else {
	                    logger.logErrorNew("Unable to claim. Please try again");
	                    throw new Error("Claim failed");
	                }
	            });

	        // Set approvedBy and send mail
	        $scope.agentCorrection.approvedBy = agentCorrection.approvedBy2;
	        $http.post('app/agent/sendMailAgentl2', $scope.agentCorrection)
	            .then(function(response) {
	                if (response.data.success) {
	                    logger.logSuccess("Mail Sent Successfully");
	                    $scope.cancel();
	                } else {
	                    logger.logErrorNew("Mail sending failed");
	                    throw new Error("Mail failed");
	                }
	            });

	    } catch (err) {
	        console.error("Error in updateleveltwo: ", err);
	    }
	}
    
    
    
    
    
    $scope.claimEmp = "";
    $scope.isAgent = true;
    $http.get('app/agent/getlist').success(function(data) {
        if (data != null) {
            debugger;

            $scope.useremail = data.userId;
            $scope.userId = data.empId;
            $scope.claimEmp = data.soaCustomerList[0].claimEmplist;
            
            if (data.userAgent == 'True') {

                $scope.isAgent = false;
                angular.forEach($scope.rowCollection, function(value, key) {
                    if (value.level1Approval == 'Level One Approved') {
                        value.level1Approval = 'Pending'
                    }
                });

            }

            angular.forEach($scope.rowCollection, function(value, key) {/*

                if (value.status == 'Pending') {

                    if (value.level2Approval == 'Pending') {

                        if (value.level1Approval == 'Pending') {

                            value.status = value.status

                        } else {

                            value.status = value.level1Approval
                        }

                    } else {

                        $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                            // value.status = value.level2Approval + " by " +
                            // data.approverName
                            value.status = value.level2Approval

                        });

                    }

                } else {

                    // value.status = value.status;

                    $http.get('app/agent/getApproverName?agentCorrectionId=' + value.agentCorrectionId).success(function(data) {

                        // value.status = value.status + " by " +
                        // data.approverName
                        value.status = value.status

                    });

                }
                if (value.mdaNo != null && value.mdaNo != "") {

                    $scope.claim.isMdaNo = 'True'

                }

            */});

        }

    });
    
    
   /* 
    
    
    $scope.excelfile = "";
    $scope.filesl1 = [];
    $scope.agentCorrection.filesl1 = [
        { 
            "filename": "",
            "filepath": "",
            "agentCorrectionId": ""
        }
    ];
    
    $rootScope.uploadFilel1 = function(element) {
        $scope.excelfile = element.files[0];        
    }
    
    
    
    $scope.filesl1 = [];
    $scope.agentCorrection.filesl1 = [];
    
    $scope.adduploadfilesl1 = function() {
        debugger
        var obj = []
    
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.agentCorrection.filesl1, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + "same file already added");
        } else {
            $scope.filesl1.push($scope.excelfile);            
            $scope.agentCorrection.filesl1.push($scope.excelfile.name);
           //$scope.agentCorrection.filesl1.push($scope.excelfile);
            $scope.agentCorrection.filesl1 = [
                { 
                    "filename": "",
                    "filepath": "",
                    "agentCorrectionId": ""
                }
            ];
            
            $scope.getfiles = [
                { 
                    "filename": $scope.excelfile.name,
                    "filepath": "",
                    "agentCorrectionId": ""
                }
            ];
            console.log($scope.getfiles);
          //  $scope.agentCorrection.filesl1.push($scope.getfiles);

        }
        console.log($scope.excelfile);
        console.log($scope.agentCorrection.filesl1);
    }
    
    
    */
    
    
    
    
    
  

    $scope.reject = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
        
        $scope.agentCorrection.approveStatus = "A";
        $http.post('app/agent/rejectLevelManual', $scope.agentCorrection).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Rejected successfully!");
                $scope.cancel();

            }

            else {
                logger.logErrorNew("Unable to claim. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }

    $scope.secondapprove = async function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();

        var valid=true;
       
        
        
        if(valid){
            
            $scope.agentCorrection.vesselCode1=agentCorrection.vesselCode1;
            $scope.agentCorrection.voyageCode1=agentCorrection.voyageCode1;
            
        await $scope.updateleveltwo(agentCorrectionForm, agentCorrection);
        $scope.agentCorrection.approveStatus = "A";

        $http.post('app/agent/approveLevelManual2', $scope.agentCorrection).success(function(result) {

            if (result.success == true) {
                debugger
                /*if ($scope.agentCorrection.approveDate != "" ) {
                    $http.post('app/mdaaccounting/approveClaim', $scope.agentCorrection).success(function(datas) {
                        if (datas.success) {
                            // $location.path('/controlscreen/mdalist');
                            logger.logSuccess("Claim Approved successfully");
                            
                            $state.go('app.finance.transaction.disbursementaccounting.mda');
                            
                            $state.go('app.finance.transaction.disbursementaccounting.mdaView', {
                                agentCod : $scope.mdaAccounting.supplierCode,
                                month : $scope.mdaAccounting.month,
                                year : $scope.mdaAccounting.year,
                                companyCode : $scope.mdaAccounting.companyCode,
                                companyName : 'MARSALINER-FDR'
                            });
                            
                            
                            
                        } else {
                            logger.logError("Unable to approve");
                        }
                    }).error(function(datas) {
                        logger.logError("Error Please Try Again");
                    });
                } else
                    logger.logError("Please choose Approve Date and enter Description");*/

                logger.logSuccess("Second Level Approved successfully!");
                logger.logSuccess("Claim Approved successfully");
                $scope.cancel();

            }

            else {
                logger.logErrorNew("Unable to claim. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
        }

    }

    $scope.validSecoundLevel = function(agentCorrection) {
		
		logger.clearNew();
       
        var test=true;
        if($scope.approveByL2 != agentCorrection.approvedBy2){
            logger.logErrorNew("Please Update, Mail Id cannot not be changed when Approving");
            test=false;
        }
        
        if(agentCorrection.accountHeadCode != null && agentCorrection.accountHeadCode != '' && agentCorrection.accountHeadCode != undefined ){
            
        }else{
            logger.logErrorNew("Select Account Head");
            test=false;
        }
        
        
        if(agentCorrection.approveDate != null && agentCorrection.approveDate != '' && agentCorrection.approveDate != undefined ){
            
            
        }else{
            logger.logErrorNew("Select Approve Date");
            test=false;
        }
        
        
        if(agentCorrection.voyageCode1 != null && agentCorrection.voyageCode1 != '' && agentCorrection.voyageCode1 != undefined ){
            
            
        }else{
            logger.logErrorNew("Please select Voyage");
            test=false;
        }
        
        if(agentCorrection.appr2remarks != null && agentCorrection.appr2remarks != '' && agentCorrection.appr2remarks != undefined ){
            
            
        }else{
            logger.logErrorNew("Please select Comment/Remarks");
            test=false;
        }
        
        
        return test;
        
    }
    
    $scope.secondreject = function(agentCorrectionForm, agentCorrection) {
		
		logger.clearNew();
		
		// ---------------------------------------------------

        $scope.agentCorrection.approveStatus = "A";
        $http.post('app/agent/rejectLevelManual2', $scope.agentCorrection).success(function(result) {

            if (result.success == true) {

                logger.logSuccess("Second Level Rejected successfully!");
                $scope.cancel();

            }

            else {
                logger.logErrorNew("Unable to claim. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    
    $scope.mySplit = function(string, nb) {
        var array = string.split('-----');
        return array[nb];
    }
    
    // ADDED BY SUNDAR FOR TC & BC VALIDATION FOR EDIT PAGE
    
    $scope.tcToBcHdrAmtCalculation = function(tcAmount) {
        debugger;
        if (tcAmount != undefined && tcAmount != 0 && tcAmount != '') {
            if ($scope.agentCorrection.exchangeRate != undefined && $scope.agentCorrection.exchangeRate != 0 && $scope.agentCorrection.exchangeRate != "") {
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
            } else {
                $scope.agentCorrection.exchangeRate = 1;
                var bcAmt = Number((parseFloat(tcAmount) / $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.bcAmount = parseFloat($scope.checkIsNaN(bcAmt)).toFixed(2);
                $scope.calculateExchageRateHdr($scope.agentCorrection.exchangeRate);
            }
        }

    }

    $scope.bcToTcHdrAmtCalculation = function(bcAmount) {

        if (bcAmount != undefined && bcAmount != 0 && bcAmount != '') {
            if ($scope.agentCorrection.tcAmount != undefined && $scope.agentCorrection.tcAmount != 0 && $scope.agentCorrection.tcAmount != "") {
                var tcAmount = Number((parseFloat($scope.agentCorrection.tcAmount) / parseFloat(bcAmount)));
                $scope.agentCorrection.exchangeRate = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(4);
                $scope.calculateExchageRateHdr($scope.agentCorrection.exchangeRate);
            } else if ($scope.agentCorrection.exchangeRate != undefined && $scope.agentCorrection.exchangeRate != 0 && $scope.agentCorrection.exchangeRate != "") {
                var tcAmount = Number((parseFloat(bcAmount) * $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
            } else {
                row.exchangeRate = 1;
                var bcAmount = Number((parseFloat(bcAmount) * $scope.agentCorrection.exchangeRate));
                $scope.agentCorrection.tcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
            }
        }
    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    
    $scope.$watch('agentCorrection.currencyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode=' + newValue).success(function(data) {
                if (data.success) {
                    $scope.agentCorrection.fromCurrency = data.fromCurrency;
                    $scope.agentCorrection.toCurrency = data.toCurrency;
                }
            }).error(function(data) {
            });

        }
    });
    
    $scope.calculateExchageRateHdr = function(excahgerate) {
		logger.clearNew();
        debugger;
        if (excahgerate > 0) {
            if(parseFloat(excahgerate) < $scope.agentCorrection.fromCurrency || parseFloat(excahgerate) > $scope.agentCorrection.toCurrency){
                logger.logErrorNew("Please Enter Exchange Rate Between "+$scope.agentCorrection.fromCurrency+" and "+
                        $scope.agentCorrection.toCurrency);       
                $scope.agentCorrection.exchangeRate=0;
            }
            else{
            if (isNaN(parseFloat($scope.agentCorrection.tcAmount, 10))) {
                debugger;
                if (isNaN(parseFloat($scope.agentCorrection.bcAmount, 10))) {
                    var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;

                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                    $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
                } else {
                    var tcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.bcAmount, 10)) ? 0 : $scope.agentCorrection.bcAmount) * parseFloat(excahgerate)) * 100) / 100;
                    $scope.agentCorrection.tcAmount = parseFloat(tcAmt).toFixed(2);
                }
            } else {
                var bcAmt = Math.floor(((isNaN(parseFloat($scope.agentCorrection.tcAmount, 10)) ? 0 : $scope.agentCorrection.tcAmount) / parseFloat(excahgerate)) * 100) / 100;
                $scope.agentCorrection.bcAmount = parseFloat(bcAmt).toFixed(2);
            }
        }
        } else {
            $scope.agentCorrection.bcAmount = parseFloat(0).toFixed(2);
        }

    }
    
    // END

});

app.controller('approveRejectPopupCtrl', function($scope, $stateParams, $rootScope, $http, logger, $log, ngDialog, $modal, $location, $filter, utilsService, $state, sharedProperties) {
	
	$scope.popupConfirm = function() {
		
		ngDialog.close();
		
		if($scope.level == 'LEVEL_ONE') {
			if($scope.approveRejectType == 'APPROVE') {
				// Approve level 1
				$scope.approve($scope.agentCorrectionForm, $scope.agentCorrectionTemp);
			} else {
				// Reject level 1
				$scope.reject($scope.agentCorrectionForm, $scope.agentCorrectionTemp)
			}
		}
		
		if($scope.level == 'LEVEL_TWO') {
			if($scope.approveRejectType == 'APPROVE') {
				// Approve level 2
				$scope.secondapprove($scope.agentCorrectionForm, $scope.agentCorrectionTemp);
			} else {
				// Reject level 2
				$scope.secondreject($scope.agentCorrectionForm, $scope.agentCorrectionTemp);
			}
		}
	}
})
