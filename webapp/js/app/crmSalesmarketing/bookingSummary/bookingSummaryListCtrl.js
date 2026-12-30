'use strict';
app.controller('bookingSummaryListCtrl', function($scope, $timeout, $stateParams,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog) {
	
	$scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.hideAddIcon=true;
    
	$scope.hideBreadcrumb = true;
    
    
    $scope.searchComponent ={
    		bookingNo     : '',
    		mloName      : '',
    		lolName           : '',
    		lodName           : '',
    		tripNo       : '',
    		tripStartDate : '',
    		tripEndDate   : '',
    		bookingStartDate : '',
    	    bookingEndDate   : '',
    	    excelHeaderList : [],
    	    truckId    : '',
    	    licensePlate : ''
    };
    
	$scope.bookingSelectivity=[];
	$scope.customerSelectivity=[];
	$scope.lolSelectivity=[];
	$scope.lodSelectivity=[];
	$scope.tripNumSelectivity=[];
	$scope.tripStartSelectivity=[];
	$scope.truckSelectivity=[];
    
	$scope.getBookingSummaryList = function() {
		$http.post($stateParams.tenantid+'/app/bookingSummary/list').success(function(data) {
			if(data.success = true){
				$scope.rowCollection = data.bookingSummaryBean;
			}else{
				if(data.message != null && data.message != ''){
					logger.logError(data.message)
				}else{
					logger.logError("There is No Booking Summary List ");
				}
			}
		});
	};
	
	$scope.loadDefaultValues = function() {
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadBookingSelectivity').success(function(data) {
			if(data.success = true){
				$scope.bookingSelectivity = data.selectivitybean;
			}
		});
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadCustomerSelectivity').success(function(data) {
			if(data.success = true){
				$scope.customerSelectivity = data.selectivitybean;
			}
		});
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadLOLSelectivity').success(function(data) {
			if(data.success = true){
				$scope.lolSelectivity = data.selectivitybean;
			}
		});
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadLODSelectivity').success(function(data) {
			if(data.success = true){
				$scope.lodSelectivity = data.selectivitybean;
			}
		});
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadTripNumSelectivity').success(function(data) {
			if(data.success = true){
				$scope.tripNumSelectivity = data.selectivitybean;
			}
		});
		
		$http.post($stateParams.tenantid+'/app/bookingSummary/loadTruckSelectivity').success(function(data) {
			if(data.success = true){
				$scope.truckSelectivity = data.selectivitybean;
			}
		});
		
		$http.get($stateParams.tenantid + '/app/bookingSummary/getReprtHeader')
		.success(function(datas) {
			$scope.bookingSummaryHeaderList =  datas.headerList;
		}).error(function(datas) {
		});
		
	};
	
	
	$scope.getSearchList = function() {
		$http.post($stateParams.tenantid+'/app/bookingSummary/search', $scope.searchComponent).success(function(data) {
      		 if(data.success = true){
   				$scope.rowCollection = data.bookingSummaryBean;
   			}else{
   				if(data.message != null && data.message != ''){
   					logger.logError(data.message)
   				}else{
   					logger.logError("There is No Booking Summary List ");
   				}
   			}
              
           });
    };
    
    $scope.reset = function() {
    	$scope.searchComponent.bookingNo='';
    	$scope.searchComponent.mloName='';
    	$scope.searchComponent.lolName='';
    	$scope.searchComponent.lodName='';
    	$scope.searchComponent.tripNo='';
    	$scope.searchComponent.tripStartDate='';
    	$scope.searchComponent.tripEndDate='';
    	$scope.searchComponent.bookingStartDate='';
    	$scope.searchComponent.bookingEndDate='';
    	$scope.searchComponent.truckId='';
    	$scope.searchComponent.licensePlate='';
    	
    };
	
    
    $scope.selectall = true;
    $scope.selectAll = function(value){
        for(var index in $scope.bookingSummaryHeaderList){
            var colum = $scope.bookingSummaryHeaderList[index];
            if(colum.isDefault == false){
                if(value == true){
                    colum.visible = true;
                }else{
                    colum.visible = false;
                }
            }
        }
            
    }
    
    $scope.onDropComplete = function (index, obj, evt) {
    	
        var otherIndex = $scope.bookingSummaryHeaderList.indexOf(obj);
        
        if(index !=undefined){
            $scope.bookingSummaryHeaderList.splice(otherIndex, 1);
            $scope.bookingSummaryHeaderList.splice(index, 0, obj);
        }

        else if(index = "undefined"){
            $scope.bookingSummaryHeaderList.splice(otherIndex, 1);
            $scope.bookingSummaryHeaderList.splice($scope.bookingSummaryHeaderList.length, 0, obj);
        }
    };
    
    
    $scope.selectedVisibility = [];
    $scope.getSelectedColumn=function(index){
        
        var value = $scope.bookingSummaryHeaderList.indexOf(index);
        var indexExsists = $scope.selectedVisibility.indexOf(index);
        if(indexExsists ==-1)
            {
                $scope.selectedVisibility.push(value);
            }
    };
    
    
      $scope.exportExcel = function(bookingSummaryForm,searchComponent) {
		
		;
		
		   
        $scope.searchComponent.excelHeaderList= $filter('filter')($scope.bookingSummaryHeaderList, { visible: true}, true);
		   
		$http.post($stateParams.tenantid + '/app/bookingSummary/excelExport',$scope.searchComponent).success(function(data) {
			if (data.success == true) {
				if(data.filePath != null){
			$scope.fileUrl = data.filePath;	 
			
			$scope.downloadFilePath = data.filePath.split("/");
			$scope.actualLength=$scope.downloadFilePath.length;
			$scope.fileLength=$scope.actualLength - 1;
            $scope.downloadFile = $scope.downloadFilePath[$scope.fileLength];
            console.log($scope.downloadFile)
			
			logger.logSuccess("Exported successfully!");
			 $('#dailyExport').attr('href','filePath/' +$scope.downloadFile);
		    $("#dailyExport").bind('click', function() {
		   });
		   $('#dailyExport').simulateClick('click');
		   
			}
			else
				{

				logger.logError("No Record Found!");

				}
		   
		   
		   } else {
				logger.logError("Failed to Export!..");
			}

		}).error(function(data) {
			logger.logError("Error Please Try Again");
		});
		
	       
	};
	
	$.fn.simulateClick = function() {
		return this.each(function() {
			if ('createEvent' in document) {
				var doc = this.ownerDocument, evt = doc
						.createEvent('MouseEvents');
				evt.initMouseEvent('click', true, true, doc.defaultView, 1, 0,
						0, 0, 0, false, false, false, false, 0, null);
				this.dispatchEvent(evt);
			} else {
				this.click(); // IE
			}
		});
	}
	
    $scope.getBookingSummaryList(); 
    $scope.loadDefaultValues();

});

