app.controller('closingAccountCtrl', function($scope, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {

    $scope.rowCollection = [];
    $scope.closeact = {
        fromDate : '',
        toDate : '',
      
    }

    $scope.getList = function() {
        var url = 'app/closingAccount/list';

        $http.get(url).success(function(data) {

            $scope.rowCollection  = data.lClosingAccount;
        }).error(function(data) {

            logger.logError("Please Try Again");
        });

    }

    $scope.getList();

    $scope.add = function() {
        $state.go('app.finance.controlscreen.closingaccounts.add');
    } 
    
    $scope.edit = function(chanda) {     
        console.log(chanda)
      /*  $state.go('app.finance.controlscreen.closingaccounts.add');*/
    }
    /*
     * $scope.edit = function(obj) {
     * 
     * $rootScope.editValue=edit; $state.go('app.commercial.bunkerRate.edit');
     * 
     * $location.url('/bunkerRate/edit?quotationId='+ obj.quotationId); }
     */

    $scope.deleteRow = function(closingAccountCode) {
        
        ngDialog.openConfirm().then(function() {
            var url = 'app/closingAccount/delete?closingAccountCode=' + closingAccountCode;

            $http.get(url).success(function(result) {
                if (result) {
                    logger.logSuccess("Data Deleted successfully");
                    $state.reload();
                } else {
                    logger.logError("Data Not Deleted ");

                }

            }).error(function(result) {
                logger.logError("Error Please Try Again");

            })
        }, function(reason) {
            console.log('Modal promise rejected. Reason: ', reason);
        });
        

     

    }

});

app.controller('closingAccountCntrlAdd', function($scope,validationService,toaster,$timeout, $rootScope, $http, $location, logger, $log, ngDialog, $modal, utilsService, $window, $state, sharedProperties) {
    $scope.closeact={
             fromDate : '' ,
             toDate  : '' ,
             status  : '' ,
             closedBy  : '',
             companyCode : '',
             company:'',
    };
    

    $scope.rowCollection=[];
    $scope.showbutton=false;

    $timeout(function() {
        $("#issueDate").datetimepicker({
            format : 'DD/MM/YYYY',
            pickTime : false
        })
    }, 500);
    $('#issueDate1').datetimepicker({
        format : 'DD/MM/YYYY',
        pickTime : false
    })
    
    $http.get('app/commonUtility/getPortList').success(function(datas) {
            $scope.polList = datas;
            console.log("list&&&&&&&&&&&&&&&&")
            console.log($scope.polList)
    });
   
    var formCode = 'F0254';
    $http.get('app/usermaster/getCompanyList?formCode='+ formCode).success(function(datas) {
            $scope.companyList = datas;   
            
            if ($scope.companyList.length > 0 && !$scope.closeact.company) {
                $scope.closeact.company = 'C0001';
            }
            
          //pol list
//            $timeout(function() { // You might need this timeout to be sure its run after DOM render.      
//                $("#companyCode").multiselect({
//                    maxHeight: 200,
//                    includeSelectAllOption: true,
//                    selectAllText: 'Select All',
//                    enableFiltering: true,
//                    enableCaseInsensitiveFiltering: true,
//                    filterPlaceholder: 'Search',
//                    onChange: function(element, checked) {
//                      console.log(element);
//                       var ct=""; 
//                       if($scope.companyList.length>0){   
//                           $scope.closeact.companyCode ='';
//                          angular.forEach($scope.closeact.company, function (item, key) {
//                              if(ct==""){
//                                  ct = "'"+item.id+"'";
//                              }else{
//                                  ct +=",'"+ item.id+"'";
//                              }       
//                              $scope.closeact.companyCode = ct;
//                          });
//                       }
//                    
//                       else{
//                           $scope.companyList = [];
//                           $scope.companyList = 'Select';
//                       }
//                    }
//                });
//                $("#companyCode").parent().find('.btn-group #multiselect-button').addClass('width_100 input-sm line-height-5'); 
//            }, 2, false); 
        })
        
    $http.get('app/closingaccountinex/groupHeadList').success(function(datas) {
        $scope.groupHeadList=datas;
    })
    
    $scope.submit=function(closeact){
        $scope.closeact.fromDate = $('#issueDate').find(':text').val();
        $scope.closeact.toDate = $('#issueDate1').find(':text').val();
//        $scope.closeact.company=$scope.closeact.company.id;
        var abc = {
                fromDate:$scope.closeact.fromDate,
                toDate:$scope.closeact.toDate,
                companyCode:$scope.closeact.company.id,
                groupHeadCode:$scope.closeact.groupHeadCode
        }
        if(abc.fromDate!=null && abc.fromDate!=undefined && abc.fromDate!=''){
            if(abc.toDate!=null && abc.toDate!=undefined && $scope.closeact.toDate!=''){
                if(abc.companyCode!=null && abc.companyCode!=undefined && abc.companyCode!=''){
                   /* if(abc.groupHeadCode!=null &&abc.groupHeadCode!=undefined && abc.groupHeadCode!=''){*/
                        $http.post('app/closingaccountinex/getData',abc).success(function(data) {
                            $scope.rowCollection = data.lClosingAccountsInExBean;
                        })
                   /* }else{
                        logger.logError("Please Select Group Code");
                    }*/
                }else{	
                    logger.logError("Please Select Company");
                }
            }else{
                logger.logError("Please Enter To Date");    
            }
        }else{
            logger.logError("Please Enter From Date");
        }
    }
    
    $scope.saveData=function(values){
        $scope.closeact.rowcollectionList=[];
        $scope.closeact.fromDate = $('#txtIssueDate').val();
        $scope.closeact.toDate = $('#txtIssueDate1').val();
        $scope.closeact.status = 'Closed';
        
        var abc = {
                fromDate:$scope.closeact.fromDate,
                toDate:$scope.closeact.toDate,
                companyCode:$scope.closeact.company.id,
                groupHeadCode:$scope.closeact.groupHeadCode,
                status : 'Closed',
                rowcollectionList :values
        }
     console.log(abc)
    $http.post('app/closingaccountinex/save',abc).success(function(data) {
            console.log("data")
            console.log(data)
            $scope.success=data.success;
            logger.logSuccess("Financial Account Year Closed Successfully");
            $state.go('app.finance.controlscreen.closingaccounts');
        }).error(function(data) {

        });
    }


    
    $scope.cancel = function() {
        $state.go('app.finance.controlscreen.closingaccounts');
    }
});
