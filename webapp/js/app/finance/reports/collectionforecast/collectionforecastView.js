'use strict';
app.controller('collectionforecastCtrl', function($templateCache, $scope,
		$rootScope, $http, logger, $log, ngDialog, $modal, $location, $sce,
		$filter, $stateParams,validationService,toaster,$timeout) {

	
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
	   
	
	$scope.view1=false;
	

	 $scope.getList = function(){
	        var url = "app/receivable/soaCustomerList"
	            $http.get(url).success(function(data){
	                console.log(data)
	                if (data.success == true){
	                    $scope.customerList = data.soaCustomerList[0];
	                    $scope.mloList = data.soaCustomerList[1];
	                    $('#company_select').selectivity({
	                        allowClear: true,
	                        items:data.soaCustomerList[0],
	                        placeholder: ''
	                    }); 
	                    $('#mlo_select').selectivity({
	                        allowClear: true,
	                        items:data.soaCustomerList[1],
	                        placeholder: ''
	                    }); 
	                } 
	            }).error(function(data) {
	                logger.logError("Error Please Try Again");
	            });
	            
	    };
	    $scope.getList();
	    
	 
	    $('#company_select').on('selectivity-selected',function(obj){
	        $scope.collectionforecast.company= obj.item.id;
	    });
	    
	$scope.collectionforecast = {
            company : '',			
			companyId :'',
			tripId :'',
			date:'',	
			companyIdList :[],
			customerList:[],
			cusList:[],
			sortBy :''
			
		
	}
	
	$scope.sortByList=[{
		id:'1',
		text:'Customer'
 	},{
 		id:'2',
		text:'Amount'
 	}];
	
	var today = new Date();
	var dd = today.getDate();
	var mm = today.getMonth() + 1;

	var yyyy = today.getFullYear();
	if (dd < 10) {
	    dd = '0' + dd
	}
	if (mm < 10) {
	    mm = '0' + mm
	}
	var today = dd + '/' + mm + '/' + yyyy;
	$scope.collectionforecast.date = today;
	
	
	 $scope.customerList=[];
	$scope.List=[];
	$scope.dateList=[];

	
	 
	
	
	
    $("#companyMultiSelect").multiselect({
        maxHeight: 200,   
        includeSelectAllOption: true,
        disableIfEmpty: true,
        enableCaseInsensitiveFiltering: true,
        onDropdownHide: function (event) {
            
        }
      });
    $(".multiselect").addClass("width_100 input-sm line-height-5");
    
    
   
    
$http.get('app/collectionforecast/getCustomerList?sortBy=1').success(function(datasagent) {
        
        $scope.customerList=datasagent.customerList;
         var company = '#companyMultiSelect';
         
       
         
         
       $timeout(function() { 
          
            $(company).multiselect({
                maxHeight: 200,
                includeSelectAllOption: true,
                selectAllText: 'Select All',
                enableFiltering: true,
                enableCaseInsensitiveFiltering: true,
                filterPlaceholder: 'Search',
                
                onChange: function(element, checked) {
                    debugger;
                    var ct="";
                   
                  if($scope.collectionforecast.companyIdList.length>0){   
                    angular.forEach($scope.collectionforecast.companyIdList, function (item, key) {
                         if(ct==""){
                             ct = item.id;
                         }else{
                             ct +=","+ item.id;
                         }       
                         $scope.collectionforecast.companyId= ct;
                     });
                  }else{
                	  $scope.collectionforecast.companyId = '';
                  }
                }
              });
            
            $(company).parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
            
            }, 2, false);
       $timeout(function() {
           
           $(company).multiselect('deselectAll', true);
           $(company).multiselect('updateButtonText');
           $(company).multiselect('rebuild');
       
       }, 2, false);
       $("#multiselect-button").addClass("width_100 input-sm line-height-5");
       
       
    }).error(function(datasagent) {

    });


    

$scope.$watch('collectionforecast.companyIdList', function(newValue, oldValue) {
    	console.log(newValue);
    	var id="";
    	var j;
    	$scope.view1=false;
    	$scope.sample = newValue;
    	$scope.nameList =[];
    	$scope.List=[];
    	for(j=0;j<$scope.sample.length;j++)
    		{
    		
    			id=$scope.sample[j].split(' - ');
    			$scope.nameList.push(id[1]);
    			$scope.List.push(id[0]);
    			
    		
    		}
    	
    
    	console.log($scope.List);
    	console.log($scope.nameList);
    });

 

$scope.collectionForeCastList=[];
$scope.totalList=[];

	
    $scope.view=function(collectionforecastForm,collectionforecast)
    {	
    	$scope.collectionforecast.cusList=$scope.List;
    	if($scope.collectionforecast.cusList.length>0 && $scope.collectionforecast.company!= "" && 
    	        $scope.collectionforecast.company!= null)
    		{
    		if($scope.collectionforecast.date != '' && $scope.collectionforecast.date != null){
    		$http.post('app/collectionforecast/getCollectionForeCast', $scope.collectionforecast).success(function(data) {
 	    	   $scope.nameList=data.customerList;
 	           $scope.collectionForeCastList=data.list;
 	           $scope.totalList=data.totalAmt;
 	          $scope.view1=true;
	    	   $scope.isCollectionForeCastList= true;
    	           
    	        }).error(function(data) {
    	            logger.logError("Error Please Try Again");
    	        });
    		}
    		else{
    			logger.logError(" Please Select Date");
    		}
    		}else{
    			logger.logError(" Please Select Customer and Company");
    		}
    	
    }
    
    $scope.exportExcel=function(collectionforecastForm,collectionforecast)
    {

        debugger;
        $scope.collectionforecast.cusList=$scope.List;
    	if($scope.collectionforecast.cusList.length>0)
       {
    		if($scope.collectionforecast.date != '' && $scope.collectionforecast.date != null){
            $http.post('app/collectionforecast/collectionforecastExcel',  $scope.collectionforecast).success(function(data) {
                if(data){
                    debugger;
                    $("#GLExport").bind('click', function() {
                    });
                    $('#GLExport').simulateClick('click');
                    logger.logSuccess("Exported successfully!");
                }else{
                    logger.logError("Failed to export");
                }
                
            }).error(function(data) {
                logger.logError("Error Please Try Again");
            });
    		}
    		else{
    			logger.logError(" Please Select Date");
    		}
       }else{
			logger.logError(" Please Select Customer");
		}
    	
    	
    }
    
	});