/**
 * list page
 */
app.controller('surveyorReportEntryCtrl', function($scope, $controller,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state, $stateParams) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    
    $scope.getSurveyorReportEntryListUtil = function(limit, offset) {
      var start = new Date().getTime();

        var url = 'app/surveyreportentry/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("data.lSurveyorReportEntryBean::::::::::::::ragsthala::::::::::::::::::::::::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushSREntryListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.pushSREntryListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lSurveyorReportEntryBean)) {
           
            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lSurveyorReportEntryBean);

        }
    };
    $scope.getSurveyorReportEntryListUtil();

    $scope.add = function(){
        $state.go('app.commercial.bunkerratesurveyor.surveyorreportentry.add');
    };   
   
    $scope.editRowBtn = function(surveyorEntryNo){
        $location.path("/bunkerRateSurveyor/surveyorReportEntry/edit/"+surveyorEntryNo);
    };
   
    $scope.deleteRow = function(surveyorEntryNo) {
        ngDialog.close();
        ngDialog.open({
            template : 'srEntryDeleteModal',
            scope :$scope,
            controller: $controller('surveyorReportEntryDeleteCtrl', {
                $scope: $scope,
                surveyorEntryNo: surveyorEntryNo
            })
        });      
   };
});
app.controller('surveyorReportEntryDeleteCtrl', function($scope, $http,ngDialog,logger,$location,surveyorEntryNo) {
    console.log(surveyorEntryNo);
    $scope.DeleteConfirm = function(){
        $http.get('app/surveyreportentry/delete?surveyorEntryNo='+surveyorEntryNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.surveyorEntryNo !== surveyorEntryNo;
                });
                ngDialog.close();
            }else{
                logger.logError("Unable to Delete");
                ngDialog.close();
            }
        }).error(function(data) {
            console.log("data" + data);
        });
       
    }
    
    $scope.closeCBPDialog = function() {
        ngDialog.close();
     };
});
app.controller('surveyorReportEntryAddCtrl', function($scope, $window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$stateParams,validationService,toaster) {
    
    $scope.arrangedBunkerConfirmList =[];
    $scope.vesselList=[];
    $scope.supplierList=[];
    $scope.surveyorList=[];    
    $scope.fueltypeList = [{id:'FO', text:'Fuel Oil'},{id:'GO', text:'Gas Oil'},{id:'VLSFO', text:'VLSFO'},{id:'LSMGO', text:'LSMGO'}]
    $scope.edit=false;
    
    $scope.surveyReportEntryData = {
            bunkerConfNo:'', surveyorDate:'', supplierCode:'',supplierName:'', vesselCode:'', vesselName:'', portCode:'', 
            surveyor:'',surveyorName:'', purchaseOrderNo:'', srtables:[]
    };
    
    $("#surveyor_Date").datetimepicker({
        format : 'DD/MM/YYYY'
    });
  
    /**
     * get and fetch current date by default..
     */
    $scope.getCurrentDate = function(){
        var today = new Date();
        var dd = today.getDate();
        var mm = today.getMonth() + 1;

        var yyyy = today.getFullYear();
        if (dd < 10) { dd = '0' + dd }
        if (mm < 10) { mm = '0' + mm }
        var today = dd + '/' + mm + '/' + yyyy;
        $scope.surveyReportEntryData.surveyorDate = today;        
    }
    $scope.getCurrentDate();
    
    /**
     * dropdown Datas
     */
    $scope.dropdownData = function(){
        $http.get('app/surveyreportentry/getArrangedBunkerConfirmList').success(function(datas) {
            $scope.arrangedBunkerConfirmList = datas.lSelectivityBean;
            }).error(function(datas) {
        });
        
        $http.get('app/commonUtility/getVesselList').success(function(datas) {
            $scope.vesselList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getSurveyorList').success(function(datas) {
            $scope.surveyorList = datas;
            }).error(function(datas) {
        });
        $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.portList = datas;
            }).error(function(datas) {
        });
    }
    $scope.dropdownData();
    
    /**
     * Dropdown Onchange
     */
    
    $scope.loadBunkerConfirmDetails = function(){
        $scope.$watch("surveyReportEntryData.bunkerConfNo",function(newValue,oldValue){
            if(newValue!="" && newValue!=undefined && newValue!=null){
                $http.get('app/surveyreportentry/getBunkerConfirmDetails?bunkerConfNo='+newValue).success(function(datas) {
                    console.log(datas);
                    $scope.surveyReportEntryData = datas;
                    $scope.getCurrentDate();
                    }).error(function(datas) {
                });
            }
        });
    }
    
    //Top find which object Property is Updated  
    var surveyReportEntryObj = angular.copy($scope.surveyReportEntryData,surveyReportEntryObj);
    var arrayOfValues = Object.keys(surveyReportEntryObj);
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
          case "bunkerConfNo":
              $scope.loadBunkerConfirmDetails();
              break;          
           }
  };

  //To watch a Object Collection
  $scope.$watchCollection('surveyReportEntryData', function(newVal, oldVal) {
      if(newVal !=undefined){
          var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
          if (angular.isDefined(last_changed) && last_changed != null) {
              $scope.loadDropDown(last_changed);
          }
      }
  },true);
    
    
    /**
     * load detail table
     */
    $scope.loadSRTable = function() {
        var srtable = {};
        srtable = {
              select : '', fueltype:'', nominated:'', asPerBDN:'', asPerSurveyor:'', supplyDate:''
              /*lpo:'',surveyCost:'', surveyorInvoice:''     */
          };
        $scope.surveyReportEntryData.srtables.push(srtable);
       /* $timeout(function() {
            $('#supply_Date0').datetimepicker({
                format : 'DD/MM/YYYY'
                });   
        }, 2);*/
    }

    
    //add Row
    $scope.addRow = function(tables) {
      var len = tables.length;
      var table = {
              select : '', fueltype:'', nominated:'', asPerBDN:'', asPerSurveyor:'', supplyDate:''
              /*lpo:'',surveyCost:'', surveyorInvoice:''*/ 
          };
     
      tables.push(table);
    };

    //remove Row
    $scope.removeRow = function(table) {
        $scope.tablerow = [];
        angular.forEach(table, function(row, index) {
            var check = row.select;// $('#section' + index + ':checked').val();
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        //table.cbpTblRow = $scope.tablerow;
        $scope.surveyReportEntryData.srtables = $scope.tablerow;
    };
    
    $scope.loadSRTable();

    

    /**
     * Edit Details
     */
    var surveyorEntryNo=$stateParams.surveyorEntryNo;
    if(surveyorEntryNo == undefined || surveyorEntryNo == null || surveyorEntryNo ==""){
        $scope.edit=false;
    }else{
        var locationurl =$location.url();
        /*if(locationurl.indexOf("copy") > -1){
            $scope.edit =false; 
        }else  if(locationurl.indexOf("view") > -1){
            $scope.isView = true;
        } else{
            $scope.edit =true;
        }*/
        $scope.edit =true;
        
        $http.get('app/surveyreportentry/getSurveyReportEntryDetailforEdit?surveyorEntryNo='+surveyorEntryNo).success(function(data) {
            $scope.surveyReportEntryData =data;
            console.log($scope.surveyReportEntryData);            
            
        }).error(function(data) {
        });
    }
    
    
    
    
    
    $scope.submit = function(surveyReportEntryForm){
        if (new validationService().checkFormValidity($scope.surveyReportEntryForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.surveyReportEntryForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function(){
        
        $scope.surveyReportEntryData.surveyorDate =  $("#txtSurveyorDate").val();
        /*angular.forEach($scope.surveyReportEntryData.srtables, function(key,index){
           key.supplyDate =  $("#txtSupplyDate"+index).val();
        });*/
        console.log($scope.surveyReportEntryData);
        if($scope.edit==false){
            $http.post('app/surveyreportentry/save', $scope.surveyReportEntryData).success(function(result) {
                console.log("result:::::::app/surveyreportentry/save:::::::::::");
                console.log(result);
                if(result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.commercial.bunkerratesurveyor.surveyorreportentry.list');
                } else {
                    logger.logError("Unable to Save. Please try again..!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }else{
            
            $http.post('app/surveyreportentry/update', $scope.surveyReportEntryData).success(function(result) {
                if(result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.commercial.bunkerratesurveyor.surveyorreportentry.list');
                } else {
                    logger.logError("Unable to Update.Please try again..!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
    };
    
    $scope.cancel = function(){
        $state.go('app.commercial.bunkerratesurveyor.surveyorreportentry.list');
    }
    
});
