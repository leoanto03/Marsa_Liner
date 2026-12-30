'use strict';
app.controller('serviceMasterAddCtrl', function(sharedProperties, $templateCache, $injector, $location, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, toaster, validationService,$controller,$stateParams,utilsService ,$state,$window ) {

    $scope.companyList = [];

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1; // January is 0!

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd
    }
    if (mm < 10) {
        mm = '0' + mm
    }
    var today = dd + '/' + mm + '/' + yyyy;

    $('.datetimepick').datetimepicker({
        format : 'DD/MM/YYYY',
    });

    $scope.hubList = [ {
        id : 'n',
        text : 'No'
    }, {
        id : 'y',
        text : 'Yes'
    }, ];

    $scope.legList = [ {
        id : '',
        text : '---Select---'
    }, {
        id : 'WB',
        text : 'West Bound (WB)'
    }, {
        id : 'EB',
        text : 'East Bound (EB)'
    }, {
        id : 'NB',
        text : 'North Bound (NB)'
    }, {
        id : 'SB',
        text : 'South Bound(SB)'
    }, ];

    $scope.MserviceList = [ {
        id : 'Y',
        text : 'Yes'
    }, {
        id : 'N',
        text : 'No'
    }  ];
    
    $scope.serviceMaster = {
        sectorCode : '',
        sectorName : '',
        operationSince : '',
        eqmtCntrlEnable : 'Y',
        isActive : 'Y',
        commenceDate : '',
        completionDate : '',
        companyCode : '',
        companyLocation : '',
        isEdit : false,
        malaysia_sector : 'N',
        createdBy: '',
     createdDate : '',
   modifiedBy: '',
modifiedDate: '',
        tables : []

    };
    $scope.tables = [];
    $scope.serviceList = [];

    $scope.getDropdownvalue = function() {
        $http.get('app/serviceMaster/getCompanyLocation').success(function(datas) {
            $scope.companyList = datas.objCompanyInfo;
            if (!$scope.serviceMaster.isEdit){
                $scope.portList = datas.objPortTransmitInfo;
            } else {
                $http.post('app/serviceMaster/getPortforEdit', sectorCode).success(function(datas) {
                    $scope.portList = datas.objPortTransmitInfo;
                });                
            }
        });
        $http.get('app/serviceMaster/getService').success(function(datas) {
            $scope.serviceList = datas;
        });
       
    }

    $scope.loadTable = function() {
        var table = {};
        table.row = [ {
            slNo : '',
            portCode : '',
            transhipmentHub : '',
            legDescription : '',
			speed: 14
        } ];
        $scope.serviceMaster.tables.push(table);
    }

   //

    $scope.showPortPopup = function(){
        
    }
    
    $scope.addRow = function(tables, index) {
        var len = tables.row.length;
        var table = {
            slNo : '',
            portCode : "",
            id : "",
            transhipmentHub : "",
            legDescription : '',
			speed: 14
        };
        tables.row.splice(index + 1, 0, table);
        // tables.row.push(table);
        // $scope.getDropdownvalue();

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

    $scope.cancel = function() {
        $location.path("/service/servicemaster");

    };

    $scope.showPortPopup = function(obj,index){
        
        ngDialog.open({
        scope : $scope,
        template : 'views/master/service/servicePortWindowPop',
        controller : $controller('servicePopCtrl', {
            $stateParams :$stateParams,
            $scope : $scope, 
            $rootScope :$rootScope, 
            $http:$http, 
            $location:$location,
            logger:logger, 
            utilsService:utilsService, 
            $state:$state, 
            $window:$window,
            validationService:validationService,
            index:index
        }),
        showClose : false,
        closeByDocument : false,
        closeByEscape : false,
        preCloseCallback : $scope.getTranslationListUtil
    });
    
    }
    /** ********Add,Edit and Delete******** */

    // Edit functionality
    $scope.isEdit = false;

    var rowCount = 0;
    var sectorCode = $location.search().sectorCode;
    if (sectorCode == undefined) {
        $scope.serviceMaster.isEdit = false;
        $scope.loadTable();
        $scope.getDropdownvalue();
    } else {
        $http.post('app/serviceMaster/edit', sectorCode).success(function(result) {

            if (result.isEdit == false) {
                logger.logError("Please Try Again");
            } else {
                console.log("viewwww")
                     console.log(result)
                $scope.serviceMaster.sectorCode = result.companyInfoHeader.sectorCode;
                $scope.serviceMaster.sectorName = result.companyInfoHeader.sectorName;
                $scope.serviceMaster.operationSince = result.companyInfoHeader.operationSince;
                $scope.serviceMaster.eqmtCntrlEnable = result.companyInfoHeader.eqmtCntrlEnable;
                $scope.serviceMaster.isActive = result.companyInfoHeader.isActive;
                $scope.serviceMaster.commenceDate = result.companyInfoHeader.commenceDate;
                $scope.serviceMaster.completionDate = result.companyInfoHeader.completionDate;
                $scope.serviceMaster.companyCode = result.companyInfoHeader.companyCode;
                $scope.serviceMaster.malaysia_sector = result.companyInfoHeader.malaysia_sector;
                $scope.serviceMaster.createdBy = result.companyInfoHeader.createdBy ;
                $scope.serviceMaster.createdDate  = result.companyInfoHeader.createdDate ;
                $scope.serviceMaster.modifiedBy = result.companyInfoHeader.modifiedBy ;
                $scope.serviceMaster.modifiedDate = result.companyInfoHeader.modifiedDate ;
                
             console.log(result.objPortTransmitInfo)
               // rowCount = $scope.serviceMaster.tables[0].row.length;
                rowCount = result.objPortTransmitInfo.length;

                if(rowCount == 0)
                {          
                $scope.loadTable();
                }else{
                    $scope.loadTable();
                    $scope.serviceMaster.tables[0].row = result.objPortTransmitInfo;
					$scope.setDefaultSpeed();
                }

                $scope.serviceMaster.isEdit = result.companyInfoHeader.isEdit;

                $scope.getDropdownvalue();
            }
        }).error(function(data) {

        });
    }
	
	$scope.setDefaultSpeed = function() {
		$scope.serviceMaster.tables[0].row.forEach(element => {
		  if (!element.speed) element.speed = 14;
		});
	}

    // Save Functionality

    $scope.save = function(serviceMasterForm, serviceMaster) {

        if (new validationService().checkFormValidity($scope.serviceMasterForm)) {
            /*$scope.serviceMaster.commenceDate = $('#commenceDate').val();
            $scope.serviceMaster.completionDate = $('#completionDate').val();*/

            var objheaderData = {
                'companyCode' : $scope.serviceMaster.companyCode,
                'commenceDate' : $scope.serviceMaster.commenceDate,
                'completionDate' : $scope.serviceMaster.completionDate,
                'eqmtCntrlEnable' : $scope.serviceMaster.eqmtCntrlEnable,
                'isActive' : $scope.serviceMaster.isActive,
                'operationSince' : $scope.serviceMaster.operationSince,
                'sectorCode' : $scope.serviceMaster.sectorCode,
                'sectorName' : $scope.serviceMaster.sectorName,
                'malaysia_sector': $scope.serviceMaster.malaysia_sector
            };

            var objWholeData = {
                'companyInfoHeader' : objheaderData,
                'objPortTransmitInfo' : $scope.serviceMaster.tables[0].row
            };
            console.log($scope.serviceMaster)
            $scope.list = $scope.serviceMaster.tables[0];
            var message = "";
            for(var i = 0;i < $scope.list.length;i++){
                for(var j = i+1;j < $scope.list.length;i++){
                    if($scope.list[i].portCode==$scope.list[j].portCode && 
                            $scope.list[i].transhipmentHub == $scope.list[j].transhipmentHub &&
                            $scope.list[i].legDescription == $scope.list[j].legDescription){
                         message += (i+1) + "and " +(j+1)+" Line's has repeation of pol,pod and payer combination.<br>";
                    }
                }
            }
            if(message.length>0)
                logger.logError(message)
            else{
            var myURL = 'app/serviceMaster/add';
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
               
                    if (data.success == false) {
                        if(data.message == ""){                            
                        logger.logError("Unable to Save");
                        }else
                        logger.logError(data.message);
                    } else {
                        logger.logSuccess("Saved Successfully");
                        $location.path('service/servicemaster');
                    }
                

            }).error(function(data) {

            });
            }

        } else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.serviceMasterForm.$validationSummary), 5000, 'trustedHtml');
        }
    }

    $scope.update = function(serviceMasterForm, serviceMaster) {
        $scope.list = [];
        if (new validationService().checkFormValidity($scope.serviceMasterForm)) {

            /*$scope.serviceMaster.commenceDate = $('#commenceDate').val();
            $scope.serviceMaster.completionDate = $('#completionDate').val();*/

            var objheaderData = {
                'companyCode' : $scope.serviceMaster.companyCode,
                'commenceDate' : $scope.serviceMaster.commenceDate,
                'completionDate' : $scope.serviceMaster.completionDate,
                'eqmtCntrlEnable' : $scope.serviceMaster.eqmtCntrlEnable,
                'isActive' : $scope.serviceMaster.isActive,
                'operationSince' : $scope.serviceMaster.operationSince,
                'sectorCode' : $scope.serviceMaster.sectorCode,
                'sectorName' : $scope.serviceMaster.sectorName,
                'malaysia_sector': $scope.serviceMaster.malaysia_sector
            };

            var objWholeData = {
                'companyInfoHeader' : objheaderData,
                'objPortTransmitInfo' : $scope.serviceMaster.tables[0].row
            };
            /*$scope.list.push($scope.serviceMaster.tables[0].row);
            console.log($scope.list.length)
            var message = "";
            for(var i = 0;i < $scope.list.length;i++){
                for(var j = i+1;j < $scope.list.length;i++){
                    if($scope.list[i].portCode==$scope.list[j].portCode && 
                            $scope.list[i].transhipmentHub == $scope.list[j].transhipmentHub &&
                            $scope.list[i].legDescription == $scope.list[j].legDescription){
                         message += (i+1) + "and " +(j+1)+" Line's has repeation of pol,pod and payer combination.<br>";
                    }
                }
            }
            if(message.length>0)
                logger.logError(message)
            else{*/
            var myURL = 'app/serviceMaster/update';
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
                console.log("update^^^^^^")
                console.log(data)
                
                    if (data.success == false) {
                        if(data.message != ""){
                            logger.logError(data.message);
                        }else{
                            logger.logError("Unable to update");
                        }
                        
                    } else {
                        logger.logSuccess("Updated Successfully");
                        $location.path('service/servicemaster');
                    }
                
               /* if (data == false) {
                    logger.logError("Service Master already exists");
                } else {
                    logger.logSuccess("Service Master Updated Successfully");
                    $location.path('service/servicemaster');
                }*/

            }).error(function(data) {

            });

        }
        //}
        else {
            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew($scope.serviceMasterForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

    $scope.calcSeaTime = function(rowObj) {
        var distance = rowObj.distance;
        var speed = rowObj.speed;
        if (distance != '' && speed != '' && distance != null && speed != null) {
            if (distance == '0' || speed == '0') {
                rowObj.steamingHour = 0;
                rowObj.steamingMin = 0;
            } else {
                rowObj.steamingHour = Math.floor((distance * 60 / speed * 1) / 60);
                rowObj.steamingMin = Math.round((distance * 60 / speed * 1) % 60);
            }
        } else {
            rowObj.steamingHour = '';
            rowObj.steamingMin = '';
        }
    }

});

