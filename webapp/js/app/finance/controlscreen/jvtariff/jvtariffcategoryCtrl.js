app.controller('jvtariffcategoryList', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
    $scope.rowCollection = [];

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getTranslationListUtil = function(limit, offset) {
        var url = 'app/jvTariffcategory/list?limit=' + limit + '&offset=' + offset;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                //forloop
                for(var i =0;i<data.lJvTariffBean.length;i++){
                    var dateSplitted = data.lJvTariffBean[i].dataOfIssues.split("/").reverse().join("/");
                    var  ms = Date.parse(dateSplitted);
                    console.log(dateSplitted +" : " +ms)
                    data.lJvTariffBean[i].dataOfIssues1=ms;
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

    $scope.editRow = function(jvtariffNo, index) {
        $location.path("/jvtariffcategory/edit/" + jvtariffNo);
    }

    $scope.view = function(jvtariffNo, index) {
        $location.path("/jvtariffcategory/view/" + jvtariffNo);
    }
    $scope.getTranslationListUtil($scope.limitCount, $scope.offsetCount);

    $scope.pushTranslationListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lJvTariffBean)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lJvTariffBean);

        }
    };

    $scope.add = function() {
        $location.path("/jvtariffcategory/add");
    }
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

app.controller('jvtariffcategoryView', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, $stateParams) {
    var jvTariffNo = $stateParams.jvTariffNo;

    $scope.ljvTariffobj = [];
    $http.post('app/jvTariffcategory/jvtariffDetails', jvTariffNo).success(function(data) {
        console.log(data);
        $scope.ljvTariffobj = data.lJvTariffBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.cancel = function() {
        $location.path("/jvtariffcategory/list");

    };

});

app.controller('jvtariffcategoryAdd', function($scope, $stateParams, validationService, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $injector, sharedProperties, $location, $filter, utilsService, toaster) {
    $scope.doubleshowTable = function(index, row) {

        var n = $("#handsondiv" + index).css("display");
        if (n == 'none') {
            $("#handsondiv" + index).css("display", "block");
            $scope.addindex = index;
        } else if (n == 'block') {

            $("#handsondiv" + index).css("display", "none");
        }

    }
    
    $scope.copyJv = function(index, row) {
        var idx = index - 1;
        $scope.jvtariff.charges[0].chargesDetails[index].sector = $scope.jvtariff.charges[0].chargesDetails[idx].sector;
        $scope.jvtariff.charges[0].chargesDetails[index].slot = $scope.jvtariff.charges[0].chargesDetails[idx].slot;
        $scope.jvtariff.charges[0].chargesDetails[index].pol = $scope.jvtariff.charges[0].chargesDetails[idx].pol;
        $scope.jvtariff.charges[0].chargesDetails[index].pod = $scope.jvtariff.charges[0].chargesDetails[idx].pod;
       
        $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom = $scope.jvtariff.charges[0].chargesDetails[idx].subValidFrom;
        $scope.jvtariff.charges[0].chargesDetails[index].subValidTo = $scope.jvtariff.charges[0].chargesDetails[idx].subValidTo;

        $scope.jvtariff.charges[0].chargesDetails[index].remarks = $scope.jvtariff.charges[0].chargesDetails[idx].remarks;
        $scope.jvtariff.charges[0].chargesDetails[index].subValidFrom = $("#subValidfrom" + idx).val();
        $scope.jvtariff.charges[0].chargesDetails[index].subValidTo = $("#subValidTo" + idx).val();

        $("#handson" + index).handsontable("loadData", angular.copy($("#handson" + idx).handsontable("getData")));
    }
    var jvTariffNo = $stateParams.jvTariffNo;
    $scope.id = $stateParams.jvTariffNo;
    $scope.jvPartnerList = [];
    $scope.vesselList = [];
    $scope.voyageList = [];
    $scope.sectorList = [];
    $scope.jvTypeList = [];
    $scope.slotList=[];
    $scope.getJvType = function() {
        var data = {};
        data["id"] = "Tender";
        data["text"] = "Tender";
        $scope.jvTypeList.push(data);
        data = {};
        data["id"] = "Contract";
        data["text"] = "Contract";
        $scope.jvTypeList.push(data);
        data = {};
        data["id"] = "onGoing";
        data["text"] = "onGoing";
        $scope.jvTypeList.push(data);
        data = {};
        data["id"] = "oneOff";
        data["text"] = "OneOff";
        $scope.jvTypeList.push(data);
        data = {};
        data["id"] = "deadFreight";
        data["text"] = "deadFreight";
        $scope.jvTypeList.push(data);
        data = {};
        data["id"] = "slotSwap";
        data["text"] = "slotSwap";
        $scope.jvTypeList.push(data);

    }

    $scope.$watch('jvtariff.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/voyageList?vesselCode=' + newValue).success(function(datas) {
                $scope.voyageList = datas;
            }).error(function(data) {

            });
        } else {
            $scope.voyageList = [];
            $scope.jvtariff.voyage = '';
        }

    });
    $scope.custCateList = [];
    $scope.dropdownValue = function() {
        $scope.edit = false;
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

        $scope.jvtariff = {
            jvpartner : '',
            jvType : '',
            vessel : '',
            voyage : '',
            dataOfIssues : '',
            jvCategory : '',
            selectedCustomerCategory:[],
            charges : [ {
                chargesDetails : [ {
                    sector : '',
                    slot:'',
                    pol : '',
                    pod : '',
                    subValidFrom : '',
                    subValidTo : '',
                    portList : [],
                    remarks : ''
                } ]
            } ],

        };

        $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
            $scope.custCateList = datas.lJvTariffBean;
            
            $timeout(function() { // You might need this timeout to be sure its run after DOM render.          
                $("#txtCustomer option:selected").each(function (index, option) { 
                    option.remove();                     
                }); 
                
                $("#txtCustomerCate").multiselect({
                    maxHeight: 400,
                    includeSelectAllOption: true,
                    selectAllText: 'Select All',
                    enableFiltering: true,
                    enableCaseInsensitiveFiltering: true,
                    filterPlaceholder: 'Search'
                    
                  });
                
                $("#multiselect-button").addClass("width_100 input-sm line-height-5");
                
                }, 2, false);
        }).error(function(data) {

        });

        $http.get('app/jvTariffcategory/getJvPartner').success(function(datas) {
            $scope.jvPartnerList = datas.lJvTariffBean;
        }).error(function(data) {

        });
        

        $http.get('transbooking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
        }).error(function(data) {

        });

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

        }).error(function(data) {

        });
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            }).error(function(datas) {
        });
        $http.get('app/jvTariffcategory/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(0, 'handson', $scope.surchargesData);
                $('#subValidToDate0').datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime: false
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
                    pickTime: false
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
            jvCategory : '',
            selectedCustomerCategory:[],
            charges : [],

        };
        $scope.getJvType();
        $('#dataOfIssuesDate').datetimepicker({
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
        $scope.jvtariff.dataOfIssues = today;
        $http.get('transbooking/request/slot').success(function(datas) {
            $scope.slotList = datas.slotList;
        $http.get('app/TransQuot/getVessel').success(function(datas) {
            $scope.vesselList = datas;
            $scope.defaultvesselList = angular.copy($scope.vesselList);

            $http.get('app/jvTariffcategory/custCategory').success(function(datas) {
                $scope.custCateList = datas.lJvTariffBean;

                $http.get('app/jvTariffcategory/getJvPartner').success(function(datas) {
                    $scope.jvPartnerList = datas.lJvTariffBean;

                    $http.get('app/commonUtility/getSector').success(function(datas) {
                        $scope.sectorList = datas.commonUtilityBean;

                        $http.post('app/jvTariffcategory/editJvSummary', $scope.id).success(function(datas) {
                            $scope.jvTariffs = datas.lJvTariffBean[0];

                            $scope.jvtariff.jvpartner = $scope.jvTariffs.jvpartner;
                            $scope.jvtariff.jvType = $scope.jvTariffs.jvType;
                            $scope.jvtariff.vessel = $scope.jvTariffs.vessel;
                            $scope.jvtariff.voyage = $scope.jvTariffs.voyage;
                            $scope.jvtariff.dataOfIssues = $scope.jvTariffs.dataOfIssues;
                            $scope.jvtariff.jvCategory = $scope.jvTariffs.jvCategory;

                            $scope.jvtariff.charges = [ {
                                chargesDetails : []
                            } ];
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
                                    slot:chargesDetail.slot,
                                    pol : chargesDetail.pol,
                                    pod : chargesDetail.pod,
                                    subValidFrom : chargesDetail.subValidFrom,
                                    subValidTo : chargesDetail.subValidTo,
                                    portList : chargesDetail.portList,
                                    remarks : chargesDetail.remarks
                                }

                                var size = [];
                                $scope.jvtariff.charges[0].chargesDetails.push(table);

                            });
                            $http.get('app/jvTariffcategory/handsonData').success(function(datas) {
                                if (datas.success == true) {
                                    var data = datas.ldata;
                                    $scope.surcharge = data[0].surchargeDefault;
                                    $scope.surchargesData = data[0].surchargeDefault;
                                    $scope.defaultdata = angular.copy($scope.surchargesData);
                                    $scope.getSurchargeNOTDefault = data[0].surcharge;
                                    angular.forEach($scope.jvTariffs.charges[0].chargesDetails, function(chargesDetail, index) {

                                        hideActivePapers(index, 'handson', chargesDetail.handson);
                                        $('#subValidToDate' + index).datetimepicker({
                                            format : 'DD/MM/YYYY',
                                            pickTime: false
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
                                            pickTime: false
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
    $scope.addRow = function(tables) {

        var chargedata = {
            sector : '',
            pol : '',
            pod : '',
            subValidFrom : '',
            subValidTo : '',
            portList : [],
            remarks : ''
        }
        tables.chargesDetails.push(chargedata);
        var len = tables.chargesDetails.length;
        var ln = len - 1;

        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;

        }).error(function(data) {

        });

        $http.get('app/jvTariffcategory/handsonData').success(function(datas) {
            if (datas.success == true) {
                var data = datas.ldata;
                $scope.surcharge = data[0].surchargeDefault;
                $scope.surchargesData = data[0].surchargeDefault;
                $scope.defaultdata = angular.copy($scope.surchargesData);
                $scope.getSurchargeNOTDefault = data[0].surcharge;

                hideActivePapers(ln, 'handson', $scope.surchargesData);
                $('#subValidToDate' + ln).datetimepicker({
                    format : 'DD/MM/YYYY',
                    pickTime: false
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
                    pickTime: false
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

        if (new validationService().checkFormValidity($scope.jvtariffForm)) {
            if($scope.jvtariff.selectedCustomerCategory.length >0)
                $scope.save();
            else
                logger.logError("Please Select atleast one Customer Category!...");
        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.jvtariffForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function() {

        var jvtariff = $scope.jvtariff;

        $scope.jvtariff.dataOfIssues = $('#dataOfIssues').val();

        $scope.validated = true;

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
        $http.post('app/jvTariffcategory/saveJvTariff', $scope.jvtariff).success(function(data) {
            logger.logSuccess("Data Save Successfully");
            $location.path('/jvtariffcategory/list');
            console.log(data)

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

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
        $http.post('app/jvTariffcategory/updateJvTariff', $scope.jvtariff).success(function(data) {
            logger.logSuccess("Data Save Successfully");
            $location.path('/jvtariffcategory/list');
            console.log(data)

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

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

    $scope.cancel = function() {
        $location.path("/jvtariffcategory/list");

    };
    function hideActivePapers(index, handsontable, data) {

        var hot = $("#handson" + index).handsontable({
            data : data,
            fillHandle : false,

            minSpareRows : 1,
            colHeaders : [ "TYPE OF CHARGES", "M20", "M40", "M45", "D20", "D40", "D45" ],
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
                                if (handsondata == changes[i][3]) {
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
});

app.controller('tableCtrl', function($scope, $http, $filter, logger) {
    $scope.$watch('jvtariff.charges[0].chargesDetails[trIndex].sector', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.post('app/jvTariffcategory/getServicePort', newValue).success(function(data) {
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