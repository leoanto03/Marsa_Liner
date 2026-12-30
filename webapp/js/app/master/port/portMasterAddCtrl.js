'use strict';

app.controller('portMasterAddCtrl', function($scope,toaster, $state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,$injector,sharedProperties,validationService) {
   
    $scope.docksList = [];
    $scope.BerthList = [];
    $scope.countryList = [];
    $scope.timeList = [];
    $scope.allocationList=[];
    var url = 'app/portMaster/getCountryInfo';
    $http.get(url).success(function(data) {
        console.log("data");
        console.log(data);
        if (data.success == true) {
            $scope.countryList = data.objcountryList;
            $scope.docksList = data.objDocksList;
            $scope.BerthList = data.objBerthList;
            $scope.portTerminalList = data.portTerminalList;
        } else {
            alert("ERROR");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    
    $scope.portList = [];
    
    $scope.getDropdownvalue = function() {
            $http.get('app/portMaster/getPort').success(function(datas) {
                $scope.portList = datas;

            }).error(function(data) {
            });
    }

    $scope.getDropdownvalue();
    
     $scope.getTimeDropdownvalue = function() {
            $http.get('app/portMaster/getTimeDropDown').success(function(datas) {
                $scope.timeList = datas.timeListNew;

            }).error(function(data) {

            });
           }
       $scope.getTimeDropdownvalue();
       $scope.getAllocation = function() {

			var data = {};
			data["id"] = "00:00";
			data["text"] = "00:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "01:00";
			data["text"] = "01:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "01:30";
			data["text"] = "01:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "02:00";
			data["text"] = "02:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "02:30";
			data["text"] = "02:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "03:00";
			data["text"] = "03:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "03:30";
			data["text"] = "03:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "04:00";
			data["text"] = "04:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "04:30";
			data["text"] = "04:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "05:00";
			data["text"] = "05:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "05:30";
			data["text"] = "05:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "06:00";
			data["text"] = "06:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "06:30";
			data["text"] = "06:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "07:00";
			data["text"] = "07:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "07:30";
			data["text"] = "07:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "08:00";
			data["text"] = "08:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "08:30";
			data["text"] = "08:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "09:00";
			data["text"] = "09:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "09:30";
			data["text"] = "09:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "10:00";
			data["text"] = "10:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "10:30";
			data["text"] = "10:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "11:00";
			data["text"] = "11:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "11:30";
			data["text"] = "11:30";
			$scope.allocationList.push(data);
			
		}
		$scope.getAllocation();
    
    $scope.cleanTer = function(){
        $scope.portMaster.mulPort = [];
    }
    

    $scope.cancel = function() {
        $location.path("port/portMaster");
    };

    $scope.reset=function(){
        $scope.portMaster=[];
        $scope.getDropdownvalue();
        $scope.portMaster.portType = "Y";
    }

    
    $scope.portMaster = {
            portCode : '',
            portName : '',
            countryId : '',
            countryName : '',
            createdBy:'',
            createdDate :'',
          modifiedBy :'',
           modifiedDate :'',
            portDesc : '',
            portEmail : '',
            portStatus : 'Y',
            docksId : '',
            berthId : '',
            rtg : '',
            qgc : '',
            rmqc : '',
            websiteAddress : '',
            rmgc : '',
            dstsymb:'',
            dstimezone:'',
            stdsymb:'',
            stdtimezone:'',
            noOfCranes : '',
            referPoints : '',
            icd : '',
            reachStack : '',
            emptyHandlers : '',
            portIsoCode : '',
            portIsoName:'',
            transFreeDays : '',
            isEdit : false,
            portType : 'Y',
            mulPort : []

        }

    
    $scope.save = function(PortMasterForm,portMaster) {
        
        if (new validationService().checkFormValidity($scope.PortMasterForm)) {
          
            
            var SaveData = $scope.portMaster;
            console.log("Save Detail");
            console.log(SaveData);
            
            var myURL = 'app/portMaster/add';
            $http({
                url : myURL,
                data : SaveData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }
            }).success(function(data) {
                debugger;
              if(data){
                logger.logSuccess("Port Master Added Successfully");
                $state.go('app.master.port.portMaster');
              }
              else{
                  logger.logError("Port Code Already Exist!");
              }
            }).error(function(data) {
                logger.logSuccess("Unable to Save");
            });
        
        
        }else{
            
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.PortMasterForm.$validationSummary), 5000, 'trustedHtml');
                       
        }
               
    };

});