app.controller('servicePopCtrl', function($stateParams , $scope , $rootScope, $http, $location,logger, utilsService, $state, $window,validationService,index,ngDialog) {
    

        $scope.dayList = [ {
        id : 'Sunday',
        text : 'Sunday'
    }, {
        id : 'Monday',
        text : 'Monday'
    }, {
        id : 'Tuesday',
        text : 'Tuesday'
    }, {
        id : 'Wednesday',
        text : 'Wednesday'
    }, {
        id : 'Thursday',
        text : 'Thursday'
    }, {
        id : 'Friday',
        text : 'Friday'
    }, {
        id : 'Saturday',
        text : 'Saturday'
    } ];
    
        $scope.serviceMasterPop={
                fromDate:'',
                toDate:'',
                windowDay:'',
                windowToDay:''
        }
        if($scope.serviceMaster.tables[0].row.length>=index){
            $scope.serviceMasterPop.windowDay=$scope.serviceMaster.tables[0].row[index].windowDay;
            $scope.serviceMasterPop.windowToDay=$scope.serviceMaster.tables[0].row[index].windowToDay;
            $scope.serviceMasterPop.fromDate=$scope.serviceMaster.tables[0].row[index].fromDate;
            $scope.serviceMasterPop.toDate=$scope.serviceMaster.tables[0].row[index].toDate;
        }
    $scope.cancel = function() {
        ngDialog.close();    
    };
    
    
    $scope.savePop = function(servicePopForm){
//        if (new validationService().checkFormValidity(servicePopForm)) {
            $scope.serviceMaster.tables[0].row[index].windowDay=$scope.serviceMasterPop.windowDay;
            $scope.serviceMaster.tables[0].row[index].windowToDay=$scope.serviceMasterPop.windowToDay;
            $scope.serviceMaster.tables[0].row[index].fromDate=$scope.serviceMasterPop.fromDate;
            $scope.serviceMaster.tables[0].row[index].toDate=$scope.serviceMasterPop.toDate;
            logger.logSuccess("Port Window details added");
            $scope.cancel();
//        }else {
//            toaster.pop('error', "Please fill the required fields", logger.getErrorHtmlNew(servicePopForm.$validationSummary), 5000, 'trustedHtml');
//        }
    }
  
});


app.controller('tableCtrl', function($scope, $http) {

  $scope.init = function(row, rowIndex, table){
    $scope.row = row;             // current row
    $scope.rowIndex = rowIndex;   // current row index
    $scope.table = table;         // parent table

    $scope.$watch('row.portCode', function(newVal, oldVal){
        console.log("Port changed for row", $scope.rowIndex, newVal);
        $scope.setPortsDistance();
    });
  };

  $scope.setPortsDistance = function() {
    let rowIndex = $scope.rowIndex;
    let table = $scope.table;

    if(rowIndex > 0 && table.row[rowIndex].portCode && table.row[rowIndex-1].portCode) {
      let fromPort = table.row[rowIndex-1].portCode;
      let toPort = table.row[rowIndex].portCode;

      $http.get(`app/distance/getPortsDistance?fromPort=${fromPort}&toPort=${toPort}`).then(function(res){
          table.row[rowIndex-1].distance = res.data;
       });
    }
  };

});
