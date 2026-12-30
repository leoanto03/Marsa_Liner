'use strict';
app.controller('GRISearchCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    $scope.sectorList = [];
    $scope.port = [];
    $scope.surchargeList = [];
    $scope.quotation = {
        sector : '',
        pol : '',
        pod : '',
        validFrom : '',
        surcharge : '',
        validTo : ''
    }

    $scope.dropdown = function() {
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.sectorList = datas.commonUtilityBean;
        }).error(function(data) {

        });

        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.port = datas.lQuotationBean;
            $('#polList').selectivity({
                items : $scope.port,
                multiple : true,
                placeholder : ''
            });
            $('#podList').selectivity({
                items : $scope.port,
                multiple : true,
                placeholder : ''
            });

        }).error(function(data) {

        });

        $scope.$watch('quotation.sector', function(newValue, oldValue) {
            if (newValue != '' && newValue != undefined) {
                $http.post('app/Quotation/getServicePort', newValue.id).success(function(data) {
                    var spans = $('.selectivity-multiple-selected-item');
                    spans.empty();

                    $('#polList').selectivity('val', []);
                    $('#podList').selectivity('val', []);

                    $('#polList').selectivity({
                        items : data,
                        multiple : true,
                        placeholder : ''
                    });
                    $('#podList').selectivity({
                        items : data,
                        multiple : true,
                        placeholder : ''
                    });

                }).error(function(data) {

                });

            } else {
                $('#polList').selectivity({
                    items : $scope.port,
                    multiple : true,
                    placeholder : ''
                });
                $('#podList').selectivity({
                    items : $scope.port,
                    multiple : true,
                    placeholder : ''
                });
            }
        });

        $http.get('app/generalRateIncreament/surcharge').success(function(datas) {
            $scope.surchargeList = datas.lGRIBean;
        }).error(function(data) {

        });
        $('#validFromDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
        });

        $('#validToDate').datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime: false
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
     //   $scope.quotation.validFrom = today;
     //   $scope.quotation.validTo = today;
    }

    $scope.dropdown();

    $scope.search = function(quotation) {
        var error = [];
        console.log($('#podList').selectivity('val').toString());
        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
      
            $scope.objsearch = {
                sector : quotation.sector.id,
                pol : $('#polList').selectivity('val').toString(),
                pod : $('#podList').selectivity('val').toString(),
                validFrom : quotation.validFrom,
                surcharge : quotation.surcharge.id,
                validTo : quotation.validTo,
                serviceCode : quotation.surcharge.text
            }

            sharedProperties.setObject($scope.objsearch);
            $location.path("/gri/submit");
        }
    
});
app.controller('GRISubmitCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    $scope.object = sharedProperties.getObject();
    $scope.gridata = [];
    if ($scope.object.pol != undefined) {

        $http.post('app/generalRateIncreament/modifyGRI', sharedProperties.getObject()).success(function(datas) {
            if (datas.success == true) {
                $scope.gridata = datas.lGRIBean;
            }

        }).error(function(data) {

        });

    }

    $scope.data = {
        M20 : 0.00,
        M40 : 0.00,
        M45 : 0.00,
        D20 : 0.00,
        D40 : 0.00,
        D45 : 0.00,
        RI20 : 0.00,
        RI40 : 0.00,
        OOG20 : 0.00,
        OOG40 : 0.00
    }
    $scope.cancel = function() {
        $location.path("/gri/search");
    }

    $scope.checkAll = function() {
        if ($scope.selectAll) {
            $scope.selectAll = true;
        } else {
            $scope.selectAll = false;
        }
        angular.forEach($scope.gridata, function(item) {
            item.select = $scope.selectAll;
        });

    };

    $scope.chargescalc = function(val, data, val20, val40, val45) {

        data[val20] = parseFloat(val);
        data[val40] = parseFloat(2 * val);
        data[val45] = parseFloat(2 * val);
    }

    
    
    $scope.changeCheckAll = function() {
        $scope.selectAll = true;
        angular.forEach($scope.gridata, function(item) {
            if (!item.select) {
                $scope.selectAll = false;
                return false;
            }
        });

    
    }
    $scope.modify = function() {

        $scope.modifyData = [];
        
        angular.forEach($scope.gridata, function(item) {
            if (item.select) {
                
                item.M20=$scope.data.M20;
                item.M40=$scope.data.M40;
                item.M45=$scope.data.M45;
                item.D20=$scope.data.D20;
                item.D40=$scope.data.D40;
                item.D45=$scope.data.D45;
                
                $scope.modifyData.push(item);
                
            }
        });
        if ($scope.modifyData.length > 1) {

            $scope.Data = {
                containerCharges : $scope.modifyData
            }
            console.log($scope.modifyData);
            $http.post('app/generalRateIncreament/grincreament', $scope.Data).success(function(datas) {

                logger.logSuccess("Saved successfully");

            }).error(function(data) {

            });

        }else{
            logger.logError("Please select atleast one quotation");
        }

    }

});
