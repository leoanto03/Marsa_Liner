app.controller('CNRequestApproveCtrl', function($filter, $scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {

    $scope.cnReq = {
        dateRaised : ''
    };
    $scope.disputesr = false;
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

    $scope.userId = '';
    $http.post('app/dashboard/getUserObj').success(function(datas) {
        $scope.userId = datas.userId;
    }).error(function(datas) {
    });
    $scope.invoicedtlamount = 0.0;
    $scope.dtldisabled = true;

    
    $scope.creditNoteDtlList = function(invoiceNo) {
        $http.get('app/creditNote/getCreditDtlFromInv?invoiceNo=' + invoiceNo).success(function(datas) {
            if (datas.length > 0) {
                $scope.cnReq.debittables = datas;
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

            }
        }).error(function(data) {
        });

        $scope.changeFirst( invoiceNo , $scope.cnReq.revQuo);

        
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

    }
    

    $scope.$watch('cnReq.cnType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'F') {
                $scope.creditNoteDtlList($scope.cnReq.invoiceNo);

            } else if (newValue == 'P') {
                $scope.dtldisabled = false;
            }
        }

    });
    
    
    $scope.bcamountCalculation = function(tcamount, index, row) {

       
        if ($scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "" && $scope.cnReq.exchangeRate != undefined) {
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
        } else {
            $scope.cnReq.exchangeRate = 1.0;
            var bcAmt = (parseFloat(tcamount) / $scope.cnReq.exchangeRate).toFixed(2);
            row.bcamount = bcAmt;
        }

    }
    
    
    $scope.checkIsNaN = function(value) {
        if (isNaN(value))
            value = 0

        return value;
    }
    
    
    $scope.tcamountCalculation = function(bcamount, index, row) {
       if ($scope.cnReq.exchangeRate != undefined && $scope.cnReq.exchangeRate != 0 && $scope.cnReq.exchangeRate != "") {
            var tcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.tcamount = parseFloat($scope.checkIsNaN(tcamount)).toFixed(3);

        } else {
            $scope.cnReq.exchangeRate = 1;
            var bcamount = Number((parseFloat(bcamount) * $scope.cnReq.exchangeRate));
            row.bcamount = parseFloat($scope.checkIsNaN(bcamount)).toFixed(3);

        }

    }

    $scope.catCNList = [];
    $scope.catCNList = [ {
        id : 'C',
        text : 'COD'
    }/*
         * , { id : 'M', text : 'INCORRECT MLO' }
         */, {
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

    
    
    
    
    
    //edit functionality
    $scope.invoiceNoList = [];
    var cnReq = $stateParams.cnReq;
    if (cnReq != undefined && cnReq != null && cnReq != "") {
        $scope.edit = true;

        $scope.departmentList = [];
        $http.get('app/dispute/departmentListforCNReq').success(function(data) {
            if (data != null) {
                debugger;
                $scope.departmentList = data;
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

        $http.get('app/Quotation/getPayer').success(function(datas) {
            $scope.payerList = datas;

            $http.get('app/commonUtility/getCrDtlAccountHeadData').success(function(datas) {
                $scope.crdtlAcctHeadList = datas.commonUtilityBean;

                var url = 'app/dnRequest/editCNInvoice?cnReq=' + cnReq;
                $http.post(url).success(function(data) {
                    if (data.success == true) {
                        $scope.cnReq = data.lCorgList[0];
                        console.log("*************")
                        console.log($scope.cnReq)
                        $scope.invoicedtlamount = angular.copy($scope.cnReq.debittables);
                        $http.get('app/dnRequest/getInvoiceDetails?invoiceno=' + $scope.cnReq.invoiceNo).success(function(datas) {
                            if (datas.length > 0) {
                                var invList = datas;
                                $scope.cnReq.invoiceDate = invList[0].invoiceDate;
                                $scope.cnReq.currencyCode = invList[0].currencyCode;
                                $scope.cnReq.exchangeRate = invList[0].exgRate;
                                $scope.cnReq.invoiceAmount = (invList[0].invoiceAmount).toFixed(2);

                            }
                        }).error(function(data) {
                        });
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }).error(function(data) {
            });
        }).error(function(datas) {
        });
    }
    
    
   
    
    
    //approve functionality
    $scope.approve = function() {
        $('#approvebutton').attr('disabled', true);
        $scope.cnReq.dateRaised = $('#dateRaised').val();
        $scope.cnReq.approval = "Approved";
        var isvalid = true;
        var msg = "";
        if ($scope.checkundefined($scope.cnReq.cnType)) {
            msg = msg + "<li>CN TYPE :Field is required.</li>";
            isvalid = false;
        }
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
        if ($scope.checkundefined($scope.cnReq.reqFee)) {
            msg = msg + "<li>Requesting Office :Field is required.</li>";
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
        if ($scope.checkundefined($scope.cnReq.rebill) && $scope.cnReq.cnType == 'F' && ($scope.userId == 'M001' || $scope.userId == 'E151' || $scope.userId == 'E458' || $scope.userId == 'E527')) {
            msg = msg + "<li>Rebill Invoice :Field is required.</li>";
            isvalid = false;
        }

        var amount = 0.0;

        angular.forEach($scope.cnReq.debittables, function(bean, idx) {
            amount = amount + parseFloat(bean.bcamount);
        });

       

        if (!isvalid) {
            $('#approvebutton').attr('disabled', false);
            logger.logError(msg);
        } else {
            $http.post('app/dnRequest/approve', $scope.cnReq).success(function(data) {
                if (data) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", cnReq);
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
                    $('#approvebutton').attr('disabled', false);
                    logger.logSuccess("Approved Successfully");
                    $state.go('app.finance.transaction.dnrequest.list');
                } else {
                    $('#approvebutton').attr('disabled', false);
                    logger.logError("Error Please Try Again");
                }
            }).error(function(data) {
                $('#approvebutton').attr('disabled', false);
                logger.logError("Error Please Try Again");
            });
        }
    }

    //cancel
    $scope.cancel = function() {
        $state.go('app.finance.transaction.dnrequest.list');
    }
    
  //excel file Upload functionalityssss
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

    
    
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    
    
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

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

});