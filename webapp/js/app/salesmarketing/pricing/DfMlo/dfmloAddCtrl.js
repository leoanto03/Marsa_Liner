'use strict';
app.controller('DfMloAddCtrl', function($scope, $rootScope,sharedProperties, 
        logger,$http,$filter, $location,$stateParams, validationService, toaster, $window, $timeout, ngDialog, $controller) {
        
    
    $scope.dgMloData = {
              dfId : '',
              customerName : '',
              sector : '',
              port : '',              
              dgMloDetail : []     
        };
    
    $scope.edit = false;
    $scope.mloList = [];
    $scope.sectorList = [];
    $scope.portList = [];
    
    
    
    
    $scope.getDropdownvalue = function() {
        
       
        
    $http.get('app/Quotation/getMloMaster').success(function(datas) {
        $scope.mloList = datas.lQuotationBean;
        }).error(function(datas) {
    }); 
    $http.get('app/commonUtility/getSectorList').success(function(datas) {
        $scope.sectorList = datas;
        }).error(function(datas) {
    });
    $http.get('app/commonUtility/getPortList').success(function(datas) {
        $scope.portList = datas;
        }).error(function(datas) {
    }); 
    
    };

    $scope.getDropdownvalue();
    
    /**
     * load Detail Table
     */
    $scope.loadTable = function() {
          var table = {};
          table = {
                  siNo: 1,
                  customerName : '',
                  sector : '',
                  port : ''
           };

          $scope.dgMloData.dgMloDetail.push(table);
          
      }

      $scope.loadTable();
    
    $scope.addRow = function(dgMloDetail) {
        var len = dgMloDetail.length;
        var table = {
                siNo: 1,
                customerName : '',
                sector : '',
                port : ''
                
             };
        table.siNo = len+1;
        dgMloDetail.push(table);
        
    };


    $scope.removeRow = function(dgMloDetail) {
        $scope.tablerow = [];
        angular.forEach(dgMloDetail, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tablerow.push(row);
            }
        });
        $scope.dgMloData.dgMloDetail = $scope.tablerow;

    };
    
    $scope.$watch('dgMloData.dgMloDetail[trIndex].customerName', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.mloList, function(value, indexs) {
                if(newValue == value.customerName){
                    $scope.dgMloData.dgMloDetail[$scope.$index].customerName=value.customerName;                  
                }
            });
        }else{
            $scope.dgMloData.dgMloDetail[$scope.$index].customerName='';         
        }
    });  
    
    $scope.$watch('dgMloData.dgMloDetail[trIndex].sector', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.sectorList, function(value, indexs) {
                if(newValue == value.sector){
                    $scope.dgMloData.dgMloDetail[$scope.$index].sector=value.sector;                  
                }
            });
        }else{
            $scope.dgMloData.dgMloDetail[$scope.$index].sector='';         
        }
    });
    
    $scope.$watch('dgMloData.dgMloDetail[trIndex].port', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
            angular.forEach($scope.portList, function(value, indexs) {
                if(newValue == value.port){
                    $scope.dgMloData.dgMloDetail[$scope.$index].port=value.port;                  
                }
            });
        }else{
            $scope.dgMloData.dgMloDetail[$scope.$index].port='';         
        }
    });
    
    
  $scope.cancel = function() {
        $location.path("/dfmlo/list");
  };
  
  
     
  $scope.save = function(DgMloForm,dgMloData) {
      
      
      if (new validationService().checkFormValidity($scope.DgMloForm)) {
          
      //$scope.dgMloList = $scope.dgMloData.dgMloDetail;
      var SaveData = $scope.dgMloData;      
      console.log("Save Detail");
      console.log(SaveData);
      
      var myURL = 'app/dfMlo/add';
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
          if(data.success==false){
              logger.logError("Unable to Save, Data Already Exists!");                     
        }else{
            logger.logSuccess(" Added Successfully");
            $scope.cancel();
        }
      }).error(function(data) {
          logger.logError("Unable to Save");
      });
  
  
  }else{
      
      toaster.pop('error', "Please fill the required fields", 
              logger.getErrorHtmlNew($scope.DgMloForm.$validationSummary), 555000, 'trustedHtml');
                 
  }
         
};

});

