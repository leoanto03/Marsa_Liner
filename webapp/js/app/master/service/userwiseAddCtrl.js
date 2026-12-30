'use strict';
app.controller('userwiseAddCtrl', function($scope, $rootScope, $http, $location, $filter, logger, $log, ngDialog, $modal, utilsService, $stateParams,validationService,toaster) {

    /*var employeeId = $stateParams.empName;*/

    $scope.userwisesector = {
        employee : '',
        tables : []
    }
    $scope.tables = [];
    $scope.sectorList = [];
    $scope.globalsectorList = [];
    $scope.portList = [];
    

    $scope.getDropdownvalue = function() {
        $http.get('app/userwiseSector/getSector').success(function(datas) {
            $scope.sectorList = datas.sectorList;
            console.log(datas.sectorList);
        }).error(function(data) {
        });
        $http.get('app/userwiseSector/getPort').success(function(datas) {
            $scope.portList = datas;
        }).error(function(data) {
        });
    }
    $scope.getDropdownvalue();
    
    $scope.loadTable = function() {
        var table = {};
        table.row = [ {
            select : '',
            slNo : '',
          /*  employee : employeeId,*/
            sector : '',
            mulPort : [],
            createdBy : '',
            rowheader : []
        } ];
        $scope.userwisesector.tables.push(table);
    }

    $scope.addRow = function(tables) {
        var len = tables.row.length;

        var table = {
            select : '',
            slNo : '',
           /* employee : employeeId,*/
            sector : '',
            mulPort : [],
            createdBy : '',
            rowheader : []
        };

        tables.row.push(table);
    }


    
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
 
    
   
    
    
    
    $scope.employeeList= [];
    $scope.getDropdownvalue = function() {
        $http.get('app/userwiseSector/getEmployee').success(function(datas) {
            $scope.employeeList = datas.employeeList;
    });
    }
    $scope.getDropdownvalue();
    

    $scope.cancel = function() {
        $location.path("/service/userwisesector");
    };

    $scope.save = function(userwiseform,userwisesector) {
        
        if (new validationService().checkFormValidity($scope.userwiseform)) {
        console.log(userwisesector);
        $('#focusPort').focus();
        var objWholeData = {
            'empId' : userwisesector.employee,
            'userwisesector' : userwisesector.tables[0].row
        };

       var myURL = 'app/userwiseSector/add';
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
                logger.logSuccess("Added Successfully");
                $location.path("/service/userwisesector");
            } else
                logger.logSuccess("Error in Save!");
        }).error(function(data) {
        });
        }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.userwiseform.$validationSummary), 5000, 'trustedHtml');
                       }
    };

    $scope.loadTable();

});
