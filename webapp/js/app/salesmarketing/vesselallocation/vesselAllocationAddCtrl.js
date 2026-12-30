'use strict';
app.controller('vesselAllocationAddCtrl', function($scope,$filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog) {
    
    $scope.slotList = [];
    $scope.portList = [];
    
    //Get Slot
    $http.get('app/vesselallocation/slot').success(function(data) {
         $scope.slotList = data.slotList;
     }).error(function(data) {
         logger.logError("Error Please Try Again");
     });
    
    //Get Vessel dropDown
    $http.get('app/vesselallocation/vessel?formCode='+$('#form_code_id').val()).success(function(data) {
        $scope.vesselList = data.vesselList;
    });
    
    $scope.$watch('vesselAllocationobj.vesselCode', function(newValue, oldValue) {
        $scope.vesselAllocationobj.charterTermsVoyage = ''
        $scope.vesselAllocationobj.sectorName = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVessel($scope.vesselAllocationobj.vesselCode);
        }
    });
    
    //Get Voyage dropDown
    $scope.onChangeVessel = function(vesselCode) {
        $http.get('app/commonUtility/voyageList?vesselCode='+vesselCode).success(function(data) {
            $scope.voyageList = data;
        });
    };
    
    $scope.$watch('vesselAllocationobj.charterTermsVoyage', function(newValue, oldValue) {
        $scope.vesselAllocationobj.sectorName = ''
        if(newValue != ''){
            $scope.onChangeVoyage($scope.vesselAllocationobj.charterTermsVoyage);
            $scope.getPort($scope.vesselAllocationobj.charterTermsVoyage);
        }
    });
    
    //getService  
    $scope.onChangeVoyage = function(voyageNo) {
        $http.post('transbooking/request/service', voyageNo).success(function(data) {
            $scope.vesselAllocationobj.sectorName = data.serviceList[0].id;
            
        }).error(function(data) {
        });
    };
    
    $scope.getPort = function(charterTermsVoyage) {
        console.log(charterTermsVoyage);
        $http.post('app/vesselallocation/port', charterTermsVoyage).success(function(data) {
            console.log(data.portList);
            $scope.polList = data.portList;
            $scope.podList = data.portList;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });        
    };
    
    $scope.vesselAllocationValidate={
            isEdit:false
    }
    
    $scope.vesselAllocationobj = {
        vesselCode : '',
        charterTermsVoyage : '',
        sectorName : '',
        tables : []
    };

    $scope.tables = [];
    $scope.loadTable = function() {

        var table = {};
        table.row = [ {
            pol : '',
            pod : '',
            slotName : '',
            teus : '',
            rateteus : '',
            weight : '',
            rateweight :''            
        } ];

        $scope.vesselAllocationobj.tables.push(table);
    }
    
    $scope.loadTable();

    $scope.addRow = function(tables) {
        var len = tables.row.length;

        var table = {
                pol : '',
                pod : '',
                slotName : '',
                teus : '',
                rateteus : '',
                weight : '',
                rateweight :'',
        };

        tables.row.push(table);
    }
    
    $scope.vesselAllocationobjClear = {};

    $scope.cancel = function() {
        $scope.vesselAllocationobj = angular.copy($scope.vesselAllocationobjClear);
        $state.go('app.salesmarketing.vesselallocation');
    }
    
    $scope.save = function(vesselAllocationForm,vesselAllocationobj,vesselAllocationValidate) {
        
        var isValid=true;
        var warningMsg="";
        
        console.log(vesselAllocationobj.tables[0].row);
        
        if($scope.vesselAllocationobj.vesselCode == ''){
            warningMsg="<li>Please Select Vessel!</li>";
            isValid=false;
        }
        if($scope.vesselAllocationobj.charterTermsVoyage == ''){
            warningMsg+="<li>Please Select Voyage!</li>";
            isValid=false;
        }
        
        if(isValid){
            
            var addRowData = vesselAllocationobj;
            
            var objWholeData = {
                'vesselCode' : vesselAllocationobj.vesselCode,
                'charterTermsVoyage' : vesselAllocationobj.charterTermsVoyage,
                'sectorName' : vesselAllocationobj.sectorName,
                'lvesselallocation' : vesselAllocationobj.tables[0].row
           };            
            
           var myURL = 'app/vesselallocation/add';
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
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.salesmarketing.vesselallocation');
                } else {
                    logger.logError("Not Saved!");
                }
            }).error(function(data) {
                logger.logError("Not Saved!");
            });
            
        }else{
            logger.logError("\n"+warningMsg);
            isValid=true;
        }
            
     }
    
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table.row, function(row, index) {
            var check = row.select;
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            } else {

            }
        });
        table.row = $scope.tablerow;
    };

});

