app.controller('jvtariffBulkModificationList', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {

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
    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#pol").multiselect({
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

        $http.post('app/jvTariff/select', $scope.jvtariff).success(function(datas) {
            debugger;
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
        var validtildate = false;
        var validtildateboth = false;
        var validtildatenewchk = false;
        var quotation = "";
        if (obj.length > 0) {
            angular.forEach(obj, function(row, idx) {
                var fromDate = row.validFrom;
                var toDate = row.endDate;
                var from = fromDate.split("/");
                var to = toDate.split("/");
                toDate = new Date(to[2], to[1] - 1, to[0]);
                fromDate = new Date(from[2], from[1] - 1, from[0]);
                
                
                var validTo = row.validTo;
                var toDateChk = row.endDate;
                var Todt = validTo.split("/");
                var toDat = toDateChk.split("/");
                toDateChk = new Date(toDat[2], toDat[1] - 1, toDat[0]);
                validTo = new Date(Todt[2], Todt[1] - 1, Todt[0]);
                
                if(toDateChk < validTo && toDate < fromDate){
                    validtildateboth = true;
                    quotation = row.jvTariffNo;
               }
                else if (toDateChk < validTo) {
                    validtildatenewchk = true;
                    quotation = row.jvTariffNo;
                }
                else if (toDate < fromDate) {
                    validtildate = true;
                    quotation = row.jvTariffNo;
                }

            });

            
            if(validtildateboth){
                logger.logError(" New Valid Till Date is less than the Valid From date and current Valid Till date");
            }
            else if(validtildatenewchk){
                logger.logError(" New Valid Till Date is less than the current Valid Till date"); 
            }
            else if (validtildate) {
                logger.logError(" Valid Till Date is less than the Valid From date");
            } else {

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

            }
        } else {
            logger.logError("Please select atleast one JV Tariff");
        }

    }

});

app.controller('jvtariffList', function($scope, $localStorage, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
    $scope.rowCollection = [];
    $scope.jvtariff = {
        customer : '',
        category : '',
        pol : '',
        pod : '',
        validFrom : '',
        validTo : '',
        active:'Y',
        poliso : '',
        podiso : '',
        sSector : '',
        attachedfile : '',

        jvType : '',
        rateType : '',
    }
    $scope.mloList = [];
    $scope.custCategoryList = [];
    $scope.portList = [];
    $scope.rateTypeList = [];
    
    $scope.getRateType = function() {
        var data = {};
        data["id"] = "Tender";
        data["text"] = "Tender";
        $scope.rateTypeList.push(data);

        data = {};
        data["id"] = "Special";
        data["text"] = "Special";
        $scope.rateTypeList.push(data);

        data = {};
        data["id"] = "oneOff";
        data["text"] = "OneOff";
        $scope.rateTypeList.push(data);

        data = {};
        data["id"] = "General";
        data["text"] = "General";
        $scope.rateTypeList.push(data);
       /* data = {};
        data["id"] = "TBL BAH";
        data["text"] = "TBL BAH";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSWK";
        data["text"] = "TBL KWSWK";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSAA";
        data["text"] = "TBL KWSAA";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL UQR";
        data["text"] = "TBL UQR";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL MUN / NHS – HAMAD";
        data["text"] = "TBL MUN / NHS – HAMAD";
        $scope.tblspecialList.push(data);*/

    }
    $scope.getRateType();
    
    $scope.verifiedRow =function(){
        logger.logError('JV Tariff already verified');
    }
    
    $http.post('app/dashboard/getUserObj').success(function(datas) { 
        $scope.userDetails=datas;
    }).error(function(datas) {
    });
    
    $scope.verifyRow = function(flag,quotationNo,objTranslationItem) {
        $scope.quotationNo = quotationNo;
        ngDialog.openConfirm({
            template :

            ' <div class="modal-header">CONFIRMATION</div> ' + '  <div class="row"> ' + '  <div class="col-lg-12"> ' + '   <div class="col-lg-12">   Do you want to verify the JV Tariff?    </div> ' + '   </div>  ' + '  </div> ' + '  <div class="modal-footer">' +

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
            url : 'app/jvTariff/jvtariffno',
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
        $scope.rowCollection = [];
        $http.post('app/jvTariff/search', $scope.jvtariff).success(function(datas) {
            $scope.rowCollection = datas.lJvTariffBean;
        }).error(function(data) {

        });

    }

    $scope.bulkModification = function() {
        $location.path("/jvtariff/bulkmodify");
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
        $scope.filename = "JvTariffRates" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

        $scope.jvtariff.filename = "JvTariffRates" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

        $http.post('app/jvTariff/excelexport', $scope.jvtariff).success(function(data) {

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
    
    $scope.onValidTodayRates = function() {

        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();        
        $scope.jvtariff.downloadOption="ValidToday";
        $scope.jvtariff.validFrom = $('#validFrom').val();
        $scope.jvtariff.validTo = $('#validTo').val();
        $scope.filename = "JvTariffValidToday" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xlsx";

        $scope.jvtariff.filename = "JvTariffValidToday" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;
        $scope.jvtariff.active = $scope.jvtariff.active;

        $http.post('app/jvTariff/excelexport', $scope.jvtariff).success(function(data) {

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
        var url = 'app/jvTariff/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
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

    $rootScope.uploadbulkJvTariffFile = function(element) {
        $scope.excelfile = element.files[0];
        console.log($scope.excelfile);
    }
    $rootScope.uploadBulkJvTariffFileUpload = function() {
        ngDialog.close();
        var excelfile = $scope.excelfile;
        var fileExtension = excelfile.name;
        var fName = [];
        fName = fileExtension.split(".");
        for (var i = 0; i < fName.length; i++) {
            if (fName[i] == "xls" || fName[i] == "XLS" || fName[i] == "xlsx" || fName[i] == "XLSX") {
                var frmData = new FormData();
                frmData.append("file", excelfile);
                $.ajax({
                    type : "POST",
                    url : "app/jvTariff/bulkuploadfile",
                    data : frmData,
                    contentType : false,
                    processData : false,
                    success : function(result) {
                        $("#tbResultExport").bind('click', function() {

                        });
                        $('#tbResultExport').simulateClick('click');

                        if (result.success) {
                            logger.logSuccess(result.message);
                            $scope.getTranslationList();
                        } else {
                            logger.logError(result.message);
                        }

                    }

                });
            }

        }
    }
    $rootScope.closeThisDialog = function() {
        ngDialog.close();
    };
    $scope.downloadbulkFile = function() {
        $("#tbbulkExport").bind('click', function() {
            // alert('clicked');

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

    $scope.fileUpload = function() {
        var isOpenModal = true;

        if (isOpenModal) {
            ngDialog.close();
            ngDialog.open({
                template : 'jvtariffbulkfileupload',
                scope : $scope
            });
        }
    }
    $scope.editRow = function(jvtariffNo, index) {

        $scope.jvtariff.validTo = $filter('date')($scope.jvtariff.validTo, 'dd/MM/yyyy');
        $scope.jvtariff.validFrom = $filter('date')($scope.jvtariff.validFrom, 'dd/MM/yyyy');

        var localObj = {
            "customer" : $scope.jvtariff.customer,
            "category" : $scope.jvtariff.category,
            "pol" : $scope.jvtariff.pol,
            "pod" : $scope.jvtariff.pod,
            "validFrom" : $scope.jvtariff.validFrom,
            "validTo" : $scope.jvtariff.validTo,
            "sSector" : $scope.jvtariff.sSector,
            "jvType" : $scope.jvtariff.jvType
        };
        var obj = {};
        obj[jvtariffNo] = localObj;
        $scope.$storage = $localStorage;
        if ($scope.$storage[jvtariffNo] != undefined) {
            delete $scope.$storage[jvtariffNo];
        }
        $scope.$storage = $localStorage.$default(obj);

        $location.path("/jvtariff/edit/" + jvtariffNo);
    }

    $scope.view = function(jvtariffNo, index) {

        $scope.jvtariff.validTo = $filter('date')($scope.jvtariff.validTo, 'dd/MM/yyyy');
        $scope.jvtariff.validFrom = $filter('date')($scope.jvtariff.validFrom, 'dd/MM/yyyy');

        var localObj = {
            "customer" : $scope.jvtariff.customer,
            "category" : $scope.jvtariff.category,
            "pol" : $scope.jvtariff.pol,
            "pod" : $scope.jvtariff.pod,
            "validFrom" : $scope.jvtariff.validFrom,
            "validTo" : $scope.jvtariff.validTo,
            "sSector" : $scope.jvtariff.sSector,
            "jvType" : $scope.jvtariff.jvType
        };
        var obj = {};
        obj[jvtariffNo] = localObj;
        $scope.$storage = $localStorage;
        if ($scope.$storage[jvtariffNo] != undefined) {
            delete $scope.$storage[jvtariffNo];
        }
        $scope.$storage = $localStorage.$default(obj);

        $location.path("/jvtariff/view/" + jvtariffNo);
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
        }else if (obj == 'RATETYPE') {
            $scope.jvtariff.rateType = '';
            $('#ratetype_id .selectivityId').click();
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
            sSector : '',
            jvType : ''
        }
        $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
    }

    $scope.addData = function() {

        $location.path("/jvtariff/add");
    }

    var jvTariff1 = $location.search().jvTariff;
    function setVCalue() {
        if (jvTariff1 != undefined) {
            $location.search('jvTariff', null);
            var searchObj = angular.fromJson($localStorage);
            var assignSearch = searchObj[jvTariff1];
            $scope.jvtariff1 = angular.copy($scope.jvtariff);
            if (assignSearch != undefined && assignSearch != 'undefined') {
                if (assignSearch.pol != 'undefined' && assignSearch.pol != '') {
                    $("#pol_id .selectivity-single-select-input").val(assignSearch.pol);

                    $scope.jvtariff.pol = assignSearch.pol;
                    $scope.jvtariff1.pol = assignSearch.pol;

                }
                if (assignSearch.pod != undefined && assignSearch.pod != '') {
                    $("#pod_id .selectivity-single-select-input").val(assignSearch.pod);
                    $scope.jvtariff.pod = assignSearch.pod;
                    $scope.jvtariff1.pod = assignSearch.pod;
                }
                if (assignSearch.podiso != undefined && assignSearch.podiso != '') {
                    $("#pod_id .selectivity-single-select-input").val(assignSearch.podiso);
                    $scope.jvtariff.podiso = assignSearch.podiso;
                    $scope.jvtariff1.podiso = assignSearch.podiso;
                }
                if (assignSearch.validFrom != undefined && assignSearch.validFrom != '') {
                    $("#validFrom").val(assignSearch.validFrom);
                    $scope.jvtariff.validFrom = assignSearch.validFrom;
                    $scope.jvtariff1.validFrom = assignSearch.validFrom;
                }
                if (assignSearch.sSector != undefined && assignSearch.sSector != '') {
                    $("#sector_id .selectivity-single-select-input").val(assignSearch.sSector);
                    $scope.jvtariff.sSector = assignSearch.sSector;
                    $scope.jvtariff1.sSector = assignSearch.sSector;
                }
                if (assignSearch.jvType != undefined && assignSearch.jvType != '') {
                    $("#jvtype_id .selectivity-single-select-input").val(assignSearch.jvType);
                    $scope.jvtariff.jvType = assignSearch.jvType;
                    $scope.jvtariff1.jvType = assignSearch.jvType;
                }

                if (assignSearch.validTo != undefined && assignSearch.validTo != '') {
                    $("#validTo").val(assignSearch.validTo);
                    $scope.jvtariff.validTo = assignSearch.validTo;
                    $scope.jvtariff1.validTo = assignSearch.validTo;
                }
                if (assignSearch.customer != undefined && assignSearch.customer != '') {
                    $("#customer_id .selectivity-single-select-input").val(assignSearch.customer);

                    $scope.jvtariff1.customer = assignSearch.customer;
                    $scope.jvtariff.customer = assignSearch.customer;
                }
                if (assignSearch.category != undefined && assignSearch.category != '') {
                    $("#category .selectivity-single-select-input").val(assignSearch.category);

                    $scope.jvtariff1.category = assignSearch.category;
                    $scope.jvtariff.category = assignSearch.category;
                }

            } else {
                $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
            }

        } else {
            $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);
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

    $scope.$watch('mloList', function(newValue, oldValue) {
        setVCalue();
        if (newValue != undefined && newValue != '' && jvTariff1 != undefined) {

            $scope.submit();

            // $scope.quotation = angular.copy($scope.quotation1);
        } else {

        }
    });

    $scope.deleteRow = function(jvTariffNo, index) {

        ngDialog.openConfirm().then(function() {
            var myURL = 'app/jvTariff/deleteJvTariff';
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

app.controller('jvtariffView', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    var jvTariffNo = $stateParams.jvTariffNo;

    $scope.ljvTariffobj = [];
    $http.post('app/jvTariff/jvtariffDetails', jvTariffNo).success(function(data) {
        console.log(data);
        $scope.ljvTariffobj = data.lJvTariffBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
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
    $scope.cancel = function() {
        $location.path("/jvtariff/list").search({
            'jvTariff' : jvTariffNo
        });

    };
    $scope.print = function() {
        var url = 'app/jvTariff/print?jvTariffNo=' + jvTariffNo;
        var wnd = window.open(url, 'Simatech', 'height=700,width=800,toolbar=no,scrollbars=yes,fullscreen=no,status=yes,menubar=no,location=no,directories=no,resizable=yes');
        wnd.print();
    }

    $scope.saveAs = function() {
        $location.path("/jvtariff/copy/" + jvTariffNo);

    };

});
app.controller('jvtariffCopy', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {

    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    var jvTariffNo = $stateParams.jvTariffNo;
    $scope.id = $stateParams.jvTariffNo;
    $scope.jvPartnerList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.sectorList = [];
    $scope.jvTypeList = [];
    $scope.customerList = [];
    $scope.slotList = [];
    $scope.subSlotList = [];
    $("#sector").multiselect({
        maxHeight : 400,
        includeSelectAllOption : true,
        selectAllText : 'Select All',
        enableFiltering : true,
        enableCaseInsensitiveFiltering : true,
        filterPlaceholder : 'Search',
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $scope.category = false;
    $scope.tblspecialList = [];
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

        data = {};
        data["id"] = "TBL BAH";
        data["text"] = "TBL BAH";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSWK";
        data["text"] = "TBL KWSWK";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSAA";
        data["text"] = "TBL KWSAA";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL UQR";
        data["text"] = "TBL UQR";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL MUN / NHS – HAMAD";
        data["text"] = "TBL MUN / NHS – HAMAD";
        $scope.tblspecialList.push(data);

    }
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
            files : [],
            selectedCustomer : [],
            selectedCustomerCategory : [],
            charges : [ {
                chargesDetails : [ {
                    sector : '',
                    slot : '',
                    pol : '',
                    pod : '',
                    subValidFrom : '',
                    subValidTo : '',
                    portList : [],
                    remarks : '',
                    tbltariff : false,
                    tblspecial : '',
                    tbldisable : false,
                    subslot : ''
                } ]
            } ],

        };

        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;

            $timeout(function() { // You might need this timeout to be sure
                                    // its run after DOM render.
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

            $timeout(function() { // You might need this timeout to be sure
                                    // its run after DOM render.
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

            // $("button#multiselect-button").attr('class','width_100');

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

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $("#sector0").multiselect({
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
                $('#sector0').multiselect('deselectAll', false);
                $('#sector0').multiselect('updateButtonText');
                $("#sector0").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });

        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

        }).error(function(data) {

        });
        $http.get('app/jvTariff/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(0, 'handson', $scope.surchargesData);
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('');
                    }

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('');
                    }

                });
            }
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
            charges : [],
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
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            $http.get('app/commonUtility/getCustomerList').success(function(datas) {
                $scope.customerList = datas;
                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);
                    $http.get('transbooking/request/slot').success(function(datas) {
                        $scope.slotList = datas.slotList;

                        $http.get('app/Quotation/getSlot').success(function(datas) {
                            $scope.subSlotList = datas.lQuotationBean;
                            $http.get('app/jvTariff/getJvPartner').success(function(datas) {
                                $scope.jvPartnerList = datas.lJvTariffBean;

                                $http.get('app/commonUtility/getSector').success(function(datas) {
                                    $scope.sectorList = datas.commonUtilityBean;

                                    $http.post('app/jvTariff/editJvSummary', $scope.id).success(function(datas) {
                                        $scope.jvTariffs = datas.lJvTariffBean[0];

                                        $scope.jvtariff.jvpartner = $scope.jvTariffs.jvpartner;
                                        $scope.jvtariff.jvType = $scope.jvTariffs.jvType;
                                        $scope.jvtariff.vessel = $scope.jvTariffs.vessel;
                                        $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                        // $scope.jvtariff.dataOfIssues =
                                        // $scope.jvTariffs.dataOfIssues;
                                        $scope.jvtariff.customer = $scope.jvTariffs.customer;
                                        $scope.jvtariff.jvCategory = $scope.jvTariffs.customer;
                                        $scope.jvtariff.tbltariff = $scope.jvTariffs.tbltariff;

                                        $scope.jvtariff.charges = [ {
                                            chargesDetails : []
                                        } ];
                                        if ($scope.jvTariffs.vessel != null && $scope.jvTariffs.vessel != undefined && $scope.jvTariffs.vessel != '') {
                                            $http.get('app/commonUtility/voyageList?vesselCode='+$scope.jvTariffs.vessel).success(function(datas) {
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

                                            var slots='';
                                            if (chargesDetail.slot.length > 0) {
                                                slots = chargesDetail.slot[0];
                                            } else {
                                                slots = chargesDetail.slot;
                                            }
                                            var table = {
                                                select : '',
                                                sector : chargesDetail.sector,
                                                slot : slots,
                                                pol : chargesDetail.pol,
                                                pod : chargesDetail.pod,
                                                subValidFrom : chargesDetail.subValidFrom,
                                                subValidTo : chargesDetail.subValidTo,
                                                portList : chargesDetail.portList,
                                                remarks : chargesDetail.remarks,
                                                tbltariff : chargesDetail.tbltariff,
                                                tblspecial : chargesDetail.tblspecial,
                                                tbldisable : chargesDetail.tbltariff,
                                                subslot:chargesDetail.subslot
                                            }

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
                                            var size = [];
                                            $scope.jvtariff.charges[0].chargesDetails.push(table);

                                        });
                                        $http.get('app/jvTariff/handsonData').success(function(datas) {
                                            if (datas.success == true) {
                                                var data = datas.ldata;
                                                $scope.surcharge = data[0].surchargeDefault;
                                                $scope.surchargesData = data[0].surchargeDefault;
                                                $scope.defaultdata = angular.copy($scope.surchargesData);
                                                $scope.getSurchargeNOTDefault = data[0].surcharge;
                                                angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {
                                                    $("#sector" + index).multiselect({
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

                                                  
                                                    $scope.jvTariffs.charges[0].chargesDetails[index].sector = chargesDetail.sector;

                                                    hideActivePapers(index, 'handson', chargesDetail.handson);
                                                    $('#subValidToDate' + index).datetimepicker({
                                                        format : 'DD/MM/YYYY',
                                                        pickTime : false
                                                    })
                                                    $("#subValidToDate" + index).on("dp.change", function(e) {
                                                        var from = $("#subValidfrom" + index).val();
                                                        var date = from.split("/");
                                                        from = new Date(date[2], date[1] - 1, date[0]);
                                                        var to = e.date._d;
                                                        if (to < from) {
                                                            logger.logError("Please Select Valid To greater then  Valid From");
                                                            $("#subValidTo" + index).val('');
                                                        }

                                                    });
                                                    $('#subValidfromDate' + index).datetimepicker({
                                                        format : 'DD/MM/YYYY',
                                                        pickTime : false
                                                    })
                                                    $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                        var to = $("#subValidTo" + index).val();
                                                        var date = to.split("/");
                                                        to = new Date(date[2], date[1] - 1, date[0]);

                                                        var from = e.date._d;
                                                        if (to < from) {
                                                            logger.logError("Please Select Valid From less then  Valid To");
                                                            $("#subValidfrom" + index).val('');
                                                        }

                                                    });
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
        /*
         * $scope.jvtariff.charges[0].chargesDetails[index].sector =
         * $scope.jvtariff.charges[0].chargesDetails[idx].sector;
         * $scope.jvtariff.charges[0].chargesDetails[index].slot =
         * $scope.jvtariff.charges[0].chargesDetails[idx].slot;
         * $scope.jvtariff.charges[0].chargesDetails[index].pol =
         * $scope.jvtariff.charges[0].chargesDetails[idx].pol;
         * $scope.jvtariff.charges[0].chargesDetails[index].pod =
         * $scope.jvtariff.charges[0].chargesDetails[idx].pod;
         * 
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom =
         * $scope.jvtariff.charges[0].chargesDetails[idx].subValidFrom;
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidTo =
         * $scope.jvtariff.charges[0].chargesDetails[idx].subValidTo;
         * 
         * $scope.jvtariff.charges[0].chargesDetails[index].remarks =
         * $scope.jvtariff.charges[0].chargesDetails[idx].remarks;
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom =
         * $("#subValidfrom" + idx).val();
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidTo =
         * $("#subValidTo" + idx).val();
         */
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
            sector : '',
            pol : '',
            pod : '',
            subValidFrom : '',
            subValidTo : '',
            portList : [],
            remarks : '',
            tbltariff : false,
            tblspecial : '',
            tbldisable : false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;

        }).error(function(data) {

        });

        $http.get('app/jvTariff/handsonData').success(function(datas) {
            $("#sector" + ln).multiselect({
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
                $('#sector' + ln).multiselect('deselectAll', false);
                $('#sector' + ln).multiselect('updateButtonText');
                $("#sector" + ln).multiselect('rebuild');

            }, 2, false);
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(ln, 'handson', $scope.surchargesData);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('')
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('')
                    }

                });
            }
        }).error(function(data) {

        });

    }

    $scope.submit = function(jvtariffForm) {
        debugger;

        console.log($scope.jvtariff);
        $scope.jvtariff.selectedCustomerCategory.push({
            "id" : $scope.jvtariff.jvCategory
        });
        $scope.jvtariff.selectedCustomer.push({
            "id" : $scope.jvtariff.customer
        });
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

        angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    subrow.sector.sort();
                    row.sector.sort();
                    var exist = false;
                    angular.forEach(row.sector, function(slotrow, rowslotindex) {
                        angular.forEach(subrow.sector, function(slotsub, subslotindex) {
                            if (slotsub == slotrow) {
                                exist = true;
                            }
                        })
                    });

                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.slot == row.slot && subrow.subslot == row.subslot && exist) {

                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same JV Tariff";
                        invalid = true;
                    }
                }
            });

        });

        if (invalid) {
            logger.logError(msg);
        } else {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidFrom = $('#subValidfrom' + index).val();
                row.subValidTo = $('#subValidTo' + index).val();
                row.subValidTo = $filter('date')(row.subValidTo, 'dd/MM/yyyy');
                row.subValidFrom = $filter('date')(row.subValidFrom, 'dd/MM/yyyy');

            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            var url = '';
            if ($scope.category)
//                url = 'app/jvTariffcategory/saveJvTariff';
//            ---shakthi added - copy fn -- 
            
            $http.post('app/jvTariffcategory/Duplicate', $scope.jvtariff).success(function(duplicatecheck) {
                debugger;
                 if (duplicatecheck.success == true) {
                     url = 'app/jvTariffcategory/saveJvTariff';
                        $http.post(url, $scope.jvtariff).success(function(actuvalsave) {
                         if (actuvalsave.success == true) {
                             debugger;

                             if ($scope.files.length > 0) {
                               angular.forEach($scope.files, function(files, index) {
                                     var frmData = new FormData();
                                     frmData.append("file", files);
                                     frmData.append("quotation", actuvalsave.jvTariffNo);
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
                           
                           logger.logSuccess(actuvalsave.message);
                           $location.path("/jvtariff/view/" + actuvalsave.jvTariffNo);
                  
                          
                         } else {
                             logger.logError(actuvalsave.message);
                         }


                     }).error(function(actuvalsave) {
                         logger.logError("Error Please Try Again");
                     });
                 } else {
                     logger.logError(duplicatecheck.message);
                 }
             }).error(function(duplicatecheck) {
                 logger.logError("Error Please Try Again");
             });
            
            
            
            
               else{
                        debugger;
                        $http.post('app/jvTariff/Duplicate', $scope.jvtariff).success(function(duplicatecheck) {
                           debugger;
                            if (duplicatecheck.success == true) {
                                url = 'app/jvTariff/saveJvTariff';
                                   $http.post(url, $scope.jvtariff).success(function(actuvalsave) {
                                    if (actuvalsave.success == true) {
                                        debugger;
         
                                        if ($scope.files.length > 0) {
                                          angular.forEach($scope.files, function(files, index) {
                                                var frmData = new FormData();
                                                frmData.append("file", files);
                                                frmData.append("quotation", actuvalsave.jvTariffNo);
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
                                      
                                      logger.logSuccess(actuvalsave.message);
                                      $location.path("/jvtariff/view/" + actuvalsave.jvTariffNo);
                             
                                     
                                    } else {
                                        logger.logError(actuvalsave.message);
                                    }


                                }).error(function(actuvalsave) {
                                    logger.logError("Error Please Try Again");
                                });
                            } else {
                                logger.logError(duplicatecheck.message);
                            }
                        }).error(function(duplicatecheck) {
                            logger.logError("Error Please Try Again");
                        });
                    }
//                    url = 'app/jvTariff/saveJvTariff';
//                $http.post(url, $scope.jvtariff).success(function(data) {
//                if (data.success == true) {
//                    if ($scope.files.length > 0) {
//
//                        angular.forEach($scope.files, function(files, index) {
//                            var frmData = new FormData();
//                            frmData.append("file", files);
//                            frmData.append("quotation", data.lJvTariffBean[0].jvTariffNo);
//                            $.ajax({
//                                type : "POST",
//                                url : "app/Quotation/saveuploadfile",
//                                data : frmData,
//                                contentType : false,
//                                processData : false,
//                                success : function(result) {
//                                }
//                            });
//                        });
//
//                    }
//                    logger.logSuccess("Data Saved Successfully");
//                    $location.path("/jvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
//
//                } else {
//                    logger.logError(data.message);
//                }
//
//            }).error(function(data) {
//                logger.logError("Error Please Try Again");
//            });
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

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    subrow.sector.sort();
                    row.sector.sort();
                    var exist = false;
                    angular.forEach(row.sector, function(slotrow, rowslotindex) {
                        angular.forEach(subrow.sector, function(slotsub, subslotindex) {
                            if (slotsub == slotrow) {
                                exist = true;
                            }
                        })
                    });

                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.slot == row.slot && subrow.subslot == row.subslot && exist) {

                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same JV Tariff";
                        invalid = true;
                    }
                }
            });

        });

        if (invalid) {
            logger.logError(msg);
        } else {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidFrom = $('#subValidfrom' + index).val();
                row.subValidTo = $('#subValidTo' + index).val();
                row.subValidTo = $filter('date')(row.subValidTo, 'dd/MM/yyyy');
                row.subValidFrom = $filter('date')(row.subValidFrom, 'dd/MM/yyyy');

            });

            $scope.jvtariff.jvTariffNo = $scope.id;
            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            var url = '';
            if ($scope.category)
                url = 'app/jvTariffcategory/updateJvTariff';
            else
                url = 'app/jvTariff/updateJvTariff';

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
                    $location.path("/jvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.$watch('jvtariff.jvType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'General') {
                $scope.category = true;
                $timeout(function() { // You might need this timeout to be
                                        // sure its run after DOM render.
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
                $timeout(function() { // You might need this timeout to be
                                        // sure its run after DOM render.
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
        $location.path("/jvtariff/list").search({
            'jvTariff' : $stateParams.jvTariffNo
        });

    };
    function hideActivePapers(index, handsontable, data) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 300, 80, 80, 80, 80, 80, 80, 80 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.0",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.0",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : [ "NIL" ],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type') {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim()  == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3]) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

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
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
});

app.controller('jvtariffAdd', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster, $controller) {
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }
    var jvTariffNo = $stateParams.jvTariffNo;
    $scope.id = $stateParams.jvTariffNo;
    $scope.jvPartnerList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.sectorList = [];
    $scope.jvTypeList = [];
    $scope.customerList = [];
    $scope.slotList = [];
    $scope.subSlotList = [];

    $scope.category = false;
    $scope.tblspecialList = [];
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
        data = {};
        data["id"] = "TBL BAH";
        data["text"] = "TBL BAH";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSWK";
        data["text"] = "TBL KWSWK";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL KWSAA";
        data["text"] = "TBL KWSAA";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL UQR";
        data["text"] = "TBL UQR";
        $scope.tblspecialList.push(data);

        data = {};
        data["id"] = "TBL MUN / NHS – HAMAD";
        data["text"] = "TBL MUN / NHS – HAMAD";
        $scope.tblspecialList.push(data);

    }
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
            $scope.files.push($scope.excelfile);
            $scope.jvtariff.files.push({
                filename : $scope.excelfile.name,
                filepath : '',
                quotation : ''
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
            charges : [ {
                chargesDetails : [ {
                    sector : '',
                    slot : '',
                    pol : '',
                    pod : '',
                    subValidFrom : '',
                    subValidTo : '',
                    portList : [],
                    remarks : '',
                    tbltariff : false,
                    tblspecial : '',
                    tbldisable : false,
                    subslot : ''
                } ]
            } ],

        };

        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;

            $timeout(function() { // You might need this timeout to be sure
                                    // its run after DOM render.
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

            $timeout(function() { // You might need this timeout to be sure
                                    // its run after DOM render.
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

            // $("button#multiselect-button").attr('class','width_100');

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

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
            $("#sector0").multiselect({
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
                $('#sector0').multiselect('deselectAll', false);
                $('#sector0').multiselect('updateButtonText');
                $("#sector0").multiselect('rebuild');

            }, 2, false);
        }).error(function(data) {

        });

        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
        }).error(function(datas) {
        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

        }).error(function(data) {

        });
        $http.get('app/Quotation/getSlot').success(function(datas) {
            $scope.subSlotList = datas.lQuotationBean;
        }).error(function(data) {

        });

        $http.get('app/jvTariff/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(0, 'handson', $scope.surchargesData);
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidToDate0").on("dp.change", function(e) {
                    var from = $("#subValidfrom0").val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo0").val('');
                    }

                });
                $('#subValidfromDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidfromDate0").on("dp.change", function(e) {
                    var to = $("#subValidTo0").val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom0").val('');
                    }

                });
            }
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
            charges : [],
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
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            $http.get('app/commonUtility/getCustomerList').success(function(datas) {
                $scope.customerList = datas;
                $http.get('app/TransQuot/getVessel').success(function(datas) {
                    $scope.vesselList = datas;
                    $scope.defaultvesselList = angular.copy($scope.vesselList);
                    $http.get('transbooking/request/slot').success(function(datas) {
                        $scope.slotList = datas.slotList;
                        $http.get('app/Quotation/getSlot').success(function(datas) {
                            $scope.subSlotList = datas.lQuotationBean;

                            $http.get('app/jvTariff/getJvPartner').success(function(datas) {
                                $scope.jvPartnerList = datas.lJvTariffBean;

                                $http.get('app/commonUtility/getSector').success(function(datas) {
                                    $scope.sectorList = datas.commonUtilityBean;

                                    $http.post('app/jvTariff/editJvSummary', $scope.id).success(function(datas) {
                                        $scope.jvTariffs = datas.lJvTariffBean[0];

                                        $scope.jvtariff.jvpartner = $scope.jvTariffs.jvpartner;
                                        $scope.jvtariff.jvType = $scope.jvTariffs.jvType;
                                        $scope.jvtariff.vessel = $scope.jvTariffs.vessel;
                                        $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                                        $scope.jvtariff.dataOfIssues = $scope.jvTariffs.dataOfIssues;
                                        $scope.jvtariff.customer = $scope.jvTariffs.customer;
                                        $scope.jvtariff.jvCategory = $scope.jvTariffs.customer;
                                        $scope.jvtariff.files = $scope.jvTariffs.files;

                                        $scope.jvtariff.charges = [ {
                                            chargesDetails : []
                                        } ];
                                        if ($scope.jvTariffs.vessel != null && $scope.jvTariffs.vessel != undefined && $scope.jvTariffs.vessel != '') {
                                            $http.get('app/commonUtility/voyageList?vesselCode='+$scope.jvTariffs.vessel).success(function(datas) {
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
                                            var slots='';
                                            if (chargesDetail.slot.length > 0) {
                                                slots = chargesDetail.slot[0];
                                            } else {
                                                slots = chargesDetail.slot;
                                            }
                                            var table = {
                                                select : '',
                                                sector : chargesDetail.sector,
                                                slot : slots,
                                                pol : chargesDetail.pol,
                                                pod : chargesDetail.pod,
                                                subValidFrom : chargesDetail.subValidFrom,
                                                subValidTo : chargesDetail.subValidTo,
                                                portList : chargesDetail.portList,
                                                remarks : chargesDetail.remarks,
                                                tbltariff : chargesDetail.tbltariff,
                                                tblspecial : chargesDetail.tblspecial,
                                                tbldisable : chargesDetail.tbltariff,
                                                subslot:chargesDetail.subslot
                                            }

                                            var size = [];
                                            $scope.jvtariff.charges[0].chargesDetails.push(table);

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

                                        $http.get('app/jvTariff/handsonData').success(function(datas) {
                                            if (datas.success == true) {
                                                var data = datas.ldata;
                                                $scope.surcharge = data[0].surchargeDefault;
                                                $scope.surchargesData = data[0].surchargeDefault;
                                                $scope.defaultdata = angular.copy($scope.surchargesData);
                                                $scope.getSurchargeNOTDefault = data[0].surcharge;
                                                angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {

                                                    $("#sector" + index).multiselect({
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

                                                    /*
                                                     * $timeout(function() {
                                                     * $('#slot_id'+index).multiselect('deselectAll',
                                                     * false);
                                                     * $('#slot_id'+index).multiselect('updateButtonText');
                                                     * $("#slot_id"+index).multiselect('rebuild');
                                                     * $('#slot_id'+index).val(["C00186"]);
                                                     * $('#slot_id'+index).multiselect("refresh"); },
                                                     * 2, false);
                                                     */

                                               
                                                    $scope.jvTariffs.charges[0].chargesDetails[index].sector = chargesDetail.sector;

                                                    /*
                                                     * $('#slot_id'+index).val($scope.slotList);
                                                     * $('#slot_id'+index).multiselect("refresh");
                                                     */

                                                    /*
                                                     * var selected =
                                                     * chargesDetail.slot; var
                                                     * obj=$('#slot_id'+index);
                                                     * for (var i in selected) {
                                                     * var val=selected[i];
                                                     * console.log(val);
                                                     * obj.find('option:[value="'+val+'"]').attr('selected',1); }
                                                     */

                                                    hideActivePapers(index, 'handson', chargesDetail.handson);
                                                    $('#subValidToDate' + index).datetimepicker({
                                                        format : 'DD/MM/YYYY',
                                                        pickTime : false
                                                    })
                                                    $("#subValidToDate" + index).on("dp.change", function(e) {
                                                        var from = $("#subValidfrom" + index).val();
                                                        var date = from.split("/");
                                                        from = new Date(date[2], date[1] - 1, date[0]);
                                                        var to = e.date._d;
                                                        if (to < from) {
                                                            logger.logError("Please Select Valid To greater then  Valid From");
                                                            $("#subValidTo" + index).val('');
                                                        }

                                                    });
                                                    $('#subValidfromDate' + index).datetimepicker({
                                                        format : 'DD/MM/YYYY',
                                                        pickTime : false
                                                    })
                                                    $("#subValidfromDate" + index).on("dp.change", function(e) {
                                                        var to = $("#subValidTo" + index).val();
                                                        var date = to.split("/");
                                                        to = new Date(date[2], date[1] - 1, date[0]);

                                                        var from = e.date._d;
                                                        if (to < from) {
                                                            logger.logError("Please Select Valid From less then  Valid To");
                                                            $("#subValidfrom" + index).val('');
                                                        }

                                                    });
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
        /*
         * $scope.jvtariff.charges[0].chargesDetails[index].sector =
         * $scope.jvtariff.charges[0].chargesDetails[idx].sector;
         * $scope.jvtariff.charges[0].chargesDetails[index].slot =
         * $scope.jvtariff.charges[0].chargesDetails[idx].slot;
         * $scope.jvtariff.charges[0].chargesDetails[index].pol =
         * $scope.jvtariff.charges[0].chargesDetails[idx].pol;
         * $scope.jvtariff.charges[0].chargesDetails[index].pod =
         * $scope.jvtariff.charges[0].chargesDetails[idx].pod;
         * 
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom =
         * $scope.jvtariff.charges[0].chargesDetails[idx].subValidFrom;
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidTo =
         * $scope.jvtariff.charges[0].chargesDetails[idx].subValidTo;
         * 
         * $scope.jvtariff.charges[0].chargesDetails[index].remarks =
         * $scope.jvtariff.charges[0].chargesDetails[idx].remarks;
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom =
         * $("#subValidfrom" + idx).val();
         * $scope.jvtariff.charges[0].chargesDetails[index].subValidTo =
         * $("#subValidTo" + idx).val();
         */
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
            sector : '',
            pol : '',
            pod : '',
            subValidFrom : '',
            subValidTo : '',
            portList : [],
            remarks : '',
            tbltariff : false,
            tblspecial : '',
            tbldisable : false
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;

        }).error(function(data) {

        });

        $http.get('app/jvTariff/handsonData').success(function(datas) {
            if (datas.success == true) {

                $("#sector" + ln).multiselect({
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
                    $('#sector' + ln).multiselect('deselectAll', false);
                    $('#sector' + ln).multiselect('updateButtonText');
                    $("#sector" + ln).multiselect('rebuild');

                }, 2, false);

                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(ln, 'handson', $scope.surchargesData);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidToDate" + ln).on("dp.change", function(e) {
                    var from = $("#subValidfrom" + ln).val();
                    var date = from.split("/");
                    from = new Date(date[2], date[1] - 1, date[0]);
                    var to = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid To greater then  Valid From");
                        $("#subValidTo" + ln).val('')
                    }

                });
                $('#subValidfromDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime : false
                })
                $("#subValidfromDate" + ln).on("dp.change", function(e) {
                    var to = $("#subValidTo" + ln).val();
                    var date = to.split("/");
                    to = new Date(date[2], date[1] - 1, date[0]);

                    var from = e.date._d;
                    if (to < from) {
                        logger.logError("Please Select Valid From less then  Valid To");
                        $("#subValidfrom" + ln).val('')
                    }

                });
            }
        }).error(function(data) {

        });

    }
    $scope.checkundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
            invalid = true;
        }
        return invalid;

    }

    $scope.checkBooleanundefined = function(value) {
        var invalid = false;
        if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '' || value == false) {
            invalid = true;
        }
        return invalid;

    }
    $scope.checkValidation = function() {

        var alertmsg = "<ui><h4>Please fill the required fields</h4>";
        var msg = "";
        if ($scope.edit == false) {
            if ($scope.category) {
                if ($scope.checkundefined($scope.jvtariff.selectedCustomerCategory) || $scope.jvtariff.selectedCustomerCategory.length == 0)
                    msg = msg + "<li>CUSTOMER CATEGORY:Field is required.</li>";
            } else {
                if ($scope.checkundefined($scope.jvtariff.selectedCustomer) || $scope.jvtariff.selectedCustomer.length == 0)
                    msg = msg + "<li>CUSTOMER:Field is required.</li>";
            }
        } else {
            if ($scope.category) {
                if ($scope.checkundefined($scope.jvtariff.jvCategory))
                    msg = msg + "<li>CUSTOMER CATEGORY:Field is required.</li>";
            } else {
                if ($scope.checkundefined($scope.jvtariff.customer))
                    msg = msg + "<li>CUSTOMER:Field is required.</li>";
            }
        }
        if ($scope.checkundefined($scope.jvtariff.jvpartner)) {
            msg = msg + "<li>JV Type :Field is required.</li>";
        }
        if ($scope.checkundefined($scope.jvtariff.jvType)) {
            msg = msg + "<li>Rate Type :Field is required.</li>";
        }

        if (!$scope.checkundefined($scope.jvtariff.jvType) && $scope.jvtariff.jvType == 'ONEOFF' && $scope.checkundefined($scope.jvtariff.vessel)) {
            msg = msg + "<li>VESSEL :Field is required.</li>";
        }
        if (!$scope.checkundefined($scope.jvtariff.jvType) && $scope.jvtariff.jvType == 'ONEOFF' && $scope.checkundefined($scope.jvtariff.voyage)) {
            msg = msg + "<li>VOYAGE :Field is required.</li>";
        }

        angular.forEach($scope.jvtariff.charges[0].chargesDetails, function(chargesDetail, index) {

            chargesDetail.subValidFrom = $("#subValidfrom" + index).val();
            chargesDetail.subValidTo = $("#subValidTo" + index).val();
            if ($scope.checkundefined(chargesDetail.slot)) {
                msg = msg + "<li>Row :" + (index + 1) + "# SLOT :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.subslot)) {
                msg = msg + "<li>Row :" + (index + 1) + "# SUB SLOT :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.pol)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.pod)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }
            /*
             * if ($scope.checkBooleanundefined(chargesDetail.disabled) &&
             * $scope.checkundefined(chargesDetail.service)) { msg = msg + "<li>Row :" +
             * (index + 1) + "# SERVICE :Field is required.</li>"; }
             */

            if ($scope.checkundefined(chargesDetail.pol)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POL :Field is required.</li>";
            }
            if ($scope.checkundefined(chargesDetail.pod)) {
                msg = msg + "<li>Row :" + (index + 1) + "# POD :Field is required.</li>";
            }

            if ($scope.checkundefined(chargesDetail.subValidFrom)) {
                msg = msg + "<li>Row :" + (index + 1) + "# VALID FROM :Field is required.</li>";
            }
            /*
             * if (!$scope.checkundefined(chargesDetail.subValidTo) &&
             * $scope.jvtariffForm["subValidTo" + index].$invalid) { msg = msg + "<li>Row :" +
             * (index + 1) + "# VALID TILL Must be a valid date format
             * (dd/mm/yyyy).</li>"; }
             */

        });
        alertmsg = alertmsg + msg + "</ui>";
        if ($scope.checkundefined(msg)) {
            return '';
        } else {
            return alertmsg;
        }

    }

    $scope.submit = function(jvtariffForm) {
        debugger;

        var alertmsg = $scope.checkValidation();
        $('#jvtariffsave').attr('disabled', true);
        if ($scope.checkundefined(alertmsg)) {
            $scope.save();
        } else {
            $('#jvtariffsave').attr('disabled', false);
            logger.logError(alertmsg);
        }

    };

    $scope.save = function() {

        var jvtariff = $scope.jvtariff;

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    subrow.sector.sort();
                    row.sector.sort();
                    var exist = false;
                    angular.forEach(row.sector, function(slotrow, rowslotindex) {
                        angular.forEach(subrow.sector, function(slotsub, subslotindex) {
                            if (slotsub == slotrow) {
                                exist = true;
                            }
                        })
                    });

                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.slot == row.slot && subrow.subslot == row.subslot && exist) {

                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same JV Tariff";
                        invalid = true;
                    }
                }
            });

        });

        if (invalid) {
            logger.logError(msg);
        } else {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidFrom = $('#subValidfrom' + index).val();
                row.subValidTo = $('#subValidTo' + index).val();
                row.subValidTo = $filter('date')(row.subValidTo, 'dd/MM/yyyy');
                row.subValidFrom = $filter('date')(row.subValidFrom, 'dd/MM/yyyy');

            });

            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
//         var url = '';
//            if ($scope.category)
//                url = 'app/jvTariffcategory/saveJvTariff';
//            else
//                url = 'app/jvTariff/saveJvTariff';
            
            var url = '';
            debugger;
            if ($scope.category){
//                url = 'app/jvTariffcategory/saveJvTariff';
                //shakthi added - normal save//
                
                
                $http.post('app/jvTariffcategory/Duplicate', $scope.jvtariff).success(function(duplicatecheck) {
                    debugger;
                     if (duplicatecheck.success == true) {
                         url = 'app/jvTariff/saveJvTariff1';
                            $http.post(url, $scope.jvtariff).success(function(actuvalsave) {
                             if (actuvalsave.success == true) {
                                 debugger;

                                 if ($scope.files.length > 0) {
                                   angular.forEach($scope.files, function(files, index) {
                                         var frmData = new FormData();
                                         frmData.append("file", files);
                                         frmData.append("quotation", actuvalsave.jvTariffNo);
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
                               
                               logger.logSuccess(actuvalsave.message);
                               $location.path("/jvtariff/view/" + actuvalsave.jvTariffNo);
                      
                              
                             } else {
                                 logger.logError(actuvalsave.message);
                             }


                         }).error(function(actuvalsave) {
                             logger.logError("Error Please Try Again");
                         });
                     } else {
                         logger.logError(duplicatecheck.message);
                     }
                 }).error(function(duplicatecheck) {
                     logger.logError("Error Please Try Again");
                 });
                
        
            }else{
                debugger;
                $http.post('app/jvTariff/Duplicate', $scope.jvtariff).success(function(duplicatecheck) {
                   debugger;
                    if (duplicatecheck.success == true) {
                        url = 'app/jvTariff/saveJvTariff';
                           $http.post(url, $scope.jvtariff).success(function(actuvalsave) {
                            if (actuvalsave.success == true) {
                                debugger;
 
                                if ($scope.files.length > 0) {
                                  angular.forEach($scope.files, function(files, index) {
                                        var frmData = new FormData();
                                        frmData.append("file", files);
                                        frmData.append("quotation", actuvalsave.jvTariffNo);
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
                              
                              logger.logSuccess(actuvalsave.message);
                              $location.path("/jvtariff/view/" + actuvalsave.jvTariffNo);
                     
                             
                            } else {
                                logger.logError(actuvalsave.message);
                            }


                        }).error(function(actuvalsave) {
                            logger.logError("Error Please Try Again");
                        });
                    } else {
                        logger.logError(duplicatecheck.message);
                    }
                }).error(function(duplicatecheck) {
                    logger.logError("Error Please Try Again");
                });
            }

           
        }

    }

    $scope.submitupdate = function(jvtariffForm) {

        var alertmsg = $scope.checkValidation();
        $('#jvtariffsave').attr('disabled', true);
        if ($scope.checkundefined(alertmsg)) {
            $scope.update();
        } else {
            $('#jvtariffsave').attr('disabled', false);
            logger.logError(alertmsg);
        }

        /*
         * if (new validationService().checkFormValidity($scope.jvtariffForm)) {
         * $scope.update(); } else { toaster.pop('error', "Please fill the
         * required fields",
         * logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500,
         * 'trustedHtml'); }
         */
    };

    $scope.update = function() {

        var jvtariff = $scope.jvtariff;

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;
        var invalid = false;
        var msg = "";

        angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {

            angular.forEach(jvtariff.charges[0].chargesDetails, function(subrow, subindex) {

                if (subindex != index) {
                    subrow.sector.sort();
                    row.sector.sort();
                    var exist = false;
                    angular.forEach(row.sector, function(slotrow, rowslotindex) {
                        angular.forEach(subrow.sector, function(slotsub, subslotindex) {
                            if (slotsub == slotrow) {
                                exist = true;
                            }
                        })
                    });

                    if (subrow.pol == row.pol && subrow.pod == row.pod && subrow.slot == row.slot && subrow.subslot == row.subslot && exist) {

                        msg = "Row #: " + (subindex + 1) + " Row #: " + (index + 1) + " Duplication Port Pair in for same JV Tariff";
                        invalid = true;
                    }
                }
            });

        });

        if (invalid) {
            logger.logError(msg);
        } else {
            angular.forEach(jvtariff.charges[0].chargesDetails, function(row, index) {
                var gtdata = JSON.stringify($("#handson" + index).handsontable("getData"));
                var gtJSON = JSON.parse(gtdata);
                row.handson = gtJSON;
                row.subValidFrom = $('#subValidfrom' + index).val();
                row.subValidTo = $('#subValidTo' + index).val();
                row.subValidTo = $filter('date')(row.subValidTo, 'dd/MM/yyyy');
                row.subValidFrom = $filter('date')(row.subValidFrom, 'dd/MM/yyyy');

            });

            $scope.jvtariff.jvTariffNo = $scope.id;
            $scope.jvtariff.dataOfIssues = $filter('date')($scope.jvtariff.dataOfIssues, 'dd/MM/yyyy');
            console.log(quotation);
            var url = '';
            if ($scope.category)
                url = 'app/jvTariffcategory/updateJvTariff';
            else
                url = 'app/jvTariff/updateJvTariff';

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
                    $location.path("/jvtariff/view/" + data.lJvTariffBean[0].jvTariffNo);
                } else {
                    logger.logError(data.message);
                }

            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }

    }
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.chargesDetails, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.chargesDetails = $scope.tablerow;
    };

    $scope.$watch('jvtariff.jvType', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            if (newValue == 'General') {
                $scope.category = true;
                $timeout(function() { // You might need this timeout to be
                                        // sure its run after DOM render.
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
                $timeout(function() { // You might need this timeout to be
                                        // sure its run after DOM render.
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
        $location.path("/jvtariff/list").search({
            'jvTariff' : $stateParams.jvTariffNo
        });

    };
    function hideActivePapers(index, handsontable, data) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45", "NIL" ],
            colWidths : [ 300, 80, 80, 80, 80, 80, 80, 80 ],
            columns : [ {

                "data" : "Type",
                "type" : 'autocomplete',
                "source" : $scope.getSurchargeNOTDefault,
                "strict" : false
            }, {
                "data" : "M20",
                "format" : "0.0",
                "type" : "numeric",
                "default" : 0.0
            }, {
                "data" : "M40",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "M45",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D20",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D40",
                "format" : "0.0",
                "type" : "numeric"
            }, {
                "data" : "D45",
                "format" : "0.0",
                "type" : "numeric"
            }, {

                "data" : "nilvalues",
                "type" : 'autocomplete',
                "source" : [ "NIL" ],
                "strict" : false
            } ],
            autoWrapRow : true,
            contextMenu : true,

            afterChange : function(changes, source) {

                if (source === 'convert')
                    return;

                var r, g, b, hex, i = 0, len, value;
                if (changes != null) {

                    value = changes[i][3];
                    console.log(i);
                    var columnHeader = changes[i][1];
                    var rownum = changes[i][0];
                    if (columnHeader == 'Type') {

                        if (changes[i][3] == '' || changes[i][3] == null || changes[i][3] == 'null') {
                            $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));
                            return;
                        }
                        if (changes[i][3] != changes[i][2]) {
                            var data = $("#" + handsontable + "" + index).handsontable('getData');

                            var vaild = false;
                            angular.forEach($scope.getSurchargeNOTDefault, function(handsondata, index) {
                                if (handsondata.trim()  == changes[i][3].trim()) {
                                    vaild = true;
                                }
                            });

                            if (!vaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Surcharge not present in system");
                                return;
                            }
                            var evaild = true;
                            angular.forEach(data, function(handsondata, index) {
                                if (index != rownum) {
                                    if (handsondata.Type == changes[i][3].trim()) {
                                        evaild = false;
                                    }
                                }

                            });

                            if (!evaild) {
                                $("#" + handsontable + "" + index).handsontable("alter", 'remove_row', parseInt(rownum));

                                logger.logError(changes[i][3] + " Already exists");
                                return;
                            }

                            for (var i = 1; i <= 6; i++) {
                                $("#" + handsontable + "" + index).handsontable("setDataAtCell", rownum, i, 0, 'convert');
                            }
                        }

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
app.controller('tableCtrl', function($scope, $http, $filter, logger) {
    $scope.$watch('jvtariff.charges[0].chargesDetails[trIndex].sector', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/jvTariff/getServicePort', newValue).success(function(data) {
                $scope.jvtariff.charges[0].chargesDetails[$scope.$index].portList = data;
            }).error(function(data) {

            });
        } else {

        }

    });

    $scope.$watch('jvtariff.charges[0].chargesDetails[trIndex].pol', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pod = $scope.jvtariff.charges[0].chargesDetails[$scope.$index].pod;
            if (pod != null && pod != '' && pod != undefined && pod != '') {
                if (pod == newValue) {
                    $scope.jvtariff.charges[0].chargesDetails[$scope.$index].pol = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + newValue + '-' + pod + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
            }
        } else {

        }

    });

    $scope.$watch('jvtariff.charges[0].chargesDetails[trIndex].pod', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            var pol = $scope.jvtariff.charges[0].chargesDetails[$scope.$index].pol;
            if (pol != null && pol != '' && pol != undefined && pol != '') {
                if (pol == newValue) {
                    $scope.jvtariff.charges[0].chargesDetails[$scope.$index].pod = '';
                    logger.logError("Please select different POL and POD");
                    return false;
                }
                var colHeaderList = $("#handson" + $scope.$index).handsontable("getColHeader");
                if (colHeaderList != undefined && colHeaderList.length > 0) {
                    colHeaderList[0] = "TYPE OF CHARGES (" + pol + '-' + newValue + ")";
                    $("#handson" + $scope.$index).handsontable("updateSettings", {
                        colHeaders : colHeaderList
                    });
                }
            }
        } else {

        }

    });

});