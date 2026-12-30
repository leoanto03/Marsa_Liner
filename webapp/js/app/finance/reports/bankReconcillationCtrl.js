'use strict';
app.controller('bankReconcillationCtrl', function($scope, $window, $rootScope, $location, $http, logger,toaster, $log, ngDialog, $modal, utilsService,$state,ListService,sharedProperties) 
        {
//    $rootScope.rowCollectionDraft=[];
//    console.log($rootScope.rowCollectionDraft);
    $scope.isReconcileList=false;
    $scope.isUploadedList=false;
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.selectAll =false;
    $scope.bankReconcile = {
            fromDate : '',
            toDate : '',
            bankCode : '',
            validFromDate:'',
            validToDate:''
        };
    $scope.BankList = [];
    $scope.excelfile=[];
    
    $('#from_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#to_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    var today = new Date();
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
    $scope.bankReconcile.toDate = today;
    $scope.bankReconcile.fromDate = today;
    
    $scope.dataList = ListService.getCashBankList();
    $scope.dataList.then(function(bankLists){
        $scope.BankList = bankLists;
        console.log($scope.BankList);
    });

    // helper — returns "BankName (DD/MM/YYYY to DD/MM/YYYY)"
    var _noRecordsMsg = function(label) {
        var bankName = $scope.bankReconcile.bankCode || '';
        angular.forEach($scope.BankList, function(b) {
            if (b.bankCode == $scope.bankReconcile.bankCode) bankName = b.bankName;
        });
        var from = $scope.bankReconcile.validFromDate || $scope.bankReconcile.fromDate;
        var to   = $scope.bankReconcile.validToDate   || $scope.bankReconcile.toDate;
        return "No " + label + " found for " + bankName + " (" + from + " to " + to + ").";
    };
    
     $scope.selectAllrows = function(flag) {
        debugger;

        if ($scope.rowCollection.length > 0) {
            if (flag) {
                angular.forEach($scope.rowCollection, function(row, index) {
                    row.select = true;
                });
            }else{
                angular.forEach($scope.rowCollection, function(row, index) {
                    row.select = false;
                });
            }
        } else {
            if (flag) {
            $scope.selectAll = false;
            logger.logError(_noRecordsMsg("records"));
            }

        }

    }

     $scope.getReconcileListdraft = function() {
         $scope.bankReconcile.fromDate = $("#fromdate").val();
         $scope.bankReconcile.toDate = $("#todate").val();
         $location.url('/reports/bankreconcillation/draft?fromDate='+$scope.bankReconcile.fromDate+'&toDate='+$scope.bankReconcile.toDate+'&bankCode='+$scope.bankReconcile.bankCode);
        /* if($scope.bankReconcile.fromDate =="" ||  $scope.bankReconcile.toDate=="" || (angular.equals($scope.bankReconcile.fromDate, $scope.bankReconcile.toDate))){
             logger.logError("Please select valid date range!...");    
         }else{
         $location.url('/reports/bankreconcillation/draft?fromDate='+$scope.bankReconcile.validFromDate+'&toDate='+$scope.bankReconcile.validToDate+'&bankCode='+$scope.bankReconcile.bankCode);
     }*/
         }
    
    $scope.getDiffernceList = function() {
        debugger;
        $scope.selectAll = false;
        $scope.isReconcileList=false;
        $scope.isUploadedList=false;
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.bankReconcile.fromDate = $("#fromdate").val();
        $scope.bankReconcile.toDate = $("#todate").val();
        if($scope.bankReconcile.fromDate =="" ||  $scope.bankReconcile.toDate=="" || (angular.equals($scope.bankReconcile.fromDate, $scope.bankReconcile.toDate))){
            logger.logError("Please select valid date range!...");    
        }else if($scope.bankReconcile.bankCode==""){
            logger.logError("Please select Bank!...");    
        }else{
        $scope.bankReconcile.validFromDate =$scope.bankReconcile.fromDate;
        $scope.bankReconcile.validToDate= $scope.bankReconcile.toDate;
        var url = 'app/bankReconcillation/getDifferenceList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        url=url+'&fromDate='+$scope.bankReconcile.validFromDate+'&toDate='+$scope.bankReconcile.validToDate+'&bankCode='+$scope.bankReconcile.bankCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection =data.lDifferenceResultList;
                
                if(data.lDifferenceResultList.length==0){
                    logger.logError(_noRecordsMsg("difference records"));
                }
            }else{
                logger.logError("Some errors occured.Please try again!...");
            }
        });
        }
    };
    //actual list
    $scope.getReconcileList = function() {
        debugger;
        $scope.isReconcileList=true;
        $scope.isUploadedList=false;
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        $scope.bankReconcile.fromDate = $("#fromdate").val();
        $scope.bankReconcile.toDate = $("#todate").val();
        if($scope.bankReconcile.fromDate =="" ||  $scope.bankReconcile.toDate=="" || (angular.equals($scope.bankReconcile.fromDate, $scope.bankReconcile.toDate))){
            logger.logError("Please select valid date range!...");    
        }else{
        $scope.bankReconcile.validFromDate =$scope.bankReconcile.fromDate;
        $scope.bankReconcile.validToDate= $scope.bankReconcile.toDate;
        var url = 'app/bankReconcillation/getReconcileList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        url=url+'&fromDate='+$scope.bankReconcile.validFromDate+'&toDate='+$scope.bankReconcile.validToDate+'&bankCode='+$scope.bankReconcile.bankCode;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.rowCollection = data.lDifferenceResultList;
                if(data.lDifferenceResultList.length==0){
                    logger.logError(_noRecordsMsg("reconciled records"));
                }
            }else{
                logger.logError("Some errors occured.Please try again!...");
            }
        });
        }
    };

    //draft list

    //uploaded bank statements list
    $scope.getUploadedStatements = function() {
        $scope.isReconcileList = false;
        $scope.isUploadedList = true;
        $scope.selectAll = false;
        $scope.rowCollection = [];
        $scope.bankReconcile.fromDate = $("#fromdate").val();
        $scope.bankReconcile.toDate = $("#todate").val();
        if($scope.bankReconcile.fromDate == "" || $scope.bankReconcile.toDate == "" || (angular.equals($scope.bankReconcile.fromDate, $scope.bankReconcile.toDate))){
            logger.logError("Please select valid date range!...");
        } else if($scope.bankReconcile.bankCode == ""){
            logger.logError("Please select Bank!...");
        } else {
            $scope.bankReconcile.validFromDate = $scope.bankReconcile.fromDate;
            $scope.bankReconcile.validToDate = $scope.bankReconcile.toDate;
            var url = 'app/bankReconcillation/getUploadedStatements?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
            url = url + '&fromDate=' + $scope.bankReconcile.validFromDate + '&toDate=' + $scope.bankReconcile.validToDate + '&bankCode=' + $scope.bankReconcile.bankCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.rowCollection = data.lDifferenceResultList;
                    if(data.lDifferenceResultList.length == 0){
                        logger.logError(_noRecordsMsg("uploaded statements"));
                    }
                } else {
                    logger.logError("Some errors occured.Please try again!...");
                }
            });
        }
    };

    $scope.openFileModal = function () {
        var isOpenModal=false;
        $scope.bankReconcile.fromDate = $("#fromdate").val();
        $scope.bankReconcile.toDate = $("#todate").val();
        var _parseDMY = function(s){ var p=s.split('/'); return new Date(p[2], p[1]-1, p[0]); };
        var _fromDt = $scope.bankReconcile.fromDate ? _parseDMY($scope.bankReconcile.fromDate) : null;
        var _toDt   = $scope.bankReconcile.toDate   ? _parseDMY($scope.bankReconcile.toDate)   : null;
        if($scope.bankReconcile.fromDate =="" ||  $scope.bankReconcile.toDate=="" || (_fromDt && _toDt && _fromDt >= _toDt)){
            logger.logError("Please select valid date range!...");
        }else if($scope.bankReconcile.bankCode==""){
            logger.logError("Please select Bank!...");    
        }
        else{
            
            var formData=new FormData();
            $scope.bankReconcile.validFromDate =$scope.bankReconcile.fromDate;
            $scope.bankReconcile.validToDate= $scope.bankReconcile.toDate;
            formData.append("fromDate", $scope.bankReconcile.validFromDate);
            formData.append("toDate", $scope.bankReconcile.validToDate);
            formData.append('bankCode', $scope.bankReconcile.bankCode);
            $.ajax({
                type : "POST",
                url : "app/bankReconcillation/checkStatementAvailablity",
                data : formData,
                async: false,
                contentType: false,
                processData: false,
                success : function(result) {
                    if(result.success){
                        logger.logError("Data already uploaded for selected Bank Account in this date Range!...");
                        isOpenModal =false;
                    }else{
                        isOpenModal =true;
                    }
                    }
               
            });
        }
        debugger;
        if(isOpenModal){
            ngDialog.close();
            ngDialog.open({
                template : 'fileModal',
                scope :$scope
            });
        }
        
    }
    
    //save record
    $scope.reconcileRecords = function (table) {
        debugger;
        $scope.tablerow=[];
        angular.forEach(table, function(row, index) {
            var check =row.select;
            if (check ==true) {
                delete row['select'];
                $scope.tablerow.push(row);
            }
        });
       if($scope.tablerow.length>0){
           $http.post('app/bankReconcillation/reconcileRecords', $scope.tablerow).success(function(result) {
               if(result) {
                   logger.logSuccess("Reconciled successfully!");
                   sharedProperties.setObject($scope.bankReconcile);
                   var reconciledIds = {};
                   angular.forEach($scope.tablerow, function(row) {
                       reconciledIds[row.bank_stmt_id] = true;
                   });
                   $scope.rowCollection = $scope.rowCollection.filter(function(row) {
                       return !reconciledIds[row.bank_stmt_id];
                   });
                   $scope.selectAll = false;
               } else {
                   logger.logError("Unable to reconcile");
               }
           }).error(function(result) {
               console.log("data" + result);
           });
       }else{
           logger.logError("Please Select Atleast one row!...");
       }

    }
  //save in draft  
    $scope.reconcileRecordsDraft = function (table) {
        debugger;
        $scope.tablerow=[];
        angular.forEach(table, function(row, index) {
            var check =row.select;
            if (check ==true) {
                delete row['select'];
                $scope.tablerow.push(row);
            }else{
                
            }
        });
        //bankReconcillationDraft
       if($scope.tablerow.length>0){
           $http.post('app/bankReconcillation/savereconcileRecordsDraft', $scope.tablerow).success(function(result) {
               console.log("result")
              console.log(result.message)
              if(result.message == "") {
                   logger.logSuccess("Saved in draft successfully!");
                   sharedProperties.setObject($scope.bankReconcile);
                   var savedIds = {};
                   angular.forEach($scope.tablerow, function(row) {
                       savedIds[row.bank_stmt_id] = true;
                   });
                   $scope.rowCollection = $scope.rowCollection.filter(function(row) {
                       return !savedIds[row.bank_stmt_id];
                   });
                   $scope.selectAll = false;
               } else {
                   logger.logError(result.message);
               }
           }).error(function(result) {
               console.log("data" + result);
           });
       }else{
           logger.logError("Please Select Atleast one row!...");
       }
        
    }
    
    $rootScope.uploadFile = function(element){
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    
    $rootScope.uploadBankStatement =function(){
        ngDialog.close();
        var excelfile=$scope.excelfile;
        var fileExtension= excelfile.name;
        var fName=[];
        fName=fileExtension.split(".");
        for(var i=0;i<fName.length;i++){
            if(fName[i] == "xls" || fName[i] == "xlsx"){
                var frmData=new FormData();
                frmData.append("file",excelfile);
                frmData.append('bankCode', $scope.bankReconcile.bankCode);
                frmData.append('fromDate', $scope.bankReconcile.validFromDate);
                frmData.append('toDate', $scope.bankReconcile.validToDate);
                $.ajax({
                    type : "POST",
                    url : "app/bankReconcillation/uploadfile",
                    data : frmData,
                    contentType: false,
                    processData: false,
                    success : function(result) {
                        if(result.success){
                            logger.logSuccess("File Uploaded Successfully");
                        }else{
                            toaster.pop('error', "", 
                                    result.message, 900000, 'trustedHtml');
                            logger.logError("Fail to Upload");    
                        }
                        
                        }
                   
                });
            }
            
        }
    }
    
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
     };
});


