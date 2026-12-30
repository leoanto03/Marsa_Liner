app.controller('FlsQuotesReportCtrl', function($scope, $rootScope, $http, logger, $log, ngDialog, $timeout, $modal, $location, $filter, utilsService, sharedProperties) {
    
    $scope.quotation={
            pol:'',
            pod:'',
            validFrom:'',
            validTo:''
    }
    $scope.reportData='';
    $http.get('app/Quotation/getPort').success(function(datas) {
        $scope.portList = datas.lQuotationBean;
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
    $scope.search = function(quotation) {
        quotation.validFrom = $('#validFrom').val();
        quotation.validTo = $('#validTo').val();
        var s1 = '';
        s1 += "<h6>Enter The Following Invalid Fields</h6>";
        "<ul>"
        var error = [];
        if (quotation.pol == '' || quotation.pol == undefined || quotation.pol == null) {
            s1 += "<li>POL!</li>";
            error.push('pol');
        }
        if (quotation.pod == '' || quotation.pod == undefined || quotation.pod == null) {
            s1 += "<li>POD!</li>";
            error.push('pod');
        }
        if (quotation.validFrom == '' || quotation.validFrom == undefined || quotation.validFrom == null) {
            s1 += "<li>Valid From!</li>";
            error.push('validFrom');
        }
        if (quotation.validTo == '' || quotation.validTo == undefined || quotation.validTo == null) {
            s1 += "<li>Valid To!</li>";
            error.push('ValidTo');
        }
        if (error.length > 0) {
            "</ul>"
            logger.logError("\n" + s1);
            s1 = "";

        } else if (error.length == 0) {
            $scope.objsearch = {                   
                    pol : quotation.pol.id,
                    pod : quotation.pod.id,
                    validFrom : quotation.validFrom,                   
                    validTo : quotation.validTo
                }  
            $scope.reportData='';
            $http.post('app/flsQuotesReport/getReportData',  $scope.objsearch).success(function(datas) {
                if (datas.success == true) {
                    $scope.reportData=datas.objMLOWiseQuotationBean;
                console.log(datas.objMLOWiseQuotationBean);
                }

            }).error(function(data) {

            });

            
        }
    }
});