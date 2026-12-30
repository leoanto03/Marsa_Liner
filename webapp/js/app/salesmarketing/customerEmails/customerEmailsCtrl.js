'use strict';
app.controller('customerEmailsCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window) {
   /* $scope.pageCounters = [ 10, 15, 20, 25, 50,75,100,125, 150];*/
   $scope.showExcel = true;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.customerList = [];
    $scope.itemsByPage = 150;
    $scope.getList = function() {
        var url = 'customerService/customerEmail/customerListNew?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true && !utilsService.isUndefinedOrNull(data.customerList)) {
                $scope.customerList = data.customerList;
                
                console.log("get list")
                console.log($scope.customerList )
                $scope.customerShortNameList = data.customerNames;
                sharedProperties.setObject($scope.emptyObject);
            }
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
        $scope.offsetCount = $scope.offsetCount + $scope.limitCount;
    };

    $scope.getList();


   /* $scope.add = function() {
        $state.go('app.finance.controlscreen.customer-add');
    };
*/

$scope.deleteCustomer=function(customerCode,index){
    ngDialog.openConfirm().then(function() { 
    var url='app/customer/deleteCustomer?customerCode='+customerCode;
    $http.get(url).success(function(success){
        if(success){
            logger.logSuccess("Customer deleted successfully");
            $scope.customerList.splice(index,1);
        }else{
            logger.logError("Error Please Try Again");
        }
    }).error(function(data) {
        logger.logSuccess("Error in Delete!");
    });
    }, function(reason) {
        console.log('Modal promise rejected. Reason: ', reason);
    });

};

$scope.editRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/customerservicedepartment/customerEmails/edit?customerCode='+objCustomerItem.customerCode);
};
$scope.viewRow = function(objCustomerItem) {
    console.log(objCustomerItem);
    $location.url('/controlscreen/customer/view?customerCode='+objCustomerItem.customerCode);
};

	$scope.excel = function() {
		$http.post("customerService/customerEmail/generateExcel").success(function(response) {



			$('#exportXl').append('<a id="tbExcelExport" stype="display:none" href="filePath/CustomerEmail.xlsx" download="CustomerEmail.xlsx"></a>');
			$("#tbExcelExport").bind('click', function() {
			});
			$('#tbExcelExport').simulateClick('click');

		}).error(function(result) {
			logger.logError("Error Please Try Again");
		});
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



	}



});
app.controller('customerEmailsEditCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window) {
    $scope.CustomerMasterData={};
    if($location.search().customerCode != undefined){
    var url = 'customerService/customerEmail/editCustomer?customerCode='+$location.search().customerCode;
    $http.get(url).success(function(data) { 
        
        console.log("edit data")
        console.log(data)
        $scope.CustomerMasterData=data;
    }).error(function(data) {
        logger.logError("Error Please Try Again");
    });
    }
    $scope.cancel = function() {
        $location.path("customerservicedepartment/customerEmails");
     };
     $scope.update =function(customerForm,obj){
         var isValid=true;
         if(!utilsService.isUndefinedOrNull(obj.email)){
             if(!$scope.checkMail(obj.email)){
                 logger.logError('Please Enter valid email id.')
                 isValid=false;
             }
         }
         if(!utilsService.isUndefinedOrNull(obj.bookingCntctPrsnEmail)){
             if(!$scope.checkMail(obj.bookingCntctPrsnEmail)){
                 logger.logError('Please Enter valid Booking Contact Person email id.')
                 isValid=false;
             }
         }
         if(!utilsService.isUndefinedOrNull(obj.pricingCntctPrsnEmail)){
             if(!$scope.checkMail(obj.pricingCntctPrsnEmail)){
                 logger.logError('Please Enter valid Pricing Contact Person email id')
                 isValid=false;
             }
         }
         if(!utilsService.isUndefinedOrNull(obj.operationsCntctPrsnEmail)){
             if(!$scope.checkMail(obj.operationsCntctPrsnEmail)){
                 logger.logError('Please Enter valid Operation Contact Person email id')
                 isValid=false;
             }
         }
         if(!utilsService.isUndefinedOrNull(obj.inanceCntctPrsnEmail)){
             if(!$scope.checkMail(obj.inanceCntctPrsnEmail)){
                 logger.logError('Please Enter valid Arrival notice contact person Email')
                 isValid=false;
             }
         }
         
          if(!utilsService.isUndefinedOrNull(obj.arrivalnoticeEmail)){
             if(!$scope.checkMail(obj.arrivalnoticeEmail)){
                 logger.logError('Please Enter valid Finance Contact Person email id')
                 isValid=false;
             }
         }
         if(isValid){
         $http.post('customerService/customerEmail/updateCustomer',obj).success(function(result){
            console.log(result) 
            if(result.success){
                logger.logSuccess('Updated Successfully');
                $location.path("customerservicedepartment/customerEmails");
            }else{
                logger.logError('Not Updated')
            }
         });
         }
         
     }
     
     $scope.checkMail =function(emailIds){
         var ids=[];
         var regex = /^[a-zA-Z0-9._-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,5}$/;
         var isValid=true;
         if(emailIds.indexOf(',') != -1){
             ids=emailIds.split(',');
             for(var index in ids){
                 if(!regex.test(ids[index]))
                     {
                     isValid=false;
                     break;
                     }
             }
         }else{
             isValid=regex.test(emailIds)
         }
         return isValid;
     }

    
});


