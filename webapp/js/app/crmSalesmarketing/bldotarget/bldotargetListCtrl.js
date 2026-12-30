'use strict';
app.controller('bldotargetListCtrl', function($scope, $timeout, $stateParams,
		$filter, $rootScope, $http, $location, logger, $state, ngDialog) {

    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
	
    $scope.bldotargetBean = {
    		targetRegCode:'',
    		targetMonth:'',
    		targetYear:'',
    		blTargetVol:'',
    		blTargetRevenue:'',
    		doTargetVol:'',
    		doTargetRevenue:''
    };
    
    $http.get($stateParams.tenantid+'/app/commonUtility/regionList').success(function(datas) {
    	console.log(datas);
   
		 $scope.regionList = datas.lCommonUtilityBean;
    });
    
    $scope.getlist=function(bldotargetBean){
    	//localStorage.setItem('bldotargetBeanObj',JSON.stringify($scope.bldotargetBean));
        $http.post($stateParams.tenantid+'/app/bldotarget/searchlist',bldotargetBean ).success(function(datas) {
            console.log(datas);
            $scope.rowCollection = datas;
        	
            }).error(function(datas) {
        });
        };
        
        $scope.getlist($scope.bldotargetBean);
        
			  $scope.reset = function(){
				    $scope.bldotargetBean = {
				    		targetRegCode:'ME',
				    		targetMonth:'09',
				    		targetYear:'2021',
				    		blTargetVol:'',
				    		blTargetRevenue:'',
				    		doTargetVol:'',
				    		doTargetRevenue:''
				    };
				    
			        $scope.getlist($scope.bldotargetBean);

			  }
});

