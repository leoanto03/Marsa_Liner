'use strict';
app.controller('offHireAddCtrl', function($scope, $rootScope, $http, $location, logger,ngDialog,$injector,$timeout, 
        utilsService,$state,sharedProperties,$window, $filter) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.hireList = [];
    $scope.vesselList = [];
    $scope.streamFromList =[];
    $scope.voyageList = [];
    $scope.portOffList = [];
    $scope.streamToList = [];
    $scope.itemsByPage = 150;
    $scope.imgfile = [];
    $scope.hideUploadIcon = true;
    $scope.hideEditIcon = true;
    $scope.hideonHire = false;
    $scope.selectedVoyage = '';
    var currentDate = new Date();
    currentDate = ('0' + currentDate.getDate()).slice(-2)+"/"+('0' + (currentDate.getMonth()+1)).slice(-2)+"/"+currentDate.getFullYear()
    +" "+('0' + currentDate.getHours()).slice(-2)+":"+('0' + currentDate.getMinutes()).slice(-2);
    $scope.OffHireDate = {
         offHireId: '',
         voyageId: '',
         portId: '',
         portSeq: '',
         fromPort: '',
         fromPortSeq: '',
         toPort: '',
         offHireFrom: currentDate,
         offHireTo: currentDate,
         reasonOffHire: '',
         totalOffHire: '',
         
         bunkerOffHireFromFo: 0.0,
         bunkerOffHireFromDo: 0.0,
         bunkerRecordFromFo:  0.0,
         bunkerRecordFromDo:  0.0,
         bunkerOnHireFromFo:  0.0,
         bunkerOnHireFromDo:  0.0,
         bunkerOffHireFromFoRate :0.0,
         bunkerOffHireFromDoRate :0.0,
         bunkerRecordFromFoRate :0.0,
         bunkerRecordFromDoRate :0.0,
         bunkerOnHireFromFoRate :0.0,
         bunkerOnHireFromDoRate :0.0,
         
         bunkerOffHireFromLsfo: 0.0,
         bunkerOffHireFromHsfo: 0.0,
         bunkerRecordFromLsfo:  0.0,
         bunkerRecordFromHsfo:  0.0,
         bunkerOnHireFromLsfo:  0.0,
         bunkerOnHireFromHsfo:  0.0,
         bunkerOffHireFromLsfoRate :0.0,
         bunkerOffHireFromHsfoRate :0.0,
         bunkerRecordFromLsfoRate :0.0,
         bunkerRecordFromHsfoRate :0.0,
         bunkerOnHireFromLsfoRate :0.0,
         bunkerOnHireFromHsfoRate :0.0,
         
         
         bunkerOffHireFromLsmgo: 0.0,
         bunkerOffHireFromVlsfo: 0.0,
         bunkerRecordFromLsmgo:  0.0,
         bunkerRecordFromVlsfo:  0.0,
         bunkerOnHireFromLsmgo:  0.0,
         bunkerOnHireFromVlsfo:  0.0,
         bunkerOffHireFromLsmgoRate :0.0,
         bunkerOffHireFromVlsfoRate :0.0,
         bunkerRecordFromLsmgoRate :0.0,
         bunkerRecordFromVlsfoRate :0.0,
         bunkerOnHireFromLsmgoRate :0.0,
         bunkerOnHireFromVlsfoRate :0.0,
         
         
        // totalBunkerFoRate :0.0,
        // totalBunkerDoRate :0.0,
         companyWise: '',
         vesselName: '',
         vesselCode: '',
         service:'',
         
         totalBunkerFo: 0.0,
         totalBunkerDo: 0.0,
         totalBunkerLsfo: 0.0,
         totalBunkerHsfo: 0.0,
         
         totalBunkerLsmgo: 0.0,
         totalBunkerVlsfo: 0.0,
         
         edit : false,
         
         dlsopGo : 0.0,
         dlsopFo :0.0,
         
         dlsopHsfo : 0.0,
         dlsopLsfo :0.0,
         
         dlsopVlsfo : 0.0,
         dlsopLsmgo :0.0,
         
         miscCost:0.0,
         bunkerClaim:0.0,
         dlsopTime:'',
         uploadPhoto:'',
         uploadOffhirePath:'',
         vesselreturned:'N',
         voyagereturned:'N',
         bunkerMgoVlsfoClaim:0.0
          
    };
    
    //suresh Area
    $scope.$watch('OffHireDate.vesselreturned', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {  
            if(newValue == 'Y'){
                if($scope.OffHireDate.bunkerOnHireFromFo > 0 || $scope.OffHireDate.bunkerOnHireFromFoRate > 0 || $scope.OffHireDate.bunkerOnHireFromDo > 0 || $scope.OffHireDate.bunkerOnHireFromDoRate > 0 || $scope.OffHireDate.bunkerOnHireFromLsfo > 0 || $scope.OffHireDate.bunkerOnHireFromLsfoRate > 0|| $scope.OffHireDate.bunkerOnHireFromHsfo > 0 || $scope.OffHireDate.bunkerOnHireFromHsfoRate > 0){
                    $scope.hideonHire = false;
                }else{
                    $scope.hideonHire = true;
                }
                
               
            }else{
                $scope.hideonHire = false;
            }
        } else {
            
        }
    });
    
  //suresh Area
   
    
    $scope.vesselreturned = 'N';
    $scope.getVesselList = function() {
        var formCode = $('#form_code_id').val();
        $http.post('portCosting/vessel', formCode).success(function(data) {
                $scope.vesselList = data.vesselList;
                $scope.loadDropDown("offHireTo");
                
                sharedProperties.setObject($scope.emptyObject);
            })
   
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getVesselList();
    
    
    
    $scope.getVoyageList = function(vesselId) {
        var url = 'app/commonUtility/voyageSectorList?vesselCode='+vesselId;
        $http.get(url).success(function(data) {
         //   if (data.success == true ) {
                $scope.voyageList = data;
                sharedProperties.setObject($scope.emptyObject);
           // }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    
    
    $scope.getDropdownList = function(voyageId) {
        var url = 'app/offHire/getDropDownList?voyageCode='+voyageId;
        $http.get(url).success(function(data) {
            if (data.success == true ) {
                console.log("data")
                console.log(data)
                $scope.portOffList = data.streamFromSourcePort;
                $scope.streamFromList = data.streamFromSourcePort;
                $scope.streamToList = data.streamToSourcePort;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
    };
    
    // on change of voyage
    $scope.$watch('OffHireDate.voyageId', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {      
            $http.post('booking/summary/service', newValue).success(function(data) {
                $scope.sectorList = data;
                console.log("data++++++++++++++++++++=")
                console.log(data)
               $scope.OffHireDate.service = data[0].sectorId;   
              }).error(function(data) {
              });
         

        } else {
            $scope.OffHireDate.sectorId = ''
        }
    });

 
    var offHireId = $location.search().offHireId;
    if(offHireId!=undefined){
        var editUrl = 'app/offHire/editOffHireList';
        $http({
            url : editUrl,
            params : {
                "offHireId" : offHireId
            },
            method : "GET",
            datatype : 'JSON',
            'Accept' : 'application/json',
            headers : {
                'Content-Type' : 'application/json'
            }

        }).success(function(data) {
            $scope.OffHireDate = data;
            console.log("edit data")
            console.log($scope.OffHireDate)
            $scope.OffHireDate.service = data.sectorName;
            $scope.getVoyageList(data.vesselCode);
            $scope.getDropdownList(data.voyageId);
            //$scope.loadDropDown("voyageId");
            $scope.sumOfBunkers(true);
            $scope.sumOfBunkers(false);
             
            $scope.sumOfBunkerscalc(true);
            $scope.sumOfBunkerscalc(false);
            
            $scope.sumOfBunkerscalcval(true);
            $scope.sumOfBunkerscalcval(false);
            
            
            $scope.OffHireDate.edit = true;
        })
        
    }else{
            $scope.OffHireDate.edit = false;
    }
    
    $scope.submit = function(OffHireForm) {
      var result = $scope.formValidate();
    if(Object.keys(result).length == 0){
          $scope.success("sucess");
      }else{
          $scope.error(result);
      }
        //$scope.save();
    };
    $scope.success = function(message) {
        $scope.save();
    };
    $scope.error = function(message) {
        logger.logError('Please correct the errors'+ logger.getErrorHtml(message));
    };
    $scope.save = function() {
        var tableEnteredData = $scope.OffHireDate;
        var url ="";
        if($scope.OffHireDate.edit){
            url = "app/offHire/updateOffHire";
        }else{
            url="app/offHire/saveOffHire";
        }
        console.log("table entered data")
                  console.log(tableEnteredData);    
        
        $http.post(url, tableEnteredData).success(function(result) {
 
            if(result.success){
                angular.forEach($scope.files, function(files, index) {
                    var index = index + 1;
                    var frmData = new FormData();
                    frmData.append("file", files);
                    frmData.append("offHireId", result.offHireId);
                    $.ajax({
                        type : "POST",
                        url : "app/offHire/saveuploadfile",
                        data : frmData,
                        contentType : false,
                        processData : false,
                        success : function(result) {
                        if(result.success){
                            logger.logSuccess("File : "+ index +" Uploaded successfully");
                        }else{
                            logger.logError("File : "+ index +" Not Uploaded");
                        }
                        }
                    });
                });
                if(!$scope.OffHireDate.edit){
                    logger.logSuccess("OffHire added successfully");
                }else{
                    logger.logSuccess("OffHire updated successfully");
                }
               
               //$location.path("/general/lead/viewLead");
            }else{
                logger.logError("OffHire  not added");
                return false;
            }
            $state.go("app.operations.opsreports.offHire");
        });
    };
    
    $scope.cancel = function(){
        $state.go("app.operations.opsreports.offHire");
    }
    
    $scope.sumOfBunkers = function(flag){
        if(flag){  
            $scope.OffHireDate.bunkerOffHireFromFo = parseFloat($scope.OffHireDate.bunkerOffHireFromFo) || 0.0;
            $scope.OffHireDate.bunkerRecordFromFo  = parseFloat($scope.OffHireDate.bunkerRecordFromFo)  || 0.0;
            $scope.OffHireDate.bunkerOnHireFromFo  = parseFloat($scope.OffHireDate.bunkerOnHireFromFo)  || 0.0;
                $scope.OffHireDate.totalBunkerFo = ($scope.OffHireDate.bunkerOffHireFromFo + $scope.OffHireDate.bunkerRecordFromFo )
                -($scope.OffHireDate.bunkerOnHireFromFo);
        }
        else {
            $scope.OffHireDate.bunkerOffHireFromDo = parseFloat($scope.OffHireDate.bunkerOffHireFromDo) || 0.0;
            $scope.OffHireDate.bunkerRecordFromDo  = parseFloat($scope.OffHireDate.bunkerRecordFromDo) || 0.0; 
            $scope.OffHireDate.bunkerOnHireFromDo  = parseFloat($scope.OffHireDate.bunkerOnHireFromDo) || 0.0;
            $scope.OffHireDate.totalBunkerDo = ($scope.OffHireDate.bunkerOffHireFromDo + $scope.OffHireDate.bunkerRecordFromDo)
            - ($scope.OffHireDate.bunkerOnHireFromDo);
            
          } 
       
        }
   $scope.sumOfBunkerscalc = function(flag){
       
         if(flag==true){
            $scope.OffHireDate.bunkerOffHireFromLsfo = parseFloat($scope.OffHireDate.bunkerOffHireFromLsfo) || 0.0;
            $scope.OffHireDate.bunkerRecordFromLsfo  = parseFloat($scope.OffHireDate.bunkerRecordFromLsfo)  || 0.0;
            $scope.OffHireDate.bunkerOnHireFromLsfo  = parseFloat($scope.OffHireDate.bunkerOnHireFromLsfo)  || 0.0;
                $scope.OffHireDate.totalBunkerLsfo = ($scope.OffHireDate.bunkerOffHireFromLsfo + $scope.OffHireDate.bunkerRecordFromLsfo )
                -($scope.OffHireDate.bunkerOnHireFromLsfo);
        } else if (flag==false) {
               $scope.OffHireDate.bunkerOffHireFromHsfo = parseFloat($scope.OffHireDate.bunkerOffHireFromHsfo) || 0.0;
               $scope.OffHireDate.bunkerRecordFromHsfo  = parseFloat($scope.OffHireDate.bunkerRecordFromHsfo) || 0.0; 
               $scope.OffHireDate.bunkerOnHireFromHsfo  = parseFloat($scope.OffHireDate.bunkerOnHireFromHsfo) || 0.0;
               $scope.OffHireDate.totalBunkerHsfo = ($scope.OffHireDate.bunkerOffHireFromHsfo + $scope.OffHireDate.bunkerRecordFromHsfo)
               - ($scope.OffHireDate.bunkerOnHireFromHsfo);
            
        }
            
        }
   
   $scope.sumOfBunkerscalcval = function(flag){
       
       if(flag==true){
          $scope.OffHireDate.bunkerOffHireFromLsmgo = parseFloat($scope.OffHireDate.bunkerOffHireFromLsmgo) || 0.0;
          $scope.OffHireDate.bunkerRecordFromLsmgo  = parseFloat($scope.OffHireDate.bunkerRecordFromLsmgo)  || 0.0;
          $scope.OffHireDate.bunkerOnHireFromLsmgo = parseFloat($scope.OffHireDate.bunkerOnHireFromLsmgo)  || 0.0;
              $scope.OffHireDate.totalBunkerLsmgo = ($scope.OffHireDate.bunkerOffHireFromLsmgo + $scope.OffHireDate.bunkerRecordFromLsmgo )
              -($scope.OffHireDate.bunkerOnHireFromLsmgo);
      } else if (flag==false) {
             $scope.OffHireDate.bunkerOffHireFromVlsfo = parseFloat($scope.OffHireDate.bunkerOffHireFromVlsfo) || 0.0;
             $scope.OffHireDate.bunkerRecordFromVlsfo  = parseFloat($scope.OffHireDate.bunkerRecordFromVlsfo) || 0.0; 
             $scope.OffHireDate.bunkerOnHireFromVlsfo  = parseFloat($scope.OffHireDate.bunkerOnHireFromVlsfo) || 0.0;
             $scope.OffHireDate.totalBunkerVlsfo = ($scope.OffHireDate.bunkerOffHireFromVlsfo + $scope.OffHireDate.bunkerRecordFromVlsfo)
             - ($scope.OffHireDate.bunkerOnHireFromVlsfo);
          
      }
          
      }
   
  //Top find which object Property is Updated  
    var hireObj = angular.copy($scope.OffHireDate,hireObj);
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
      if(changedVariable.indexOf("FromFo") > -1){ changedVariable =  "0" ;}
      else if(changedVariable.indexOf("FromDo") > -1){ changedVariable =  "1" ;}
      else if(changedVariable.indexOf("FromLsfo") > -1){ changedVariable =  "2" ;}
      else if(changedVariable.indexOf("FromHsfo") > -1){ changedVariable =  "3" ;}
      else if(changedVariable.indexOf("FromLsmgo") > -1){ changedVariable =  "4" ;}
      else if(changedVariable.indexOf("FromVlsfo") > -1){ changedVariable =  "5" ;}
      switch (changedVariable) {
          case "vesselCode":
              $scope.getVoyageList($scope.OffHireDate.vesselCode) ;
              $scope.OffHireDate.service = '';
              break;
          case "voyageId":
              $scope.OffHireDate.service = $scope.selectedVoyage.speed;
              $scope.getDropdownList($scope.selectedVoyage.id);
              break;
          case "offHireFrom":
             var match = $scope.OffHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
             var date =   new Date(match[3],match[2]-1, parseInt(match[1])+1);
             $('#offHireTo .datetimepick').data("DateTimePicker").minDate( date);
          case  "0":
              $scope.sumOfBunkers(true);
              break;
          case  "1":
              $scope.sumOfBunkers(false);
              break;
          case  "2":
              $scope.sumOfBunkerscalc(true);
              break;
          case  "3":
              $scope.sumOfBunkerscalc(false);
              break;
              
          case  "4":
              $scope.sumOfBunkerscalcval(true);
              break;
          case  "5":
              $scope.sumOfBunkerscalcval(false);
              break;
              
          case "offHireTo":
              var matchFrom = $scope.OffHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              var matchTo = $scope.OffHireDate.offHireTo.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              if(matchFrom.length>0){
                  
                  var month = parseInt(matchFrom[2]) - 1;
                  matchFrom[2] = month;
                  
                  var month1 = parseInt(matchTo[2]) - 1;
                  matchTo[2] = month1;
                  
                  var date = new Date(matchFrom[3],matchFrom[2], matchFrom[1], matchFrom[4],matchFrom[5]);
                  var date1 = new Date(matchTo[3],matchTo[2], matchTo[1],matchTo[4],matchTo[5]); 
                  $scope.OffHireDate.totalOffHire = $scope.calculateDateDiff(date,date1);
              }
              break;
            
       }
  };
  
  
  
/*//To load Dependent DropDown 
  $scope.loadDropDown = function(changedVariable) {
      if(changedVariable.indexOf("FromLsfo") > -1){ changedVariable =  "0" ;}
      else if(changedVariable.indexOf("FromHsfo") > -1){ changedVariable =  "1" ;}
      
      switch (changedVariable) {
          case "vesselCode":
              $scope.getVoyageList($scope.OffHireDate.vesselCode) ;
              $scope.OffHireDate.service = '';
              break;
          case "voyageId":
              $scope.OffHireDate.service = $scope.selectedVoyage.speed;
              $scope.getDropdownList($scope.selectedVoyage.id);
              break;
          case "offHireFrom":
             var match = $scope.OffHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
             var date =   new Date(match[3],match[2]-1, parseInt(match[1])+1);
             $('#offHireTo .datetimepick').data("DateTimePicker").minDate( date);
          case  "0":
              $scope.sumOfBunkerscalc(true);
              break;
          case  "1":
              $scope.sumOfBunkerscalc(false);
              break;
          case "offHireTo":
              var matchFrom = $scope.OffHireDate.offHireFrom.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              var matchTo = $scope.OffHireDate.offHireTo.match(/^(\d+)\/(\d+)\/(\d+) (\d+)\:(\d+)$/);
              if(matchFrom.length>0){
                  var date = new Date(matchFrom[3],matchFrom[2], matchFrom[1], matchFrom[4],matchFrom[5]);
                  var date1 = new Date(matchTo[3],matchTo[2], matchTo[1],matchTo[4],matchTo[5]); 
                  $scope.OffHireDate.totalOffHire = $scope.calculateDateDiff(date,date1);
              }
              break;
            
       }
  };*/

  $scope.calculateDateDiff = function(date,date1){
        var diff = new Date();
    /*    alert(date.getTime());
        alert(date1.getTime());
        alert(Math.abs(date1.getTime() - date.getTime()));*/
          diff.setTime(Math.abs(date1.getTime() - date.getTime()));
        
        var timediff = diff.getTime();
        var  weeks = Math.floor(timediff / (1000 * 60 * 60 * 24 * 7));
          timediff -= weeks * (1000 * 60 * 60 * 24 * 7);
       // var   days = Math.floor(timediff / (1000 * 60 * 60 * 24)); 
          var   days = Math.floor((date1.getTime() - date.getTime()) / 1000 / 60 / 60 / 24);
          timediff -= days * (1000 * 60 * 60 * 24);
        var  hours = Math.floor(timediff / (1000 * 60 * 60)); 
          timediff -= hours * (1000 * 60 * 60);
        var  mins = Math.floor(timediff / (1000 * 60)); 
          timediff -= mins * (1000 * 60);
        var diffString = weeks+" weeks,"+days+" days,"+hours+" hours,"+
          mins+ " mins";
        return diffString;
  }
  
  //To watch a Object Collection
  $scope.$watchCollection('OffHireDate', function(newVal, oldVal) {
      if(newVal !=undefined){
      var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
      if (angular.isDefined(last_changed) && last_changed != null) {
          $scope.loadDropDown(last_changed);
      }
      }
  },true);
  var message="This should be Required!!";
  var requiredFields = [];
  requiredFields.push({id:"vesselCode",dependent:false,name:"Vessel Name"});
  requiredFields.push({id:"voyageId",dependent:false,name:"Voyage"});
  requiredFields.push({id:"offHireFrom",dependent:false,name:"Off Hire From"});
  requiredFields.push({id:"offHireTo",dependent:false,name:"Off Hire To"});
  requiredFields.push({id:"dlsopTime",dependent:false,name:"DLSOP Time"});
  requiredFields.push({id:"portId",dependent:false,name:"Port of Call"});
  //requiredFields.push({id:"portId",dependent:true,fields:"fromPort,toPort",name:"Port of Call",fieldname:"Streaming From,Streaming To"});

  $scope.formValidate = function(){
      var resultObj = {};
      angular.forEach(requiredFields, function (requiredFields) {
          console.log($scope.OffHireDate["portId"]);
          var id = requiredFields.id;
          if($scope.OffHireDate[id]!=null && ($scope.OffHireDate[id]).length < 1){
                 if(requiredFields.dependent){
                     var fieldValues = requiredFields.fields.split(",");
                     var fieldName = requiredFields.fieldname.split(",");
                       if($scope.OffHireDate[fieldValues[0]].length < 1 && $scope.OffHireDate[fieldValues[1]].length < 1){
                           resultObj["Ethier "+requiredFields.name+" or "+fieldName[0]+" and "+fieldName[1]] = message;
                       }else if($scope.OffHireDate[fieldValues[0]].length<1){
                           resultObj[fieldValues[0]] = message;
                       }else if($scope.OffHireDate[fieldValues[1]].length<1){
                           resultObj[fieldValues[1]] = message; 
                       }
                 }else{
                     resultObj[requiredFields.name] = message;
                 }
          }
          if($scope.OffHireDate[id]==null){
              resultObj[requiredFields.name] = message;
          }
          
      });
      console.log(resultObj);
      return resultObj;
  };
  
  $scope.clearUnselected = function (fieldScope,name) {
      $timeout(function () {
          if (!$scope.OffHireDate[fieldScope]) {  
              $scope.OffHireForm[name].$setViewValue('');
              $scope.OffHireForm[name].$render();
          }else{
          }
      }, 250);    
  };
  
  $scope.setSelected = function(item,fieldScope){
      $scope.OffHireDate[fieldScope] = item.id;
  };
  
//download
  
  $scope.fileDownload = function() {

      $("#fileExport").bind('click', function() {
      });
      $("#fileExport").simulateClick1('click');

  }
//download
  
  $scope.fileDownloadNew = function() {

      $("#fileExportNew").bind('click', function() {
      });
      $("#fileExportNew").simulateClick1('click');

  }
  $.fn.simulateClick1 = function() {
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
  

  $scope.downloadNewFile = function(id) {
      $("#tbnewExport" + id).bind('click', function() {
          // alert('clicked');

      });
      $("#tbnewExport" + id).simulateClick('click');
  }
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
  
  //upload profile
  
  
  $rootScope.uploadFile = function(element) {
      $scope.imgfile = element.files[0];
      var imgfile = $scope.imgfile;

      
  }

  $scope.fileName = "/pictures/no-image-icon.jpg";
  $scope.imgFilePath = "";
  $rootScope.uploadOffhire = function(uploadOffhire) {
   console.log("upload Id++++++ " +uploadOffhire)
      var imgfile = $scope.imgfile;
      var fileExtension = imgfile.name;
      fileExtension = fileExtension.substring(0, fileExtension.indexOf("."));
      var frmData = new FormData();
      frmData.append("file", imgfile);
      frmData.append("fileName",fileExtension );
      $scope.imgfile = frmData;
      $.ajax({
          type : "POST",
          url : "app/offHire/uploadfile",
          data : frmData,
          contentType : false,
          processData : false,
          success : function(result) {
              $scope.imgFilePath = result.imgPath + "?";
              $scope.OffHireDate.uploadPhoto = result.imgPath;
              
              console.log("$scope.OffHireDate.uploadPhoto" +$scope.OffHireDate.uploadPhoto)
              if (result.success) {
                  logger.logSuccess("File Uploaded Successfully");
              } else {
                 
              }
          }
      });
  };

  $scope.checkundefined = function(value) {
      var invalid = false;
      if (value == undefined || value == 'undefined' || value == null || value == 'null' || value == '') {
          invalid = true;
      }
      return invalid;

  }
  
  //Upload Offhire files New

  $rootScope.uploadFile = function(element) {
      $scope.excelfile = element.files[0];
  }
  $scope.files = [];
  $scope.OffHireDate.files = [];
  $scope.adduploadfiles = function() {
      var obj = []

      if ($scope.checkundefined($scope.excelfile)) {
          logger.logError("Please select the file");
      } else {
          obj = $filter('filter')($scope.OffHireDate.files, {
              filename : $scope.excelfile.name
          }, true);
      }
      if (obj != undefined && obj.length > 0) {
          logger.logError($scope.excelfile.name + " same file already added");
	  } else {
		  var frmData = new FormData();
		  frmData.append("file", $scope.excelfile);
		  $.ajax({
			  type: "POST",
			  url: "app/commonUtility/validateFile",
			  data: frmData,
			  contentType: false,
			  processData: false,
			  success: function(result) {
				  if (!result.success) {
					  logger.logError(result.message);
				  } else {
					  $timeout(function() {
						  $scope.files.push($scope.excelfile);
						  $scope.OffHireDate.files.push({
							  filename: $scope.excelfile.name,
							  filepath: '',
							  offHireId: ''
						  });
					  }, 1000);
				  }
			  }
		  });

	  }

  }
  $scope.deleteuploadfiles = function(filename) {
      $scope.tempfiles = [];
      $scope.tempfilename = [];
      angular.forEach($scope.files, function(row, index) {
          if (filename != row.name) {
              $scope.tempfiles.push(row);
          }

      });

      angular.forEach($scope.OffHireDate.files, function(row, index) {
          if (filename != row.filename) {
              $scope.tempfilename.push(row);
          }

      });
      $scope.files = $scope.tempfiles;
      $scope.OffHireDate.files = $scope.tempfilename;

  }

  
  $rootScope.uploadFileNew = function(element) {
      $scope.imgfileNew = element.files[0];
      var imgfile = $scope.imgfile;

      
  }
  $scope.fileNameNew = "/pictures/no-image-icon.jpg";
  $scope.imgFilePathNew = "";
  $rootScope.uploadOffhireNew = function(uploadOffhire,offHireId) {
      console.log("upload Id++++++ " +uploadOffhire)
         var imgfile = $scope.imgfileNew;
         var fileExtension = imgfile.name;
         fileExtension = fileExtension.substring(0, fileExtension.indexOf("."));
         var frmData = new FormData();
         frmData.append("file", imgfile);
         frmData.append("fileName",fileExtension );
         frmData.append("offHireId",offHireId );
         $scope.imgfileNew = frmData;
         $.ajax({
             type : "POST",
             url : "app/offHire/uploadOffhirefile",
             data : frmData,
             contentType : false,
             processData : false,
             success : function(result) {
                 $scope.imgFilePathNew = result.imgPath + "?";
                 $scope.OffHireDate.uploadOffhirePath = result.imgPath;
                 
                 console.log("$scope.OffHireDate.uploadPhoto" +$scope.OffHireDate.uploadOffhirePath)
                 if (result.success) {
                     logger.logSuccess("File Uploaded Successfully");
                 } else {
                    
                 }
             }
         });
     };
  
  

});
