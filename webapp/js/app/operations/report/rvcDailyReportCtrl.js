'use strict';
app.controller('dailyReportCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog, utilsService, $state, sharedProperties, $window, $stateParams) {
    $scope.rowCollection = [];
    $scope.rvcDailyReport = {
        companyCode : 'C0000',
        selectedDate : '',
        fromDate : '',
        toDate : '',
        year : '',
        week : '',
    }
    
    
    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
        calendarWeeks : true
    });

    $('#tb_fromDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    $('#tb_toDate').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    });

    var d = new Date();
    var currentYear = d.getFullYear();

    $scope.getDropdownvalue = function() {
        console.log("company");
        $http.post('app/dashboard/getUserObj').success(function(datas){
            $scope.companyCode =datas.companyCode ;
            $scope.companyCountry=datas.companyCountry;
            if($scope.companyCode =='C0001'){
                $http.get('app/RVCdailyReport/getCompany').success(function(datas) {
                    console.log("company list");
                    console.log(datas);
                    $scope.companyList = datas.lRVCdailyReportBean;
                }).error(function(data) {
                });
            }else{
                var data={id:$scope.companyCode, text:$scope.companyCountry};
                $scope.companyList=[];
                $scope.companyList.push(data);
                $scope.rvcDailyReport.companyCode =datas.companyCode;
            }
        }).error(function(data) {
        });
      

        $http.get('app/RVCdailyReport/getYear').success(function(datas) {
            console.log("year list");
            console.log(datas);
            $scope.yearList = datas.yearList;
            // alert(currentYear);
            $scope.rvcDailyReport.year = currentYear + '';
        }).error(function(data) {
        });

        $scope.weekList = [];
        for (var i = 1; i <= 53; i++) {
            var week = {};
            if (i < 10) {
                week.id = '0' + i;
            } else {
                week.id = '' + i;
            }
            week.text = '' + i;
            $scope.weekList.push(week);
        }

        /*
         * $scope.yearList=[]; for(var i=2010;i<=2025;i++){ var year={};
         * year.id=i; year.text=''+i; $scope.yearList.push(year); }
         */
        console.log($scope.weekList);
    }
    $scope.getDropdownvalue();
    
      $scope.exportRVCreport = function(rvcDailyReport) {
          $scope.rvcDailyReport.fromDate = $('#fromDate').val();
          $scope.rvcDailyReport.toDate = $('#toDate').val();
        
        $http.post('app/RVCdailyReport/ExcelRVCReport', $scope.rvcDailyReport).success(function(data) {
            if (data.success == true) {
                $("#excelExportCompdate").bind('click', function() {
                });
                $('#excelExportCompdate').simulateClick('click');
                logger.logSuccess("Exported successfully!");
            } else {
                logger.logError("Failed to Export!..");
            }

        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    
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
    
    $scope.reset = function() {
        $scope.rvcDailyReport = {
            companyCode : 'C0000',
            selectedDate : '',
            fromDate : '',
            toDate : '',
            year : '',
            week : ''

        }
        $('#fromDate').val('');
        $('#toDate').val('');
        $scope.rvcDailyReport.year = currentYear;
    }
});