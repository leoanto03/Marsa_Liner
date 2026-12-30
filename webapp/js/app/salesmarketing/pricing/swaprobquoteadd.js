app.controller('swaprobquoteAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams) {


    $scope.rowCollection=[];
    $scope.saveFlag='S';
    
    $scope.swaprobquote = {
            swaprobHeader:{    
                year:'',
                month:'',
                
            },  
       
            swaprobDtl :[]
          
        }
    $scope.Monthlist = [];
    $scope.Yearlist = [];
    $scope.salesType = function() {
        
        
        var data = {};
        data["id"] = "January";
        data["text"] = "January";
        $scope.Monthlist.push(data);
        
        var data = {};
        data["id"] = "February";
        data["text"] = "February";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "March";
        data["text"] = "March";
        $scope.Monthlist.push(data);
        
        var data = {};
        data["id"] = "April";
        data["text"] = "April";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "May";
        data["text"] = "May";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "June";
        data["text"] = "June";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "July";
        data["text"] = "July";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "August";
        data["text"] = "August";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "September";
        data["text"] = "September";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "October";
        data["text"] = "October";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "November";
        data["text"] = "November";
        $scope.Monthlist.push(data);
        var data = {};
        data["id"] = "December";
        data["text"] = "December";
        $scope.Monthlist.push(data);
        
       
        
    };
    $scope.salesType();
    
    
$scope.salesType = function() {
        
        
        var data = {};
        data["id"] = "2022";
        data["text"] = "2022";
        $scope.Yearlist.push(data);
        
        var data = {};
        data["id"] = "2023";
        data["text"] = "2023";
        $scope.Yearlist.push(data);
        var data = {};
        data["id"] = "2024";
        data["text"] = "2024";
        $scope.Yearlist.push(data);
        
        var data = {};
        data["id"] = "2025";
        data["text"] = "2025";
        $scope.Yearlist.push(data);
        var data = {};
        data["id"] = "2026";
        data["text"] = "2026";
        $scope.Yearlist.push(data);
        var data = {};
        data["id"] = "2027";
        data["text"] = "2027";
        $scope.Yearlist.push(data);
        var data = {};
        data["id"] = "2028";
        data["text"] = "2028";
        $scope.Yearlist.push(data);
       
        
       
        
    };
    $scope.salesType();
    $scope.getEditLoanDtl=function() {
                $http.post('app/loanMaster/getEditLoanDtl',$location.search().loanCode).success(function(datas) {
                    if(datas.success){
                        console.log(datas)
                        $scope.loanMainObj=datas;
                    }
                    
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
           
   }
    
    
    $scope.getService=function() {
                $http.post('app/commonUtility/getVesselList').success(function(datas) {
                    $scope.vesselList=datas;
                    
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
           
   }
    
    $scope.getService();
    
   /* $scope.getCustomer=function() {
        $http.post('app/dfrobquote/getCustomer').success(function(datas) {
            $scope.customerlist=datas.customerList;
            
        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
   
}
    $scope.getCustomer();*/
    
/*$scope.getDropdownvalue = function() {

        
        //Get Vessel dropDown
       
        var url = 'voyageCosting/vessel?formCode=F3732';
        $http.get(url).success(function(data) {
       // $http.post('voyageCosting/vessel', formCode).success(function(data) {
            $scope.vesselList = data.vesselList;
        });

    };*/
    
   /* $scope.getVesselList = function() {
        // Get Vessel dropDown
        var formCode = 'F3732';
        $http.post('portCosting/vessel', formCode).success(function(data) {
         //   $scope.defaultvesselist = data.vesselList;
            $scope.vesselist = data.vesselList;
        });
    };

    $scope.getVesselList();*/
    
   /* $scope.$watch('voyageCosting.vesselId', function(newValue, oldValue) {
        $scope.voyageCosting.voyageNo = ''
        $scope.voyageList = [];
        if(newValue != ''){
            $scope.onChangeVesselNew($scope.voyageCosting.vessel);
        }
    });*/
    


    $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);

    
    /** LOADING OF DTL TABLES **/
    $scope.loadInterestDtlTable = function() {
        var table = {};
        table = {
                vessel:'',
                voyage: '',
                qty:'',
                rate :''
        }
        $scope.swaprobquote.swaprobDtl.push(table);
    }
    
    $scope.loadInterestDtlTable();
    
  
    
    
    $scope.addInterestDtlRow = function(otherCost) {
        var table = {};
        table = {
                vessel:'',
                voyage: '',
                qty:'',
                rate :''
        }
        $scope.swaprobquote.swaprobDtl.push(table);
    }
    
    $scope.removeInterestDtlRow = function(otherCost) {
        $scope.tableOtherCostrow = [];
        angular.forEach(otherCost, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableOtherCostrow.push(row);
            }
        });
        $scope.swaprobquote.swaprobDtl = $scope.tableOtherCostrow;

    };
    
  
    $scope.savedfrobquote = function(){
      
       
        $http.post('app/swaprobquote/saveswaprobquote', $scope.swaprobquote).success(function(result) {
            if (result.success) {
                logger.logSuccess("Save successfully");
                $state.go("app.salesmarketing.swap.swapquote");
            } else {
                logger.logError("Unable to save. Please try again");
            }}).error(function(data) {
                logger.logError("Error Please Try Again");
            });
    }
    
    
    
    
    $scope.cancel = function(){
        $state.go("app.salesmarketing.swap.swapquote");
    };
    
});



app.controller('swaprobquotetableCtrl', function($scope,$http, $filter,logger,$timeout){
    $scope.$watch('swaprobquote.swaprobDtl[trIndex].vessel', function(newValue, oldValue){
            if (newValue != '' && newValue != undefined) {
                $http.get('app/loadingSummary/voyageList?vesselCode=' + newValue).success(function(datas) { 
                    $scope.voyageList =datas;
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
            }
            
    });
});
