'use strict';
app.controller('ModifyQuotSurchargeSearchCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    $scope.sectorList = [];
    $scope.polList = [];
    $scope.podList = [];
    $scope.surchargeList = [];
    $scope.custCategoryList = [];
    $scope.custList = [];
    $scope.quotationTypeList = [];
    $scope.quotation = {
        sector : '',
        pol : '',
        pod : '',
        validFrom : '',
        surcharge : "SC0011",
        validTo : '',
        custCategory : '',
        cust : ''
    }

    $scope.getQuotationType = function() {
        ////One off is excluded for modification charge module///
        var data = {};
        data["id"] = "TENDER";
        data["text"] = "Tender";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "CONTRACT";
        data["text"] = "Contract";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "ONGOING";
        data["text"] = "OnGoing";
        $scope.quotationTypeList.push(data);
        data = {};
        data = {};
        data["id"] = "DEADFREIGHT";
        data["text"] = "DeadFreight";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "SLOTSWAP";
        data["text"] = "SlotSwap";
        $scope.quotationTypeList.push(data);
        data = {};
        data["id"] = "PROVISIONAL";
        data["text"] = "Provisional";
        $scope.quotationTypeList.push(data);
    }
    $scope.getQuotationType();
    
    // $scope.quotation.surcharge="BUNKER ADJ.FACTOR";
    
    $("#sector").multiselect({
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

    $("#pod").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $("#cust").multiselect({
        maxHeight : 200,
        includeSelectAllOption : true,
        disableIfEmpty : true,
        enableCaseInsensitiveFiltering : true,
        onDropdownHide : function(event) {

        }
    });
    
    $("#multiselect-button").addClass("width_100 input-sm line-height-5");

    $http.get('app/serviceallocation/getService?formCode=' + $('#form_code_id').val()).success(function(datas) {
            $scope.sectorList = datas;
            angular.forEach(datas, function(value, key) {
                $scope.sectorList.push(value.id);
            });
            $timeout(function() {
                $('#sector').multiselect('deselectAll', false);
                $('#sector').multiselect('updateButtonText');
                $("#sector").multiselect('rebuild');

            }, 2, false);
        });
    
    $scope.custCategoryList = [ {
        id : 'CAT_A',
        text : 'CAT A'
    }, {
        id : 'CAT_B_NVOCC',
        text : 'CAT B NVOCC'
    }, {
        id : 'CAT_B_MLO',
        text : 'CAT B MLO'
    }, {
        id : 'CAT_C',
        text : 'CAT C'
    } ];

    $scope.$watch('quotation.custCategory', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/modifyQuotSurcharge/CustomerList?category=' + newValue).success(function(datas) {
                $scope.custList = datas;
//                angular.forEach(datas, function(value, key) {
//                    $scope.custList.push(value.id);
//                });
                $timeout(function() {
                    $('#cust').multiselect('deselectAll', false);
                    $('#cust').multiselect('updateButtonText');
                    $("#cust").multiselect('rebuild');

                }, 2, false);
            });
        }
    });

    $http.get('app/commonUtility/getPortISoCodeList').success(function(datas) {
        $scope.portIsoList = datas;
    });
    
    $scope.$watch('quotation.polIso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {
                $scope.polList = datas.selectList;
//                angular.forEach(datas.selectList, function(value, key) {
//                    $scope.polList.push(value.id);
//                });
                $timeout(function() {
                    $('#pol').multiselect('deselectAll', false);
                    $('#pol').multiselect('updateButtonText');
                    $("#pol").multiselect('rebuild');

                }, 2, false);
            });
        }
    });
    
    $scope.$watch('quotation.podIso', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $http.get('app/commonUtility/getPortByISO?portIso=' + newValue).success(function(datas) {
                $scope.podList = datas.selectList;
//                angular.forEach(datas.selectList, function(value, key) {
//                    $scope.podList.push(value.id);
//                });
                $timeout(function() {
                    $('#pod').multiselect('deselectAll', false);
                    $('#pod').multiselect('updateButtonText');
                    $("#pod").multiselect('rebuild');

                }, 2, false);
            });
        }
    });
    
