app.controller('tsjvtariffBulkModificationList', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {

    $scope.port = [];
    $scope.mloList = [];

    $scope.jvtariff = {
        customer : '',
        category : '',
        pol : '',
        pod : '',
        validFrom : '',
        validTo : ''
    }
    $("#pol").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
    $scope.portList = [];
    $scope.dropdown = function() {
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            angular.forEach(datas.lQuotationBean, function(value, key) {
                $scope.portList.push(value.id);
            });

            $timeout(function() {
                $('#pol').multiselect('deselectAll', false);
                $('#pol').multiselect('updateButtonText');
                $("#pol").multiselect('rebuild');

            }, 2, false);

            $timeout(function() {
                $('#pod').multiselect('deselectAll', false);
                $('#pod').multiselect('updateButtonText');
                $("#pod").multiselect('rebuild');

            }, 2, false);

        }).error(function(data) {

        });
        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.mloList = datas.lQuotationBean;

        }).error(function(data) {

        });
        $scope.custCategoryList = [];
        $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
            $scope.custCategoryList = datascat.lJvTariffBean;
        }).error(function(data) {

        });

    }

    $scope.dropdown();
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#validtilldate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });
    $("#validtilldate").on("dp.change", function(e) {

        var to = e.date._i.d + "/" + (e.date._i.M + 1) + "/" + e.date._i.y;
        if (e.date._i.d + 1 < 10 && e.date._i.M + 1 < 10) {
            to = "0" + e.date._i.d + "/0" + (e.date._i.M + 1) + "/" + e.date._i.y;
        } else if (e.date._i.M + 1 < 10) {
            to = e.date._i.d + "/0" + (e.date._i.M + 1) + "/" + e.date._i.y;
        } else if (e.date._i.d + 1 < 10) {
            to = "0" + e.date._i.d + "/" + (e.date._i.M + 1) + "/" + e.date._i.y;
        }
        $scope.validtill = to;
        angular.forEach($scope.rowCollection, function(bean, idx) {
            $('#subValidTo' + idx).val(to)
            bean.endDate = $scope.validtill;

        });

    });

    $('#jvTariffNo').selectivity({
        ajax : {
            url : 'app/tsjvTariff/jvtariffno',
            dataType : 'json',
            minimumInputLength : 3,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvno : term,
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
                return {
                    results : data.lJvTariffBean,
                    more : (offset + data.lJvTariffBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                );
            }
        }
    });

    $('#jvTariffNo').on('selectivity-selected', function(obj) {
        $scope.jvtariff.id = obj.id;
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
    $scope.validtill = today;

    $scope.$watch('validtill', function(newValue, oldValue) {
        if (newValue != undefined && newValue != '' && newValue != null) {
            angular.forEach($scope.rowCollection, function(bean, idx) {
                $('#subValidTo' + idx).val(newValue)
                bean.endDate = newValue;

            });
        }
    });
    $scope.type = '';
    $scope.pol = [];
    $scope.pod = [];
    $scope.rowCollection = [];
    $scope.createnewQuote = function(value) {

        $scope.jvtariff.validTo = $('#validTo').val();

        $scope.jvtariff.pol = '';
        $scope.jvtariff.pod = '';
        if ($scope.pol.length > 0) {
            $scope.jvtariff.pol = $scope.pol.join("','");
        }

        if ($scope.pod.length > 0) {
            $scope.jvtariff.pod = $scope.pod.join("','");
        }

        $http.post('app/tsjvTariff/select', $scope.jvtariff).success(function(datas) {
            $scope.rowCollection = datas.lJvTariffBean;
            $timeout(function() {
                angular.forEach($scope.rowCollection, function(bean, idx) {
                    $('#subValidToDate' + idx).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime : false
                    });
                    $('#subValidfromDate' + idx).datetimepicker({
                        format : 'DD/MM/YYYY',
                        pickTime : false
                    });
                });

            }, 1000);

        }).error(function(data) {

        });
    }
    $scope.saveNewQuot = function() {

        angular.forEach($scope.rowCollection, function(bean, idx) {

            bean.startDate = $('#subValidfrom' + idx).val();
            bean.endDate = $('#subValidTo' + idx).val();

        });
        var obj = $filter('filter')($scope.rowCollection, {
            select : true
        });

        var validtildate=false;
        var quotation="";
        if (obj.length > 0){
        angular.forEach(obj, function(row, idx) {
        var fromDate = row.validFrom;
        var toDate = row.endDate;
        var from = fromDate.split("/");
        var to = toDate.split("/");
        toDate = new Date(to[2], to[1] - 1, to[0]);
        fromDate = new Date(from[2], from[1] - 1, from[0]);
        if (toDate < fromDate) {
            validtildate = true; 
            quotation=row.jvTariffNo;
        }
        
        });
        if (validtildate) {
            logger.logError(" Valid Till Date is less than the Valid From date");
        } else{

            $scope.obj = {
                "lJvTariffBean" : obj
            };
            $http.post('app/jvTariff/extendQuote', $scope.obj).success(function(datas) {
                if (datas.success == true) {
                    logger.logSuccess(datas.message);
                    $scope.rowCollection = [];
                } else {
                    logger.logError(datas.message);
                }
            }).error(function(data) {

            });

        }} else {
            logger.logError("Please select atleast one JV Tariff");
        }

    }

});

app.controller('tsjvtariffList', function($scope, $localStorage, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
    $scope.rowCollection = [];
    $scope.jvtariff = {
        customer : '',
        category : '',
        pol : '',
        pod : '',
        validFrom : '',
        validTo : '',
        poliso : '',
        podiso : '',
        sector : '',
        jvType : ''
    }
    $scope.mloList = [];
    $scope.custCategoryList = [];
    $scope.portList = [];
    $scope.verifiedRow =function(){
        logger.logError('T/S JV Tariff already verified');
    }
    
    $scope.verifyRow = function(flag,quotationNo,objTranslationItem) {
        $scope.quotationNo = quotationNo;
        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the T/S JV Tariff?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

            '    <button class="btn btn-info" type="button" ng-click="confirm()">YES</button>' + '   <button class="btn btn-danger" ng-click="closeThisDialog()">NO</button>' + '  </div>',
            plain : true,
            scope : $scope
        }).then(function(value) { 
            $http.post('app/jvTariff/verifyflag?jvtariffNo='+quotationNo+'&flag='+flag).success(function(data) {
                objTranslationItem.verifyflag=flag
          logger.logSuccess("flag Updated Successfully");

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        });
 
    }
       
    $('#jvTariffNo').selectivity({
        ajax : {
            url : 'app/tsjvTariff/jvtariffno',
            dataType : 'json',
            minimumInputLength : 3,
            quietMillis : 250,
            params : function(term, offset) {
                return {
                    jvno : term,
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
                return {
                    results : data.lJvTariffBean,
                    more : (offset + data.lJvTariffBean.length > data.total_count)
                };
            }
        },
        allowClear : true,
        placeholder : ' ',
        showSearchInputInDropdown : false,
        templates : {
            resultItem : function(item) {
                return (

                '<div class="selectivity-result-item"  data-item-id="' + item.id + '">' + '<l>' + escape(item.text) + '</l>' + '</div>'

                );
            }
        }
    });

    $('#jvTariffNo').on('selectivity-selected', function(obj) {
        $scope.jvtariff.id = obj.id;
    });

    $scope.submit = function() {

        $scope.jvtariff.validFrom = $('#validFrom').val();
        $scope.jvtariff.validTo = $('#validTo').val();
        $scope.jvtariff.type = 'T'
        $scope.rowCollection = [];
        if($scope.jvtariff.validFrom == undefined || $scope.jvtariff.validFrom == ''){
	logger.logError("Please Select From Date");
} else if($scope.jvtariff.validTo == undefined || $scope.jvtariff.validTo == ''){
	logger.logError("Please Select To Date");
}else{ 
        $http.post('app/tsjvTariff/search', $scope.jvtariff).success(function(datas) {
            $scope.rowCollection = datas.lJvTariffBean;
        }).error(function(data) {

        });
        }

    }

    $scope.bulkModification = function() {
        $location.path("/tsjvtariff/bulkmodify");
    }

    $scope.excelexport = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();
        $scope.jvtariff.validFrom = $('#validFrom').val();
        $scope.jvtariff.validTo = $('#validTo').val();
        $scope.filename = "TSJvTariffRates" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

        $scope.jvtariff.filename = "TSJvTariffRates" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;


if($scope.jvtariff.validFrom == undefined || $scope.jvtariff.validFrom == ''){
	logger.logError("Please Select From Date");
} else if($scope.jvtariff.validTo == undefined || $scope.jvtariff.validTo == ''){
	logger.logError("Please Select To Date");
}else{ 
        $http.post('app/tsjvTariff/excelexport', $scope.jvtariff).success(function(data) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
}
    }
    $scope.onValidTodayRates = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();
        $scope.jvtariff.validFrom = $('#validFrom').val();
        $scope.jvtariff.validTo = $('#validTo').val();
        $scope.jvtariff.downloadOption="ValidToday";
        $scope.filename = "TSJvTariffRatesValidToday" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

        $scope.jvtariff.filename = "TSJvTariffRatesValidToday" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

        $http.post('app/tsjvTariff/excelexport', $scope.jvtariff).success(function(data) {

            $('#exportXl').remove();
            $('.excel').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    }
    
    $scope.dropdown = function() {
        $scope.sectorList = [];
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvtypeList = datas.lJvTariffBean;
        }).error(function(data) {

        });
        $scope.portIsoList = [];
        $http.get('app/TransQuotSel/getPortIsoCode').success(function(datas) {
            $scope.portIsoList = datas;
        }).error(function(data) {

        });
        $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
            $scope.custCategoryList = datascat.lJvTariffBean;
            $http.get('app/commonUtility/getPortList').success(function(port) {
                $scope.portList = port;

                $http.get('app/Quotation/getMloMaster').success(function(datas) {
                    $scope.mloList = datas.lQuotationBean;
                }).error(function(data) {

                });

            }).error(function(datas) {
            });
        }).error(function(data) {

        });

        $('#validFromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
        $('#validToDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }

    $scope.dropdown();

    $scope.hideAddIcon = true;
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideBreadcrumb = true;
    $scope.showEmptyLabel = false;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/tsjvTariff/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                
                //forloop
                for(var i =0;i<data.lJvTariffBean.length;i++){
                    if(data.lJvTariffBean[i].validTo != null)
                        { 
                    var dateSplitted = data.lJvTariffBean[i].validTo.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lJvTariffBean[i].validTo1=ms;
                        }
                 }
              //forloop
                for(var i =0;i<data.lJvTariffBean.length;i++){
                    var dateSplitted = data.lJvTariffBean[i].validFrom.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lJvTariffBean[i].validFrom1=ms;
                 }
                
         
                
                
                
                $scope.pushTranslationListUtil(data);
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

    };

    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            //  alert('clicked');

        });
        $('#tbbulkExport').simulateClick('click');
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

    $scope.editRow = function(jvtariffNo, index) {

        $location.path("/tsjvtariff/edit/" + jvtariffNo);
    }

    $scope.view = function(jvtariffNo, index) {
        debugger;
        $location.path("/tsjvtariff/view/" + jvtariffNo);
    }
    $scope.clearData = function(obj) {

        if (obj == 'CUSTOMER') {
            $scope.jvtariff.customer = '';
            $('#customer_id .selectivityId').click();
        } else if (obj == 'CATEGORY') {
            $scope.jvtariff.category = '';
            $('#category_id .selectivityId').click();
        } else if (obj == 'POL') {
            $scope.jvtariff.pol = '';
            $('#pol_id .selectivityId').click();
        } else if (obj == 'POD') {
            $scope.jvtariff.pod = '';
            $('#pod_id .selectivityId').click();
        } else if (obj == 'POLISO') {
            $scope.jvtariff.poliso = '';
            $('#poliso_id .selectivityId').click();
        } else if (obj == 'PODISO') {
            $scope.jvtariff.podiso = '';
            $('#podiso_id .selectivityId').click();
        }

        else if (obj == 'SECTOR') {
            $scope.jvtariff.sector = '';
            $('#sector_id .selectivityId').click();
        } else if (obj == 'JVTYPE') {
            $scope.jvtariff.jvType = '';
            $('#jvtype_id .selectivityId').click();
        }

    }

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lJvTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lJvTariffBean);

        }
    };
    $scope.resetData = function() {
        $scope.jvtariff = {
                id:'',
            customer : '',
            category : '',
            pol : '',
            pod : '',
            validFrom : '',
            validTo : '',
            poliso : '',
            podiso : '',
            jvType : ''
        }
        $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
    }
    $scope.resetData();
    $scope.addData = function() {

        $location.path("/tsjvtariff/add");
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

    $scope.deleteRow = function(jvTariffNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/tsjvTariff/deleteJvTariff';
            $http({
                url : myURL,
                data : jvTariffNo,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                if (data == true) {
                    var tableData = $scope.rowCollection;
                    $scope.result = [];
                    angular.forEach($scope.rowCollection, function(row, idx) {
                        if (row.jvTariffNo != jvTariffNo) {
                            $scope.result.push(row);
                        }

                    });
                    $scope.rowCollection = $scope.result;
                    logger.logSuccess("JV Tariff Deleted Successfully");
                } else {
                    logger.logError("Error in Delete JV Tariff!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete  JV Tariff!");
            });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });

    };

});

