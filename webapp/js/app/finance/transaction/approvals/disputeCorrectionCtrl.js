app.controller('DisputeCorrectionListController', function($scope,$controller,$injector,toaster, $filter, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state) {
    $scope.currentURL = $location.protocol() + '://' + $location.host() + ':' + $location.port() + "/#" + $location.path();
    
    $scope.isAdd = false;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
   
    $scope.objsoa = {

        invoiceType : '',
        bulkInvoice : [],
        invoices : '',
        invoiceNumber : '',
        query : '',
        transactionNo : '',
        transactionDate : '',
        tcAmount : '',
        voyageCode : '',
        POL : '',
        POD : '',
        sailingDate : '',
        ageInDays : '',
        query : '',
        department : '',
        status : '',
        remarks : '',
        disputeId : '',
        createdBy : '',
        customer : '',
        payer : '',
        creditNoteNo : '',
        approveStatus : '',
        createdBy : '',
        userId : '',
        pendingDays : '',
        pendingDaysFlag : '',
        deptFlag:'',
        cnType:'', 
        files:[],
        

    }

    $http.post('app/dashboard/getUserObj').success(function(datas) {

        $scope.objsoa.userId = datas.userId;
        $scope.companyCode = datas.companyCode;
    }).error(function(datas) {
    });

    $http.get('app/dispute/getlist').success(function(data) {
        if (data != null) {
            debugger;
            
            
            //forloop
            for(var i =0;i<data.soaCustomerList.length;i++){
                var dateSplitted = data.soaCustomerList[i].transactionDate.split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted);
                console.log(dateSplitted +" : " +ms)
                data.soaCustomerList[i].transactionDate1=ms;
            }
               
            //forloop
            for(var i =0;i<data.soaCustomerList.length;i++){
                var dateSplitted = data.soaCustomerList[i].sailingDate.split("/").reverse().join("/");
                var  ms = Date.parse(dateSplitted);
                console.log(dateSplitted +" : " +ms)
                data.soaCustomerList[i].sailingDate1=ms;
            }
              
            
            
            

            $scope.rowCollection = data.soaCustomerList;
            for (i = 0; i <= $scope.rowCollection.length; i++) {
                if ($scope.rowCollection[i].status == 'P') {
                    $scope.rowCollection[i].status = 'Pending'
                } else if ($scope.rowCollection[i].status == 'C') {
                    $scope.rowCollection[i].status = 'Closed'
                } else {
                    $scope.rowCollection[i].status = 'Pending'
                }

                if ($scope.rowCollection[i].cnType == 'P') {
                    $scope.rowCollection[i].cnType = 'Partial CN'
                } else if ($scope.rowCollection[i].cnType == 'F') {
                    $scope.rowCollection[i].cnType = 'Full CN'
                } else if ($scope.rowCollection[i].cnType == 'A') {
                    $scope.rowCollection[i].cnType = 'Additional Debit Note'
                }  
                else {
                    $scope.rowCollection[i].cnType = ''
                }
                
                
                var ipendingDays = parseInt($scope.rowCollection[i].pendingDays)

                if (ipendingDays >= 3) {
                    $scope.rowCollection[i].pendingDaysFlag = 'N'
                } else {
                    $scope.rowCollection[i].pendingDaysFlag = 'Y'
                }
            }

            console.log($scope.rowCollection);
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.add = function() {
        debugger
        $location.path("/transaction/approvals/disputeCorrection/Add");

    };

    $scope.editRow = function(disputeId) {

        $location.url('/transaction/approvals/disputeCorrection/Edit/' + disputeId);
    };

    $scope.assigneeList = [];
    $http.get('app/dispute/assigneeList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.assigneeList = data;
        }
        
        
  
            

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.search = function(objsoa) {
	if($scope.objsoa.status == undefined || $scope.objsoa.status == ''){
	logger.logError("Please Select status!..");
} else {
	
        $http.post('app/dispute/searchByFilter', $scope.objsoa).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = [];
                $scope.rowCollection = data.lsearchList;
                for (i = 0; i <= $scope.rowCollection.length; i++) {
                    if ($scope.rowCollection[i].status == 'P') {
                        $scope.rowCollection[i].status = 'Pending'
                    } else if ($scope.rowCollection[i].status == 'C') {
                        $scope.rowCollection[i].status = 'Closed'
                    } else {
                        $scope.rowCollection[i].status = 'Pending'
                    }

                    var ipendingDays = parseInt($scope.rowCollection[i].pendingDays)

                    if (ipendingDays >= 3) {
                        $scope.rowCollection[i].pendingDaysFlag = 'N'
                    } else {
                        $scope.rowCollection[i].pendingDaysFlag = 'Y'
                    }
                }
                console.log($scope.rowCollection);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        }
    }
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

    $scope.statusListNew = [ {
        "id" : "P",
        "text" : "Pending"
    }, {
        "id" : "C",
        "text" : "Closed"
    }, {
        "id" : "A",
        "text" : "All"
    }

    ];

    $scope.view = function(payerCode) {
        $scope.tempId = payerCode;
        ngDialog.open({
            template : 'views/finance/approvals/disputeCorrectionView',
            scope : $scope,
            controller : $controller('disputeCorrectionViewPageCtrl', {
                $scope : $scope,
                data : $scope.rowCollection1,
                $http : $http,
                ngDialog : ngDialog,
                logger : logger,
                $injector : $injector,
                sharedProperties : sharedProperties,
                toaster : toaster,
                $rootScope : $rootScope
            }),
            closeByEscape : false,
        })

    }

    $scope.departmentList = [];
    $http.get('app/dispute/departmentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.createdByList = [];
    $http.get('app/dispute/createdByList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.createdByList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.update = function(collection, index) {
        $scope.supportMail.startDate = $('#txtstartDate').val();
        $scope.supportMail.endDate = $('#txtendDate').val();
        console.log("Collection ::" + collection);
        console.log("Index:" + index);
        $http.post('app/supportMail/update', $scope.displayedCollection[index]).success(function(result) {
            if (result == true) {
                ngDialog.close();
                logger.logSuccess("Updated Successfully");
                $scope.list();
            } else
                logger.logError("Updation failed")
        });
    }

    $scope.excelNew = function(exportExcelBean) {

        $scope.status = exportExcelBean.status;
        $scope.department = exportExcelBean.department;
        $scope.createdBy = exportExcelBean.createdBy;
        
        if($scope.status == undefined || $scope.status == ''){
	logger.logError("Please Select status!..");
} else {

        $http.post('app/dispute/generateExcelNew?status=' + $scope.status + '&department=' + $scope.department + '&createdBy=' + $scope.createdBy).success(function(response) {
            console.log(response);
            if (response == true) {
                $('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/DisputeTracker.xlsx" download="DisputeTracker.xlsx"></a>');
                $("#tbExcelExport").bind('click', function() {
                });
                $('#tbExcelExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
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

});

app.controller('DisputeCorrectionController', function($stateParams, $state, validationService, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, $window, $location, $filter, $timeout, validationService, toaster) {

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
    $scope.invHide = true;
    $scope.isCA= false;
    
    $scope.test = [];

    $scope.objsoa = {

        invoiceType : '',
        bulkInvoice : [],
        invoices : '',
        invoiceNumber : '',
        query : '',
        transactionNo : '',
        transactionDate : '',
        tcAmount : '',
        voyageCode : '',
        POL : '',
        POD : '',
        sailingDate : '',
        ageInDays : '',
        query : '',
        department : '',
        status : '',
        remarks : '',
        assignedTo : '',
        edit : false,
        disputeId : '',
        createdBy : '',
        customer : '',
        payer : '',
        cnApplicable:'',
        cnType:'',
         caNum:'',
	    deptChangeLog : []

    }
    
    if($rootScope.department != null && $rootScope.invoiceType != null && $rootScope.cnType != null){
        $scope.objsoa.department = $rootScope.department;
       $scope.objsoa.invoiceType = $rootScope.invoiceType;
       $scope.objsoa.cnType = $rootScope.cnType;
    }else if($rootScope.department != null && $rootScope.invoiceType != null){
        $scope.objsoa.department = $rootScope.department;
        $scope.objsoa.invoiceType = $rootScope.invoiceType;
       
    }else if($rootScope.department != null ){
        $scope.objsoa.department = $rootScope.department;      
       
    }

   
    
    

    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'P',
        text : 'Partial CN'
    }, {
        id : 'F',
        text : 'Full CN'
    },

    {
        id : 'A',
        text : 'Additional debit note'
    } ];
    
    $scope.statusList = [ {
        "id" : "P",
        "text" : "Pending"
    }, {
        "id" : "C",
        "text" : "Closed"
    }

    ];

    $scope.invoiceTypeList = [];

    var data4 = {
        'id' : 'Sel',
        'text' : 'Select'
    };

    $scope.invoiceTypeList.push(data4);

    var data = {
        'id' : 'GI',
        'text' : 'General Invoice'
    };

    $scope.invoiceTypeList.push(data);

    var data1 = {
        'id' : 'SI',
        'text' : 'Freight Invoice'
    };
    $scope.invoiceTypeList.push(data1);

    var data2 = {
        'id' : 'PHC',
        'text' : 'PHC Invoice'
    };

    $scope.invoiceTypeList.push(data2);

    var data3 = {
        'id' : 'CN',
        'text' : 'Credit Note'
    };

    $scope.invoiceTypeList.push(data3);

    var data4 = {
        'id' : 'DN',
        'text' : 'Debit Note'
    };

    $scope.invoiceTypeList.push(data4);

    $scope.$watch('objsoa.invoiceType', function(newValue, oldValue) {
        
        //check value for invoice
        if($scope.objsoa.invoiceNumber != null && $scope.objsoa.invoiceNumber != ''){
          
              $rootScope.department =   $scope.objsoa.department;
              $rootScope.invoiceType =  $scope.objsoa.invoiceType;
              $rootScope.cnType =  $scope.objsoa.cnType
              $state.reload();           
        }
       
        $scope.invoiceList = [];
        if (newValue == 'GI' || newValue == 'SI' || newValue == 'PHC' || newValue == 'CN' || newValue == 'DN') {
            $scope.invHide = false;
            
            $timeout(function() {
                          
            $('#invoiceNumber').selectivity({
                ajax : {
                    url : 'app/dispute/getSOAConsolidatedReport?vocuherType=' + newValue,
                    dataType : 'json',
                    minimumInputLength : 3,
                    maximumInputLength : 10,
                    quietMillis : 250,                   
                   

                    params : function(term, offset) {
                        if (!isNaN(Number(term)) || term.length <= 20) {
                            return {
                                invNo : term,
                                page : 1 + Math.floor(offset / 30)
                            };
                        } else {

                        }

                    },
                    processItem : function(item) {
                        return {
                            id : item.id,
                            text : item.text
                        };
                    },
                    results : function(data, offset) {
                        return {
                            results : data,
                            more : (offset + data.length > data.total_count)
                        };
                    }
                },
                allowClear : true,
                placeholder : ' ',
                showSearchInputInDropdown : false,
                templates : {
                    resultItem : function(item) {
                        return ('<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>');
                    }
                }
            });

            $('#invoiceNumber').on('selectivity-selected', function(obj) {
                $scope.objsoa.invoiceNumber = obj.id;
            });
            $('#invoiceNumber').find(':text').blur(function() {
                var value = $(this).val();
                if (!angular.isDefined(value)) {
                    $scope.objsoa.invoiceNumber = '';
                }
            });
            
            
            
            

            if (newValue == 'GI') {
                angular.forEach($scope.outStandingList, function(row, index) {
                    debugger;
                    if (row.id.indexOf(newValue) > -1) {
                        var obj = {
                            'id' : row.id,
                            'text' : row.text
                        }
                        $scope.invoiceList.push(obj);
                    }
                });
                console.log($scope.invoiceList);
            } else if (newValue == 'SI') {
                angular.forEach($scope.outStandingList, function(row, index) {
                    debugger;
                    if (row.id.indexOf(newValue) > -1) {
                        var obj = {
                            'id' : row.id,
                            'text' : row.text
                        }
                        $scope.invoiceList.push(obj);
                    }
                });
                console.log($scope.invoiceList);
            } else if (newValue == 'PHC') {
                angular.forEach($scope.outStandingList, function(row, index) {
                    debugger;
                    if (row.id.indexOf(newValue) > -1) {
                        var obj = {
                            'id' : row.id,
                            'text' : row.text
                        }
                        $scope.invoiceList.push(obj);
                    }
                });
                console.log($scope.invoiceList);
            } else if (newValue == 'CN') {
                angular.forEach($scope.outStandingList, function(row, index) {
                    debugger;
                    if (row.id.indexOf(newValue) > -1) {
                        var obj = {
                            'id' : row.id,
                            'text' : row.text
                        }
                        $scope.invoiceList.push(obj);
                    }
                });
                console.log($scope.invoiceList);
            } else if (newValue == 'DN') {
                angular.forEach($scope.outStandingList, function(row, index) {
                    debugger;
                    if (row.id.indexOf(newValue) > -1) {
                        var obj = {
                            'id' : row.id,
                            'text' : row.text
                        }
                        $scope.invoiceList.push(obj);
                    }
                });
                console.log($scope.invoiceList);
            }

            console.log($scope.invoiceList);
            
        } , 100);
        }
    });
    
    
  

    $scope.outStandingList1 = [];

    $scope.departmentList = [ 
                    {
                        id : 'DP013',
                        text : 'PRICING'
                    },
                    {
                        id : 'DP016',
                        text : 'BILLING'
                    },
            
                    {
                        id : 'DP003',
                        text : 'Customer Service'
                    },
                    {
                        id : 'DP002',
                        text : 'OPERATION'
                    },
                    {
                        id : 'DP018',
                        text : 'Ind agents'
                    },
                    {
                        id : 'DP019',
                        text : 'SIN AGENTS'
                    },
                    {
                        id : 'DP020',
                        text : 'Management'
                    },
                    {
                        id : 'DP021',
                        text : 'TDR Team'
                    },
                    {
                        id : 'DP008',
                        text : 'Sales'
                    },
                    {
                        id : 'DP015',
                        text : 'TRADE'
                    },
                    {
                        id : 'DP022',
                        text : 'TENDER'
                    },
                    {
                        id : 'DP023',
                        text : 'RED SEA'
                    }

                  ];
    
    
/*    
    //CA number List  
    $scope.CaNumList = [];
    $http.get('app/dispute/caNumList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.CaNumList = data;
        } 
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
        
$scope.$watch('objsoa.department',function(newValue, oldValue) {
  if (newValue == 'DP003' || newValue == 'DP002') 
          {
              $scope.isCA= true;
          }
  else
          {
              $scope.isCA= false;
          }
    });*/  
    
   
    
   /* $http.get('app/dispute/departmentList').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
*/
    
    $scope.view = function() {
                $http.get('app/dispute/getDisputedList?invoiceNumber=' + $scope.objsoa.invoiceNumber + '&&invoiceType=' + $scope.objsoa.invoiceType).success(function(data) {
                    if (data != null) {

                        $scope.outStandingList1 = data.lCustomerReportList;                                     
                        data.lCustomerReportList.disputeId = $scope.objsoa.department
                        $rootScope.dataDispute = data.lCustomerReportList;
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
                
    }
    
    $scope.reset = function() {
        $state.reload();
    }
   

    $scope.edit = false;

    var disputeId = $stateParams.disputeId;

    if (disputeId == undefined) {
        /*
         * var accountHeadCode = $scope.accountHeadData.accountHeadCode; var
         * accountHeadName = $scope.accountHeadData.accountHeadName; var
         * subGroupAccountCode = $scope.accountHeadData.subGroupAccountCode; var
         * description = $scope.accountHeadData.description; var type =
         * $scope.accountHeadData.type; var
         * subGroupAccountName=$scope.accountHeadData.subGroupAccountName;
         */
        $scope.objsoa.edit = true;

    } else {
        $http.post('app/dispute/edit', disputeId).success(function(result) {

            if (result.edit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("Editing result :::::::::::::::::viewwwwwwwwwwww::::::::::::::::::::::::   ");
                console.log(result);
                $scope.objsoa.department = result.department;
                $scope.objsoa.departmentId = result.departmentId;
                $scope.objsoa.transactionNo = result.transactionNo;
                $scope.objsoa.transactionDate = result.transactionDate;
                $scope.objsoa.tcAmount = result.tcAmount;
                $scope.objsoa.bcAmount = result.bcAmount;
                $scope.objsoa.vessel = result.vessel;
                $scope.objsoa.voyageCode = result.voyageCode;
                $scope.objsoa.pod = result.pod;
                $scope.objsoa.pol = result.pol;
                $scope.objsoa.sailingDate = result.sailingDate;
                $scope.objsoa.ageInDays = result.ageInDays;
                $scope.objsoa.query = result.query;
                $scope.objsoa.disputeId = result.disputeId;
                $scope.objsoa.createdBy = result.createdBy;
                $scope.objsoa.invoiceType = result.invoiceType;
                $scope.objsoa.status = result.status;
                $scope.objsoa.customer = result.customer;
                $scope.objsoa.payer = result.payer;
                $scope.objsoa.cnType=result.cnType;
                $scope.objsoa.edit = true;
                $scope.objsoa.files=result.files;
				$scope.objsoa.deptChangeLog = result.deptChangeLog;
                if ($stateParams.disputeId == undefined || $stateParams.disputeId == null || $stateParams.disputeId == "") {

                    $stateParams.disputeId = $location.search().disputeId
                }
            }
            $http.post('app/dispute/cnrequest', $scope.objsoa.transactionNo).success(function(result) {
                if (result.creditNoteNo != null) {
                    $scope.objsoa.creditNoteNo = result.creditNoteNo;
                } else {
                    $scope.objsoa.creditNoteNo = null;
                }

                console.log($scope.objsoa.creditNoteNo);

            });
        }).error(function(data) {
            console.log("data" + data);
        });
    }

    $scope.creditNote = function() {
        debugger

        $http.post('app/dispute/update', $scope.objsoa).success(function(result) {
            if (result.success) {
                $http.post('app/dispute/cnrequest', $scope.objsoa.transactionNo).success(function(result) {
                   
                    if($scope.objsoa.cnType==""||$scope.objsoa.cnType==null){
                        $scope.objsoa.cnType = null;
                    }
                    if (result.edit == true) {
                        debugger
                        $location.path("/reports/finance/disputeCNreAdd/" + $scope.objsoa.transactionNo+"/"+$scope.objsoa.cnType);
                        
                        
                    } else {
                         logger.logError("Credit Note Number already approved");
                        $scope.objsoa.creditNoteNo = result.creditNoteNo;
                        if (result.status == 'Y') {
                            $scope.objsoa.approveStatus = "Approved";
                        } else {
                            $scope.objsoa.approveStatus = " ";
                        }
                    }

                })

                // $state.go("app.finance.controlscreen.loanMaster");
            } else {
                logger.logError("Error!Please try again");
            }
        })

    };

    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }

    $scope.files = [];
    $scope.objsoa.files = [];
    $scope.downloadNewFile = function(id) {
        debugger;
        $("#tbnewExport" + id).bind('click', function() {
            // alert('clicked');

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
    
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.objsoa.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if ($scope.checkundefined($scope.objsoa.files)) {
                $scope.objsoa.files = [];
            }
            $scope.objsoa.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                disputeCode : ''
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

        angular.forEach($scope.objsoa.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.objsoa.files = $scope.tempfilename;

    }

    
    
   /* $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.objsoa.files, {
                filename : $scope.excelfile.name
            }, true);
        }



 $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.objsoa.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.objsoa.files = $scope.tempfilename;

    }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if ($scope.checkundefined($scope.objsoa.files)) {
                $scope.objsoa.files = [];
            }
            $scope.objsoa.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
               robid : ''
            });

        }

    }*/
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.sendSOA = function(disputeForm, rowCollection) {
        console.log($rootScope.dataDispute[0]);
        
        
        $rootScope.dataDispute[0].department  = $scope.objsoa.department;
        $rootScope.dataDispute[0].companytype = $scope.objsoa.invoiceType;
        $rootScope.dataDispute[0].cnType = $scope.objsoa.cnApplicable; 
        $rootScope.dataDispute[0].cnApplicable = $scope.objsoa.cnType;
        $rootScope.dataDispute[0].files =  $scope.objsoa.files;
        
        $http.post('app/dispute/save', $rootScope.dataDispute[0]).success(function(result) {
            if (result.success) {
                $rootScope.dataDispute[0].disputeId= result.disputeCode;
                if ($scope.files.length > 0) {
                    
                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("disputeId", result.disputeCode);
                        $.ajax({
                            type : "POST",
                            url : "app/dispute/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                logger.logSuccess("File Saved successfully!");
                               
                            }
                        });
                    });

                }

                $http.post('app/dispute/sendMail', $rootScope.dataDispute[0]).success(function(data) {

                    if (data.success == true) {
                        logger.logSuccess("Mail Sent successfully!");
                        $state.go('app.finance.transaction.approvals.disputeCorrection');

                        // $scope.getPaymentOrderList();
                    } else {
                        logger.logError("Mail Sent unSuccesfull");

                    }
                })
                // $state.go("app.finance.controlscreen.loanMaster");
            } else {
                logger.logError("Already Dispute created for this invoice.");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
    }

    $scope.update = function(objsoa) {
        debugger

        console.log($rootScope.dataDispute[0]);

        $http.post('app/dispute/update', $scope.objsoa).success(function(result) {
            if (result.success) {
                logger.logSuccess("Updated Successfully");
                if ($scope.files.length > 0) {
                    
                    angular.forEach($scope.files, function(files, index) {
                        var frmData = new FormData();
                        frmData.append("file", files);
                        frmData.append("disputeId",  $stateParams.disputeId );
                        $.ajax({
                            type : "POST",
                            url : "app/dispute/saveuploadfile",
                            data : frmData,
                            contentType : false,
                            processData : false,
                            success : function(result) {
                                logger.logSuccess("File Saved successfully!");
                                //$state.go('app.operations.loading.robCodRequestFormat');
                            }
                        });
                    });

                }
                // $state.go('app.reports.finance.CNRequestAdd');
                $state.go('app.finance.transaction.approvals.disputeCorrection');
                // $state.go("app.finance.controlscreen.loanMaster");
            } else {
                logger.logError("Unable to Update. Please try again");
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        if ($scope.objsoa.status == 'C') {
            $http.post('app/dispute/replyMail', $scope.objsoa).success(function(data) {

                if (data.success == true) {
                    logger.logSuccess("Mail Sent successfully!");
                    // $scope.getPaymentOrderList();
                } else {
                    logger.logError("Mail Sent unSuccesfull");

                }
            })

        }

    }

    $scope.chequeview;

    $scope.cancel = function() {
        $location.path("/transaction/approvals/disputeCorrection/List");
        
        //delete rootScope
        $rootScope.department = null;         
        $rootScope.invoiceType = null;        
        $rootScope.cnType = null;
        
    }

    $scope.Back = function() {
        $state.go("app.finance.transaction.approvals.disputeCorrection");

    }
    $scope.correctionApprove = function() {
        debugger

        $http.post('app/dispute/update', $scope.objsoa).success(function(result) {
            if (result.success) {
                /*
                 * $http.post('app/dispute/cnrequest',
                 * $scope.objsoa.transactionNo).success(function(result) {
                 * if(result.edit==true){
                 */
                loadingSummary = $scope.objsoa;
                $state.go('app.operations.loading.disputeloadingsummaryCorrection', ({
                    'voyage' : $scope.objsoa.voyageCode,
                    'pol' : $scope.objsoa.pol,
                    'pod' : $scope.objsoa.pod,
                    'vessel' : $scope.objsoa.vessel,
                    'slot' : '',
                    'method' : 'correctionAdvice',
                    'stack' : '',
                    'invoiceno' : $scope.objsoa.transactionNo
                }));
                // $scope.getViewCorrectionAdvice(loadingSummary);

                /*
                 * var url='/#/'+$stateParams.tenantid+
                 * '/reports/finance/generalLedgeraccountgroup?companyId='+$scope.companyId+'&subGroupCode='+$scope.subGroupCode+'&groupCode='+$scope.groupCode+'&id='+$scope.id+'&fromDate='+$scope.fromDate+'&toDate='+$scope.toDate;
                 */
                // $location.path("/operations/loading/disputeloadingsummaryCorrection?invoiceno="
                // + $scope.objsoa.transactionNo +'&vesselCode='
                // +$scope.objsoa.vessel + '&voyage=' + $scope.objsoa.voyageCode
                // +'&pol='+ $scope.objsoa.pol + '&pod='+$scope.objsoa.pod );
                /*
                 * } else { //logger.logError("Credit Note Number already
                 * approved"); $scope.objsoa.creditNoteNo = result.creditNoteNo;
                 * if (result.status == 'Y') { $scope.objsoa.approveStatus =
                 * "Approved"; } else { $scope.objsoa.approveStatus = " "; } } })
                 */

                // $state.go("app.finance.controlscreen.loanMaster");
            } else {
                logger.logError("Error!Please try again");
            }
        });

    };
});

app.controller('disputeCorrectionViewPageCtrl', function($scope, $timeout, $stateParams, $filter, $rootScope, $http, $location, logger, $state, ngDialog, $injector) {
    $scope.itemsByPage = 150;
    $http.get('app/dispute/getViewData?department=' + $scope.tempId).success(function(result) {
        $scope.rowCollection1 = result.departmentDetailList;

    })

    $scope.cancel = function() {
        $location.path("/reports/receivable/chequeDepoCollection");
    };

});
