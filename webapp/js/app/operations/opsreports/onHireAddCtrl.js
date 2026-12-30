'use strict';
app.controller('onHireAddCtrl', function($scope, $rootScope,$filter, $http, $location, logger,ngDialog,$injector,$timeout, 
        utilsService,$state,sharedProperties,$window) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.hireList = [];
    $scope.vesselList = [];
    $scope.streamFromList =[];
    $scope.voyageList = [];
    $scope.voyageSectorList = [];
    $scope.portOffList = [];
    $scope.streamToList = [];
    $scope.itemsByPage = 150;
    $scope.userCode = '';
    
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.selectedVoyage = '';
    $scope.selectedPortOfCall = '';
    var currentDate = new Date();
    currentDate = ('0' + currentDate.getDate()).slice(-2)+"/"+('0' + (currentDate.getMonth()+1)).slice(-2)+"/"+currentDate.getFullYear()
    +" "+('0' + currentDate.getHours()).slice(-2)+":"+('0' + currentDate.getMinutes()).slice(-2);
    $scope.OnHireDate = {
         onHireId: '',
         voyageId: '',
         portId: '',
         portSeq: 0,
         fromPort: '',
         fromPortSeq: 0,
         toPort: '',
         onHireFrom: currentDate,
         onHireTo: '',
         reasonOnHire: '',
         totalOnHire: '',
         bunkerHireFromFo: '',
         bunkerHireFromDo: '',
         bunkerOnHireFromFo:  '',
         bunkerOnHireFromDo:  '',
         bunkerOnHireFromQty:'',
         bunkerOnHireDoQty:'',
         redeilveryFoQty:'',
         redeilveryDoQty:'',
         companyWise: '',
         vesselName: '',
         vesselCode: '',
         service:'',
         totalBunkerFo: 0.0,
         totalBunkerDo: 0.0,
         edit : false,
         otherPort : false
    };
    
    $scope.getVesselList = function() {
        var url = 'app/onHire/getVesselList';
        $http.get(url).success(function(data) {
            if (data.success == true ) {
                $scope.vesselList = data.vesselList;
                $scope.userCode = data.userCode;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getVesselList();
    
    
    
    $scope.getVoyageList = function(vesselId) {
        var url = 'app/commonUtility/voyageSectorList?vesselCode='+vesselId;
        $http.get(url).success(function(data) {
          //  if (data.success == true ) {
                $scope.voyageList = data;
             //   $scope.SectorList = data.voyageSectorList;
              //  $scope.OnHireDate.portId='';
               // $scope.portOffList = [];
                sharedProperties.setObject($scope.emptyObject);
           // }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    $scope.getPortList = function(voyageId) {
        
        if($scope.OnHireDate.otherPort){
            var url = 'app/onHire/getOtherPlanVoyagePort';
            $http.get(url).success(function(data) {
                if (data.success == true ) {
                    $scope.portOffList = data.portOfCall;   
               //     $scope.OnHireDate.portId='';
                    sharedProperties.setObject($scope.emptyObject);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            var url = 'app/onHire/getPortOfCall?voyageId='+voyageId;
            $http.get(url).success(function(data) {
                if (data.success == true ) {
                    $scope.portOffList = data.portOfCall;   
               //     $scope.OnHireDate.portId='';
                    sharedProperties.setObject($scope.emptyObject);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }
        
        
        
    };
    
    
    $scope.openPort = function(isChecked){
        
        if(isChecked){
            var url = 'app/onHire/getOtherPlanVoyagePort';
            $http.get(url).success(function(data) {
                if (data.success == true ) {
                    $scope.portOffList = data.portOfCall;   
               //     $scope.OnHireDate.portId='';
                    sharedProperties.setObject($scope.emptyObject);
                }
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
        }else{
            if($scope.OnHireDate.voyageId!=null && $scope.OnHireDate.voyageId!=undefined && $scope.OnHireDate.voyageId!=''){
                var url = 'app/onHire/getPortOfCall?voyageId='+$scope.OnHireDate.voyageId;
                $http.get(url).success(function(data) {
                    if (data.success == true ) {
                        $scope.portOffList = data.portOfCall;   
                   //     $scope.OnHireDate.portId='';
                        sharedProperties.setObject($scope.emptyObject);
                    }
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
            }
            
        }
       
    };
    
    
    
     var onHireId = $location.search().onHireId;
    if(onHireId!=undefined){
        var editUrl = 'app/onHire/editOnHire';
        $http({
            url : editUrl,
            params : {
                "onHireId" : onHireId
            },
            method : "GET",
            datatype : 'JSON',
            'Accept' : 'application/json',
            headers : {
                'Content-Type' : 'application/json'
            }

        }).success(function(data) {
            $scope.OnHireDate = data.onHireBean;
            console.log("EDit");
            console.log($scope.OnHireDate);
            $scope.getVoyageList(data.onHireBean.vesselCode);
            $scope.OnHireDate.edit = true;
            $scope.getPortList(data.onHireBean.voyageId);
            $scope.OnHireDate.portId=data.onHireBean.portId;
            $scope.OnHireDate.service = data.onHireBean.sectorName;
           
        })
       
    }else{
            $scope.OnHireDate.edit = false;
    }
    
    $scope.submit = function(OffHireForm) {
      
      var result = $scope.formValidate();
    if(Object.keys(result).length == 0){
          $scope.success("sucess");
      }else{
          $scope.error(result);
      }
    };
    $scope.success = function(message) {
       
        $scope.save();
    };
    $scope.error = function(message) {
        logger.logError('Please correct the errors'+ logger.getErrorHtml(message));
    };
    $scope.save = function() {
        var tableEnteredData = $scope.OnHireDate;
        var url="";
       // alert($scope.OnHireDate.portId);
     //   alert(tableEnteredData.portId);
     //   console.log("SAVE/UPDATE");
       // console.log(tableEnteredData);
        
     
        
        if( $scope.OnHireDate.edit){
            url="app/onHire/updateOnHire";
            
            
            $http.post(url, tableEnteredData).success(function(result) {
                console.log(result);
                if(result.success){
                  
                        logger.logSuccess("OnHire updated successfully");
                    
                }else{
                    logger.logError("OnHire  not added");
                    return false;
                }
                $state.go("app.operations.opsreports.onHire");
            });
            }else{
                url="app/onHire/saveOnHire";
                
                $http.post('app/onHire/checkVoyage', tableEnteredData).success(function(result) {
                    console.log(result);
                    if(result.success){
                        logger.logError("OnHire ("+result.onHireBean.onHireId+") already exists for this voyage."); 
                    }else{
                        
                        $http.post(url, tableEnteredData).success(function(result) {
                            console.log(result);
                            if(result.success){
                                    logger.logSuccess("OnHire added successfully");
                            }else{
                                logger.logError("OnHire  not added");
                                return false;
                            }
                            $state.go("app.operations.opsreports.onHire");
                        });
                        
                    }
                    
                }).error(function(data) {
                    logger.logError("Error Please Try Again");
                });
              
                }
       
    };
    
    
    $scope.cancel = function(){
        $state.go("app.operations.opsreports.onHire");
    }
    
 
  //Top find which object Property is Updated  
    var hireObj = angular.copy($scope.OnHireDate,hireObj);
    var arrayOfValues = Object.keys(hireObj);
    $scope.checkWhichVariableHasUpdated = function(watchGroupList, newValuesObj, oldValuesObj) {
      var _lastUpdatedValue = null;
      angular.forEach(watchGroupList, function(value) {
          if (newValuesObj[value] != oldValuesObj[value])
              _lastUpdatedValue = value;
      });
      $scope.selectedObj = newValuesObj;
      return _lastUpdatedValue;
  };

  //To load Dependent DropDown 
  $scope.loadDropDown = function(changedVariable) {
      switch (changedVariable) {
          case "vesselCode":
              $scope.getVoyageList($scope.OnHireDate.vesselCode) ;
              $scope.OnHireDate.service = '';
              break;
          case "voyageId":
              var selectedItem = $filter('filter')($scope.voyageList, { id: $scope.selectedVoyage.id }, true)[0];
              var index = $scope.voyageList.indexOf(selectedItem );
              console.log($scope.voyageList[index]);
              $scope.OnHireDate.service = $scope.voyageList[index].sectorId;
              $scope.getPortList($scope.selectedVoyage.id);
              $scope.OnHireDate.portId='';
              break;
          case "onHireFrom":
             var match = $scope.OnHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
             var date =   new Date(match[3],match[2]-1, parseInt(match[1])+1);
             $('#onHireTo .datetimepick').data("DateTimePicker").minDate( date);
             break;
          case "onHireTo":
              var matchFrom = $scope.OnHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              var matchTo = $scope.OnHireDate.offHireTo.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              if(matchFrom.length>0){
                  var date = new Date(matchFrom[3],matchFrom[2], matchFrom[1], matchFrom[4],matchFrom[5]);
                  var date1 = new Date(matchTo[3],matchTo[2], matchTo[1],matchTo[4],matchTo[5]); 
                  $scope.OnHireDate.totalOffHire = $scope.calculateDateDiff(date,date1);
              }
              break;
       }
  };

  //To watch a Object Collection
  $scope.$watchCollection('OnHireDate', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed) && last_changed != null) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);
  
  var message="This should be Required!!";
  var requiredFields = [];
  requiredFields.push({id:"vesselCode",name:"Vessel Name"});
  requiredFields.push({id:"voyageId",name:"Voyage"});
  requiredFields.push({id:"onHireFrom",name:"On Hire From"});


  $scope.formValidate = function(){
      var resultObj = {};
      angular.forEach(requiredFields, function (requiredFields) {
          var id = requiredFields.id;
          var val = $scope.OnHireDate[id];
          if(!val || val.length < 1){   // ← null-safe check
                
                     resultObj[requiredFields.name] = message;
                 }
      });
      console.log(resultObj);
      return resultObj;
      
  };
  
  /*$scope.clearUnselected = function () {
      $timeout(function () {
          if (!$scope.OnHireDate.portId) {  
              $scope.OnHireForm.portOfCall.$setViewValue('');
              $scope.OnHireForm.portOfCall.$render();
          }else{
              
          }
      }, 250);    
  }
  
  $scope.setSelected = function(item){
      $scope.OnHireDate.portSeq = item.id;
  }*/
  
 
});
