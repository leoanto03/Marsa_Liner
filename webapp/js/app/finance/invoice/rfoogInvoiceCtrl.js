app.controller('rfoogInvoiceCtrl', function($scope, $rootScope, $http, $filter, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties, $state, $timeout, $window) {


    $scope.rfoog = {
        customer : '',
        rotationo:'',
        chargetype:''
    }

  $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mlomaster = datas.lQuotationBean;
    }).error(function(data) {

    });
    $scope.closeDialog = function() {

        ngDialog.close();

    };
    $scope.chargeList=[{
        id:'EGB CHARGES',
        text:'EGB CHARGES'
    },
    {
        id:'REEFER MONITORING CHARGES',
        text:'REFER MONITORING CHARGES'
    }]
       

    
    $scope.getTranslationList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.listCollection = [];
        $scope.GeneralInvoiceList = [];
        $scope.type = 'search'

        if ($('#form_code_id').val() == undefined || $('#form_code_id').val() == '' || $('#form_code_id').val() == null) {
            $('#form_code_id').val("F3607");
        }
        var url = 'app/rfooginvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode=' + $('#form_code_id').val();
        $http.get(url).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.listCollection = $scope.listCollection.concat(data.lrfoogInvoiceBean);
            }
        });
    };
    $scope.getTranslationList();
    $scope.submit = function() {
        $scope.displayedCollection1 = [];
        $scope.rowCollection = [];
        
        if($scope.rfoog.rotationno != undefined && $scope.rfoog.rotationno != ''){
        
        $http.post('app/rfooginvoice/search', $scope.rfoog).success(function(datas) {
            $scope.type = 'notsearch'
            $scope.rowCollection = $scope.rowCollection.concat(datas.lrfoogInvoiceBean);
            
            console.log($scope.rowCollection);
            if ($scope.rowCollection == undefined || $scope.rowCollection.length == 0) {
                logger.logError("No Records found");
            }
        }).error(function(data) {

        });
        } else {
	logger.logError("Please Select Rotation No!..")
}

    }
    
    $scope.findContainer = function(rfoog) {

        $http.post('app/rfooginvoice/getContainerDetails', rfoog).success(function(data) {

            $scope.lcontainerDetail = data.list;
            for(var i = 0;i<  data.list.length;i++){
                data.list[i].slno =i+1; 
            }
            $scope.rotation= data.rotationno;
            ngDialog.open({
                template : 'findcontainerstackusage',
                scope : $scope
            });

        });
    }
    $scope.printGeneralInvoiceDiv = function(invoiceNo){       
        var url = 'app/rfooginvoice/print?invoiceNo=' + invoiceNo;
        var wnd = $window.open(url, 'Shipping', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();   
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
                
            
            if(row.rotationno == '' || row.rotationno == undefined || row.rotationno == null || row.rotationno == 'null' ) {
                warningMsg += "<li>No Stack Cost for stack usage " + row.rotationno + "</li>";
                isValid = false;
            } else if( row.stackCount!=row.tdlCount){
                warningMsg += "<li>Container Count mismatches! " + row.rotationno + "</li>";
                isValid = false;
            } else{
                if(row.d20!=0 && row.d20RATE==0){
                    warningMsg = "<li>Please add D20 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.d40!=0 && row.d40RATE==0){
                    warningMsg = "<li>Please add D40 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.d45!=0 && row.d45RATE==0){
                    warningMsg = "<li>Please add D45 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.m20!=0 && row.m20RATE==0){
                    warningMsg = "<li>Please add  M20 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.m40!=0 && row.m40RATE ==0){
                    warningMsg = "<li>Please add M40 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.m45!=0 && row.m45RATE ==0){
                    warningMsg = "<li>Please add M45 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.r20!=0 && row.r20RATE==0){
                    warningMsg = "<li>Please add  R20 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.r40!=0 && row.r40RATE ==0){
                    warningMsg = "<li>Please add R40 rate in stack cost " + row.rotationno + "</li>";
                    isValid = false;
                }else if(row.ri20!=0 && row.ri20RATE==0){
                    warningMsg = "<li>Please add  RI20 rate in stack cost " + row.rotationno + "</li>";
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
                    lrfoogInvoiceBean : selectedList
            }
            $http.post('app/rfooginvoice/generateInvoice', $scope.obj).success(function(datas) {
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

        $http.post('app/stackUsage/excelexport', $scope.report).success(function(datas) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
        }).error(function(data) {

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

        $http.post('app/stackUsage/stackvsinvoiceexcel', $scope.report).success(function(datas) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');
        }).error(function(data) {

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
