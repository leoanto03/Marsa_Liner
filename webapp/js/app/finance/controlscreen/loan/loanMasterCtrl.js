app.controller('loanMasterCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams) {
    
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.isUpload = true;

    $scope.numPages=0;

    $scope.add = function(){
        $state.go("app.finance.controlscreen.loanMaster-add");
    };
    
    $scope.getList = function(){
        $http.get("app/loanMaster/getLoanMasterList").success(function(response) {
            $scope.rowCollection = response.loanMasterList;
        });
    };
    
    $scope.getList();
    
    $scope.editRow = function(loanCode){
        $location.url('controlscreen/loanMaster/add?loanCode=' + loanCode);
    }
});
app.controller('loanMasterAddCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, 
        $modal, utilsService, sharedProperties, $state,$window,$controller,$stateParams) {


    $scope.rowCollection=[];
    $scope.saveFlag='S';
    
    $scope.loanMainObj = {
            loanHeader:{
                companyCode:'C0001',
                loanRefNo:'',
                loanAmount : '',
                startDate : '',
                endDate:''
                },
            lRepaymentDtl:[],
            lInterestDtl :[],
            saveFlag:''
        }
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
    
    if($location.search().loanCode != undefined){
        $scope.getEditLoanDtl();
        $scope.saveFlag='E';
    }
    $scope.getHeaderDtl=function() {
                $http.post('app/loanMaster/getHeaderDtl').success(function(datas) {
                    $scope.companyList=datas.companyList;
                    
                }).error(function(datas) {
                    logger.logError("Error Please Try Again");
                });
           
   }
    
    $scope.getHeaderDtl();
    $scope.toggleBlock = function(blockId) {
            $('#'+blockId).slideToggle(10);
    }
    $("div[id$='Block']").slideToggle(10);

    
    /** LOADING OF DTL TABLES **/
    $scope.loadInterestDtlTable = function() {
        var table = {};
        table = {
                type:'IN',
                interest: '',
                interestFromDate:'',
                interestToDate :''
        }
        $scope.loanMainObj.lInterestDtl.push(table);
    }
    
    $scope.loadInterestDtlTable();
    
    $scope.loadRepaymentDtlTable = function() {
        var table = {};
        table = {
                type:'RP',
                repaymentDate: '',
                repaymentAmount:''
        }
        $scope.loanMainObj.lRepaymentDtl.push(table);
    }
    
    $scope.loadRepaymentDtlTable();
    
    
    $scope.addInterestDtlRow = function(otherCost) {
        var table = {};
        table = {
                type:'IN',
                interest: '',
                interestFromDate:'',
                interestToDate :''
        }
        $scope.loanMainObj.lInterestDtl.push(table);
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
        $scope.loanMainObj.lInterestDtl = $scope.tableOtherCostrow;

    };
    
    $scope.addRepaymentRow = function(remittancePaid) {
        var table = {};
        table = {
                type:'RP',
                repaymentDate: '',
                repaymentAmount:''
        }
        $scope.loanMainObj.lRepaymentDtl.push(table);
    }
    
    $scope.removeRepaymentRow = function(RemittancePaid) {
        $scope.tableRemittancePaidrow = [];
        angular.forEach(RemittancePaid, function(row, index) {
            var check = row.select;
            console.log(index);
            if (check == undefined || check == "") {
                $scope.tableRemittancePaidrow.push(row);
            }
        });
        $scope.loanMainObj.lRepaymentDtl = $scope.tableRemittancePaidrow;

    };
    $scope.saveLoan = function(){
        var obj={};
        console.log($scope.loanMainObj);
        obj.loanHeader=$scope.loanMainObj.loanHeader;
        obj.lRepaymentDtl=$scope.loanMainObj.lRepaymentDtl;
        obj.lInterestDtl=$scope.loanMainObj.lInterestDtl;
        obj.saveFlag=$scope.saveFlag
        $http.post('app/loanMaster/saveLoanMaster', obj).success(function(result) {
            if (result.success) {
                logger.logSuccess("Save successfully");
                $state.go("app.finance.controlscreen.loanMaster");
            } else {
                logger.logError("Unable to save. Please try again");
            }}).error(function(data) {
                logger.logError("Error Please Try Again");
            });
    }
    
    
    $scope.cancel = function(){
        $state.go("app.finance.controlscreen.loanMaster");
    };
    
});