//    $http.get('app/Quotation/SelectList').success(function(datas) {
//        $scope.port = datas.lQuotationBean;
//        angular.forEach(datas.lQuotationBean, function(value, key) {
//            $scope.port.push(value.id);
//        });
//        $timeout(function() {
//            $('#pol').multiselect('deselectAll', false);
//            $('#pol').multiselect('updateButtonText');
//            $("#pol").multiselect('rebuild');
//
//        }, 2, false);
//
//        $timeout(function() {
//            $('#pod').multiselect('deselectAll', false);
//            $('#pod').multiselect('updateButtonText');
//            $("#pod").multiselect('rebuild');
//
//        }, 2, false);
//    }).error(function(data) {
//
//    });

    $scope.$watch('quotation.sector', function(newValue, oldValue) {
//        if (newValue != '' && newValue != undefined) {
//            $http.post('app/Quotation/getServicePort', newValue.id).success(function(data) {
//                $scope.port = data;
//                angular.forEach(data, function(value, key) {
//                    $scope.port.push(value.id);
//                });
//                $timeout(function() {
//                    $('#pol').multiselect('deselectAll', false);
//                    $('#pol').multiselect('updateButtonText');
//                    $("#pol").multiselect('rebuild');
//
//                }, 2, false);
//
//                $timeout(function() {
//                    $('#pod').multiselect('deselectAll', false);
//                    $('#pod').multiselect('updateButtonText');
//                    $("#pod").multiselect('rebuild');
//
//                }, 2, false);
//            }).error(function(data) {
//
//            });
//
//        } else {
//            $timeout(function() {
//                $('#pol').multiselect('deselectAll', false);
//                $('#pol').multiselect('updateButtonText');
//                $("#pol").multiselect('rebuild');
//
//            }, 2, false);
//
//            $timeout(function() {
//                $('#pod').multiselect('deselectAll', false);
//                $('#pod').multiselect('updateButtonText');
//                $("#pod").multiselect('rebuild');
//
//            }, 2, false);
//        }
    });

    $http.get('app/modifyQuotSurcharge/surcharge').success(function(datas) {
        $scope.surchargeList = datas.lGRIBean;
    }).error(function(data) {

    });
    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    // Default value for date.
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
    $scope.quotation.validFrom = today;
    $scope.quotation.validTo = today;

    $scope.searchInsert = function(quotation) {
        var error = [];
        // console.log($('#podList').selectivity('val').toString());
        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (quotation.sector == '' || quotation.sector == undefined || quotation.sector == null) {
            s1 += "<li>Service!</li>";
            error.push('sector');
        }
        if (quotation.surcharge == '' || quotation.surcharge == undefined || quotation.surcharge == null) {
            s1 += "<li>Surcharge!</li>";
            error.push('Surcharge');
        }
        if (quotation.validFrom == '' || quotation.validFrom == undefined || quotation.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('validFrom');
        }
        if (quotation.validTo == '' || quotation.validTo == undefined || quotation.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }
        // if (quotation.custCategory == '' || quotation.custCategory ==
        // undefined || quotation.custCategory == null) {
        // s1 += "<li>CustomerCategory!</li>";
        // error.push('CustomerCategory');
        // }
        // if (quotation.cust == '' || quotation.cust == undefined ||
        // quotation.cust == null) {
        // s1 += "<li>Customer!</li>";
        // error.push('Customer');
        // }

        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            $scope.objsearch = {
                serviceCode : quotation.surcharge,
                sector : (quotation.sector).toString(),
                polIso : quotation.polIso,
                pol : (quotation.pol).toString(),
                podIso : quotation.podIso,
                pod : (quotation.pod).toString(),
                validFrom : quotation.validFrom,
                surcharge : quotation.surcharge,
                validTo : quotation.validTo,
                category : quotation.custCategory,
                cust : (quotation.cust).toString(),
                quotationType : quotation.quotationType
            }

            sharedProperties.setObject($scope.objsearch);
            $location.path("/modifyQuotSurcharge/insert");
        }
    }
    $scope.searchModify = function(quotation) {
        var error = [];
        // console.log($('#podList').selectivity('val').toString());
        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (quotation.sector == '' || quotation.sector == undefined || quotation.sector == null) {
            s1 += "<li>Service!</li>";
            error.push('sector');
        }
        if (quotation.surcharge == '' || quotation.surcharge == undefined || quotation.surcharge == null) {
            s1 += "<li>Surcharge!</li>";
            error.push('Surcharge');
        }
        if (quotation.validFrom == '' || quotation.validFrom == undefined || quotation.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('validFrom');
        }
        if (quotation.validTo == '' || quotation.validTo == undefined || quotation.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }
        // if (quotation.custCategory == '' || quotation.custCategory ==
        // undefined || quotation.custCategory == null) {
        // s1 += "<li>CustomerCategory!</li>";
        // error.push('CustomerCategory');
        // }
        // if (quotation.cust == '' || quotation.cust == undefined ||
        // quotation.cust == null) {
        // s1 += "<li>Customer!</li>";
        // error.push('Customer');
        // }

        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            $scope.objsearch = {
                serviceCode : quotation.surcharge,
                sector : (quotation.sector).toString(),
                polIso : quotation.polIso,
                pol : (quotation.pol).toString(),
                podIso : quotation.podIso,
                pod : (quotation.pod).toString(),
                validFrom : quotation.validFrom,
                surcharge : quotation.surcharge,
                validTo : quotation.validTo,
                category : quotation.custCategory,
                cust : (quotation.cust).toString(),
                quotationType : quotation.quotationType
            }

            sharedProperties.setObject($scope.objsearch);
            $location.path("/modifyQuotSurcharge/modify");
        }
    }
});
app.controller('ModifyQuotSurchargeInsertCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    $scope.object = sharedProperties.getObject();
    $scope.gridata = [];
    $scope.operation = 'insert';
    if ($scope.object.pol != undefined) {

        $http.post('app/modifyQuotSurcharge/insertGRI', sharedProperties.getObject()).success(function(datas) {
            if (datas.success == true) {
                $scope.gridata = datas.lGRIBean;
            }

        }).error(function(data) {

        });

    }

    $http.post('app/modifyQuotSurcharge/defaultList', sharedProperties.getObject()).success(function(data) {
        if (data.success == true) {
            $scope.getDefaultList = data.defaultList;
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });
    $scope.data = {
        M20 : 0.0,
        M40 : 0.0,
        M45 : 0.0,
        D20 : 0.0,
        D40 : 0.0,
        D45 : 0.0,
        RI20 : 0.0,
        RI40 : 0.0,
        OOG20 : 0.0,
        OOG40 : 0.0,
        validFrom : '',
        validto : '',
        remarks : ''
    }
    // Default value for date.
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
//    $scope.data.validFrom = $scope.object.validFrom;
//    $scope.data.validTo = $scope.object.validTo;

    $scope.cancel = function() {
        $location.path("/modifyQuotSurcharge/search");

    }

    $scope.checkAll = function() {
        angular.forEach($scope.gridata, function(item) {
            if (row.jv) {
                item.select = $scope.selectAll;
            }
        });

    };

    $scope.chargescalc = function(val, data, val20, val40, val45) {
        if(val.charAt(val.length - 1)!='.'){
            data[val20] = parseFloat(val);
            data[val40] = parseFloat(2 * val);
            data[val45] = parseFloat(2 * val);            
        }
    }

    $scope.changeCheckAll = function() {

        var obj = $filter('filter')($scope.gridata, {
            select : true
        }, true);
        if (obj != undefined && obj.length > 0 && obj.length == $scope.gridata.length) {
            $scope.selectAll = true;
        } else {
            $scope.selectAll = false;
        }
    }
    $scope.insert = function() {

        $scope.modifyData = [];
        $scope.data.validFrom = $('#validFrom').val();
        $scope.data.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];

        if($scope.gridata==null || $scope.gridata=='' || $scope.gridata.length<1){
            logger.logError("No Quote Available!" );
            error.push('No Quote Available!');
        }
        
        if ($scope.data.validFrom == '' || $scope.data.validFrom == undefined || $scope.data.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('validFrom');
        }
        if ($scope.data.validTo == '' || $scope.data.validTo == undefined || $scope.data.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }

//        if ($scope.data.dateOfModification == '' || $scope.data.dateOfModification == undefined || $scope.data.dateOfModification == null) {
//            s1 += "<li>Date Of Modification!</li>";
//            error.push('Date Of Modification');
//        }
        
        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            var saveAllow = true;
            saveAllow = ($scope.data.M20+$scope.data.M40+$scope.data.M45+$scope.data.D20+$scope.data.D40+$scope.data.D45)>0? true:false;
            $scope.modifyData.push($scope.data);
            angular.forEach($scope.gridata, function(item) {
                    $scope.modifyData.push(item);
            });
            if ($scope.modifyData.length > 1) {
                if(saveAllow){
                    $scope.data.operation=$scope.operation;
                    $scope.Data = {
                        containerCharges : $scope.modifyData
                    }
                    console.log($scope.modifyData);
                    $http.post('app/modifyQuotSurcharge/grincreament', $scope.Data).success(function(datas) {

                        if (datas.success == true) {
                            logger.logSuccess("Data Saved Successfully");
                            $location.path('/modifyQuotSurcharge/search');
                        } else {
                            logger.logError("Please try again");
                        }

                    }).error(function(data) {

                    });
                }else{
                    logger.logError("Either of the container rate should be provided!");
                }
            } else {
                logger.logError("Please select atleast one quotation");
            }
        }

    }

});

app.controller('ModifyQuotSurchargeModifyCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties,$controller,$injector,toaster) {
    $scope.object = sharedProperties.getObject();
    $scope.gridata = [];
    $scope.operation = 'modify';
    if ($scope.object.pol != undefined) {

        $http.post('app/modifyQuotSurcharge/modifyGRI', sharedProperties.getObject()).success(function(datas) {
            if (datas.success == true) {
                $scope.gridata = datas.lGRIBean;
            }

        }).error(function(data) {

        });

    }

    $http.post('app/modifyQuotSurcharge/defaultList', sharedProperties.getObject()).success(function(data) {
        if (data.success == true) {
            $scope.getDefaultList = data.defaultList;
        }
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $('#validFromDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $('#validToDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $scope.data = {
        M20 : 0.0,
        M40 : 0.0,
        M45 : 0.0,
        D20 : 0.0,
        D40 : 0.0,
        D45 : 0.0,
        RI20 : 0.0,
        RI40 : 0.0,
        OOG20 : 0.0,
        OOG40 : 0.0,
        validFrom : '',
        validto : '',
        remarks : ''
    }

    // Default value for date.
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
//    $scope.data.validFrom = $scope.object.validFrom;
//    $scope.data.validTo = $scope.object.validTo;

    $scope.cancel = function() {
        $location.path("/modifyQuotSurcharge/search");
    }

    $scope.checkAll = function() {
        if ($scope.selectAll) {
            $scope.selectAll = true;
        } else {
            $scope.selectAll = false;
        }
        angular.forEach($scope.gridata, function(item) {
//            if (row.jv) {
                item.select = $scope.selectAll;
//            }
        });

    };

    $scope.chargescalc = function(val, data, val20, val40, val45) {
        if(val.charAt(val.length - 1)!='.'){
            data[val20] = parseFloat(val);
            data[val40] = parseFloat(2 * val);
            data[val45] = parseFloat(2 * val);
        }
    }

    $scope.changeCheckAll = function() {

        var obj = $filter('filter')($scope.gridata, {
            select : true
        }, true);
        if (obj != undefined && obj.length > 0 && obj.length == $scope.gridata.length) {
            $scope.selectAll = true;
        } else {
            $scope.selectAll = false;
        }
    }
    $scope.modify = function() {

        $scope.modifyData = [];
        $scope.data.validFrom = $('#validFrom').val();
        $scope.data.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];

        if($scope.gridata==null || $scope.gridata=='' || $scope.gridata.length<1){
            logger.logError("No Quote Available!" );
            error.push('No Quote Available!');
        }
        
        if ($scope.data.validFrom == '' || $scope.data.validFrom == undefined || $scope.data.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('ValidFrom');
        }
        if ($scope.data.validTo == '' || $scope.data.validTo == undefined || $scope.data.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }
        
//        if ($scope.data.dateOfModification == '' || $scope.data.dateOfModification == undefined || $scope.data.dateOfModification == null) {
//            s1 += "<li>Date Of Modification!</li>";
//            error.push('Date Of Modification');
//        }

        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            $scope.modifyData.push($scope.data);
            var saveAllow = true;
            saveAllow = ($scope.data.M20+$scope.data.M40+$scope.data.M45+$scope.data.D20+$scope.data.D40+$scope.data.D45)>0? true:false;
            angular.forEach($scope.gridata, function(item) {
                if (item.select) {
                    $scope.modifyData.push(item);
                }
            });
            if ($scope.modifyData.length > 1) {
                if(saveAllow){
                    $scope.data.operation=$scope.operation;
                    $scope.Data = {
                        containerCharges : $scope.modifyData
                    }
                    console.log($scope.modifyData);
                    $http.post('app/modifyQuotSurcharge/grincreament', $scope.Data).success(function(datas) {

                        if (datas.success == true) {
                            logger.logSuccess("Data Save Successfully");
                            $location.path('/modifyQuotSurcharge/search');
                        }else{
                            logger.logError(datas.message);
                        }

                    }).error(function(data) {

                    });
                }else{
                    logger.logError("Either of the container rate should be provided!");
                }
            } else {
                logger.logError("Please select atleast one quotation");
            }
        }

    }
    
    $scope.modifyNew = function() {

        $scope.modifyData = [];
        $scope.data.validFrom = $('#validFrom').val();
        $scope.data.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];

        if($scope.gridata==null || $scope.gridata=='' || $scope.gridata.length<1){
            logger.logError("No Quote Available!" );
            error.push('No Quote Available!');
        }
        if ($scope.data.validFrom == '' || $scope.data.validFrom == undefined || $scope.data.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('ValidFrom');
        }
        if ($scope.data.validTo == '' || $scope.data.validTo == undefined || $scope.data.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }
//        if ($scope.data.dateOfModification == '' || $scope.data.dateOfModification == undefined || $scope.data.dateOfModification == null) {
//            s1 += "<li>Date Of Modification!</li>";
//            error.push('Date Of Modification');
//        }

        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            var saveAllow = true;
            saveAllow = ($scope.data.M20+$scope.data.M40+$scope.data.M45+$scope.data.D20+$scope.data.D40+$scope.data.D45)>0? true:false;
            $scope.modifyData.push($scope.data);
            angular.forEach($scope.gridata, function(item) {
                if (item.select) {
                    $scope.modifyData.push(item);
                }
            });
            if ($scope.modifyData.length > 1) {
                if(saveAllow){
                    $scope.data.operation='Modify New'
                        $scope.Data = {
                            containerCharges : $scope.modifyData
                        }
                        $http.post('app/modifyQuotSurcharge/grincreamentCreateNew', $scope.Data).success(function(datas) {
                            if (datas.success == true) {
                                logger.logSuccess("Data Save Successfully");
                                if (datas.lGRIBean != null && datas.lGRIBean.length > 0) {
                                    $scope.popUpList = datas.lGRIBean; 
                                    ngDialog.open({
                                        scope: $scope,
                                        template: 'views/salesmarketing/pricing/modifyQuotSurcharge/modifyQuotSurchargePop',
                                        controller: $controller('popupCtrl', {
                                            $scope: $scope,
                                            $http:$http,
                                            ngDialog:ngDialog,
                                            logger:logger,
                                            $injector:$injector,
                                            toaster:toaster,
                                            $rootScope:$rootScope
                                        }),
//                                        className: 'ngdialog-theme-plain',
//                                        showClose: false,
//                                        closeByDocument: false,
//                                        closeByEscape: false,
                                    });
                                } else {
                                    $scope.cancel();
                                }
                            }else{
                                logger.logError(datas.message);
                            }

                        }).error(function(data) {

                        });
                }else{
                    logger.logError("Either of the container rate should be provided!");
                }
            } else {
                logger.logError("Please select atleast one quotation");
            }
        }

    }

});

app.controller('popupCtrl', function($scope, $state, $http, $location, sharedProperties,toaster,
        $injector,logger,ngDialog,$rootScope,$controller) {

    $scope.cancelPopup = function(){
        ngDialog.close();
        $location.path("/modifyQuotSurcharge/search");
    }
    
});
