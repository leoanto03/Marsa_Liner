app.controller('transVolumeReportCtrl', function($scope, $rootScope, sharedProperties, validationService, toaster, $http, $location, $state, logger, $log, ngDialog, $modal, utilsService, $window, $filter, $stateParams) {

    $scope.translo = {
        vessel : '',
        voyage : '',
        todate : '',
        port : '',
        customer : '',
        vessel : '',
        fromdate : '',
        exvoyage : '',
        exvessel : '',
        portIso:''
    }

    $scope.reset = function() {
        $scope.translo = {
            vessel : '',
            voyage : '',
            todate : '',
            port : '',
            customer : '',
            vessel : '',
            fromdate : '',
            exvoyage : '',
            exvessel : '',
            portIso:''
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
    $('#fromdateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $('#todateDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    $scope.excel = function() {
        var d = new Date();
        var n = d.getMinutes();
        var s = d.getSeconds();
        var mon = Number(d.getMonth()) + 1;
        var day = d.getDate();
        var yr = d.getFullYear();
        var ms = d.getMilliseconds();
        $scope.filename = "TransVolumeReport" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms + ".xls";

        $scope.translo.filename = "TransVolumeReport" + day + "" + mon + "" + yr + "" + n + "" + s + "" + ms;

        $scope.translo.todate = $('#todate').val();
        $scope.translo.fromdate = $('#fromdate').val();
        $http.post('app/transcontdetail/getTransVolumeReport', $scope.translo).success(function(datas) {
            $('#exportXl').remove();
            $('.excelfile').append('<div id="exportXl"></div>');
            var file = '<a id="tbExcelExport" stype="display:none" href="filePath/' + $scope.filename + '" download="' + $scope.filename + '"></a>'

            $('#exportXl').append(file);
            $("#tbExcelExport").bind('click', function() {
            });
            $('#tbExcelExport').simulateClick('click');

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.vesselList = [];
    $scope.customerList = [];
    $scope.exvoyageList = [];
    $scope.dropdown = function() {

        $http.get('app/Quotation/getMloMaster').success(function(datas) {
            $scope.customerList = datas.lQuotationBean;

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
            console.log($scope.vesselList);
        });
        $http.get('app/Quotation/getPort').success(function(datas) {
            $scope.portList = datas.lQuotationBean;
        }).error(function(data) {

        });

    }
    $scope.dropdown();
    $scope.$watch('translo.vessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.portList = [];
            $scope.translo.port = '';
            $scope.voyageList = [];
            $scope.translo.voyage = '';
          
            $http.get('app/commonUtility/voyageList?vesselCode='+newValue).success(function(data) {
                $scope.voyageList = data;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            $scope.portList = [];
            $scope.translo.port = '';
            $scope.voyageList = [];
            $scope.translo.voyage = '';
            
        }
    });

    $scope.$watch('translo.exvessel', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {

            $scope.exvoyageList = [];
            $scope.translo.exvoyage = '';
            $http.post('app/transcontcost/voyage', newValue).success(function(data) {
                $scope.exvoyageList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        } else {
            $scope.exvoyageList = [];
            $scope.translo.exvoyage = '';
        }
    });
    $http.post('app/transcontcost/voyageportIso').success(function(data) {
        $scope.portIsoList = data.commonUtilityBean;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    $scope.$watch('translo.voyage', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            $scope.portList = [];
           
            $scope.translo.portIso = '';
            $http.post('app/transcontcost/voyageport', newValue).success(function(data) {
                $scope.portList = data.commonUtilityBean;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
            
        } else {
            $scope.portList = [];
            $scope.translo.port = '';
            
        }
    });

});
