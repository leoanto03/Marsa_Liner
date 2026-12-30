app.controller('dfrobquoteAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams) {


    $scope.rowCollection=[];
    $scope.saveFlag='S';
    
    $scope.dfrobquote = {
            dfrobHeader:{    
                year:'',
                month:'',
                
            },  
       
           dfrobDtl :[]
          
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
                $http.post('app/dfrobquote/getService').success(function(datas) {
                    $scope.servicelist=datas.serviceList;
                    
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
           
   }
    
    $scope.getService();
    
    $scope.getCustomer=function() {
        $http.post('app/dfrobquote/getCustomer').success(function(datas) {
            $scope.customerlist=datas.customerList;
            
        }).error(function(datas) {
            logger.logError("Error Please Try Again");
        });
   
}

$scope.getCustomer();
    $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);

    
    /** LOADING OF DTL TABLES **/
    $scope.loadInterestDtlTable = function() {
        var table = {};
        table = {
                service:'',
                customer: '',
                qty:'',
                rate :''
        }
        $scope.dfrobquote.dfrobDtl.push(table);
    }
    
    $scope.loadInterestDtlTable();
    
  
    
    
    $scope.addInterestDtlRow = function(otherCost) {
        var table = {};
        table = {
                service:'',
                customer: '',
                qty:'',
                rate :''
        }
        $scope.dfrobquote.dfrobDtl.push(table);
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
        $scope.dfrobquote.dfrobDtl = $scope.tableOtherCostrow;

    };
    
  
    $scope.savedfrobquote = function(){
      
       
        $http.post('app/dfrobquote/savedfrobquote', $scope.dfrobquote).success(function(result) {
            if (result.success) {
                logger.logSuccess("Save successfully");
                $state.go("app.salesmarketing.deadfreight.dfrobquote");
            } else {
                logger.logError("Unable to save. Please try again");
            }}).error(function(data) {
                logger.logError("Error Please Try Again");
            });
    }
    
    
    $scope.cancel = function(){
        $state.go("app.salesmarketing.deadfreight.dfrobquote");
    };
    
});
