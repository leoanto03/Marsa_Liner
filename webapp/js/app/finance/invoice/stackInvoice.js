app.controller('stackInvoiceCtrl', function($scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $timeout, $window) {
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloList = datas.lQuotationBean;

        
    }).error(function(data) {

    });

    $scope.displayedCollection = [];
    $scope.displayedCollection1 = [];

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.showEmptyLabel = false;
    $scope.chkvoyage = true;
    $scope.invoiceNo='';
    
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })

    $scope.stackinvoice = {
        validto : '',
        validfrom : '',
        mlo : '',
        chkvoyage:'',
            invoiceNo:''
    }


$scope.stackinvoice.chkvoyage=true;
    
    
    
    $rootScope.name=true;
    $scope.Checkvoyage = function (chkvoyage) {
        $scope.chkvoyage = chkvoyage;
        $rootScope.name=chkvoyage;
      
   };
    
    
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.listCollection = [];
        $scope.GeneralInvoiceList = [];
        $scope.type = 'search'

        if ($('#form_code_id').val() == undefined || $('#form_code_id').val() == '' || $('#form_code_id').val() == null) {
            $('#form_code_id').val("F3469");
        }
        var url = 'app/stackinvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.listCollection = $scope.listCollection.concat(data.lStackInvoiceBean);
            }
        });
    };
    $scope.getTranslationList();
    
    
    
    $scope.getTranslationviewallList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.listCollection = [];
        $scope.GeneralInvoiceList = [];
        $scope.type = 'search'

        if ($('#form_code_id').val() == undefined || $('#form_code_id').val() == '' || $('#form_code_id').val() == null) {
            $('#form_code_id').val("F3469");
        }
        var url = 'app/stackinvoice/viewall?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.listCollection = $scope.listCollection.concat(data.lStackInvoiceBean);
            }
        });
    };
    
    $('#invoiceNo').selectivity({
        ajax : {
            url : 'app/stackinvoice/getinvoiceNo',
            dataType : 'json',
            minimumInputLength : 3,
            maximumInputLength : 10,
            quietMillis : 250,

            params : function(term, offset) {
                if (!isNaN(Number(term)) || term.length <= 20) {
                    return {
                        invoiceNo : term,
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
                    results : data.lBean,
                    more :  (offset + data.lBean.length > data.total_count)
                   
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
    $('#invoiceNo').on('selectivity-selected', function(obj) {
        $scope.invoiceNo = obj.id;
    });
    $('#invoiceNo').find(':text').blur(function() {
        var value = $(this).val();
        if (!angular.isDefined(value)) {
            $scope.invoiceNo = '';
        }
    });
    
    $scope.search = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.listCollection = [];
        $scope.GeneralInvoiceList = [];
        $scope.type = 'search'
var code=$scope.invoiceNo;
        if ($('#form_code_id').val() == undefined || $('#form_code_id').val() == '' || $('#form_code_id').val() == null) {
            $('#form_code_id').val("F3469");
        }
        
         if($scope.stackinvoice.mlo != undefined && $scope.stackinvoice.mlo != ''){
	
        var url = 'app/stackinvoice/searchlist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val()+'&invoiceNo='+ code;
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.listCollection = data.lStackInvoiceBean;
            }
        });
        }else{
	logger.logError("Please Select Customer!..")
}
    };
    $scope.type = 'search'

    $scope.findContainer = function(stackUsageId) {

        $http.post('app/stackUsage/getContainerDetails', stackUsageId).success(function(data) {

            $scope.lcontainerDetail = data.lStackUsageBean;

            ngDialog.open({
                template : 'findcontainerstackusage',
                scope : $scope
            });

        });
    }
    
    $scope.checkAlert = function(list,index) {

        /*if (list[index].customer == 'LUBECK' && list[index].flag == 'N') {
            list[index].select = false;
            logger.logError("For Customer LUBECK Stack invoicing is not allowed. Invoicing can be done only for 2018 dicharge");
        } */
        
    }
    
    
    $scope.formreset = function() {
        $scope.invoiceNo='';
      
    }
    
    
    $scope.reverseGeneralInvoiceDiv=function(invoiceno){
        
        ngDialog.openConfirm({            
            template:
                
   ' <div class="modal-header">CONFIRMATION</div> '+
                '  <div class="row"> '+
                '  <div class="col-lg-12"> '+
                '   <div class="col-lg-12"> '+
                '  Do you want to create Credit Note for invoice '+invoiceno+'? '+
                '    </div> '+
                '   </div>  '+
                '  </div> '+
                '  <div class="modal-footer">'+

                '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>'+
                '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>'+
                '  </div>'
                 ,
            plain: true,
            scope:$scope           
        }).then(function(value){
            $http.post('app/stackinvoice/reverseInvoice?invoiceNo='+invoiceno).success(function(datas) {
                
                if (datas.success==true) {
                    logger.logSuccess("Invoice reversed successfully");
                    $scope.getTranslationList();
                }
            }).error(function(data) {

            });
            
        },function(reject){
            console.log(reject);
            
            
        });
        
        
    
    }

    $scope.closeDialog = function() {

        ngDialog.close();

    };
    $scope.clearData = function(obj) {
        if (obj == 'MLO') {
            $scope.stackinvoice.mlo = '';
            $('#mlo_id .selectivityId').click();
        }
    }
    $scope.view = function(invoiceNo) {
        $location.path('/invoice/stackinvoice/view/' + invoiceNo);
    }

    $scope.printGeneralInvoiceDiv = function(invoiceNo) {

        console.log("print invoice")
       //var url = 'app/generalinvoice/print?invoiceNo=' + invoiceNo;
         var url = 'app/generalinvoice/print?invoiceNo=' +invoiceNo+'&chkvoyage='+$scope.chkvoyage;
        //var url = 'app/generalinvoice/print?invoiceNo=' +invoiceNo+'&chkvoyage='+$scope.voyage;

        var wnd = $window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.submit = function() {
        $scope.displayedCollection1 = [];
        $scope.rowCollection = [];
        
        if($scope.stackinvoice.mlo != undefined && $scope.stackinvoice.mlo != ''){
        
        $http.post('app/stackinvoice/search', $scope.stackinvoice).success(function(datas) {
            $scope.type = 'notsearch'
            $scope.rowCollection = $scope.rowCollection.concat(datas.lStackInvoiceBean);
            // datas.lStackInvoiceBean;
            console.log($scope.rowCollection);
            if ($scope.rowCollection == undefined || $scope.rowCollection.length == 0) {
                logger.logError("No Records found");
            }
        }).error(function(data) {

        });
        }else{
	logger.logError("Please Select Customer!..")
}

    }
    $scope.sendMail = function(invoiceNo) {
       // $http.get('app/generalinvoice/sendMail?invoiceNo=' + invoiceNo).success(function(data) {
        $http.get('app/generalinvoice/sendMail?invoiceNo='+invoiceNo+'&chkvoyage='+$scope.chkvoyage).success(function(data) {
            if (data == true) {
                logger.logSuccess("Mail sent successfully!");
            } else {
                logger.logError("Unable to send Email");
            }
        }).error(function(data) {
            console.log("data" + data);
        });

    }
    $scope.generateinvoice = function() {
        $('#generateinvoice').attr('disabled', true);
        var warningMsg = "";
        var isValid = true;
        var selectedList = $filter('filter')($scope.rowCollection, {
            select : true
        });
        if (selectedList == '' || selectedList == undefined || selectedList.length == 0) {
            warningMsg += "<li>Please Select atleast one entry</li>";
            isValid = false;

        }
        angular.forEach($scope.rowCollection, function(row, index) {
            if (row.select == true){
                
            
            if(row.stack_cost_id == '' || row.stack_cost_id == undefined || row.stack_cost_id == null || row.stack_cost_id == 'null' ) {
                warningMsg += "<li>No Stack Cost for stack usage " + row.stackusageId + "</li>";
                isValid = false;
            } else if( row.stackCount!=row.tdlCount){
                warningMsg += "<li>Container Count mismatches! " + row.stackusageId + "</li>";
                isValid = false;
            } else{
                if(row.d20!=0 && row.d20RATE==0){
                    warningMsg = "<li>Please add D20 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.d40!=0 && row.d40RATE==0){
                    warningMsg = "<li>Please add D40 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.d45!=0 && row.d45RATE==0){
                    warningMsg = "<li>Please add D45 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.m20!=0 && row.m20RATE==0){
                    warningMsg = "<li>Please add  M20 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.m40!=0 && row.m40RATE ==0){
                    warningMsg = "<li>Please add M40 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.m45!=0 && row.m45RATE ==0){
                    warningMsg = "<li>Please add M45 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.r20!=0 && row.r20RATE==0){
                    warningMsg = "<li>Please add  R20 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.r40!=0 && row.r40RATE ==0){
                    warningMsg = "<li>Please add R40 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.ri20!=0 && row.ri20RATE==0){
                    warningMsg = "<li>Please add  RI20 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.ri40!=0 && row.ri40RATE ==0){
                    warningMsg = "<li>Please add RI40 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.imco_20!=0 && row.imco_20RATE ==0){
                    warningMsg = "<li>Please add IMCO20 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }else if(row.imco_40!=0 && row.imco_40RATE ==0){
                    warningMsg = "<li>Please add IMCO40 rate in stack cost " + row.stack_cost_id + "</li>";
                    isValid = false;
                }
                
            }
            }
        });

        if (!isValid) {
            $('#generateinvoice').attr('disabled', false);
            logger.logError(warningMsg);
        } else {

            $scope.obj = {
                lStackInvoiceBean : selectedList
            }
            $http.post('app/stackinvoice/generateInvoice', $scope.obj).success(function(datas) {
                $('#generateinvoice').attr('disabled', false);
                if (datas.success == true) {

                    $scope.type = 'search';
                    $scope.getTranslationList();
                    logger.logSuccess("Invoice generated  successfully");
                    $scope.rowCollection = [];
                } else {
                    if(datas.message!=undefined && datas.message!='' && datas.message!=null){
                        logger.logError(datas.message);
                    }else{
                        logger.logError("Unable to generate Invoice");
                    }
                  
                }
            }).error(function(data) {
                $('#generateinvoice').attr('disabled', false);
                logger.logError("Unable to generate Invoice");
            });
        }

    }

});

app.controller('stackutilizationCtrl', function($scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $timeout, $window) {

    $scope.report = {
        voyage : '',
        customer : '',
        fromDate : '',
        toDate : ''
    }
    $scope.formreset = function() {
        $scope.report = {
            voyage : '',
            customer : '',
            fromDate : '',
            toDate : ''
        }
    }
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.customerList = datas.lQuotationBean;
    }).error(function(data) {

    });
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $scope.exportExcel = function() {

        $scope.report.fromDate = $('#fromDate').val();
        $scope.report.toDate = $('#toDate').val();
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();

        $scope.filename = "stackutilization" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

        $scope.report.filename = "stackutilization" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;
        
         if($scope.report.customer != undefined && $scope.report.customer != ''){

        $http.post('app/stackutilization/excelexport', $scope.report).success(function(datas) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
        }).error(function(data) {

        });
        }else{
	logger.logError("Please Select Customer!..")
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

app.controller('stackvsinvoiceCtrl', function($scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $timeout, $window) {

    $scope.report = {
        voyage : '',
        customer : '',
        fromDate : '',
        toDate : ''
    }
    $scope.formreset = function() {
        $scope.report = {
            voyage : '',
            customer : '',
            fromDate : '',
            toDate : ''
        }
    }
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.customerList = datas.lQuotationBean;
    }).error(function(data) {

    });
    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $scope.exportExcel = function() {

        $scope.report.fromDate = $('#fromDate').val();
        $scope.report.toDate = $('#toDate').val();
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();

        $scope.filename = "StackvsinvoiceCtrl" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

        $scope.report.filename = "StackvsinvoiceCtrl" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;
        
          if($scope.report.customer != undefined && $scope.report.customer != ''){

        $http.post('app/stackvsinvoice/stackvsinvoiceexcel', $scope.report).success(function(datas) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
        }).error(function(data) {

        });
         }else{
	logger.logError("Please Select Customer!..")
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