app.service("ListService",function($http,$q){
    this.getCashBankList = function(){
        var bankList = $q.defer();
        $http.get('app/bankReconcillation/getBankList').success(function(data) {
        
            bankList.resolve(data);
         
        }).error(function(data) {
        
            bankList.reject("Failed to get Bank List");
        
        });
        return bankList.promise;
    }
    
    this.getDateInDDMMYYYY=function convert(str) {
        var date = new Date(str),
            mnth = ("0" + (date.getMonth()+1)).slice(-2),
            day  = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("-");
    }
});

app.controller('bankReconcillationDraftCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window,$state,sharedProperties) {

    var fromDate = $location.search().fromDate;
    var toDate = $location.search().toDate;
    var bankCode = $location.search().bankCode;
    console.log(fromDate , toDate , bankCode);
    $scope.bankReconcile = {
            fromDate : '',
            toDate : '',
            bankCode : '',
            validFromDate:'',
            validToDate:''
        };
    $scope.selectAll = false;
    $scope.rowCollectionDraft = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.selectAllrows = function(flag) {
        if ($scope.rowCollectionDraft.length > 0) {
            angular.forEach($scope.rowCollectionDraft, function(row) {
                row.select = flag;
            });
        } else {
            if (flag) {
                $scope.selectAll = false;
                logger.logError("No draft records found for " + bankCode + " (" + fromDate + " to " + toDate + ").");
            }
        }
    };

    var url = 'app/bankReconcillation/getReconcileListDraft?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
    url = url + '&fromDate=' + fromDate + '&toDate=' + toDate + '&bankCode=' + bankCode;
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.rowCollectionDraft = data.lDifferenceResultList;
            if(data.lDifferenceResultList.length == 0){
                logger.logError("No draft records found for " + bankCode + " (" + fromDate + " to " + toDate + ").");
            }
        } else {
            logger.logError("Some errors occured.Please try again!...");
        }
    });

    $scope.cancel = function() {
        $location.path("reports/bankreconcillation");
    };

    $scope.reconcileRecords = function() {
        var selectedRows = [];
        angular.forEach($scope.rowCollectionDraft, function(row) {
            if (row.select == true) {
                delete row['select'];
                selectedRows.push(row);
            }
        });
        if (selectedRows.length == 0) {
            logger.logError("Please select at least one row!...");
            return;
        }
        $http.post('app/bankReconcillation/reconcileRecords', selectedRows).success(function(result) {
            if (result) {
                logger.logSuccess("Reconciled successfully!");
                var reconciledIds = {};
                angular.forEach(selectedRows, function(row) {
                    reconciledIds[row.bank_stmt_id] = true;
                });
                $scope.rowCollectionDraft = $scope.rowCollectionDraft.filter(function(row) {
                    return !reconciledIds[row.bank_stmt_id];
                });
                $scope.selectAll = false;
            } else {
                logger.logError("Unable to reconcile");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    };

})