app.controller('tsjvtariffView', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    var jvTariffNo = $stateParams.jvTariffNo;

    $scope.ljvTariffobj = [];
    $http.post('app/tsjvTariff/jvtariffDetails', jvTariffNo).success(function(data) {
        console.log(data);
        $scope.ljvTariffobj = data.lJvTariffBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            //  alert('clicked');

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
    $scope.cancel = function() {
        $location.path("/tsjvtariff/list").search({
            'jvTariff' : jvTariffNo
        });

    };
    $scope.print = function() {
        var url = 'app/tsjvTariff/print?jvTariffNo=' + jvTariffNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.saveAs = function() {
        $location.path("/tsjvtariff/copy/" + jvTariffNo);

    };

});
app.controller('tsjvtariffCopy', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);
        
        
        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);
        
    }
    $scope.getTermsOfShipment();
    $scope.addHandsonchange = function(data, port, Type) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        },true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
            "nilvalues":''

        }

        if (Type == 'Loading') {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge') {
            list.push(newdate);
        }

        return list;
    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.checkdataexist = function(port, value) {
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        },true);

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }
    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            },true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.removePort = function(portList, indx, table) {
        var lenth = $scope.jvtariff.chargesDetails[indx].potList.length - 1;
        var data = [];
        angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(obj, index) {
            if (index != lenth) {
                data.push(obj);
            }
        });
        $scope.jvtariff.chargesDetails[indx].potList = data;
        var fpod = $scope.jvtariff.chargesDetails[indx].fpod;
        var pol = $scope.jvtariff.chargesDetails[indx].pol;

        lenth = $scope.jvtariff.chargesDetails[indx].potList.length;
        if ($scope.jvtariff.chargesDetails[indx].potList.length != undefined && $scope.jvtariff.chargesDetails[indx].potList.length > 0) {

            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {
                if (potList.pot != '') {
                    var index = $scope.$parent.$parent.$index;
                    var len = $scope.jvtariff.chargesDetails[indx].potList.length;

                    var idxs = idx + 1;

                    if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                        var colHeaderList = []
                        colHeaderList = $("#handson" + len + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[indx].potList[len - 1].pot + '-' + fpod + ")";
                            $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    } else if (idx != len - 1) {
                        var idxs = idx + 1;
                        var colHeaderList = []
                        colHeaderList = $("#handson" + idxs + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[indx].potList[idx].pot + '-' + $scope.jvtariff.chargesDetails[indx].potList[idxs].pot + ")";
                            $("#handson" + idxs + indx).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    }

                }
            });

            var colHeaderList = []
            colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.jvtariff.chargesDetails[indx].potList[0].pot + ")";
                $("#handson0" + indx).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }

            var length = $scope.jvtariff.chargesDetails[indx].potList.length;

            $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));
            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {

                var idxs = idx + 1

                $("#handson" + idxs + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + indx).handsontable("getData"), potList.pot));

            });

            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {

                if (potList.pot != '') {

                    if (!$scope.portCheck($scope.jvtariff.chargesDetails[indx].potList[idx].pot, $scope.jvtariff.chargesDetails[indx].potList[idx].pot)) {
                        $scope.jvtariff.chargesDetails[indx].potList[idx].pot = '';
                        return false;
                    }
                    if (idx == 0) {
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    } else {

                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.jvtariff.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    }

                    if (idx == length - 1) {

                        var incre = idx + 1;
                        $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                    }
                }

            });

        }
        $scope.sumofhandson($scope.jvtariff.chargesDetails[indx].potList, indx);

    }
    $scope.addPort = function(portList, indx, table) {

        var lenth = $scope.jvtariff.chargesDetails[indx].potList.length;
        var pot = '';
        if (lenth > 0) {
            pot = $scope.jvtariff.chargesDetails[indx].potList[lenth - 1].pot;
        }
        if (lenth == 4) {
            logger.logError("Please not allow to add more than 4 POT");
            return false;
        }
        if (pot != null && pot != "" && pot != undefined) {
            $scope.jvtariff.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.jvtariff.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.jvtariff.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else if (lenth == 0) {
            $scope.jvtariff.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.jvtariff.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.jvtariff.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else {
            logger.logError("Please select last  POT");
        }

    }
    var jvTariffNo = $stateParams.jvTariffNo;
    $scope.id = $stateParams.jvTariffNo;
    $scope.jvPartnerList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.jvTypeList = [];
    $scope.customerList = [];
    $scope.slotList = [];
    $scope.category = false;
    $scope.getJvType = function() {
        var data = {};
        data["id"] = "Tender";
        data["text"] = "Tender";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "Special";
        data["text"] = "Special";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "oneOff";
        data["text"] = "OneOff";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "General";
        data["text"] = "General";
        $scope.jvTypeList.push(data);

    }
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            //  alert('clicked');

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
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];

    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.jvtariff.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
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
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.jvtariff.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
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

        angular.forEach($scope.jvtariff.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.jvtariff.files = $scope.tempfilename;

    }
    $scope.$watch('jvtariff.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+ newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.jvtariff.voyage = '';
        }

    });
    $scope.dropdownValue = function() {
        $scope.edit = false;
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        });

        $scope.jvtariff = {
            jvpartner : '',
            jvType : '',
            vessel : '',
            voyage : '',
            dataOfIssues : '',
            customer : '',
            selectedCustomer : [],
            selectedCustomerCategory : [],
            files : [],
            chargesDetails : [ {
                termsofshipment:'',
                sector : '',
                slot : '',
                pol : '',
                pod : '',
                jvpartner:'',
                potList : [ {
                    pot : '',
                    jvpartner:''
                } ],
                subValidFrom : '',
                subValidTo : '',
                remarks : '',
                    subslot:''
            } ]

        };

        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;

            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtCustomerCate option:selected").each(function(index, option) {
                    option.remove();
                });

                $("#txtCustomerCate").multiselect({
                    maxHeight : 400,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search'

                });

                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

            }, 2, false);
        }).error(function(data) {

        });

        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
            console.log($scope.customerList);

            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtCustomer option:selected").each(function(index, option) {
                    option.remove();
                });

                $("#txtCustomer").multiselect({
                    maxHeight : 400,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search'

                });

                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

            }, 2, false);

            //$("button#multiselect-button").attr('class','width_100');

        }).error(function(data) {

        });

        $http.get('transbooking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;

           
        }).error(function(data) {

        });

        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvPartnerList = datas.lJvTariffBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.subSlotList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

            $http.get('app/TransQuot/handsonData').success(function(datas) {
                if (datas.success == true) {
                    var data = datas.ldata;
                    $scope.surcharge = data[0].surchargeDefault;
                    $scope.surchargesData = data[0].surchargeDefault;
                    $scope.defaultdata = angular.copy($scope.surchargesData);
                    $scope.container = data[0].container;
                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                    $scope.accountheadData = data[0].accountheaddata;
                    debugger;
                    $timeout(function() {
                        hideActivePapers("00", 'handson', $scope.surchargesData, $scope.container, $scope.jvtariff.chargesDetails[0].potList, "0");
                        var total = angular.copy($scope.container);
                        total[0] = "TYPE OF CHARGES (TOTAL)";
                        hideActivePapers("0", 'handsonresult', [], total, $scope.jvtariff.chargesDetails[0].potList, "0");
                        colHeaderList = $("#handsonresult0").handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                            $("#handsonresult0").handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                        $('#handson00').css("z-index", 999999);
                        angular.forEach($scope.jvtariff.chargesDetails[0].potList, function(potList, index) {
                            var idx = index + 1;
                            $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                            $scope["surchargesData" + index] = [];
                            $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                            hideActivePapers(idx + "0", 'handson', angular.copy($scope.surchargesData), angular.copy($scope.container), $scope.jvtariff.chargesDetails[0].potList, "0");
                        });
                    }, 500, false);
                }
            }).error(function(data) {

            });
        }).error(function(data) {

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
        $scope.jvtariff.dataOfIssues = today;
        console.log($scope.jvtariff);
    }

    $scope.editData = function() {
        $scope.id = $stateParams.jvTariffNo;
        $scope.edit = true;

        $scope.jvtariff = {
            jvpartner : '',
            jvType : '',
            vessel : '',
            voyage : '',
            dataOfIssues : '',
            customer : '',
            selectedCustomer : [],
            selectedCustomerCategory : [],
            files : [],

        };
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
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
        $scope.jvtariff.dataOfIssues = today;
        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.subSlotList = datas.lQuotationBean;
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.portList = datas;
            $http.get('app/commonUtility/getCustomerList').success(function(datas) {
                $scope.customerList = datas;
                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);
                    $http.get('transbooking/request/slot').success(function(datas) {
                        $scope.slotList = datas.slotList;
                        /* angular.forEach(datas.slotList, function(value, key) {
                             $scope.slotList.push(value.text);
                         });
                         */

                        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
                            $scope.jvPartnerList = datas.lJvTariffBean;

                            $http.get('app/commonUtility/getSector').success(function(datas) {
                                $scope.sectorList = datas.commonUtilityBean;
                                $http.get('app/TransQuot/handsonData').success(function(datas) {
                                    if (datas.success == true) {
                                        var data = datas.ldata;
                                        $scope.surcharge = data[0].surchargeDefault;
                                        $scope.surchargesData = data[0].surchargeDefault;
                                        $scope.defaultdata = angular.copy($scope.surchargesData);
                                        $scope.container = data[0].container;
                                        $scope.getSurchargeNOTDefault = data[0].surcharge;
                                        $scope.accountheadData = data[0].accountheaddata;
                                $http.post('app/tsjvTariff/editJvSummary', $scope.id).success(function(datas) {
                                    $scope.jvTariffs = datas.lJvTariffBean[0];

                                    $scope.jvtariff.jvpartner = $scope.jvTariffs.jvpartner;
                                    $scope.jvtariff.jvType = $scope.jvTariffs.jvType;
                                    $scope.jvtariff.vessel = $scope.jvTariffs.vessel;
                                    $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                    $scope.jvtariff.customer = $scope.jvTariffs.customer;
                                    $scope.jvtariff.jvCategory = $scope.jvTariffs.customer;
                                    $scope.jvtariff.files = $scope.jvTariffs.files;
                                    $scope.jvtariff.chargesDetails=[];
                                    
                                    if ($scope.jvTariffs.vessel != null && $scope.jvTariffs.vessel != undefined && $scope.jvTariffs.vessel != '') {
                                        $http.get('app/commonUtility/voyageList?vesselCode=' + $scope.jvTariffs.vessel).success(function(datas) {
                                            $scope.voyageList = datas;
                                            $scope.voyage = $scope.jvTariffs.voyage;
                                            var obj = $filter('filter')($scope.voyageList, {
                                                id : $scope.jvTariffs.voyage
                                            });
                                            $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                        }).error(function(data) {

                                        });
                                    }

                                    angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {
                                        var table = {
                                            select : '',
                                            sector : chargesDetail.sector,
                                            slot : chargesDetail.slot,
                                            pol : chargesDetail.pol,
                                            fpod : chargesDetail.pod,
                                            subValidFrom : chargesDetail.subValidFrom,
                                            subValidTo : chargesDetail.subValidTo,
                                            potList : chargesDetail.potList,
                                            remarks : chargesDetail.remarks,
                                            termsofshipment:chargesDetail.termsofshipment,
                                            jvpartner:chargesDetail.jvpartner,
                                            subslot:chargesDetail.subslot
                                        }

                                        var size = [];
                                        $scope.jvtariff.chargesDetails.push(table);

                                        var obj = $filter('filter')($scope.portList, {
                                            id : chargesDetail.pol
                                        }, true);

                                        if (obj == undefined || obj == '' || obj.length == 0) {
                                            var pol = $scope.portList[$scope.portList.length - 1];
                                            pol.id = chargesDetail.pol;
                                            pol.text = chargesDetail.pol;
                                            $scope.portList.push(pol)
                                        }

                                        var obj = $filter('filter')($scope.portList, {
                                            id : chargesDetail.pod
                                        }, true);

                                        if (obj == undefined || obj == '' || obj.length == 0) {
                                            var pod = $scope.portList[$scope.portList.length - 1];
                                            pod.id = chargesDetail.pod;
                                            pod.text = chargesDetail.pod;
                                            $scope.portList.push(pod)
                                        }

                                    });

                                  
                                            angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {
                                                
                                            
                                                $timeout(function() {
                                                 /*   $("#slot_id"+index).multiselect({
                                                        maxHeight : 200,
                                                        includeSelectAllOption : true,
                                                        selectAllText : 'Select All',
                                                        enableFiltering : true,
                                                        enableCaseInsensitiveFiltering : true,
                                                        filterPlaceholder : 'Search',
                                                        onDropdownHide : function(event) {

                                                        }
                                                    });
                                                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                                                  
                                                    $scope.jvtariff.chargesDetails[index].slot=chargesDetail.slot;*/
                                                hideActivePapers('0' + index, 'handson', chargesDetail.handson[0]['handson0' + index], $scope.container, chargesDetail.potList, index);
                                                $('#handson0' + index).css("z-index", 999999);
                                                var total = angular.copy($scope.container);
                                                total[0] = "TYPE OF CHARGES (TOTAL)";
                                                hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList, index);

                                                var colHeaderList = []
                                                colHeaderList = $("#handson0" + index).handsontable("getColHeader");
                                                if (colHeaderList != undefined && colHeaderList.length > 0 && chargesDetail.potList.length > 0) {
                                                    colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                                                    $("#handson0" + index).handsontable("updateSettings", {
                                                        colHeaders : colHeaderList
                                                    });
                                                } else {
                                                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                        colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.pod + ")";
                                                        $("#handson0" + index).handsontable("updateSettings", {
                                                            colHeaders : colHeaderList
                                                        });
                                                    }

                                                    $scope.sumofhandson(chargesDetail.potList, index);
                                                }

                                                colHeaderList = $("#handsonresult" + index).handsontable("getColHeader");
                                                if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                    colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                                                    $("#handsonresult" + index).handsontable("updateSettings", {
                                                        colHeaders : colHeaderList
                                                    });
                                                }

                                             
                                                angular.forEach(chargesDetail.potList, function(potList, potindex) {

                                                    var idx = potindex + 1;
                                                    $('#handson' + idx + "" + index).css("z-index", $('#handson' + idx + "" + index).css("z-index") - 1000);
                                                    hideActivePapers(idx + "" + index, 'handson', chargesDetail.handson[0]['handson' + idx + "" + index], $scope.container, chargesDetail.potList, index);

                                                    var idxs = idx + 1;
                                                 

                                                    if (potindex == chargesDetail.potList.length - 1) {
                                                        colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.pod + ")";
                                                            $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                                colHeaders : colHeaderList
                                                            });
                                                        }

                                                    } else {
                                                        colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.potList[potindex + 1].pot + ")";
                                                            $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                                colHeaders : colHeaderList
                                                            });
                                                        }

                                                    }

                                                });
                                                }, 2, false);
                                            });
                                           
                                      

                                }).error(function(data) {

                                });
                                    }
                                }).error(function(data) {

                                });
                            }).error(function(data) {

                            });
                        }).error(function(data) {

                        });

                    }).error(function(data) {

                    });
                }).error(function(data) {

                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });
        }).error(function(data) {

        });
    }

    $scope.functiondata = function() {
        $scope.id = $stateParams.jvTariffNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editData();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdownValue();
        }
    }

    $scope.functiondata();

    $scope.copyJv = function(index, row) {
        var idx = index - 1;

        $scope.jvtariff.charges[0].chargesDetails[index].tbltariff = $scope.jvtariff.charges[0].chargesDetails[idx].tbltariff;
        $scope.jvtariff.charges[0].chargesDetails[index].tblspecial = $scope.jvtariff.charges[0].chargesDetails[idx].tblspecial;
        $scope.jvtariff.charges[0].chargesDetails[index].tbldisable = $scope.jvtariff.charges[0].chargesDetails[idx].tbldisable;

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    $scope.checktbldata = function(tbltariff, row) {
        // alert(tbltariff);
        row.tbldisable = tbltariff;
    }
    $scope.addRow = function(tables) {

        var chargedata = {
            pol : '',
            pod : '',
            subValidFrom : '',
            subValidTo : '',
            chargesDetail:'',
            jvpartner:'',
            potList : [ {
                pot : '',
                jvpartner:''
            } ],
            remarks : '',
        }
        
        $scope.jvtariff.chargesDetails.push(chargedata);
        tables= $scope.jvtariff;
        var len = tables.chargesDetails.length;
        var ln = len - 1;

        $http.get('app/TransQuot/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;
                $scope.accountheadData = data[0].accountheaddata;

                $("#slot_id" + ln).multiselect({
                    maxHeight : 200,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search',
                    onDropdownHide : function(event) {

                    }
                });
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                $timeout(function() {
                    $('#slot_id' + ln).multiselect('deselectAll', false);
                    $('#slot_id' + ln).multiselect('updateButtonText');
                    $("#slot_id" + ln).multiselect('rebuild');

                }, 2, false);

                var ln = len - 1;
                var total = angular.copy($scope.container);
                total[0] = "TYPE OF CHARGES (TOTAL)";
                hideActivePapers(0 + "" + ln, 'handson', $scope.surchargesData, $scope.container, $scope.jvtariff.chargesDetails[len - 1].potList, ln);
                hideActivePapers(ln, 'handsonresult', [], total, $scope.jvtariff.chargesDetails[len - 1].potList, ln);

                colHeaderList = $("#handsonresult" + ln).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                    $("#handsonresult" + ln).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
                $('#handson0' + ln).css("z-index", 999999);
                angular.forEach($scope.jvtariff.chargesDetails[len - 1].potList, function(potList, index) {
                    var idx = index + 1;

                    var surchargesData = 'surchargesData' + index;
                    $('#handson' + idx + "" + ln).css("z-index", $('#handson' + idx + "" + ln).css("z-index") - 1000);

                    $scope["surchargesData" + index] = [];
                    $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                    hideActivePapers(idx + "" + ln, 'handson', $scope["surchargesData" + index], $scope.container, $scope.jvtariff.chargesDetails[len - 1].potList);

                })

            }
        }).error(function(data) {

        });

    }

    $scope.submit = function(jvtariffForm) {
        debugger;
        
        
        console.log($scope.jvtariff);
        $scope.jvtariff.selectedCustomerCategory.push({"id":$scope.jvtariff.jvCategory});                    
        $scope.jvtariff.selectedCustomer.push({"id":$scope.jvtariff.customer});
        if (new validationService().checkFormValidity($scope.jvtariffForm)) {
            if($scope.category){
                if($scope.jvtariff.selectedCustomerCategory.length >0)
                    $scope.save();
                else
                    logger.logError("Please Select atleast one Customer Category!...");
            }else{
                if($scope.jvtariff.selectedCustomer.length >0)
                    $scope.save();
                else
                    logger.logError("Please Select atleast one Customer !...");
            }
               
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function() {

        var jvtariff = $scope.jvtariff;

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(jvtariff.chargesDetails, function(row, index) {

            if(row.slot==undefined || row.slot.length==0){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the slot";
            }
            
            if(row.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
            }
            angular.forEach(row.potList, function(potList, portindex) {
                if(potList.jvpartner==undefined || potList.jvpartner=='' || potList.jvpartner==null){
                    invalid=true;
                    msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
                }
            });

        }); 

        if (invalid) {
            logger.logError(msg);
        } else {
          
            angular.forEach(jvtariff.chargesDetails, function(row, index) {
                row["pot1"]="";
                row["pot2"]="";
                row["pot3"]="";
                row["pot4"]="";
                row["jvpartner1"]="";
                row["jvpartner2"]="";
                row["jvpartner3"]="";
                row["jvpartner4"]="";
                row["jvpartner5"]="";
              
                
                   
                    
                var data = $("#handson0" + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson0' + index] = gtJSON;
                row["jvpartner1"]=row.jvpartner;
                angular.forEach(row.potList, function(potList, portindex) {
                    var iportindex = portindex + 1;                
                    row["pot"+iportindex]=potList.pot;
                    var iiportindex = portindex + 2;                     
                    row["jvpartner"+iiportindex]=potList.jvpartner;
                    
                    var data = $("#handson"+iportindex + index).handsontable("getData");
                    var gtdata = JSON.stringify(data);
                    var gtJSON = JSON.parse(gtdata);
                    row['handson'+iportindex + index] = gtJSON;
                });
                
                gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
                var gtJSON = JSON.parse(gtdata);
                row['handsonresult' + index] = gtJSON;
              
            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            var url = '';
        
                url = 'app/tsjvTariff/saveJvTariff';

            $http.post(url, $scope.jvtariff).success(function(data) {
                if (data.success == true) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lJvTariffBean[0].jvTariffNo);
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
                    logger.logSuccess("Data Saved Successfully");
                     $location.path("/tsjvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

                console.log(data)

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

    $scope.submitupdate = function(jvtariffForm) {

        if (new validationService().checkFormValidity($scope.jvtariffForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.update = function() { 
        var jvtariff = $scope.jvtariff;
debugger;
        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = ""; 
        angular.forEach(jvtariff.chargesDetails, function(row, index) {

            if(row.slot==undefined || row.slot.length==0){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the slot";
            }
            if(row.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
            }
            angular.forEach(row.potList, function(potList, portindex) {
                if(potList.jvpartner==undefined || potList.jvpartner=='' || potList.jvpartner==null){
                    invalid=true;
                    msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
                }
            });
        }); 

        if (invalid) {
            logger.logError(msg);
        } else {
          
            angular.forEach(jvtariff.chargesDetails, function(row, index) {
                row["pot1"]="";
                row["pot2"]="";
                row["pot3"]="";
                row["pot4"]="";
                row["jvpartner1"]="";
                row["jvpartner2"]="";
                row["jvpartner3"]="";
                row["jvpartner4"]="";
                row["jvpartner5"]="";
                var data = $("#handson0" + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson0' + index] = gtJSON;
                row["jvpartner1"]=row.jvpartner;
                angular.forEach(row.potList, function(potList, portindex) {
                    var iportindex = portindex + 1;                
                    row["pot"+iportindex]=potList.pot;
                    var iiportindex = portindex + 2;                     
                    row["jvpartner"+iiportindex]=potList.jvpartner;
                    var data = $("#handson"+iportindex + index).handsontable("getData");
                    var gtdata = JSON.stringify(data);
                    var gtJSON = JSON.parse(gtdata);
                    row['handson'+iportindex + index] = gtJSON;
                });
                
                gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
                var gtJSON = JSON.parse(gtdata);
                row['handsonresult' + index] = gtJSON;
              
            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            $scope.jvtariff.jvTariffNo = $scope.id;
          console.log($scope.jvtariff);
            var url = '';
        
                url = 'app/tsjvTariff/updateJvTariff';

            $http.post(url, $scope.jvtariff).success(function(data) {
                if (data.success == true) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lJvTariffBean[0].jvTariffNo);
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
                    logger.logSuccess("Data Updated Successfully");
                     $location.path("/tsjvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

                console.log(data)

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
 
    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach($scope.jvtariff.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.jvtariff.chargesDetails = $scope.tablerow;
    };

    $scope.$watch('jvtariff.jvType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'General') {
                $scope.category = true;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                    $("#txtCustomerCate option:selected").each(function(index, option) {
                        option.remove();
                    });

                    $("#txtCustomerCate").multiselect({
                        maxHeight : 400,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search'

                    });

                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                }, 2, false);

            } else {
                $scope.category = false;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                    $("#txtCustomer option:selected").each(function(index, option) {
                        option.remove();
                    });

                    $("#txtCustomer").multiselect({
                        maxHeight : 400,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search'

                    });

                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                }, 2, false);
            }
        } else {

        }

    });
    $scope.cancel = function() {
        $location.path("/tsjvtariff/list").search({
            'jvTariff' : $stateParams.jvTariffNo
        });

    };
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }],
            autoWrapRow : true,
            contextMenu : false,
            onChange : function(changes, source) {
               
                        if (index.length > 1) {
                            $scope.sumofhandson(potList, index.substr(1, 2));
                            source = 'convert';
                        }
                

            },

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    console.log($("#" + handsontable + "" + index).handsontable('getData'));
                    var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                    var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                 
                    var newval = changes[i][3];

                    if (columnHeader == 'Type') {
 
                            

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        
                        
                        
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata!=null){
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type!=null){
                                    if (handsondata.Type.trim() == changes[i][3].trim()) {
                                        evaild = false;
                                    }
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
                        }
                         
                        angular.forEach(potList, function(potList, potindex) { 
                            if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                var ipotindex = potindex + 1;
                                var jsondata = {
                                    'Type' : value,
                                    'M20' : 0.00,
                                    'M40' : 0.00,
                                    'M45' : 0.00,
                                    'D20' : 0.00,
                                    'D40' : 0.00,
                                    'D45' : 0.00,
                                    'nilvalues':''
                                };
                                var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                var filtereslab = '';
                                angular.forEach(data, function(handson, hix) {
                                    if (handson.Type == value) {
                                        filtereslab = handson;
                                    }
                                });

                                if (filtereslab == undefined || filtereslab.length == 0) {

                                    data[data.length - 1] = jsondata;
                                    
                                    $("#handson" + ipotindex + parentIndex).handsontable("loadData", data);
                                }

                            }

                        });

                    }
                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }
                 
                  
                    
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if ($scope.disabled != '' && $scope.disabled != null && $scope.disabled != undefined && $scope.disabled != 'null' && $scope.disabled==true) {
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }
          

        });

    }
    
    $scope.sumofhandson = function(potList, index) {

        var griddata = [];
        var resultdata = [];
        var first = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata=[];
     /*   for ( var key in resultdata) {

            if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }

        }*/
        
        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined ) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                 
                    
                 //   resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    
                    
                    //var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                    
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45,
                      //  nilvalues:nilvalues
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    },true);
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

          angular.forEach(resultdata, function(frtlist, sidx) {
              var type = [];
              type[0] = frtlist.Type;
              if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                  type = frtlist.Type.split("-");
              }
             
              var filtereslab = $filter('filter')(fullData, {
                  Type : type[0]
              },true);
            var  data = {
                      Type : type[0],
                      M20 : M20,
                      M40 : M40,
                      M45 : M45,
                      D20 : D20,
                      D40 : D40,
                      D45 : D45,
                      nilvalues:''
                  }
              if (filtereslab == undefined || filtereslab.length == 0) {
                  fullData.push(frtlist);
              }
                  
          });
            
       
              
        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
           // nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                 //   IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                 //   OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
              //      THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,
            "nilvalues":''

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
            "nilvalues":''
        })
         angular.forEach(fullData, function(data, sidx) {
           data.nilvalues='';
       })
        $("#handsonresult" + index).handsontable("loadData", fullData);
        
        $("#handsonresult" + index).handsontable("updateSettings",{
            cells: function (row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;
            
            
                return cellProperties;
              }
            });


    
    }

    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('transjvtariffAdd', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.termsofshipmentList=[];
    $scope.getTermsOfShipment = function() {

        var data = {};
        data["id"] = "FIFO";
        data["text"] = "FI/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/FO";
        data["text"] = "CY/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/CY";
        data["text"] = "FI/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/HK";
        data["text"] = "FI/HK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/FO";
        data["text"] = "HK/FO";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "HK/CY";
        data["text"] = "HK/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "CY/HK";
        data["text"] = "CY/HK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/CY";
        data["text"] = "CY/CY";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "FI/TK";
        data["text"] = "FI/TK";
        $scope.termsofshipmentList.push(data);
        data = {};
        data["id"] = "TK/FO";
        data["text"] = "TK/FO";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "CY/TK";
        data["text"] = "CY/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "HK/TK";
        data["text"] = "HK/TK";
        $scope.termsofshipmentList.push(data);
        
        data = {};
        data["id"] = "TK/HK";
        data["text"] = "TK/HK";
        $scope.termsofshipmentList.push(data);
        
        
        data = {};
        data["id"] = "HK/HK";
        data["text"] = "HK/HK";
        $scope.termsofshipmentList.push(data);
        
    }
    $scope.getTermsOfShipment();
    $scope.addHandsonchange = function(data, port, Type) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        },true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
            "nilvalues":''

        }

        if (Type == 'Loading') {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge') {
            list.push(newdate);
        }

        return list;
    }

    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    $scope.checkdataexist = function(port, value) {
        /*
         * var filtereslab = $filter('filter')($scope.portList, { portCode :
         * port });
         * 
         * var value = "T/S THC " + filtereslab[0].portDesc;
         */

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        },true);

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }
    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            },true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.removePort = function(portList, indx, table) {
        var lenth = $scope.jvtariff.chargesDetails[indx].potList.length - 1;
        var data = [];
        angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(obj, index) {
            if (index != lenth) {
                data.push(obj);
            }
        });
        $scope.jvtariff.chargesDetails[indx].potList = data;
        var fpod = $scope.jvtariff.chargesDetails[indx].fpod;
        var pol = $scope.jvtariff.chargesDetails[indx].pol;

        lenth = $scope.jvtariff.chargesDetails[indx].potList.length;
        if ($scope.jvtariff.chargesDetails[indx].potList.length != undefined && $scope.jvtariff.chargesDetails[indx].potList.length > 0) {

            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {
                if (potList.pot != '') {
                    var index = $scope.$parent.$parent.$index;
                    var len = $scope.jvtariff.chargesDetails[indx].potList.length;

                    var idxs = idx + 1;

                    if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                        var colHeaderList = []
                        colHeaderList = $("#handson" + len + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[indx].potList[len - 1].pot + '-' + fpod + ")";
                            $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    } else if (idx != len - 1) {
                        var idxs = idx + 1;
                        var colHeaderList = []
                        colHeaderList = $("#handson" + idxs + indx).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[indx].potList[idx].pot + '-' + $scope.jvtariff.chargesDetails[indx].potList[idxs].pot + ")";
                            $("#handson" + idxs + indx).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    }

                }
            });

            var colHeaderList = []
            colHeaderList = $("#handson0" + indx).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.jvtariff.chargesDetails[indx].potList[0].pot + ")";
                $("#handson0" + indx).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }

            var length = $scope.jvtariff.chargesDetails[indx].potList.length;

            $("#handson0" + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + indx).handsontable("getData"), pol));
            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {

                var idxs = idx + 1

                $("#handson" + idxs + indx).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + indx).handsontable("getData"), potList.pot));

            });

            angular.forEach($scope.jvtariff.chargesDetails[indx].potList, function(potList, idx) {

                if (potList.pot != '') {

                    if (!$scope.portCheck($scope.jvtariff.chargesDetails[indx].potList[idx].pot, $scope.jvtariff.chargesDetails[indx].potList[idx].pot)) {
                        $scope.jvtariff.chargesDetails[indx].potList[idx].pot = '';
                        return false;
                    }
                    if (idx == 0) {
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    } else {

                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), $scope.jvtariff.chargesDetails[indx].potList[idx - 1].pot, "Loading"));
                        $("#handson" + idx + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + indx).handsontable("getData"), potList.pot, "Discharge"));
                    }

                    if (idx == length - 1) {

                        var incre = idx + 1;
                        $("#handson" + incre + indx).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + indx).handsontable("getData"), potList.pot, "Loading"));
                    }
                }

            });

        }
        $scope.sumofhandson($scope.jvtariff.chargesDetails[indx].potList, indx);

    }
    $scope.addPort = function(portList, indx, table) {

        var lenth = $scope.jvtariff.chargesDetails[indx].potList.length;
        var pot = '';
        if (lenth > 0) {
            pot = $scope.jvtariff.chargesDetails[indx].potList[lenth - 1].pot;
        }
        if (lenth == 4) {
            logger.logError("Please not allow to add more than 4 POT");
            return false;
        }
        if (pot != null && pot != "" && pot != undefined) {
            $scope.jvtariff.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.jvtariff.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.jvtariff.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else if (lenth == 0) {
            $scope.jvtariff.chargesDetails[indx].potList.push({
                pot : ''
            });
            var length = $scope.jvtariff.chargesDetails[indx].potList.length;
            $http.get('app/TransQuot/getSurchargeDefault').success(function(datas) {
                $scope["surchargesData" + length] = [];
                $scope["surchargesData" + length] = datas;
                var service = lenth + 1;
                $('#service' + service + indx).selectivity({
                    allowClear : true,
                    items : $scope.sectorList,
                    placeholder : '',
                    showSearchInputInDropdown : false
                })

                var idx = length;
                var surchargesData = 'surchargesData' + length;
                hideActivePapers(idx + "" + indx, 'handson', $scope["surchargesData" + length], $scope.container, $scope.jvtariff.chargesDetails[indx].potList, indx);

            }).error(function(data) {

            });

        } else {
            logger.logError("Please select last  POT");
        }

    }
    var jvTariffNo = $stateParams.jvTariffNo;
    $scope.id = $stateParams.jvTariffNo;
    $scope.jvPartnerList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.jvTypeList = [];
    $scope.customerList = [];
    $scope.slotList = [];
    $scope.category = false;
    $scope.getJvType = function() {
        var data = {};
        data["id"] = "Tender";
        data["text"] = "Tender";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "Special";
        data["text"] = "Special";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "oneOff";
        data["text"] = "OneOff";
        $scope.jvTypeList.push(data);

        data = {};
        data["id"] = "General";
        data["text"] = "General";
        $scope.jvTypeList.push(data);

    }
    $scope.downloadNewFile = function(id) {
        $("#tbnewExport" + id).bind('click', function() {
            //  alert('clicked');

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
    $rootScope.uploadFile = function(element) {
        $scope.excelfile = element.files[0];
    }
    $scope.files = [];

    $scope.adduploadfiles = function() {
        var obj = []

        if ($scope.checkundefined($scope.excelfile)) {
            logger.logError("Please select the file");
        } else {
            obj = $filter('filter')($scope.jvtariff.files, {
                filename : $scope.excelfile.name
            }, true);
        }

		if (obj != undefined && obj.length > 0) {
			logger.logError($scope.excelfile.name + " same file already added");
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
						logger.logError(result.message);
					} else {
						$timeout(function() {
							$scope.files.push($scope.excelfile);
							$scope.jvtariff.files.push({
								filename: $scope.excelfile.name,
								filepath: '',
								quotation: ''
							});
						}, 1000);
					}
				}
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

        angular.forEach($scope.jvtariff.files, function(row, index) {
            if (filename != row.filename) {
                $scope.tempfilename.push(row);
            }

        });
        $scope.files = $scope.tempfiles;
        $scope.jvtariff.files = $scope.tempfilename;

    }
    $scope.$watch('jvtariff.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.jvtariff.voyage = '';
        }

    });
    $scope.dropdownValue = function() {
        $scope.edit = false;
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        });

        $scope.jvtariff = {
            jvpartner : '',
            jvType : '',
            vessel : '',
            voyage : '',
            dataOfIssues : '',
            customer : '',
            selectedCustomer : [],
            selectedCustomerCategory : [],
            files : [],
            chargesDetails : [ {
                sector : '',
                slot : '',
                pol : '',
                pod : '',
                potList : [ {
                    pot : '',
                    jvtype:''
                } ],
                subValidFrom : '',
                subValidTo : '',
                remarks : '',
                subslot:''

            } ]

        };
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.subSlotList = datas.lQuotationBean;
        }).error(function(data) {

        });
        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;

            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtCustomerCate option:selected").each(function(index, option) {
                    option.remove();
                });

                $("#txtCustomerCate").multiselect({
                    maxHeight : 400,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search'

                });

                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

            }, 2, false);
        }).error(function(data) {

        });

        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;
            console.log($scope.customerList);

            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtCustomer option:selected").each(function(index, option) {
                    option.remove();
                });

                $("#txtCustomer").multiselect({
                    maxHeight : 400,
                    includeSelectAllOption : true,
                    selectAllText : 'Select All',
                    enableFiltering : true,
                    enableCaseInsensitiveFiltering : true,
                    filterPlaceholder : 'Search'

                });

                $("#multiselect-button").addClass("width_100 input-sm line-height-5");

            }, 2, false);

            //$("button#multiselect-button").attr('class','width_100');

        }).error(function(data) {

        });

        $http.get('transbooking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;

            
        }).error(function(data) {

        });

        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
            $scope.jvPartnerList = datas.lJvTariffBean;
        }).error(function(data) {

        });

        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

            $http.get('app/TransQuot/handsonData').success(function(datas) {
                if (datas.success == true) {
                    var data = datas.ldata;
                    $scope.surcharge = data[0].surchargeDefault;
                    $scope.surchargesData = data[0].surchargeDefault;
                    $scope.defaultdata = angular.copy($scope.surchargesData);
                    $scope.container = data[0].container;
                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                    $scope.accountheadData = data[0].accountheaddata;
                    debugger;
                    $timeout(function() {
                        hideActivePapers("00", 'handson', $scope.surchargesData, $scope.container, $scope.jvtariff.chargesDetails[0].potList, "0");
                        var total = angular.copy($scope.container);
                        total[0] = "TYPE OF CHARGES (TOTAL)";
                        hideActivePapers("0", 'handsonresult', [], total, $scope.jvtariff.chargesDetails[0].potList, "0");
                        colHeaderList = $("#handsonresult0").handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                            $("#handsonresult0").handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                        $('#handson00').css("z-index", 999999);
                        angular.forEach($scope.jvtariff.chargesDetails[0].potList, function(potList, index) {
                            var idx = index + 1;
                            $('#handson' + idx + "0").css("z-index", $('#handson' + index + "0").css("z-index") - 1000);
                            $scope["surchargesData" + index] = [];
                            $scope["surchargesData" + index] = angular.copy($scope.surchargesData);
                            hideActivePapers(idx + "0", 'handson', angular.copy($scope.surchargesData), angular.copy($scope.container), $scope.jvtariff.chargesDetails[0].potList, "0");
                        });
                    }, 500, false);
                }
            }).error(function(data) {

            });
        }).error(function(data) {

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
        $scope.jvtariff.dataOfIssues = today;
        console.log($scope.jvtariff);
    }

    $scope.editData = function() {
        $scope.id = $stateParams.jvTariffNo;
        $scope.edit = true;

        $scope.jvtariff = {
            jvpartner : '',
            jvType : '',
            vessel : '',
            voyage : '',
            dataOfIssues : '',
            customer : '',
            selectedCustomer : [],
            selectedCustomerCategory : [],
            files : [],

        };
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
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
        $scope.jvtariff.dataOfIssues = today;
        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;
        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.subSlotList = datas.lQuotationBean;
       
        $http.get('app/TransQuot/getPort').success(function(datas) {
            $scope.portList = datas;
            $http.get('app/commonUtility/getCustomerList').success(function(datas) {
                $scope.customerList = datas;
                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);
                    $http.get('transbooking/request/slot').success(function(datas) {
                        $scope.slotList = datas.slotList;
                        /* angular.forEach(datas.slotList, function(value, key) {
                             $scope.slotList.push(value.text);
                         });
                         */

                        $http.get('app/jvTariff/getJvPartner').success(function(datas) {
                            $scope.jvPartnerList = datas.lJvTariffBean;

                            $http.get('app/commonUtility/getSector').success(function(datas) {
                                $scope.sectorList = datas.commonUtilityBean;
                                $http.get('app/TransQuot/handsonData').success(function(datas) {
                                    if (datas.success == true) {
                                        var data = datas.ldata;
                                        $scope.surcharge = data[0].surchargeDefault;
                                        $scope.surchargesData = data[0].surchargeDefault;
                                        $scope.defaultdata = angular.copy($scope.surchargesData);
                                        $scope.container = data[0].container;
                                        $scope.getSurchargeNOTDefault = data[0].surcharge;
                                        $scope.accountheadData = data[0].accountheaddata;
                                $http.post('app/tsjvTariff/editJvSummary', $scope.id).success(function(datas) {
                                    $scope.jvTariffs = datas.lJvTariffBean[0];

                                    $scope.jvtariff.jvpartner = $scope.jvTariffs.jvpartner;
                                    $scope.jvtariff.jvType = $scope.jvTariffs.jvType;
                                    $scope.jvtariff.vessel = $scope.jvTariffs.vessel;
                                    $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                    $scope.jvtariff.dataOfIssues = $scope.jvTariffs.dataOfIssues;
                                    $scope.jvtariff.customer = $scope.jvTariffs.customer;
                                    $scope.jvtariff.jvCategory = $scope.jvTariffs.customer;
                                    $scope.jvtariff.files = $scope.jvTariffs.files;
                                    $scope.jvtariff.chargesDetails=[];
                                    
                                    if ($scope.jvTariffs.vessel != null && $scope.jvTariffs.vessel != undefined && $scope.jvTariffs.vessel != '') {
                                        $http.get('app/commonUtility/voyageList?vesselCode=' +$scope.jvTariffs.vessel).success(function(datas) {
                                            $scope.voyageList = datas;
                                            $scope.voyage = $scope.jvTariffs.voyage;
                                            var obj = $filter('filter')($scope.voyageList, {
                                                id : $scope.jvTariffs.voyage
                                            });
                                            $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                        }).error(function(data) {

                                        });
                                    }

                                    angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {
                                        var table = {
                                            select : '',
                                            sector : chargesDetail.sector,
                                            slot : chargesDetail.slot,
                                            pol : chargesDetail.pol,
                                            fpod : chargesDetail.pod,
                                            subValidFrom : chargesDetail.subValidFrom,
                                            subValidTo : chargesDetail.subValidTo,
                                            potList : chargesDetail.potList,
                                            remarks : chargesDetail.remarks,
                                            termsofshipment:chargesDetail.termsofshipment,
                                            jvpartner:chargesDetail.jvpartner,
                                            subslot:chargesDetail.subslot,
                                        }

                                        var size = [];
                                        $scope.jvtariff.chargesDetails.push(table);

                                        var obj = $filter('filter')($scope.portList, {
                                            id : chargesDetail.pol
                                        }, true);

                                        if (obj == undefined || obj == '' || obj.length == 0) {
                                            var pol = $scope.portList[$scope.portList.length - 1];
                                            pol.id = chargesDetail.pol;
                                            pol.text = chargesDetail.pol;
                                            $scope.portList.push(pol)
                                        }

                                        var obj = $filter('filter')($scope.portList, {
                                            id : chargesDetail.pod
                                        }, true);

                                        if (obj == undefined || obj == '' || obj.length == 0) {
                                            var pod = $scope.portList[$scope.portList.length - 1];
                                            pod.id = chargesDetail.pod;
                                            pod.text = chargesDetail.pod;
                                            $scope.portList.push(pod)
                                        }

                                    });

                                  
                                            angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {
                                                
                                            
                                                $timeout(function() {
                                                  /*  $("#slot_id"+index).multiselect({
                                                        maxHeight : 200,
                                                        includeSelectAllOption : true,
                                                        selectAllText : 'Select All',
                                                        enableFiltering : true,
                                                        enableCaseInsensitiveFiltering : true,
                                                        filterPlaceholder : 'Search',
                                                        onDropdownHide : function(event) {

                                                        }
                                                    });
                                                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                                                  
                                                    $scope.jvtariff.chargesDetails[index].slot=chargesDetail.slot;*/
                                                hideActivePapers('0' + index, 'handson', chargesDetail.handson[0]['handson0' + index], $scope.container, chargesDetail.potList, index);
                                                $('#handson0' + index).css("z-index", 999999);
                                                var total = angular.copy($scope.container);
                                                total[0] = "TYPE OF CHARGES (TOTAL)";
                                                hideActivePapers(index, 'handsonresult', [], total, chargesDetail.potList, index);

                                                var colHeaderList = []
                                                colHeaderList = $("#handson0" + index).handsontable("getColHeader");
                                                if (colHeaderList != undefined && colHeaderList.length > 0 && chargesDetail.potList.length > 0) {
                                                    colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.potList[0].pot + ")";
                                                    $("#handson0" + index).handsontable("updateSettings", {
                                                        colHeaders : colHeaderList
                                                    });
                                                } else {
                                                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                        colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.pol + '-' + chargesDetail.pod + ")";
                                                        $("#handson0" + index).handsontable("updateSettings", {
                                                            colHeaders : colHeaderList
                                                        });
                                                    }

                                                    $scope.sumofhandson(chargesDetail.potList, index);
                                                }

                                                colHeaderList = $("#handsonresult" + index).handsontable("getColHeader");
                                                if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                    colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                                                    $("#handsonresult" + index).handsontable("updateSettings", {
                                                        colHeaders : colHeaderList
                                                    });
                                                }

                                             
                                                angular.forEach(chargesDetail.potList, function(potList, potindex) {

                                                    var idx = potindex + 1;
                                                    $('#handson' + idx + "" + index).css("z-index", $('#handson' + idx + "" + index).css("z-index") - 1000);
                                                    hideActivePapers(idx + "" + index, 'handson', chargesDetail.handson[0]['handson' + idx + "" + index], $scope.container, chargesDetail.potList, index);

                                                    var idxs = idx + 1;
                                                 

                                                    if (potindex == chargesDetail.potList.length - 1) {
                                                        colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.pod + ")";
                                                            $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                                colHeaders : colHeaderList
                                                            });
                                                        }

                                                    } else {
                                                        colHeaderList = $('#handson' + idx + "" + index).handsontable("getColHeader");
                                                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                                                            colHeaderList[0] = "TYPE OF CHARGES (" + chargesDetail.potList[potindex].pot + "-" + chargesDetail.potList[potindex + 1].pot + ")";
                                                            $('#handson' + idx + "" + index).handsontable("updateSettings", {
                                                                colHeaders : colHeaderList
                                                            });
                                                        }

                                                    }

                                                });
                                                }, 2, false);
                                            });
                                           
                                      

                                }).error(function(data) {

                                });
                                    }
                                }).error(function(data) {

                                });
                            }).error(function(data) {

                            });
                        }).error(function(data) {

                        });

                    }).error(function(data) {

                    });
                }).error(function(data) {

                });
            }).error(function(data) {

            });
        }).error(function(data) {

        });

        }).error(function(data) {

        });

    }

    $scope.functiondata = function() {
        $scope.id = $stateParams.jvTariffNo;
        if ($scope.id != undefined && $scope.id != null && $scope.id != '') {
            $scope.editData();
            $scope.edit = true;
        } else {
            $scope.edit = false;
            $scope.dropdownValue();
        }
    }

    $scope.functiondata();

    $scope.copyJv = function(index, row) {
        var idx = index - 1;

        $scope.jvtariff.charges[0].chargesDetails[index].tbltariff = $scope.jvtariff.charges[0].chargesDetails[idx].tbltariff;
        $scope.jvtariff.charges[0].chargesDetails[index].tblspecial = $scope.jvtariff.charges[0].chargesDetails[idx].tblspecial;
        $scope.jvtariff.charges[0].chargesDetails[index].tbldisable = $scope.jvtariff.charges[0].chargesDetails[idx].tbldisable;

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    $scope.checktbldata = function(tbltariff, row) {
        // alert(tbltariff);
        row.tbldisable = tbltariff;
    }
    $scope.addRow = function(tables) {

        var chargedata = {
            pol : '',
            pod : '',
            subValidFrom : '',
            subValidTo : '',
            jvpartner:'',
            potList : [ {
                pot : '',
                jvpartner:''
            } ],
            remarks : '',
        }
        
        $scope.jvtariff.chargesDetails.push(chargedata);
        tables= $scope.jvtariff;
        var len = tables.chargesDetails.length;
        var ln = len - 1;

        $http.get('app/TransQuot/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.container = data[0].container;
                $scope.getSurchargeNOTDefault = data[0].surcharge;
                $scope.accountheadData = data[0].accountheaddata;

               

                var ln = len - 1;
                var total = angular.copy($scope.container);
                total[0] = "TYPE OF CHARGES (TOTAL)";
                hideActivePapers(0 + "" + ln, 'handson', $scope.surchargesData, $scope.container, $scope.jvtariff.chargesDetails[len - 1].potList, ln);
                hideActivePapers(ln, 'handsonresult', [], total, $scope.jvtariff.chargesDetails[len - 1].potList, ln);

                colHeaderList = $("#handsonresult" + ln).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (TOTAL)";
                    $("#handsonresult" + ln).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
                $('#handson0' + ln).css("z-index", 999999);
                angular.forEach($scope.jvtariff.chargesDetails[len - 1].potList, function(potList, index) {
                    var idx = index + 1;

                    var surchargesData = 'surchargesData' + index;
                    $('#handson' + idx + "" + ln).css("z-index", $('#handson' + idx + "" + ln).css("z-index") - 1000);

                    $scope["surchargesData" + index] = [];
                    $scope["surchargesData" + index] = angular.copy($scope.surchargesData);

                    hideActivePapers(idx + "" + ln, 'handson', $scope["surchargesData" + index], $scope.container, $scope.jvtariff.chargesDetails[len - 1].potList);

                })

            }
        }).error(function(data) {

        });

    }

    $scope.submit = function(jvtariffForm) {
        debugger;
        console.log($scope.jvtariff);
        if (new validationService().checkFormValidity($scope.jvtariffForm)) {
            if ($scope.category) {
                if ($scope.jvtariff.selectedCustomerCategory.length > 0)
                    $scope.save();
                else
                    logger.logError("Please Select atleast one Customer Category!...");
            } else {
                if ($scope.jvtariff.selectedCustomer.length > 0)
                    $scope.save();
                else
                    logger.logError("Please Select atleast one Customer !...");
            }

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function() {

        var jvtariff = $scope.jvtariff;

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(jvtariff.chargesDetails, function(row, index) {

            if(row.slot==undefined || row.slot.length==0){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the slot";
            }
            if(row.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
            }
            angular.forEach(row.potList, function(potList, portindex) {
                if(potList.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                    invalid=true;
                    msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
                }
            });
        }); 


        if (invalid) {
            logger.logError(msg);
        } else {
          
            angular.forEach(jvtariff.chargesDetails, function(row, index) {
                row["pot1"]="";
                row["pot2"]="";
                row["pot3"]="";
                row["pot4"]="";
                row["jvpartner1"]="";
                row["jvpartner2"]="";
                row["jvpartner3"]="";
                row["jvpartner4"]="";
                row["jvpartner5"]="";
                var data = $("#handson0" + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson0' + index] = gtJSON;
                row["jvpartner1"]=row.jvpartner;
                angular.forEach(row.potList, function(potList, portindex) {
                    var iportindex = portindex + 1;    
                    var iiportindex = portindex + 2; 
                    row["pot"+iportindex]=potList.pot;
                    row["jvpartner"+iiportindex]=potList.jvpartner;
                    var data = $("#handson"+iportindex + index).handsontable("getData");
                    var gtdata = JSON.stringify(data);
                    var gtJSON = JSON.parse(gtdata);
                    row['handson'+iportindex + index] = gtJSON;
                });
                
                gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
                var gtJSON = JSON.parse(gtdata);
                row['handsonresult' + index] = gtJSON;
              
            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            var url = '';
        
                url = 'app/tsjvTariff/saveJvTariff';

            $http.post(url, $scope.jvtariff).success(function(data) {
                if (data.success == true) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lJvTariffBean[0].jvTariffNo);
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
                    logger.logSuccess("Data Saved Successfully");
                     $location.path("/tsjvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

                console.log(data)

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }

    $scope.submitupdate = function(jvtariffForm) {

        if (new validationService().checkFormValidity($scope.jvtariffForm)) {
            $scope.update();
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.update = function() { 
        var jvtariff = $scope.jvtariff;
debugger;
        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = ""; 
        angular.forEach(jvtariff.chargesDetails, function(row, index) {

            if(row.slot==undefined || row.slot.length==0){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the slot";
            }
            if(row.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                invalid=true;
                msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
            }
            angular.forEach(row.potList, function(potList, portindex) {
                if(potList.jvpartner==undefined || row.jvpartner=='' || row.jvpartner==null){
                    invalid=true;
                    msg =msg+" Row :"+(index+1) +" Please select the JV Partner";
                }
            });
        }); 

        if (invalid) {
            logger.logError(msg);
        } else {
          
            angular.forEach(jvtariff.chargesDetails, function(row, index) {
                row["pot1"]="";
                row["pot2"]="";
                row["pot3"]="";
                row["pot4"]="";
                row["jvpartner1"]="";
                row["jvpartner2"]="";
                row["jvpartner3"]="";
                row["jvpartner4"]="";
                row["jvpartner5"]="";
                var data = $("#handson0" + index).handsontable("getData");
                var gtdata = JSON.stringify(data);
                var gtJSON = JSON.parse(gtdata);
                row['handson0' + index] = gtJSON;
                row["jvpartner1"]=row.jvpartner;
                angular.forEach(row.potList, function(potList, portindex) {
                    var iportindex = portindex + 1;                
                    row["pot"+iportindex]=potList.pot;
                    var iiportindex = portindex + 2;                     
                    row["jvpartner"+iiportindex]=potList.jvpartner;
                    var data = $("#handson"+iportindex + index).handsontable("getData");
                    var gtdata = JSON.stringify(data);
                    var gtJSON = JSON.parse(gtdata);
                    row['handson'+iportindex + index] = gtJSON;
                });
                
                gtdata = JSON.stringify($("#handsonresult" + index).handsontable("getData"))
                var gtJSON = JSON.parse(gtdata);
                row['handsonresult' + index] = gtJSON;
              
            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            $scope.jvtariff.jvTariffNo = $scope.id;
          console.log($scope.jvtariff);
            var url = '';
        
                url = 'app/tsjvTariff/updateJvTariff';

            $http.post(url, $scope.jvtariff).success(function(data) {
                if (data.success == true) {
                    if ($scope.files.length > 0) {

                        angular.forEach($scope.files, function(files, index) {
                            var frmData = new FormData();
                            frmData.append("file", files);
                            frmData.append("quotation", data.lJvTariffBean[0].jvTariffNo);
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
                    logger.logSuccess("Data Updated Successfully");
                     $location.path("/tsjvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

                console.log(data)

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
 
    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach($scope.jvtariff.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        $scope.jvtariff.chargesDetails = $scope.tablerow;
    };

    $scope.$watch('jvtariff.jvType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'General') {
                $scope.category = true;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                    $("#txtCustomerCate option:selected").each(function(index, option) {
                        option.remove();
                    });

                    $("#txtCustomerCate").multiselect({
                        maxHeight : 400,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search'

                    });

                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                }, 2, false);

            } else {
                $scope.category = false;
                $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                    $("#txtCustomer option:selected").each(function(index, option) {
                        option.remove();
                    });

                    $("#txtCustomer").multiselect({
                        maxHeight : 400,
                        includeSelectAllOption : true,
                        selectAllText : 'Select All',
                        enableFiltering : true,
                        enableCaseInsensitiveFiltering : true,
                        filterPlaceholder : 'Search'

                    });

                    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

                }, 2, false);
            }
        } else {

        }

    });
    $scope.cancel = function() {
        $location.path("/tsjvtariff/list").search({
            'jvTariff' : $stateParams.jvTariffNo
        });

    };
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.00",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.00",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.00",
                "type" : "numeric"
            }],
            autoWrapRow : true,
            contextMenu : false,
            onChange : function(changes, source) {
               
                        if (index.length > 1) {
                            $scope.sumofhandson(potList, index.substr(1, 2));
                            source = 'convert';
                        }
                

            },

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    console.log($("#" + handsontable + "" + index).handsontable('getData'));
                    var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                    var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                 
                    var newval = changes[i][3];

                    if (columnHeader == 'Type') {
 
                            

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        
                        
                        
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata!=null){
                                if (handsondata.trim() == changes[i][3].trim()) {
                                    vaild = true;
                                }
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type!=null){
                                    if (handsondata.Type.trim() == changes[i][3].trim()) {
                                        evaild = false;
                                    }
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                                $scope.sumofhandson(potList, index.substr(1, 2));
                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
                        }
                         
                        angular.forEach(potList, function(potList, potindex) { 
                            if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                var ipotindex = potindex + 1;
                                var jsondata = {
                                    'Type' : value,
                                    'M20' : 0.00,
                                    'M40' : 0.00,
                                    'M45' : 0.00,
                                    'D20' : 0.00,
                                    'D40' : 0.00,
                                    'D45' : 0.00,
                                    'nilvalues':''
                                };
                                var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                var filtereslab = '';
                                angular.forEach(data, function(handson, hix) {
                                    if (handson.Type == value) {
                                        filtereslab = handson;
                                    }
                                });

                                if (filtereslab == undefined || filtereslab.length == 0) {

                                    data[data.length - 1] = jsondata;
                                    
                                    $("#handson" + ipotindex + parentIndex).handsontable("loadData", data);
                                }

                            }

                        });

                    }
                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }
                 
                  
                    
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                if ($scope.disabled != '' && $scope.disabled != null && $scope.disabled != undefined && $scope.disabled != 'null' && $scope.disabled==true) {
                    cellProperties.readOnly = true;
                }
                return cellProperties;
            }
          

        });

    }
    
    $scope.sumofhandson = function(potList, index) {

        var griddata = [];
        var resultdata = [];
        var first = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata=[];
     /*   for ( var key in resultdata) {

            if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }

        }*/
        
        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined ) {
                first[resultdata[key].Type] = resultdata[key];                
               

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });
        
        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                 
                    
                 //   resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    
                    
                    //var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);
                    
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45,
                      //  nilvalues:nilvalues
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    },true);
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

          angular.forEach(resultdata, function(frtlist, sidx) {
              var type = [];
              type[0] = frtlist.Type;
              if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                  type = frtlist.Type.split("-");
              }
             
              var filtereslab = $filter('filter')(fullData, {
                  Type : type[0]
              },true);
            var  data = {
                      Type : type[0],
                      M20 : M20,
                      M40 : M40,
                      M45 : M45,
                      D20 : D20,
                      D40 : D40,
                      D45 : D45,
                      nilvalues:''
                  }
              if (filtereslab == undefined || filtereslab.length == 0) {
                  fullData.push(frtlist);
              }
                  
          });
            
       
              
        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0,nilvalues='';
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0,Rnilvalues='';
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0,IMCRInilvalues='';
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0,OFnilvalues='';
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0,THCnilvalues='';
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
           // nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                 //   IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type =='OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);                    
                 //   OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
              //      THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,
            "nilvalues":''

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
            "nilvalues":''
        })
         angular.forEach(fullData, function(data, sidx) {
           data.nilvalues='';
       })
        $("#handsonresult" + index).handsontable("loadData", fullData);
        
        $("#handsonresult" + index).handsontable("updateSettings",{
            cells: function (row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;
            
            
                return cellProperties;
              }
            });


    
    }

    $scope.algorithmView = function() {
        ngDialog.close();
        ngDialog.open({
            template : 'algorithmModal',
            scope : $scope,
            controller : $controller('algorithmModalCtrl', {
                $scope : $scope
            })
        });
    }
});