app.controller('portMasterEditCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService) {

    var path = $location.path();
    var splitPath = path.split("/");
    var selectedPortMasterId = splitPath[splitPath.length - 1];
    $scope.allocationList=[];
 $scope.getAllocation = function() {

			var data = {};
			data["id"] = "00:00";
			data["text"] = "00:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "01:00";
			data["text"] = "01:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "01:30";
			data["text"] = "01:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "02:00";
			data["text"] = "02:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "02:30";
			data["text"] = "02:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "03:00";
			data["text"] = "03:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "03:30";
			data["text"] = "03:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "04:00";
			data["text"] = "04:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "04:30";
			data["text"] = "04:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "05:00";
			data["text"] = "05:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "05:30";
			data["text"] = "05:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "06:00";
			data["text"] = "06:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "06:30";
			data["text"] = "06:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "07:00";
			data["text"] = "07:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "07:30";
			data["text"] = "07:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "08:00";
			data["text"] = "08:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "08:30";
			data["text"] = "08:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "09:00";
			data["text"] = "09:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "09:30";
			data["text"] = "09:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "10:00";
			data["text"] = "10:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "10:30";
			data["text"] = "10:30";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "11:00";
			data["text"] = "11:00";
			$scope.allocationList.push(data);
			data = {};
			data["id"] = "11:30";
			data["text"] = "11:30";
			$scope.allocationList.push(data);
			
		}
		$scope.getAllocation();
    $scope.portMaster = {
        portCode : '',
        portName : '',
        countryId : '',
        countryName : '',
        portDesc : '',
        portEmail : '',
        docksId : '',
        berthId : '',
        rtg : '',
        qgc : '',
        rmqc : '',
         dstsymb:'',
            dstimezone:'',
            stdsymb:'',
            stdtimezone:'',
        rmgc : '',
        noOfCranes : '',
      createdBy:'',
        createdDate :'',
      modifiedBy :'',
       modifiedDate :'',
        referPoints : '',
        icd : '',
        reachStack : '',
        emptyHandlers : '',
        portIsoCode : '',
        portIsoName:'',
        transFreeDays : '',
        isEdit : true,
        portType : 'N',
        portStatus : 'Y',
        mulPort : []
    }

    $scope.docksList = [];
    $scope.BerthList = [];
    $scope.countryList = [];
    var url = 'app/portMaster/getCountryInfo';
    $http.get(url).success(function(data) {
        if (data.success == true) {
            $scope.countryList = data.objcountryList;
            $scope.docksList = data.objDocksList;
            $scope.BerthList = data.objBerthList;
            $scope.portTerminalList = data.portTerminalList;
            $scope.getFetchData();
        } else {
            alert("ERROR");
        }

    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });

    $scope.portList = [];
    
    $scope.getDropdownvalue = function() {
            $http.get('app/portMaster/getPort').success(function(datas) {
                $scope.portList = datas;

            }).error(function(data) {

            });
            
       
    }

    $scope.getDropdownvalue();
    
    
    
    $scope.reset1=function(){
        $scope.portMaster=[];
        $scope.getFetchData();
    }
    $scope.cancel1 = function() {
        $location.path("port/portMaster");
    };

    $scope.getFetchData = function() {
        var url = 'app/portMaster/getPortMasterInfo?portNumber=' + selectedPortMasterId;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                debugger;
                console.log("edittt666666666666666 data");        
                console.log(data);
                $scope.portMaster.portCode = data.portCode;
                $scope.portMaster.portName = data.portName;
                $scope.portMaster.countryId = data.countryId;
                $scope.portMaster.countryName = data.countryName;
                $scope.portMaster.mulPort = data.mulPort;
                
                $scope.portMaster.createdBy = data.createdBy ;
                $scope.portMaster.createdDate = data.createdDate ;
                $scope.portMaster.modifiedBy = data.modifiedBy ;
                $scope.portMaster.modifiedDate = data.modifiedDate ;
               $scope.portMaster.portStatus = data.portStatus;
               
                $scope.portMaster.docksId = data.docksId;
                $scope.portMaster.berthId = data.berthId;  
                
                $scope.portMaster.dstimezone = data.dstimezone;
                $scope.portMaster.dstsymb = data.dstsymb;  
                $scope.portMaster.stdsymb = data.stdsymb;
                $scope.portMaster.stdtimezone = data.stdtimezone;    
               
                
                if(data.portType == "1.000"){
                    $scope.portMaster.portType = "Y";
                }else {
                    $scope.portMaster.portType = "N"
                }
                
                if(data.portStatus=='Y'){                    
                    $scope.portMaster.portStatus = 'Y';
                }else {
                    $scope.portMaster.portStatus = 'N';
                }
            }
                
                if(data.rtg == "null"){
                    $scope.portMaster.rtg = ""; 
                }else{
                    $scope.portMaster.rtg = data.rtg;    
                }
                
                if(data.qgc == "null"){
                    $scope.portMaster.qgc = "";
                }else{
                    $scope.portMaster.qgc = data.qgc;    
                }
                
                if(data.referPoints == "null"){
                    $scope.portMaster.referPoints = "";
                }else{
                    $scope.portMaster.referPoints = data.referPoints;    
                }
                
                if(data.rmqc == "null"){
                    $scope.portMaster.rmqc = "";
                }else{
                    $scope.portMaster.rmqc = data.rmqc;    
                }
                
                if(data.rmgc == "null"){
                    $scope.portMaster.rmgc = "";
                }else{
                    $scope.portMaster.rmgc = data.rmgc;   
                }
                if(data.noOfCranes == "null"){
                    $scope.portMaster.noOfCranes = "";
                }else{
                    $scope.portMaster.noOfCranes = data.noOfCranes;  
                }
                
                if(data.icd == "null"){
                    $scope.portMaster.icd = "" ;
                }else{
                    $scope.portMaster.icd = data.icd;
                }
                
                if(data.reachStack== "null"){
                    $scope.portMaster.reachStack = "" ;
                }else{
                    $scope.portMaster.reachStack = data.reachStack;
                }
                
                if(data.emptyHandlers == "null"){
                    $scope.portMaster.emptyHandlers = "";
                }else{
                    $scope.portMaster.emptyHandlers = data.emptyHandlers;
                }
               
                if(data.websiteAddress== "null"){
                    $scope.portMaster.websiteAddress = "";
                }else{
                    $scope.portMaster.websiteAddress = data.websiteAddress;
                }
                if(data.portEmail == "null"){
                    $scope.portMaster.portEmail = "" ;
                }else{
                    $scope.portMaster.portEmail = data.portEmail;
                }
               
                $scope.portMaster.portIsoCode = data.portIsoCode;
                $scope.portMaster.portIsoName = data.portIsoName;
                $scope.portMaster.transFreeDays = data.transFreeDays;
               
                $scope.portMaster.isEdit = data.isEdit;                
             
             
        });
    }
    $scope.cancel = function() {
        window.location.href = "/#/port/portMaster";

    };
    $scope.reset = function() {
        $scope.portCode = "";
        $scope.portName = "";
        $scope.docksId = "";
        $scope.berthId = "";
        $scope.rtg = "";
        $scope.qgc = "";
        $scope.rmqc = "";
        $scope.rmgc = "";
        $scope.noOfCranes = "";
        $scope.referPoints = "";
        $scope.icd = "";
        $scope.reachStack = "";
        $scope.emptyHandlers = "";
        $scope.websiteAddress = "";
        $scope.countryId = "";
        $scope.portEmail = "";
        $scope.transFreeDays = "";
        $scope.portIsoCode = "";
        $scope.portIsoName = "";

    };
    $scope.update = function(PortMasterForm,portMaster) {
        if (new validationService().checkFormValidity($scope.PortMasterForm)) {
        var updateData = $scope.portMaster;
        console.log("update data")
        console.log(updateData)
        
     var myURL = 'app/portMaster/update';
        $http({
            url : myURL,
            data : updateData,
            method : 'post',
            dataType : 'json',
            headers : {
                'Accept' : 'application/json',
                'Content-Type' : 'application/json'
            }
        }).success(function(data) {
            logger.logSuccess("Port Master Updated Successfully");
            $state.go('app.master.port.portMaster');
        }).error(function(data) {
            logger.logError("Error in Updating Port Master!");
        });
        }
        
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.PortMasterForm.$validationSummary), 5000, 'trustedHtml');
                       }

    };
});
app.filter('concatPortCode', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.portCode = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});   
app.filter('concatPortName', function() {
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.portName = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});   
