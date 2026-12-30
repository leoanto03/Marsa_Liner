'use strict';
app.controller('PayerGroupEditCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster) {

    $scope.customerList=[];
    $scope.CustomerGroupData = {
        customercode : '',
        customergroupname : '',
        user : '',
        customergroupcode : '',
        customergroupid : '',
        countryName : '',
        isEdit : true,
        select : false
    };
    $scope.customerList=[];
    $scope.user = [];
    $scope.usrSelectedList=[];
    $scope.rowCollection = [];
    var usrSelectedList=[];
    
    
    $scope.CustomerGroupResultData = {
             selected:[],
             
             customerBean:'',
             unselected:[]
     };
    
    $scope.getCustomerGroupNameList = function(){
        var url = 'app/payergroup/customerList';
        $http.get(url).success(function(data) {         
            if (data.success == true) {
                $scope.customerGroupList = data.lcustomergroupBean;
            }else{
                $scope.customerGroupList = [];
            }
        });
    }
    $scope.getCustomerGroupNameList();
    $scope.getListOfDropdowns = function() {
        $http.get('app/payer/getListOfDropdowns').success(function(data) {
            if (data.success == true) {
                $scope.countryList = data.countryList;
                console.log($scope.countryList);
            }
        });
    }
        $scope.getListOfDropdowns();  
    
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
        var url = 'app/payergroup/customerCheckboxList';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.customerList=data.lcustomergroupBean;
                
                $scope.rowcollection=[];
                var tempList = [];
                                    angular.forEach($scope.customerList, function(item, key) {
                    var accObj = new Object();
                    accObj.customercode = $scope.customerList[key].customercode;
                    accObj.customername = $scope.customerList[key].customername;
                    accObj.id = $scope.customerList[key].customercode;
                    accObj.text = $scope.customerList[key].customername;
                    accObj.isSelected = $scope.customerList[key].isSelected;
                    accObj.isEdit = $scope.customerList[key].isEdit;
                    angular.forEach(usrSelectedList, function(item1, key1) {
                        if (item.customercode === item1.customercode) {
                            accObj.select = true;
                        }
                    });
                    tempList.push(accObj);
                });
               $scope.rowcollection=tempList;  
            
            
              /*  $("#checkboxLabel").html("");
                   $.each(data.lcustomergroupBean, function(i, record) {                  
                      $("#checkboxLabel").append("<input type='checkbox' id='chk-" + i +   "' code='" + record.customercode  + "' name='" + record.customername + "' /> "+ record.customername +"<br>");
                    });
                   
                   $.each(usrSelectedList, function(i, record) {
                      $('input:checkbox[code="' + record.customercode + '" ]').attr('checked', 'checked');
                      $('input:checkbox[code="' + record.customercode + '" ]').attr( 'isSelected',true); 
                   });*/
            }       
        });
        
    };
    
    $scope.getCustomerCheckboxList();
    

    //Cancel
    $scope.cancel = function() {
        $location.path("/payer/payergroup");
    }; 
  
    
    $('#checkboxLabel').on('change', 'input[type=checkbox]', function() {
      
        if (!$(this).is(':checked')) {
            var id = $(this).attr('code');  
            $('input:checkbox[code="' + id + '" ]').attr( 'isSelected',false);
        }   
        if($(this).is(':checked'))
            {
            var id = $(this).attr('code');
            $('input:checkbox[code="' + id + '" ]').attr( 'isSelected',true);
            }
   
      });
    
    
    /**
     * Update functionality
     */
    $scope.update=function(CustomerGroupForm,CustomerGroupData)
    {
        var selected = [];
        var unselected=[];
        
        $scope.CustomerGroupResultData = {
            
                selected:[],
                
                customerBean:'',
                unselected:[]
        }
        /*        
        $.each($('#checkboxLabel').find(':checkbox[isselected=true]'), function(i, record) {     
       $scope.CustomerGroupResultData.selected.push($(this).attr('code'));
       console.log("$scope.CustomerGroupResultData.selected*******************************************");
       console.log($scope.CustomerGroupResultData.selected);
           });
        
        $.each($('#checkboxLabel').find(':checkbox[isselected=false]'), function(i, record) {     
            $scope.CustomerGroupResultData.unselected.push($(this).attr('code'));
            console.log("$scope.CustomerGroupResultData.unselected*******************************************");
            console.log($scope.CustomerGroupResultData.unselected);
                });     */ 
        
        
        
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
        console.log( $scope. CustomerGroupResultData);
        if (new validationService().checkFormValidity($scope.CustomerGroupForm)) {
        console.log("$scope.CustomerGroupResultData");
                 console.log($scope.CustomerGroupResultData);
                 console.log($scope.CustomerGroupResultData);
            $http.post('app/payergroup/update', $scope.CustomerGroupResultData).success(function(result) {
                 if (result) {
                     logger.logSuccess("Updated successfully!");
                     $location.path('/payer/payergroup');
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
   
    /**
     * Edit Functionality
     */
    var customergroupcode=$location.search().customergroupcode;
    
    var myURL = 'app/payergroup/edit';
    $http({
       url : myURL,
        data : customergroupcode,
        method : 'post',
        dataType : 'json',
        headers : {
            'Accept' : 'application/json',
            'Content-Type' : 'application/json'
        }
   }).success(function(result) {
       console.log($scope.CustomerGroupData)
       console.log(result.lcustomergroupBean)
       $scope.CustomerGroupData.customergroupname = result.customerBean.customergroupname;
       $scope.CustomerGroupData.customergroupid = result.customerBean.customergroupid;
       $scope.CustomerGroupData.isEdit = result.customerBean.isEdit;
       $scope.CustomerGroupData.countryName = result.customerBean.countryName;
       
       usrSelectedList=result.lcustomergroupBean;
       console.log("usrSelectedList*******************************************");
       console.log(usrSelectedList);
       
   }).error(function(data) {
   });
    
    
});