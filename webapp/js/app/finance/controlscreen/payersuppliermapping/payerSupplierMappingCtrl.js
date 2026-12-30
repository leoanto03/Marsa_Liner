/**
 * list page
 */
app.controller('payerSupplierMappingListCtrl', function($scope, $controller,$window, $rootScope, $location, $http, logger, $log, 
        ngDialog, $modal, utilsService,$state) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.isDelete=true;
    $scope.isUpload=true;
    $scope.getPayerMappingListUtil = function(limit, offset) {
      var start = new Date().getTime();

        var url = 'app/payersuppliermap/psmaplist?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount + '&formCode='+$('#form_code_id').val();
        $http.get(url).success(function(data) {
           
            if (data.success == true) {
                $scope.pushCBPaymentListUtil(data);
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
    $scope.pushCBPaymentListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.lPayerSupplierMappingBean)) {
            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.lPayerSupplierMappingBean);
            $scope.userId = "M001";

        }
    };
    $scope.getPayerMappingListUtil();

    $scope.add = function(){
        $state.go('app.finance.controlscreen.payersuppliermapping.add');
    };
    
    $scope.editRowBtn = function(sNo){
        $location.url('/controlscreen/payersuppliermapping/edit?sNo='+sNo);
    };
    
    
    $scope.deleteRow = function(sNo,index) {
        ngDialog.openConfirm().then(function() {
            var myURL = 'app/payersuppliermap/delete';
            $http({
                method : 'post',
                url : myURL,
                data : sNo,
            }).success(function(data) {
                if (data == true) {
                  //  var tableData = $scope.rowCollection;
                    $scope.rowCollection.splice(index, 1);
                    logger.logSuccess("deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Error in Delete!");
                }
            }).error(function(data) {
                logger.logSuccess("Error in Delete!");
            });
        });

    };
    
    
    
    
});
app.controller('payerSupplierMappingAddCtrl', function($scope,$controller,$window,$filter, $rootScope, $location, $http, logger, $log, ngDialog, $modal, 
        utilsService,sharedProperties,$state,$injector,$timeout,$stateParams,validationService,toaster) {
    $scope.supplierList=[];
    $scope.payerList=[];
    $scope.payerSupplierMapModelData = {
            payerAcctCode:'',
            supplierAcctCode:'',
            sNo : ''
    }
    $scope.edit=false;
    $scope.getDropdownData= function(){
        $http.get('app/payersuppliermap/getPayerList').success(function(datas) {
            $scope.payerList = datas;
            }).error(function(datas) {
        });
        
        $http.get('app/payersuppliermap/getSupplierList').success(function(datas) {
            $scope.supplierList = datas;
            }).error(function(datas) {
        });
    }
    $scope.getDropdownData();
    
 
    
    
    $scope.submit= function(payerSuppMapForm,payerSupplierMapModelData){
		if (new validationService().checkFormValidity($scope.payerSuppMapForm)) {
			if ($scope.edit == false) {
				$scope.save();
			} else {
				$scope.update();
			}
        } else {
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.payerSuppMapForm.$validationSummary), 5500, 'trustedHtml');
        }
    }

  
    $scope.save = function(){
        if($scope.edit==false){          
                $http.post('app/payersuppliermap/save', $scope.payerSupplierMapModelData).success(function(result) {
                    console.log("result:::::::app/payersuppliermap/save:::::::::::");
                    console.log(result);
                    if(result.success) {
                        logger.logSuccess("Saved successfully!");
                        $location.path('/controlscreen/payersuppliermapping/list');
                        
                    } else {
                        logger.logError("Unable to Save!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            
        }
    }
    
    
    $scope.cancel = function(){
        $state.go('app.finance.controlscreen.payersuppliermapping.list');
    };
    
	var sNo = $location.search().sNo;
	if (sNo != undefined && sNo != '') {
		$scope.edit=true;
		$http.post('app/payersuppliermap/edit', sNo).success(function(result) {
			if (!result.success) {
				logger.logError("Please Try Again");
			} else {

				$scope.payerSupplierMapModelData.payerAcctCode = result.payerSupplierMappingBean.payerAcctCode;
				$scope.payerSupplierMapModelData.supplierAcctCode = result.payerSupplierMappingBean.supplierAcctCode;
				$scope.payerSupplierMapModelData.sNo = sNo;
				//$scope.edit = true;

			}
		}).error(function(data) {
			//  console.log("data" + data);
		});
	}else{
		$scope.edit=false;
	}
    
    $scope.update = function(){
        if($scope.edit==true){          
                $http.post('app/payersuppliermap/update', $scope.payerSupplierMapModelData).success(function(result) {
                    console.log("result:::::::app/payersuppliermap/update:::::::::::");
                    console.log(result);
                    if(result.success) {
                        logger.logSuccess("Updated successfully!");
                        $location.path('/controlscreen/payersuppliermapping/list');
                        
                    } else {
                        logger.logError("Unable to Update!");
                    }
                }).error(function(result) {
                    console.log("data" + result);
                });
            
        }
    }
    
});    

