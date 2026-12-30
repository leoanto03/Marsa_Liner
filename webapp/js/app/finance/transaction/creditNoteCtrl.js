/**
 * List page
 */
app.controller('creditNoteCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService, $state) {

    var cnt = 0;
    var gnlpenCnt = 0;
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.username = '';
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });
    
    $scope.credit = {
            creditNo:'',
    }

    $scope.vesselCode = '';
    $scope.voyageIDNew = '';
    
    $http.get('app/commonUtility/getVesselListcredit').success(function(datas) {
        $scope.vesselList = datas;
    }).error(function(datas) {
    });
    

    $scope.$watch('vesselCode', function(newValue, oldValue) {
        $scope.voyageIDNew = '';
        if ($scope.vesselCode != '') {
            //$scope.invoiceViewHeader.vessel = $scope.vesselObj.text;
            $http.get('app/commonUtility/voyageListcredit?vesselCode='+$scope.vesselCode).success(function(data) {
                $scope.voyageList = data;
            });
        } else {
            $scope.vesselCode = '';
        }
    })
    
    $scope.doSubmit = function() {
        var voyage = $scope.voyageIDNew;
        
       
       
       if ($scope.vesselCode != undefined && $scope.vesselCode != '') {
       
        $http.get('app/creditNote/searchCNInvoiceDtl?vessel=' + $scope.vesselCode + '&voyage=' + voyage   + '&formCode=' + $('#form_code_id').val() + '&code=' +   $scope.credit.creditNo).success(function(data) {
                console.log("data::::::::::getCreditNoteListUtil:::::::::");
                console.log(data);
                if (data.success == true) {
                    $scope.rowCollection = [];
                    $scope.pushCreditNoteListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
                console.log('Execution time: ' + time);
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            }else{
	logger.logError("Please Select Vessel!..");
}
    }
    
    $scope.doSubmitsearch = function() {
        
       
      
       
        $http.get('app/creditNote/searchCNInvoiceDtlCN?code=' +   $scope.credit.creditNo1 + '&formCode=' + $('#form_code_id').val()).success(function(data) {
                console.log("data::::::::::getCreditNoteListUtil:::::::::");
                console.log(data);
                if (data.success == true) {
                    $scope.rowCollection = [];
                    $scope.pushCreditNoteListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
                console.log('Execution time: ' + time);
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           
    }
    
    $scope.viewall = function() {
        
        
        
        
        $http.post('app/creditNote/ViewallCN').success(function(data) {
                console.log("data::::::::::getCreditNoteListUtil:::::::::");
                console.log(data);
                if (data.success == true) {
                    $scope.rowCollection = [];
                    $scope.pushCreditNoteListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
                console.log('Execution time: ' + time);
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
           
    }
    
    
    $scope.formreset = function() {
        $scope.vesselCode = '';
        $scope.voyageIDNew = '';
      $scope.credit.creditNo='';
        $scope.getCreditNoteListUtil();
    }
    
    $scope.getCreditNoteListUtil = function(limit, offset) {
        var start = new Date().getTime();
        var url = 'app/creditNote/cnlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log("data::::::::::getCreditNoteListUtil:::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushCreditNoteListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.pushCreditNoteListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCreditNoteBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCreditNoteBean);
        }
    };

    
    

    $scope.validateDataforApproveRecord = function(selectedrow) {
        angular.forEach(selectedrow, function(row, index) {
            $scope.isBreak = true;
            if ($scope.isBreak) {
                if (row.creditNoteCode != "" && row.creditNoteDate != null) {
                    $scope.isValidateSucess = true;
                } else {
                    $scope.isValidateSucess = false;
                    $scope.isBreak = false;
                }
            }
        });
    }

    $scope.ApproveCreditNote = function(displayedCollection) {
        $scope.selectedrow = [];
        angular.forEach(displayedCollection, function(row, index) {
            var check = row.check;
            if (check == true) {
                delete row['select'];
                $scope.selectedrow.push(row);
            } else {

            }
        });
        if ($scope.selectedrow.length > 0) {
            $scope.isValidateSucess = false;
            $scope.validateDataforApproveRecord($scope.selectedrow);

            if ($scope.isValidateSucess) {
                var creditnoteCodes = "";
                $scope.lCreditNoteBean = $scope.selectedrow;
                for (var iRowCtr = 0; iRowCtr < $scope.lCreditNoteBean.length; iRowCtr++) {
                    // Rejected ('R') credit notes must not be approved from the bulk tick either.
                    if ($scope.lCreditNoteBean[iRowCtr].approveStatus != "Y" && $scope.lCreditNoteBean[iRowCtr].approveStatus != "R") {
                        if (creditnoteCodes == "") {
                            creditnoteCodes = $scope.lCreditNoteBean[iRowCtr].creditNoteCode; // creditNoteCode
                        } else {
                            creditnoteCodes += "," + $scope.lCreditNoteBean[iRowCtr].creditNoteCode;// creditNoteCode
                        }
                    }
                }
                console.log("$scope.lCreditNoteBean::::::::::::creditnoteCodes:::::::::::::");
                console.log(creditnoteCodes);
                if (creditnoteCodes != "") {
                    $http.post('app/creditNote/approveCreditNote', creditnoteCodes).success(function(data) {

                        if (data) {
                            logger.logSuccess("Approve Record Successfully!");
                            $location.path("/transaction/creditnotehdr/list");
                            $state.reload();
                        } else {
                            logger.logError("Approve Record Un Successfull");
                            $location.path("/transaction/creditnotehdr/list");
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                } else {
                    logger.logError("Record is Already Approved...");
                }

            } else {
                logger.logError("Some of the selected row(s) not entered properly...");
            }

        } else {
            logger.logError("Please Select Atleast one row!...");
        }

    }

    $scope.bulkMail = function(giRowData) {

        var creditNoteCodes = 'R';
        var len = giRowData.length;
        for (var i = 0; i < len; i++) {
            var rowData = giRowData[i];
            if (typeof rowData.check == "undefined") {
                rowData["check"] = false;
            }
            if (rowData.check == true) {
                if (creditNoteCodes == "") {
                    debugger;
                    creditNoteCodes = rowData.creditNoteCode;
                } else {
                    creditNoteCodes += "," + rowData.creditNoteCode;

                }
            }
        }

        if (creditNoteCodes == '') {
            logger.logError("Please select atleast one row");
        } else {
            $http.post('app/creditNote/bulkMail', creditNoteCodes).success(function(data) {
                if (data.success)
                    logger.logSuccess("Mail Sent successfully");
                else
                    logger.logError("Unable to send mail !");

            }).error(function(data) {
                console.log("data" + data);
            });
        }

    }
    $('#jvCode').selectivity({
        ajax : {
            url : 'app/creditNote/getCNCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvcode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                console.log(data)
                return {

                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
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
    $('#jvCode1').selectivity({
        ajax : {
            url : 'app/creditNote/getCNCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvcode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                console.log(data)
                return {

                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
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
    $('#jvCode2').selectivity({
        ajax : {
            url : 'app/creditNote/getCNCode',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvcode : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text
                };
            },
            results : function(data, offset) {
                console.log("journal")
                console.log(data)
                return {

                    results : data.lJournalVoucherBean,
                    more : (offset + data.lJournalVoucherBean.length > data.total_count)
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

    // bulk print

    // new
    $scope.bulkPrint = function(jvCode1, jvCode2) {

        var frmNo = $("#jvCode1 .selectivity-single-select-input").val();
        var toNo = $("#jvCode2 .selectivity-single-select-input").val();

        var url = 'app/creditNote/bulkPrint1?frmNo=' + frmNo + "&toNo=" + toNo;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushCreditNoteListUtil1(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.exportExcelBean = {
        frmDate : '',
        toDate : ''
    }
    $scope.exportExcel = function() {
        debugger;
        // $scope.exportExcelBean.frmDate = $("#from_Date").val();
        // $scope.exportExcelBean.toDate = $("#to_Date").val();

         if($scope.exportExcelBean.frmDate !='' && $scope.exportExcelBean.toDate !=''){
        $http.post('app/creditNote/exportExcel', $scope.exportExcelBean).success(function(data) {
            if (data) {
                debugger;
                $("#TBExport").bind('click', function() {
                });
                $('#TBExport').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logSuccess("Failed to export");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        
          }else
          { 
              if($scope.exportExcelBean.toDate =='' && $scope.exportExcelBean.frmDate == ''){
                  logger.logError("Please select From Date and To Date ");
              }else if($scope.exportExcelBean.toDate !='' || $scope.exportExcelBean.frmDate == ''){
                  logger.logError("Please select From Date");
          }else if($scope.exportExcelBean.toDate =='' && $scope.exportExcelBean.frmDate != ''){
                  logger.logError("Please select To Date  ");
          }   
          
         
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
    
    $scope.pushCreditNoteListUtil1 = function(data) {

        var creditNoteCodes = '';
        $scope.lCreditNoteBean = data.lBulkInvBeanCN;
        for (var iRowCtr = 0; iRowCtr < $scope.lCreditNoteBean.length; iRowCtr++) {

            if (creditNoteCodes == "") {
                creditNoteCodes = $scope.lCreditNoteBean[iRowCtr].creditNoteCode; // creditNoteCode
            } else {
                creditNoteCodes += "," + $scope.lCreditNoteBean[iRowCtr].creditNoteCode;// creditNoteCode

            }

        }

        var url = 'app/creditNote/bulkPrint?creditNoteCodes=' + creditNoteCodes;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }

    // $scope.bulk = function(jvCode1,jvCode2) {
    //        
    // var fromJournalNo =$("#jvCode1 .selectivity-single-select-input").val();
    // var toJournalNo =$("#jvCode2 .selectivity-single-select-input").val();
    //
    // var url = 'app/journalVoucher/bulkPrint?fromJournalNo=' +
    // fromJournalNo+"&toJournalNo="+toJournalNo;
    // var wnd = $window.open(url, 'Simatech',
    // 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
    // wnd.print();
    // }
    $scope.bulkPrint12 = function(giRowData) {

        var creditNoteCodes = '';
        var len = giRowData.length;
        for (var i = 0; i < len; i++) {
            var rowData = giRowData[i];
            if (typeof rowData.check == "undefined") {
                rowData["check"] = false;
            }
            if (rowData.check == true) {
                if (creditNoteCodes == "") {
                    debugger;
                    creditNoteCodes = rowData.creditNoteCode;
                    console.log("creditNoteCodes1")
                    console.log(creditNoteCodes)
                } else {
                    creditNoteCodes += "," + rowData.creditNoteCode;
                    console.log("creditNoteCodes1")
                    console.log(creditNoteCodes)
                }
            }
        }
        var url = 'app/creditNote/bulkPrint?creditNoteCodes=' + creditNoteCodes;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }
    $scope.getCreditNoteListUtil();

    $scope.add = function() {
        $state.go('app.finance.transaction.creditnotehdr.add');
    };

    $scope.editRowBtn = function(creditCode) {
        $location.url('/transaction/creditnotehdr/edit?creditCode=' + creditCode);
    };
    $scope.sendMail = function(creditCode, index) {
        debugger;
        var myURL = 'app/creditNote/sendMail';
        $http({
            method : 'post',
            url : myURL,
            data : creditCode,
        }).success(function(data) {
            if (data)
                logger.logSuccess("Mail Sent successfully");
            else
                logger.logError("Unable to send mail !");

        }).error(function(data) {
            logger.logError("Unable to send mail !");
        });

    }

    $scope.deleteRow = function(creditCode, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/creditNote/delete';
            $http({
                method : 'post',
                url : myURL,
                data : creditCode,
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in deleting Record!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };

    /**
     * fetch Approved date, approved by using ActiveX CONTROLS WITH DIGITAL
     * SIGNATURE ***********************************************
     */

    $scope.getUserDetail = function() {
        $http.get('app/creditNote/logindetail').success(function(datas) {
            console.log("logindetails");
            $scope.username = datas.username

        }).error(function(datas) {
        });
    }

    $scope.getUserDetail();
    $scope.selectedrow = [];
    $scope.appovedList = [];
    // Getting count value

    $scope.getPendingData = function(displayedCollection) {
        $scope.selectedrow = [];
        var isPending = false;
        angular.forEach(displayedCollection, function(row, index) {
            /*
             * var check =row.approveStatus; if (check =="N") { isPending=true;
             * $scope.selectedrow.push(row);
             */
            var check = row.check;
            if (check == true) {
                delete row['select'];
                $scope.selectedrow.push(row);
                console.log("$scope.selectedrow")
                console.log($scope.selectedrow)
            }
        });
        if ($scope.selectedrow.length == 0)
            logger.logError("Please select alteast one row!");
        else if ($scope.selectedrow.length > 1)
            logger.logError("Please select one row!");
        else {
            var check = $scope.selectedrow[0].approveStatus;
            if (check == "N")
                isPending = true;
            if (isPending) {
                $location.url('/transaction/creditnotehdr/pending?creditPendingCode=' + $scope.selectedrow[0].creditNoteCode);
            } else
                logger.logError("Record is already approved");
        }

    }

    $scope.printDiv = function(creditCode) {
        var url = 'app/creditNote/print?creditCode=' + creditCode;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }

    $scope.getPendingApprovalList = function(formCodeId) {
        $location.url('/transaction/creditnotehdr/pendingApprovalList?formCode=' + formCodeId);
        // var foundItemDest = $filter('filter')(collections, { approveStatus:
        // 'N' })[0];
        // $scope.rowCollection=foundItemDest;
        // $scope.rowCollection = $filter('filter')(collections, {
        // approveStatus: 'N' });
    }
});

app.controller('creditNotePendingApprovalCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state, $filter) {
    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.username = '';
    $scope.companyList = [];

    var formCodeID = $location.search().formCode;
    $scope.creditnotePendingAcctData = {
        companyCode : ''
    }
    $scope.getDropdownList = function() {
        $http.get('app/usermaster/getCompanyList?formCode=' + formCodeID).success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.creditnotePendingAcctData.companyCode = foundItemDest.id;
            if ($scope.creditnotePendingAcctData.companyCode != "") {
                $scope.getCreditNoteListUtil($scope.creditnotePendingAcctData.companyCode);
            }
        }).error(function(datas) {
        });
    }
    $scope.getDropdownList();

    $scope.totalPendingBCAmount = '';
    $scope.totalPendingTCAmount = '';
    $scope.getCreditNoteListUtil = function() {
        $scope.rowCollection = [];
        $scope.totalPendingBCAmount = 0.0;
        var start = new Date().getTime();
        if ($scope.creditnotePendingAcctData.companyCode != "") {
            var url = 'app/creditNote/cnPendingList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + formCodeID + '&companyCode=' + $scope.creditnotePendingAcctData.companyCode;
            $http.get(url).success(function(data) {
                if (data.success == true) {
                    $scope.pushCreditNoteListUtil(data);
                    $scope.dataLoopCount++;
                } else {
                    if ($scope.dataLoopCount == 0) {
                        $scope.showEmptyLabel = true;
                    }
                    logger.logError("Error Please Try Again");
                }
                var end = new Date().getTime();
                var time = end - start;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            logger.logError("Please select company code");
        }

    };
    $scope.pushCreditNoteListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCreditNoteBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCreditNoteBean);
            var bcAmt = 0.0, tcAmt = 0.0;
            angular.forEach($scope.rowCollection, function(row, index) {
                if (row.approveStatus == "N") {
                    bcAmt = bcAmt + row.creditAmountUSD;
                    tcAmt = tcAmt + row.creditAmount;
                    $scope.totalPendingBCAmount = bcAmt.toFixed(2);
                    $scope.totalPendingTCAmount = tcAmt.toFixed(2);
                }
            });
        }
    };

    $scope.checkAll = function(rowCollection, checkBox) {
        $scope.chkAll = false;
        if (checkBox) {
            $scope.chkAll = true;
        } else {
            $scope.chkAll = false;
        }
        var i = 0;
        angular.forEach($scope.rowCollection, function(value, key) {
            value.select = $scope.chkAll;
        });
    };
    $scope.validateDataforApproveRecord = function(selectedrow) {
        angular.forEach(selectedrow, function(row, index) {
            $scope.isBreak = true;
            if ($scope.isBreak) {
                if (row.creditNoteCode != "" && row.creditNoteDate != null) {
                    $scope.isValidateSucess = true;
                } else {
                    $scope.isValidateSucess = false;
                    $scope.isBreak = false;
                }
            }
        });
    }
    $scope.pendingApprove = function(displayedCollection) {

        $scope.selectedrow = [];
        angular.forEach(displayedCollection, function(row, index) {
            var check = row.select;
            if (check == true) {
                delete row['select'];
                $scope.selectedrow.push(row);
            } else {

            }
        });
        if ($scope.selectedrow.length > 0) {
            $scope.isValidateSucess = false;
            $scope.validateDataforApproveRecord($scope.selectedrow);

            if ($scope.isValidateSucess) {
                var creditnoteCodes = "";
                $scope.lCreditNoteBean = $scope.selectedrow;
                for (var iRowCtr = 0; iRowCtr < $scope.lCreditNoteBean.length; iRowCtr++) {
                    if ($scope.lCreditNoteBean[iRowCtr].approveStatus != "Y") {
                        if (creditnoteCodes == "") {
                            creditnoteCodes = $scope.lCreditNoteBean[iRowCtr].creditNoteCode; // creditNoteCode
                        } else {
                            creditnoteCodes += "," + $scope.lCreditNoteBean[iRowCtr].creditNoteCode;// creditNoteCode
                        }
                    }
                }
                console.log("$scope.lCreditNoteBean::::::::::::creditnoteCodes:::::::::::::");
                console.log(creditnoteCodes);
                if (creditnoteCodes != "") {
                    $http.post('app/creditNote/approveCreditNote', creditnoteCodes).success(function(data) {

                        if (data) {
                            logger.logSuccess("Approve Record Successfully!");

                            $scope.getPendingApprovalList(formCodeID);
                            $scope.getCreditNoteListUtil();
                        } else {
                            logger.logError("Approve Record Un Successfull");
                            // $location.path("/transaction/creditnotehdr/pendingApprovalList");
                            $scope.getPendingApprovalList(formCodeID);
                        }
                    }).error(function(data) {
                        console.log("data" + data);
                    });
                } else {
                    logger.logError("Record is Already Approved...");
                }

            } else {
                logger.logError("Some of the selected row(s) not entered properly...");
            }

        } else {
            logger.logError("Please Select Atleast one row!...");
        }
    }

    $scope.backToList = function() {
        $state.go('app.finance.transaction.creditnotehdr.list');
    }
    $scope.getPendingApprovalList = function(formCodeId) {
        $location.url('/transaction/creditnotehdr/pendingApprovalList?formCode=' + formCodeId);
    }
});
/**
 * Add form - new entry controller
 */
app.controller('creditNoteCtrlAdd', function($scope, $filter, $window, $rootScope, $location, $http, logger, $log, ngDialog,
        $modal, utilsService, sharedProperties, $state, $injector, ListService, $stateParams, validationService, toaster, $timeout, creditNoteService,LocalCurrencyExRate) {

    sharedProperties.getObject();

    $scope.dataLoopCount = 0;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.acctHeadList = [];
    $scope.crdtlAcctHeadList = [];
    $scope.invoiceNoList = [];
    $scope.invoiceDetails = [];
    $scope.validated = false;
    $scope.creditnoteAcctData = {
        accountName : '',
        invoiceNo : '',
        invoiceDate : '',
        currencyCode : '',
        exchangeRate : '',
        creditNoteDate : '',
        validCreditNoteDate : '',
        companyCode : '',
        company : '',
        narration : '',
        totalBCAmount : '',
        totalTCAmount : '',
        invoiceAmount : '',
		withOutInv : 'N',
		fromCurrency:'',
		toCurrency:'',
        credittables : [],
        files:[],
        lockedvoyages:false
    };

    $scope.edit = false;
    $scope.addblock=false;
    /**
     * datepicker
     * ******************************************************************************************************
     */
    /*$('#cn_date').datetimepicker({
        minDate : "01/01/2016",
        format : 'DD/MM/YYYY',
        pickTime : false
    });*/
    
 /*   $(function() {
        var year = (new Date).getFullYear();
        $( "#creditNoteDate" ).datetimepicker({
            minDate: new Date(year, 0, 1),
            maxDate: new Date(year, 11, 31),
            format : 'DD/MM/YYYY',
        pickTime: false
        });
    });*/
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
    $scope.creditnoteAcctData.creditNoteDate = today;
    /*$scope.checkDatesCL = function(creditNoteDate) {
        var res = $scope.creditnoteAcctData.creditNoteDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate=' + $scope.creditnoteAcctData.creditNoteDate).success(function(datas) {
            if (datas) {
                logger.logError("Account closed for year " + res[2]);
                $scope.creditnoteAcctData.creditNoteDate = today;
            }
        })
    }*/
    
    var value = new Date().toLocaleDateString('en-GB');

 	 LocalCurrencyExRate.getLoggedCompany(value).success(function(datas) {
		    $scope.localCurrencyExRate = datas
		});
 	 
 	 
 	 
    $scope.$watch('creditnoteAcctData.creditNoteDate', function(value, oldValue) {
        if (value != '' && value != undefined) {
            var res = value.split("/");
             if($scope.creditnoteAcctData.companyCode!=null && $scope.creditnoteAcctData.companyCode!='' && $scope.creditnoteAcctData.companyCode!=undefined){
                    $http.get('app/cashbankreceipt/getloggedcompany1?closingDate='+ $scope.creditnoteAcctData.creditNoteDate+"&company="+$scope.creditnoteAcctData.companyCode).success(function(datas) {
                        if(datas){
                            var res = $scope.creditnoteAcctData.creditNoteDate.split("/");
                            logger.logError("Account closed for year"+'\n'+ res[2]);
                            $scope.creditnoteAcctData.creditNoteDate = today;
                        }else{
                            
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
                            
                            
                         
                              function stringToDate(_date,_format,_delimiter)
                              {
                                          var formatLowerCase=_format.toLowerCase();
                                          var formatItems=formatLowerCase.split(_delimiter);
                                          var dateItems=_date.split(_delimiter);
                                          var monthIndex=formatItems.indexOf("mm");
                                          var dayIndex=formatItems.indexOf("dd");
                                          var yearIndex=formatItems.indexOf("yyyy");
                                          var month=parseInt(dateItems[monthIndex]);
                                          month-=1;
                                          var formatedDate = new Date(dateItems[yearIndex],month,dateItems[dayIndex]);
                                          return formatedDate;
                              }

                              stringToDate("17/9/2014","dd/MM/yyyy","/");
                              stringToDate("9/17/2014","mm/dd/yyyy","/")
                              stringToDate("9-17-2014","mm-dd-yyyy","-")
                            
                              var date1 = stringToDate($scope.creditnoteAcctData.creditNoteDate, "dd/MM/yyyy", "/");
                              var date2 = stringToDate(fiveDaysAgoFormatted, "dd/MM/yyyy", "/");
                              
                              
                            
                       if(date1<date2 || date1>date2){
                           logger.logError("System will not allow backdated entry.");
                           $scope.creditnoteAcctData.creditNoteDate='';
                       }     
                            
                            
                            
                            
                            
                            var resd =$scope.creditnoteAcctData.creditNoteDate;
                            var res =$scope.creditnoteAcctData.creditNoteDate.split("/");
                            var year = (new Date).getFullYear();
                            if(res[2]>year){
                                logger.logError("System will not allow to post future year of entry"+'\n'+resd+". Please select current year's date.");
                                $scope.creditnoteAcctData.creditNoteDate = today;
                            }
                        }
                    })
                }else{
                    $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+value).success(function(datas) {
                        if(datas){
                            logger.logError("Account closed for year"+'\n'+res[2]);
                            $scope.creditnoteAcctData.creditNoteDate = today;
                        }
                    })
                } 
            }
    }); 
    
    $rootScope.uploadFile = function(element) {
		const maxSizeBytes = 12 * 1024 * 1024;
	  if(element.files[0].size > maxSizeBytes){
		logger.logError("File size exceeds 12MB. Please upload a smaller file.");
		return;
	    }
        $scope.excelfile = element.files[0];
        $timeout(function() {
            $scope.creditnoteAcctData.addblock=false;
            }, 100);
    }
    $scope.files=[];
    $scope.adduploadfiles = function() {
        var obj = []
        $scope.creditnoteAcctData.addblock=true;
        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.creditnoteAcctData.files, {
                filename : $scope.excelfile.name
            }, true);
        }

       
        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if($scope.creditnoteAcctData.files  ==undefined){
$scope.creditnoteAcctData.files=[];
}
            $scope.creditnoteAcctData.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                invoiceno : ''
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

        angular.forEach($scope.creditnoteAcctData.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        
        $timeout(function() {
            $scope.creditnoteAcctData.addblock=false;
            }, 100);
        
        $scope.files = $scope.tempfiles;
        $scope.creditnoteAcctData.files = $scope.tempfilename;

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    creditNoteService.dropDownList().then(function(result) {
        $scope.countryList  =result.data.listCountryList;
        $scope.CurrencyList =result.data.listCurrencyList
        
    });
    
    
	$scope.$watch('creditnoteAcctData.currencyCode', function(newValue, oldValue) {

        if(newValue != ''&&newValue !=null&&$scope.creditnoteAcctData.withOutInv == 'Y'){
            $scope.creditnoteAcctData.exchangeRate = ''

        //    $scope.getExchangeRate($scope.creditnoteAcctData.currencyCode);
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+$scope.creditnoteAcctData.currencyCode).success(function(data){
                if(data.success){
                    
                    $scope.creditnoteAcctData.fromCurrency=data.fromCurrency;
                    $scope.creditnoteAcctData.toCurrency=data.toCurrency; 
                   // $scope.creditnoteAcctData.exchangeRate=data.exchangeRate
                    $http.get('app/commonUtility/getDatebasedExchangeRate?currencyCode='+newValue+'&invoicedate='+$scope.creditnoteAcctData.creditNoteDate).success(function(data) {
                    	$scope.creditnoteAcctData.exchangeRate=data;
                }).error(function(data) {
                });
                }else{
                    $scope.creditnoteAcctData.exchangeRate='';
                    //$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                }
                
            }).error(function(data) {
            });
        }
    });
    $scope.getExchangeRate = function(currencyCode) {
        creditNoteService.exchangeRate(currencyCode).then(function(result) {
            $scope.creditnoteAcctData.exchangeRate   = result.data;
        });
    }

    /**
     * Fetching Acct Head Dropdown Drop Down
     */
    $scope.getAcctHeadDropdown = function() {
        $http.get('app/creditNote/getAcctHeadCombo?compcode='+$scope.creditnoteAcctData.companyCode).success(function(datas) {
            if (datas.length > 0) {
                $scope.acctHeadList = datas;
            }

        }).error(function(data) {
        });
    };
    $scope.getAcctHeadDropdown();

    // code added for attribute dropdown list
    $scope.getDropdownList = function() {

        $http.get('app/usermaster/getCompanyList?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;

            var foundItemDest = $filter('filter')($scope.companyList, {
                baseCompany : 1
            })[0];
            $scope.creditnoteAcctData.companyCode = foundItemDest.id;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getVoyageList').success(function(datas) {
            $scope.voyageList = datas;
        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });

        $http.get('app/commonUtility/getVesselListcredit').success(function(datas) {
            $scope.vesselList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSectorListcredit').success(function(datas) {
            $scope.sectorList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getEmployeeList').success(function(datas) {
            $scope.employeeList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDepartmentList').success(function(datas) {
            $scope.departmentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getAgentList').success(function(datas) {
            $scope.agentList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCountryList').success(function(datas) {
            $scope.countryList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getCustomerList').success(function(datas) {
            $scope.customerList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getDesignationList').success(function(datas) {
            $scope.designationList = datas;
        }).error(function(datas) {
        });

        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
        }).error(function(datas) {
        });

    }
    $scope.getDropdownList();
    /**
     * Fetching Invoice Dropdown with AcctHead Code
     * *****************************************************************
     */

    $scope.$watch('creditnoteAcctData.accountName', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (newValue == 'PFOR0004' || newValue == 'PWAN0002') {
                $scope.creditnoteAcctData.currencyCode = 'AED';
                $scope.creditnoteAcctData.exchangeRate = 3.685;
            } else if (newValue == 'PEVE0002' || newValue == 'PUNI0027') {
                $scope.creditnoteAcctData.currencyCode = 'AED';
                $scope.creditnoteAcctData.exchangeRate = 3.67;
            } else if (newValue == 'PACE0001') {
                $scope.creditnoteAcctData.currencyCode = 'AED';
                $scope.creditnoteAcctData.exchangeRate = 3.68;
            }
            $http.get('app/creditNote/getInvoiceNo?acctHeadCode=' + newValue).success(function(datas) {
                if (datas.length > 0) {
                    $scope.invoiceNoList = datas;
                } else {
                    $scope.creditnoteAcctData.invoiceDate = "";
                    $scope.creditnoteAcctData.currencyCode = "";
                    $scope.creditnoteAcctData.exchangeRate = "";
                    $scope.creditnoteAcctData.invoiceAmount = "";
                }
            }).error(function(data) {
            });

        } else {
            $scope.invoiceNoList = [];
            $scope.creditnoteAcctData.invoiceDate = "";
            $scope.creditnoteAcctData.currencyCode = "";
            $scope.creditnoteAcctData.exchangeRate = "";
            $scope.creditnoteAcctData.invoiceAmount = "";
        }
    });

    /**
     * fetch invoice date, currency code, exchange rate from invoice No
     * ***********************************************
     */
    $scope.existCNList = [];
    $scope.$watch('creditnoteAcctData.invoiceNo', function(newValue, oldValue) {
        var invList = $scope.invoiceNoList;
        if (newValue != '' && newValue != undefined) {
            angular.forEach(invList, function(item, key) {
                if (newValue == invList[key].invoiceNo) {
                    if (newValue == 'PEVE0002' || newValue == 'PFOR0004' || newValue == 'PWAN0002') {
                        $scope.creditnoteAcctData.currencyCode = 'AED';
                        $scope.creditnoteAcctData.exchangeRate = 3.685;
                        $scope.creditnoteAcctData.invoiceDate = invList[key].invoiceDate;
                        $scope.creditnoteAcctData.invoiceAmount = (invList[key].invoiceAmount).toFixed(2);
                    } else {
                        $scope.creditnoteAcctData.invoiceDate = invList[key].invoiceDate;
                        $scope.creditnoteAcctData.currencyCode = invList[key].currencyCode;
                        $scope.creditnoteAcctData.exchangeRate = invList[key].exgRate;
                        $scope.creditnoteAcctData.invoiceAmount = (invList[key].invoiceAmount).toFixed(2);
                    }
                }
            });

            $scope.credInvoiceAmount(newValue);
            $scope.creditNoteDtlList(newValue);
            
            $http.get('app/commonUtility/getExchangeRateWithCurrency?currencyCode='+$scope.creditnoteAcctData.currencyCode).success(function(data){
                if(data.success){
                    
                    $scope.creditnoteAcctData.fromCurrency=data.fromCurrency;
                    $scope.creditnoteAcctData.toCurrency=data.toCurrency; 
                    
                }else{
                    $scope.creditnoteAcctData.exchangeRate='';
                    //$scope.purchaseInvoiceData.purchaseInvoiceDetail[$scope.$index].exchangeRate='';
                }
                
            }).error(function(data) {
            });

        } else {
            $scope.creditnoteAcctData.invoiceDate = "";
            $scope.creditnoteAcctData.currencyCode = "";
            $scope.creditnoteAcctData.exchangeRate = "";
            $scope.creditnoteAcctData.invoiceAmount = "";
        }

    });

    $scope.credInvoiceAmount = function(invoiceNo) {
        $http.get('app/creditNote/getExistCreditNoteDtls?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.existCNList = datas;
                console.log("$scope.existCNList::::::::::::::::::::");
                console.log($scope.existCNList);
            }
        }).error(function(data) {
        });

    }

    $scope.creditNoteDtlList = function(invoiceNo) {
        // ...CN endpoint: the invoice's VAT lines come back folded onto the line they belong to,
        // so VAT lands on the line's VAT row rather than as a line item of its own.
        $http.get('app/creditNote/getCreditDtlFromInvCN?invoiceNo=' + invoiceNo).success(function(datas) {
            console.log(datas)
            if (datas.length > 0) {
                debugger;
                $scope.creditnoteAcctData.credittables = datas;
                $scope.normaliseVatPerc($scope.creditnoteAcctData.credittables);
                $scope.loadVatLists();

                // $scope.creditnoteAcctData.credittables[$scope.$index].voyageCode
                // = datas.voyageCode;
                $scope.totalAmountCalculation();

                /*
                 * $scope.isView = false; if
                 * ($scope.creditnoteAcctData.credittables[0].vatCode != "-") {
                 * $scope.isView = true; } else
                 * if($scope.creditnoteAcctData.credittables[0].vatCode == "-"){
                 * $scope.isView = false; }
                 */

            }
        }).error(function(data) {
        });

    }

    $scope.$watch('creditnoteAcctData.companyCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {
            $scope.company = newValue;
            $scope.getAcctHeadDropdown();
            $http.get('app/cashbankreceipt/getloggedcompany1?closingDate=' + $scope.creditnoteAcctData.creditNoteDate+"&company="+$scope.company).success(function(datas) {
                if (datas) {
                    var res = $scope.creditnoteAcctData.creditNoteDate.split("/");
                    logger.logError("Account closed for year "+'\n'+res[2]);
                    $scope.creditnoteAcctData.creditNoteDate = today;
                }
            })
            
            $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode=' + newValue).success(function(datas) {
                $scope.companyCurrency = datas.CurrencyCode;
            }).error(function(datas) {
            });

            if (newValue == 'C0001') {
                $http.get('app/commonUtility/getCrDtlAccountHeadDataCN').success(function(datas) {
                    $scope.crdtlAcctHeadList = datas.commonUtilityBean;
                }).error(function(data) {
                });
                /*
                 * $scope.crdtlAcctHeadList=[]; var data = {}; data["id"] =
                 * "40000001"; data["text"] = "VOYAGE FREIGHT";
                 * $scope.crdtlAcctHeadList.push(data);
                 */
            } else {
                $http.get('app/commonUtility/getCrDtlAccountHeadDataCN').success(function(datas) {
                    $scope.crdtlAcctHeadList = datas.commonUtilityBean;
                }).error(function(data) {
                });
            }
        }
    });
    /**
     * VAT on a Credit Note line - same single line item VAT as the General Invoice screen.
     * row.vatCode = VAT type, row.vatPerc = %, row.vatAed = VAT in TC, row.vatUsd = VAT in BC.
     * ******************************************************************************************
     */
    $scope.vatAccountList = [];
    $scope.vatTypeList = [];
    $scope.vatPercList = [];

    $scope.isVatCompany = function(companyCode) {
        return companyCode == 'C0001' || companyCode == 'C0029' || companyCode == 'C0033';
    };

    $scope.loadVatLists = function() {
        var company = $scope.creditnoteAcctData.companyCode;
        var currency = $scope.creditnoteAcctData.currencyCode;
        if (!$scope.isVatCompany(company) || currency == undefined || currency == '') {
            return;
        }
        $http.get('app/commonUtility/getVatAccountListInv?company=' + company + "&currency=" + currency).success(function(datas) {
            $scope.vatAccountList = datas;
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVatTypeList?company=' + company).success(function(datas) {
            $scope.vatTypeList = datas;
        }).error(function(datas) {
        });
        $http.get('app/commonUtility/getVatPercList?company=' + company).success(function(datas) {
            $scope.vatPercList = datas;
        }).error(function(datas) {
        });
    };

    $scope.$watch('creditnoteAcctData.companyCode', function(newValue, oldValue) {
        $scope.loadVatLists();
    });

    $scope.$watch('creditnoteAcctData.currencyCode', function(newValue, oldValue) {
        $scope.loadVatLists();
    });

    /**
     * The VAT % dropdown is keyed on the string id from TAX_SERVICE_MAPPING ("0", "5"), but the
     * server sends the percentage back as a number - line them up or the dropdown reads blank.
     */
    $scope.normaliseVatPerc = function(rows) {
        angular.forEach(rows, function(row) {
            if (row.vatPerc != null && row.vatPerc !== '' && !isNaN(parseInt(row.vatPerc))) {
                row.vatPerc = parseInt(row.vatPerc).toString();
            }
        });
    };

    /**
     * Re-derives the VAT amounts of one row from its TC/BC amount and VAT %.
     * A zero VAT % (zero rated / exempt) is perfectly valid and leaves the amounts at 0.
     */
    $scope.calculateVatAmount = function(row) {
        if (row == undefined || !$scope.isVatCompany($scope.creditnoteAcctData.companyCode)) {
            return;
        }
        var perc = parseFloat(row.vatPerc);
        if (isNaN(perc)) {
            perc = 0;
        }
        var tc = parseFloat(row.tcamount);
        var bc = parseFloat(row.bcamount);
        row.vatAed = parseFloat(((isNaN(tc) ? 0 : tc) * (perc / 100)).toFixed(2));
        row.vatUsd = parseFloat(((isNaN(bc) ? 0 : bc) * (perc / 100)).toFixed(2));
    };

    /**
     * Credit Note Detail Table
     * ******************************************************************************************
     */

    $scope.tcamountCalculation = function(bcamount, index, row) {
        if (bcamount != undefined && bcamount != 0 && bcamount != '') {
            // Preserve the currency-master exchange rate (e.g. AED 3.6725). Do NOT
            // back-calculate it from TC/BC -- that overwrote it with a 3dp value.
            // BC entered -> TC = BC * header exchange rate (header rate is never changed here)
            var rate = parseFloat($scope.creditnoteAcctData.exchangeRate);
            if (!rate) {
                return;
            }
            row.tcamount = (parseFloat(bcamount) * rate).toFixed(2);
            $scope.totalAmountCalculation();
            // BC is the entered source -> set Local AED from it (3.6725).
            row.localAmount = $scope.cnLocalAmtAed(row.tcamount, bcamount, $scope.creditnoteAcctData.currencyCode);
            $scope.calculateVatAmount(row);
            $scope.totalAmountCalculation();
        }

        /*
         * // row.bcamount =parseFloat(bcamount);
         * if($scope.creditnoteAcctData.exchangeRate!=0 &&
         * $scope.creditnoteAcctData.exchangeRate!=""){ var tcAmt =
         * (parseFloat(bcamount) *
         * $scope.creditnoteAcctData.exchangeRate).toFixed(2); row.tcamount =
         * tcAmt; $scope.totalAmountCalculation(); } else{
         * $scope.creditnoteAcctData.exchangeRate=1.0; var tcAmt =
         * (parseFloat(bcamount) *
         * $scope.creditnoteAcctData.exchangeRate).toFixed(2); row.tcamount =
         * tcAmt; $scope.totalAmountCalculation(); }
         */

    }

    $scope.bcamountCalculation = function(tcamount, index, row) {

        // Cap TC to 2 decimals (covers paste of a 3+ decimal value). Typing up to
        // 2 decimals is left untouched so this doesn't fight the cursor on keyup.
        var tcStr = String(tcamount);
        var dotIdx = tcStr.indexOf('.');
        if (dotIdx >= 0 && tcStr.length - dotIdx - 1 > 2) {
            tcamount = parseFloat(tcamount).toFixed(2);
            row.tcamount = tcamount;
        }
        // row.tcamount =parseFloat(tcamount);
        // TC entered -> BC = TC / header exchange rate (header rate is never changed here)
        var rate = parseFloat($scope.creditnoteAcctData.exchangeRate);
        if (!rate || isNaN(parseFloat(tcamount))) {
            return;
        }
        row.bcamount = (parseFloat(tcamount) / rate).toFixed(2);
        $scope.totalAmountCalculation();
        // TC is the entered source -> set Local AED from it directly (3.6725).
        row.localAmount = $scope.cnLocalAmtAed(tcamount, row.bcamount, $scope.creditnoteAcctData.currencyCode);
        $scope.calculateVatAmount(row);
        $scope.totalAmountCalculation();

    }

    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }

    /**
     * AED local amount for a Credit Note detail row, for ANY transaction currency.
     *  - When the transaction currency IS AED, local == TC exactly (TC is already the AED
     *    amount), so the TC and Local-AED columns always agree.
     *  - Otherwise local AED = BC amount x the fixed AED peg 3.6725.
     * Uses the literal 3.6725 (NOT $scope.localCurrencyExRate, which the server can return
     * imprecise, causing Local-Amount mismatches). Currency is header-level here.
     */
    $scope.cnLocalAmtAed = function(tcVal, bcVal, currency) {
        var tc = parseFloat(tcVal);
        var bc = parseFloat(bcVal);
        if (String(currency).toUpperCase().indexOf('AED') >= 0 && !isNaN(tc) && tc != 0) {
            return parseFloat(tc.toFixed(2));
        }
        var amount = (isNaN(bc) ? 0 : bc) * 3.6725;
        return parseFloat(amount.toFixed(2));
    };

    /**
     * load Credit Note Detail Table ******************************************
     */
    $scope.loadCrTable = function() {
        var crtable = {};

        crtable = {
            select : '',
            slNo : 1,
            crdtlAccountHead : '',
            subAcctCode : '',
            narration : '',
            bcamount : '',
            tcamount : '',
            vatAccount : '',
            vatCode : '',
            vatPerc : '',
            vatAed : '',
            vatUsd : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            approvedSign : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            attributeList : []

        };
        if ($scope.creditnoteAcctData.companyCode != 'C0003') {

            $scope.creditnoteAcctData.credittables.push(crtable);
        }

    }
    // add Row - detail table
    $scope.addCredRow = function(tables) {
        var len = tables.length;
        var table = {
            select : '',
            slNo : 1,
            crdtlAccountHead : '',
            subAcctCode : '',
            narration : '',
            bcamount : '',
            tcamount : '',
            vatAccount : '',
            vatCode : '',
            vatPerc : '',
            vatAed : '',
            vatUsd : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            attributeList : []
        };
        table.slNo = len + 1;
        tables.push(table);
    };
    // if ($scope.creditnoteAcctData.companyCode!="C0003"){
    // debugger;
    $scope.loadCrTable();
    // }
/*
    // remove Row - detail table
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        angular.forEach($scope.tablerow, function(row, index) {
            row.slNo = index + 1;
        });
        $scope.creditnoteAcctData.credittables = $scope.tablerow;
        $scope.totalAmountCalculation();
    };
*/
    $scope.removeCredRow = function(table) {
        debugger;
        $scope.tablerow = [];
        for(var i = table.length-1; i >= 0; i--){
            debugger;
            var check = table[i].select;
            if (check == true) {
                table.splice(i, 1);
            } else {
            }
        }
        angular.forEach(table, function(row, index) {
            row.slNo = index + 1;
        });
        $scope.totalAmountCalculation();
    };
    
    


/*    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        var indexvs;
        angular.forEach(table, function(row, index) {
            var check = row.select;
            console.log(index);
           
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
            
            
       
        });
        
        
        console.log($scope.tablerow.attributeList);
        for(var i =  $scope.tablerow.length-1; i >=0; i--){
        angular.forEach( $scope.tablerow[i].attributeList, function(row, rowindex) {
            debugger;
            
            $scope.creditnoteAcctData.credittables[i].crdtlAccountHead=$scope.tablerow[i].crdtlAccountHead
            if (row.attributeName == "Voyage") {
                $scope.tablerow[i].isVoyage = true;

                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isVoyageMan = false;
                    else
                        row.isVoyageMan = true;
                }
            } else if (row.attributeName == "Vessel") {
                $scope.tablerow[i].isVessel = true;

                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isVesselMan = false;
                    else
                        $scope.tablerow[i].isVesselMan = true;
                }
            } else if (row.attributeName == "Service") {
                $scope.tablerow[i].isService = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isServiceMan = false;
                    else
                        $scope.tablerow[i].isServiceMan = true;
                }
            } else if (row.attributeName == "Employee") {
                $scope.tablerow[i].isEmployee = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isEmployeeMan = false;
                    else
                        $scope.tablerow[i].isEmployeeMan = true;
                }
            } else if (row.attributeName == "Port") {
                $scope.tablerow[i].isPort = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isPortMan = false;
                    else
                        $scope.tablerow[i].isPortMan = true;
                }
            } else if (row.attributeName == "Department") {
                $scope.tablerow[i].isDepartment = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isDepartmentMan = false;
                    else
                        $scope.tablerow[i].isDepartmentMan = true;
                }
            } else if (row.attributeName == "Agent") {
                $scope.tablerow[i].isAgent = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isAgentMan = false;
                    else
                        $scope.tablerow[i].isAgentMan = true;
                }
            } else if (row.attributeName == "Location") {
                $scope.tablerow[i].isLocation = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isLocationMan = false;
                    else
                        $scope.tablerow[i].isLocationMan = true;
                }
            } else if (row.attributeName == "Customer") {
                $scope.tablerow[i].isCustomer = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isCustomerMan = false;
                    else
                        $scope.tablerow[i].isCustomerMan = true;
                }
            } else if (row.attributeName == "Supplier") {
                $scope.tablerow[i].isSupplier = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isSupplierMan = false;
                    else
                        $scope.tablerow[i].isSupplierMan = true;
                }
            } else if (row.attributeName == "Designation") {
                $scope.tablerow[i].isDesignation = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isDesignationMan = false;
                    else
                        $scope.tablerow[i].isDesignationMan = true;
                }
            } else if (row.attributeName == "Cost Center") {
                $scope.tablerow[i].isCostCenter = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isCostCenterMan = false;
                    else
                        $scope.tablerow[i].isCostCenterMan = true;
                }
            } else if (row.attributeName == "Company") {
                $scope.tablerow[i].isCompany = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isCompanyMan = false;
                    else
                        $scope.tablerow[i].isCompanyMan = true;
                }
            } else if (row.attributeName == "Quantity (MT) GO") {
                $scope.tablerow[i].isQuantityGO = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isQuantityGOMan = false;
                    else
                        $scope.tablerow[i].isQuantityGOMan = true;
                }
            } else if (row.attributeName == "Quantity (MT) FO") {
                $scope.tablerow[i].isQuantityFO = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isQuantityFOMan = false;
                    else
                        $scope.tablerow[i].isQuantityFOMan = true;
                }
            } else if (row.attributeName == "Port with Sequence") {
                $scope.tablerow[i].isPortSequence = true;
                if (row.isMandatory == 'Y') {
                    if ($scope.isOwner)
                        $scope.tablerow[i].isPortSequenceMan = false;
                    else
                        $scope.tablerow[i].isPortSequenceMan = true;
                }
            }
           

        });
        } 
        
        $scope.creditnoteAcctData.credittables = $scope.tablerow;
        
        $scope.totalAmountCalculation();
    };*/

  
    
   

    $scope.logValidExgRateErrorMessage = "";
    $scope.validateExchangeRate = function(creditnoteAcctData){
        debugger;
        var HdrLogErrMessage="",DtlLogErrMessage = "",loggerMsg="", isFlag=true;
        if(parseFloat(creditnoteAcctData.exchangeRate) < creditnoteAcctData.fromCurrency 
                || parseFloat(creditnoteAcctData.exchangeRate) > creditnoteAcctData.toCurrency){
            HdrLogErrMessage="Please Enter Exchange Rate Between "+creditnoteAcctData.fromCurrency+" and "+
            creditnoteAcctData.toCurrency+"<br><br>";      
            creditnoteAcctData.exchangeRate=0;
            isFlag = false;  
        }
        
        loggerMsg = HdrLogErrMessage
        
        if(loggerMsg !=""){
            isFlag = false;
            $scope.logValidExgRateErrorMessage = loggerMsg;                   
        }   
        return isFlag;
    }
    // Injector

    $scope.submit = function(creditnoteAcctData) {

        // $scope.creditnoteAcctData.creditNoteDate =
        // $('#creditNoteDate').val();
        if($scope.files!=null){
		if ($scope.files.length > 0) {
        if (new validationService().checkFormValidity($scope.creditNoteForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields",logger.getErrorHtmlNew($scope.creditNoteForm.$validationSummary), 5000, 'trustedHtml');
        }
        }else{
                   logger.logError("The Supporting file is not uploaded.");
               }
        }else{
               logger.logError("The Supporting file is not uploaded.");
           }
    };

    $scope.error = function(message) {
        console.log('Error ' + message);
        console.log(sharedProperties);
        console.log(sharedProperties.getErrorObject());
        logger.logErrorHtml(sharedProperties.getErrorObject());
    };
    
    

    
    $scope.save = function() {
    	// A zero line is legitimate (a zero rated / exempt line, or a line that only carries VAT),
    	// so only a blank or non-numeric amount stops the save here. The Credit Note as a whole
    	// still may not come to zero - that is the totalBCAmount check further down.
    	var hasBlankAmount = $scope.creditnoteAcctData.credittables.some(function(row, index) {

    	    var tc = parseFloat(row.tcamount);
    	    var bc = parseFloat(row.bcamount);

    	    if (row.tcamount === '' || row.tcamount === null || row.tcamount === undefined || isNaN(tc)
    	            || row.bcamount === '' || row.bcamount === null || row.bcamount === undefined || isNaN(bc)) {

    	        logger.logError("Please enter the TC Amount and BC Amount at row " + (index + 1));
    	        $scope.addblock = false;

    	        return true;
    	    }

    	    return false;
    	});

    	if (hasBlankAmount) {
    	    return;
    	}


    	$scope.addblock=true;
    	var lockedvoyages=false;
    	 if($scope.creditnoteAcctData.lockedvoyages==true && $scope.creditnoteAcctData.totalBCAmount>500){
    		 lockedvoyages=true;
    	 }
      
        if(!lockedvoyages){
        	  var isExgRateValid = $scope.validateExchangeRate($scope.creditnoteAcctData);
        if($scope.creditnoteAcctData.totalBCAmount!=0){
        if(isExgRateValid){
        if (parseFloat($scope.creditnoteAcctData.totalBCAmount) <= parseFloat($scope.creditnoteAcctData.invoiceAmount) || $scope.creditnoteAcctData.withOutInv == 'Y') {
            if ($scope.edit == false) {
                console.log("creditnoteMasterData ON SAVE :::::::::::::::::::");
                console.log($scope.creditnoteAcctData);
                $http.post('app/creditNote/save', $scope.creditnoteAcctData).success(function(result) {
                    if (result.success) {
	
						result.code = result.creditNoteCode;
                        if ($scope.files.length > 0) {
                            
                            angular.forEach($scope.files, function(files, index) {
                                var frmData = new FormData();
                                frmData.append("file", files);
                                frmData.append("quotation", result.code);
                                $.ajax({
                                    type : "POST",
                                    url : "app/Quotation/saveuploadfile",
                                    data : frmData,
                                    contentType : false,
                                    processData : false,
                                    success : function(result) {
                                        logger.logSuccess("Created successfully!");
                                        $location.path("/transaction/creditnotehdr/list");
                                    }
                                });
                            });

                        }
	
	
                        logger.logSuccess("Saved successfully!");
                        $location.path('/transaction/creditnotehdr/list');
                        var creditCode = result.lCreditNoteBean[0].creditNoteCode;
                        $timeout(function() {
                            var url = 'app/creditNote/print?creditCode=' + creditCode;
                            var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
                            wnd.print();
                        }, 1000);

                    } else {
                        logger.logError("Credit Note Code Already Exist!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            } else {
                console.log("creditnoteMasterData ON UPDATE :::::::::::::::::::");
                console.log($scope.creditnoteAcctData);
                $http.post('app/creditNote/update', $scope.creditnoteAcctData).success(function(result) {
                    console.log("result:::::::app/creditNote/Update:::::::::::");
                    console.log(result);
                    if (result) {
                        logger.logSuccess("Updated successfully!");
                        $location.path('/transaction/creditnotehdr/list');
                    } else {
                        logger.logError("Credit Note Code Already Exist!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            }
        } else {
            var exCredNo = '', exCredNo2 = '', exCredBcAmt = 0.0, exCredBcAmt2 = 0.0, credLogMessage = '';
            angular.forEach($scope.existCNList, function(row, index) {
                if (exCredNo == "") {
                    exCredNo = row.existingCreditNoteNo;
                    exCredBcAmt = row.credBCAmount;
                    credLogMessage = "" + exCredNo + " - " + exCredBcAmt;
                } else {
                    exCredNo2 = row.existingCreditNoteNo;
                    exCredBcAmt2 = row.credBCAmount;
                    credLogMessage += "<br>" + exCredNo2 + " - " + exCredBcAmt2;
                }
            });
            if ($scope.existCNList.length == 0) {
                logger.logError("Credit Note Amount should not exceed Invoice Amount " + "(" + $scope.creditnoteAcctData.invoiceAmount + ")");
            } else {
                logger.logError("Credit Note Amount should not exceed Invoice Amount " + "(" + $scope.creditnoteAcctData.invoiceAmount + ") <br>" + credLogMessage + "");
            }
        }
        
    }else{
        logger.logError($scope.logValidExgRateErrorMessage);
    }
    }else {
        logger.logError("Amount is not to be zero!..");
        $('#addBtn,#updateBtn').attr('disabled', false);
    }
    }else{
 	   logger.logError("The selected voyage is closed in the wpr. And the Total amount is above $500"); 
 		$scope.addblock=false;
    }

    };
    /**
     * total Amount Calculation - calculate from credit note detail table..
     */
    $scope.totalAmountCalculation = function() {
        debugger;
        var crDtlRowDatas = $scope.creditnoteAcctData.credittables;
        var bcAmt = 0, tcAmt = 0,localAmt=0;
        var withVat = $scope.isVatCompany($scope.creditnoteAcctData.companyCode);
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].bcamount);
            tcAmt += parseFloat(crDtlRowDatas[key].tcamount);
            localAmt += parseFloat(crDtlRowDatas[key].localAmount);

            // The VAT of a line is credited too, so it belongs in the totals that go on the header.
            // Only a line with a VAT account of its own counts - VAT that merely came off the
            // source invoice was never part of the Credit Note amount.
            if (withVat && crDtlRowDatas[key].vatAccount) {
                var vatTc = parseFloat(crDtlRowDatas[key].vatAed);
                var vatBc = parseFloat(crDtlRowDatas[key].vatUsd);
                tcAmt += isNaN(vatTc) ? 0 : vatTc;
                bcAmt += isNaN(vatBc) ? 0 : vatBc;
                localAmt += $scope.cnLocalAmtAed(vatTc, vatBc, $scope.creditnoteAcctData.currencyCode);
            }

            $scope.creditnoteAcctData.totalBCAmount = bcAmt.toFixed(2);
            $scope.creditnoteAcctData.totalTCAmount = tcAmt.toFixed(2);
            $scope.creditnoteAcctData.totalLocalAmount = localAmt.toFixed(2);

        });

    }

    $scope.cancel = function() {
        $state.go('app.finance.transaction.creditnotehdr.list');
    };

    var creditCode = $location.search().creditCode;

    console.log('creditCode :::::::::::::::::');
    console.log(creditCode);

    if (creditCode != undefined) {
        var formData = new FormData();
        formData.append("creditCode", creditCode);
        $scope.edit = true;
        $http.get('app/creditNote/getCreditNoteForEdit?creditCode=' + creditCode).success(function(data) {
            console.log('Edit Data:::::::::::::::::');
            console.log(data);
            $scope.acctHeadList = data.acctHeadList;
            $scope.invoiceNoList = data.invoiceList;
            $scope.creditnoteAcctData = data;
            $scope.normaliseVatPerc($scope.creditnoteAcctData.credittables);
            $scope.loadVatLists();
            $scope.totalAmountCalculation();
        }).error(function(data) {
            logger.logError("Unable to Get Data");
        });

    } else {
        $scope.edit = false;
    }

    $scope.isOwner = false;
    $scope.checkOwner = function() {
        $http.get('app/cashbankreceipt/checkOwnerUser').success(function(data) {
            console.log("owner")
            console.log(data)
            $scope.isOwner = data;
        });
    }
    $scope.checkOwner();

});

app.controller('creditNoteCtrlView', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal, utilsService,
        sharedProperties, $state, $injector, ListService, $stateParams,LocalCurrencyExRate) {

    sharedProperties.getObject();

    $scope.dataLoopCount = 0;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.acctHeadList = [];
    $scope.crdtlAcctHeadList = [];
    $scope.invoiceNoList = [];
    $scope.invoiceDetails = [];
    $scope.validated = false;
    $scope.creditnoteAcctData = {
        accountName : '',
        invoiceNo : '',
        invoiceDate : '',
        currencyCode : '',
        exchangeRate : '',
        creditNoteDate : '',
        validCreditNoteDate : '',
        companyCode : '',
        company : '',
        narration : '',
        totalBCAmount : '',
        totalTCAmount : '',
        rebillinvoice:'',
        produuid:'',
        companyCurrency : '',
        credittables : [],
        approvedate: '',
        created_dt:'',
        user_draft_selection_dt:''
    };
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;

    }).error(function(datas) {
    });
    $scope.edit = false;
    $scope.pending = false;
    $scope.isView = false;
	$scope.addblock=false;

    /**
     * datepicker
     * ******************************************************************************************************
     */
    $('#cn_date').datetimepicker({
        format : 'DD/MM/YYYY'
    });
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
    $scope.creditnoteAcctData.creditNoteDate = today;
    $scope.creditnoteAcctData.approvedSign = '';

    $scope.tcamountCalculation = function(bcamount, index, row) {

        row.bcamount = parseFloat(bcamount);
        if ($scope.creditnoteAcctData.exchangeRate != 0 && $scope.creditnoteAcctData.exchangeRate != "") {
            var tcAmt = (parseFloat(bcamount) * $scope.creditnoteAcctData.exchangeRate).toFixed(2);
            row.tcamount = tcAmt;
            $scope.totalAmountCalculation();
        } else {
            $scope.creditnoteAcctData.exchangeRate = 1.0;
            var tcAmt = (parseFloat(bcamount) * $scope.creditnoteAcctData.exchangeRate).toFixed(2);
            row.tcamount = tcAmt;
            $scope.totalAmountCalculation();
        }

    }

    $scope.bcamountCalculation = function(tcamount, index, row) {

        row.tcamount = parseFloat(tcamount);
        if ($scope.creditnoteAcctData.exchangeRate != 0 && $scope.creditnoteAcctData.exchangeRate != "") {
            var bcAmt = (parseFloat(tcamount) / $scope.creditnoteAcctData.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.totalAmountCalculation();
        } else {
            $scope.creditnoteAcctData.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcamount) / $scope.creditnoteAcctData.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
            $scope.totalAmountCalculation();
        }

    }
    /**
     * load Credit Note Detail Table ******************************************
     */
    $scope.loadCrTable = function() {
        var crtable = {};

        crtable = {
            select : '',
            slNo : 1,
            crdtlAccountHead : '',
            subAcctCode : '',
            subAcctName : '',
            narration : '',
            bcamount : '',
            tcamount : '',
            vatAccount : '',
            vatCode : '',
            vatPerc : '',
            vatAed : '',
            vatUsd : '',
            voyageCode : '',
            vesselCode : '',
            vesselName : '',
            sectorCode : '',
            sectorName : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            approvedSign : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            attributeList : []

        };

        $scope.creditnoteAcctData.credittables.push(crtable);

    }
    // add Row - detail table
    $scope.addCredRow = function(tables) {
        var len = tables.length;
        var table = {
            select : '',
            slNo : 1,
            crdtlAccountHead : '',
            subAcctCode : '',
            narration : '',
            bcamount : '',
            tcamount : '',
            vatAccount : '',
            vatCode : '',
            vatPerc : '',
            vatAed : '',
            vatUsd : '',
            voyageCode : '',
            vesselCode : '',
            sectorCode : '',
            employeeCode : '',
            portCode : '',
            portSequence : '',
            departmentCode : '',
            agentCode : '',
            countryCode : '',
            customerCode : '',
            supplierCode : '',
            designationCode : '',
            costCenter : '',
            companyCode : '',
            quantityGO : '',
            quantityFO : '',
            isVoyage : false,
            isVessel : false,
            isService : false,
            isEmployee : false,
            isPort : false,
            isDepartment : false,
            isAgent : false,
            isLocation : false,
            isCustomer : false,
            isSupplier : false,
            isDesignation : false,
            isCostCenter : false,
            isCompany : false,
            isQuantityGO : false,
            isQuantityFO : false,
            isPortSequence : false,
            attributeList : [],
            files:[]
        };
        table.slNo = len + 1;
        tables.push(table);
    };

    $scope.loadCrTable();
    
        $scope.downloadNewFile = function(id) {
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

    // remove Row - detail table
    $scope.removeCredRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {
            }
        });
        angular.forEach($scope.tablerow, function(row, index) {
            row.slNo = index + 1;
        });
        $scope.creditnoteAcctData.credittables = $scope.tablerow;
        $scope.totalAmountCalculation();
    };

    /**
     * total Amount Calculation - calculate from credit note detail table..
     */
    $scope.totalAmountCalculation = function() {
        var crDtlRowDatas = $scope.creditnoteAcctData.credittables;
        var bcAmt = 0, tcAmt = 0;
        angular.forEach(crDtlRowDatas, function(item, key) {
            bcAmt += parseFloat(crDtlRowDatas[key].bcamount);
            tcAmt += parseFloat(crDtlRowDatas[key].tcamount);

            // A line with a VAT account of its own has that VAT posting row filtered out of the
            // list, so add its VAT back here - it is part of the Credit Note amount.
            if (crDtlRowDatas[key].vatAccount) {
                var vatTc = parseFloat(crDtlRowDatas[key].vatAed);
                var vatBc = parseFloat(crDtlRowDatas[key].vatUsd);
                tcAmt += isNaN(vatTc) ? 0 : vatTc;
                bcAmt += isNaN(vatBc) ? 0 : vatBc;
            }

            $scope.creditnoteAcctData.totalBCAmount = bcAmt.toFixed(2);
            $scope.creditnoteAcctData.totalTCAmount = tcAmt.toFixed(2);

        });

    }

    $scope.cancel = function() {
        $state.go('app.finance.transaction.creditnotehdr.list');
    };

    $scope.cancel1 = function() {
        $state.go('app.reports.finance.invoiceInformation');
    };

    var creditCode = $location.search().creditCode;

    var creditNoteNo = $location.search().creditNoteNo;

    var creditCodePending = $location.search().creditPendingCode;

    console.log('creditCode :::::::::::::::::');
    console.log(creditNoteNo);

    if (creditCode == undefined) {
        creditCode = $stateParams.creditCode;
    }

    if (creditNoteNo == undefined) {
        creditNoteNo = $stateParams.creditNoteNo;
    }

    if (creditCodePending != undefined) {
        $scope.pending = true;
        creditCode = creditCodePending;
        creditNoteNo = creditCodePending;
    }
    
   $scope.creditCode = creditCode;

    var isdigital = false;
    $scope.approvedSign = "";
    if (creditCode != undefined) {
        if ($scope.pending == false) {
            $http.get('app/creditNote/getCreditNoteDigitalSign?creditCode=' + creditCode).success(function(data) {
                console.log('Digital Sign Data:::::::::::::::::');
                console.log(data);
                if (data.approvedSign != null && data.approvedSign != "" && data.approvedSign != undefined) {
                    $scope.isApproval = true;
                    $scope.approvedSign = data.approvedSign;
                    isdigital = true;
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).regenerate(data.approvedSign);
                }
                if (data.rejectedRemarks != null && data.rejectedRemarks != "" && data.rejectedRemarks != undefined) {
                    $scope.isApproval = false;
                    isdigital = true;
                    $scope.approvedSign = data.rejectedRemarks;
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).regenerate(data.rejectedRemarks);
                }
            }).error(function(data) {
                logger.logError("Unable to Get Data");

            });
            if (!isdigital) {
                $("#approvalDiv").css("display", "none");
            }
        }

    }

    $scope.creditTable = false;
    if (creditNoteNo != undefined) {
        if ($scope.pending == false) {
            $http.get('app/creditNote/getCreditNoteDigitalSign?creditCode=' + creditNoteNo).success(function(data) {
                console.log('Digital Sign Data:::::::::::::::::');
                console.log(data);
                $scope.creditTable = true;
                if (data.approvedSign != null && data.approvedSign != "" && data.approvedSign != undefined) {
                    $scope.isApproval = true;
                    $scope.creditTable = true;
                    $scope.approvedSign = data.approvedSign;
                    isdigital = true;
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).regenerate(data.approvedSign);
                }
                if (data.rejectedRemarks != null && data.rejectedRemarks != "" && data.rejectedRemarks != undefined) {
                    $scope.isApproval = false;
                    $scope.creditTable = true;
                    isdigital = true;
                    $scope.approvedSign = data.rejectedRemarks;
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).regenerate(data.rejectedRemarks);
                }
            }).error(function(data) {
                logger.logError("Unable to Get Data");

            });
            if (!isdigital) {
                $("#approvalDiv").css("display", "none");
            }
        }
    }

    // Edit function
    $scope.getPendingRecordDetails = function(creditCode) {
        if (creditCode != undefined) {
            $scope.isView = true;
            var formData = new FormData();
            formData.append("creditCode", creditCode);
            $http.get('app/creditNote/getCreditNoteForView?creditCode=' + creditCode).success(function(data) {
                console.log('View Data:::::::::::::::::');
                
                LocalCurrencyExRate.getLoggedCompany(data.creditNoteDate)
                .success(function(datas) {
                    $scope.localCurrencyExRate = datas;
                })
                .error(function() {
                    logger.logError("Error fetching exchange rate");
                });
                
                
                console.log(data);
                $scope.creditnoteAcctData = data;
                $scope.totalAmountCalculation();
                if ($scope.pending) {
                    var signedSig = document.getElementById("signedSig");
                    $("#signedSig").css("display", "none");
                    $('.sigPad').signaturePad();
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).clearCanvas();
                } else {
                    $("#drawSign").css("display", "none");
                    $("#checkBox").css("display", "none");
                    if (isdigital) {
                        $("#approvalDiv").css("display", "block");
                    }
                }
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });

        } else {
            $scope.edit = false;
        }
    }

    $scope.getPendingRecordDetails(creditCode);

    $scope.getPendingRecordDetails = function(creditNoteNo) {
        if (creditNoteNo != undefined) {
            $scope.isView = true;
            var formData = new FormData();
            formData.append("creditCode", creditNoteNo);
            $http.get('app/creditNote/getCreditNoteForView?creditCode=' + creditNoteNo).success(function(data) {
                console.log('View Data:::::::::::::::::');
                console.log(data);
                $scope.creditnoteAcctData = data;
                $scope.totalAmountCalculation();
                if ($scope.pending) {
                    var signedSig = document.getElementById("signedSig");
                    $("#signedSig").css("display", "none");
                    $('.sigPad').signaturePad();
                    $('.sigPad').signaturePad({
                        displayOnly : true
                    }).clearCanvas();
                } else {
                    $("#drawSign").css("display", "none");
                    $("#checkBox").css("display", "none");
                    if (isdigital) {
                        $("#approvalDiv").css("display", "block");
                    }
                }
            }).error(function(data) {
                logger.logError("Unable to Get Data");
            });

        } else {
            $scope.edit = false;
        }
    }

    $scope.getPendingRecordDetails(creditNoteNo);

    $scope.isApproval;

    $scope.creditNodeList = [];

    // Getting pending node list

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.isreject = false;

    $scope.getCreditNoteListUtil = function() {
        $scope.rowCollection = [];
        var start = new Date().getTime();
        var url = 'app/creditNote/cnlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("data::::::::::getCreditNoteListUtil:::::::::");
            console.log(data);
            if (data.success == true) {
                //forloop
                for(var i =0;i<data.lCreditNoteBean.length;i++){
                    var dateSplitted = data.lCreditNoteBean[i].creditNoteDate.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                   data.lCreditNoteBean[i].creditNoteDate1=ms;
                 }
                $scope.pushCreditNoteListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.pushCreditNoteListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lCreditNoteBean)) {
            $scope.showEmptyLabel = true;
        } else {
            $scope.rowCollection = $scope.rowCollection.concat(data.lCreditNoteBean);
            $scope.approve($scope.rowCollection);
        }
    };

    $scope.selectedrow = [];

    $scope.approve = function(rowCollection) {
        $scope.selectedrow = []
        console.log("rowCollection");
        console.log(rowCollection);
        if ($scope.pending) {
            var isPending = false;
            angular.forEach(rowCollection, function(row, index) {
                var check = row.approveStatus;
                if (check == "N") {
                    console.log("isrecord");
                    console.log(row);
                    isPending = true;
                    $scope.selectedrow.push(row);
                }
            });

            if (isPending) {
                $scope.pending = true;
                creditCode = $scope.selectedrow[0].creditNoteCode;
                $location.url('/transaction/creditnotehdr/pending?creditPendingCode=' + $scope.selectedrow[0].creditNoteCode);
                $("#output").val = '';
                $scope.getPendingRecordDetails(creditCode);
                $scope.getPendingRecordDetails(creditNoteNo);
            } else {
                logger.logError("No Records Found");
                $state.go('app.finance.transaction.creditnotehdr.list');
            }
        }

    }

    $scope.checkboxModel = {
        value1 : true,
        value2 : false
    };

    $scope.checkboxModel.value1 = 'YES'

    $scope.approvedCheck = function() {
        $scope.isreject = false;
        $scope.checkboxModel.value2 = 'NO'
        $scope.checkboxModel.value1 = 'YES'
        $('.sigPad').signaturePad({
            displayOnly : true
        }).clearCanvas();
        $("#signCanvas").css("width", "350");
        $("#signCanvas").css("heigth", "55");

    }

    $scope.rejectedCheck = function() {
        $scope.isreject = true;
        $scope.checkboxModel.value1 = 'NO'
        $scope.checkboxModel.value2 = 'YES'
        $('.sigPad').signaturePad({
            displayOnly : true
        }).clearCanvas();
        $("#signCanvas").css("width", "450");
        $("#signCanvas").css("heigth", "55");

    }

    $scope.save = function() {
    	$scope.addblock=true;
        if ($scope.pending) {
            var approvedSign = "";
            var rejectedRemarks = "";
            // The signature pad (#output) is commented out in creditNoteView.jsp, so the
            // backend cannot infer Reject from the sign/remarks; send the choice explicitly.
            var isReject = ($scope.isreject == true && $scope.checkboxModel.value2 == 'YES');
            if (isReject) {
                rejectedRemarks = $("#output").val();
            }
            if ($scope.isreject == false && $scope.checkboxModel.value1 == 'YES') {
                approvedSign = $("#output").val();
            }
            var resultbean = {
                creditNoteCode : creditCode,
                approvedSign : approvedSign,
                rejectedRemarks : rejectedRemarks,
                approveStatus : isReject ? 'R' : 'Y'
            }
            console.log("resultbean");
            console.log(resultbean);
            $http.post('app/creditNote/approveCreditNoteSign', resultbean).success(function(data) {
                if (isReject) {
                    if (data) {
                        logger.logSuccess("Reject Record Successfully!");
                    } else {
                        logger.logError("Reject Record Un Successfull");
                    }
                    $state.go('app.finance.transaction.creditnotehdr.list');
                } else if (data) {

                    logger.logSuccess("Approve Record Successfully!");
                   /* $('.sigPad').signaturePad({
                        displayOnly : true
                    }).clearCanvas();*/
                 /*   $("#signCanvas").css("width", "350");
                    $("#signCanvas").css("heigth", "55");*/
                   /* $scope.getCreditNoteListUtil();*/
                    $http.post('app/creditNote/replyMail', resultbean.creditNoteCode).success(function(result) {
                        if (result.edit == true) {
                            logger.logSuccess("Mail sent Successfull");
                            $state.go('app.finance.transaction.creditnotehdr.list');

                        }

                    })
                 
                } else {
                    logger.logError("Approve Record Un Successfull");

                     $state.go('app.finance.transaction.creditnotehdr.list');
                }
            }).error(function(data) {
                console.log("data" + data);
            });

        }

    }

    $scope.clear = function() {
        $('.sigPad').signaturePad({
            displayOnly : true
        }).clearCanvas();

    }

    $scope.reject = function() {
        $scope.isreject = true;
        $('.sigPad').signaturePad({
            displayOnly : true
        }).clearCanvas();
        $("#signCanvas").css("width", "450");
        $("#signCanvas").css("heigth", "65");
    }

    // Function to clear canvas

    $scope.printDiv = function(creditCode) {
        var url = 'app/creditNote/print?creditCode=' + creditCode;
        var wnd = window.open(url, 'Simatech', 'height=400,width=750,top=100,left=100,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();

    }

});

app.service("ListService", function($http, $q) {

    this.getDateInDDMMYYYY = function convert(str) {
        var date = new Date(str), mnth = ("0" + (date.getMonth() + 1)).slice(-2), day = ("0" + date.getDate()).slice(-2);
        return [ day, mnth, date.getFullYear() ].join("/");
    }
});

app.controller('tableCtrl', function($scope, $http, $filter, logger) {

$scope.$watch('creditnoteAcctData.companyCode', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
                $http.get('app/commonUtility/voyageListByCompanycredit?company='+newValue).success(function(datas) {
                    $scope.voyageList = datas;
                    }).error(function(datas) {
                });
       
        }
    });

//Voyage based PORT display //
$scope.$watch('creditnoteAcctData.credittables[trIndex].voyageCode', function(newValue, oldValue) {
    if(newValue!=undefined && newValue!=null && newValue!='' && newValue!='MISC.VOYAGES'){
        $http.post('app/commonUtility/getPortByVoyage?voyageId='+newValue).success(function(datas) {
            $scope.portList = datas.portList;
        }); 
        
    
    }
    else{
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            }).error(function(datas) {
        });  
    }
})

$scope.$watch('creditnoteAcctData.credittables[trIndex].bcamount', function(newValue, oldValue) {
	if (newValue != '' && newValue != undefined) {
		var row = $scope.creditnoteAcctData.credittables[$scope.$index];
		row.localAmount = $scope.cnLocalAmtAed(row.tcamount, newValue, $scope.creditnoteAcctData.currencyCode);
		if ($scope.calculateVatAmount) {
			$scope.calculateVatAmount(row);
		}
		$scope.totalAmountCalculation();
	}
})

// VAT % picked by hand (or defaulted from the mapping) -> re-derive this line's VAT amounts
$scope.$watch('creditnoteAcctData.credittables[trIndex].vatPerc', function(newValue, oldValue) {
	if (newValue === oldValue || !$scope.calculateVatAmount) {
		return;
	}
	var row = $scope.creditnoteAcctData.credittables[$scope.$index];
	if (row != undefined) {
		$scope.calculateVatAmount(row);
		$scope.totalAmountCalculation();
	}
})
//Voyage based PORT display //
    
    $scope.$watch('creditnoteAcctData.credittables[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (newValue == '10080001') {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;

                }).error(function(datas) {
                });
                    }
                });
            } 

            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004') 
            {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
                });
            } 
            
            else if (newValue == '20050015') {
				$http.get("app/purchaseinvoice/getaccounttype?accountType=" + newValue).success(function(response) {
					$scope.creditnoteAcctData.credittables[$scope.$index].accounttype = response.accountType;

					$scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
					$scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCodeMAN = true;

					$http.get('app/commonUtility/getonlypayerForJV').success(function(datas) {
						$scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
					}).error(function(datas) {
					});

				});


			}
            else if(newValue =='20020006'){ 
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode = false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtorsCR1').success(function(datas) {
                   
                        $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas; 
                    
                });
            }
                    
                });
            }
           /* else if (newValue == '20010001') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } else if (newValue == '20010001') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } */else if (newValue == '10070001') {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get("app/commonUtility/getStaffListForAdvances?companyCode="+$scope.creditnoteAcctData.companyCode).success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
                    }
            }); 
                
            }/*else if (newValue == '10090017') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            } */
            
            else if (newValue == '20010002') {
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }
                    else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                }); 
                    }
                });
               
            }else if(newValue == '20010004'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;

                $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });   
                    }
                });
            }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
                $http.get("app/purchaseinvoice/getaccounttype?accountType="+newValue).success(function(response){
                    $scope.creditnoteAcctData.credittables[$scope.$index].accounttype=response.accountType;
                    //if (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ){
                    if ( (response.accountType == 'P' && (newValue.substring(0, 1)=='4' || newValue.substring(0, 1)=='5') ) 
                            && (newValue.substring(0, 1)=='6' || newValue.substring(0, 1)=='7') ){
                        isSubAccountCode =false;
                        
                    }else{
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;

                $http.get('app/commonUtility/getVessel').success(function(datas) {
                   
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                });  
                    }
                });
            } else {
                $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = [];
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = false;
            }

            // VAT defaults for the picked account head - same mapping the General Invoice uses.
            // Only when the account head actually changes: on the first pass the watcher is just
            // reporting the value a row was loaded with (an edit, or lines pulled off an invoice),
            // and that row already carries the VAT it should keep.
            var vatRowIndex = $scope.$index;
            var vatRow = $scope.creditnoteAcctData.credittables[vatRowIndex];
            var accountHeadChanged = (newValue !== oldValue);
            if (accountHeadChanged && vatRow != undefined && $scope.isVatCompany != undefined && $scope.isVatCompany($scope.creditnoteAcctData.companyCode)) {
                var vatPayload = {
                    companyCode : $scope.creditnoteAcctData.companyCode,
                    accountName : $scope.creditnoteAcctData.accountName,
                    currencyCode : $scope.creditnoteAcctData.currencyCode,
                    exchangeRate : $scope.creditnoteAcctData.exchangeRate,
                    credittables : [ {
                        crdtlAccountHead : newValue,
                        tcamount : vatRow.tcamount,
                        bcamount : vatRow.bcamount
                    } ]
                };
                $http.post('app/creditNote/vatAccount', vatPayload).success(function(datas) {
                    var target = $scope.creditnoteAcctData.credittables[vatRowIndex];
                    if (target == undefined) {
                        return;
                    }
                    if (datas.success == true && datas.bCreditNote != null) {
                        if (target.tcamount == '' || target.tcamount == null || target.tcamount == undefined) {
                            target.tcamount = 0;
                        }
                        if (target.bcamount == '' || target.bcamount == null || target.bcamount == undefined) {
                            target.bcamount = 0;
                        }
                        var vatDefaults = datas.bCreditNote;
                        target.vatAccount = vatDefaults.vatAccount == null ? '' : vatDefaults.vatAccount;
                        target.vatCode = vatDefaults.vatCode == null ? '' : vatDefaults.vatCode;
                        target.vatPerc = isNaN(parseFloat(vatDefaults.vatPerc)) ? '' : parseFloat(vatDefaults.vatPerc).toString();
                        $scope.calculateVatAmount(target);
                        $scope.totalAmountCalculation();
                    } else if (datas.success == false) {
                        target.crdtlAccountHead = '';
                        logger.logError(datas.message);
                    }
                }).error(function(datas) {
                });
            }

            $http.get('app/commonUtility/getAttributesList?accountCode=' + newValue).success(function(datas) {
                $scope.creditnoteAcctData.credittables[$scope.$index].attributeList = datas;
                if (newValue == oldValue) {
                    $scope.isOnChange = false;
                } else {
                    $scope.isOnChange = true;
                }
                if ((!$scope.edit || $scope.isOnChange) && ($scope.creditnoteAcctData.invoiceNo.indexOf("SIN") == -1 && $scope.creditnoteAcctData.invoiceNo.indexOf("SIPHC") == -1 && $scope.creditnoteAcctData.invoiceNo.indexOf("SIGI") == -1 && $scope.creditnoteAcctData.invoiceNo.indexOf("GSUGI") == -1)) {

                //    $scope.creditnoteAcctData.credittables[$scope.$index].voyageCode = '';
               //     $scope.creditnoteAcctData.credittables[$scope.$index].vesselCode = '';
               //     $scope.creditnoteAcctData.credittables[$scope.$index].sectorCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].employeeCode = '';
               //     $scope.creditnoteAcctData.credittables[$scope.$index].portCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].portSequence = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].departmentCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].agentCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].countryCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].customerCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].supplierCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].designationCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].costCenter = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].companyCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].quantityGO = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].quantityFO = '';
                }

                $scope.creditnoteAcctData.credittables[$scope.$index].isVoyage = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isVessel = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isService = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isEmployee = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isPort = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isDepartment = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isAgent = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isLocation = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCustomer = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isSupplier = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isDesignation = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenter = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCompany = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGO = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFO = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequence = false;

                // code added for mandatory
                $scope.creditnoteAcctData.credittables[$scope.$index].isVoyageMan = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isVesselMan = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isServiceMan = false;

                angular.forEach($scope.creditnoteAcctData.credittables[$scope.$index].attributeList, function(row, rowindex) {
                    debugger;
                    if (row.attributeName == "Voyage") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isVoyage = true;

                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isVoyageMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isVoyageMan = true;
                        }
                    } else if (row.attributeName == "Vessel") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isVessel = true;

                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isVesselMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isVesselMan = true;
                        }
                    } else if (row.attributeName == "Service") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isService = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isServiceMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isServiceMan = true;
                        }
                    } else if (row.attributeName == "Employee") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isEmployee = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isEmployeeMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isEmployeeMan = true;
                        }
                    } else if (row.attributeName == "Port") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isPort = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isPortMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isPortMan = true;
                        }
                    } else if (row.attributeName == "Department") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isDepartment = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isDepartmentMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isDepartmentMan = true;
                        }
                    } else if (row.attributeName == "Agent") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isAgent = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isAgentMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isAgentMan = true;
                        }
                    } else if (row.attributeName == "Location") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isLocation = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isLocationMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isLocationMan = true;
                        }
                    } else if (row.attributeName == "Customer") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCustomer = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCustomerMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCustomerMan = true;
                        }
                    } else if (row.attributeName == "Supplier") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isSupplier = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isSupplierMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isSupplierMan = true;
                        }
                    } else if (row.attributeName == "Designation") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isDesignation = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isDesignationMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isDesignationMan = true;
                        }
                    } else if (row.attributeName == "Cost Center") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenter = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenterMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenterMan = true;
                        }
                    } else if (row.attributeName == "Company") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCompany = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCompanyMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isCompanyMan = true;
                        }
                    } else if (row.attributeName == "Quantity (MT) GO") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGO = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGOMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGOMan = true;
                        }
                    } else if (row.attributeName == "Quantity (MT) FO") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFO = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFOMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFOMan = true;
                        }
                    } else if (row.attributeName == "Port with Sequence") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequence = true;
                        if (row.isMandatory == 'Y') {
                            if ($scope.isOwner)
                                $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequenceMan = false;
                            else
                                $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequenceMan = true;
                        }
                    }
                });
            }).error(function(datas) {
            });

        }
    });
    
    
    $scope.$watch('creditnoteAcctData.credittables[trIndex].subAcctCode', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            $scope.creditnoteAcctData.credittables[$scope.$index].subAcctCode = newValue;
        }

    });

    $scope.$watch('creditnoteAcctData.credittables[trIndex].voyageCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {

            $http.get('app/commonUtility/getVesselServicecredit?voyageCode=' + newValue).success(function(datas) {
                $scope.creditnoteAcctData.credittables[$scope.$index].voyageCode = datas.voyageCode;
                $scope.creditnoteAcctData.credittables[$scope.$index].vesselCode = datas.vesselCode;
                $scope.creditnoteAcctData.credittables[$scope.$index].sectorCode = datas.sectorCode;
               
            }).error(function(datas) {
            });
            
            $http.get('app/purchaseinvoice/getVoyagecheck?voyageCode='+newValue + '&accountcode='+$scope.creditnoteAcctData.credittables[$scope.$index].crdtlAccountHead).success(function(datas) {
                if(datas.success==true){
               // 	$timeout(function() {
             //    logger.logError("The selected voyage("+newValue+") is closed("+datas.date+") in the wpr.");
    		//	   $scope.creditnoteAcctData.credittables[$scope.$index].voyageCode='';
                	
                //	},50, false); 
                	
                	$scope.creditnoteAcctData.lockedvoyages=true;
                }            
                 }).error(function(datas) {
             });

        }
    });

});

