/**
 * list page
 */
app.controller('surveyorInvoiceCtrl', function($scope, $controller,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService, $state, $stateParams) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;

    
    $scope.getSurveyorInvoiceListUtil = function(limit, offset) {
      var start = new Date().getTime();

        var url = 'app/surveyorInvoice/list?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            console.log("data.lSurveyorInvoiceBean::::::::::::::ragsthala::::::::::::::::::::::::::::::::");
            console.log(data);
            if (data.success == true) {
                $scope.pushSurveyInvoiceListUtil(data);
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
    $scope.pushSurveyInvoiceListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lSurveyorInvoiceBean)) {
            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lSurveyorInvoiceBean);

        }
    };
    $scope.getSurveyorInvoiceListUtil();

    $scope.add = function(){
        $state.go('app.commercial.bunkerratesurveyor.surveyorinvoice.add');
    };   
   
    $scope.editRowBtn = function(obj){
        if(obj.status!="Approved")
            $location.path("/bunkerRateSurveyor/surveyorInvoice/edit/"+obj.surveyorInvoiceNo);
        else
            logger.logError("Unable to Edit the Approved Record..!");
    };
    
    $scope.approve = function(objItem){
        $location.path("/bunkerRateSurveyor/surveyorInvoice/approve/"+objItem.surveyorInvoiceNo);
    }
   
    $scope.deleteRow = function(obj) {
        if(obj.status!="Approved"){
            ngDialog.close();
            ngDialog.open({
                template : 'srEntryDeleteModal',
                scope :$scope,
                controller: $controller('surveyorInvoiceDeleteCtrl', {
                    $scope: $scope,
                    surveyorInvoiceNo: obj.surveyorInvoiceNo
                })
            });       
        }else{
            logger.logError("Unable to Delete the Approved Record..!");
        }
           
   };
});
app.controller('surveyorInvoiceDeleteCtrl', function($scope, $http,ngDialog,logger,$location,surveyorInvoiceNo) {
    console.log(surveyorInvoiceNo);
    $scope.DeleteConfirm = function(){
        $http.get('app/surveyorInvoice/delete?surveyorInvoiceNo='+surveyorInvoiceNo).success(function(data) {
            if (data.success == true) {
                logger.logSuccess("Deleted Successfully!");
                $scope.rowCollection = $scope.rowCollection.filter(function(obj) {
                    return obj.surveyorInvoiceNo !== surveyorInvoiceNo;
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
app.controller('surveyorInvoiceAddCtrl', function($scope, $window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$stateParams,validationService,toaster) {
    
    $scope.arrangedBunkerConfirmList =[];
    $scope.companyList  = [];
    $scope.supplierList = [];
    $scope.currencyList = [];
    
    $scope.edit=false;
    $scope.isApprove=false;
    $scope.surveyInvoiceData = {
            puchaseInvoiceNo :'',
            surveyorInvoiceDate :'',
            partyInvoiceNo :'',
            bunkerConfNo:'',
            currency :'',
            description :'',
            supplier :'',
            partyInvoiceDate :'',
            exchangeRate:'',
            bcAmount:'',
            purchaseOrderNo :'',
            dueDate :'',
            company :'',
            tcAmount:'',
            
            supplierCode:'',supplierName:'', vesselCode:'', vesselName:'', portCode:'', 
            surveyor:'',surveyorCode:'', surveyorName:''
     };
    
    
    $('#pi_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
    $('#party_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
    });
     $('#du_date').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime: false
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
        $scope.surveyInvoiceData.surveyorInvoiceDate = today;
        $scope.surveyInvoiceData.partyInvoiceDate = today;
        $scope.surveyInvoiceData.dueDate = today;
    }
    $scope.getCurrentDate();
    
    /**
     * dropdown Datas
     */
    
    $scope.$watch('surveyInvoiceData.company', function(newValue, oldValue) {
        if (newValue != '' && newValue != undefined) {
        $http.get('app/generalinvoice/getCompanyCurrency?CompanyCode='+newValue).success(function(datas) {
            $scope.companyCurrency=datas.CurrencyCode;
            }).error(function(datas) {
        });
        }
    });
    $scope.dropdownData = function(){
        $http.get('app/surveyorInvoice/getArrangedBunkerConfirmList').success(function(datas) {
            $scope.arrangedBunkerConfirmList = datas.lSelectivityBean;
            }).error(function(datas) {
        });
       
        $http.get('app/usermaster/getCompanyList?formCode='+$('#form_code_id').val()).success(function(datas) {
            $scope.companyList = datas;
            var foundItemDest = $filter('filter')($scope.companyList, { baseCompany:  1 })[0];
            $scope.surveyInvoiceData.company=foundItemDest.id;
            }).error(function(datas) {
        });
        
        $http.get('app/purchaseinvoice/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
        $http.get('app/purchaseinvoice/getCurrencyList').success(function(datas) {
            $scope.currencyList = datas;
            }).error(function(datas) {
        });
   }
    $scope.dropdownData();
  
    
    /**
     * Dropdown Onchange
     */
    
    $scope.loadBunkerConfirmDetails = function(){
        $scope.$watch("surveyInvoiceData.bunkerConfNo",function(newValue,oldValue){
            if(newValue!="" && newValue!=undefined && newValue!=null){
                $http.get('app/surveyreportentry/getBunkerConfirmDetails?bunkerConfNo='+newValue).success(function(datas) {
                    debugger;
                    $scope.surveyInvoiceData.supplierCode=datas.surveyorCode;
                    $scope.surveyInvoiceData.supplierName=datas.surveyorName;
                    $scope.surveyInvoiceData.vesselCode=datas.vesselCode;
                    $scope.surveyInvoiceData.vesselName=datas.vesselName;
                    $scope.surveyInvoiceData.portCode=datas.portCode;
                    //$scope.surveyInvoiceData.surveyor=datas.surveyor;
                    //  $scope.surveyInvoiceData.surveyorCode=datas.surveyorCode;
                   /// $scope.surveyInvoiceData.surveyorName=datas.surveyorName;
                    $scope.surveyInvoiceData.purchaseOrderNo=datas.purchaseOrderNo;
                    }).error(function(datas) {
                });
            }else{
                $scope.surveyInvoiceData.supplierCode='';
                $scope.surveyInvoiceData.supplierName='';
                $scope.surveyInvoiceData.vesselCode='';
                $scope.surveyInvoiceData.vesselName='';
                $scope.surveyInvoiceData.portCode='';
                /*$scope.surveyInvoiceData.surveyorCode='';
                $scope.surveyInvoiceData.surveyorName='';*/
                $scope.surveyInvoiceData.purchaseOrderNo='';
            }
        });
    }
    
    $scope.amountCalculation= function(localAmount){
        $scope.surveyInvoiceData.tcAmount = (parseFloat(localAmount, 10) * parseFloat($scope.surveyInvoiceData.exchangeRate)).toFixed(2);
    }

    $scope.amountLocalCalculation= function(USDAmount){
        $scope.surveyInvoiceData.bcAmount =  (parseFloat(USDAmount, 10) / parseFloat($scope.surveyInvoiceData.exchangeRate)).toFixed(2);
    }
    
    //Top find which object Property is Updated  
    var surveyInvoiceObj = angular.copy($scope.surveyInvoiceData,surveyInvoiceObj);
    var arrayOfValues = Object.keys(surveyInvoiceObj);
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
  $scope.$watchCollection('surveyInvoiceData', function(newVal, oldVal) {
      if(newVal !=undefined){
          var last_changed = $scope.checkWhichVariableHasUpdated(arrayOfValues, newVal, oldVal);
          if (angular.isDefined(last_changed) && last_changed != null) {
              $scope.loadDropDown(last_changed);
          }
      }
  },true);
    
    
    $scope.submit = function(surveyInvoiceForm){
        if (new validationService().checkFormValidity($scope.surveyInvoiceForm)) {
            $scope.save();
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.surveyInvoiceForm.$validationSummary), 5500, 'trustedHtml');
        }
    };

    $scope.save = function(){
        console.log($scope.surveyInvoiceData);
        if($scope.edit==false){
            $http.post('app/surveyorInvoice/save', $scope.surveyInvoiceData).success(function(result) {
                console.log("result:::::::app/surveyInvoice/save:::::::::::");
                console.log(result);
                if(result) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.commercial.bunkerratesurveyor.surveyorinvoice.list');
                } else {
                    logger.logError("Unable to Save. Please try again..!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }else{
            console.log("result:::::::app/surveyInvoice/save:::::::::::");
            console.log($scope.surveyInvoiceData);            
            $http.post('app/surveyorInvoice/update', $scope.surveyInvoiceData).success(function(result) {
                if(result) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.commercial.bunkerratesurveyor.surveyorinvoice.list');
                } else {
                    logger.logError("Unable to Update.Please try again..!");
                }
            }).error(function(result) {
                console.log("data" + result);
            });
        }
    };
    
   
    /**
     * Edit Details
     */
    var surveyorInvoiceNo = $stateParams.surveyorInvoiceNo;
   
    if(surveyorInvoiceNo == undefined || surveyorInvoiceNo == null || surveyorInvoiceNo ==""){
        $scope.edit = false;
    }else{
        var locationurl =$location.url();
        if(locationurl.indexOf("approve") > -1){
            $scope.edit =false;
            $scope.isApprove = true;
          
        } else{
            $scope.edit =true;
            $scope.isApprove = false;
        }
        $http.get('app/surveyorInvoice/getSurveyInvoiceDetailforEdit?surveyorInvoiceNo='+surveyorInvoiceNo).success(function(data) {
            console.log(data);
            $scope.surveyInvoiceData=data;
            $scope.surveyInvoiceData.supplierCode = data.surveyorCode;
            $scope.surveyInvoiceData.supplierName = data.surveyorName;
        }).error(function(data) {
        });
    }
    
    $scope.approveSurveyorInvoice= function(surveyInvoiceData){
        console.log("result:::::::app/surveyInvoice/save:::::::::::");
        console.log($scope.surveyInvoiceData);            
        $http.post('app/surveyorInvoice/approve', $scope.surveyInvoiceData).success(function(result) {
            if(result.success) {
                logger.logSuccess("Updated successfully!");
                $state.go('app.commercial.bunkerratesurveyor.surveyorinvoice.list');
            } else {
                logger.logError("Unable to Update.Please try again..!");
            }
        }).error(function(result) {
            console.log("data" + result);
        });
    }
    
    
    $scope.cancel = function(){
        $state.go('app.commercial.bunkerratesurveyor.surveyorinvoice.list');
    }
    
});
