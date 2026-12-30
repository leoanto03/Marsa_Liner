'use strict';
app.controller('rateControlAddCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,
        $state,sharedProperties,$window,$controller,ngDialog) {

    var maybeObject = {};
    maybeObject = sharedProperties.getObject();

    $scope.containerTypeList=[];

    $scope.containerTypeList=maybeObject.listRateControlBean;

   $scope.rateControlDataClear = {};
   $scope.rateControlData = {
           pol : '',
           pod : '',
           todate : '',
           fromdate : '',
           category:''
   };
   $scope.categoryList =[];
   
   $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
       $scope.categoryList = datascat.lJvTariffBean;

   }).error(function(datas) {
});
   $scope.companydetails={};
   $http.get('app/commonUtility/companyName').success(function(datas) {
       $scope.companydetails = datas;
   }).error(function(datas) {
});
   
   $scope.checked=false;

   $('.datetimepick').datetimepicker({
       format: 'DD/MM/YYYY',
       pickTime : false
   });

   $scope.rateControlValidate = {
           isEdit : false,
           rEdit : false
   };

   $scope.rateControlDataClear = angular.copy($scope.rateControlData);

   $scope.cancelRateControl = function() {
       $scope.rateControlData = angular.copy($scope.rateControlDataClear);
       $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
   }

    $scope.cancel = function() {
        $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
    };

    $scope.reset = function(){
        $scope.rateControlData.fromdate = data.fromdate;
        $scope.rateControlData.todate = data.todate;
    };

    $scope.save = function(rateControlAddForm, rateControlData,rateControlValidate) {

        var isValid=true;
        var warningMsg="";

        $scope.rateControlData.fromdate =  $('#fromdate').val();
        $scope.rateControlData.todate =  $('#todate').val();

        var addRowData = rateControlData;
        var rateControlList = $scope.displayedCollection;
        
        if($scope.companydetails.text=='C0003'){
            rateControlData.category='CAT_A';
        }

        var objWholeData = {
                'pol' : rateControlData.pol,
                'pod' : rateControlData.pod,
                'fromdate' : rateControlData.fromdate,
                'todate' : rateControlData.todate,
                'lratecontrol' : rateControlList,
                'category' : rateControlData.category,
        };

        if($scope.rateControlData.fromdate==undefined || $scope.rateControlData.fromdate == ''){
            warningMsg="<li>Please Enter From Date!</li>";
            isValid=false;
        }
       /* if($scope.rateControlData.todate==undefined || $scope.rateControlData.todate == ''){
            warningMsg+="<li>Please Enter To Date!</li>";
            isValid=false;
        }*/
        if($scope.rateControlData.pol==undefined || $scope.rateControlData.pol == ''){
            warningMsg+="<li>Please Select POL!</li>";
            isValid=false;
        }
        if($scope.rateControlData.pod==undefined || $scope.rateControlData.pod == ''){
            warningMsg+="<li>Please Select POD!</li>";
            isValid=false;
        } if($scope.rateControlData.category==undefined || $scope.rateControlData.category == ''){
            warningMsg+="<li>Please Select Cust Category!</li>";
            isValid=false;
        }

        if(isValid){

           var myURL = 'app/ratecontrol/add';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data.success) {
                    logger.logSuccess("Saved successfully!");
                    $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
                } else {
                    logger.logError(data.message);
                }
            }).error(function(data) {
                logger.logError("Unable to save data");
            });

        }else{
            logger.logError("\n"+warningMsg);
            isValid=true;
        }

    }

   $scope.FetchContainerList=function(){
       $http.get('app/ratecontrol/getContainerTypeList').success(function(data) {
            $scope.containerTypeList=data.listRateControlBean;
        }).error(function(data) {
            logger.logError("Error Please Try Again");
        });
   }

   $scope.getDropdownvalue = function() {
       $http.get('app/distance/getPort').success(function(datas) {
            console.log(datas.portList);            
            $scope.podList = datas.portList;
       });
       

       $http.get('app/customerRateRequest/polport').success(function(datas) {
           $scope.polList = datas.commonUtilityBean;

       }).error(function(data) {

       });

   }

   $scope.getDropdownvalue();

   $scope.onChangeport = function(pod, pol) {

       if (pod != null && pol != null && pod != "" && pol != "") {
           if (pod == pol) {
               logger.logError("POL and POD names should be different");
           }
       } else {
       }
   };
   $scope.algorithmView = function(){
       ngDialog.close();
       ngDialog.open({
           template : 'algorithmModal',
           scope : $scope,
           controller : $controller('algorithmModalCtrl', {
               $scope : $scope
           })
       });
   }
});


app.controller('algorithmModalCtrl', function($scope, $http, ngDialog, logger, $location) {

    $scope.closeHelpDialog = function() {
        ngDialog.close();
    };
});