app.controller('tableViewCtrl', function($scope, $http, $filter, logger) {

    $scope.$watch('creditnoteAcctData.credittables[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            if (newValue == '10080001') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeDebtors').success(function(datas) {

                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            }
            else if(newValue=='10070002' || newValue=='10120001' || newValue == '20010001' || newValue == '10090017' || newValue == '10070004' || newValue == '10040007' || newValue == '10040008' || newValue == '10040004') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/tradecreditorslist').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } else if (newValue == '10070001') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getStaffListForAdvances').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
                });
            } 
            else if (newValue == '20010002') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getAgentList').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    }).error(function(datas) {
                }); 
            
            
            
        }else if(newValue == '20010004'){
            $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;

            $http.get('app/commonUtility/getJvPartnerAccount').success(function(datas) {
                $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
            });   
        }else if(newValue == '10050001' ||newValue == '10050002' || newValue == '50020002' || newValue == '50020001'){
            $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;

            $http.get('app/commonUtility/getVessel').success(function(datas) {
               
                $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                }).error(function(datas) {
            });   
        } 
           /* else if (newValue == '20010001') {
                $http.get('app/commonUtility/getSubAccountCodeListTradeCreditors').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            }*//* else if (newValue == '10090017') {
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                $http.get('app/commonUtility/getonlySupplier').success(function(datas) {
                    $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = datas;
                    $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = true;
                }).error(function(datas) {
                });
            }*/ else {
                $scope.creditnoteAcctData.credittables[$scope.$index].subAccountCodeList = [];
                $scope.creditnoteAcctData.credittables[$scope.$index].isSubAccountCode = false;
            }

            $http.get('app/commonUtility/getAttributesList?accountCode=' + newValue).success(function(datas) {
                $scope.creditnoteAcctData.credittables[$scope.$index].attributeList = datas;
                if (newValue == oldValue) {
                    $scope.isOnChange = false;
                } else {
                    $scope.isOnChange = true;
                }
                if (!$scope.isView || $scope.isOnChange) {
                 //   $scope.creditnoteAcctData.credittables[$scope.$index].voyageCode = '';
                //    $scope.creditnoteAcctData.credittables[$scope.$index].vesselCode = '';
                //    $scope.creditnoteAcctData.credittables[$scope.$index].sectorCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].employeeCode = '';
                //    $scope.creditnoteAcctData.credittables[$scope.$index].portCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].portSequence = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].departmentCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].agentCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].countryCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].customerCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].supplierCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].designationCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].costCenter = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].companyCode = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].quantityGO = '';
                    $scope.creditnoteAcctData.credittables[$scope.$index].quantityFO = '';
                }

                $scope.creditnoteAcctData.credittables[$scope.$index].isVoyage = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isVessel = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isService = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isEmployee = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isPort = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isDepartment = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isAgent = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isLocation = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCustomer = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isSupplier = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isDesignation = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenter = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isCompany = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGO = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFO = false;
                $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequence = false;

                angular.forEach($scope.creditnoteAcctData.credittables[$scope.$index].attributeList, function(row, rowindex) {

                    if (row.attributeName == "Voyage") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isVoyage = true;
                    } else if (row.attributeName == "Vessel") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isVessel = true;
                    } else if (row.attributeName == "Service") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isService = true;
                    } else if (row.attributeName == "Employee") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isEmployee = true;
                    } else if (row.attributeName == "Port") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isPort = true;
                    } else if (row.attributeName == "Department") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isDepartment = true;
                    } else if (row.attributeName == "Agent") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isAgent = true;
                    } else if (row.attributeName == "Location") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isLocation = true;
                    } else if (row.attributeName == "Customer") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCustomer = true;
                    } else if (row.attributeName == "Supplier") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isSupplier = true;
                    } else if (row.attributeName == "Designation") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isDesignation = true;
                    } else if (row.attributeName == "Cost Center") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCostCenter = true;
                    } else if (row.attributeName == "Company") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isCompany = true;
                    } else if (row.attributeName == "Quantity (MT) GO") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityGO = true;
                    } else if (row.attributeName == "Quantity (MT) FO") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isQuantityFO = true;
                    } else if (row.attributeName == "Port with Sequence") {
                        $scope.creditnoteAcctData.credittables[$scope.$index].isPortSequence = true;
                    }
                });
            }).error(function(datas) {
            });

        }
    });

    $scope.$watch('creditnoteAcctData.credittables[trIndex].subAcctCode', function(newValue, oldValue) {

        if (newValue != '' && newValue != undefined) {
            $scope.creditnoteAcctData.credittables[$scope.$index].subAcctCode = newValue;
        }

    });
});

app.factory('creditNoteService',function($http){

    return{
        exchangeRate : function(currencyCode){
            var url = 'app/vendorMaster/exchangeRate?currencyCode=' + currencyCode;
            return $http.get(url).then(function(result){
                return result;
            });
        },
        
        dropDownList :function(){
            return $http.get('app/vendorMaster/dropDownList').then(function(result){
                return result;
            });
        }
        
    }
    
});
