'use strict';
app.controller('boundWiseSetupAddCtrl', function(sharedProperties, $templateCache, $injector, $location, $scope, $rootScope, $http, logger, $log, ngDialog, $modal, toaster, validationService,$controller,$stateParams,utilsService ,$state,$window ) {
	$scope.Boundwise = {};
    $scope.companyList = [];

    $scope.poldir = [ {
        id : '0',
        text : '---Select---'
    }, {
        id : 'WB',
        text : 'West Bound (WB)'
    }, {
        id : 'EB',
        text : 'East Bound (EB)'
    }, {
        id : 'NB',
        text : 'North Bound (NB)'
    }, {
        id : 'SB',
        text : 'South Bound(SB)'
    }, ];


    
    $scope.serviceMaster = {
        sectorCode : '',
        pol :'',
        pod :'',
        poldir :''

    };
    $scope.tables = [];
    $scope.serviceList = [];

   
        
        $http.get('app/commonUtility/getSector').success(function(datas) {
            $scope.serviceList = datas.commonUtilityBean;
            					
        });
         $http.get('app/reportBuilder/getPortData').success(function(datas) {
            $scope.portList = datas.lReportBuilderBean;           
        }).error(function(data) {

        });
       
    

    // Save Functionality

    $scope.save = function(boundwiseForm, Boundwise) {
	if(Boundwise.sector && Boundwise.pol&&Boundwise.poldir && Boundwise.pod){

        $http.post('app/boundwise/add', Boundwise).success(function(result) {
                 if (result.success) {
                     logger.logSuccess("Saved successfully!");
                     $state.go('app.master.service.boundwisesetuplist');
                 } else {
                     logger.logError("Data Already Exists!");
                     
                 }
             }).error(function(result) {
                 console.log("data" + result);
             });
    }else{
	
	 logger.logError("Please fill all the fields!");
	}
    }
    
    $scope.cancel = function(){
		 $state.go('app.master.service.boundwisesetuplist');
	 };




});