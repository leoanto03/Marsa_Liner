'use strict';
app.controller('serviceAllocationAddCtrl', function($scope, $rootScope, $http, $location, $filter, logger, $log, ngDialog, $modal, utilsService, $stateParams, sharedProperties, validationService, toaster) {

   

        $scope.serviceallocation = {
        service : '',
        tables : []
    }
        $scope.serviceallocationValidateData = {
                isEdit : false
            };
  
        $scope.slaprow = {
          slot : '',
          tons : '',
          tues : ''
        };
        
    $scope.tables = [];
    $scope.slottable = [];
    $scope.serviceList = [];
    $scope.vaoList = [];
    $scope.vesselList = [];


    $scope.loadTable = function() {
        var table = {};
        table.row = [ {
            select : '',
            vessel : '',
            vao : '',
            cpty : '',
            ton :'',
            slottable : []
        } ];
    
        $scope.serviceallocation.tables.push(table);

    }
    
    

    $scope.addRow = function(tables) {
        var len = tables.row.length;

        var table = {
            select : '',
            vessel : '',
            vao : '',
            cpty : '',
            ton : '',
            slottable : [],
            rowheader : []
        };

        tables.row.push(table);
      
    }

   
    $scope.addSlot = function(row) {
        console.log(row.slottable);
        if(row.slottable.length==0){
            row.slottable=[{slotdetails:[]}];
        }
        var slottables = {};
        slottables.subrow = [ {
            select : '',
            slot : '',
           tons : '',
           tues : ''
        }];
       
        row.slottable[0].slotdetails.push(slottables);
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
    

    $scope.removeSlot = function(table) {
        console.log(table);
        $scope.tablerow = [];
        angular.forEach(table.slabrow, function(slabrow, index) {
            var check = slabrow.section;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(slabrow);
            } else {

            }
        });
        table.slabrow = $scope.tablerow;
    };
    
    
    
    
    // Drop Down Functionality

    $scope.getDropdownvalue = function() {
        $http.get('app/serviceallocation/getService?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.serviceList = datas;
           }).error(function(datas) {
        });
        $http.get('app/serviceallocation/getVessel').success(function(datas) {
            $scope.vesselList = datas;
           }).error(function(datas) {
        });
        $http.get('app/serviceallocation/getVao').success(function(datas) {
            $scope.vaoList = datas;
            console.log(datas);
           }).error(function(datas) {
        });
    }
    $scope.getDropdownvalue();
    
    
    $scope.cancel = function() {
        $location.path("/customerservice/serviceallocation");
    };

    
    $scope.onSubmit = function(serviceallocationTab, serviceallocationValidateData,serviceallocationform) {
        if (new validationService().checkFormValidity($scope.serviceallocationform)) { 
        if (serviceallocationValidateData.isEdit == false) {
        var objWholeData = {
            'service' : serviceallocationTab.service,
            'serviceallocation' : serviceallocationTab.tables[0].row
        };
     

       var myURL = 'app/serviceallocation/add';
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
                $location.path("/customerservice/serviceallocation");
            } else
                logger.logSuccess("Added Failed");
        }).error(function(data) {
            alert("Failure");
        });
    
    }else {
        var objWholeData = {
                'service' : serviceallocationTab.service,
                'serviceallocation' : serviceallocationTab.tables[0].row
            };
        
        console.log(objWholeData);
        
        var myURL = 'app/serviceallocation/update';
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
                    $location.path("/customerservice/serviceallocation");
                } else
                    logger.logSuccess("Updated Failed");
            }).error(function(data) {
                alert("Failure");
            });
    }
    }else{
        toaster.pop('error', "Please fill the required fields",
                logger.getErrorHtmlNew($scope.serviceallocationform.$validationSummary), 555000, 'trustedHtml');
                   }
    
    };
    $scope.loadTable();
    
    
/***********************************/
    // Edit functionality
    
  
    var serviceCode = $location.search().serviceCode;
    if(serviceCode == undefined){
         $scope.serviceallocationValidateData.isEdit=false;
     }else {
    $http.post('app/serviceallocation/edit',serviceCode).success(function(result) {
        if (result.isEdit == false) {
            logger.logError("Please Try Again");
        } else {
           $scope.serviceallocationValidateData.isEdit=true;
           $scope.serviceallocation.service = result.service;
           $scope.serviceallocation.tables[0].row = result.serviceallocation; 
           angular.forEach(result.serviceallocation, function(row, index) {

               $scope.serviceallocation.tables[0].row[index].slottable[0].slotdetails=row.slottable;
       });
       
        }
    }).error(function(data) {
        console.log("data" + data);
    });
     }

});




