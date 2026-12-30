'use strict';
app.controller('customergroupAddCtrl', function($scope, $rootScope, $http, $injector, $location, logger, $log, ngDialog, $modal, utilsService, sharedProperties,validationService,toaster) {
  
    $scope.CustomerGroupData = {
        customercode : '', customergroupname : '', user : '', customergroupcode : '', isEdit:false
    };
    
    $scope.customerGroupList = [];
    $scope.customerList = [];
    $scope.user = [];

    /**
     * 
     */
    $scope.getCustomerGroupNameList = function(){
        var url = 'app/customergroup/customerList';
        $http.get(url).success(function(data) {         
            if (data.success == true) {
                $scope.customerGroupList = data.lcustomergroupBean;
            }else{
                $scope.customerGroupList = [];
            }
        });
    }
    $scope.getCustomerGroupNameList();
    
    /**
     * auto suggest text box for Group Name
     */
    $scope.fetchSelectedCustomerGroupName= function($model,CustomerGroupData){
        if($scope.customerGroupList.length>0){
            angular.forEach($scope.customerGroupList, function(key,index){
                debugger;
                if ($model === key.customergroupname){
                    CustomerGroupData.customergroupname = key.customergroupname;    
                }else{
                    CustomerGroupData.customergroupname=$model;
                }  
            })
        }else{
            CustomerGroupData.customergroupname=$model;
        }
        return CustomerGroupData.customergroupname;
      }
    
    /**
     * checkbox List for customer
     */
    $scope.getCustomerCheckboxList = function() {
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
        $scope.rowCollection = [];
        var url = 'app/customergroup/customerCheckboxList';
        $http.get(url).success(function(data) {
            if (data.success == true) { 
                $scope.rowcollection=data.lcustomergroupBean;  
                   /* $("#checkboxLabel").html("");
                   $.each(data.lcustomergroupBean, function(i, record) {                           
                      $("#checkboxLabel").append("<input type='checkbox' id='chk-" + i +   "' code='" + record.customercode  + "' name='" + record.customername + "'  value='false' /> "+ record.customername +"<br>");
                    }); */
            }       
        });
    };

    $scope.getCustomerCheckboxList();

    /**
     * save and update functionality *************************************
     */
    $scope.save = function(CustomerGroupForm,CustomerGroupData) {
        var selected = [];
        $scope.CustomerGroupResultData = {
                selected:[], 
            customerBean : ''
        }       
      /*  $('#checkboxLabel input:checked').each(function() {
            $scope.CustomerGroupResultData.selected.push($(this).attr('code'));            
        });*/
        
        $scope.lcustomergroupBean=[];
        angular.forEach($scope.rowcollection, function(row, index) {
            var check =row.select;
            if (check ==true) {
                var accObj = new Object();
                accObj.customercode = $scope.rowcollection[index].customercode;
                accObj.customername = $scope.rowcollection[index].customername;
                $scope.lcustomergroupBean.push(accObj);
            } 
        });
      
        $scope.CustomerGroupResultData.customerBean =  $scope.CustomerGroupData;
        $scope.CustomerGroupResultData.lcustomergroupBean=$scope.lcustomergroupBean;
        
        if (new validationService().checkFormValidity($scope.CustomerGroupForm)) {
 
            $http.post('app/customergroup/add', $scope.CustomerGroupResultData).success(function(result) {
                if (result) {
                    logger.logSuccess("Saved successfully!");
                    $location.path('/customer/customergroup');
                } else {
                    logger.logError("Customer Group Name Already Exist!");
                }
            }).error(function(data) {
                console.log("data" + data);
            });
        }
        else{
            toaster.pop('error', "Please fill the required fields", 
                    logger.getErrorHtmlNew($scope.CustomerGroupForm.$validationSummary), 5000, 'trustedHtml');
        }
    };

    
    //Cancel
    $scope.cancel = function() {
        $location.path("/customer/customergroup");
    };
});

app.filter('concatCusGroupName', function(){
    return function(input, viewValue) {       
        if (input && input.length) {            
            var obj = {};
            obj.customergroupname = viewValue;
            if (input.indexOf(viewValue) === -1) {
                input.unshift(obj);                
            }
            return input;
        } else {
            return [];
        }
    };
});