app.controller('vesselAllocationEditCtrl', function($scope,$filter, $rootScope, $http, $location, logger, utilsService, $state, sharedProperties, $window, $modal, ngDialog) {
        var path = $location.path();
        var splitPath = path.split("/");
        var selectedCharterTermsVoyage = splitPath[splitPath.length - 1];  
       
        $scope.vesselAllocationobjClear = {};
        $scope.vesselAllocationValidate={
                isEdit:true
        }
        /**
         * Drop Down Mapping 
         */

        $scope.vesselAllocationobj = {
                vesselCode : '',
                charterTermsVoyage : '',
                sectorName : '',
                vesselUtilCode : '',
                tables : []
            };
        $scope.vesselAllocationobj.tables = [ {
            row : []
        } ];

        $scope.addRow = function(tables) {
            var len = tables.row.length;

            var table = {
                    pol : '',
                    pod : '',
                    slotName : '',
                    teus : '',
                    rateteus : '',
                    weight : '',
                    rateweight :'',
                    rowheader : []
            };

            tables.row.push(table);

        }
        
      //Get Slot
        $http.get('app/vesselallocation/slot').success(function(data) {
             $scope.slotList = data.slotList;
         }).error(function(data) {
             logger.logError("Error Please Try Again");
         });
        
        //Get Vessel dropDown
        $http.get('app/vesselallocation/vessel').success(function(data) {
            $scope.vesselList = data.vesselList;
            $scope.getVesselAllocationData(selectedCharterTermsVoyage);
        });
        
        $scope.$watch('vesselAllocationobj.vesselCode', function(newValue, oldValue) {
            $scope.vesselAllocationobj.charterTermsVoyage = ''
            $scope.vesselAllocationobj.sectorName = ''
            $scope.voyageList = [];
            if(newValue != ''){
                $scope.onChangeVessel($scope.vesselAllocationobj.vesselCode);
            }
        });
        
        //Get Voyage dropDown
        $scope.onChangeVessel = function(vesselCode) {
            $http.get('app/commonUtility/voyageList?vesselCode='+vesselCode).success(function(data) {
                $scope.voyageList = data;
            });
        };
        
        $scope.$watch('vesselAllocationobj.charterTermsVoyage', function(newValue, oldValue) {
            $scope.vesselAllocationobj.sectorName = ''
            if(newValue != ''){
                $scope.onChangeVoyage($scope.vesselAllocationobj.charterTermsVoyage);
                $scope.getPort($scope.vesselAllocationobj.charterTermsVoyage);
            }
        });
        
        //getService  
        $scope.onChangeVoyage = function(voyageNo) {
            $http.post('transbooking/request/service', voyageNo).success(function(data) {
                $scope.vesselAllocationobj.sectorName = data.serviceList[0].id;
                
            }).error(function(data) {
            });
        };
        
        $scope.getPort = function(charterTermsVoyage) {
            console.log(charterTermsVoyage);
            $http.post('app/vesselallocation/port', charterTermsVoyage).success(function(data) {
                console.log(data.portList);
                $scope.polList = data.portList;
                $scope.podList = data.portList;
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });        
        };
        
        $scope.getVesselAllocationData = function(selectedCharterTermsVoyage) {
            var url = 'app/vesselallocation/getVesselAllocationEditList?charterTermsVoyage=' + selectedCharterTermsVoyage;
            $http.get(url).success(function(result) {
                console.log(result);
                $scope.vesselAllocationobj.vesselCode = result.vesselCode;    
                $scope.vesselAllocationobj.charterTermsVoyage = result.charterTermsVoyage;
                $scope.vesselAllocationobj.sectorName = result.sectorName;
                $scope.vesselAllocationobj.tables[0].row = result.lvesselallocation;
                
            }).error(function(result) {
                logger.logError("Error Please Try Again");
            });
        }
        
        $scope.getVesselAllocationData(selectedCharterTermsVoyage);
        
        $scope.cancel = function() {
            $scope.vesselAllocationobj = angular.copy($scope.vesselAllocationobjClear);
            $state.go('app.salesmarketing.vesselallocation');
        }
        
        var s1;
        $scope.save = function(vesselAllocationForm,vesselAllocationobj) {
                    
            var updateRowData = vesselAllocationobj;
            
            var objWholeData = {
                    'vesselCode' : vesselAllocationobj.vesselCode,
                    'charterTermsVoyage' : vesselAllocationobj.charterTermsVoyage,
                    'sectorName' : vesselAllocationobj.sectorName,
                    'vesselUtilCode' : vesselAllocationobj.vesselUtilCode,
                    'lvesselallocation' : vesselAllocationobj.tables[0].row
                };   
            
            console.log(objWholeData);
            
           var myURL = 'app/vesselallocation/update';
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
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.salesmarketing.vesselallocation');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                logger.logError("Not Updated!");
            });
      }
    
     $scope.FetchingValues = function(data) {
         if (data.$$hashKey == undefined) {
             $scope.vesselAllocationobj = angular.copy($scope.vesselAllocationobjClear);
             $scope.vesselAllocationValidate.isEdit = false;
         } else {
             $scope.vesselAllocationobj.vesselUtilCode = data.vesselUtilCode;
             $scope.vesselAllocationValidate.isEdit = true;
         }
     }
     
});