app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});
app.controller('tsjvtarifftableCtrl', function($scope, $http, $filter, logger) {

    var handsonjson = {};
    function hideActivePapers(index, handsontable, data, container, potList, parentIndex) {

        var hot = $("#" + handsontable + "" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 300, 90, 90, 90, 90, 90, 90, 90, 90 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.000",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.000",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.000",
                "type" : "numeric"
            }  ],
            autoWrapRow : true,
            contextMenu : false,
            onChange : function(changes, source) {

                if (index.length > 1) {
                    $scope.sumofhandson(potList, index.substr(1, 2));
                    source = 'convert';
                }

            },

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];

                    var columnnum = $("#" + handsontable + "" + index).handsontable("colToProp", changes[i][1])
                    var rowHeader = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 0);
                    var newval = changes[i][3];

                    if (columnHeader == 'Type') {
                        for (var i = 1; i <= 6; i++) {
                            $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                        }
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, '', 'convert');
                        angular.forEach(potList, function(potList, potindex) {
                            if (parentIndex == "0" && value.indexOf("THC") == -1) {
                                var ipotindex = potindex + 1;
                                var jsondata = {
                                    'Type' : value,
                                    'M20' : 0.00,
                                    'M40' : 0.00,
                                    'M45' : 0.00,
                                    'D20' : 0.00,
                                    'D40' : 0.00,
                                    'D45' : 0.00,
                                //'nilvalues':''
                                };
                                var data = $("#handson" + ipotindex + parentIndex).handsontable("getData");
                                var filtereslab = '';
                                angular.forEach(data, function(handson, hix) {
                                    if (handson.Type == value) {
                                        filtereslab = handson;
                                    }
                                });

                                if (filtereslab == undefined || filtereslab.length == 0) {

                                    data[data.length - 1] = jsondata;

                                    $("#handson" + ipotindex + parentIndex).handsontable("loadData", data);
                                }

                            }

                        });

                    }
                    if (columnHeader == "M20") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 2 * value, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 2 * value, 'convert');

                    }

                    if (columnHeader == "D20") {
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 2 * value, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 2 * value, 'convert');

                    }

                    if (columnHeader == "nilvalues" && value == "NIL") {
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                    }
                    var nilvaludata = $("#" + handsontable + "" + index).handsontable("getDataAtCell", rownum, 7);
                    if (nilvaludata == "NIL") {

                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 1, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 2, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 3, 0, 'convert');
                        $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, 4, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 5, 0, 'convert');
                        $('#' + handsontable + '' + index).handsontable("setDataAtCell", rownum, 6, 0, 'convert');
                        $('#' + handsontable + "" + index).handsontable("setDataAtCell", rownum, 7, "NIL", 'convert');
                    }
                }

            },
            cells : function(r, c, prop) {
                var cellProperties = {};

                return cellProperties;
            }

        });

    }

    $scope.sumofhandson = function(potList, index) {
        var griddata = [];
        var resultdata = [];
        var first = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata = [];

        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined) {
                first[resultdata[key].Type] = resultdata[key];

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });

        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);

                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    }, true);
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

        angular.forEach(resultdata, function(frtlist, sidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }

            var filtereslab = $filter('filter')(fullData, {
                Type : type[0]
            }, true);
            var data = {
                Type : type[0],
                M20 : M20,
                M40 : M40,
                M45 : M45,
                D20 : D20,
                D40 : D40,
                D45 : D45
            }
            if (filtereslab == undefined || filtereslab.length == 0) {
                fullData.push(frtlist);
            }

        });

        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0;
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0;
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0;
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0;
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0;
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);

                }

                if (list.Type == 'OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,

        })
        angular.forEach(fullData, function(data, sidx) {
            data.nilvalues = '';
        })
        $("#handsonresult" + index).handsontable("loadData", fullData);

        $("#handsonresult" + index).handsontable("updateSettings", {
            cells : function(row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;

                return cellProperties;
            }
        });

    }

    $scope.potportCheck = function(port, object) {
        if (port != '' && port != null && port != "null") {
            var filtereslab = $filter('filter')($scope.portpotList, {
                portCode : port
            }, true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }
        }
        return true;
    }

    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            }, true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }

    $scope.$watch('jvtariff.chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var pol = newValue;
            var fpod = $scope.jvtariff.chargesDetails[$scope.$index].fpod;
            if (pol != 'AEJE1' && pol != 'AEJE2' && pol != 'AEJE3') {
                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {
                    if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                        if (potList.pot == newValue) {
                            $scope.jvtariff.chargesDetails[$scope.$index].pol = '';
                            logger.logError("Please select different POL ,POT and FPOD");
                            return false;
                        }
                    }

                });
            }

            handsonjson = {};
            handsonjson['handson0' + $scope.$index] = $("#handson0" + $scope.$index).handsontable("getData");

            $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));

            angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$index] = $("#handson" + idxs + $scope.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

            });

            var length = $scope.jvtariff.chargesDetails[$scope.$index].potList.length;
            if ($scope.companydetails.text != 'C0001' || $scope.companydetails.text == 'C0001') {

                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot, $scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.jvtariff.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading", handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading", handsonjson['handson' + +incre + $scope.$index]));
                        }
                    }

                });

            } else {
                $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

                });
            }

            if ($scope.jvtariff.chargesDetails[$scope.$index].potList.length > 0) {
                if ($scope.jvtariff.chargesDetails[$scope.$index].potList[0].pot != null && $scope.jvtariff.chargesDetails[$scope.$index].potList[0].pot != '' && $scope.jvtariff.chargesDetails[$scope.$index].potList[0].pot != undefined && $scope.jvtariff.chargesDetails[$scope.$index].potList[0].pot != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson0" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + $scope.jvtariff.chargesDetails[$scope.$index].potList[0].pot + ")";
                        $("#handson0" + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            if ($scope.jvtariff.chargesDetails[$scope.$index].potList.length == 0) {
                if ($scope.jvtariff.chargesDetails[$scope.$index].fpod != null && $scope.jvtariff.chargesDetails[$scope.$index].fpod != '' && $scope.jvtariff.chargesDetails[$scope.$index].fpod != undefined && $scope.jvtariff.chargesDetails[$scope.$index].fpod != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson0" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + fpod + ")";
                        $("#handson0" + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            $scope.sumofhandson($scope.jvtariff.chargesDetails[$scope.$index].potList, $scope.$index);
        } else {

        }
    });

    $scope.$watch('jvtariff.chargesDetails[trIndex].fpod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            var fpod = newValue;
            var pol = $scope.jvtariff.chargesDetails[$scope.$index].pol;
            if (fpod != 'AEJE1' && fpod != 'AEJE2' && fpod != 'AEJE3') {

                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {
                    if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                        if (potList.pot == newValue) {
                            $scope.jvtariff.chargesDetails[$scope.$index].fpod = '';
                            logger.logError("Please select different POL ,POT and FPOD");
                            return false;
                        }
                    }

                });

            }

            handsonjson = {};
            var potindex = $scope.jvtariff.chargesDetails[$scope.$index].potList.length;
            handsonjson['handson0' + $scope.$index] = $("#handson0" + $scope.$index).handsontable("getData");
            $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
            angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$index] = $("#handson" + idxs + $scope.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

            });

            var length = $scope.jvtariff.chargesDetails[$scope.$index].potList.length;
            if ($scope.companydetails.text != 'C0001' || $scope.companydetails.text == 'C0001') {

                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot, $scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot)) {
                            $scope.jvtariff.chargesDetails[$scope.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$index]));
                        } else {

                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), $scope.jvtariff.chargesDetails[$scope.$index].potList[idx - 1].pot, "Loading", handsonjson['handson' + idx + $scope.$index]));
                            $("#handson" + idx + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$index]));
                        }

                        if (idx == length - 1) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$index).handsontable("getData"), potList.pot, "Loading", handsonjson['handson' + incre + $scope.$index]));
                        }
                    }

                });

            } else {
                $("#handson0" + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$index).handsontable("getData"), pol));
                angular.forEach($scope.jvtariff.chargesDetails[$scope.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$index).handsontable("getData"), potList.pot));

                });
            }

            if (potindex > 0) {

                var potidx = potindex - 1;
                if ($scope.jvtariff.chargesDetails[$scope.$index].potList[potindex - 1].pot != null && $scope.jvtariff.chargesDetails[$scope.$index].potList[potindex - 1].pot != '' && $scope.jvtariff.chargesDetails[$scope.$index].potList[potindex - 1].pot != undefined && $scope.jvtariff.chargesDetails[$scope.$index].potList[potindex - 1].pot != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson" + potindex + "" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[$scope.$index].potList[potindex - 1].pot + '-' + newValue + ")";
                        $("#handson" + potindex + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }

            if (potindex == 0) {

                if (pol != null && pol != '' && pol != undefined && pol != '') {
                    var colHeaderList = []
                    colHeaderList = $("#handson" + potindex + "" + $scope.$index).handsontable("getColHeader");
                    if (colHeaderList != undefined && colHeaderList.length > 0) {
                        colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
                        $("#handson" + potindex + $scope.$index).handsontable("updateSettings", {
                            colHeaders : colHeaderList
                        });
                    }
                }
            }
            $scope.sumofhandson($scope.jvtariff.chargesDetails[$scope.$index].potList, $scope.$index);
        } else {

        }
    });
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }

    $scope.addHandsoncyfoficy = function(data, port, Type, previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        }, true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
        //"nilvalues":''
        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            }, true);
            if (filtereslab != undefined && filtereslab.length != 0) {
                newdate = {
                    "Type" : value + typeval,
                    "M20" : filtereslab[0].M20,
                    "M40" : filtereslab[0].M40,
                    "M45" : filtereslab[0].M45,
                    "D20" : filtereslab[0].D20,
                    "D40" : filtereslab[0].D40,
                    "D45" : filtereslab[0].D45,
                // "nilvalues":filtereslab[0].nilvalues
                }
            }

        }
        list.push(newdate);

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        return list;
    }
    $scope.addHandsonchange = function(data, port, Type, previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        }, true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
        //"nilvalues":''
        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            }, true);
            if (filtereslab != undefined && filtereslab.length != 0) {
                newdate = {
                    "Type" : value + typeval,
                    "M20" : filtereslab[0].M20,
                    "M40" : filtereslab[0].M40,
                    "M45" : filtereslab[0].M45,
                    "D20" : filtereslab[0].D20,
                    "D40" : filtereslab[0].D40,
                    "D45" : filtereslab[0].D45,
                //  "nilvalues":filtereslab[0].nilvalues
                }
            }

        }

        if (Type == 'Loading') {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge') {
            list.push(newdate);
        }

        return list;
    }

    $scope.checkdataexist = function(port, value) {

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        }, true);

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }

});
app.controller('transJvtablepotCtrl', function($scope, $http, $filter, logger) {

    $scope.$watch('jvtariff.chargesDetails[trIndex].potList[portIndex].pot', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pol = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].pol;
            var fpod = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].fpod;
            if (newValue != 'AEJE1' && newValue != 'AEJE2' && newValue != 'AEJE3') {
                if (pol != null && pol != '' && pol != undefined && pol != '') {
                    if (pol == newValue) {
                        $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }

                if (fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                    if (fpod == newValue) {
                        $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                        logger.logError("Please select different POL ,POT and FPOD");
                        return false;
                    }
                }
                angular.forEach($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {
                    if (idx != $scope.$index) {
                        if (potList.pot != null && potList.pot != '' && potList.pot != undefined && potList.pot != '') {
                            if (potList.pot == newValue) {
                                $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[$scope.$index].pot = '';
                                logger.logError("Please select different POL ,POT and FPOD");
                                return false;
                            }
                        }
                    }

                });
            }
            var handsonjson = {};

            var potindex = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList.length;
            handsonjson['handson0' + $scope.$parent.$parent.$index] = $("#handson0" + $scope.$parent.$parent.$index).handsontable("getData");
            $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol));
            angular.forEach($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                var idxs = idx + 1
                handsonjson['handson' + idxs + $scope.$parent.$parent.$index] = $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getData");
                $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot));

            });

            var polength = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList.length - 1;
            var length = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList.length;
            if ($scope.companydetails.text != 'C0001' || $scope.companydetails.text == 'C0001') {

                angular.forEach($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    if (potList.pot != '') {

                        if (!$scope.portCheck($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot, $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot)) {
                            $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot = '';
                            return false;
                        }

                        if (idx == 0) {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                        } else {
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idx - 1].pot, "Loading", handsonjson['handson' + idx + $scope.$parent.$parent.$index]));
                            $("#handson" + idx + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + idx + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Discharge", handsonjson['handson' + idx + $scope.$parent.$parent.$index]));

                        }

                        if (idx == polength) {

                            var incre = idx + 1;
                            $("#handson" + incre + $scope.$parent.$parent.$index).handsontable("loadData", $scope.addHandsonchange($("#handson" + incre + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot, "Loading", handsonjson['handson' + incre + $scope.$parent.$parent.$index]));
                        }
                    }

                });

            } else {
                $("#handson0" + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson0" + $scope.$parent.$parent.$index).handsontable("getData"), pol));
                angular.forEach($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {

                    var idxs = idx + 1

                    $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("loadData", $scope.removeHandsonchange($("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getData"), potList.pot));

                });
            }

            angular.forEach($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, function(potList, idx) {
                if (potList.pot != '') {
                    var index = $scope.$parent.$parent.$index;
                    var len = $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList.length;

                    var idxs = idx + 1;

                    if (idx == len - 1 && fpod != null && fpod != '' && fpod != undefined && fpod != '') {
                        var colHeaderList = []
                        colHeaderList = $("#handson" + len + $scope.$parent.$parent.$index).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[len - 1].pot + '-' + fpod + ")";
                            $("#handson" + len + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    } else if (idx != len - 1) {
                        var idxs = idx + 1;
                        var colHeaderList = []
                        colHeaderList = $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("getColHeader");
                        if (colHeaderList != undefined && colHeaderList.length > 0) {
                            colHeaderList[0] = "TYPE OF CHARGES (" + $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idx].pot + '-' + $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[idxs].pot + ")";
                            $("#handson" + idxs + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                                colHeaders : colHeaderList
                            });
                        }
                    }

                }
            });

            var colHeaderList = []
            colHeaderList = $("#handson0" + $scope.$parent.$parent.$index).handsontable("getColHeader");
            if (colHeaderList != undefined && colHeaderList.length > 0) {
                colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + $scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList[0].pot + ")";
                $("#handson0" + $scope.$parent.$parent.$index).handsontable("updateSettings", {
                    colHeaders : colHeaderList
                });
            }
            $scope.sumofhandson($scope.jvtariff.chargesDetails[$scope.$parent.$parent.$index].potList, $scope.$parent.$parent.$index);

        } else {
        }
    });

    $scope.checkdataexist = function(port, value) {

        var filtereThc = $filter('filter')($scope.accountheadData, {
            text : value
        }, true);

        if (filtereThc == undefined || filtereThc.length == 0) {
            return false;
        } else {
            return true;
        }

    }
    $scope.removeHandsonchange = function(data, port) {
        var list = [];
        angular.forEach(data, function(row, index) {
            if (row.Type != null) {
                if (row.Type.indexOf("T/S THC ") == -1) {
                    list.push(row);
                }
            } else {
                list.push(row);
            }

        });
        return list;
    }
    $scope.addHandsonchange = function(data, port, Type, previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        }, true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
        //   "nilvalues":'',

        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            }, true);
            if (filtereslab != undefined && filtereslab.length != 0) {
                newdate = {
                    "Type" : value + typeval,
                    "M20" : filtereslab[0].M20,
                    "M40" : filtereslab[0].M40,
                    "M45" : filtereslab[0].M45,
                    "D20" : filtereslab[0].D20,
                    "D40" : filtereslab[0].D40,
                    "D45" : filtereslab[0].D45,
                // "nilvalues":filtereslab[0].nilvalues
                }
            }

        }
        if (Type == 'Loading') {
            list.push(newdate);
        }

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        if (Type == 'Discharge') {
            list.push(newdate);
        }

        return list;
    }

    $scope.addHandsoncyfoficy = function(data, port, Type, previousdata) {

        var filtereslab = $filter('filter')($scope.portList, {
            portCode : port
        }, true);

        var value = "T/S THC " + filtereslab[0].portDesc;
        var exist = false;
        var list = [];
        var typeval
        if (Type != undefined && Type != "" && Type != null && Type != "null") {
            typeval = "-" + Type.toUpperCase();
        }
        var newdate = {
            "Type" : value + typeval,
            "M20" : 0.00,
            "M40" : 0.00,
            "M45" : 0.00,
            "D20" : 0.00,
            "D40" : 0.00,
            "D45" : 0.00,
        // "nilvalues":''
        }
        if (previousdata != undefined && previousdata != "" && previousdata != null && previousdata != "null") {
            var filtereslab = $filter('filter')(previousdata, {
                Type : value + typeval
            }, true);
            if (filtereslab != undefined && filtereslab.length != 0) {
                newdate = {
                    "Type" : value + typeval,
                    "M20" : filtereslab[0].M20,
                    "M40" : filtereslab[0].M40,
                    "M45" : filtereslab[0].M45,
                    "D20" : filtereslab[0].D20,
                    "D40" : filtereslab[0].D40,
                    "D45" : filtereslab[0].D45,
                // "nilvalues":filtereslab[0].nilvalues
                }
            }

        }
        list.push(newdate);

        angular.forEach(data, function(row, index) {
            if (row.Type != null && row.Type != "null" && row.Type != "" && row.Type != undefined) {
                //    if (row.Type.indexOf("T/S THC") == -1) {
                list.push(row);
                //  }
            }

        });

        return list;
    }
    $scope.potportCheck = function(port, object) {
        if (port != '' && port != null && port != "null") {
            var filtereslab = $filter('filter')($scope.portpotList, {
                portCode : port
            }, true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }
        }
        return true;
    }

    $scope.portCheck = function(port, object) {

        if (port != '' && port != null && port != "null") {

            var filtereslab = $filter('filter')($scope.portList, {
                portCode : port
            }, true);
            var value = "T/S THC " + filtereslab[0].portDesc;

            var result = $scope.checkdataexist(port, value);
            if (!result) {
                object = "";

                logger.logError("Please Add Account for" + value);
                return false;

            }

        }
        return true;
    }
    $scope.sumofhandson = function(potList, index) {
        var griddata = [];
        var resultdata = [];
        var first = [];
        griddata = $('#handson0' + '' + index).handsontable('getData');
        resultdata = angular.copy(griddata);
        $scope.redata = [];
        /*   for ( var key in resultdata) {

               if (resultdata[key] != undefined && resultdata[key].Type !=null) {
                   first[resultdata[key].Type] = resultdata[key];                
                  

               }
               if (resultdata[key].Type == null) {
                   resultdata.splice(key, 1);
               }

           }*/

        angular.forEach(resultdata, function(bean, key) {
            if (resultdata[key] != undefined) {
                first[resultdata[key].Type] = resultdata[key];

            }
            if (resultdata[key].Type == null) {
                resultdata.splice(key, 1);
            }
        });

        angular.forEach(potList, function(potList, sindx) {
            var secdata = [];
            var temp = [];
            var indx = sindx + 1;

            secdata = angular.copy($('#handson' + indx + '' + index).handsontable('getData'));
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null)
                    temp[secdata[key].Type] = secdata[key];

            }

            for ( var key in resultdata) {
                if (resultdata[key] != undefined)
                    var value = temp[resultdata[key].Type];

                if (value != undefined) {
                    resultdata[key].M20 = (isNaN(temp[resultdata[key].Type].M20) ? 0 : temp[resultdata[key].Type].M20) + (isNaN(resultdata[key].M20) ? 0 : resultdata[key].M20);
                    resultdata[key].M40 = (isNaN(temp[resultdata[key].Type].M40) ? 0 : temp[resultdata[key].Type].M40) + (isNaN(resultdata[key].M40) ? 0 : resultdata[key].M40);
                    resultdata[key].M45 = (isNaN(temp[resultdata[key].Type].M45) ? 0 : temp[resultdata[key].Type].M45) + (isNaN(resultdata[key].M45) ? 0 : resultdata[key].M45);
                    resultdata[key].D20 = (isNaN(temp[resultdata[key].Type].D20) ? 0 : temp[resultdata[key].Type].D20) + (isNaN(resultdata[key].D20) ? 0 : resultdata[key].D20);
                    resultdata[key].D40 = (isNaN(temp[resultdata[key].Type].D40) ? 0 : temp[resultdata[key].Type].D40) + (isNaN(resultdata[key].D40) ? 0 : resultdata[key].D40);
                    resultdata[key].D45 = (isNaN(temp[resultdata[key].Type].D45) ? 0 : temp[resultdata[key].Type].D45) + (isNaN(resultdata[key].D45) ? 0 : resultdata[key].D45);
                    resultdata[key].R20 = (isNaN(temp[resultdata[key].Type].R20) ? 0 : temp[resultdata[key].Type].R20) + (isNaN(resultdata[key].R20) ? 0 : resultdata[key].R20);
                    resultdata[key].R40 = (isNaN(temp[resultdata[key].Type].R40) ? 0 : temp[resultdata[key].Type].R40) + (isNaN(resultdata[key].R40) ? 0 : resultdata[key].R40);
                    // resultdata[key].nilvalues =  (temp[resultdata[key].Type].nilvalues!='NIL' ? '' : temp[resultdata[key].Type].nilvalues) + (resultdata[key].nilvalues!='NIL' ? 0 : resultdata[key].nilvalues);

                    // resultdata[key].nilvalues= (resultdata[key].nilvalues!=undefined && resultdata[key].nilvalues.indexOf('NIL')==-1?''+(temp[resultdata[key].Type].nilvalues!='NIL'?'':temp[resultdata[key].Type].nilvalues):resultdata[key].nilvalues);
                }

            }
            for ( var key in secdata) {
                if (secdata[key] != undefined && secdata[key].Type != null) {
                    temp[secdata[key].Type] = secdata[key];
                    var value = first[secdata[key].Type];
                    if (value == undefined)
                        resultdata.push(secdata[key]);

                }

            }

        });
        var fullData = [];
        angular.forEach(resultdata, function(frtlist, fidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }
            angular.forEach(resultdata, function(seclist, sidx) {
                var type1 = [];
                type1[0] = seclist.Type;
                if (seclist.Type != null && seclist.Type.indexOf("-") != -1) {
                    type1 = seclist.Type.split("-");
                }

                if (sidx != fidx && type[0] == type1[0]) {
                    var M20 = (isNaN(frtlist.M20) ? 0 : frtlist.M20) + (isNaN(seclist.M20) ? 0 : seclist.M20);
                    var M40 = (isNaN(frtlist.M40) ? 0 : frtlist.M40) + (isNaN(seclist.M40) ? 0 : seclist.M40);
                    var M45 = (isNaN(frtlist.M45) ? 0 : frtlist.M45) + (isNaN(seclist.M45) ? 0 : seclist.M45);
                    var D20 = (isNaN(frtlist.D20) ? 0 : frtlist.D20) + (isNaN(seclist.D20) ? 0 : seclist.D20);
                    var D40 = (isNaN(frtlist.D40) ? 0 : frtlist.D40) + (isNaN(seclist.D40) ? 0 : seclist.D40);
                    var D45 = (isNaN(frtlist.D45) ? 0 : frtlist.D45) + (isNaN(seclist.D45) ? 0 : seclist.D45);
                    //var nilvalues =  (frtlist.nilvalues!='NIL' ? '' : frtlist.nilvalues) + (seclist.nilvalues!='NIL' ? 0 : seclist.nilvalues);

                    //  var nilvalues = (frtlist.nilvalues!=undefined && frtlist.nilvalues.indexOf('NIL')==-1?''+(seclist.nilvalues!='NIL'?'':seclist.nilvalues):frtlist.nilvalues);

                    var data = {};
                    data = {
                        Type : type1[0],
                        M20 : M20,
                        M40 : M40,
                        M45 : M45,
                        D20 : D20,
                        D40 : D40,
                        D45 : D45,
                    // nilvalues:nilvalues
                    }

                    var filtereslab = $filter('filter')(fullData, {
                        Type : type1[0]
                    }, true);
                    if (filtereslab == undefined || filtereslab.length == 0) {
                        fullData.push(data);
                    }

                }
            })
        })

        angular.forEach(resultdata, function(frtlist, sidx) {
            var type = [];
            type[0] = frtlist.Type;
            if (frtlist.Type != null && frtlist.Type.indexOf("-") != -1) {
                type = frtlist.Type.split("-");
            }

            var filtereslab = $filter('filter')(fullData, {
                Type : type[0]
            }, true);
            var data = {
                Type : type[0],
                M20 : M20,
                M40 : M40,
                M45 : M45,
                D20 : D20,
                D40 : D40,
                D45 : D45,
            //    nilvalues:''
            }
            if (filtereslab == undefined || filtereslab.length == 0) {
                fullData.push(frtlist);
            }

        });

        var M20 = 0.0, M40 = 0.0, M45 = 0.0, D20 = 0.0, D40 = 0.0, D45 = 0.0, R20 = 0.0, R40 = 0.0, OOG20 = 0.0, OOG40 = 0.0, RI20 = 0.0, RI40 = 0.0, nilvalues = '';
        var RM20 = 0.0, RM40 = 0.0, RM45 = 0.0, RD20 = 0.0, RD40 = 0.0, RD45 = 0.0, RR20 = 0.0, RR40 = 0.0, ROOG20 = 0.0, ROOG40 = 0.0, RRI20 = 0.0, RRI40 = 0.0, Rnilvalues = '';
        var IMCM20 = 0.0, IMCM40 = 0.0, IMCM45 = 0.0, IMCD20 = 0.0, IMCD40 = 0.0, IMCD45 = 0.0, IMCR20 = 0.0, IMCR40 = 0.0, IMCOOG20 = 0.0, IMCOOG40 = 0.0, IMCRI20 = 0.0, IMCRI40 = 0.0, IMCRInilvalues = '';
        var OFM20 = 0.0, OFM40 = 0.0, OFM45 = 0.0, OFD20 = 0.0, OFD40 = 0.0, OFD45 = 0.0, OFR20 = 0.0, OFR40 = 0.0, OFOOG20 = 0.0, OFOOG40 = 0.0, OFRI20 = 0.0, OFRI40 = 0.0, OFnilvalues = '';
        var THCM20 = 0.0, THCM40 = 0.0, THCM45 = 0.0, THCD45 = 0.0, THCD40 = 0.0, THCD20 = 0.0, THCnilvalues = '';
        angular.forEach(resultdata, function(list, indx) {

            M20 = M20 + (isNaN(list.M20) ? 0 : list.M20);
            M40 = M40 + (isNaN(list.M40) ? 0 : list.M40);
            M45 = M45 + (isNaN(list.M45) ? 0 : list.M45);
            D20 = D20 + (isNaN(list.D20) ? 0 : list.D20);
            D40 = D40 + (isNaN(list.D40) ? 0 : list.D40);
            D45 = D45 + (isNaN(list.D45) ? 0 : list.D45);
            //  nilvalues =nilvalues+(list.nilvalues!='NIL'?'':list.nilvalues);
            if (list.Type != null && list.Type != undefined) {
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('IMCO') == -1 && list.Type.indexOf('OOG') == -1) {

                    RM20 = RM20 + (isNaN(list.M20) ? 0 : list.M20);
                    RM40 = RM40 + (isNaN(list.M40) ? 0 : list.M40);
                    RM45 = RM45 + (isNaN(list.M45) ? 0 : list.M45);
                    RD20 = RD20 + (isNaN(list.D20) ? 0 : list.D20);
                    RD40 = RD40 + (isNaN(list.D40) ? 0 : list.D40);
                    RD45 = RD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //  Rnilvalues=(Rnilvalues!=undefined && Rnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('FLEXI') == -1 && list.Type.indexOf('REEFER') == -1) {

                    IMCM20 = IMCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    IMCM40 = IMCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    IMCM45 = IMCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    IMCD20 = IMCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    IMCD40 = IMCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    IMCD45 = IMCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    // IMCRInilvalues=(IMCRInilvalues!=undefined && IMCRInilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }

                if (list.Type == 'OF' || list.Type.indexOf('T/S THC') != -1) {

                    OFM20 = OFM20 + (isNaN(list.M20) ? 0 : list.M20);
                    OFM40 = OFM40 + (isNaN(list.M40) ? 0 : list.M40);
                    OFM45 = OFM45 + (isNaN(list.M45) ? 0 : list.M45);
                    OFD20 = OFD20 + (isNaN(list.D20) ? 0 : list.D20);
                    OFD40 = OFD40 + (isNaN(list.D40) ? 0 : list.D40);
                    OFD45 = OFD45 + (isNaN(list.D45) ? 0 : list.D45);
                    // OFnilvalues=(OFnilvalues!=undefined && OFnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL');

                }
                if (list.Type.indexOf('T/S THC') != -1) {

                    THCM20 = THCM20 + (isNaN(list.M20) ? 0 : list.M20);
                    THCM40 = THCM40 + (isNaN(list.M40) ? 0 : list.M40);
                    THCM45 = THCM45 + (isNaN(list.M45) ? 0 : list.M45);
                    THCD20 = THCD20 + (isNaN(list.D20) ? 0 : list.D20);
                    THCD40 = THCD40 + (isNaN(list.D40) ? 0 : list.D40);
                    THCD45 = THCD45 + (isNaN(list.D45) ? 0 : list.D45);
                    //  THCnilvalues=(THCnilvalues!=undefined && THCnilvalues.indexOf('NIL')==-1?''+(list.nilvalues!='NIL'?'':list.nilvalues):'NIL'); 

                }
            }
        });

        angular.forEach(resultdata, function(frtlist, fidx) {
            var exist = true;

            angular.forEach(fullData, function(full, idx) {

                if (frtlist.Type != null && frtlist.Type.indexOf(full.Type) != -1) {
                    exist = false;
                }

            });
            if (exist) {
                fullData.push(frtlist);
            }
        });

        fullData.push({
            "Type" : 'TOTAL T/S THC',
            "M20" : THCM20,
            "M40" : THCM40,
            "M45" : THCM45,
            "D20" : THCD20,
            "D40" : THCD40,
            "D45" : THCD45,
        //   "nilvalues":THCnilvalues

        })
        fullData.push({
            "Type" : 'TOTAL OF AND TRANSHIPMENT THC',
            "M20" : OFM20,
            "M40" : OFM40,
            "M45" : OFM45,
            "D20" : OFD20,
            "D40" : OFD40,
            "D45" : OFD45,
        //   "nilvalues":OFnilvalues
        })
        angular.forEach(fullData, function(data, sidx) {
            data.nilvalues = '';
        })
        $("#handsonresult" + index).handsontable("loadData", fullData);

        $("#handsonresult" + index).handsontable("updateSettings", {
            cells : function(row, col, prop) {
                var cellProperties = {};
                cellProperties.readOnly = true;

                return cellProperties;
            }
        });

    }

});