app.controller('rateControlEditCtrl', function($scope, $rootScope, $http, $location, logger, utilsService,$state,sharedProperties,$window) {
    var path = $location.path();
    var splitPath = path.split("/");
    var selectedRateControlCode = splitPath[splitPath.length - 1];

    $scope.rateControlDataClear = {};

    $scope.rateControlValidate={
            isEdit : true,
            rEdit : true
    }

    $('.datetimepick').datetimepicker({
        format: 'DD/MM/YYYY',
        pickTime : false
            
    });

    $scope.portList=[];

    $scope.rateControlData = {
            pol : '',
            pod : '',
            todate : '',
            fromdate : '',
            category:''
    };
    $scope.companydetails={};
    $http.get('app/commonUtility/companyName').success(function(datas) {
        $scope.companydetails = datas;
    }).error(function(datas) {
 });
    $scope.getDropdownEditvalue = function() {
        $http.get('app/distance/getPort').success(function(datas) {
            $scope.polList =datas.portList;
            $scope.podList =datas.portList;
            $scope.getRateControlEditData(selectedRateControlCode);
       });
    }

    $scope.getDropdownEditvalue();


    $scope.containerTypeList=[];
    $scope.getRateControlEditData = function(selectedRateControlCode) {
        var url = 'app/ratecontrol/getRateControlEditList?rateControlCode=' + selectedRateControlCode;
        $http.get(url).success(function(result) {
            $scope.rateControlData.rateControlCode=result.lratecontrol[0].rateControlCode;
            $scope.rateControlData.pol=result.lratecontrol[0].pol;
            $scope.rateControlData.pod=result.lratecontrol[0].pod;
            $scope.rateControlData.fromdate=result.lratecontrol[0].fromdate;
            $scope.rateControlData.todate=result.lratecontrol[0].todate;
            $scope.containerTypeList=result.lratecontrol[0].lratecontrol;
            $scope.rateControlData.category=result.lratecontrol[0].category;

        }).error(function(result) {
            logger.logError("Error Please Try Again");
        });
    }

    $scope.getRateControlEditData(selectedRateControlCode);

    $scope.onChangeport = function(pod, pol) {

        if (pod != null && pol != null && pod != "" && pol != "") {
            if (pod == pol) {
                alert("POL and POD names should be different");
            }
        } else {
        }
    };

    $scope.FetchEditContainerType=function(){
         $http.get('app/ratecontrol/getContainerTypeList').success(function(data) {
              $scope.containerTypeList=data.listRateControlBean;
          }).error(function(data) {
              logger.logError("Error Please Try Again");
          });
     }

    $scope.cancel = function() {
        $scope.rateControlData = angular.copy($scope.rateControlDataClear);
        $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
    }
    $scope.categoryList=[];
    $http.get('app/jvTariffcategory/custCategory').success(function(datascat) {
        $scope.categoryList = datascat.lJvTariffBean;
    }).error(function(datas) {
    });
    $scope.save = function(rateControlAddForm, rateControlData,rateControlValidate) {

        var isValid=true;
        var warningMsg="";

        var addRowData = rateControlData;

        var rateControlList = $scope.displayedCollection;

        $scope.rateControlData.fromdate=  $('#fromdate').val();
        $scope.rateControlData.todate=  $('#todate').val();
        if($scope.companydetails.text=='C0003' && ( rateControlData.category ==undefined || rateControlData.category =='')){
            rateControlData.category='CAT_A';
        }
        var objWholeData = {
            'pol' : rateControlData.pol,
            'pod' : rateControlData.pod,
            'fromdate' : rateControlData.fromdate,
            'todate' : rateControlData.todate,
             'rateControlCode' : selectedRateControlCode,
            'lratecontrol' : rateControlList,
            'category':rateControlData.category
        };

        if($scope.rateControlData.fromdate==undefined || $scope.rateControlData.fromdate == ''){
            warningMsg="<li>Please Enter From Date!</li>";
            isValid=false;
        }
      /*  if($scope.rateControlData.todate==undefined || $scope.rateControlData.todate == ''){
            warningMsg+="<li>Please Enter To Date!</li>";
            isValid=false;
        }*/
        if($scope.rateControlData.pol==undefined || $scope.rateControlData.pol == ''){
            warningMsg+="<li>Please Select POL!</li>";
            isValid=false;
        }
        if($scope.rateControlData.pod==undefined || $scope.rateControlData.pod == ''){
            warningMsg+="<li>Please Select POD!</li>";
            isValid=false;
        }
        if($scope.rateControlData.category==undefined || $scope.rateControlData.category == ''){
            warningMsg+="<li>Please Select Cust Category!</li>";
            isValid=false;
        }
        if(isValid){

           var myURL = 'app/ratecontrol/update';
            $http({
                url : myURL,
                data : objWholeData,
                method : 'post',
                dataType : 'json',
                headers : {
                    'Accept' : 'application/json',
                    'Content-Type' : 'application/json'
                }

            }).success(function(data) {
                if (data) {
                    logger.logSuccess("Updated successfully!");
                    $state.go('app.salesmarketing.pricing.ratecontrol.ratecontrolList');
                } else {
                    logger.logError("Not Updated!");
                }
            }).error(function(data) {
                logger.logError("Not Updated!");
            });

        }else{
            logger.logError("\n"+warningMsg);
            isValid=true;
        }

    }

     $scope.FetchingValues = function(data) {
         if (data.$$hashKey == undefined) {
             $scope.rateControlData = angular.copy($scope.rateControlDataClear);
             $scope.rateControlValidate.isEdit = false;
         } else {
             $scope.rateControlData.rateControlCode = data.rateControlCode;
             $scope.rateControlValidate.isEdit = true;
         }
     }

});