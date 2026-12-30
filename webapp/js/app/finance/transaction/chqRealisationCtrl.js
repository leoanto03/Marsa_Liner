app.controller('realisationCtrl', function($scope, $rootScope, $http, $location, logger, utilsService, ngDialog, $state,sharedProperties,$window) {

    $scope.dataLoopCount = 0;
    $scope.from = 0;
    $scope.to = 100;
    $scope.rowCollection = [];
    $scope.displayedCollection = [];
    $scope.itemsByPage = 150;
    $scope.offsetCount = 0;
    $scope.limitCount = 1000;
    $scope.getJVSwapAccListUtil = function(limit, offset) {
        var start = new Date().getTime();
        console.log("::$scope.limitCount:::::::::::" + $scope.limitCount);
        var url = 'app/chqPresentation/realisationList?limit=' + $scope.limitCount + '&offset=' + $scope.offsetCount;
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.pushJVSwapListUtil(data);
                $scope.dataLoopCount++;
            } else {
                if ($scope.dataLoopCount == 0) {
                    $scope.showEmptyLabel = true;
                }
                logger.logError("Error Please Try Again");
            }
            var end = new Date().getTime();
            var time = end - start;
            console.log('Execution time: ' + time);
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });

    };
    $scope.pushJVSwapListUtil = function(data) {
        if (utilsService.isUndefinedOrNull(data.swapMasterList)) {

            $scope.showEmptyLabel = true;

        } else {

            $scope.rowCollection = $scope.rowCollection.concat(data.swapMasterList);

        }
    };
    $scope.getJVSwapAccListUtil();


   $scope.add = function() {
   $state.go('app.finance.transaction.realisation.add'); };

    $scope.editSwapAcc = function(prCode){
           $location.url('/transaction/realisation/add?prCode='+prCode);

   };

});

app.controller('realisationAddCtrl', function($scope, $window, $rootScope, $location, $http, logger, $log, ngDialog, $modal,$state, utilsService,$timeout) {

    $scope.realisation = {
            prCode : '',
            customerCode : '',
            customerName : '',
            chqNo : '',
            chqDate : '',
            chqAmnt : '',
            presentDate : '',
            status : '',
            realisedDate : '',
            companyCode : '',
            companyName : '',
            drwnBank : '',
            depositBank : '',
            chqRcvdDate : ''
        };

    $scope.customerList = [];
    $scope.presentationList = [];
    $scope.statusList = [];
    $scope.isEdit = false;

    angular.element(document).ready(function () {
        if($scope.isEdit){
            $("#chqNoId").attr("disabled",true);
            $("#presentId").attr("disabled",true);
            $("#customerId").attr("disabled",true);

        }else{
            $("#chqNoId").attr("disabled",false);
            $("#presentId").attr("disabled",false);
            $("#customerId").attr("disabled",false);
        }
    });

    $http.get('app/generalinvoice/getCustomerList').success(function(data) {
        $scope.customerList = data;
    }).error(function(data) {
        $scope.customerList = [];
    });

    $http.get('app/chqPresentation/getPresentationList').success(function(datas) {
        console.log("Presentaitoin List  ");
        console.log(datas);
        $scope.presentationList = datas;
    }).error(function(datas) {
        $scope.presentationList = [];
    });

    $scope.statusList.push({
        id: 'Bounce',
        text: 'Bounce'
    });
    $scope.statusList.push({
        id: 'Pass',
        text: 'Pass'
    });

    $('#realisedDate').datetimepicker({
        format : 'DD/MM/YYYY'
    });

    $scope.$watch('realisation.prCode', function(newValue, oldValue) {
        debugger;
        if (newValue != '' && newValue != undefined) {

            angular.forEach($scope.presentationList, function(value, indexs) {
                if(newValue == value.id){
                    $scope.realisation.chqNo=value.chqNo;
                    $scope.realisation.customerName=value.customerName;
                    $scope.realisation.customerCode=value.customerCode;
                }
            });
        }else{
            $scope.realisation.chqNo = '';
            $scope.realisation.customerName = '';
            $scope.realisation.customerCode = '';
        }

   });


    var today = new Date();
    var dd = today.getDate();
    var mm = today.getMonth() + 1;

    var yyyy = today.getFullYear();
    if (dd < 10) {
        dd = '0' + dd;
    }
    if (mm < 10) {
        mm = '0' + mm;
    }
    var today = dd + '/' + mm + '/' + yyyy;
    $scope.realisation.realisedDate = today;
    $scope.checkDatesCL = function(realisedDate){
        var res =  $scope.realisation.realisedDate.split("/");
        $http.get('app/cashbankreceipt/getloggedcompany?closingDate='+ $scope.realisation.realisedDate).success(function(datas) {
            if(datas){
                logger.logError("Account closed for year "+ res[2]);
                $scope.realisation.realisedDate = today;
            }
        })
    }

    $scope.onSubmit = function() {
        debugger;
        $scope.realisation.realisedDate =$('#txtrealisedDate').val();

        if($scope.realisation.prCode != ""){
            if($scope.realisation.status != ""){
                        $scope.save();
            } else
                logger.logError("Please Select Cheque Status");
        }
        else
            logger.logError("Please Select Presentation");
    };

    $scope.save = function() {
        debugger;

        if($scope.isEdit==false){

            $http.post('app/chqPresentation/saveRealisation',  $scope.realisation).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Created successfully!");
                    $location.path("/transaction/realisation/list");
                }else{
                    logger.logError("Unable to Save");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
        else{

            $http.post('app/chqPresentation/saveRealisation',  $scope.realisation).success(function(data) {
                if (data == true) {
                    logger.logSuccess("Created successfully!");
                    $location.path("/transaction/realisation/list");
                }else{
                    logger.logError("Unable to Update");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
    };

    $scope.cancel = function() {
        $location.path("/transaction/realisation/list");
    };

    /*
    *
    * Edit Functionality
    * */

   var prCode = $location.search().prCode;

   if (prCode != undefined) {
       var formData=new FormData();
       formData.append("prCode", prCode);
       $scope.isEdit = true;
       $scope.presentationList =[];
      $http.get('app/chqPresentation/getDataforEdit?prCode=' + prCode).success(function(data) {
           debugger;
           $http.get('app/chqPresentation/getPresentationListEdit').success(function(datas) {
               $scope.presentationList = datas;
           }).error(function(datas) {
               $scope.presentationList = [];
           });

           $scope.realisation = data;

       }).error(function(data) {
           logger.logError("Unable to Get Data");
       });

      $("#chqNoId").attr("disabled",true);
      $("#presentId").attr("disabled",true);
      $("#customerId").attr("disabled",true);

   } else {
       $scope.isEdit = false;
       $("#chqNoId").attr("disabled",false);
       $("#presentId").attr("disabled",false);
       $("#customerId").attr("disabled",false);
   }

});
