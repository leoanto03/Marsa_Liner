

app.controller('dnrequestAddCtrl', function($filter, $scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    
  
    $scope.rowCollection = [];
    $scope.offsetCount = 0;
    $scope.limitCount = 10;
    $scope.itemsByPage = 150;

    $scope.edit = false;

    $scope.userId = '';

    $stateParams.invoiceNo = $location.search().invoiceNo;
   
    
    
    
    
    
    
    //romoveCred Row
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
        $scope.cnReq.debittables = $scope.tablerow;
       
        var cnamt1 = 0;
        for (var i = 0; i < $scope.cnReq.debittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.debittables[i].bcamount;
            cnamt = cntempamt;
            cnamt1 += cnamt;
            $scope.cnReq.creditAmount = cnamt1;
        }

    };

    //get List
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    
    
    $http.get('app/Quotation/getPayer').success(function(datas) {
        $scope.payerList = datas;
    }).error(function(datas) {
    });

    $scope.departmentList = [];
    $http.get('app/dispute/departmentListforCNReq').success(function(data) {
        if (data != null) {
            debugger;
            $scope.departmentList = data;
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cnTypeList = [];
    $scope.cnTypeList = [ {
        id : 'P',
        text : 'Partial CN'
    }, {
        id : 'F',
        text : 'Full CN'
    }, {
        id : 'A',
        text : 'Additional debit note'
    } ];
    
    
    
    $scope.invoicedtlamount = 0.0;
    $scope.dtldisabled = true;
    $scope.$watch('cnReq.cnType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'F') {
                var amount = 0.0;
                $scope.dtldisabled = true;
                angular.forEach($scope.invoicedtlamount, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;
                $scope.cnReq.debittables = angular.copy($scope.invoicedtlamount);
                $scope.cnamountCalculation();
            } else if (newValue == 'P') {
                $scope.dtldisabled = false;
            }
        }

    });
    
   
    
    $scope.catCNList = [];
    $scope.catCNList = [ {
        id : 'C',
        text : 'COD'
    }, {
        id : 'P',
        text : 'INCORRECT PAYER'
    }, {
        id : 'TI',
        text : 'INCORRECT TDR INPUT'
    }, {
        id : 'DB',
        text : 'INCORRECT DF BILLING'
    }, {
        id : 'RD',
        text : 'RATE DISPUTE'
    }, {
        id : 'SE',
        text : 'SYSTEM ERROR'
    }, {
        id : 'W',
        text : 'WAIVER'
    }, {
        id : 'BR',
        text : 'BAF REFUND'
    } ];

    $scope.invoiceNoList = [];

    $('#invoiceNo').selectivity({
        ajax : {
            url : 'app/dnRequest/listInvoice',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    invoiceNo : term,
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    count : item.count
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lCorgList,
                    more : (offset + data.lCorgList.length > data.total_count)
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
    
    
    var invoiceno = $stateParams.invoiceno;
    var quotNo = $stateParams.revQuo;
    $scope.disputesr = false;
    if (invoiceno != undefined && invoiceno != null && invoiceno != "") {
        $scope.disputesr = true;
        var url = 'app/dnRequest/viewInvoice?invoiceNo=' + invoiceno;
        $http.post(url).success(function(data) {
            if (data.success == true) {
                $scope.cnReq = data.lCorgList[0];
                $scope.cnReq.dateRaised = today;

                $scope.creditNoteDtlList(invoiceno);
                $scope.changeFirst(invoiceno, quotNo);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    
    $('#invoice').selectivity({
        ajax : {
            url : 'app/dnRequest/listInvoice',
            dataType : 'json',
            minimumInputLength : 5,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    invoiceNo : term.toUpperCase(),
                    page : 1 + Math.floor(offset / 30)
                };
            },
            processItem : function(item) {
                return {
                    id : item.id,
                    text : item.text,
                    count : item.count
                };
            },
            results : function(data, offset) {
                return {
                    results : data.lCorgList,
                    more : (offset + data.lCorgList.length > data.total_count)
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

    $scope.cnReq = {
        dateRaised : ''
    };   
   
    
    $('#date_raised').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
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
    $scope.cnReq.dateRaised = today;
    
    
    $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
        $scope.crdtlAcctHeadList = datas.commonUtilityBean;
    }).error(function(data) {
    });

    
    
    
    $('#invoice').on('selectivity-selected', function(obj) {
        var invoice = obj.id;      

        console.log("-------");
        console.log(obj);
        if (obj.item.count > 0) {
            logger.logError("DN Request already generated with invoice (" + invoice + ").");
            $("#invoice .selectivity-single-select-input").val('');
        } else {

            var url = 'app/dnRequest/viewInvoice?invoiceNo=' + invoice;
            $http.post(url).success(function(data) {
                if (data.success == true) {
                    $scope.cnReq = data.lCorgList[0];
                    $scope.cnReq.dateRaised = today;

                    $scope.creditNoteDtlList(invoice);
                    $scope.changeFirst(invoiceno, quotNo);

                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });

        }
    });
    
    
    
    $scope.bcamountCalculation = function(tcAmount, index, row) {

       
        if ($scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "" && $scope.cnReq.exchangeRate != undefined) {
            var bcAmt = (parseFloat(tcAmount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcAmount = bcAmt;
            $scope.cnamountCalculation();
        } else {
            $scope.cnReq.exchangeSRate = 1.0;
            var bcAmt = (parseFloat(tcAmount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcAmount = bcAmt;
            $scope.cnamountCalculation();
        }

    }
    
    
    
    
    
    
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    
    
    
    
    $scope.tcamountCalculation = function(bcAmount, index, row) {
       if ($scope.cnReq.exchangeRate != undefined && $scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "") {
            var tcAmount = Number((parseFloat(bcAmount) * $scope.cnReq.exchangeRate));
            row.tcAmount = parseFloat($scope.checkIsNaN(tcAmount)).toFixed(3);
            $scope.cnamountCalculation();

        } else {
            $scope.cnReq.exchangeRate = 1;
            var bcAmount = Number((parseFloat(bcAmount) * $scope.cnReq.exchangeRate));
            row.bcAmount = parseFloat($scope.checkIsNaN(bcAmount)).toFixed(3);
            $scope.cnamountCalculation();
        }

    }

    $scope.cnamountCalculation = function() {
        var cnamt1 = 0;
        $scope.cnReq.creditAmount = 0;
        for (var i = 0; i < $scope.cnReq.debittables.length; i++) {
            var cnamt = 0;
            var cntempamt = $scope.cnReq.debittables[i].bcAmount;
            cnamt = cntempamt;
            cnamt1 += parseFloat(cnamt);
            $scope.cnReq.creditAmount = cnamt1;
        }

    }

    if (quotNo == null) {
        quotNo = "";

    }

    
    
    
    
    
    
    $scope.creditNoteDtlList = function(invoiceNo) {

        $http.get('app/debitnote/getDebitDtlFromInv?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.cnReq.debittables = datas;
                $scope.cnReq.debittables.revQuo = null;
                var amount = 0.0;
                $scope.invoicedtlamount = angular.copy(datas);
                angular.forEach($scope.cnReq.debittables, function(bean, idx) {
                    amount = amount + parseFloat(bean.tcamount);
                });
                $scope.cnReq.cnamount = amount;

            }
        }).error(function(data) {
        });
        $http.get('app/dnRequest/getInvoiceDetails?invoiceno=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                var invList = datas;
                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                $scope.cnReq.currencyCode = invList[0].currencyCode;
                $scope.cnReq.exchangeRate = invList[0].exgRate;
                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);
                $scope.cnReq.caCount = invList[0].caCount;
                $scope.cnReq.newBl = invList[0].newBl;
                $scope.cnReq.newPol = invList[0].newPol;
                $scope.cnReq.newPod = invList[0].newPod;

            }
        }).error(function(data) {
        });
        $scope.cnflag=false;
        if($stateParams.cnType!="null"){
            debugger
            $scope.cnflag=true;
            $scope.cnReq.cnType = $stateParams.cnType;         
            
            }
        $scope.changeFirst(invoiceNo, $scope.cnReq.revQuo);
      

    }

    
    
    
    
    
    
    
    
    
    $scope.change = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

            $http.post('app/dnRequest/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

            }).error(function(data) {
            });

        }

        else {
           

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

            $http.post('app/dnRequest/getActualInvDtl', $scope.cnReq).success(function(datas) {
                
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;
                if (datas.validQuote == "True") {
                    if (datas.rebillInvList.length > 1) {
                        $scope.cnReq.rebillInvtables = datas.rebillInvList;
                    } else {
                        logger.logError("Revised Quotation's Pol or Pod is not Match!!");
                    }

                } else {
                    logger.logError("Not a valid Quotation!!");

                }

              
            }).error(function(data) {
            });

        }

    }

    
    $scope.changeFirst = function(invoiceNo, quotNo) {
        debugger
        if ($scope.cnReq.newBl == "" || $scope.cnReq.newBl == null || $scope.cnReq.newBl == "undefined") {

            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

            $http.post('app/dnRequest/getActualInvDtl', $scope.cnReq).success(function(datas) {

                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

            }).error(function(data) {
            });

        }

        else {
         
            if (quotNo == null || quotNo == '') {
                $scope.cnReq.revQuo = '';
            } else {

                $scope.cnReq.revQuo = quotNo;
            }

            $http.post('app/dnRequest/getActualInvDtl', $scope.cnReq).success(function(datas) {
                // if (datas.length > 0) {
                $scope.cnReq.actualInvtables = datas.actualInvList;
                $scope.cnReq.rebillInvtables = datas.rebillInvList;
                $scope.cnReq.difftables = datas.diffInvList;
                
                $scope.cnReq.invoiceAmount = datas.invoiceAmount;
                $scope.cnReq.rebillamt = datas.rebillamt;
                $scope.cnReq.credBCAmount = datas.credBCAmount;
                $scope.cnReq.creditAmount = datas.creditAmount;
                $scope.cnReq.narration = datas.narration;
                $scope.cnReq.penaltypayer = datas.mloName;

                // }
            }).error(function(data) {
            });

        }

    }

    
    
    //validation
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    
    
    
    
    
    
    
    //save functionality
    $scope.save = function() {

        $('#savebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Pending for 1st level approval";
        var isvalid = true;
        var msg = "";
       
        if ($scope.checkundefined($scope.cnReq.invoiceNo)) {
            msg = msg + "<li>INVOICE NO :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.files) || $scope.cnReq.files.length == 0) {
            msg = msg + "<li>File Upload :File is required.</li>";
            isvalid = false;
        }

        if ($scope.checkundefined($scope.cnReq.catCN)) {
            msg = msg + "<li>Category Of CN :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.expCN)) {
            msg = msg + "<li>Detailed Explanation For The CN Request :Field is required.</li>";
            isvalid = false;
        }
       
        if ($scope.checkundefined($scope.cnReq.department)) {
            msg = msg + "<li>Department :Field is required.</li>";
            isvalid = false;
        }
        if ($scope.checkundefined($scope.cnReq.person)) {
            msg = msg + "<li>Person :Field is required.</li>";
            isvalid = false;
        }
      
        var amount = 0.0;

        angular.forEach($scope.cnReq.debittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });
     
      
        if (!isvalid) {
            logger.logError(msg);
            $('#savebutton').attr('disabled', false);
        } else {

            $http.post('app/dnRequest/save', $scope.cnReq).success(function(data) {
                if (data.success == true) {
                    logger.logSuccess("Saved Successfully");
                    $scope.cnReq.code = data.code;
                    $http.post('app/dnRequest/sendReqMail', $scope.cnReq).success(function(data) {

                        if (data.success == true) {
                            logger.logSuccess("Mail Sent successfully!");
                          
                        } else {
                            logger.logError("Mail Sent unSuccesfull");

                        }
                    })
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.code);
                            $.ajax({
                                type : "POST",
                                url : "app/Quotation/saveuploadfile",
                                data : frmData,
                                contentType : false,
                                processData : false,
                                success : function(result) {
                                }
                            });
                        });

                    }
                    $('#savebutton').attr('disabled', false);

                    $state.go('app.finance.transaction.dnrequest.list');
                } else {
                    $('#savebutton').attr('disabled', false);

                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                $('#savebutton').attr('disabled', false);

                logger.logError("Error Please Try Again");
            });

        }
    }
    //save functionality
    
    
   
    
    
    
    
    
    
    //cancel
    $scope.cancel = function() {
        $state.go('app.finance.transaction.dnrequest.list');
    }
    
    
    
    //excel File Uploaded
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    $scope.files = [];
    $scope.cnReq.files = [];
    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.cnReq.files, {
                filename : $scope.excelfile.name
            }, true);
        }

        if (obj != undefined && obj.length > 0) {
            logger.logError($scope.excelfile.name + " same file already added");
        } else {
            $scope.files.push($scope.excelfile);
            if ($scope.checkundefined($scope.cnReq.files)) {
                $scope.cnReq.files = [];
            }
            $scope.cnReq.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                cnno : ''
            });

        }

    }
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    
    
    $scope.deleteuploadfiles = function(filename) {
        $scope.tempfiles = [];
        $scope.tempfilename = [];
        angular.forEach($scope.files, function(row, index) {
            if (filename != row.name) {
                $scope.tempfiles.push(row);
            }

        });

        angular.forEach($scope.cnReq.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.cnReq.files = $scope.tempfilename;

    }
    
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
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
    
    //excel File Uploaded Ends
    

});

app.controller('cnRequesttablectrl', function($scope, $http, $filter, logger) {

    $scope.$watch('creditnoteAcctData.debittables[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

    $scope.$watch('creditnoteAcctData.getActualInvDtl[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

    $scope.$watch('creditnoteAcctData.getRebillInvDtl[trIndex].crdtlAccountHead', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

        }
    });

 

    
});
