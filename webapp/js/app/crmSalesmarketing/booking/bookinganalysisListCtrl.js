'use strict';
app.controller('bookinganalysisListCtrl', function($scope, $timeout, $stateParams,sharedProperties,toaster,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog,$controller,$injector ,$window) {
	$scope.itemsByPage = 20;
	
	
	
	$scope.polList = [];
	$scope.podList = [];
	$scope.vesselList = [];
	$scope.voyageList = [];
	   $scope.rowCollection = [];
	    $scope.displayedCollection = [];
	    
	$scope.bookingana = {
    		
            year : '',
            week  : '',
            port  : '',
        };
	
	  $scope.reset = function() {
		   $scope.bookingana = {

				   year : '',
				   week : '',
				   port : '',
		    };
 	    	

 	    }
	  
	  $http.get($stateParams.tenantid+'/app/commonUtility/getYearList').success(function(data) {
	   	  	
	 		 $scope.yearList = data;
	   
	   	});
	/*$scope.yearList = [
	       {id: '2020', text: '2020'},
	       {id: '2021', text: '2021'}, 
	       {id: '2022', text: '2022'},
	       {id: '2023', text: '2023'},
	       
	       ];
	*/
	 $scope.weekList=[ 
	        {id: '1', text: '1'},
	        {id: '2', text: '2'},
	        {id: '3', text: '3'},
	        {id: '4', text: '4'},
	        {id: '5', text: '5'},
	        {id: '6', text: '6'},
	        {id: '7', text: '7'},
	        {id: '8', text: '8'},
	        {id: '9', text: '9'},
	        {id: '10', text: '10'},
	        {id: '11', text: '11'},
	        {id: '12', text: '12'},
	        {id: '13', text: '13'},
	        {id: '14', text: '14'},
	        {id: '15', text: '15'},
	        {id: '16', text: '16'},
	        {id: '17', text: '17'},
	        {id: '18', text: '18'},
	        {id: '19', text: '19'},
	        {id: '20', text: '20'},
	        {id: '21', text: '21'},
	        {id: '22', text: '22'},
	        {id: '23', text: '23'},
	        {id: '24', text: '24'},
	        {id: '25', text: '25'},
	        {id: '26', text: '26'},
	        {id: '27', text: '27'},
	        {id: '28', text: '28'},
	        {id: '29', text: '29'},
	        {id: '30', text: '30'},
	        {id: '31', text: '31'},
	        {id: '32', text: '32'},
	        {id: '33', text: '33'},
	        {id: '34', text: '34'},
	        {id: '35', text: '35'},
	        {id: '36', text: '36'},
	        {id: '37', text: '37'},
	        {id: '38', text: '38'},
	        {id: '39', text: '39'},
	        {id: '40', text: '40'},
	        {id: '41', text: '41'},
	        {id: '42', text: '42'},
	        {id: '43', text: '43'},
	        {id: '44', text: '44'},
	        {id: '45', text: '45'},
	        {id: '46', text: '46'},
	        {id: '47', text: '47'},
	        {id: '48', text: '48'},
	        {id: '49', text: '49'},
	        {id: '50', text: '50'},
	        {id: '51', text: '51'},
	        {id: '52', text: '52'},
	        {id: '53', text: '53'}
	       
	      ];

	 //ng-init="init()"
	 
	/* $scope.mybookinit = function() {
	 *      scope.forecast_d20 = 0;
		    $scope.forecast_d40 = 0;
		    $scope.forecast_r40 = 0;
		    $scope.rvs_d20 = 0;
		    $scope.rvs_d40 = 0;
		    $scope.rvs_r40 = 0;
		    $scope.rvs_teus = 0;
		    $scope.sts_d20 = 0;
		    $scope.sts_d40 = 0;
		    $scope.sts_r40 = 0;
		    $scope.sts_teus = 0;
		    $scope.pteus = 0;
		    $scope.vteus = 0;
		}*/
	 
	 $http.post($stateParams.tenantid+ '/app/srg/dropdown').success(function(data) {
		 
			$scope.allportList = data.allportList;
	  });
	 
	    $scope.getBookingList = function(){
        	
       	 $http.post($stateParams.tenantid+'/app/hr/holiday/getBookinglist',  $scope.bookingana).success(function(response) {
        
                if(response.bookingList == null){
               	 logger.logError("No Records Found "+"<br> <b>"+ response.message +"</b>");
                  /*  logger.logError(response.message)*/
                    $scope.rowCollection=[];
                }
                else if(response.bookingList.length==0)
               	 {
               	 logger.logError("No Records Found ");
               	 $scope.rowCollection=[];
               	 }
                else
                    {
                	$scope.forecast_d20 = 0;
                    $scope.forecast_d40 = 0;
        		    $scope.forecast_r40 = 0;
        		    $scope.rvs_d20 = 0;
        		    $scope.rvs_d40 = 0;
        		    $scope.rvs_r40 = 0;
        		    $scope.rvs_teus = 0;
        		    $scope.sts_d20 = 0;
        		    $scope.sts_d40 = 0;
        		    $scope.sts_r40 = 0;
        		    $scope.sts_teus = 0;
        		    $scope.pteus = 0;
        		    $scope.vteus = 0;
        		    
                    $scope.rowCollection=response.bookingList;
                    
                    for(var i=0;i<response.bookingList.length;i++)
                    	{
                    	$scope.forecast_d20 = $scope.forecast_d20 + response.bookingList[i].forecast_d20;
                    	$scope.forecast_d40 = $scope.forecast_d40 + response.bookingList[i].forecast_d40;
             		    $scope.forecast_r40 = $scope.forecast_r40 + response.bookingList[i].forecast_r40;
             		    $scope.rvs_d20 = $scope.rvs_d20 + response.bookingList[i].rvs_d20;
             		    $scope.rvs_d40 =  $scope.rvs_d40 + response.bookingList[i].rvs_d40;
             		    $scope.rvs_r40 =  $scope.rvs_r40 + response.bookingList[i].rvs_r40;
             		    $scope.rvs_teus =  $scope.rvs_teus + response.bookingList[i].rvs_teus;
             		    $scope.sts_d20 =  $scope.sts_d20 + response.bookingList[i].sts_d20;
             		    $scope.sts_d40 =  $scope.sts_d40 + response.bookingList[i].sts_d40;
             		    $scope.sts_r40 =  $scope.sts_r40 + response.bookingList[i].sts_r40;
             		    $scope.sts_teus =  $scope.sts_teus + response.bookingList[i].sts_teus;
             		    $scope.pteus =  $scope.pteus + response.bookingList[i].pteus;
             		    $scope.vteus =  $scope.vteus + response.bookingList[i].vteus;
                    	
                    	}
                    
                    }
            }); 
         
        }
	    
	    
		// Excel Export
		$scope.getexport = function() {
			
			
			 $http.post($stateParams.tenantid+'/app/hr/holiday/ExportExcel',$scope.bookingana).success(function(datas) {					         
		        /* console.log(datas);*/
	                    ;
	                    $("#bookingana").bind('click', function() {
	                    });
	                    $('#bookingana').simulateClick('click');
	                    logger.logSuccess("Exported successfully!");
	                
		       
		         
		         }).error(function(datas) {
		     });
			
		};
		
		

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
	
	 

});

