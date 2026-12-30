'use strict';
app.controller('sectorgroupEditCtrl', function($scope, $rootScope, $http, $location,$injector, logger, $log, ngDialog, $modal, utilsService,sharedProperties,validationService,toaster,$timeout,$state) {

    $scope.customerList=[];
    $scope.CustomerGroupData = {
            customercode:'',
            customergroupname:'',
            user:'',
            customergroupcode:'',
            customergroupid:'',
        isEdit:true
    };
    $scope.customerList=[];
    $scope.user = [];
    $scope.usrSelectedList=[];
    $scope.rowCollection = [];
    $scope.rowCollection1 = [];
    $scope.rowcollection3 = [];
    $scope.rowcollection4 = [];
    var usrSelectedList=[];
    
    
    $scope.CustomerGroupResultData = {
             selected:[],
             
             customerBean:'',
             unselected:[]
     };
    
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
    
   /* $scope.getgrouplist = function(){
        var url = 'app/customergroup/grouplist';
        $http.get(url).success(function(data) {
            $scope.subGroupList=data.lsectorgroupBean;
        });
        }
        $scope.getgrouplist();*/
    
    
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
  
    

    //Cancel
    $scope.cancel = function() {
        $location.path("/sector/sectorgroup");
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
                accObj.customercode = $scope.rowcollection[index].id;
                accObj.customername = $scope.rowcollection[index].customername;
                $scope.lcustomergroupBean.push(accObj);
            } 
        });
        
        angular.forEach($scope.rowcollection1, function(row, index) {
            var check =row.select;
            if (check ==true) {
                var accObj = new Object();
                accObj.customercode = $scope.rowcollection1[index].id;
                accObj.customername = $scope.rowcollection1[index].customername;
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
            $http.post('app/customergroup/updatesector', $scope.CustomerGroupResultData).success(function(result) {
                 if (result) {
                     logger.logSuccess("Updated successfully!");
                     $location.path('/sector/sectorgroup');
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
    var tempList = [];
    var tempList1 = [];
    var myURL = 'app/customergroup/editsector';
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
       console.log($scope.CustomerGroupData);
       console.log(result.lcustomergroupBean);
       $scope.CustomerGroupData.customergroupname = result.customerBean.customergroupname;
       $scope.CustomerGroupData.customergroupid = result.customerBean.customergroupid;
       $scope.CustomerGroupData.isEdit = result.customerBean.isEdit;
       $scope.CustomerGroupData.countryName = result.customerBean.countryName;
       
    
       $scope.rowcollection3 =result.lcustomergroupBean;
       $scope.rowcollection1=result.lcustomergroupBean1;
       $scope.rowcollection=[];
       $timeout(function() {
           
       angular.forEach($scope.rowcollection3, function(row,index) {
           if (row.customername == result.lcustomergroupBean[index].customername) {
               row.select = true;
               row.isSelected='true';
               tempList.push(row);
               $scope.rowcollection =tempList;
           }
       });
     
       }, 100);
      
       
       
           // Second loop to add remaining rows to tempList1
         /*  angular.forEach($scope.rowcollection4, function(row,index) {
               if (row.customername === tempList[index].customername) {
                   if(tempList[index].select==false){
                   tempList1.push(row);
                   }
                   $scope.rowcollection1 =tempList1;
               }
           });*/

           // Combine the lists
          
       
     
       
          // $state.reload();
       usrSelectedList=result.lcustomergroupBean;
       console.log("usrSelectedList*******************************************");
       console.log(usrSelectedList);
       
   }).error(function(data) {
   });
    
    $scope.getCustomerCheckboxList = function() { 
        $scope.dataLoopCount = 0;
        $scope.showEmptyLabel = false;
        $scope.from = 0;
        $scope.to = 100;
       // $scope.rowCollection = [];
        var url = 'app/customergroup/sectoreditlist';
        $http.get(url).success(function(data) {
            if (data.success == true) {
                $scope.customerList=data.lcustomergroupBean;
                
            //    $scope.rowcollection=[];
                var tempList = [];
                var tempList1 = [];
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
                    
                    if(accObj.isSelected=='true'){
                        accObj.select = true;
                    tempList.push(accObj);
                    }else{
                        tempList1.push(accObj);
                    }
                });
            // $scope.rowcollection=tempList;
               $scope.rowcollection4=tempList1;
            
            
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
    
 $scope.setchkTrue =function(objPaymentOrderItem){
        
        
        if(objPaymentOrderItem.customercode=='ALL' && objPaymentOrderItem.select ){
            angular.forEach($scope.rowcollection, function(row, index) {
                 row.select=true;
            });
        }else if(objPaymentOrderItem.customercode=='ALL' && !objPaymentOrderItem.select ){
            angular.forEach($scope.rowcollection, function(row, index) {
                row.select=false;
           });
        }
    }
    
    
});