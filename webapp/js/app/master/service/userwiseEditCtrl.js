'use strict';
app.controller('userwiseEditCtrl', function($scope, $rootScope, $http, $location, $filter, logger, $log, ngDialog, $modal, utilsService, $stateParams,validationService,toaster) {

    

    var empId = $stateParams.empId;
    console.log(empId);
   /* var employeeId = $stateParams.empName;*/

    $scope.userwisesector = {
        employee : '',
        empName : '',
        sector : '',
        mulPort : [],
        modifiedby : '',
        tables : []
    }

    $scope.userwisesector.tables = [ {
        row : []
    } ];

    $scope.tables = [];
    $scope.sectorList = [];
    $scope.globalsectorList = [];
    $scope.portList = [];
    var rowCount = 0;

    $http.post('app/userwiseSector/getEmployeeValues',empId).success(function(data) {
            console.log(data);
            if (data.success == true) {
                $scope.userwisesector.employee = data.employee;

                $scope.userwisesector.tables[0].row = data.userwisesector;
                rowCount = $scope.userwisesector.tables[0].row.length;
            } else if (data.success == false) {
                logger.logError("No record Found");
                $location.path("/service/userwisesector");
            }
        });
    

    $scope.getDropdownvalue = function() {

        $http.get('app/userwiseSector/getSector').success(function(datas) {
            $scope.sectorList = datas.sectorList;
        }).error(function(data) {
        });
        $http.get('app/userwiseSector/getPort').success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {
        });
    }

    $scope.getDropdownvalue();

    $scope.addRow = function(tables) {
        var len = tables.row.length;

        var table = {
            select : '',
            slNo : '',
            sector : '',
            mulPort : [],
            modifiedby : '',
            rowheader : []
        };

        tables.row.push(table);

    }
/*
    $scope.removeRow = function(table) {
        angular.forEach(table.row, function(row, index) {
            var check = $('#section' + index + ':checked').val();
            if (check != undefined) {
                table.row.splice(index, 1);
            }
        });

    };*/
    
    $scope.removeRow = function(table) {
        console.log(table);
        $scope.tablerow = [];
        angular.forEach(table.row, function(row, index) {
            var check = row.section;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.row = $scope.tablerow;
    };
    
    
    
    
    
    
    $scope.cancel = function() {
        $location.path("/service/userwisesector");

    };

    $scope.update = function(userwiseform,userwisesector) {
        if (new validationService().checkFormValidity($scope.userwiseform)) {
        var objWholeData = {
            'empId' : userwisesector.employee,
            'userwisesector' : userwisesector.tables[0].row

        };

        var myURL = 'app/userwiseSector/Edit';
        $http({
            url : myURL,
            data : objWholeData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            if (data) {
                logger.logSuccess("Updated Successfully");
                $location.path("/service/userwisesector");
            } else
                logger.logSuccess("Error in Update!..");
        }).error(function(data) {
            alert("Failure");
        });

    }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.userwiseform.$validationSummary), 5000, 'trustedHtml');
                       }
    };
    
});
