'use strict';
app.controller('vesselSectorAddCtrl', function($injector, $scope, $rootScope, $timeout, $http, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties,validationService,toaster) {

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });


    var sharedObject = {};
    sharedObject = sharedProperties.getObject();

    $scope.sectorList = [];
    $scope.vesselList = [];
    $scope.slotList = [];
    $scope.customerList = [];

    $scope.checked = false;

    $scope.vesselSectorData = {
        vesselName : '',
        sector : '',
        vesselCapacity : '',
        vesselCode : '',
        vesFromDate : '',
        vesToDate : '',
        priFromDate : '',
        priToDate : '',
        totalCapacity : '',
        totalWeight : '',
        totalImcoCapacity : '',
        totalReferCapacity : '',
        oogCapacity :'',
        isEdit : false,
        vesselTab : [],
        priorityTab:[],
        serviceId : '',
        ebAllocation:0,
        wbAllocation:0,
        nbAllocation:0,
        sbAllocation:0,
        ebAllocationWeight:0,
        wbAllocationWeight:0,
        nbAllocationWeight:0,
        sbAllocationWeight:0
    };

    $scope.loadTable = function() {

        var table = {};
        var table1 ={};
        table = {
            slNo : '',
            select : '',
            mloCode : '',
            capacity : '',
            totalTeus :'',
            percentage : '',
            weight : '',
			nhsmoves:''

        } ;

        table1 = {
            slNo : '',
            select : '',
            mloCode : '',
            polCode : '',
            capacity : '',
            totalTeus :'',
            percentage : '',
            weight : ''

        } ;


        $scope.vesselSectorData.vesselTab.push(table);
        $scope.vesselSectorData.priorityTab.push(table1);
    }

    $scope.loadTable();

    $scope.vesselSectorData.isEdit = false;
    var serviceId = $location.search().serviceId;
    if(serviceId !=""&& serviceId!=undefined){
    $scope.vesselSectorData.serviceId = $location.search().serviceId;
    $http.get('app/vesselSector/edit/'+serviceId).success(function(result) {
        if (result.edit == false) {
            logger.logError("Please Try Again");
            } else {
                $scope.vesselSectorData.isEdit = true;
                $scope.vesselSectorData.sector = result.sector;
                $scope.vesselSectorData.vesselCode = result.vesselCode;
                $scope.vesselSectorData.totalWeight = result.totalWeight;
                $scope.vesselSectorData.totalReferCapacity = result.totalReferCapacity;
                $scope.vesselSectorData.totalImcoCapacity = result.totalImcoCapacity;
                $scope.vesselSectorData.oogCapacity = result.oogCapacity;
                $scope.vesselSectorData.totalCapacity = result.totalCapacity;
                $scope.vesselSectorData.vesFromDate = result.vesselTab[0].vesFromDate;
                $scope.vesselSectorData.vesToDate = result.vesselTab[0].vesToDate;
                $scope.vesselSectorData.vesselTab = result.vesselTab;
                $scope.vesselSectorData.ebAllocation = result.ebAllocation;
                $scope.vesselSectorData.wbAllocation = result.wbAllocation;
                $scope.vesselSectorData.nbAllocation = result.nbAllocation;
                $scope.vesselSectorData.sbAllocation = result.sbAllocation;
                $scope.vesselSectorData.ebAllocationWeight = result.ebAllocationWeight;
                $scope.vesselSectorData.wbAllocationWeight = result.wbAllocationWeight;
                $scope.vesselSectorData.nbAllocationWeight = result.nbAllocationWeight;
                $scope.vesselSectorData.sbAllocationWeight = result.sbAllocationWeight;
                if (result.priorityTab != null) {
                    $scope.vesselSectorData.priFromDate = result.priorityTab[0].priFromDate;
                    $scope.vesselSectorData.priToDate = result.priorityTab[0].priToDate;
                    $scope.vesselSectorData.priorityTab = result.priorityTab;
                }
            }
    }).error(function(result) {
        console.log("data" + result);
    });
   }


    
   
    // Drop Down Functionality

    $scope.getDropdownvalue = function() {
        $http.get('app/vesselSector/getSector').success(function(datas) {
            $scope.sectorList = datas.sectorList;
        }).error(function(data) {

        });

        $http.get('app/vesselSector/getSlotAccount').success(function(datas) {
            $scope.slotAccountList = datas.slotAccountList;
        }).error(function(data) {

        });

        $http.get('app/vesselSector/getCustomer').success(function(datas) {
            $scope.customerList = datas.customerList;
        }).error(function(data) {

        });


        $http.get('app/vesselSector/getPol').success(function(datas) {
            $scope.polList = datas.polList;
        }).error(function(data) {

        });
        //getvessel
        $http.get('app/vesselSector/getVessel').success(function(datas) {
            $scope.vesselList = datas.vesselList;
        }).error(function(data) {

        });


    };

    $scope.getDropdownvalue();


    $scope.$watch('vesselSectorData.vesselCode', function(newValue, oldValue) {
       // $scope.vesselSectorData.vesselCode = '';
        $scope.vesselSectorData.vesselCapacity = '';
        $scope.capacityList = [];
        if(newValue != ''){
            $scope.onChangeVesselCapacity($scope.vesselSectorData.vesselCode);
        }
    });

    $scope.onChangeVesselCapacity = function(vesselCode) {
        $http.post('app/vesselSector/getCapacity',vesselCode).success(function(data) {
           $scope.capacityList = data.capacityList;
           $scope.vesselSectorData.vesselCapacity = data.capacityList[0].id;
        })
    }




    $scope.addRow = function(vesselTab) {
//    debugger;
        var table = {
                slNo : '',
                select : '',
                mloCode : '',
                capacity : '',
                totalTeus :'',
                percentage : '',
                weight : '',
				nhsmoves:''
        };

        vesselTab.push(table);
        $scope.getDropdownvalue();

    }



    $scope.addRowPriority = function(priorityTab) {

        var table1 = {
                slNo : '',
                select : '',
                mloCode : '',
                polCode : '',
                capacity : '',
                totalTeus :'',
                percentage : '',
                weight : ''
        };
        priorityTab.push(table1);
        $scope.getDropdownvalue();
    }

    $scope.removeRow = function(table) {
//        debugger;
        $scope.tablerow=[];
        angular.forEach(table, function(table, index) {
            var check =table.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "" ) {
                $scope.tablerow.push(table);
            }else{
                
            }
        });
        $scope.vesselSectorData.vesselTab=$scope.tablerow;
    };
    
    

    $scope.removePriRow = function(table) {
        $scope.tablerow=[];
        angular.forEach(table, function(table, index) {
            var check =table.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "" ) {
                $scope.tablerow.push(table);
            }else{

            }
        });
        $scope.vesselSectorData.priorityTab=$scope.tablerow;
    };


    // Validation for Vessel Capacity for allowing decimal with 2 digits after
    // point.
    $scope.$watch('vesselSectorData.capacity', function(newValue, oldValue) {
        var index_dot, arr = String(newValue).split("");
        if (arr.length == undefined)
            return;
        else if (arr.length === 0)
            return;
        else if (arr.length === 1 && (arr[0] == '' || arr[0] === '.'))
            return;
        else if (arr.length === 2 && newValue === '.')
            return;
        else if ((newValue != undefined && newValue != '' && isNaN(newValue)) || ((index_dot = String(newValue).indexOf('.')) != -1 && String(newValue).length - index_dot > 3)) {
            $scope.vesselSectorData.capacity = oldValue;

        }
    });

    
    /*********** Save , Edit, Update ,Delete Functionality **********/

    //Cancel Functionality
    $scope.cancel = function() {
        $location.path("vessel/service");
    };

       if ($scope.vesselSectorData.isEdit) {
//        $scope.FetchingValues(sharedObject);
    }

    // save Functionality

    $scope.save = function(vesselSectorForm,vesselSectorData) {
//        debugger;
      
     
     
        if (new validationService().checkFormValidity(vesselSectorForm)) {
            
            var totteus =0;
            angular.forEach(vesselSectorData.vesselTab, function(vesselTab, index) {
                totteus = totteus + Number(vesselTab.totalTeus);
            })
            
            angular.forEach(vesselSectorData.priorityTab, function(priorityTab, index) {
                if((priorityTab.mloCode != null && priorityTab.mloCode == "") && (priorityTab.polCode != "" || priorityTab.totalTeus != "" || priorityTab.weight != "" || priorityTab.percentage != ""  )){
                    logger.logError("Please Choose Customer");
                }
                else if ( vesselSectorData.totalCapacity != totteus ){
                    logger.logError("Total Capacity  " + vesselSectorData.totalCapacity +" is not equal to sum total teus "+totteus+" allocated . Record cannot be updated " );
                }
                else {
           
        var objWholeData = {
                'sector' : vesselSectorData.sector,
                'vesselCode' : vesselSectorData.vesselCode,
                'vesselCapacity' : vesselSectorData.vesselCapacity,
                'oogCapacity' : vesselSectorData.oogCapacity,
                'totalCapacity' : vesselSectorData.totalCapacity,
                'totalImcoCapacity' : vesselSectorData.totalImcoCapacity,
                'totalReferCapacity' : vesselSectorData.totalReferCapacity,
                'totalWeight' : vesselSectorData.totalWeight,
                'priFromDate' : vesselSectorData.priFromDate,
                'priToDate' : vesselSectorData.priToDate,
                'vesFromDate' : vesselSectorData.vesFromDate,
                'vesToDate' : vesselSectorData.vesToDate,
                'vesselTab' : vesselSectorData.vesselTab,
                'priorityTab' : vesselSectorData.priorityTab,
                'ebAllocation':vesselSectorData.ebAllocation,
                'wbAllocation':vesselSectorData.wbAllocation,
                'nbAllocation':vesselSectorData.nbAllocation,
                'sbAllocation':vesselSectorData.sbAllocation,
                'ebAllocationWeight':vesselSectorData.ebAllocationWeight,
                'wbAllocationWeight':vesselSectorData.wbAllocationWeight,
                'nbAllocationWeight':vesselSectorData.nbAllocationWeight,
                'sbAllocationWeight':vesselSectorData.sbAllocationWeight
            };
        console.log("Add Data");
        console.log(objWholeData);
        var myURL = 'app/vesselSector/add';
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
                logger.logSuccess("Saved Successfully");
                $location.path("/vessel/service");
            } else
                logger.logError("Added Failed, Already Exist");
        }).error(function(data) {
           console.log("Error");
        });
                }
                })
    }else{
        toaster.pop('error', "Please fill the required fields",
                logger.getErrorHtmlNew(vesselSectorForm.$validationSummary), 5000, 'trustedHtml');
                   }
     
            
        
    };


    //Update Functionality

    $scope.update = function(vesselSectorForm,vesselSectorData) {
        if (new validationService().checkFormValidity($scope.vesselSectorForm)) {
            
            var totteus =0;
            angular.forEach(vesselSectorData.vesselTab, function(vesselTab, index) {
                totteus = totteus + Number(vesselTab.totalTeus);
            })
            
            angular.forEach(vesselSectorData.priorityTab, function(priorityTab, index) {
                if((priorityTab.mloCode == "") && (priorityTab.polCode != "" || priorityTab.totalTeus != "" || priorityTab.weight != "" || priorityTab.percentage != ""  )){
                    logger.logError("Please Choose Customer");
                }else if ( vesselSectorData.totalCapacity != totteus ){
                    logger.logError("Total Capacity  " + vesselSectorData.totalCapacity +" is not equal to sum total teus "+totteus+" allocated . Record cannot be updated " );
                }
                else {
        var objWholeData = {
                'serviceId' : vesselSectorData.serviceId,
                'sector' : vesselSectorData.sector,
                'vesselCode' : vesselSectorData.vesselCode,
                'vesselCapacity' : vesselSectorData.vesselCapacity,
                'oogCapacity' : vesselSectorData.oogCapacity,
                'totalCapacity' : vesselSectorData.totalCapacity,
                'totalImcoCapacity' : vesselSectorData.totalImcoCapacity,
                'totalReferCapacity' : vesselSectorData.totalReferCapacity,
                'totalWeight' : vesselSectorData.totalWeight,
                'priFromDate' : vesselSectorData.priFromDate,
                'priToDate' : vesselSectorData.priToDate,
                'vesFromDate' : vesselSectorData.vesFromDate,
                'vesToDate' : vesselSectorData.vesToDate,
                'vesselTab' : vesselSectorData.vesselTab,
                'priorityTab' : vesselSectorData.priorityTab,
                'ebAllocation':vesselSectorData.ebAllocation,
                'wbAllocation':vesselSectorData.wbAllocation,
                'nbAllocation':vesselSectorData.nbAllocation,
                'sbAllocation':vesselSectorData.sbAllocation,
                'ebAllocationWeight':vesselSectorData.ebAllocationWeight,
                'wbAllocationWeight':vesselSectorData.wbAllocationWeight,
                'nbAllocationWeight':vesselSectorData.nbAllocationWeight,
                'sbAllocationWeight':vesselSectorData.sbAllocationWeight
            };
        console.log("Update Data");
        console.log(objWholeData);
        
        
        var myURL = 'app/vesselSector/update';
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
                $location.path("/vessel/service");
            } else
                logger.logError("Update Unsuccessfull !..");
        }).error(function(data) {
            alert("Failure");
        });


        }
            })
            }else{
            toaster.pop('error', "Please fill the required fields",
                    logger.getErrorHtmlNew($scope.vesselSectorForm.$validationSummary), 5000, 'trustedHtml');
                       }

    };

});