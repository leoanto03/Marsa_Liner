'use strict';

app.controller('customerListCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window,$stateParams) {
	 $scope.dataLoopCount = 0;
	    $scope.offsetCount = 0;
	    $scope.limitCount = 1000;
	    $scope.updatedData = [];
	    $scope.rowCollection = [];
	    $scope.displayedCollection = [];
	    $scope.itemsByPage = 150;
	    
	    
	    $scope.customer = {
		region:'',
		country:'',
		customerLocation:'',
		activecheck :'Active',
	}
  
    $scope.add = function() {
    	 $state.go('app.crm.customer.customer-add',{tenantid:$stateParams.tenantid});
    };
   /* $scope.getList=function(){
    $http.get($stateParams.tenantid+'/api/customer/list').success(function(datas) {
        console.log(datas);
        $scope.rowCollection = datas;
    	
        }).error(function(datas) {
    });
    };
  */
    
    
    
    
    $scope.deleteCustomer=function(customerCode,index){
        ngDialog.openConfirm().then(function() {        
        var myURL = $stateParams.tenantid+'/api/customer/delete';
        $http({
            method : 'post',
            url : myURL,
            data : customerCode,
        }).success(function(data){
            if(data.isSuccess){
                logger.logSuccess("Deleted Successfully");
                $state.go('app.crm.customer.list',{tenantid:$stateParams.tenantid});
                //$state.go('app.salesmarketing.customer.list',{tenantid:$stateParams.tenantid});
                $state.reload();
            }else{
                logger.logError(data.message);
            }
        }).error(function(data) {
            logger.logSuccess("Error in Delete");
        });
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
    }
 
  //Redirecting Page For Edit Functionality
    $scope.editRow = function(objItem) {
        console.log(objItem);
        $location.url($stateParams.tenantid+'/customer/Edit?custCode='+objItem.custCode);       
    };
    
   // $scope.getList();
    
    $scope.view = function(custCode) {
    	$location.url($stateParams.tenantid+'/customer/View?custCode='+custCode); 
     }
    
    

    
    
    $scope.exportExcelmain = function(){
    	
    	
         $http.post($stateParams.tenantid+'/api/customer/getExcel', $scope.customer).success(function(response) {
             if(response){
                 ;
                 $("#customerProfile").bind('click', function() {
                 });
                 $('#customerProfile').simulateClick('click');
                 logger.logSuccess("Exported successfully!");
             }else{
                 logger.logError("Failed to export");
             }
             
         }).error(function(response) {
             logger.logError("Error Please Try Again");
         });
 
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
    
    
        $http.get($stateParams.tenantid+'/app/commonUtility/regionList').success(function(datas) {
        	console.log(datas);
            $scope.regionlist = datas.RegionlCommonUtilityBean;
        });
        
        
        
           $scope.$watch('customer.region', function(newValue, oldValue) {
				if (newValue != '' && newValue != undefined) {
	             $http.get($stateParams.tenantid + '/api/portform/getRegionBaseCountry?region=' + newValue).success(function(data) {
	             $scope.regionval = newValue;
				 $scope.countryListnew = data;

			})				
					
					
				}
			});
           
           
           $scope.$watch('customer.country',function(newValue, oldValue) {
   			if (newValue != ''&& newValue != undefined) {
   				
   				$http.get($stateParams.tenantid+ '/app/territory/portListRegBased?region='+$scope.regionval +'&country='+newValue).success(
   										function(datas) {
   											$scope.portList = datas.portList;

   					});
   				} 
   		    });
           
           
          /* $scope.$watch('customer.customerLocation',function(newValue, oldValue) {
      			if (newValue != ''&& newValue != undefined) {
      				
      				$http.get($stateParams.tenantid+ '/api/customer/terrytorylistcus?customerLocation='+newValue ).success(
      										function(datas) {
      											$scope.territoryList = datas;

      					});
      				} 
      		    });*/
  
  
           $scope.activelist=[
               {
                   id :'Active',
                   text : 'Active'
               }, {
                   id : 'Inactive',
                   text : 'Inactive'
               }, {
                   id : 'All',
                   text : 'All'
               }
               ]
  
  $scope.getSearch = function() {

		$http.post($stateParams.tenantid + '/api/customer/search', $scope.customer).success(function(datas) {
			console.log(datas.searchListNew.length);

			if (datas.searchListNew.length == 0) {
				
             logger.logError("No Records Found");
             $scope.rowCollection =[];

			}
			else {
				$scope.rowCollection = datas.searchListNew;
				//$scope.customer=datas;

			}

		});
	}
	 $scope.getSearch ();
	
	 $scope.reset = function() {
	    $scope.customer = {
		region:'',
		country:'',
		customerLocation:'',
		activecheck : '',
		
	}
	
	
	  $scope.getSearch();	
	}

});



