app.controller('reconciliationListCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window) {
    
    $scope.dataLoopCount = 0;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.updatedData = [];
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    
   $scope.getList = function() {
        $http.get('app/reconciliation/getList').success(function(data) {
            console.log("reconciliationList")
                $scope.rowCollection = data.reconciliationList;
                console.log("reconciliationList")
                console.log($scope.rowCollection)
            
        });
    };
   
    $scope.getList();
    
    $scope.reconciliation = {
            month : '',
            year : '',
            agentCode : ''
    }
    
    $scope.finMonthList = [];
    $scope.yearList = [];
    $scope.agentList = [];
    
    $scope.finMonthList = [ {"id" : "01","text" : "JANUARY"},{"id" : "02","text" : "FEBRUARY"},{"id" : "03","text" : "MARCH"},
                            {"id" : "04","text" : "APRIL"},{"id" : "05","text" : "MAY"},{"id" : "06","text" : "JUNE"},
                            {"id" : "07","text" : "JULY"}, {"id" : "08","text" : "AUGUST"}, {"id" : "09","text" : "SEPTEMBER"}, 
                            {"id" : "10","text" : "OCTOBER"}, {"id" : "11","text" : "NOVEMBER"}, {"id" : "12","text" : "DECEMBER"}];
    
    
    //Get Year
    $scope.getYearList = function(){
        var yearList = [];
        for(var i=0;i<5;i++){
            var currentYear = Number(moment().format("YYYY"));
            var obj = {id:(currentYear-i).toString(),text:(currentYear-i).toString()};
            yearList.push(obj);
        }
        console.log(yearList);
        return yearList;
    }
    
    $scope.yearList=$scope.getYearList();
    
    $http.get('app/commonUtility/getAgentList').success(function(datas) {
        $scope.agentList = datas;
        }).error(function(datas) {
    });
    
    $scope.search = function(){
	
	 if($scope.reconciliation.agentCode ==  undefined || $scope.reconciliation.agentCode ==  ''){
           logger.logError("Please select Agent!..");
        } else{
	
        $http.post('app/reconciliation/getList',$scope.reconciliation).success(function(data) {
            console.log("reconciliationList")
            console.log(data)
                $scope.rowCollection = data.reconciliationList;
                console.log("reconciliationList")
                console.log($scope.rowCollection)
            
        });
        
        }
    }
    
    $scope.edit = function(obj) {
//        obj.year=$scope.reconciliation.year;
//        obj.month=$scope.reconciliation.month;
        $rootScope.editObj=obj;
//        {
//                accountCode : obj.accountCode,
//                voyage : obj.voyage,
//                port : obj.port,
//                daExchangeRate :obj.daExchangeRate,
//                daTCAmt : obj.daTCAmt,
//                daBCAmt:obj.daBCAmt,
//                vpaExchangeRate:obj.vpaExchangeRate,
//                vpaTCAmt:obj.vpaTCAmt,
//                vpaBCAmt:obj.vpaBCAmt,
//                remarks:obj.remarks,
//            }
        $state.go('app.finance.controlscreen.reconciliationEdit');
    };
    
});

app.controller('reconciliationEditCtrl', function($scope, $rootScope, $http, $location, logger, ngDialog,
        utilsService,$state,sharedProperties,$window,$stateParams) {
    
    $scope.reconciliation = {
            accountCode : '',
            voyage : '',
            port : '',
            daExchangeRate :'',
            daTCAmt : '',
            daBCAmt:'',
            vpaExchangeRate:'',
            vpaTCAmt:'',
            vpaBCAmt:'',
            remarks:''
            
    }
    
    $scope.cancel = function(){
        $state.go('app.finance.controlscreen.reconciliationList');
    }
    
    if ( $rootScope.editObj != undefined) {
        $scope.reconciliation = angular.copy( $rootScope.editObj);
//        $scope.viewPhcPendingList();
    }
    else if($rootScope.editObj == undefined){
        $scope.cancel();
    }
    
    $scope.save = function(){
        $http.post('app/reconciliation/save', $scope.reconciliation).success(function(result) {
            if (result) {
                logger.logSuccess("Saved successfully");
                $scope.cancel();
            }   
        }).error(function(data) {
            $('#addBtn,#updateBtn').attr('disabled',false);
            console.log(data);
        });
    }
    
    
    
    
});