app.controller('DfMloEditCtrl', function($scope,$state, $rootScope, $http, $location, logger, $log, ngDialog, utilsService,toaster,validationService, sharedProperties) {
    
    $scope.dfId = sharedProperties.getObject();
    //var dfMloId = $scope.dfId;
    $scope.edit = true;
    
    $scope.dgMloData = {
            dfId : '',
            customerName : '',
            sector : '',
            port : '',
            dgMloDetail : []     
      };
    
    
  $scope.mloList = [];
  $scope.sectorList = [];
  $scope.portList = [];
  
  
  
  
  $scope.getDropdownvalue = function() {
      
     
      
  $http.get('app/Quotation/getMloMaster').success(function(datas) {
      $scope.mloList = datas.lQuotationBean;
      }).error(function(datas) {
  }); 
  $http.get('app/commonUtility/getSectorList').success(function(datas) {
      $scope.sectorList = datas;
      }).error(function(datas) {
  });
  $http.get('app/commonUtility/getPortList').success(function(datas) {
      $scope.portList = datas;
      }).error(function(datas) {
  }); 
  
  };

  $scope.getDropdownvalue();
  
  
 
  
  
  
  /**
   * load Detail Table
   */
  

  /*$scope.loadTable = function() {
      var table = {};
      table = {
              siNo: 1,
              customerName : '',
              sector : '',
              port : ''
       };

      $scope.dgMloData.dgMloDetail.push(table);
      
  }

  $scope.loadTable(); */
  
  $scope.dgMloData.dgMloDetail = [{
      row : []
  }];
  
  $scope.addRow = function(dgMloDetail) {
      var len = dgMloDetail.row.length;
      var table = {
              
              customerName : '',
              sector : '',
              port : '',
              rowheader : []
              
           };
      
      dgMloDetail.row.push(table);
      
  };


  $scope.removeRow = function(dgMloDetail) {
      $scope.tablerow = [];
      angular.forEach(dgMloDetail, function(row, index) {
          var check = row.select;
          console.log(index);
          if (check == undefined || check == "") {
              $scope.tablerow.push(row);
          }
      });
      $scope.dgMloData.dgMloDetail = $scope.tablerow;

  };
  
  $scope.$watch('dgMloData.dgMloDetail[trIndex].customerName', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          angular.forEach($scope.mloList, function(value, indexs) {
              if(newValue == value.customerName){
                  $scope.dgMloData.dgMloDetail[$scope.$index].customerName=value.customerName;                  
              }
          });
      }else{
          $scope.dgMloData.dgMloDetail[$scope.$index].customerName='';         
      }
  });  
  
  $scope.$watch('dgMloData.dgMloDetail[trIndex].sector', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          angular.forEach($scope.sectorList, function(value, indexs) {
              if(newValue == value.sector){
                  $scope.dgMloData.dgMloDetail[$scope.$index].sector=value.sector;                  
              }
          });
      }else{
          $scope.dgMloData.dgMloDetail[$scope.$index].sector='';         
      }
  });
  
  $scope.$watch('dgMloData.dgMloDetail[trIndex].port', function(newValue, oldValue) {
      if (newValue != '' && newValue != undefined) {
          angular.forEach($scope.portList, function(value, indexs) {
              if(newValue == value.port){
                  $scope.dgMloData.dgMloDetail[$scope.$index].port=value.port;                  
              }
          });
      }else{
          $scope.dgMloData.dgMloDetail[$scope.$index].port='';         
      }
  });
  
  $scope.cancel = function() {
      $location.path("/dfmlo/list");
};
  

/*$scope.edit = function(dfMloId) {
    var url = 'app/dfMlo/edit';
    $http.get(url).success(function(result) {
        console.log(result);
        $scope.dgMloData.customerName = result.customerName;    
        $scope.dgMloData.sector = result.sector;
        $scope.dgMloData.port = result.port;
        $scope.dgMloData.dgMloDetail[0].row = result.dgMloDetail;
        
    }).error(function(result) {
        logger.logError("Error Please Try Again");
    });
}

$scope.getVesselAllocationData(dfMloId);*/


  if ($scope.dfId == undefined) {
      var customerName = $scope.dgMloData.customerName;
      var sector = $scope.dgMloData.sector;
      var port = $scope.dgMloData.port;      
      $scope.edit = false;
      
  } else {
      $http.post('app/dfMlo/edit', $scope.dfId).success(function(result) {

          if (result.edit == false) {
              logger.logError("Please Try Again");
          } else {
              $scope.edit = true;
              console.log("result");
              console.log(result);
             /* $scope.dgMloData.customerName = result.customerName;
              $scope.dgMloData.sector = result.sector;
              $scope.dgMloData.port = result.port;*/
              $scope.dgMloData.dgMloDetail = result.lDfMloBean;
             
          }
      }).error(function(data) {
          console.log("data" + data);
      });
  }
  
  $scope.update = function(DgMloForm,dgMloData) {
      if (new validationService().checkFormValidity($scope.DgMloForm)) {
          $scope.dgMloData.dfId = $scope.dfId;
      var updateData = $scope.dgMloData;
      console.log("update data")
      console.log(updateData)
      
   var myURL = 'app/dfMlo/update';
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
          logger.logSuccess(" Updated Successfully");
          $location.path("/dfmlo/list");
         // $scope.cancel();
          if(data.success==true){
              
      
           
              
          }else{
              logger.logSuccess("Not Updated!");
          }
      }).error(function(data) {
          logger.logSuccess("Error!");
      });
      }
      
      else{
          toaster.pop('error', "Please fill the required fields", 
                  logger.getErrorHtmlNew($scope.DgMloForm.$validationSummary), 555000, 'trustedHtml');
          }

  };

  /*$scope.reset1 = function() {
      $scope.dgMloData = [];
      $scope.getDropdownvalue();
      $http.post('app/dfMlo/edit', dfId).success(function(result) {

          if (result.isEdit == false) {
              logger.logError("Please Try Again");
          } else {

              console.log(result);
              $scope.dgMloData.customerName = result.customerName;
              $scope.dgMloData.sector = result.sector;
              $scope.dgMloData.port = result.port;
             
              $scope.dgMloData.isEdit = true;
          }
      }).error(function(data) {
          console.log("data" + data);
      });
  } 
*/

  
 
  
});
  
 